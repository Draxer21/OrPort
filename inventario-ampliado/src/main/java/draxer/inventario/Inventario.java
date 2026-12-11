package draxer.inventario;

import net.minecraft.world.ContainerHelper;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.attachment.IAttachmentHolder;
import net.neoforged.neoforge.attachment.IAttachmentSerializer;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import java.util.function.Consumer;
import java.util.function.Supplier;

@Mod(Inventario.MODID)
public final class Inventario {
    public static final String MODID = "inventario";
    private static final DeferredRegister<AttachmentType<?>> ATTACHMENTS = DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, MODID);
    public static final Supplier<AttachmentType<ExtraInventory>> EXTRA = ATTACHMENTS.register("extra",
        () -> AttachmentType.builder(ExtraInventory::new).serialize(new IAttachmentSerializer<ExtraInventory>() {
            @Override public ExtraInventory read(IAttachmentHolder holder, ValueInput input) {
                var inv = new ExtraInventory();
                ContainerHelper.loadAllItems(input, inv.getItems());
                return inv;
            }
            @Override public boolean write(ExtraInventory inv, ValueOutput output) {
                ContainerHelper.saveAllItems(output, inv.getItems(), false);
                return !inv.isEmpty();
            }
        }).build());

    /** First index of the extra slots in the player's InventoryMenu (vanilla has 46). */
    public static final int MENU_START = 46;
    /** Hotbar (container slots 0-8) plus the three main rows (9-35) of the player's Inventory. */
    private static final int MAIN_AND_HOTBAR = 36;

    public Inventario(IEventBus bus, ModContainer container) {
        ATTACHMENTS.register(bus);
        container.registerConfig(ModConfig.Type.SERVER, Config.SPEC);
        NeoForge.EVENT_BUS.addListener(Inventario::onClone);
        NeoForge.EVENT_BUS.addListener(Inventario::login);
    }

    public static ExtraInventory extra(Player player) { return player.getData(EXTRA); }

    /**
     * Adds the active cells at the end of a menu, always in the same order, so the server and the client
     * end up with the same slot indexes. Called for the player's inventory menu (InventoryMenuMixin) and,
     * on both sides, for every other menu that passes {@link #eligible}.
     */
    public static void addSlots(Player player, Consumer<Slot> add) {
        var container = new PlayerExtra(player);
        for (int side = 0; side < 2; side++)
            for (int row = 0; row < Config.rows(); row++)
                for (int col = 0; col < Config.cols(); col++)
                    add.accept(new ExtraSlot(container, Layout.index(side, row, col)));
    }

    /**
     * Other menus (chests, furnaces, crafting tables, modded machines...) get the cells when they show the player's
     * main inventory and hotbar. Must give the same answer on the server (ServerPlayerMixin) and on the client
     * (ContainerScreenMixin), which is why it only looks at the menu's slots and the synced config.
     */
    public static boolean eligible(AbstractContainerMenu menu, Inventory inventory) {
        if (menu instanceof InventoryMenu || !Config.containers()) return false;
        int own = 0;
        for (Slot slot : menu.slots) {
            if (slot instanceof ExtraSlot) return false;
            if (slot.container == inventory && slot.getContainerSlot() < MAIN_AND_HOTBAR) own++;
        }
        return own >= MAIN_AND_HOTBAR;
    }

    /** First extra slot of a menu, or -1. */
    public static int firstExtra(AbstractContainerMenu menu) {
        for (int i = 0; i < menu.slots.size(); i++) if (menu.slots.get(i) instanceof ExtraSlot) return i;
        return -1;
    }

    /**
     * Whether a slot's item may be shift-clicked into the extra cells when the menu's own rules found no room.
     * Only plain storage: result slots (crafting, furnace output...) must go through their own take logic.
     */
    public static boolean plainStorage(Slot slot, Inventory inventory) {
        return !(slot instanceof ExtraSlot) && (slot.container == inventory || slot.getClass() == Slot.class);
    }

    /** Puts what fits of the stack into the active extra cells: first stacks of the same item, then empty cells. */
    public static boolean insert(Player player, ItemStack stack) {
        var inv = extra(player); int before = stack.getCount();
        for (int pass = 0; pass < 2 && !stack.isEmpty(); pass++)
            for (int i = 0; i < Layout.SIZE && !stack.isEmpty(); i++) {
                if (!Layout.active(i)) continue;
                ItemStack cell = inv.getItem(i);
                if (pass == 0 && !cell.isEmpty() && ItemStack.isSameItemSameComponents(cell, stack)) {
                    int move = Math.min(stack.getCount(), Math.min(cell.getMaxStackSize(), inv.getMaxStackSize()) - cell.getCount());
                    if (move > 0) { cell.grow(move); stack.shrink(move); inv.setChanged(); }
                } else if (pass == 1 && cell.isEmpty()) {
                    inv.setItem(i, stack.split(Math.min(stack.getCount(), stack.getMaxStackSize())));
                }
            }
        return stack.getCount() < before;
    }

    /** Drops every extra item (death without keepInventory; called from PlayerMixin). */
    public static void dropAll(Player player) {
        var inv = extra(player);
        for (int i = 0; i < Layout.SIZE; i++) {
            ItemStack stack = inv.removeItemNoUpdate(i);
            if (!stack.isEmpty()) player.drop(stack, true, false);
        }
    }

    /** Respawn or dimension change: the new player keeps whatever the old one still had. */
    private static void onClone(PlayerEvent.Clone event) {
        var from = extra(event.getOriginal()); var to = extra(event.getEntity());
        for (int i = 0; i < Layout.SIZE; i++) to.setItem(i, from.getItem(i).copy());
    }

    /** Cells hidden by a smaller config give their items back (inventory, or dropped at the player's feet). */
    private static void login(PlayerEvent.PlayerLoggedInEvent event) {
        Player player = event.getEntity(); var inv = extra(player);
        for (int i = 0; i < Layout.SIZE; i++) {
            if (Layout.active(i) || inv.getItem(i).isEmpty()) continue;
            ItemStack stack = inv.removeItemNoUpdate(i);
            player.getInventory().add(stack);
            if (!stack.isEmpty()) player.drop(stack, false);
        }
    }
}
