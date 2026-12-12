package port.orespawn;

import java.util.function.Consumer;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Ultimate Hammer (not in the classic mod): a pickaxe of Ultimate material that also breaks the 3x3 square around
 * the mined block, facing the side the player hit. Crafted like the rest of the Ultimate set, from titanium and uranium.
 * Sneaking mines a single block. Each extra block costs durability as usual (Unbreaking applies).
 */
final class UltimateHammer extends Item {
    UltimateHammer(Properties properties) { super(properties); }

    @Override public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay display,
            Consumer<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, context, display, tooltip, flag);
        tooltip.accept(Component.translatable("tooltip.orespawn.ultimate_hammer").withStyle(ChatFormatting.GRAY));
    }

    @Override public boolean mineBlock(ItemStack stack, Level level, BlockState state, BlockPos pos, LivingEntity miner) {
        boolean result = super.mineBlock(stack, level, state, pos, miner);
        AreaMining.square(stack, level, state, pos, miner);
        return result;
    }
}
