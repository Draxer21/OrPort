package draxer.inventario;

import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.ScreenEvent;

@EventBusSubscriber(modid = Inventario.MODID, value = Dist.CLIENT)
public final class Client {
    private Client() {}
    private static volatile boolean creative;

    @SubscribeEvent public static void setup(FMLClientSetupEvent event) {
        // The creative inventory tab would place these cells over the hotbar; hide them there.
        ExtraSlot.hidden = () -> creative;
    }
    @SubscribeEvent public static void opening(ScreenEvent.Opening event) { creative = event.getNewScreen() instanceof CreativeModeInventoryScreen; }
    @SubscribeEvent public static void closing(ScreenEvent.Closing event) { if (event.getScreen() instanceof CreativeModeInventoryScreen) creative = false; }
}
