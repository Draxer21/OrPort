package draxer.inventario.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import draxer.inventario.ExtraSlot;
import draxer.inventario.Inventario;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/**
 * Shift-click with the extra cells in any menu other than the player's own inventory (that one has InventoryMenuMixin):
 * from an extra cell, first into the container (chest, furnace...), then into the player's inventory;
 * from anything else, the menu's own rules first, and the extra cells only when those found no room.
 */
@Mixin(AbstractContainerMenu.class)
public abstract class ContainerMenuMixin {
    @WrapOperation(method = "doClick", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/world/inventory/AbstractContainerMenu;quickMoveStack(Lnet/minecraft/world/entity/player/Player;I)Lnet/minecraft/world/item/ItemStack;"))
    private ItemStack inventario$quickMove(AbstractContainerMenu menu, Player player, int index, Operation<ItemStack> original) {
        int extra = menu instanceof InventoryMenu ? -1 : Inventario.firstExtra(menu);
        if (extra < 0 || index < 0 || index >= menu.slots.size()) return original.call(menu, player, index);
        var access = (MenuAccessor) menu;
        Slot slot = menu.slots.get(index);
        if (slot instanceof ExtraSlot) {
            if (!slot.hasItem()) return ItemStack.EMPTY;
            int ownStart = -1, ownEnd = -1;
            for (int i = 0; i < extra; i++)
                if (menu.slots.get(i).container == player.getInventory()) { if (ownStart < 0) ownStart = i; ownEnd = i + 1; }
            ItemStack stack = slot.getItem(), copy = stack.copy();
            boolean moved = ownStart > 0 && access.inventario$moveItemStackTo(stack, 0, ownStart, false);
            if (!moved && ownStart >= 0) moved = access.inventario$moveItemStackTo(stack, ownStart, ownEnd, false);
            if (!moved) return ItemStack.EMPTY;
            if (stack.isEmpty()) slot.setByPlayer(ItemStack.EMPTY); else slot.setChanged();
            return copy;
        }
        ItemStack result = original.call(menu, player, index);
        if (!result.isEmpty() || !slot.hasItem() || !Inventario.plainStorage(slot, player.getInventory())) return result;
        ItemStack stack = slot.getItem(), copy = stack.copy();
        if (!access.inventario$moveItemStackTo(stack, extra, menu.slots.size(), false)) return result;
        if (stack.isEmpty()) slot.setByPlayer(ItemStack.EMPTY); else slot.setChanged();
        return copy;
    }
}
