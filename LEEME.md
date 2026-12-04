# Inventario Ampliado (NeoForge 26.2)

Añade columnas extra a ambos lados del inventario del jugador. Las celdas extra están conectadas al inventario principal:

- Lo que recoges, recibes con `/give` o te devuelve el juego entra primero al inventario normal y, si no cabe, a las celdas extra.
- Mayús + clic en una celda extra lo lleva al inventario principal (luego a la barra rápida); mayús + clic en el inventario
  o la barra rápida, cuando ya no hay sitio, lo lleva a las celdas extra.
- Al morir caen junto con el inventario (salvo con `keepInventory`), y se conservan al cambiar de dimensión.

## Tamaño

`saves/<mundo>/serverconfig/inventario-server.toml` (o `serverconfig/` en un servidor):

```toml
columnasPorLado = 3   # 1 a 9
filas = 3             # 1 a 6; 4 incluye la altura de la barra rápida
```

El cambio se aplica al volver a entrar al mundo. Si achicas la cuadrícula, los objetos de las celdas que desaparecen
vuelven al inventario (o caen a tus pies si no caben). En multijugador manda la configuración del servidor.

## Límites conocidos

- En el inventario creativo no se muestran las celdas extra (usa el modo supervivencia para verlas).
- Con el libro de recetas abierto, el panel izquierdo queda debajo del libro.
- Los efectos de pociones que se muestran a la derecha del inventario pueden quedar sobre el panel derecho.
