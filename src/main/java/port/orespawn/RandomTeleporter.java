package port.orespawn;

import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

/**
 * RTPBlock of 1.7.10 ("blockteleport"), found in the challenge castles of the Danger dimension: a player who steps on it
 * is thrown 8 to 24 blocks away horizontally, to the first spot within 4 blocks of height with solid floor and two
 * blocks of air, with smoke, an explosion puff and red dust.
 */
final class RandomTeleporter extends Block {
    RandomTeleporter(Properties properties) { super(properties); }

    @Override
    public void stepOn(Level level, BlockPos pos, BlockState state, Entity entity) {
        super.stepOn(level, pos, state, entity);
        if (!(level instanceof ServerLevel server) || !(entity instanceof ServerPlayer player) || player.isSpectator()) return;
        var random = server.getRandom();
        for (int attempt = 0; attempt < 1000; attempt++) {
            int x = pos.getX() + (random.nextBoolean() ? 16 : -16) + random.nextInt(8) - random.nextInt(8);
            int z = pos.getZ() + (random.nextBoolean() ? 16 : -16) + random.nextInt(8) - random.nextInt(8);
            for (int y = pos.getY() - 4; y <= pos.getY() + 4; y++) {
                var feet = new BlockPos(x, y, z);
                if (server.getBlockState(feet.below()).isSolid() && server.isEmptyBlock(feet) && server.isEmptyBlock(feet.above())) {
                    server.sendParticles(ParticleTypes.SMOKE, player.getX(), player.getY() + 1, player.getZ(), 12, 0.3, 0.6, 0.3, 0.02);
                    player.teleportTo(server, x + 0.5, y, z + 0.5, Set.of(), player.getYRot(), player.getXRot(), true);
                    server.sendParticles(ParticleTypes.EXPLOSION, x + 0.5, y + 1, z + 0.5, 1, 0, 0, 0, 0);
                    server.sendParticles(net.minecraft.core.particles.DustParticleOptions.REDSTONE, x + 0.5, y + 1, z + 0.5, 12, 0.3, 0.6, 0.3, 0);
                    server.playSound(null, x + 0.5, y, z + 0.5, SoundEvents.GENERIC_EXPLODE.value(), SoundSource.BLOCKS, 1.5f, 1.2f);
                    return;
                }
            }
        }
    }
}
