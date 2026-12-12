package port.orespawn;

import java.util.ArrayDeque;
import java.util.HashSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

/**
 * Extra blocks broken by the Ultimate hammer, shovel and axe. Every extra block goes through the player's own
 * block breaking (drops, enchantments, durability, protection mods), and a guard keeps those breaks from spreading.
 * Sneaking always mines a single block.
 */
final class AreaMining {
    private AreaMining() {}
    private static boolean busy;

    private static boolean ready(ItemStack stack, Level level, BlockState state, net.minecraft.world.entity.LivingEntity miner) {
        return !busy && !level.isClientSide() && miner instanceof ServerPlayer player && !player.isShiftKeyDown()
            && stack.isCorrectToolForDrops(state);
    }

    private static boolean breakOne(ServerPlayer player, ItemStack stack, Level level, BlockPos pos, float maxHardness) {
        if (player.getMainHandItem() != stack || stack.isEmpty()) return false;
        BlockState there = level.getBlockState(pos);
        float hardness = there.getDestroySpeed(level, pos);
        if (there.isAir() || hardness < 0 || hardness > maxHardness || !stack.isCorrectToolForDrops(there)) return true;
        player.gameMode.destroyBlock(pos);
        return true;
    }

    /** The 3x3 square around {@code pos}, facing the side of the block the player is looking at. */
    static void square(ItemStack stack, Level level, BlockState state, BlockPos pos, net.minecraft.world.entity.LivingEntity miner) {
        if (!ready(stack, level, state, miner)) return;
        ServerPlayer player = (ServerPlayer) miner;
        HitResult hit = player.pick(player.blockInteractionRange() + 1, 0, false);
        Direction face = hit instanceof BlockHitResult b && hit.getType() == HitResult.Type.BLOCK ? b.getDirection() : Direction.UP;
        // Never break something much harder than the block that was mined (obsidian next to stone, etc.).
        float maxHardness = Math.max(state.getDestroySpeed(level, pos), 0) * 3 + 1;
        busy = true;
        try {
            for (int a = -1; a <= 1; a++) for (int b = -1; b <= 1; b++) {
                if (a == 0 && b == 0) continue;
                BlockPos other = switch (face.getAxis()) {
                    case X -> pos.offset(0, a, b);
                    case Y -> pos.offset(a, 0, b);
                    case Z -> pos.offset(a, b, 0);
                };
                if (!breakOne(player, stack, level, other, maxHardness)) break;
            }
        } finally {
            busy = false;
        }
    }

    /** Fells the whole tree: logs of the same kind touching the cut one (diagonals too), up to {@code limit}. */
    static void tree(ItemStack stack, Level level, BlockState state, BlockPos pos, net.minecraft.world.entity.LivingEntity miner, int limit) {
        if (!state.is(BlockTags.LOGS) || !ready(stack, level, state, miner)) return;
        ServerPlayer player = (ServerPlayer) miner;
        var seen = new HashSet<BlockPos>();
        var queue = new ArrayDeque<BlockPos>();
        seen.add(pos);
        queue.add(pos);
        int broken = 0;
        busy = true;
        try {
            while (!queue.isEmpty() && broken < limit) {
                BlockPos at = queue.poll();
                for (int dx = -1; dx <= 1; dx++) for (int dy = 0; dy <= 1; dy++) for (int dz = -1; dz <= 1; dz++) {
                    BlockPos next = at.offset(dx, dy, dz);
                    if (!seen.add(next) || !level.getBlockState(next).is(state.getBlock())) continue;
                    if (!breakOne(player, stack, level, next, Float.MAX_VALUE)) return;
                    broken++;
                    queue.add(next);
                }
            }
        } finally {
            busy = false;
        }
    }
}
