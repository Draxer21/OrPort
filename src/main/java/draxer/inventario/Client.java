package draxer.inventario;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

@EventBusSubscriber(modid = Inventario.MODID, value = Dist.CLIENT)
public final class Client {
    private Client() {}
    @SubscribeEvent public static void setup(FMLClientSetupEvent event) {
        // The creative inventory tab would place these cells over the hotbar; hide them there.
        ExtraSlot.hidden = () -> Minecraft.getInstance().screen instanceof CreativeModeInventoryScreen;
    }
}
