package port.orespawn;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.entity.SpawnerBlockEntity;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.storage.loot.LootTable;

/** Small scattered pieces of OreSpawnWorld (1.7.10) that need a column scan instead of a heightmap. */
final class ClassicScatter {
    static final ResourceKey<LootTable> CRYSTAL_CHEST =
        ResourceKey.create(Registries.LOOT_TABLE, Identifier.fromNamespaceAndPath("orespawn", "chests/crystal_chest"));

    private ClassicScatter() {}

    static Block block(String id) {
        return BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("orespawn", id));
    }

    static void spawner(WorldGenLevel level, BlockPos pos, String species, RandomSource random) {
        level.setBlock(pos, Blocks.SPAWNER.defaultBlockState(), 2);
        if (level.getBlockEntity(pos) instanceof SpawnerBlockEntity spawner)
            spawner.setEntityId(Creatures.SPECIES.get(species).type().get(), random);
    }

    /**
     * addNetherAnts / addNetherMosquitos: 1 chunk in 25 tries 3 columns, scanning Y 90 down to 20 for air over
     * netherrack. Ants replace the netherrack with a red ant nest; mosquito plants grow on top of it.
     */
    static final class NetherScatter extends Feature<NoneFeatureConfiguration> {
        final boolean ants;
        NetherScatter(boolean ants) { super(NoneFeatureConfiguration.CODEC); this.ants = ants; }

        @Override public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
            WorldGenLevel level = context.level();
            RandomSource random = context.random();
            if (random.nextInt(25) != 0) return false;
            int chunkX = context.origin().getX() & ~15, chunkZ = context.origin().getZ() & ~15;
            var nest = ants ? block("red_ant_block").defaultBlockState()
                : block("mosquito_plant").defaultBlockState().setValue(net.minecraft.world.level.block.CropBlock.AGE, 7);
            boolean placed = false;
            for (int i = 0; i < 3; i++) {
                int x = chunkX + random.nextInt(16), z = chunkZ + random.nextInt(16);
                for (int y = 90; y > 20; y--) {
                    var pos = new BlockPos(x, y, z);
                    if (!level.isEmptyBlock(pos) || !level.getBlockState(pos.below()).is(Blocks.NETHERRACK)) continue;
                    level.setBlock(ants ? pos.below() : pos, nest, 2);
                    placed = true;
                    break;
                }
            }
            return placed;
        }
    }

    /**
     * addCrystalChestsAndSpawners: up to 3 tries per chunk for an air block at the old Y 25 (here the cave layer the
     * port's crystal rats use, Y -45 to -20) with air beside it; 1 in 3 is a crystal chest, else a Dungeon Beast or
     * Rat spawner. Only the first open spot counts, as in the classic loop. The port also asks for a floor.
     */
    static final class CrystalChests extends Feature<NoneFeatureConfiguration> {
        CrystalChests() { super(NoneFeatureConfiguration.CODEC); }

        @Override public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
            WorldGenLevel level = context.level();
            RandomSource random = context.random();
            int chunkX = context.origin().getX() & ~15, chunkZ = context.origin().getZ() & ~15;
            for (int i = 0; i < 3; i++) {
                int x = chunkX + 1 + random.nextInt(14), z = chunkZ + 1 + random.nextInt(14);
                BlockPos pos = null;
                for (int y = -45; y <= -20; y++) {
                    var p = new BlockPos(x, y, z);
                    if (level.isEmptyBlock(p) && level.getBlockState(p.below()).isSolid()) { pos = p; break; }
                }
                if (pos == null) continue;
                Direction facing = null;
                for (Direction d : new Direction[]{Direction.EAST, Direction.WEST, Direction.SOUTH, Direction.NORTH})
                    if (level.isEmptyBlock(pos.relative(d))) { facing = d; break; }
                if (facing == null) return false;
                if (random.nextInt(3) == 0) {
                    level.setBlock(pos, Blocks.CHEST.defaultBlockState().setValue(ChestBlock.FACING, facing), 2);
                    if (level.getBlockEntity(pos) instanceof ChestBlockEntity chest) {
                        chest.setLootTable(CRYSTAL_CHEST);
                        chest.setLootTableSeed(random.nextLong());
                    }
                } else spawner(level, pos, random.nextBoolean() ? "dungeon_beast" : "rat", random);
                return true;
            }
            return false;
        }
    }

    /** addIrukandji: 1 chunk in 80 puts an Irukandji spawner on the water surface (first of 3 tries that finds water). */
    static final class IrukandjiSpawner extends Feature<NoneFeatureConfiguration> {
        IrukandjiSpawner() { super(NoneFeatureConfiguration.CODEC); }

        @Override public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
            WorldGenLevel level = context.level();
            RandomSource random = context.random();
            if (random.nextInt(80) != 0) return false;
            int chunkX = context.origin().getX() & ~15, chunkZ = context.origin().getZ() & ~15;
            for (int i = 0; i < 3; i++) {
                int x = chunkX + random.nextInt(16), z = chunkZ + random.nextInt(16);
                for (int y = 110; y > 30; y--) {
                    var pos = new BlockPos(x, y, z);
                    if (!level.isEmptyBlock(pos) || !level.getBlockState(pos.below()).is(Blocks.WATER)) continue;
                    spawner(level, pos, "irukandji", random);
                    return true;
                }
            }
            return false;
        }
    }

    /**
     * OreSpawnWorld (Utopia): addHugeTree, 1 chunk in 50, grows one of the Magic Apple giant trees on grass; otherwise
     * addOtherTrees, 1 chunk in 30, plants 4 Wind Trees or 3 Sky Trees (trunks up to Y 190-205 with long branches).
     * Everything is cut at the edge of the 3x3 chunks a feature may write to.
     */
    static final class UtopiaTrees extends Feature<NoneFeatureConfiguration> {
        UtopiaTrees() { super(NoneFeatureConfiguration.CODEC); }

        private static BlockPos grass(WorldGenLevel level, int x, int z) {
            int top = level.getHeight(net.minecraft.world.level.levelgen.Heightmap.Types.WORLD_SURFACE_WG, x, z) - 1;
            var pos = new BlockPos(x, top, z);
            var state = level.getBlockState(pos);
            return state.is(Blocks.GRASS_BLOCK) || state.is(Blocks.DIRT) ? pos : null;
        }

        @Override public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
            WorldGenLevel level = context.level();
            RandomSource random = context.random();
            BlockPos origin = context.origin();
            int chunkX = origin.getX() & ~15, chunkZ = origin.getZ() & ~15;
            if (random.nextInt(50) == 0) {
                for (int i = 0; i < 3; i++) {
                    var pos = grass(level, chunkX + 4 + random.nextInt(8), chunkZ + 4 + random.nextInt(8));
                    if (pos == null) continue;
                    new MagicApple.Builder(level, random).bounded(origin).growHuge(pos);
                    return true;
                }
            }
            if (random.nextInt(30) != 0) return false;
            boolean wind = random.nextInt(2) == 0;
            var trees = new Trees(level, random, origin);
            int count = 0;
            for (int i = 0; i < 5 && count < (wind ? 4 : 3); i++) {
                var pos = grass(level, chunkX + 3 + random.nextInt(10), chunkZ + 3 + random.nextInt(10));
                if (pos == null) continue;
                if (wind) trees.wind(pos.getX(), pos.getY(), pos.getZ());
                else trees.sky(pos.getX(), pos.getY(), pos.getZ());
                count++;
            }
            return count > 0;
        }
    }

    /** Trees.WindTree and Trees.SkyTree of 1.7.10. */
    private static final class Trees {
        final WorldGenLevel level; final RandomSource random;
        final int minX, maxX, minZ, maxZ;
        final net.minecraft.world.level.block.state.BlockState log = Blocks.OAK_LOG.defaultBlockState(),
            leaf = Blocks.OAK_LEAVES.defaultBlockState().setValue(net.minecraft.world.level.block.LeavesBlock.PERSISTENT, true);

        Trees(WorldGenLevel level, RandomSource random, BlockPos origin) {
            this.level = level; this.random = random;
            int cx = (origin.getX() & ~15) + 8, cz = (origin.getZ() & ~15) + 8;
            minX = cx - 23; maxX = cx + 23; minZ = cz - 23; maxZ = cz + 23;
        }
        boolean inside(int x, int y, int z) {
            return x >= minX && x <= maxX && z >= minZ && z <= maxZ && !level.isOutsideBuildHeight(y);
        }
        void set(int x, int y, int z, net.minecraft.world.level.block.state.BlockState s) {
            if (inside(x, y, z)) level.setBlock(new BlockPos(x, y, z), s, 2);
        }
        void leafIfAir(int x, int y, int z) {
            if (inside(x, y, z) && level.isEmptyBlock(new BlockPos(x, y, z))) level.setBlock(new BlockPos(x, y, z), leaf, 2);
        }

        /** WindTree (dir 0): a 40-47 tall trunk with leaves on one side and branches every 4 blocks that shorten upward. */
        void wind(int x, int y, int z) {
            int height = random.nextInt(8) + 40;
            for (int j = 0; j < height; j++) {
                set(x, j + y, z, log);
                if (j <= height / 5) continue;
                set(x + 1, j + y, z, leaf);
                if (j <= height / 4 || j % 4 != 0) continue;
                int length = height - j;
                for (int i = 1; i <= length; i++) {
                    set(x + i, y + j, z, log);
                    leafIfAir(x + i, y + j + 1, z);
                    if (i < length / 3) leafIfAir(x + i, y + j + 2, z);
                    if (i <= length / 3) continue;
                    leafIfAir(x + i, y + j, z + 1);
                    leafIfAir(x + i, y + j, z - 1);
                }
                leafIfAir(x + length + 1, y + j, z);
                leafIfAir(x + length + 2, y + j, z);
            }
            set(x, y + height, z, leaf);
        }

        private void skyBranch(int x, int y, int z, int length, int dx, int dz) {
            var skyLog = block("sky_tree_log").defaultBlockState();
            for (int i = 1; i < length; i++) {
                set(x + i * dx, y, z + i * dz, skyLog);
                leafIfAir(x + i * dx, y + 1, z + i * dz);
                leafIfAir(x + i * dx + dz, y, z + i * dz + dx);
                leafIfAir(x + i * dx - dz, y, z + i * dz - dx);
            }
            leafIfAir(x + length * dx, y, z + length * dz);
        }

        /** SkyTree: a sky-tree-log trunk up to Y 190-205 with a cross of 25-34 long branches and a shorter one below. */
        void sky(int x, int y, int z) {
            int height = random.nextInt(15) + 190;
            if (height - y < 20) return;
            int width = random.nextInt(10) + 25;
            var skyLog = block("sky_tree_log").defaultBlockState();
            for (int j = y; j <= height; j++) set(x, j, z, skyLog);
            set(x, height + 1, z, leaf);
            int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
            for (int[] d : dirs) skyBranch(x, height, z, width, d[0], d[1]);
            height -= 5 + random.nextInt(4);
            width /= 3;
            for (int[] d : dirs) skyBranch(x, height, z, width, d[0], d[1]);
        }
    }
}
