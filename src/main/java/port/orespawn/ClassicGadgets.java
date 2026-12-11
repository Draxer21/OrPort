package port.orespawn;

import java.util.function.Predicate;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrowableItemProjectile;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * Classic gadgets: Skate String Bow with Irukandji Arrows (SkateBow, IrukandjiArrow), SquidZooka (ItemSquidZooka),
 * Thunder Staff (ItemThunderStaff, ThunderBolt) and Wrench (ItemWrench).
 */
@EventBusSubscriber(modid = "orespawn")
final class ClassicGadgets {
    private ClassicGadgets() {}

    private static final DeferredRegister<EntityType<?>> TYPES = DeferredRegister.create(Registries.ENTITY_TYPE, "orespawn");
    static final DeferredHolder<EntityType<?>, EntityType<IrukandjiArrow>> IRUKANDJI_ARROW_SHOT = TYPES.register("irukandji_arrow", key ->
        EntityType.Builder.<IrukandjiArrow>of(IrukandjiArrow::new, MobCategory.MISC).sized(0.5f, 0.5f)
            .clientTrackingRange(4).updateInterval(20).build(ResourceKey.create(Registries.ENTITY_TYPE, key)));
    static final DeferredHolder<EntityType<?>, EntityType<ThunderBolt>> THUNDER_BOLT = TYPES.register("thunder_bolt", key ->
        EntityType.Builder.<ThunderBolt>of(ThunderBolt::new, MobCategory.MISC).sized(0.25f, 0.25f)
            .clientTrackingRange(8).build(ResourceKey.create(Registries.ENTITY_TYPE, key)));
    static DeferredItem<Item> IRUKANDJI_ARROW, THUNDER_STAFF;

    static void register(IEventBus bus) {
        var items = OreSpawn.ITEMS;
        IRUKANDJI_ARROW = items.registerSimpleItem("irukandji_arrow");
        items.registerItem("skate_bow", SkateBow::new, p -> p.durability(300).enchantable(50));
        items.registerItem("squidzooka", SquidZooka::new, p -> p.durability(100));
        THUNDER_STAFF = items.registerItem("thunder_staff", ThunderStaff::new, p -> p.durability(50));
        items.registerItem("wrench", p -> new Item(p), p -> p.durability(100));
        TYPES.register(bus);
    }

    private static boolean is(ItemStack stack, String path) {
        var id = BuiltInRegistries.ITEM.getKey(stack.getItem());
        return id.getNamespace().equals("orespawn") && id.getPath().equals(path);
    }

    /** SkateBow: a bow that only shoots Irukandji Arrows (infinite in creative). */
    static final class SkateBow extends BowItem {
        SkateBow(Properties p) { super(p); }
        @Override public Predicate<ItemStack> getAllSupportedProjectiles() { return stack -> stack.is(IRUKANDJI_ARROW.get()); }
        @Override protected Projectile createProjectile(Level level, LivingEntity shooter, ItemStack weapon, ItemStack ammo, boolean crit) {
            var arrow = new IrukandjiArrow(level, shooter, weapon);
            if (crit || level.getRandom().nextInt(20) == 1) arrow.setCritArrow(true);
            return arrow;
        }
    }

    /**
     * IrukandjiArrow: 100 damage whatever the pull (more on a critical), but it glances off players, girlfriends,
     * boyfriends and tamed pets.
     */
    static final class IrukandjiArrow extends AbstractArrow {
        IrukandjiArrow(EntityType<? extends IrukandjiArrow> type, Level level) { super(type, level); }
        @SuppressWarnings({"unchecked", "rawtypes"})
        IrukandjiArrow(Level level, LivingEntity owner, ItemStack weapon) {
            super((EntityType) IRUKANDJI_ARROW_SHOT.get(), owner, level, new ItemStack(IRUKANDJI_ARROW.get()), weapon);
        }
        @Override protected ItemStack getDefaultPickupItem() { return new ItemStack(IRUKANDJI_ARROW.get()); }
        @Override protected void onHitEntity(EntityHitResult hit) {
            Entity target = hit.getEntity();
            if (!(level() instanceof ServerLevel server)) return;
            if (target instanceof Player || target instanceof ClassicPartners.Partner || target instanceof TamableAnimal pet && pet.isTame()) {
                playSound(SoundEvents.ARROW_HIT, 1, 1.2f / (random.nextFloat() * 0.2f + 0.9f));
                discard();
                return;
            }
            float damage = 100;
            if (isCritArrow()) damage += random.nextInt(52);
            Entity owner = getOwner();
            var source = damageSources().arrow(this, owner == null ? this : owner);
            if (isOnFire()) target.igniteForSeconds(5);
            if (target.hurtServer(server, source, damage)) {
                playSound(SoundEvents.ARROW_HIT, 1, 1.2f / (random.nextFloat() * 0.2f + 0.9f));
                discard();
            } else {
                setDeltaMovement(getDeltaMovement().scale(-0.1));
                setYRot(getYRot() + 180);
            }
        }
    }

    /** ItemSquidZooka: fires an Attack Squid that flies, fights whatever it meets for 12 s and then vanishes. */
    static final class SquidZooka extends Item {
        SquidZooka(Properties p) { super(p); }
        @Override public InteractionResult use(Level level, Player player, InteractionHand hand) {
            ItemStack stack = player.getItemInHand(hand);
            if (stack.getMaxDamage() - stack.getDamageValue() <= 1) return InteractionResult.FAIL;
            level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.GENERIC_EXPLODE.value(), SoundSource.PLAYERS, 0.5f, 0.5f);
            if (level instanceof ServerLevel server) {
                double yaw = Math.toRadians(player.getYHeadRot() + 15);
                var squid = Creatures.SPECIES.get("attack_squid").type().get().create(server, EntitySpawnReason.TRIGGERED);
                if (squid != null) {
                    squid.snapTo(player.getX() - 2.5 * Math.sin(yaw), player.getY() + 1.65, player.getZ() + 2.5 * Math.cos(yaw), server.getRandom().nextFloat() * 360, 0);
                    if (squid instanceof AttackSquid a) a.setWasShot();
                    var r = server.getRandom();
                    squid.setDeltaMovement(player.getLookAngle().scale(3.6).add((r.nextFloat() - r.nextFloat()) * 0.05,
                        (r.nextFloat() - r.nextFloat()) * 0.05, (r.nextFloat() - r.nextFloat()) * 0.05));
                    server.addFreshEntity(squid);
                }
            }
            recoil(player, 0.45, 0.1);
            stack.hurtAndBreak(1, player, hand);
            return InteractionResult.SUCCESS;
        }
    }

    private static void recoil(Player player, double strength, double lift) {
        double yaw = Math.toRadians(player.getYHeadRot() - 90);
        player.push(Math.cos(yaw) * strength, lift, Math.sin(yaw) * strength);
        player.swing(InteractionHand.MAIN_HAND);
    }

    /** ItemThunderStaff: 50 charges; each shot is a bolt of 40 damage, an explosion and lightning. Recharges in thunderstorms. */
    static final class ThunderStaff extends Item {
        ThunderStaff(Properties p) { super(p); }
        @Override public InteractionResult use(Level level, Player player, InteractionHand hand) {
            ItemStack stack = player.getItemInHand(hand);
            if (stack.getMaxDamage() - stack.getDamageValue() <= 1) return InteractionResult.FAIL;
            if (level instanceof ServerLevel) {
                var bolt = new ThunderBolt(player, level);
                double yaw = Math.toRadians(player.getYHeadRot() + 45);
                bolt.setPos(player.getX() - Math.sin(yaw), player.getY() + 1.55, player.getZ() + Math.cos(yaw));
                bolt.shootFromRotation(player, player.getXRot(), player.getYRot(), 0, 4.5f, 1);
                level.addFreshEntity(bolt);
            }
            recoil(player, 0.5, 0.15);
            stack.hurtAndBreak(1, player, hand);
            return InteractionResult.SUCCESS;
        }
    }

    @SubscribeEvent
    static void onPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (!(player.level() instanceof ServerLevel level) || player.tickCount % 50 != 0 || !level.isThundering()) return;
        var inventory = player.getInventory();
        for (int i = 0; i < inventory.getContainerSize(); i++) {
            ItemStack stack = inventory.getItem(i);
            if (stack.is(THUNDER_STAFF.get()) && stack.getDamageValue() > 0) stack.setDamageValue(stack.getDamageValue() - 1);
        }
    }

    static final class ThunderBolt extends ThrowableItemProjectile {
        ThunderBolt(EntityType<? extends ThunderBolt> type, Level level) { super(type, level); }
        @SuppressWarnings({"unchecked", "rawtypes"})
        ThunderBolt(LivingEntity owner, Level level) { super((EntityType) THUNDER_BOLT.get(), owner, level, new ItemStack(THUNDER_STAFF.get())); }
        @Override protected Item getDefaultItem() { return THUNDER_STAFF.get(); }
        @Override public void tick() {
            super.tick();
            if (level().isClientSide()) for (int i = 0; i < 4; i++)
                level().addParticle(ParticleTypes.FIREWORK, getX(), getY(), getZ(), random.nextGaussian() / 10, random.nextGaussian() / 10, random.nextGaussian() / 10);
        }
        @Override protected void onHitEntity(EntityHitResult hit) {
            super.onHitEntity(hit);
            var target = hit.getEntity();
            if (!(level() instanceof ServerLevel server) || target == getOwner()) return;
            target.hurtServer(server, damageSources().thrown(this, getOwner()), 20);
            if (getOwner() instanceof LivingEntity owner) {
                target.invulnerableTime = 0;
                target.hurtServer(server, damageSources().mobAttack(owner), 20);
            }
            target.igniteForSeconds(1);
        }
        @Override protected void onHit(HitResult hit) {
            super.onHit(hit);
            if (!(level() instanceof ServerLevel server)) return;
            server.sendParticles(ParticleTypes.LARGE_SMOKE, getX(), getY(), getZ(), 20, 0.5, 0.5, 0.5, 0.02);
            server.explode(this, getX(), getY(), getZ(), 3, false, Level.ExplosionInteraction.MOB);
            var lightning = BuiltInRegistries.ENTITY_TYPE.getValue(net.minecraft.resources.Identifier.withDefaultNamespace("lightning_bolt")).create(server, EntitySpawnReason.TRIGGERED);
            if (lightning != null) {
                lightning.snapTo(getX(), getY() + 1, getZ());
                server.addFreshEntity(lightning);
            }
            discard();
        }
    }

    /**
     * ItemWrench: a hit on an unridden Spider Robot packs it back into its kit. An Ant Robot packs up too if it is
     * yours or below half health (then it becomes yours). Costs 2 durability.
     */
    @SubscribeEvent
    static void onAttack(net.neoforged.neoforge.event.entity.player.AttackEntityEvent event) {
        Player player = event.getEntity();
        ItemStack stack = player.getMainHandItem();
        Entity target = event.getTarget();
        if (!is(stack, "wrench") || target.isVehicle()) return;
        String kit;
        if (target instanceof ClassicRobots.SpiderRobot) kit = "spider_robot_kit";
        else if (target instanceof ClassicRobots.AntRobot ant) {
            if (!ant.owned && ant.getHealth() / ant.getMaxHealth() > 0.5f) return;
            ant.owned = true;
            kit = "ant_robot_kit";
        } else return;
        event.setCanceled(true);
        if (!(player.level() instanceof ServerLevel server)) return;
        target.discard();
        var item = BuiltInRegistries.ITEM.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("orespawn", kit));
        server.addFreshEntity(new ItemEntity(server, target.getX(), target.getY() + 1, target.getZ(), new ItemStack(item)));
        server.sendParticles(ParticleTypes.EXPLOSION, target.getX(), target.getY() + 1, target.getZ(), 8, 1.5, 1, 1.5, 0);
        server.sendParticles(ParticleTypes.SMOKE, target.getX(), target.getY() + 1, target.getZ(), 8, 1.5, 1, 1.5, 0);
        server.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.GENERIC_EXPLODE.value(), SoundSource.PLAYERS, 0.5f, 1.5f);
        stack.hurtAndBreak(2, player, InteractionHand.MAIN_HAND);
    }

}
