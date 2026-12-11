package draxer.inventario.mixin;

import draxer.inventario.Inventario;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractCraftingMenu;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Adds the extra cells to the player's own inventory menu and connects them to shift-click. */
@Mixin(InventoryMenu.class)
public abstract class InventoryMenuMixin extends AbstractCraftingMenu {
    private InventoryMenuMixin() { super(null, 0, 2, 2); }

    @Inject(method = "<init>", at = @At("TAIL"))
    private void inventario$addSlots(Inventory inventory, boolean active, Player owner, CallbackInfo ci) {
        Inventario.addSlots(owner, this::addSlot);
    }

    /** Shift-click on an extra cell: to the main inventory, then the hotbar. */
    @Inject(method = "quickMoveStack", at = @At("HEAD"), cancellable = true)
    private void inventario$fromExtra(Player player, int index, CallbackInfoReturnable<ItemStack> cir) {
        if (index < Inventario.MENU_START || index >= slots.size()) return;
        Slot slot = slots.get(index);
        if (!slot.hasItem()) { cir.setReturnValue(ItemStack.EMPTY); return; }
        ItemStack stack = slot.getItem(), copy = stack.copy();
        if (!moveItemStackTo(stack, 9, 45, false)) { cir.setReturnValue(ItemStack.EMPTY); return; }
        if (stack.isEmpty()) slot.setByPlayer(ItemStack.EMPTY); else slot.setChanged();
        cir.setReturnValue(copy);
    }

    /** Shift-click on the main inventory or hotbar when vanilla found no room: into the extra cells. */
    @Inject(method = "quickMoveStack", at = @At("RETURN"), cancellable = true)
    private void inventario$toExtra(Player player, int index, CallbackInfoReturnable<ItemStack> cir) {
        if (index < 9 || index >= 45 || !cir.getReturnValue().isEmpty() || slots.size() <= Inventario.MENU_START) return;
        Slot slot = slots.get(index);
        if (!slot.hasItem()) return;
        ItemStack stack = slot.getItem(), copy = stack.copy();
        if (moveItemStackTo(stack, Inventario.MENU_START, slots.size(), false)) {
            if (stack.isEmpty()) slot.setByPlayer(ItemStack.EMPTY); else slot.setChanged();
            cir.setReturnValue(copy);
        }
    }
}
