package draxer.inventario;

import java.util.function.BooleanSupplier;
import net.minecraft.world.Container;
import net.minecraft.world.inventory.Slot;

/** One extra cell in the player's inventory menu. */
public final class ExtraSlot extends Slot {
    /** Set by the client: true while the creative inventory is open (it would draw these cells over the hotbar). */
    public static BooleanSupplier hidden = () -> false;
    public ExtraSlot(Container container, int index, int x, int y) { super(container, index, x, y); }
    @Override public boolean isActive() { return !hidden.getAsBoolean(); }
}
