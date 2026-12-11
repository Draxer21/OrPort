package draxer.inventario.mixin;

import draxer.inventario.Inventario;
import draxer.inventario.Panels;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Every container screen: client half of the extra cells, their placement, the side panels and their clicks. */
@Mixin(AbstractContainerScreen.class)
public abstract class ContainerScreenMixin {
    @Shadow @Final protected int imageWidth;

    /**
     * The screen is built while handling the open-screen packet, before the server sends the menu's items,
     * so the client adds the same cells the server added in ServerPlayerMixin before any item needs them.
     */
    @Inject(method = "<init>(Lnet/minecraft/world/inventory/AbstractContainerMenu;Lnet/minecraft/world/entity/player/Inventory;Lnet/minecraft/network/chat/Component;II)V",
        at = @At("TAIL"))
    private void inventario$extraCells(AbstractContainerMenu menu, Inventory inventory, Component title, int width, int height, CallbackInfo ci) {
        inventario$setUp(menu, inventory);
    }

    /** The short constructor too, in case it doesn't go through the long one (adding twice is prevented by eligible). */
    @Inject(method = "<init>(Lnet/minecraft/world/inventory/AbstractContainerMenu;Lnet/minecraft/world/entity/player/Inventory;Lnet/minecraft/network/chat/Component;)V",
        at = @At("TAIL"))
    private void inventario$extraCellsShort(AbstractContainerMenu menu, Inventory inventory, Component title, CallbackInfo ci) {
        inventario$setUp(menu, inventory);
    }

    private void inventario$setUp(AbstractContainerMenu menu, Inventory inventory) {
        if (Inventario.eligible(menu, inventory))
            Inventario.addSlots(inventory.player, ((MenuAccessor) menu)::inventario$addSlot);
        Panels.arrange(menu.slots, imageWidth);
    }

    /** After the screen's background, before its widgets and slots. */
    @Inject(method = "extractContents", at = @At("HEAD"))
    private void inventario$panels(GuiGraphicsExtractor g, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
        Panels.draw(g, (AbstractContainerScreen<?>) (Object) this);
    }

    /** A click on a side panel is not a click outside the screen (which would throw the held item). */
    @Inject(method = "hasClickedOutside", at = @At("HEAD"), cancellable = true)
    private void inventario$insidePanels(double mouseX, double mouseY, int left, int top, CallbackInfoReturnable<Boolean> cir) {
        if (Panels.inside((AbstractContainerScreen<?>) (Object) this, mouseX, mouseY)) cir.setReturnValue(false);
    }
}
