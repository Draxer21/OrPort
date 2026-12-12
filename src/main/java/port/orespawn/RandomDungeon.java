package port.orespawn;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.neoforge.registries.DeferredBlock;

/**
 * Random Dungeon (ItemRandomDungeon + DungeonSpawnerBlock, 1.7.10): used on stone, cobblestone, grass or dirt at Y 40
 * or higher it plants a sparkling dungeon spawner; 20 seconds later the spawner turns into one of the classic
 * structures, picked at random from the same list of 50 (the slots without a port pick again).
 */
final class RandomDungeon {
    static DeferredBlock<Block> SPAWNER;

    private RandomDungeon() {}

    static void register() {
        SPAWNER = OreSpawn.BLOCKS.registerBlock("dungeon_spawner", SpawnerBlock::new,
            p -> p.strength(0.5f).lightLevel(s -> 13).noOcclusion().noCollision().sound(SoundType.GRASS));
        OreSpawn.ITEMS.registerItem("random_dungeon", Wand::new,
            p -> p.stacksTo(1).component(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true));
    }

    /** The 50 slots of DungeonSpawnerBlock.updateTick, as structure ids ("feature:" for the ones that are features). */
    static final String[] SLOTS = {
        null, null, "challenge_castle", "rotator_station", "bee_hive", "haunted_house", "mantis_hive", "kyuubi_dungeon",
        "small_bee_hive", "shadow_dungeon", "alien_wtf_dungeon", "ender_knight_dungeon", "play_pool", "feature:water_dragon_lair",
        "cloud_shark_dungeon", "leaf_monster_dungeon", "mini_dungeon", "goldfish_bowl", "ender_reaper_graveyard", "spit_bug_lair",
        "igloo_classic", "feature:mining_dungeon", "feature:mining_dungeon", null, "ender_dragon_hospital", "crystal_haunted_house",
        "bouncy_castle", "ender_castle", "damsel_in_distress", "inca_pyramid", "robot_lab", "royal_altar", "leon_nest",
        "crystal_battle_tower", "cephadrome_altar", "girlfriend_island", "greenhouse_dungeon", "monster_island", "nightmare_rookery",
        "stinky_house", "rubber_ducky_pond", "white_house", "royal_altar", "frog_pond", "pumpkin", "round_rotator", "rainbow",
        "challenge_castle", "spider_hangout", "red_ant_hangout"};

    static String pick(RandomSource random) {
        String slot = null;
        while (slot == null) slot = SLOTS[random.nextInt(SLOTS.length)];
        return slot;
    }

    static final class Wand extends Item {
        Wand(Properties p) { super(p); }

        @Override public InteractionResult useOn(UseOnContext context) {
            Level level = context.getLevel();
            BlockPos pos = context.getClickedPos();
            BlockState clicked = level.getBlockState(pos);
            if (!clicked.is(Blocks.STONE) && !clicked.is(Blocks.COBBLESTONE) && !clicked.is(Blocks.GRASS_BLOCK) && !clicked.is(Blocks.DIRT))
                return InteractionResult.PASS;
            if (pos.getY() < 40) return InteractionResult.PASS;
            if (!level.isClientSide()) level.setBlock(pos.above(), SPAWNER.get().defaultBlockState(), 2);
            if (context.getPlayer() == null || !context.getPlayer().getAbilities().instabuild) context.getItemInHand().shrink(1);
            return InteractionResult.SUCCESS;
        }
    }

    static final class SpawnerBlock extends Block {
        private static final VoxelShape SHAPE = Block.box(2, 0, 2, 14, 16, 14);
        SpawnerBlock(Properties p) { super(p); }

        @Override protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) { return SHAPE; }
        @Override protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
            return level.getBlockState(pos.below()).isSolid();
        }
        @Override protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState old, boolean moved) {
            super.onPlace(state, level, pos, old, moved);
            if (level instanceof ServerLevel server && !old.is(this)) server.scheduleTick(pos, this, 400);
        }
        @Override public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
            for (int i = 0; i < 5; i++)
                level.addParticle(ParticleTypes.FIREWORK, pos.getX() + random.nextFloat(), pos.getY() + random.nextFloat(), pos.getZ() + random.nextFloat(),
                    (random.nextFloat() - random.nextFloat()) / 4, random.nextFloat() / 2, (random.nextFloat() - random.nextFloat()) / 4);
        }
        @Override protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
            level.setBlock(pos, Blocks.AIR.defaultBlockState(), 2);
            level.setBlock(pos.above(), Blocks.AIR.defaultBlockState(), 2);
            build(level, pos, pick(random));
        }
    }

    /** Places a structure (or feature) the same way /place does. Returns the command's success. */
    static boolean build(ServerLevel level, BlockPos pos, String slot) {
        String command = slot.startsWith("feature:")
            ? "place feature orespawn:" + slot.substring(8) + " " + pos.getX() + " " + pos.getY() + " " + pos.getZ()
            : "place structure orespawn:" + slot + " " + pos.getX() + " " + pos.getY() + " " + pos.getZ();
        var server = level.getServer();
        var source = server.createCommandSourceStack().withLevel(level).withPosition(net.minecraft.world.phys.Vec3.atCenterOf(pos)).withSuppressedOutput();
        server.getCommands().performPrefixedCommand(source, command);
        return true;
    }
}
