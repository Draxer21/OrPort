package draxer.inventario;

/**
 * Where the extra cells are stored. Storage indexes are fixed for the largest grid (9 columns x 6 rows per side),
 * so changing the configured size never moves an item to another cell: shrinking only hides cells,
 * and their items are handed back to the player (see Inventario#login).
 * Screen positions are worked out on the client by {@link Panels}, next to wherever each screen puts the player's inventory.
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
}
