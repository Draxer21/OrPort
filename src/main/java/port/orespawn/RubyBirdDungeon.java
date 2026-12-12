package port.orespawn;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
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

/**
 * RubyBirdDungeon of OreSpawn 1.7.10 (placed by OreSpawnWorld.addRubyDungeon): deep underground, at a lava block found
 * between y 50 and 6, a 10x5x10 room is carved. Mossy cobblestone floor; walls and ceiling of cobblestone and mossy
 * cobblestone with one ruby ore in twenty; a Ruby Bird spawner in the middle and a chest by the north wall.
 */
final class RubyBirdDungeon extends Feature<NoneFeatureConfiguration> {
    static final ResourceKey<net.minecraft.world.level.storage.loot.LootTable> LOOT =
        ResourceKey.create(Registries.LOOT_TABLE, Identifier.fromNamespaceAndPath("orespawn", "chests/ruby_bird_dungeon"));
    private static final int WIDTH = 10, HEIGHT = 5;

    /** In Danger (addD4RubyDungeon) the room sits on the grass instead of at a lava block, 1 chunk in 1900. */
    private final boolean onGrass;

    RubyBirdDungeon() { this(false); }
    RubyBirdDungeon(boolean onGrass) { super(NoneFeatureConfiguration.CODEC); this.onGrass = onGrass; }

    @Override public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        var level = context.level(); var random = context.random();
        int chunkX = context.origin().getX() & ~15, chunkZ = context.origin().getZ() & ~15;
        if (onGrass) {
            if (random.nextInt(1900) != 0) return false;
            int x = chunkX + random.nextInt(8), z = chunkZ + random.nextInt(8);
            int top = level.getHeight(net.minecraft.world.level.levelgen.Heightmap.Types.WORLD_SURFACE_WG, x, z) - 1;
            if (!level.getBlockState(new BlockPos(x, top, z)).is(Blocks.GRASS_BLOCK)) return false;
            build(level, random, x, top, z);
            return true;
        }
        for (int i = 0; i < 8; i++) {
            int x = chunkX + random.nextInt(8), z = chunkZ + random.nextInt(8);
            for (int y = 50; y > 5; y--) {
                if (!level.getBlockState(new BlockPos(x, y, z)).is(Blocks.LAVA)) continue;
                build(level, random, x, y, z);
                return true;
            }
        }
        return false;
    }

    private static void wall(WorldGenLevel level, RandomSource random, BlockPos pos) {
        Block ruby = net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("orespawn", "ruby_ore"));
        level.setBlock(pos, (random.nextInt(20) == 1 ? ruby : random.nextInt(2) == 1 ? Blocks.MOSSY_COBBLESTONE : Blocks.COBBLESTONE).defaultBlockState(), 2);
    }

    static void build(WorldGenLevel level, RandomSource random, int x, int y, int z) {
        for (int i = 0; i < WIDTH; i++) for (int j = 0; j < HEIGHT; j++) for (int k = 0; k < WIDTH; k++)
            level.setBlock(new BlockPos(x + i, y + j, z + k), Blocks.AIR.defaultBlockState(), 2);
        for (int i = 0; i < WIDTH; i++) for (int k = 0; k < WIDTH; k++) {
            level.setBlock(new BlockPos(x + i, y, z + k), Blocks.MOSSY_COBBLESTONE.defaultBlockState(), 2);
            wall(level, random, new BlockPos(x + i, y + HEIGHT - 1, z + k));
        }
        for (int i = 0; i < WIDTH; i++) for (int j = 0; j < HEIGHT; j++) {
            wall(level, random, new BlockPos(x + i, y + j, z));
            wall(level, random, new BlockPos(x + i, y + j, z + WIDTH - 1));
            wall(level, random, new BlockPos(x, y + j, z + i));
            wall(level, random, new BlockPos(x + WIDTH - 1, y + j, z + i));
        }
        var spawnerPos = new BlockPos(x + WIDTH / 2, y + 1, z + WIDTH / 2);
        level.setBlock(spawnerPos, Blocks.SPAWNER.defaultBlockState(), 2);
        if (level.getBlockEntity(spawnerPos) instanceof SpawnerBlockEntity spawner)
            spawner.setEntityId(Creatures.SPECIES.get("ruby_bird").type().get(), random);
        var chestPos = new BlockPos(x + WIDTH / 2, y + 1, z + 1);
        level.setBlock(chestPos, Blocks.CHEST.defaultBlockState().setValue(ChestBlock.FACING, Direction.SOUTH), 2);
        if (level.getBlockEntity(chestPos) instanceof ChestBlockEntity chest) { chest.setLootTable(LOOT); chest.setLootTableSeed(random.nextLong()); }
    }
}
