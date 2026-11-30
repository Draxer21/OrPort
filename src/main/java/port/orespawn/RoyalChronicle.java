package port.orespawn;

import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.Level;

/** Five translated in-game pages: each use turns to the next chapter. */
final class RoyalChronicle extends Item {
    RoyalChronicle(Properties properties) { super(properties); }

    @Override public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (level instanceof ServerLevel) {
            ItemStack book = player.getItemInHand(hand);
            int page = Math.floorMod(book.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY)
                .copyTag().getIntOr("RoyalChroniclePage", 0), 5);
            player.sendSystemMessage(Component.translatable("lore.orespawn.chronicle." + page));
            CustomData.update(DataComponents.CUSTOM_DATA, book,
                tag -> tag.putInt("RoyalChroniclePage", (page + 1) % 5));
        }
        return InteractionResult.SUCCESS;
    }
}
