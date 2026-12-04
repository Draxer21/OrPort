package draxer.inventario.mixin;

import draxer.inventario.Panels;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.world.item.CreativeModeTab;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Creative inventory tab: vanilla wraps every slot of the player's inventory menu and, not knowing the extra cells,
 * would stack them over the main rows. Move the wrappers next to the grid, like in the survival inventory.
 */
@Mixin(CreativeModeInventoryScreen.class)
public abstract class CreativeScreenMixin {
    @Shadow private boolean hasClickedOutside;

    @Inject(method = "selectTab", at = @At("TAIL"))
    private void inventario$arrange(CreativeModeTab tab, CallbackInfo ci) {
        var screen = (AbstractContainerScreen<?>) (Object) this;
        Panels.arrange(screen.getMenu().slots, screen.getImageWidth());
    }

    /** Also clears the flag vanilla keeps for the mouse release, so the held item isn't thrown. */
    @Inject(method = "hasClickedOutside", at = @At("HEAD"), cancellable = true)
    private void inventario$insidePanels(double mouseX, double mouseY, int left, int top, CallbackInfoReturnable<Boolean> cir) {
        if (Panels.inside((AbstractContainerScreen<?>) (Object) this, mouseX, mouseY)) {
            hasClickedOutside = false;
            cir.setReturnValue(false);
        }
    }
}
