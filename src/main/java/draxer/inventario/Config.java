package draxer.inventario;

import net.neoforged.neoforge.common.ModConfigSpec;

/** Server config (saves/&lt;world&gt;/serverconfig/inventario-server.toml), synced to clients so both build the same slots. */
public final class Config {
    private Config() {}
    static final ModConfigSpec SPEC;
    static final ModConfigSpec.IntValue COLS, ROWS;
    static final ModConfigSpec.BooleanValue CONTAINERS;
    static {
        var b = new ModConfigSpec.Builder();
        COLS = b.comment("Columnas extra a cada lado del inventario principal (1-9). Se aplica al volver a entrar al mundo.")
            .defineInRange("columnasPorLado", 3, 1, Layout.MAX_COLS);
        ROWS = b.comment("Filas de las columnas extra (1-6). 3 = igual que el inventario principal, 4 = incluye la fila de la barra rápida.")
            .defineInRange("filas", 3, 1, Layout.MAX_ROWS);
        CONTAINERS = b.comment("Mostrar y usar las celdas extra también con cofres, hornos, mesas de trabajo y demás contenedores abiertos.")
            .define("enContenedores", true);
        SPEC = b.build();
    }
    public static int cols() { return read(COLS); }
    public static int rows() { return read(ROWS); }
    public static boolean containers() {
        try { return CONTAINERS.get(); } catch (IllegalStateException notLoaded) { return CONTAINERS.getDefault(); }
    }
    private static int read(ModConfigSpec.IntValue value) {
        try { return value.get(); } catch (IllegalStateException notLoaded) { return value.getDefault(); }
    }
}
