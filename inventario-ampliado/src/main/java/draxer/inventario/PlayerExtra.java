package draxer.inventario;

import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

/**
 * Container seen by the inventory menu. It always asks the player for the current attachment, because loading the
 * player from disk replaces the attachment after the menu (built in the Player constructor) already exists.
 */
public final class PlayerExtra implements Container {
    private final Player player;
    public PlayerExtra(Player player) { this.player = player; }
    private ExtraInventory inv() { return Inventario.extra(player); }
    @Override public int getContainerSize() { return Layout.SIZE; }
    @Override public boolean isEmpty() { return inv().isEmpty(); }
    @Override public ItemStack getItem(int slot) { return inv().getItem(slot); }
    @Override public ItemStack removeItem(int slot, int count) { return inv().removeItem(slot, count); }
    @Override public ItemStack removeItemNoUpdate(int slot) { return inv().removeItemNoUpdate(slot); }
    @Override public void setItem(int slot, ItemStack stack) { inv().setItem(slot, stack); }
    @Override public void setChanged() { inv().setChanged(); }
    @Override public boolean stillValid(Player who) { return who == player; }
    @Override public void clearContent() { inv().clearContent(); }
}
