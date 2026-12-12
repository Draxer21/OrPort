package port.orespawn;

import java.util.function.Consumer;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

/**
 * Ultimate Hammer (not in the classic mod): a pickaxe of Ultimate material that also breaks the 3x3 square around
 * the mined block, facing the side the player hit. Crafted like the rest of the Ultimate set, from titanium and uranium.
 * Sneaking mines a single block. Each extra block costs durability as usual (Unbreaking applies).
 */
final class UltimateHammer extends Item {
    /** Set while the extra blocks are broken, so their own mineBlock calls do not spread again. */
    private static boolean spreading;

    UltimateHammer(Properties properties) { super(properties); }

    @Override public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay display,
            Consumer<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, context, display, tooltip, flag);
        tooltip.accept(Component.translatable("tooltip.orespawn.ultimate_hammer").withStyle(ChatFormatting.GRAY));
    }

    @Override public boolean mineBlock(ItemStack stack, Level level, BlockState state, BlockPos pos, LivingEntity miner) {
        boolean result = super.mineBlock(stack, level, state, pos, miner);
        if (spreading || level.isClientSide() || !(miner instanceof ServerPlayer player) || player.isShiftKeyDown()) return result;
        if (!stack.isCorrectToolForDrops(state)) return result;
        HitResult hit = player.pick(player.blockInteractionRange() + 1, 0, false);
        Direction face = hit instanceof BlockHitResult b && hit.getType() == HitResult.Type.BLOCK ? b.getDirection() : Direction.UP;
        spreading = true;
        try {
            for (int a = -1; a <= 1; a++) for (int b = -1; b <= 1; b++) {
                if (a == 0 && b == 0) continue;
                BlockPos other = switch (face.getAxis()) {
                    case X -> pos.offset(0, a, b);
                    case Y -> pos.offset(a, 0, b);
                    case Z -> pos.offset(a, b, 0);
                };
                if (player.getMainHandItem() != stack || stack.isEmpty()) break;
                BlockState there = level.getBlockState(other);
                if (there.isAir() || there.getDestroySpeed(level, other) < 0 || !stack.isCorrectToolForDrops(there)) continue;
                // Never break something much harder than the block that was mined (obsidian next to stone, etc.).
                if (there.getDestroySpeed(level, other) > Math.max(state.getDestroySpeed(level, pos), 0) * 3 + 1) continue;
                player.gameMode.destroyBlock(other);
            }
        } finally {
            spreading = false;
        }
        return result;
    }
}
