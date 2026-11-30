package port.orespawn;

import java.util.function.Consumer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;

/** Short, translated fragments of the royal succession, visible on the items. */
final class RoyalLore {
    private RoyalLore() {}

    static void add(ItemStack stack, Consumer<Component> tooltip) {
        String id = BuiltInRegistries.ITEM.getKey(stack.getItem()).getPath();
        String subject = id.startsWith("queen_") ? "queen" : id.startsWith("royal_") || id.equals("royal") ? "royal" : id;
        tooltip.accept(Component.translatable("lore.orespawn." + subject).withStyle(net.minecraft.ChatFormatting.DARK_PURPLE));
    }

    static final class ItemWithLore extends Item {
        ItemWithLore(Properties properties) { super(properties); }
        @Override public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay display,
                Consumer<Component> tooltip, TooltipFlag flag) {
            super.appendHoverText(stack, context, display, tooltip, flag);
            add(stack, tooltip);
        }
    }

    static final class EggWithLore extends SpawnEggItem {
        EggWithLore(Properties properties) { super(properties); }
        @Override public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay display,
                Consumer<Component> tooltip, TooltipFlag flag) {
            super.appendHoverText(stack, context, display, tooltip, flag);
            add(stack, tooltip);
        }
    }
}
