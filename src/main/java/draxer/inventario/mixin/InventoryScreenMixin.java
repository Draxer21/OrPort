package draxer.inventario.mixin;

import draxer.inventario.Config;
import draxer.inventario.Layout;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractRecipeBookScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.InventoryMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Draws the two side panels behind the extra cells. */
@Mixin(InventoryScreen.class)
public abstract class InventoryScreenMixin extends AbstractRecipeBookScreen<InventoryMenu> {
    private static final Identifier SLOT = Identifier.withDefaultNamespace("container/slot");
    private InventoryScreenMixin() { super(null, null, null, null); }

    @Inject(method = "extractBackground", at = @At("TAIL"))
    private void inventario$panels(GuiGraphicsExtractor g, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
        int y = topPos + Layout.panelY(), w = Layout.panelWidth(), h = Layout.panelHeight();
        for (int side = 0; side < 2; side++) {
            int x = leftPos + Layout.panelX(side);
            panel(g, x, y, w, h);
            for (int row = 0; row < Config.rows(); row++)
                for (int col = 0; col < Config.cols(); col++)
                    g.blitSprite(RenderPipelines.GUI_TEXTURED, SLOT, leftPos + Layout.slotX(side, col) - 1, topPos + Layout.slotY(row) - 1, 18, 18);
        }
    }

    /** Vanilla-looking frame: black outline, light top-left bevel, dark bottom-right bevel. */
    private static void panel(GuiGraphicsExtractor g, int x, int y, int w, int h) {
        int black = 0xFF000000, light = 0xFFFFFFFF, face = 0xFFC6C6C6, dark = 0xFF555555;
        g.fill(x + 1, y, x + w - 1, y + 1, black);
        g.fill(x + 1, y + h - 1, x + w - 1, y + h, black);
        g.fill(x, y + 1, x + 1, y + h - 1, black);
        g.fill(x + w - 1, y + 1, x + w, y + h - 1, black);
        g.fill(x + 1, y + 1, x + w - 1, y + h - 1, face);
        g.fill(x + 1, y + 1, x + w - 2, y + 3, light);
        g.fill(x + 1, y + 1, x + 3, y + h - 2, light);
        g.fill(x + 2, y + h - 3, x + w - 1, y + h - 1, dark);
        g.fill(x + w - 3, y + 2, x + w - 1, y + h - 1, dark);
    }
}
