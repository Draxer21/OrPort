package draxer.inventario;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;

/**
 * Automatic check used only by the CI client test (JVM flag -Dinventario.test=true): fills the inventory with
 * /give until it overflows into the extra cells, opens the inventory and logs what the menu holds.
 */
@EventBusSubscriber(modid = Inventario.MODID, value = Dist.CLIENT)
public final class TestHook {
    private TestHook() {}
    private static int ticks;
    private static final String[] ITEMS = {"diamond", "emerald", "gold_ingot", "iron_ingot", "redstone", "lapis_lazuli", "coal",
        "oak_log", "cobblestone", "apple", "bread", "arrow", "bone", "string", "feather"};

    @SubscribeEvent public static void tick(ClientTickEvent.Post event) {
        if (!Boolean.getBoolean("inventario.test")) return;
        var mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null) { ticks = 0; return; }
        ticks++;
        if (ticks == 100) {
            System.out.println("INVTEST columnas=" + Config.cols() + " filas=" + Config.rows() + " slots=" + mc.player.inventoryMenu.slots.size());
            // 36 main cells + 15 more: the last ones can only land in the extra cells.
            for (int i = 0; i < 51; i++) mc.player.connection.sendCommand("give @s minecraft:" + ITEMS[i % ITEMS.length] + " 64");
        }
        if (ticks == 200) mc.setScreen(new InventoryScreen(mc.player)); // PENDIENTE
        if (ticks == 240) {
            int filled = 0, total = 0;
            for (var slot : mc.player.inventoryMenu.slots) {
                if (!(slot instanceof ExtraSlot)) continue;
                total++;
                if (slot.hasItem()) filled++;
            }
            System.out.println("INVTEST extra_ocupadas=" + filled + " extra_total=" + total);
        }
    }
}
