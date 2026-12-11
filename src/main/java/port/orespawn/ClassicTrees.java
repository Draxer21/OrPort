package port.orespawn;

import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.TintedParticleLeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * Trees, saplings and flowers of OreSpawn 1.7.10: the apple, cherry and peach trees (ItemAppleSeed.makeTree) with
 * their fruit-dropping leaves (BlockAppleLeaves, BlockScaryLeaves), the experience tree (BlockExperiencePlant,
 * Trees.ExperienceTree, BlockExperienceLeaves), the four flowers that change at night (MyBlockFlower), the four crystal
 * flowers, the three crystal saplings and their trees (BlockCrystalPlant, BlockCrystalLeaves) and "Love" (MyLove).
 */
final class ClassicTrees {
    private ClassicTrees() {}

    private static final DeferredRegister<Feature<?>> FEATURES = DeferredRegister.create(Registries.FEATURE, "orespawn");

    static void register(IEventBus bus) {
        var items = OreSpawn.ITEMS;
        var blocks = OreSpawn.BLOCKS;
        // Leaves. Apple leaves turn into scary leaves at night in the danger dimension and back by day.
        for (String kind : new String[]{"apple", "cherry", "peach", "scary", "experience"})
            items.registerSimpleBlockItem(blocks.registerBlock("leaves_" + kind, p -> new FruitLeaves(p, kind),
                p -> p.strength(kind.equals("cherry") || kind.equals("peach") ? 0.15f : 0.2f).sound(SoundType.GRASS)
                    .randomTicks().noOcclusion().isValidSpawn((s, l, pos, t) -> false).isSuffocating((s, l, pos) -> false)
                    .isViewBlocking((s, l, pos) -> false)));
        for (String kind : new String[]{"crystal_leaves_2", "crystal_leaves_3"})
            items.registerSimpleBlockItem(blocks.registerBlock(kind, p -> new FruitLeaves(p, kind),
                p -> p.strength(0.25f).sound(SoundType.GRASS).randomTicks().noOcclusion()
                    .isValidSpawn((s, l, pos, t) -> false).isSuffocating((s, l, pos) -> false).isViewBlocking((s, l, pos) -> false)));

        // Seeds: apple seeds (6 from an apple), cherry and peach pits; used on grass, dirt or farmland they grow a tree.
        for (String kind : new String[]{"apple", "cherry", "peach"})
            items.registerItem(kind + "_tree_seed", p -> new FruitSeed(p, kind), p -> p.stacksTo(16));
        items.registerSimpleItem("cherries", p -> p.food(food(3, 0.45f)));
        items.registerSimpleItem("peach", p -> p.food(food(4, 0.55f)));
        // "Love" (ItemSunFish 8, 0.95): dropped by a girlfriend hit with the rose sword on Valentine's Day.
        items.registerItem("heart", p -> new ClassicFood.EffectFood(p, () -> List.of(
                new MobEffectInstance(MobEffects.REGENERATION, 6000, 3), new MobEffectInstance(MobEffects.STRENGTH, 6000, 2),
                new MobEffectInstance(MobEffects.NIGHT_VISION, 6000, 2), new MobEffectInstance(MobEffects.RESISTANCE, 6000, 1),
                new MobEffectInstance(MobEffects.SPEED, 5000, 0), new MobEffectInstance(MobEffects.JUMP_BOOST, 5000, 0))),
            p -> p.food(new FoodProperties.Builder().nutrition(8).saturationModifier(0.95f).alwaysEdible().build()));

        // Experience tree: the seed plants a sapling that grows into the tree (1 in 10 per random tick).
        blocks.registerBlock("experience_sapling", p -> new GrowingPlant(p, "experience"),
            p -> p.noCollision().noOcclusion().randomTicks().instabreak().sound(SoundType.GRASS));
        items.registerItem("experience_tree_seed", ExperienceSeed::new, p -> p.stacksTo(1));

        // Crystal saplings (BlockCrystalPlant): 1 in 5 per random tick they grow into their tree.
        for (int i = 1; i <= 3; i++) {
            String kind = i == 1 ? "crystal_sapling" : "crystal_sapling_" + i;
            items.registerSimpleBlockItem(blocks.registerBlock(kind, p -> new GrowingPlant(p, kind),
                p -> p.noCollision().noOcclusion().randomTicks().instabreak().sound(SoundType.GRASS)));
        }
        // Flowers: pink becomes black and blue becomes scary at night; the crystal flowers stay as they are.
        for (String kind : new String[]{"flower_pink", "flower_blue", "flower_black", "flower_scary",
                "crystal_flower_red", "crystal_flower_green", "crystal_flower_blue", "crystal_flower_yellow"})
            items.registerSimpleBlockItem(blocks.registerBlock(kind, p -> new Flower(p, kind),
                p -> p.noCollision().noOcclusion().randomTicks().instabreak().sound(SoundType.GRASS)));

        FEATURES.register("fruit_trees", FruitTreeFeature::new);
        FEATURES.register("crystal_trees", CrystalTreeFeature::new);
        FEATURES.register("crystal_flowers", CrystalFlowerFeature::new);
        FEATURES.register(bus);
    }

    private static FoodProperties food(int nutrition, float saturation) {
        return new FoodProperties.Builder().nutrition(nutrition).saturationModifier(saturation).build();
    }
    static Block block(String id) { return ClassicFood.block(id); }
    static Item item(String id) { return ClassicFood.item(id); }

    private static boolean soil(BlockState s) {
        return s.is(Blocks.GRASS_BLOCK) || s.is(Blocks.DIRT) || s.is(Blocks.FARMLAND);
    }
    private static boolean danger(LevelReader level) {
        return level instanceof Level l && l.dimension().identifier().toString().equals("orespawn:danger");
    }
    /** Leaves placed by the generators: not persistent, so they tick and drop fruit; vanilla decay takes over. */
    private static BlockState leaves(String id) {
        return block(id).defaultBlockState().setValue(LeavesBlock.DISTANCE, 1);
    }
    private static void drop(Level level, BlockPos pos, Item item) {
        if (item != Items.AIR) Block.popResource(level, pos, new ItemStack(item));
    }

    /**
     * BlockAppleLeaves, BlockScaryLeaves, BlockExperienceLeaves and BlockCrystalLeaves. The classic leaves decayed
     * when no log was within 3 blocks; here the vanilla distance decay is kept. While attached, a random tick
     * drops fruit under them if there is air (1 in 20, or 1 in 100 in the danger dimension).
     */
    static final class FruitLeaves extends TintedParticleLeavesBlock {
        final String kind;
        FruitLeaves(Properties p, String kind) { super(0.01f, p); this.kind = kind; }

        @Override protected boolean isRandomlyTicking(BlockState state) { return !state.getValue(PERSISTENT); }

        @Override protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
            if (state.getValue(DISTANCE) >= 7) { super.randomTick(state, level, pos, random); return; }
            boolean danger = danger(level), night = !level.isBrightOutside();
            BlockPos below = pos.below();
            boolean airBelow = level.getBlockState(below).isAir();
            switch (kind) {
                case "apple" -> {
                    if (airBelow && random.nextInt(danger ? 100 : 20) == 3) fruit(level, below, random);
                    if (night && danger) swap(level, pos, state, "leaves_scary");
                }
                case "scary" -> { if (!night) swap(level, pos, state, "leaves_apple"); }
                case "cherry", "peach" -> { if (airBelow && random.nextInt(20) == 3) fruit(level, below, random); }
                case "experience" -> {
                    if (!night) return;
                    if (random.nextInt(65) == 1 && level.getBlockState(pos.above()).isAir()) drop(level, pos.above(2), Items.EXPERIENCE_BOTTLE);
                    if (random.nextInt(75) == 1 && airBelow) {
                        // EntityExpBottle thrown down: it breaks at once into experience.
                        level.levelEvent(2002, below, 0x7fff7f);
                        ExperienceOrb.award(level, Vec3.atCenterOf(below), 3 + random.nextInt(5) + random.nextInt(5));
                    }
                }
                default -> { if (airBelow && random.nextInt(danger ? 100 : 20) == 3) fruit(level, below, random); }
            }
        }

        private static void swap(ServerLevel level, BlockPos pos, BlockState state, String to) {
            level.setBlock(pos, block(to).defaultBlockState().setValue(DISTANCE, state.getValue(DISTANCE))
                .setValue(WATERLOGGED, state.getValue(WATERLOGGED)), 3);
        }

        /** The classic dropBlockAsItemWithChance of each kind. */
        void fruit(ServerLevel level, BlockPos pos, RandomSource random) {
            switch (kind) {
                case "apple" -> {
                    if (random.nextInt(25) == 1) drop(level, pos, Items.APPLE);
                    if (random.nextInt(500) == 2) drop(level, pos, Items.GOLDEN_APPLE);
                    if (random.nextInt(1000) == 3) drop(level, pos, Items.ENCHANTED_GOLDEN_APPLE);
                    if (random.nextInt(10000) == 4) drop(level, pos, item("magic_apple"));
                }
                case "cherry" -> { if (random.nextInt(25) == 1) drop(level, pos, item("cherries")); }
                case "peach" -> { if (random.nextInt(25) == 1) drop(level, pos, item("peach")); }
                default -> {
                    if (random.nextInt(100) == 1) drop(level, pos, item("crystal_apple"));
                    if (random.nextInt(50) == 1) drop(level, pos, item(switch (kind) {
                        case "crystal_leaves_2" -> "crystal_sapling_2";
                        case "crystal_leaves_3" -> "crystal_sapling_3";
                        default -> "crystal_sapling";
                    }));
                }
            }
        }

        @Override public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
            super.animateTick(state, level, pos, random);
            if (!kind.equals("experience") || level.isBrightOutside()) return;
            if (random.nextInt(200) == 1 && level.getBlockState(pos.above()).isAir())
                for (int i = 0; i < 10; i++) level.addParticle(ParticleTypes.FIREWORK, pos.getX() + 0.5, pos.getY() + 1.25, pos.getZ() + 0.5,
                    random.nextGaussian() * 0.1, Math.abs(random.nextGaussian()) * 0.1, random.nextGaussian() * 0.1);
            if (random.nextInt(40) == 1 && level.getBlockState(pos.below()).isAir())
                for (int i = 0; i < 4; i++) level.addParticle(ParticleTypes.FIREWORK, pos.getX() + 0.5, pos.getY() - 0.25, pos.getZ() + 0.5,
                    (random.nextFloat() - random.nextFloat()) * 0.1, -random.nextFloat() * 0.1, (random.nextFloat() - random.nextFloat()) * 0.1);
        }
    }

    /** MyBlockFlower: on grass, dirt, farmland or crystal grass. Pink/blue turn black/scary at night and back by day. */
    static final class Flower extends Block {
        private static final VoxelShape SHAPE = Block.box(4.8, 0, 4.8, 11.2, 9.6, 11.2);
        final String kind;
        Flower(Properties p, String kind) { super(p); this.kind = kind; }
        boolean crystal() { return kind.startsWith("crystal"); }
        @Override protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) { return SHAPE; }
        @Override protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
            var below = level.getBlockState(pos.below());
            return soil(below) || below.is(BlockTags.DIRT) || below.is(block("crystal_grass"));
        }
        @Override protected BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess ticks, BlockPos pos,
                Direction direction, BlockPos neighborPos, BlockState neighbor, RandomSource random) {
            return direction == Direction.DOWN && !canSurvive(state, level, pos) ? Blocks.AIR.defaultBlockState()
                : super.updateShape(state, level, ticks, pos, direction, neighborPos, neighbor, random);
        }
        @Override protected boolean isRandomlyTicking(BlockState state) { return !crystal(); }
        @Override protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
            boolean night = !level.isBrightOutside();
            String to = switch (kind) {
                case "flower_pink" -> night ? "flower_black" : null;
                case "flower_blue" -> night ? "flower_scary" : null;
                case "flower_black" -> night ? null : "flower_pink";
                case "flower_scary" -> night ? null : "flower_blue";
                default -> null;
            };
            if (to != null) level.setBlock(pos, block(to).defaultBlockState(), 2);
        }
    }

    /** BlockExperiencePlant and BlockCrystalPlant: reed-like saplings that turn into their tree. */
    static final class GrowingPlant extends Block {
        private static final VoxelShape SHAPE = Block.box(2, 0, 2, 14, 16, 14);
        final String kind;
        GrowingPlant(Properties p, String kind) { super(p); this.kind = kind; }
        @Override protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) { return SHAPE; }
        @Override protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
            var below = level.getBlockState(pos.below());
            return soil(below) || !kind.equals("experience") && below.is(block("crystal_grass"));
        }
        @Override protected BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess ticks, BlockPos pos,
                Direction direction, BlockPos neighborPos, BlockState neighbor, RandomSource random) {
            return direction == Direction.DOWN && !canSurvive(state, level, pos) ? Blocks.AIR.defaultBlockState()
                : super.updateShape(state, level, ticks, pos, direction, neighborPos, neighbor, random);
        }
        @Override protected boolean isRandomlyTicking(BlockState state) { return true; }
        @Override protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
            if (random.nextInt(kind.equals("experience") ? 10 : 5) != 1) return;
            grow(level, pos, random);
        }
        void grow(ServerLevel level, BlockPos pos, RandomSource random) {
            level.setBlock(pos, Blocks.AIR.defaultBlockState(), 2);
            switch (kind) {
                case "experience" -> experienceTree(level, random, pos.below());
                case "crystal_sapling" -> tallCrystalTree(level, random, pos, "crystal_leaves");
                case "crystal_sapling_2" -> scragglyCrystalTree(level, random, pos);
                default -> tallCrystalTree(level, random, pos, "crystal_leaves_3");
            }
        }
        @Override public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
            if (random.nextInt(kind.equals("experience") ? 20 : 30) != 1) return;
            for (int i = 0; i < (kind.equals("experience") ? 20 : 10); i++)
                level.addParticle(ParticleTypes.HAPPY_VILLAGER, pos.getX() + random.nextFloat(), pos.getY() + random.nextFloat(),
                    pos.getZ() + random.nextFloat(), 0, 0, 0);
        }
    }

    /** ItemAppleSeed: used on grass, dirt or farmland it grows the tree at once. */
    static final class FruitSeed extends Item {
        final String kind;
        FruitSeed(Properties p, String kind) { super(p); this.kind = kind; }
        @Override public InteractionResult useOn(UseOnContext context) {
            Level level = context.getLevel();
            BlockPos pos = context.getClickedPos();
            if (!soil(level.getBlockState(pos))) return InteractionResult.PASS;
            if (level instanceof ServerLevel server) {
                fruitTree(server, pos, "leaves_" + kind);
                if (context.getPlayer() == null || !context.getPlayer().getAbilities().instabuild) context.getItemInHand().shrink(1);
            }
            return InteractionResult.SUCCESS;
        }
    }

    /** ItemExperienceTreeSeed: plants the experience sapling on grass, dirt or farmland. */
    static final class ExperienceSeed extends Item {
        ExperienceSeed(Properties p) { super(p); }
        @Override public InteractionResult useOn(UseOnContext context) {
            Level level = context.getLevel();
            BlockPos pos = context.getClickedPos();
            if (!soil(level.getBlockState(pos)) || !level.getBlockState(pos.above()).canBeReplaced()) return InteractionResult.PASS;
            if (level instanceof ServerLevel server) {
                server.setBlock(pos.above(), block("experience_sapling").defaultBlockState(), 2);
                server.sendParticles(ParticleTypes.HAPPY_VILLAGER, pos.getX() + 0.5, pos.getY() + 1.5, pos.getZ() + 0.5, 10, 0.4, 0.4, 0.4, 0);
                server.playSound(null, pos, SoundEvents.GRASS_PLACE, SoundSource.BLOCKS, 1f, 1f);
                if (context.getPlayer() == null || !context.getPlayer().getAbilities().instabuild) context.getItemInHand().shrink(1);
            }
            return InteractionResult.SUCCESS;
        }
    }

    // ---- Generators (shared by the saplings/seeds and the world generation) ----

    private static final BlockState OAK = Blocks.OAK_LOG.defaultBlockState();

    private static void put(WorldGenLevel level, BlockPos pos, BlockState state) {
        if (level.isOutsideBuildHeight(pos)) return;
        level.setBlock(pos, state, 2);
    }
    private static void leafIfAir(WorldGenLevel level, BlockPos pos, BlockState leaf) {
        if (!level.isOutsideBuildHeight(pos) && level.isEmptyBlock(pos)) level.setBlock(pos, leaf, 2);
    }

    /** ItemAppleSeed.makeTree: base is the soil block; trunk, two layers of cross branches and a square crown. */
    static void fruitTree(WorldGenLevel level, BlockPos base, String leafId) {
        if (!soil(level.getBlockState(base))) return;
        int h1 = 12, h2 = 6, h3 = 9, h4 = 6, h5 = 14, w1 = 5, w2 = 3;
        if (leafId.equals("leaves_peach")) { h1 = 10; h2 = 5; h3 = 7; h4 = 5; h5 = 12; w1 = 4; w2 = 2; }
        if (leafId.equals("leaves_cherry")) { h1 = 8; h2 = 3; h3 = 5; h4 = 3; h5 = 10; w1 = 3; w2 = 1; }
        for (int j = 1; j < h1; j++) put(level, base.above(j), OAK);
        for (int j = 1; j < w1; j++) for (Direction d : Direction.Plane.HORIZONTAL) put(level, base.above(h2).relative(d, j), OAK);
        for (int j = 1; j < w2; j++) for (Direction d : Direction.Plane.HORIZONTAL) put(level, base.above(h3).relative(d, j), OAK);
        BlockState leaf = leaves(leafId);
        for (int i = h4; i < h5; i++) {
            int width = i > 10 ? 4 : i > 8 ? 5 : 6;
            if (!leafId.equals("leaves_apple")) width--;
            for (int j = -width; j <= width; j++) for (int k = -width; k <= width; k++) leafIfAir(level, base.offset(k, i, j), leaf);
        }
    }

    /** Trees.ExperienceTree: a 2x2 trunk with four big branches, four small ones and a leafy top. */
    static void experienceTree(WorldGenLevel level, RandomSource random, BlockPos base) {
        if (!soil(level.getBlockState(base))) return;
        int x = base.getX(), y = base.getY(), z = base.getZ();
        for (int j = 1; j < 6; j++) for (int i = 0; i < 2; i++) for (int k = 0; k < 2; k++) put(level, new BlockPos(x + i, y + j, z + k), OAK);
        branch(level, random, x, y + 6, z, 0, 1, 1, 1, false);
        branch(level, random, x + 1, y + 6, z, 1, 0, 1, -1, false);
        branch(level, random, x, y + 6, z + 1, -1, 0, -1, 1, false);
        branch(level, random, x + 1, y + 6, z + 1, 0, -1, -1, -1, false);
        for (int j = 7; j < 19; j++) for (int i = 0; i < 2; i++) for (int k = 0; k < 2; k++) put(level, new BlockPos(x + i, y + j, z + k), OAK);
        branch(level, random, x, y + 19, z, 0, 1, -1, 1, true);
        branch(level, random, x + 1, y + 19, z, 1, 0, 1, 1, true);
        branch(level, random, x, y + 19, z + 1, -1, 0, -1, -1, true);
        branch(level, random, x + 1, y + 19, z + 1, 0, -1, 1, -1, true);
        int grow = 5 + random.nextInt(6);
        for (int j = 19; j < 19 + grow; j++) for (int i = 0; i < 2; i++) for (int k = 0; k < 2; k++) expLog(level, x + i, y + j, z + k);
    }
    private static void expLog(WorldGenLevel level, int x, int y, int z) {
        put(level, new BlockPos(x, y, z), OAK);
        BlockState leaf = leaves("leaves_experience");
        for (int a = -3; a <= 3; a++) for (int b = -3; b <= 3; b++) for (int c = 0; c <= 2; c++) leafIfAir(level, new BlockPos(x + a, y + c, z + b), leaf);
    }
    /** grow_branch and grow_small_branch: up and out, then two arms forward and two drooping back down. */
    private static void branch(WorldGenLevel level, RandomSource r, int x, int y, int z, int xdir, int zdir, int xxdir, int zzdir, boolean small) {
        int i = x, j = y, k = z, i2 = x, k2 = z;
        int grow = small ? 4 + r.nextInt(2) : 5 + r.nextInt(4);
        for (int n = 0; n < grow; n++) { expLog(level, i, j, k); j++; i += xdir; k += zdir; i2 = i; k2 = k; }
        grow = small ? 4 + r.nextInt(3) : 6 + r.nextInt(5);
        for (int n = 0; n < grow; n++) { expLog(level, i, j, k); i += xdir; k += zdir; }
        grow = small ? 4 + r.nextInt(3) : 6 + r.nextInt(5);
        for (int n = 0; n < grow; n++) { expLog(level, i2, j, k2); i2 += xxdir; k2 += zzdir; }
        int j2 = --j;
        grow = small ? 3 + r.nextInt(3) : 4 + r.nextInt(4);
        for (int n = 0; n < grow; n++) { expLog(level, i, j, k); i += xdir; k += zdir; j--; }
        grow = small ? 3 + r.nextInt(3) : 4 + r.nextInt(4);
        for (int n = 0; n < grow; n++) { expLog(level, i2, j2, k2); i2 += xxdir; k2 += zzdir; j2--; }
    }

    private static boolean crystalOpen(WorldGenLevel level, BlockPos pos, String leafId) {
        var s = level.getBlockState(pos);
        return s.isAir() || s.is(block("crystal_log")) || s.is(block(leafId));
    }
    private static BlockState crystalLog() { return block("crystal_log").defaultBlockState(); }

    /** TallCrystalTree (pink leaves) and TallCrystalTreeBlue (blue leaves, shorter, denser). */
    static void tallCrystalTree(WorldGenLevel level, RandomSource random, BlockPos pos, String leafId) {
        boolean blue = leafId.equals("crystal_leaves_3");
        int i = blue ? 5 + random.nextInt(6) : 10 + random.nextInt(12);
        int j = blue ? 2 + i + random.nextInt(12) : i + random.nextInt(18);
        int every = blue ? 3 : 4;
        BlockState log = crystalLog(), leaf = leaves(leafId);
        int x = pos.getX(), y = pos.getY(), z = pos.getZ();
        for (int k = 0; k < i; k++) {
            BlockPos p = new BlockPos(x, y + k, z);
            if (k >= 1 && !crystalOpen(level, p, leafId)) return;
            put(level, p, log);
        }
        y += i - 1;
        for (int k = i; k < j; k++) {
            BlockPos p = new BlockPos(x, ++y, z);
            if (!crystalOpen(level, p, leafId)) break;
            put(level, p, log);
            if (k % every != 0) continue;
            for (int m = -1; m < 2; m++) for (int n = -1; n < 2; n++)
                if (random.nextInt(2) == 1) leafIfAir(level, new BlockPos(x + m, y, z + n), leaf);
        }
        y++;
        for (int m = -1; m < 2; m++) for (int n = -1; n < 2; n++)
            if (random.nextInt(2) == 1 && level.isEmptyBlock(new BlockPos(x + m, y, z + n))) put(level, new BlockPos(x + m, y, z + n), log);
        for (int m = -3; m < 4; m++) for (int n = -3; n < 4; n++) leafIfAir(level, new BlockPos(x + m, y, z + n), leaf);
        y++;
        for (int m = -1; m < 2; m++) for (int n = -1; n < 2; n++) leafIfAir(level, new BlockPos(x + m, y, z + n), leaf);
    }

    /** ScragglyCrystalTreeWithBranches (green leaves). */
    static void scragglyCrystalTree(WorldGenLevel level, RandomSource random, BlockPos pos) {
        String leafId = "crystal_leaves_2";
        BlockState log = crystalLog(), leaf = leaves(leafId);
        int i = 1 + random.nextInt(2), j = i + random.nextInt(8);
        for (int k = 0; k < i; k++) {
            BlockPos p = pos.above(k);
            if (k >= 1 && !crystalOpen(level, p, leafId)) return;
            put(level, p, log);
        }
        BlockPos p = pos.above(i - 1);
        for (int k = i; k < j; k++) {
            p = p.offset(random.nextInt(2) - random.nextInt(2), random.nextInt(4) > 0 ? 1 : 0, random.nextInt(2) - random.nextInt(2));
            if (!crystalOpen(level, p, leafId)) break;
            put(level, p, log);
            if (random.nextInt(4) == 1) scragglyBranch(level, random, p, random.nextInt(1 + j - k),
                random.nextInt(2) - random.nextInt(2), random.nextInt(2) - random.nextInt(2), log, leaf, leafId);
            scragglyLeaves(level, random, p, leaf);
        }
    }
    private static void scragglyBranch(WorldGenLevel level, RandomSource random, BlockPos p, int len, int bx, int bz,
            BlockState log, BlockState leaf, String leafId) {
        for (int k = 0; k < len; k++) {
            int ix = Math.clamp(random.nextInt(2) - random.nextInt(2) + bx, -1, 1);
            int iz = Math.clamp(random.nextInt(2) - random.nextInt(2) + bz, -1, 1);
            p = p.offset(ix, random.nextInt(3) > 0 ? 1 : 0, iz);
            if (!crystalOpen(level, p, leafId)) return;
            put(level, p, log);
            scragglyLeaves(level, random, p, leaf);
        }
    }
    private static void scragglyLeaves(WorldGenLevel level, RandomSource random, BlockPos p, BlockState leaf) {
        for (int m = -1; m < 2; m++) for (int n = -1; n < 2; n++) if (random.nextInt(2) == 1) leafIfAir(level, p.offset(m, 0, n), leaf);
        if (random.nextInt(2) == 1) leafIfAir(level, p.above(), leaf);
    }

    /** OreSpawnWorld.addAppleTrees: rarer farther from the origin; 80% apple, 10% cherry, 10% peach. */
    static final class FruitTreeFeature extends Feature<NoneFeatureConfiguration> {
        FruitTreeFeature() { super(NoneFeatureConfiguration.CODEC); }
        @Override public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
            WorldGenLevel level = context.level();
            RandomSource random = context.random();
            BlockPos origin = context.origin();
            int cx = origin.getX() & ~15, cz = origin.getZ() & ~15;
            int freq = (Math.abs(cx / 16) + Math.abs(cz / 16)) % 15;
            int howmany = 2 + random.nextInt(2 + (15 - freq) / 2);
            int which = random.nextInt(10);
            if (random.nextInt(15 + freq) != 0) return false;
            String leaf = which < 8 ? "leaves_apple" : which == 8 ? "leaves_cherry" : "leaves_peach";
            boolean added = false;
            for (int i = 0; i < howmany; i++) {
                int x = cx + 2 + random.nextInt(12), z = cz + 2 + random.nextInt(12);
                int y = level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, x, z);
                if (y <= 50 || y > 100) continue;
                BlockPos ground = new BlockPos(x, y - 1, z);
                if (!level.getBlockState(ground).is(Blocks.GRASS_BLOCK)) continue;
                fruitTree(level, ground, leaf);
                added = true;
            }
            return added;
        }
    }

    /** ChunkProviderOreSpawn5.addCrystalTrees: 1 in 5 chunks; one in five of those gets tall trees, the rest scraggly ones. */
    static final class CrystalTreeFeature extends Feature<NoneFeatureConfiguration> {
        CrystalTreeFeature() { super(NoneFeatureConfiguration.CODEC); }
        @Override public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
            WorldGenLevel level = context.level();
            RandomSource random = context.random();
            if (random.nextInt(5) != 0) return false;
            BlockPos origin = context.origin();
            int cx = origin.getX() & ~15, cz = origin.getZ() & ~15;
            int what = random.nextInt(5);
            int howmany = random.nextInt(8) * (what != 0 ? 2 : 1);
            boolean added = false;
            for (int i = 0; i < howmany; i++) {
                int x = cx + 4 + random.nextInt(8), z = cz + 4 + random.nextInt(8);
                BlockPos pos = new BlockPos(x, level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, x, z), z);
                if (!level.getBlockState(pos.below()).is(block("crystal_grass")) || !level.isEmptyBlock(pos)) continue;
                if (what == 0) tallCrystalTree(level, random, pos, "crystal_leaves");
                else scragglyCrystalTree(level, random, pos);
                added = true;
            }
            return added;
        }
    }

    /** ChunkProviderOreSpawn5.addCrystalFlowers: 1 in 3 chunks get 1 to 13 flowers of one colour. */
    static final class CrystalFlowerFeature extends Feature<NoneFeatureConfiguration> {
        CrystalFlowerFeature() { super(NoneFeatureConfiguration.CODEC); }
        @Override public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
            WorldGenLevel level = context.level();
            RandomSource random = context.random();
            if (random.nextInt(3) != 0) return false;
            BlockPos origin = context.origin();
            int cx = origin.getX() & ~15, cz = origin.getZ() & ~15;
            int howmany = 1 + random.nextInt(13);
            String flower = new String[]{"crystal_flower_red", "crystal_flower_green", "crystal_flower_blue", "crystal_flower_yellow"}[random.nextInt(4)];
            boolean added = false;
            for (int i = 0; i < howmany; i++) {
                int x = cx + random.nextInt(16), z = cz + random.nextInt(16);
                BlockPos pos = new BlockPos(x, level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, x, z), z);
                if (!level.getBlockState(pos.below()).is(block("crystal_grass")) || !level.isEmptyBlock(pos)) continue;
                level.setBlock(pos, block(flower).defaultBlockState(), 2);
                added = true;
            }
            return added;
        }
    }
}
