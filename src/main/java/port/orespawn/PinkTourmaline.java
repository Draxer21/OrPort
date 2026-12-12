package port.orespawn;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.neoforged.neoforge.registries.DeferredBlock;

/**
 * Pink Tourmaline (OreCrystalCrystal "crystalcrystal", 1.7.10): crossed crystal that glows (light 0.4), sparkles,
 * smelts into the pink tourmaline ingot and, broken by a player, explodes 1 time in 10 (power 1).
 */
final class PinkTourmaline {
    static DeferredBlock<Block> ORE;

    static void register() {
        ORE = OreSpawn.BLOCKS.registerBlock("pink_tourmaline_ore", Ore::new,
            p -> p.strength(12, 40).lightLevel(s -> 6).noOcclusion().sound(SoundType.AMETHYST).requiresCorrectToolForDrops());
        OreSpawn.ITEMS.registerSimpleBlockItem(ORE);
    }

    static final class Ore extends Block {
        Ore(Properties properties) { super(properties); }

        @Override public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
            if (random.nextInt(20) == 0)
                level.addParticle(ParticleTypes.FIREWORK, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5,
                    (random.nextFloat() - random.nextFloat()) / 10, random.nextFloat() / 10, (random.nextFloat() - random.nextFloat()) / 10);
        }

        @Override public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
            if (!level.isClientSide() && level.getRandom().nextInt(10) == 1)
                level.explode(null, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, 1f, Level.ExplosionInteraction.BLOCK);
            return super.playerWillDestroy(level, pos, state, player);
        }
    }

    /**
     * ChunkProviderOreSpawn5.addPinkTourmaline: 1 chunk in 30 grows 1 to 10 slanted columns (1 or 2 wide, up to 18
     * long) from Y 30-34. Columns stay inside the 3x3 chunks a feature may write to.
     */
    static final class Columns extends Feature<NoneFeatureConfiguration> {
        Columns() { super(NoneFeatureConfiguration.CODEC); }

        @Override public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
            var level = context.level();
            RandomSource random = context.random();
            if (random.nextInt(30) != 1) return false;
            int chunkX = context.origin().getX() & ~15, chunkZ = context.origin().getZ() & ~15;
            int startX = chunkX + 3 + random.nextInt(10), startY = 30 + random.nextInt(5), startZ = chunkZ + 3 + random.nextInt(10);
            BlockState ore = PinkTourmaline.ORE.get().defaultBlockState(); // Feature.ORE would shadow it
            int patches = 1 + random.nextInt(10);
            boolean placed = false;
            for (int i = 0; i < patches; i++) {
                float dx = random.nextFloat() - random.nextFloat(), dz = random.nextFloat() - random.nextFloat();
                float dy = 0.5f + random.nextFloat() / 2;
                int width = random.nextInt(2);
                int length = 1 + width * 3 + random.nextInt(15);
                float x = startX, y = startY, z = startZ;
                for (int step = 0; step <= length; step++) {
                    for (int ix = 0; ix <= width; ix++) for (int iz = 0; iz <= width; iz++) {
                        var pos = new BlockPos((int) (x + ix), (int) y, (int) (z + iz));
                        if (Math.abs(pos.getX() - (chunkX + 8)) > 23 || Math.abs(pos.getZ() - (chunkZ + 8)) > 23) continue;
                        level.setBlock(pos, ore, 2);
                        placed = true;
                    }
                    x += dx; y += dy; z += dz;
                }
            }
            return placed;
        }
    }
}
