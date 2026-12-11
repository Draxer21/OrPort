package port.orespawn;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.entity.SpawnerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

/**
 * Water Dragon lair, from OreSpawnWorld.addWaterDragonLair and GenericDungeon.makeWaterDragonLair of 1.7.10.
 *
 * <p>Found on the open ocean: up to four tries per chunk look down from y 100 to 41 for air over still water. At that
 * water level it builds a 7x7 sand islet on stone with a little tree whose crown hides four Water Dragon spawners, and
 * a chest at the foot of the trunk. Around it, ten blocks out, a ring wall of glowstone, lapis and fossil Water Dragon
 * eggs, topped with bedrock, and over everything a bedrock roof with an iron ring and an iron cross, open in the middle.
 */
final class WaterDragonLair extends Feature<NoneFeatureConfiguration> {
    static final ResourceKey<net.minecraft.world.level.storage.loot.LootTable> LOOT =
        ResourceKey.create(Registries.LOOT_TABLE, Identifier.fromNamespaceAndPath("orespawn", "chests/water_dragon_lair"));

    WaterDragonLair() { super(NoneFeatureConfiguration.CODEC); }

    @Override public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        var level = context.level(); var random = context.random();
        int chunkX = context.origin().getX() & ~15, chunkZ = context.origin().getZ() & ~15;
        for (int i = 0; i < 4; i++) {
            int x = chunkX + random.nextInt(16), z = chunkZ + random.nextInt(16);
            for (int y = 100; y > 40; y--) {
                var pos = new BlockPos(x, y, z);
                var below = level.getFluidState(pos.below());
                if (!level.isEmptyBlock(pos) || !below.is(FluidTags.WATER) || !below.isSource()) continue;
                build(level, context.random(), x, y - 1, z);
                return true;
            }
        }
        return false;
    }

    private static void set(WorldGenLevel level, int x, int y, int z, BlockState state) {
        level.setBlock(new BlockPos(x, y, z), state, 2);
    }
    private static void set(WorldGenLevel level, int x, int y, int z, Block block) { set(level, x, y, z, block.defaultBlockState()); }
    /** The classic rounded (int)(c + offset + 0.5f); floor keeps the same shape on negative coordinates too. */
    private static int at(int c, float offset) { return Mth.floor(c + offset + 0.5f); }

    static void build(WorldGenLevel level, net.minecraft.util.RandomSource random, int x, int y, int z) {
        Block fossil = net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("orespawn", "water_dragon_ore"));
        // Roof: bedrock disc of radius 10 at y+7, iron ring between 5 and 6, iron cross, glowstone round the open middle.
        for (float r = 0; r < 10; r += 0.33f) for (float deg = 0; deg < 360; deg += 5) {
            float dx = (float)(r * Math.cos(Math.toRadians(deg))), dz = (float)(r * Math.sin(Math.toRadians(deg)));
            set(level, at(x, dx), y + 7, at(z, dz), r > 5 && r < 6 ? Blocks.IRON_BLOCK : Blocks.BEDROCK);
        }
        for (int i = 1; i < 10; i++) {
            set(level, at(x + i, 0), y + 7, at(z, 0), Blocks.IRON_BLOCK);
            set(level, at(x - i, 0), y + 7, at(z, 0), Blocks.IRON_BLOCK);
            set(level, at(x, 0), y + 7, at(z + i, 0), Blocks.IRON_BLOCK);
            set(level, at(x, 0), y + 7, at(z - i, 0), Blocks.IRON_BLOCK);
        }
        set(level, x, y + 7, z, Blocks.AIR);
        set(level, x + 1, y + 7, z, Blocks.GLOWSTONE);
        set(level, x - 1, y + 7, z, Blocks.GLOWSTONE);
        set(level, x, y + 7, z + 1, Blocks.GLOWSTONE);
        set(level, x, y + 7, z - 1, Blocks.GLOWSTONE);
        // Ring wall at radius 10, from y+1 to y+6.
        for (float deg = 0; deg < 360; deg += 5) {
            int wx = at(x, (float)(10 * Math.cos(Math.toRadians(deg)))), wz = at(z, (float)(10 * Math.sin(Math.toRadians(deg))));
            set(level, wx, y + 1, wz, Blocks.GLOWSTONE);
            set(level, wx, y + 2, wz, random.nextInt(2) == 0 ? fossil : Blocks.LAPIS_BLOCK);
            set(level, wx, y + 3, wz, random.nextInt(2) == 0 ? fossil : Blocks.LAPIS_BLOCK);
            set(level, wx, y + 4, wz, Blocks.GLOWSTONE);
            set(level, wx, y + 5, wz, Blocks.BEDROCK);
            set(level, wx, y + 6, wz, Blocks.BEDROCK);
        }
        // Islet and tree.
        for (int i = -3; i <= 3; i++) for (int j = -3; j <= 3; j++) {
            set(level, x + i, y, z + j, Blocks.SAND);
            set(level, x + i, y - 1, z + j, Blocks.STONE);
        }
        var leaves = Blocks.OAK_LEAVES.defaultBlockState().setValue(LeavesBlock.PERSISTENT, true);
        for (int i = -2; i <= 2; i++) for (int j = -2; j <= 2; j++) set(level, x + i, y + 3, z + j, leaves);
        set(level, x, y + 4, z, leaves);
        for (int i = 1; i <= 3; i++) set(level, x, y + i, z, Blocks.OAK_LOG);
        set(level, x + 1, y + 3, z + 1, Blocks.OAK_LOG);
        set(level, x - 1, y + 3, z - 1, Blocks.OAK_LOG);
        set(level, x + 1, y + 3, z - 1, Blocks.OAK_LOG);
        set(level, x - 1, y + 3, z + 1, Blocks.OAK_LOG);
        var dragon = Creatures.SPECIES.get("water_dragon").type().get();
        for (var spot : new BlockPos[]{new BlockPos(x + 1, y + 3, z), new BlockPos(x - 1, y + 3, z), new BlockPos(x, y + 3, z + 1), new BlockPos(x, y + 3, z - 1)}) {
            level.setBlock(spot, Blocks.SPAWNER.defaultBlockState(), 2);
            if (level.getBlockEntity(spot) instanceof SpawnerBlockEntity spawner) spawner.setEntityId(dragon, random);
        }
        var chestPos = new BlockPos(x, y + 1, z - 1);
        level.setBlock(chestPos, Blocks.CHEST.defaultBlockState().setValue(ChestBlock.FACING, Direction.NORTH), 2);
        if (level.getBlockEntity(chestPos) instanceof ChestBlockEntity chest) { chest.setLootTable(LOOT); chest.setLootTableSeed(random.nextLong()); }
    }
}
