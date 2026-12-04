package draxer.inventario;

import draxer.inventario.mixin.SlotAccessor;
import draxer.inventario.mixin.SlotWrapperAccessor;
import java.util.List;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.Slot;

/**
 * Client side: places the extra cells next to the player's inventory grid of any screen, and draws/hit-tests
 * the two side panels from wherever the cells ended up. Everything is relative to the screen's leftPos/topPos.
 */
public final class Panels {
    private Panels() {}
    private static final Identifier SLOT = Identifier.withDefaultNamespace("container/slot");
    /** Space between the screen and a panel, and between a panel's edge and its slot frames. */
    static final int GAP = 2, PAD = 5;

    /** The real slot behind a creative-inventory wrapper. */
    public static Slot unwrap(Slot slot) {
        return slot instanceof SlotWrapperAccessor wrapper ? wrapper.inventario$target() : slot;
    }

    /** The extra cell behind a slot, or null. */
    public static ExtraSlot extra(Slot slot) {
        return unwrap(slot) instanceof ExtraSlot extra ? extra : null;
    }

    /**
     * Moves every extra cell of the list next to the player's inventory grid: rows 1-3 line up with the main rows,
     * row 4 with the hotbar, rows 5-6 continue below it. Right panel starts after the screen, left panel ends before it.
     */
    public static void arrange(List<Slot> slots, int imageWidth) {
        int ox = Integer.MIN_VALUE, oy = 0, hotbarY = Integer.MIN_VALUE;
        for (Slot slot : slots) {
            Slot real = unwrap(slot);
            if (!(real.container instanceof Inventory) || real instanceof ExtraSlot) continue;
            if (real.getContainerSlot() == 9) { ox = slot.x; oy = slot.y; }
            else if (real.getContainerSlot() == 0) hotbarY = slot.y;
        }
        if (ox == Integer.MIN_VALUE) return;
        if (hotbarY == Integer.MIN_VALUE) hotbarY = oy + 3 * 18 + 4;
        int cols = Config.cols();
        int rightStart = imageWidth + GAP + PAD + 1;
        int leftStart = -GAP - PAD - 17 - (cols - 1) * 18;
        for (Slot slot : slots) {
            ExtraSlot extra = extra(slot);
            if (extra == null) continue;
            int i = extra.getContainerSlot(), row = Layout.rowOf(i), col = Layout.colOf(i);
            var access = (SlotAccessor) slot;
            access.inventario$setX((Layout.sideOf(i) == Layout.LEFT ? leftStart : rightStart) + col * 18);
            access.inventario$setY(row < 3 ? oy + row * 18 : hotbarY + (row - 3) * 18);
        }
    }

    /** Panel of one side as {x0, y0, x1, y1} (end exclusive), from the visible cells of that side; null if none. */
    public static int[] rect(List<Slot> slots, int side) {
        int x0 = Integer.MAX_VALUE, y0 = Integer.MAX_VALUE, x1 = Integer.MIN_VALUE, y1 = Integer.MIN_VALUE;
        for (Slot slot : slots) {
            ExtraSlot extra = extra(slot);
            if (extra == null || extra.side() != side || !slot.isActive()) continue;
            x0 = Math.min(x0, slot.x); y0 = Math.min(y0, slot.y);
            x1 = Math.max(x1, slot.x); y1 = Math.max(y1, slot.y);
        }
        if (x0 == Integer.MAX_VALUE) return null;
        return new int[] {x0 - 1 - PAD, y0 - 1 - PAD, x1 + 17 + PAD, y1 + 17 + PAD};
    }

    /** Mouse position relative to the screen's leftPos/topPos. */
    public static boolean inside(List<Slot> slots, double x, double y) {
        for (int side = 0; side < 2; side++) {
            int[] r = rect(slots, side);
            if (r != null && x >= r[0] && x < r[2] && y >= r[1] && y < r[3]) return true;
        }
        return false;
    }

    public static boolean inside(AbstractContainerScreen<?> screen, double mouseX, double mouseY) {
        return inside(screen.getMenu().slots, mouseX - screen.getLeftPos(), mouseY - screen.getTopPos());
    }

    /** Right edge (relative to leftPos) of whatever this screen draws, counting the right panel. */
    public static int rightEdge(AbstractContainerScreen<?> screen) {
        int[] r = rect(screen.getMenu().slots, Layout.RIGHT);
        return r == null ? screen.getImageWidth() : Math.max(screen.getImageWidth(), r[2]);
    }

    public static void draw(GuiGraphicsExtractor g, AbstractContainerScreen<?> screen) {
        List<Slot> slots = screen.getMenu().slots;
        int left = screen.getLeftPos(), top = screen.getTopPos();
        for (int side = 0; side < 2; side++) {
            int[] r = rect(slots, side);
            if (r == null) continue;
            panel(g, left + r[0], top + r[1], r[2] - r[0], r[3] - r[1]);
        }
        for (Slot slot : slots)
            if (extra(slot) != null && slot.isActive())
                g.blitSprite(RenderPipelines.GUI_TEXTURED, SLOT, left + slot.x - 1, top + slot.y - 1, 18, 18);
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
