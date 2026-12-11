package draxer.inventario.mixin;

import draxer.inventario.Panels;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.AbstractRecipeBookScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Screens with a recipe book override hasClickedOutside without calling the base one. */
@Mixin(AbstractRecipeBookScreen.class)
public abstract class RecipeBookScreenMixin {
    @Inject(method = "hasClickedOutside", at = @At("HEAD"), cancellable = true)
    private void inventario$insidePanels(double mouseX, double mouseY, int left, int top, CallbackInfoReturnable<Boolean> cir) {
        if (Panels.inside((AbstractContainerScreen<?>) (Object) this, mouseX, mouseY)) cir.setReturnValue(false);
    }
}
