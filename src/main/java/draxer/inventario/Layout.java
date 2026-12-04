package draxer.inventario;

/**
 * Where the extra slots live. Storage indexes are fixed for the largest grid (9 columns x 6 rows per side),
 * so changing the configured size never moves an item to another cell: shrinking only hides cells,
 * and their items are handed back to the player (see Inventario#returnHidden).
 */
public final class Layout {
    private Layout() {}
    public static final int MAX_COLS = 9, MAX_ROWS = 6, PER_SIDE = MAX_COLS * MAX_ROWS, SIZE = PER_SIDE * 2;
    public static final int LEFT = 0, RIGHT = 1;

    public static int index(int side, int row, int col) { return side * PER_SIDE + row * MAX_COLS + col; }
    public static int sideOf(int index) { return index / PER_SIDE; }
    public static int rowOf(int index) { return index % PER_SIDE / MAX_COLS; }
    public static int colOf(int index) { return index % MAX_COLS; }
    public static boolean active(int index) { return rowOf(index) < Config.rows() && colOf(index) < Config.cols(); }

    /** Left panel: x from panelX(LEFT) to -2; right panel: from 178. Coordinates relative to the inventory screen. */
    public static int panelX(int side) { return side == LEFT ? -(Config.cols() * 18 + 11) : 178; }
    public static int panelWidth() { return Config.cols() * 18 + 9; }
    public static int panelY() { return 77; }
    public static int panelHeight() { return slotY(Config.rows() - 1) + 18 + 6 - panelY(); }

    /** Item position of a cell (the slot frame is drawn one pixel up and left). */
    public static int slotX(int side, int col) { return side == LEFT ? panelX(LEFT) + 8 + col * 18 : 181 + col * 18; }
    /** Rows line up with the three main rows; a fourth row lines up with the hotbar. */
    public static int slotY(int row) { return 84 + row * 18 + (row >= 3 ? 4 : 0); }

    public static boolean insidePanels(double x, double y) {
        if (y < panelY() || y >= panelY() + panelHeight()) return false;
        for (int side = 0; side < 2; side++) {
            int x0 = panelX(side);
            if (x >= x0 && x < x0 + panelWidth()) return true;
        }
        return false;
    }
}
