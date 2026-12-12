package port.orespawn;

import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrowableItemProjectile;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.FishingRodItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ProjectileItem;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseFireBlock;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.ItemFishedEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * Classic fish and the Ultimate Fishing Rod (UltimateFishingRod, UltimateFishHook). In water the rod catches like a
 * normal rod, but half of the fish are OreSpawn fish. Cast into lava it catches lava fish: Sunspot Urchin, Lava Eel,
 * Sun Fish, Spark Fish and Fire Fish, with the classic weights.
 * Adapted: the classic hook floated on lava itself; here a separate fire-proof bobber sits on the lava, bites after the
 * same wait as a normal hook, and is reeled in by using the rod again.
 */
@EventBusSubscriber(modid = "orespawn")
final class ClassicFish {
    private ClassicFish() {}

    private static final DeferredRegister<EntityType<?>> TYPES = DeferredRegister.create(Registries.ENTITY_TYPE, "orespawn");
    static final DeferredHolder<EntityType<?>, EntityType<LavaBobber>> LAVA_BOBBER = TYPES.register("lava_bobber", key ->
        EntityType.Builder.<LavaBobber>of(LavaBobber::new, MobCategory.MISC).sized(0.25f, 0.25f).fireImmune()
            .clientTrackingRange(5).build(ResourceKey.create(Registries.ENTITY_TYPE, key)));
    static final DeferredHolder<EntityType<?>, EntityType<SunspotUrchin>> SUNSPOT_URCHIN_SHOT = TYPES.register("sunspot_urchin", key ->
        EntityType.Builder.<SunspotUrchin>of(SunspotUrchin::new, MobCategory.MISC).sized(0.25f, 0.25f).fireImmune()
            .clientTrackingRange(5).build(ResourceKey.create(Registries.ENTITY_TYPE, key)));

    static DeferredItem<Item> SUNSPOT_URCHIN, ROD;
    /** {item, weight}: UltimateFishHook.orespawn_fish and orespawn_lava_fish. */
    private static final Object[][] WATER_FISH = {{"blue_fish", 25}, {"pink_fish", 10}, {"rock_fish", 15}, {"wood_fish", 10}, {"grey_fish", 15}};
    private static final Object[][] LAVA_FISH = {{"sunspot_urchin", 25}, {"lava_eel", 10}, {"sun_fish", 15}, {"spark_fish", 10}, {"fire_fish", 15}};

    static void register(IEventBus bus) {
        var items = OreSpawn.ITEMS;
        // ItemGenericFish: a 1 in 4 chance of a second of Hunger.
        Object[][] fish = {{"green_fish", 3, 0.5f}, {"blue_fish", 4, 0.4f}, {"pink_fish", 4, 0.6f}, {"rock_fish", 3, 0.7f}, {"wood_fish", 5, 0.7f}, {"grey_fish", 5, 0.5f}};
        for (Object[] f : fish)
            items.registerItem((String) f[0], RawFish::new, p -> p.food(new FoodProperties.Builder().nutrition((Integer) f[1]).saturationModifier((Float) f[2]).build()));
        // ItemFireFish, ItemSunFish, ItemSparkFish: always edible, Fire Resistance for 60 s, 5 min and 5 s.
        Object[][] hot = {{"fire_fish", 4, 0.6f, 1200}, {"sun_fish", 6, 0.6f, 6000}, {"spark_fish", 1, 0.2f, 100}};
        for (Object[] f : hot)
            items.registerItem((String) f[0], p -> new ClassicFood.EffectFood(p, () -> List.of(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, (Integer) f[3], 0))),
                p -> p.food(new FoodProperties.Builder().nutrition((Integer) f[1]).saturationModifier((Float) f[2]).alwaysEdible().build()));
        SUNSPOT_URCHIN = items.registerItem("sunspot_urchin", UrchinItem::new);
        ROD = items.registerItem("ultimate_fishing_rod", UltimateRod::new, p -> p.durability(3000));
        TYPES.register(bus);
    }

    private static Item item(String path) {
        return BuiltInRegistries.ITEM.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("orespawn", path));
    }

    private static ItemStack pick(Object[][] table, RandomSource random) {
        int total = 0;
        for (Object[] e : table) total += (Integer) e[1];
        int roll = random.nextInt(total);
        for (Object[] e : table) if ((roll -= (Integer) e[1]) < 0) return new ItemStack(item((String) e[0]));
        return ItemStack.EMPTY;
    }

    static final class RawFish extends Item {
        RawFish(Properties p) { super(p); }
        @Override public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
            if (!level.isClientSide() && level.getRandom().nextInt(4) == 1) entity.addEffect(new MobEffectInstance(MobEffects.HUNGER, 20, 0));
            return super.finishUsingItem(stack, level, entity);
        }
    }

    /** With the Ultimate Fishing Rod, half of the fish caught in water are OreSpawn fish. */
    @SubscribeEvent
    static void onFished(ItemFishedEvent event) {
        var hook = event.getHookEntity();
        var player = hook.getPlayerOwner();
        if (player == null || !(player.getMainHandItem().is(ROD.get()) || player.getOffhandItem().is(ROD.get()))) return;
        var drops = event.getDrops();
        for (int i = 0; i < drops.size(); i++)
            if (drops.get(i).is(ItemTags.FISHES) && hook.getRandom().nextFloat() >= 0.5f) drops.set(i, pick(WATER_FISH, hook.getRandom()));
    }

    static final class UltimateRod extends FishingRodItem {
        UltimateRod(Properties p) { super(p); }
        @Override public InteractionResult use(Level level, Player player, InteractionHand hand) {
            ItemStack rod = player.getItemInHand(hand);
            var bobbers = level.getEntitiesOfClass(LavaBobber.class, player.getBoundingBox().inflate(48), b -> b.getOwner() == player);
            if (!bobbers.isEmpty()) {
                if (level instanceof ServerLevel server) for (var bobber : bobbers) {
                    if (bobber.reelIn(server, player)) rod.hurtAndBreak(1, player, hand);
                }
                player.swing(hand);
                return InteractionResult.SUCCESS;
            }
            if (player.fishing == null) {
                Vec3 eye = player.getEyePosition();
                var hit = level.clip(new ClipContext(eye, eye.add(player.getLookAngle().scale(24)), ClipContext.Block.OUTLINE, ClipContext.Fluid.ANY, player));
                if (hit.getType() == HitResult.Type.BLOCK && level.getFluidState(hit.getBlockPos()).is(FluidTags.LAVA)) {
                    level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.FISHING_BOBBER_THROW, SoundSource.NEUTRAL,
                        0.5f, 0.4f / (level.getRandom().nextFloat() * 0.4f + 0.8f));
                    if (level instanceof ServerLevel) {
                        BlockPos pos = hit.getBlockPos();
                        level.addFreshEntity(new LavaBobber(level, player, pos.getX() + 0.5, pos.getY() + 0.9, pos.getZ() + 0.5));
                    }
                    player.swing(hand);
                    return InteractionResult.SUCCESS;
                }
            }
            return super.use(level, player, hand);
        }
    }

    /** Sits on lava; after 5 to 30 s a fish bites for one to two seconds. */
    static final class LavaBobber extends ThrowableItemProjectile {
        private int wait = -1, bite;
        LavaBobber(EntityType<? extends LavaBobber> type, Level level) { super(type, level); }
        @SuppressWarnings({"unchecked", "rawtypes"})
        LavaBobber(Level level, Player owner, double x, double y, double z) {
            super((EntityType) LAVA_BOBBER.get(), x, y, z, level, new ItemStack(Items.MAGMA_CREAM));
            setOwner(owner);
        }
        @Override protected Item getDefaultItem() { return Items.MAGMA_CREAM; }
        @Override protected double getDefaultGravity() { return 0; }
        @Override public void tick() {
            setDeltaMovement(Vec3.ZERO);
            super.tick();
            if (!(level() instanceof ServerLevel server)) return;
            var owner = getOwner();
            if (owner == null || !owner.isAlive() || owner.distanceToSqr(this) > 48 * 48 || !(owner instanceof Player p)
                || !(p.getMainHandItem().is(ROD.get()) || p.getOffhandItem().is(ROD.get())) || !level().getFluidState(blockPosition()).is(FluidTags.LAVA)) {
                discard();
                return;
            }
            if (wait < 0) wait = Mth(100, 600);
            if (bite > 0) {
                if (--bite == 0) wait = Mth(100, 600);
                return;
            }
            if (--wait <= 0) {
                bite = Mth(20, 40);
                server.sendParticles(ParticleTypes.LAVA, getX(), getY(), getZ(), 6, 0.1, 0, 0.1, 0);
                playSound(SoundEvents.FISHING_BOBBER_SPLASH, 0.25f, 1 + (random.nextFloat() - random.nextFloat()) * 0.4f);
            } else if (wait < 40 && random.nextInt(4) == 0) {
                server.sendParticles(ParticleTypes.SMOKE, getX() + random.nextGaussian() * 0.3, getY(), getZ() + random.nextGaussian() * 0.3, 1, 0, 0, 0, 0);
            }
        }
        private int Mth(int min, int max) { return min + random.nextInt(max - min + 1); }
        @Override protected void onHitEntity(EntityHitResult hit) {}
        @Override protected void onHitBlock(BlockHitResult hit) {}

        /** True if something was caught. */
        boolean reelIn(ServerLevel level, Player player) {
            boolean caught = bite > 0;
            if (caught) {
                var item = new ItemEntity(level, getX(), getY(), getZ(), ClassicFish.pick(LAVA_FISH, random));
                double dx = player.getX() - getX(), dy = player.getY() - getY(), dz = player.getZ() - getZ();
                item.setDeltaMovement(dx * 0.1, dy * 0.1 + Math.sqrt(Math.sqrt(dx * dx + dy * dy + dz * dz)) * 0.08, dz * 0.1);
                item.setInvulnerable(true);
                level.addFreshEntity(item);
                level.addFreshEntity(new ExperienceOrb(level, player.getX(), player.getY() + 0.5, player.getZ() + 0.5, random.nextInt(6) + 1));
            }
            discard();
            return caught;
        }
    }

    static final class UrchinItem extends Item implements ProjectileItem {
        UrchinItem(Properties p) { super(p); }
        @Override public InteractionResult use(Level level, Player player, InteractionHand hand) {
            var stack = player.getItemInHand(hand);
            level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.ARROW_SHOOT, SoundSource.PLAYERS,
                0.5f, 0.4f / (level.getRandom().nextFloat() * 0.4f + 0.8f));
            if (level instanceof ServerLevel) {
                var shot = new SunspotUrchin(player, level);
                shot.shootFromRotation(player, player.getXRot(), player.getYRot(), 0, 1.5f, 1);
                level.addFreshEntity(shot);
            }
            stack.consume(1, player);
            return InteractionResult.SUCCESS;
        }
        @Override public Projectile asProjectile(Level level, Position pos, ItemStack stack, Direction direction) {
            return new SunspotUrchin(level, pos.x(), pos.y(), pos.z());
        }
    }

    /** SunspotUrchin: burns as it flies; 3 damage (6 to creepers) and 5 s of fire, never to players; lights fire where it lands. */
    static final class SunspotUrchin extends ThrowableItemProjectile {
        SunspotUrchin(EntityType<? extends SunspotUrchin> type, Level level) { super(type, level); }
        @SuppressWarnings({"unchecked", "rawtypes"})
        SunspotUrchin(LivingEntity owner, Level level) { super((EntityType) SUNSPOT_URCHIN_SHOT.get(), owner, level, new ItemStack(SUNSPOT_URCHIN.get())); }
        @SuppressWarnings({"unchecked", "rawtypes"})
        SunspotUrchin(Level level, double x, double y, double z) { super((EntityType) SUNSPOT_URCHIN_SHOT.get(), x, y, z, level, new ItemStack(SUNSPOT_URCHIN.get())); }
        @Override protected Item getDefaultItem() { return SUNSPOT_URCHIN.get(); }
        @Override public void tick() {
            super.tick();
            if (level().isClientSide()) level().addParticle(ParticleTypes.FLAME, getX(), getY(), getZ(), 0, 0, 0);
        }
        @Override protected void onHitEntity(EntityHitResult hit) {
            super.onHitEntity(hit);
            var target = hit.getEntity();
            if (!(level() instanceof ServerLevel server) || target instanceof Player) return;
            target.hurtServer(server, damageSources().thrown(this, getOwner()), target instanceof Creeper ? 6 : 3);
            if (!target.fireImmune()) target.igniteForSeconds(5);
        }
        @Override protected void onHitBlock(BlockHitResult hit) {
            super.onHitBlock(hit);
            BlockPos pos = hit.getBlockPos().relative(hit.getDirection());
            if (level() instanceof ServerLevel server && server.isEmptyBlock(pos))
                server.setBlock(pos, BaseFireBlock.getState(server, pos), 11);
        }
        @Override protected void onHit(HitResult hit) {
            super.onHit(hit);
            if (level() instanceof ServerLevel server) {
                server.sendParticles(ParticleTypes.SMOKE, getX(), getY(), getZ(), 5, 0.3, 0.3, 0.3, 0.02);
                discard();
            }
        }
    }
}
