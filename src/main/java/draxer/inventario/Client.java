package draxer.inventario;

import draxer.inventario.mixin.RecipeBookScreenAccessor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.AbstractRecipeBookScreen;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.ScreenEvent;

@EventBusSubscriber(modid = Inventario.MODID, value = Dist.CLIENT)
public final class Client {
    private Client() {}

    @SubscribeEvent public static void setup(FMLClientSetupEvent event) {
        // An open recipe book sits exactly where the left column goes: hide that column until the book is closed.
        ExtraSlot.hidden = slot -> slot.side() == Layout.LEFT && recipeBookOpen();
    }

    static boolean recipeBookOpen() {
        return Minecraft.getInstance().gui.screen() instanceof AbstractRecipeBookScreen<?> screen
            && ((RecipeBookScreenAccessor) screen).inventario$recipeBook().isVisible();
    }

    /** Potion effects go right after the screen; move them past the right panel (compact, so they fit). */
    @SubscribeEvent public static void effects(ScreenEvent.RenderInventoryMobEffects event) {
        if (!(event.getScreen() instanceof AbstractContainerScreen<?> screen)) return;
        int shift = Panels.rightEdge(screen) - screen.getImageWidth();
        if (shift <= 0 || event.getAvailableSpace() - shift < 32) return;
        event.addHorizontalOffset(shift);
        event.setCompact(true);
    }
}
