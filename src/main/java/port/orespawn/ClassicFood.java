package port.orespawn;

import java.util.List;
import java.util.function.Supplier;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.neoforge.registries.DeferredBlock;

/**
 * The food and crops of OreSpawn 1.7.10: salt (and its ore), butter, cheese, pizza, bacon, corn dogs, cooked crab
 * meat, Crabby Patty, salad, BLT, buttered and salted popcorn, the bag of popcorn, and the crops radish, strawberry and
 * rice (BlockCrops), lettuce (grows in place) and tomato and quinoa (grow into stalks like corn). Food values are the
 * classic ItemFood ones; eating cooked bacon gives regeneration and strength, as ItemSunFish did.
 */
final class ClassicFood {
    private ClassicFood() {}

    static void register() {
        var items = OreSpawn.ITEMS;
        var blocks = OreSpawn.BLOCKS;
        // OreSalt: stone-like (hardness 5, resistance 2) and hurts ants that touch it. Smelts into 8 salt.
        items.registerSimpleBlockItem(blocks.registerBlock("salt_ore", SaltOre::new,
            p -> p.strength(5f, 2f).requiresCorrectToolForDrops()));
        items.registerSimpleItem("salt");
        food("butter", 1, 0.5f);
        food("cheese", 4, 0.5f);
        food("raw_bacon", 8, 1.0f);
        items.registerItem("bacon", p -> new EffectFood(p, () -> List.of(
                new MobEffectInstance(MobEffects.REGENERATION, 2000, 0), new MobEffectInstance(MobEffects.STRENGTH, 2000, 0))),
            p -> p.food(new FoodProperties.Builder().nutrition(14).saturationModifier(1.5f).alwaysEdible().build()));
        food("raw_corn_dog", 4, 0.6f);
        food("corn_dog", 16, 2.5f);
        items.registerSimpleItem("cooked_crab_meat", p -> p.food(new FoodProperties.Builder().nutrition(6).saturationModifier(0.75f).alwaysEdible().build()));
        food("crabby_patty", 16, 2.35f);
        food("salad", 10, 0.95f);
        food("blt_sandwich", 12, 0.95f);
        food("buttered_popcorn", 2, 0.6f);
        food("buttered_salted_popcorn", 3, 0.75f);
        food("popcorn_bag", 10, 1.25f);
        food("strawberry", 2, 0.65f);

        // Pizza: a six-slice block, each slice 4 food and 0.2 saturation.
        var pizza = blocks.registerBlock("pizza", Pizza::new, p -> p.strength(0.5f).sound(SoundType.WOOL).noOcclusion());
        items.registerItem("pizza", p -> new BlockItem(pizza.get(), p), p -> p.stacksTo(1));

        // BlockCrops: radish (radish is seed and crop), strawberry (strawberry seed), rice (on crystal grass).
        var radish = blocks.registerBlock("radish_plant", p -> new Crop(p, "radish", 2, 5), ClassicFood::cropProps);
        items.registerItem("radish", p -> new BlockItem(radish.get(), p), p -> p.food(food(2, 0.45f)));
        var strawberry = blocks.registerBlock("strawberry_plant", p -> new Crop(p, "strawberry_seed", 1, 5), ClassicFood::cropProps);
        items.registerItem("strawberry_seed", p -> new BlockItem(strawberry.get(), p));
        var rice = blocks.registerBlock("rice_plant", p -> new Crop(p, "rice", 2, 5), ClassicFood::cropProps);
        items.registerItem("rice", p -> new BlockItem(rice.get(), p), p -> p.food(food(5, 0.65f)));

        // BlockReed-like plants: four blocks per plant, one for each stage of growth.
        for (String kind : new String[]{"tomato", "lettuce", "quinoa"}) {
            DeferredBlock<Stalk> first = null;
            for (int stage = 0; stage < 4; stage++) {
                int s = stage;
                var b = blocks.registerBlock(kind + "_" + stage, p -> new Stalk(p, kind, s),
                    p -> p.noCollision().randomTicks().instabreak().sound(SoundType.CROP).noOcclusion());
                if (stage == 0) first = b;
            }
            var plant = first;
            float[] f = switch (kind) { case "tomato" -> new float[]{4, 0.55f}; case "lettuce" -> new float[]{3, 0.45f}; default -> new float[]{7, 0.85f}; };
            items.registerItem(kind, p -> new BlockItem(plant.get(), p), p -> p.food(food((int) f[0], f[1])));
        }
    }

    private static BlockBehaviour.Properties cropProps(BlockBehaviour.Properties p) {
        return p.noCollision().noOcclusion().randomTicks().instabreak().sound(SoundType.CROP);
    }
    private static FoodProperties food(int nutrition, float saturation) {
        return new FoodProperties.Builder().nutrition(nutrition).saturationModifier(saturation).build();
    }
    private static void food(String id, int nutrition, float saturation) {
        OreSpawn.ITEMS.registerSimpleItem(id, p -> p.food(food(nutrition, saturation)));
    }
    static Block block(String id) {
        return BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("orespawn", id));
    }
    static Item item(String id) {
        return BuiltInRegistries.ITEM.getValue(Identifier.fromNamespaceAndPath("orespawn", id));
    }

    /** ItemSunFish: food with potion effects when eaten. */
    static final class EffectFood extends Item {
        private final Supplier<List<MobEffectInstance>> effects;
        EffectFood(Properties p, Supplier<List<MobEffectInstance>> effects) { super(p); this.effects = effects; }
        @Override public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
            if (!level.isClientSide()) for (var e : effects.get()) entity.addEffect(new MobEffectInstance(e));
            return super.finishUsingItem(stack, level, entity);
        }
    }

    /** OreSalt: hurts any ant that walks on or into it (5 damage). */
    static final class SaltOre extends Block {
        SaltOre(Properties p) { super(p); }
        private static boolean ant(Entity e) {
            return e instanceof TravelAnt || e instanceof RedAnt;
        }
        @Override public void stepOn(Level level, BlockPos pos, BlockState state, Entity entity) {
            if (level instanceof ServerLevel server && ant(entity)) entity.hurtServer(server, server.damageSources().cactus(), 5f);
            super.stepOn(level, pos, state, entity);
        }
    }

    /** BlockPizza: like a cake with six slices, 4 food each; needs a solid block under it. */
    static final class Pizza extends Block {
        static final IntegerProperty BITES = IntegerProperty.create("bites", 0, 5);
        private static final VoxelShape[] SHAPES = new VoxelShape[6];
        static { for (int i = 0; i < 6; i++) SHAPES[i] = Block.box(1 + i * 2, 0, 1, 15, 4, 15); }
        Pizza(Properties p) { super(p); registerDefaultState(stateDefinition.any().setValue(BITES, 0)); }
        @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) { builder.add(BITES); }
        @Override protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) { return SHAPES[state.getValue(BITES)]; }
        @Override protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
            if (!player.canEat(false)) return InteractionResult.PASS;
            if (!level.isClientSide()) {
                player.getFoodData().eat(4, 0.2f);
                int bites = state.getValue(BITES) + 1;
                if (bites >= 6) level.removeBlock(pos, false);
                else level.setBlock(pos, state.setValue(BITES, bites), 2);
            }
            return InteractionResult.SUCCESS;
        }
        @Override protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
            return level.getBlockState(pos.below()).isSolid();
        }
        @Override protected BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess ticks, BlockPos pos,
                Direction direction, BlockPos neighborPos, BlockState neighbor, RandomSource random) {
            return direction == Direction.DOWN && !canSurvive(state, level, pos) ? Blocks.AIR.defaultBlockState()
                : super.updateShape(state, level, ticks, pos, direction, neighborPos, neighbor, random);
        }
    }

    /** BlockCrops of the classic (radish, strawberry, rice). Grows like wheat; also takes on dirt and crystal grass. */
    static final class Crop extends CropBlock {
        private final String seed;
        Crop(Properties p, String seed, int min, int max) { super(p); this.seed = seed; }
        @Override protected boolean mayPlaceOn(BlockState state, BlockGetter level, BlockPos pos) {
            return state.is(BlockTags.DIRT) || state.is(block("crystal_grass")) || super.mayPlaceOn(state, level, pos);
        }
        @Override protected ItemLike getBaseSeedId() { return item(seed); }
    }

    /**
     * BlockTomato, BlockQuinoa and BlockLettuce. In the classic the stalk height was meant to be kept in the metadata
     * but did not fit, so every growth tick rolls it again (3 to 5 for tomato, 2 to 4 for quinoa): kept as it played.
     */
    static final class Stalk extends Block {
        static final IntegerProperty AGE = IntegerProperty.create("age", 0, 15);
        private static final VoxelShape SHAPE = Block.box(2, 0, 2, 14, 16, 14);
        final String kind;
        final int stage;
        Stalk(Properties p, String kind, int stage) {
            super(p);
            this.kind = kind;
            this.stage = stage;
            registerDefaultState(stateDefinition.any().setValue(AGE, 0));
        }
        @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) { builder.add(AGE); }
        @Override protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) { return SHAPE; }
        private Block stageBlock(int s) { return block(kind + "_" + s); }
        private boolean same(BlockState s) { return s.getBlock() instanceof Stalk st && st.kind.equals(kind); }
        @Override protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
            var below = level.getBlockState(pos.below());
            return same(below) || below.is(Blocks.GRASS_BLOCK) || below.is(Blocks.DIRT) || below.is(Blocks.FARMLAND)
                || kind.equals("quinoa") && below.is(block("crystal_grass"));
        }
        @Override protected BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess ticks, BlockPos pos,
                Direction direction, BlockPos neighborPos, BlockState neighbor, RandomSource random) {
            return direction == Direction.DOWN && !canSurvive(state, level, pos) ? Blocks.AIR.defaultBlockState()
                : super.updateShape(state, level, ticks, pos, direction, neighborPos, neighbor, random);
        }
        @Override protected boolean isRandomlyTicking(BlockState state) { return true; }
        @Override protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
            int age = state.getValue(AGE);
            if (kind.equals("lettuce")) {
                if (age >= 4) { if (stage < 3) level.setBlock(pos, stageBlock(stage + 1).defaultBlockState(), 2); }
                else level.setBlock(pos, state.setValue(AGE, age + 1), 2);
                return;
            }
            boolean tomato = kind.equals("tomato");
            if (tomato ? stage > 1 : stage != 0 && stage != 2) return;
            int maxHeight = tomato ? 3 + random.nextInt(3) : 2 + random.nextInt(3);
            if (!level.getBlockState(pos.above()).isAir()) return;
            int height = 1;
            boolean dontGrow = false;
            for (int v = 1; v < 10; v++) {
                var below = level.getBlockState(pos.below(v));
                if (!same(below)) break;
                height++;
                if (((Stalk) below.getBlock()).stage >= 2) dontGrow = true;
            }
            if (dontGrow) maxHeight = height;
            if (age >= 5 - maxHeight / 3) {
                if (height < maxHeight) {
                    level.setBlock(pos.above(), stageBlock(0).defaultBlockState(), 2);
                    level.setBlock(pos, stageBlock(1).defaultBlockState(), 2);
                } else if (tomato) {
                    for (int i = 0; i < maxHeight; i++) {
                        var at = level.getBlockState(pos.below(i));
                        if (!same(at)) continue;
                        int s = ((Stalk) at.getBlock()).stage;
                        if (s == 1) level.setBlock(pos.below(i), stageBlock(2).defaultBlockState(), 2);
                        else if (s == 2) level.setBlock(pos.below(i), stageBlock(3).defaultBlockState(), 2);
                    }
                } else {
                    level.setBlock(pos, stageBlock(stage == 0 ? 2 : 3).defaultBlockState(), 2);
                }
            } else {
                level.setBlock(pos, state.setValue(AGE, age + 1), 2);
            }
        }
    }
}
