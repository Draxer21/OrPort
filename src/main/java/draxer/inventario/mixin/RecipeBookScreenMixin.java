package draxer.inventario.mixin;

import draxer.inventario.Layout;
import net.minecraft.client.gui.screens.inventory.AbstractRecipeBookScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** A click on the side panels is not a click outside the inventory (which would throw the held item). */
@Mixin(AbstractRecipeBookScreen.class)
public abstract class RecipeBookScreenMixin {
    @Inject(method = "hasClickedOutside", at = @At("HEAD"), cancellable = true)
    private void inventario$panels(double mouseX, double mouseY, int left, int top, CallbackInfoReturnable<Boolean> cir) {
        if ((Object) this instanceof InventoryScreen && Layout.insidePanels(mouseX - left, mouseY - top)) cir.setReturnValue(false);
    }
}
