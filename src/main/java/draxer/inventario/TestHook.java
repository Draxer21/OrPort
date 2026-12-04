package draxer.inventario;

import draxer.inventario.mixin.CreativeScreenAccessor;
import draxer.inventario.mixin.RecipeBookScreenAccessor;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;

/**
 * Automatic check used only by the CI client test (JVM flag -Dinventario.test=true). Each INVTEST line is followed by
 * a screenshot in client_test.sh: inventory overflowing into the extra cells (with potion effects), the same with the
 * recipe book open, a chest screen, and the creative inventory tab.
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
        var player = mc.player;
        switch (ticks) {
            case 100 -> {
                System.out.println("INVTEST columnas=" + Config.cols() + " filas=" + Config.rows() + " slots=" + player.inventoryMenu.slots.size());
                // 36 main cells + 15 more: the last ones can only land in the extra cells.
                for (int i = 0; i < 51; i++) player.connection.sendCommand("give @s minecraft:" + ITEMS[i % ITEMS.length] + " 64");
                player.connection.sendCommand("effect give @s minecraft:speed 9999 0");
                player.connection.sendCommand("effect give @s minecraft:night_vision 9999 0");
            }
            case 200 -> mc.gui.setScreen(new InventoryScreen(player));
            case 240 -> {
                int[] n = count(player.inventoryMenu.slots);
                System.out.println("INVTEST extra_ocupadas=" + n[0] + " extra_total=" + n[1]);
            }
            case 300 -> {
                // The book remembers whether it is open; reopening the inventory lays the screen out with it open.
                if (mc.gui.screen() instanceof InventoryScreen s) ((RecipeBookScreenAccessor) s).inventario$recipeBook().toggleVisibility();
                mc.gui.setScreen(new InventoryScreen(player));
            }
            case 330 -> System.out.println("INVTEST recetas libro=" + Client.recipeBookOpen() + " visibles=" + count(player.inventoryMenu.slots)[2]);
            case 345 -> { if (mc.gui.screen() instanceof InventoryScreen s) ((RecipeBookScreenAccessor) s).inventario$recipeBook().toggleVisibility(); }
            case 380 -> mc.gui.setScreen(new ContainerScreen(ChestMenu.threeRows(99, player.getInventory()), player.getInventory(), Component.literal("Cofre")));
            case 420 -> {
                if (mc.gui.screen() instanceof AbstractContainerScreen<?> s) {
                    int[] n = count(s.getMenu().slots);
                    System.out.println("INVTEST cofre slots=" + s.getMenu().slots.size() + " extra=" + n[1] + " ocupadas=" + n[0]);
                }
            }
            case 440 -> { mc.gui.setScreen(null); player.connection.sendCommand("gamemode creative"); }
            case 480 -> mc.gui.setScreen(new CreativeModeInventoryScreen(player, player.connection.enabledFeatures(), true));
            case 490 -> {
                if (mc.gui.screen() instanceof CreativeModeInventoryScreen s)
                    for (CreativeModeTab tab : CreativeModeTabs.allTabs())
                        if (tab.getType() == CreativeModeTab.Type.INVENTORY) ((CreativeScreenAccessor) s).inventario$selectTab(tab);
            }
            case 530 -> {
                if (mc.gui.screen() instanceof AbstractContainerScreen<?> s) {
                    int[] n = count(s.getMenu().slots);
                    System.out.println("INVTEST creativo extra=" + n[1] + " ocupadas=" + n[0] + " visibles=" + n[2]);
                }
            }
            case 570 -> System.out.println("INVTEST fin");
            default -> {}
        }
    }

    /** {filled, total, visible} extra cells of a slot list (creative wrappers included). */
    private static int[] count(List<Slot> slots) {
        int filled = 0, total = 0, visible = 0;
        for (Slot slot : slots) {
            if (Panels.extra(slot) == null) continue;
            total++;
            if (slot.hasItem()) filled++;
            if (slot.isActive()) visible++;
        }
        return new int[] {filled, total, visible};
    }
}
