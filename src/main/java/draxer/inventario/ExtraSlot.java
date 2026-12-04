package draxer.inventario;

import java.util.function.Predicate;
import net.minecraft.world.Container;
import net.minecraft.world.inventory.Slot;

/** One extra cell. Positions start at 0,0 and are set on the client by {@link Panels#arrange}. */
public final class ExtraSlot extends Slot {
    /** Set by the client: hides the left column while a recipe book covers it. Never set on a dedicated server. */
    public static Predicate<ExtraSlot> hidden = slot -> false;
    public ExtraSlot(Container container, int index) { super(container, index, 0, 0); }
    public int side() { return Layout.sideOf(getContainerSlot()); }
    @Override public boolean isActive() { return !hidden.test(this); }
}
