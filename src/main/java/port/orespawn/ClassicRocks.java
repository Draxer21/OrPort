package port.orespawn;

import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ProjectileItem;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * The twelve classic rocks (ItemRock, EntityThrownRock, RockBase) and the Ice Ball (ItemIceBall, IceBall).
 * A rock thrown at a mob hits hard and adds its effect; thrown at a block it shatters glass around it and drops back.
 * Used on the ground it is placed there, and rocks lie around on grass, sand and crystal grass (OreSpawnWorld.addRocks).
 * Adapted: the placed rock was a tiny living entity; here it is a small block that pops off when hit.
 */
final class ClassicRocks {
    private ClassicRocks() {}

    /** Classic rock_type order 1..12: id, damage, knockback, lift. */
    record Kind(String id, float damage, double knock, double lift) {}
    static final Kind[] KINDS = {
        new Kind("small_rock", 2, 0.1, 0.025), new Kind("rock", 5, 0.2, 0.025), new Kind("flame_rock", 5, 0.2, 0.025),
        new Kind("poison_rock", 5, 0.2, 0.025), new Kind("slowness_rock", 10, 0.1, 0.025), new Kind("weakness_rock", 20, 0.2, 0.025),
        new Kind("painful_rock", 40, 0.2, 0.025), new Kind("explosive_rock", 40, 0.5, 0.055), new Kind("flame_crystal", 150, 0.2, 0.025),
        new Kind("poison_crystal", 150, 0.2, 0.025), new Kind("slowness_crystal", 150, 0.2, 0.025), new Kind("explosive_crystal", 250, 0.2, 0.025)};
    static final Map<String, Integer> TYPE = new LinkedHashMap<>();
    static final Map<Integer, DeferredItem<Item>> ITEMS = new LinkedHashMap<>();
    static final Map<Integer, net.neoforged.neoforge.registries.DeferredBlock<Block>> BLOCKS = new LinkedHashMap<>();
    static DeferredItem<Item> ICE_BALL;

    private static final DeferredRegister<EntityType<?>> TYPES = DeferredRegister.create(Registries.ENTITY_TYPE, "orespawn");
    private static final DeferredRegister<Feature<?>> FEATURES = DeferredRegister.create(Registries.FEATURE, "orespawn");
    @SuppressWarnings({"unchecked", "rawtypes"})
    static final DeferredHolder<EntityType<?>, EntityType<ThrownRock>> THROWN_ROCK = TYPES.register("thrown_rock", key ->
        EntityType.Builder.<ThrownRock>of(ThrownRock::new, MobCategory.MISC).sized(0.25f, 0.25f)
            .clientTrackingRange(4).updateInterval(10).build(ResourceKey.create(Registries.ENTITY_TYPE, key)));
    static final DeferredHolder<EntityType<?>, EntityType<IceBall>> ICE_BALL_SHOT = TYPES.register("ice_ball", key ->
        EntityType.Builder.<IceBall>of(IceBall::new, MobCategory.MISC).sized(0.25f, 0.25f)
            .clientTrackingRange(5).build(ResourceKey.create(Registries.ENTITY_TYPE, key)));

    static void register(IEventBus bus) {
        for (int i = 0; i < KINDS.length; i++) {
            int type = i + 1;
            String id = KINDS[i].id();
            TYPE.put(id, type);
            BLOCKS.put(type, OreSpawn.BLOCKS.registerBlock(id, p -> new RockBlock(p), p -> p.instabreak().noCollision()
                .noOcclusion().sound(type >= 9 ? SoundType.AMETHYST : SoundType.STONE).pushReaction(net.minecraft.world.level.material.PushReaction.DESTROY)));
            ITEMS.put(type, OreSpawn.ITEMS.registerItem(id, p -> new RockItem(p, type)));
        }
        ICE_BALL = OreSpawn.ITEMS.registerItem("ice_ball", IceBallItem::new);
        FEATURES.register("rocks", RockFeature::new);
        TYPES.register(bus);
        FEATURES.register(bus);
        bus.addListener((FMLCommonSetupEvent event) -> event.enqueueWork(() -> {
            ITEMS.values().forEach(item -> DispenserBlock.registerProjectileBehavior(item.get()));
            DispenserBlock.registerProjectileBehavior(ICE_BALL.get());
        }));
    }

    static int typeOf(ItemStack stack) {
        var id = BuiltInRegistries.ITEM.getKey(stack.getItem());
        return id.getNamespace().equals("orespawn") ? TYPE.getOrDefault(id.getPath(), 0) : 0;
    }

    /** A rock lying on the ground: breaks at a touch and drops its item (loot table). */
    static final class RockBlock extends Block {
        private static final VoxelShape SHAPE = Block.box(4, 0, 4, 12, 2, 12);
        RockBlock(Properties p) { super(p); }
        @Override protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) { return SHAPE; }
        @Override protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
            return level.getBlockState(pos.below()).isFaceSturdy(level, pos.below(), Direction.UP);
        }
        @Override protected BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess ticks, BlockPos pos,
                                                   Direction direction, BlockPos neighborPos, BlockState neighbor, RandomSource random) {
            return direction == Direction.DOWN && !canSurvive(state, level, pos) ? Blocks.AIR.defaultBlockState()
                : super.updateShape(state, level, ticks, pos, direction, neighborPos, neighbor, random);
        }
    }

    static final class RockItem extends Item implements ProjectileItem {
        final int type;
        RockItem(Properties p, int type) { super(p); this.type = type; }
        @Override public InteractionResult use(Level level, Player player, InteractionHand hand) {
            var stack = player.getItemInHand(hand);
            level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.ARROW_SHOOT, SoundSource.PLAYERS,
                0.5f, 0.4f / (level.getRandom().nextFloat() * 0.4f + 0.8f));
            if (level instanceof ServerLevel) {
                var rock = new ThrownRock(player, level, stack.copyWithCount(1));
                rock.shootFromRotation(player, player.getXRot(), player.getYRot(), 0, 1.5f, 1);
                level.addFreshEntity(rock);
            }
            stack.consume(1, player);
            return InteractionResult.SUCCESS;
        }
        /** Used on a block: the rock is set down on top of it. */
        @Override public InteractionResult useOn(UseOnContext context) {
            Level level = context.getLevel();
            BlockPos pos = context.getClickedPos().above();
            BlockState rock = BLOCKS.get(type).get().defaultBlockState();
            if (!level.getBlockState(pos).canBeReplaced() || !rock.canSurvive(level, pos)) return InteractionResult.PASS;
            if (!level.isClientSide()) {
                level.setBlock(pos, rock, 3);
                level.playSound(null, pos, SoundEvents.STONE_PLACE, SoundSource.BLOCKS, 0.75f, 1.2f);
            }
            if (context.getPlayer() != null) context.getItemInHand().consume(1, context.getPlayer());
            return InteractionResult.SUCCESS;
        }
        @Override public Projectile asProjectile(Level level, Position pos, ItemStack stack, Direction direction) {
            return new ThrownRock(level, pos.x(), pos.y(), pos.z(), stack.copyWithCount(1));
        }
    }

    static final class ThrownRock extends ThrowableItemProjectile {
        ThrownRock(EntityType<? extends ThrownRock> type, Level level) { super(type, level); }
        @SuppressWarnings({"unchecked", "rawtypes"})
        ThrownRock(LivingEntity owner, Level level, ItemStack stack) { super((EntityType) THROWN_ROCK.get(), owner, level, stack); }
        @SuppressWarnings({"unchecked", "rawtypes"})
        ThrownRock(Level level, double x, double y, double z, ItemStack stack) { super((EntityType) THROWN_ROCK.get(), x, y, z, level, stack); }
        @Override protected Item getDefaultItem() { return ITEMS.get(1).get(); }

        @Override public void tick() {
            super.tick();
            if (tickCount > 1000 && !level().isClientSide()) { discard(); return; }
            // Skipping stones: a fast, shallow throw bounces off water.
            var v = getDeltaMovement();
            if (level().getFluidState(blockPosition()).is(Fluids.WATER) && v.y < -0.15 && v.y > -0.55 && v.x * v.x + v.z * v.z > 0.5)
                setDeltaMovement(v.x * 0.75, -v.y * 0.75, v.z * 0.75);
        }

        @Override protected void onHitEntity(EntityHitResult hit) {
            super.onHitEntity(hit);
            var target = hit.getEntity();
            var owner = getOwner();
            int type = typeOf(getItem());
            if (!(level() instanceof ServerLevel server) || owner == null || target == owner || type == 0) return;
            Kind kind = KINDS[type - 1];
            var source = owner instanceof Player player ? damageSources().playerAttack(player) : damageSources().thrown(this, owner);
            target.hurtServer(server, source, kind.damage());
            double angle = Math.atan2(target.getZ() - owner.getZ(), target.getX() - owner.getX());
            target.push(Math.cos(angle) * kind.knock(), target.isAlive() ? kind.lift() : kind.lift() * 2, Math.sin(angle) * kind.knock());
            if (type == 3) target.igniteForSeconds(20);
            if (type == 9) target.igniteForSeconds(50);
            if (target instanceof LivingEntity living) {
                if (type == 4) living.addEffect(new MobEffectInstance(MobEffects.POISON, 100, 0));
                if (type == 5) living.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 100, 0));
                if (type == 10) living.addEffect(new MobEffectInstance(MobEffects.POISON, 200, 0));
                if (type == 11) living.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 200, 0));
                if (type == 6 || type >= 9) living.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 100, 0));
            }
            if (type == 8 || type == 12)
                server.explode(null, target.getX(), target.getY() + 0.25, target.getZ(), type == 8 ? 2.1f : 5.1f, true, Level.ExplosionInteraction.MOB);
        }

        @Override protected void onHitBlock(BlockHitResult hit) {
            super.onHitBlock(hit);
            if (!(level() instanceof ServerLevel server)) return;
            boolean played = false;
            for (BlockPos p : BlockPos.betweenClosed(hit.getBlockPos().offset(-1, -1, -1), hit.getBlockPos().offset(1, 1, 1))) {
                var state = server.getBlockState(p);
                if (!state.is(Blocks.GLASS) && !state.is(Blocks.GLASS_PANE)) continue;
                server.setBlock(p, Blocks.AIR.defaultBlockState(), 3);
                if (!played) server.playSound(null, p, SoundEvents.GLASS_BREAK, SoundSource.BLOCKS, 1, 1);
                played = true;
            }
            spawnAtLocation(server, getItem().copyWithCount(1));
        }

        @Override protected void onHit(HitResult hit) {
            super.onHit(hit);
            if (!level().isClientSide()) discard();
        }
    }

    static final class IceBallItem extends Item implements ProjectileItem {
        IceBallItem(Properties p) { super(p); }
        @Override public InteractionResult use(Level level, Player player, InteractionHand hand) {
            var stack = player.getItemInHand(hand);
            level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.ARROW_SHOOT, SoundSource.PLAYERS, 3, 1);
            if (level instanceof ServerLevel) {
                var ball = new IceBall(player, level);
                ball.shootFromRotation(player, player.getXRot(), player.getYRot(), 0, 1.5f, 1);
                level.addFreshEntity(ball);
            }
            stack.consume(1, player);
            return InteractionResult.SUCCESS;
        }
        @Override public Projectile asProjectile(Level level, Position pos, ItemStack stack, Direction direction) {
            return new IceBall(level, pos.x(), pos.y(), pos.z());
        }
    }

    /** IceBall (a LaserBall with is_iceball set): 16 damage, then a small explosion, no fire. */
    static final class IceBall extends ThrowableItemProjectile {
        IceBall(EntityType<? extends IceBall> type, Level level) { super(type, level); }
        @SuppressWarnings({"unchecked", "rawtypes"})
        IceBall(LivingEntity owner, Level level) { super((EntityType) ICE_BALL_SHOT.get(), owner, level, new ItemStack(ICE_BALL.get())); }
        @SuppressWarnings({"unchecked", "rawtypes"})
        IceBall(Level level, double x, double y, double z) { super((EntityType) ICE_BALL_SHOT.get(), x, y, z, level, new ItemStack(ICE_BALL.get())); }
        @Override protected Item getDefaultItem() { return ICE_BALL.get(); }
        @Override protected double getDefaultGravity() { return 0; }
        @Override public void tick() {
            super.tick();
            if (tickCount > 200 && !level().isClientSide()) discard();
            if (level().isClientSide()) for (int i = 0; i < 2; i++)
                level().addParticle(ParticleTypes.FIREWORK, getX(), getY(), getZ(), random.nextGaussian() / 20, random.nextGaussian() / 20, random.nextGaussian() / 20);
        }
        @Override protected void onHitEntity(EntityHitResult hit) {
            super.onHitEntity(hit);
            if (level() instanceof ServerLevel server && hit.getEntity() != getOwner())
                hit.getEntity().hurtServer(server, damageSources().thrown(this, getOwner()), 16);
        }
        @Override protected void onHit(HitResult hit) {
            super.onHit(hit);
            if (level() instanceof ServerLevel server) {
                server.sendParticles(ParticleTypes.LARGE_SMOKE, getX(), getY(), getZ(), 10, 0.5, 0.5, 0.5, 0.02);
                server.explode(this, getX(), getY(), getZ(), 3, false, Level.ExplosionInteraction.MOB);
                discard();
            }
        }
    }

    /**
     * OreSpawnWorld.addRocks / addD4Rocks: in one chunk out of five (seven in the Danger dimension), 3 to 12 rocks on
     * grass, sand or crystal grass. Most are small rocks; rarer kinds override in the classic order. The crystal
     * dimension only has crystals.
     */
    static final class RockFeature extends Feature<NoneFeatureConfiguration> {
        RockFeature() { super(NoneFeatureConfiguration.CODEC); }
        @Override public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
            WorldGenLevel level = context.level();
            RandomSource random = context.random();
            String dim = level.getLevel().dimension().identifier().toString();
            boolean danger = dim.equals("orespawn:danger"), crystal = dim.equals("orespawn:crystal");
            if (random.nextInt(danger ? 7 : 5) != 0) return false;
            if (crystal && random.nextInt(4) != 1) return false;
            BlockPos origin = context.origin();
            int cx = origin.getX() & ~15, cz = origin.getZ() & ~15;
            int count = 3 + random.nextInt(10);
            boolean placed = false;
            for (int i = 0; i < count; i++) {
                int x = cx + random.nextInt(16), z = cz + random.nextInt(16);
                int y = level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, x, z);
                BlockPos pos = new BlockPos(x, y, z);
                var ground = level.getBlockState(pos.below());
                boolean ok = ground.is(Blocks.GRASS_BLOCK) || !danger && (ground.is(Blocks.SAND)
                    || BuiltInRegistries.BLOCK.getKey(ground.getBlock()).toString().equals("orespawn:crystal_grass"));
                if (!ok || !level.isEmptyBlock(pos) || !danger && (y <= 40 || y > 110)) continue;
                level.setBlock(pos, BLOCKS.get(pick(random, crystal)).get().defaultBlockState(), 2);
                placed = true;
            }
            return placed;
        }

        private static int pick(RandomSource random, boolean crystal) {
            if (crystal) {
                int t = 9;
                if (random.nextInt(3) == 0) t = 10;
                if (random.nextInt(5) == 0) t = 11;
                if (random.nextInt(10) == 0) t = 12;
                return t;
            }
            int t = 1;
            int[][] odds = {{10, 2}, {20, 3}, {30, 4}, {40, 5}, {50, 6}, {100, 7}, {200, 8}, {500, 9}, {500, 10}, {500, 11}, {1000, 12}};
            for (int[] o : odds) if (random.nextInt(o[0]) == 0) t = o[1];
            return t;
        }
    }
}
