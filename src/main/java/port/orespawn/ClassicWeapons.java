package port.orespawn;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ProjectileItem;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * Classic special swords (NightmareSword, PoisonSword, EmeraldSword as Rose Sword, RatSword, FairySword), the Acid
 * thrown item, and the crystallized blocks that release rats, fairies or termites when mined (OreBasicStone).
 */
@EventBusSubscriber(modid = "orespawn")
final class ClassicWeapons {
    private ClassicWeapons() {}

    private static final DeferredRegister<EntityType<?>> TYPES = DeferredRegister.create(Registries.ENTITY_TYPE, "orespawn");
    static final DeferredHolder<EntityType<?>, EntityType<AcidBall>> ACID_BALL = TYPES.register("acid", key ->
        EntityType.Builder.<AcidBall>of(AcidBall::new, MobCategory.MISC).sized(0.25f, 0.25f)
            .clientTrackingRange(5).build(ResourceKey.create(Registries.ENTITY_TYPE, key)));
    static DeferredItem<Item> ACID;

    private static TagKey<Item> repairs(String name) {
        return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("orespawn", "repairs_" + name));
    }

    static void register(IEventBus bus) {
        var items = OreSpawn.ITEMS;
        // Classic WeaponStats: Nightmare (3, 1800, 12, 26, 60) and Emerald (3, 1300, 10, 6, 75); the swords set their own uses.
        ToolMaterial nightmare = new ToolMaterial(ToolMaterial.DIAMOND.incorrectBlocksForDrops(), 1800, 12, 26, 60, repairs("nightmare"));
        ToolMaterial emerald = new ToolMaterial(ToolMaterial.DIAMOND.incorrectBlocksForDrops(), 1300, 10, 6, 75, repairs("emerald"));
        items.registerSimpleItem("nightmare_sword", p -> p.sword(nightmare, 3, -2.4f).durability(1200));
        items.registerItem("poison_sword", PoisonSword::new, p -> p.sword(emerald, 3, -2.4f).durability(1300));
        items.registerSimpleItem("rose_sword", p -> p.sword(emerald, 3, -2.4f).durability(1300));
        items.registerItem("rat_sword", p -> new SummonSword(p, "rat", 6), p -> p.sword(emerald, 3, -2.4f).durability(1300));
        items.registerItem("fairy_sword", p -> new SummonSword(p, "fairy", 3), p -> p.sword(emerald, 3, -2.4f).durability(1300));
        ACID = items.registerItem("acid", AcidItem::new);
        // Crystallized rats and fairies (crystal dimension) and the termite troll block (overworld): stone-like, and
        // mining one by hand releases 1-10 rats, 1-6 fairies or 15-20 termites.
        Object[][] trolls = {{"crystal_rat", "rat", 1, 10}, {"crystal_fairy", "fairy", 1, 6}, {"termite_troll", "termite", 15, 6}};
        for (Object[] t : trolls) {
            String species = (String) t[1];
            int base = (Integer) t[2], spread = (Integer) t[3];
            items.registerSimpleBlockItem(OreSpawn.BLOCKS.registerBlock((String) t[0], p -> new TrollBlock(p, species, base, spread),
                p -> p.strength(2.5f, 14f).requiresCorrectToolForDrops()));
        }
        TYPES.register(bus);
        bus.addListener((FMLCommonSetupEvent event) -> event.enqueueWork(() -> DispenserBlock.registerProjectileBehavior(ACID.get())));
    }

    private static boolean is(ItemStack stack, String path) {
        var id = BuiltInRegistries.ITEM.getKey(stack.getItem());
        return id.getNamespace().equals("orespawn") && id.getPath().equals(path);
    }

    /** Built-in enchantments the classic swords put back whenever they are missing. */
    @SubscribeEvent
    static void onPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (!(player.level() instanceof ServerLevel level) || player.tickCount % 20 != 0) return;
        var inventory = player.getInventory();
        for (int i = 0; i < inventory.getContainerSize(); i++) {
            ItemStack stack = inventory.getItem(i);
            if (is(stack, "nightmare_sword")) enchant(level, stack, "knockback", new Object[]{"sharpness", 1, "knockback", 3, "fire_aspect", 1});
            else if (is(stack, "poison_sword")) enchant(level, stack, "sharpness", new Object[]{"sharpness", 1});
        }
    }

    private static void enchant(ServerLevel level, ItemStack stack, String check, Object[] levels) {
        var lookup = level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT);
        var probe = lookup.get(ResourceKey.create(Registries.ENCHANTMENT, Identifier.withDefaultNamespace(check)));
        if (probe.isEmpty() || EnchantmentHelper.getItemEnchantmentLevel(probe.get(), stack) > 0) return;
        EnchantmentHelper.updateEnchantments(stack, e -> {
            for (int i = 0; i < levels.length; i += 2) {
                int lvl = (Integer) levels[i + 1];
                lookup.get(ResourceKey.create(Registries.ENCHANTMENT, Identifier.withDefaultNamespace((String) levels[i])))
                    .ifPresent(h -> e.set(h, lvl));
            }
        });
    }

    /** PoisonSword: each hit adds 10-19 s each of Poison, Wither and Weakness. */
    static final class PoisonSword extends Item {
        PoisonSword(Properties p) { super(p); }
        @Override public void postHurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
            var r = target.getRandom();
            target.addEffect(new MobEffectInstance(MobEffects.POISON, (10 + r.nextInt(10)) * 20, 0));
            target.addEffect(new MobEffectInstance(MobEffects.WITHER, (10 + r.nextInt(10)) * 20, 0));
            target.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, (10 + r.nextInt(10)) * 20, 0));
            super.postHurtEnemy(stack, target, attacker);
        }
    }

    /** RatSword and FairySword: each hit calls up 1-6 rats or 1-3 fairies that belong to the player. */
    static final class SummonSword extends Item {
        private final String species;
        private final int most;
        SummonSword(Properties p, String species, int most) { super(p); this.species = species; this.most = most; }
        @Override public void postHurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
            if (target.level() instanceof ServerLevel level) {
                var r = level.getRandom();
                int n = 1 + r.nextInt(most);
                for (int i = 0; i < n; i++) {
                    Entity e = Creatures.SPECIES.get(species).type().get().create(level, EntitySpawnReason.MOB_SUMMONED);
                    if (e == null) continue;
                    e.snapTo(target.getX() + (r.nextFloat() - r.nextFloat()) * 0.5, target.getY() + r.nextFloat() + 0.01,
                        target.getZ() + (r.nextFloat() - r.nextFloat()) * 0.5, r.nextFloat() * 360, 0);
                    if (attacker instanceof Player player) {
                        if (e instanceof ClassicCritters.Rat rat) rat.setOwner(player);
                        if (e instanceof ClassicFoes.Fairy fairy) fairy.setOwner(player);
                    }
                    level.addFreshEntity(e);
                }
            }
            super.postHurtEnemy(stack, target, attacker);
        }
    }

    static final class TrollBlock extends Block {
        private final String species;
        private final int base, spread;
        TrollBlock(Properties p, String species, int base, int spread) { super(p); this.species = species; this.base = base; this.spread = spread; }
        @Override public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
            if (level instanceof ServerLevel server && !player.isCreative()) {
                var r = server.getRandom();
                int n = base + r.nextInt(spread);
                for (int i = 0; i < n; i++) {
                    Entity e = Creatures.SPECIES.get(species).type().get().create(server, EntitySpawnReason.TRIGGERED);
                    if (e == null) continue;
                    e.snapTo(pos.getX() + 0.5 + (r.nextFloat() - r.nextFloat()) * 0.2, pos.getY() + 0.01,
                        pos.getZ() + 0.5 + (r.nextFloat() - r.nextFloat()) * 0.2, r.nextFloat() * 360, 0);
                    server.addFreshEntity(e);
                }
            }
            return super.playerWillDestroy(level, pos, state, player);
        }
    }

    static final class AcidItem extends Item implements ProjectileItem {
        AcidItem(Properties p) { super(p); }
        @Override public InteractionResult use(Level level, Player player, InteractionHand hand) {
            var stack = player.getItemInHand(hand);
            level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.ARROW_SHOOT, SoundSource.PLAYERS, 3, 1);
            if (level instanceof ServerLevel) {
                var acid = new AcidBall(player, level);
                acid.shootFromRotation(player, player.getXRot(), player.getYRot(), 0, 1.5f, 1);
                level.addFreshEntity(acid);
            }
            stack.consume(1, player);
            return InteractionResult.SUCCESS;
        }
        @Override public Projectile asProjectile(Level level, Position pos, ItemStack stack, Direction direction) {
            return new AcidBall(level, pos.x(), pos.y(), pos.z());
        }
    }

    /** Acid (a LaserBall with is_acid set): 16 damage and a second of fire; Jumpy Bugs and Spit Bugs are immune. */
    static final class AcidBall extends ThrowableItemProjectile {
        AcidBall(EntityType<? extends AcidBall> type, Level level) { super(type, level); }
        @SuppressWarnings({"unchecked", "rawtypes"})
        AcidBall(LivingEntity owner, Level level) { super((EntityType) ACID_BALL.get(), owner, level, new ItemStack(ACID.get())); }
        @SuppressWarnings({"unchecked", "rawtypes"})
        AcidBall(Level level, double x, double y, double z) { super((EntityType) ACID_BALL.get(), x, y, z, level, new ItemStack(ACID.get())); }
        @Override protected Item getDefaultItem() { return ACID.get(); }
        @Override protected double getDefaultGravity() { return 0; }
        @Override public void tick() {
            super.tick();
            if (tickCount > 200 && !level().isClientSide()) discard();
        }
        @Override protected void onHitEntity(EntityHitResult hit) {
            super.onHitEntity(hit);
            var target = hit.getEntity();
            if (!(level() instanceof ServerLevel server) || target == getOwner() || target instanceof JumpyBug || target instanceof SpitBug) return;
            target.hurtServer(server, damageSources().thrown(this, getOwner()), 16);
            target.igniteForSeconds(1);
        }
        @Override protected void onHit(HitResult hit) {
            super.onHit(hit);
            if (!level().isClientSide()) discard();
        }
    }
}
