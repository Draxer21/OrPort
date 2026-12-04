# Inventario Ampliado (NeoForge 26.2)

Añade columnas extra a ambos lados del inventario del jugador. Las celdas extra están conectadas al inventario principal:

- Lo que recoges, recibes con `/give` o te devuelve el juego entra primero al inventario normal y, si no cabe, a las celdas extra.
- Mayús + clic en una celda extra lo lleva al inventario principal (luego a la barra rápida); mayús + clic en el inventario
  o la barra rápida, cuando ya no hay sitio, lo lleva a las celdas extra.
- Al morir caen junto con el inventario (salvo con `keepInventory`), y se conservan al cambiar de dimensión.

## Con cofres y otros contenedores

Las mismas celdas aparecen a los lados de cualquier pantalla que muestre tu inventario: cofres, barriles, hornos,
mesas de trabajo, yunques, cajas de shulker y máquinas de otros mods.

- Mayús + clic en una celda extra lo manda al contenedor; si no cabe, a tu inventario.
- Mayús + clic en el contenedor o en tu inventario, cuando el juego no encuentra sitio, lo manda a las celdas extra.
  Las ranuras de resultado (mesa de trabajo, salida del horno, etc.) no lo hacen, para no saltarse su lógica.

## Creativo

En la pestaña de inventario del modo creativo las celdas extra se ven y se usan igual que en supervivencia.

## Tamaño y opciones

`config/inventario-server.toml` (en la carpeta del mundo `serverconfig/`, o en la del servidor):

```toml
columnasPorLado = 3     # 1 a 9
filas = 3               # 1 a 6; 4 incluye la altura de la barra rápida
enContenedores = true   # false: las celdas extra solo aparecen en tu propio inventario
```

El cambio se aplica al volver a entrar al mundo. Si achicas la cuadrícula, los objetos de las celdas que desaparecen
vuelven al inventario (o caen a tus pies si no caben). En multijugador manda la configuración del servidor.

## Detalles

- Con el libro de recetas abierto se oculta la columna izquierda (el libro ocupa ese lugar); los objetos siguen ahí
  y vuelven a verse al cerrarlo.
- Los efectos de pociones se muestran a la derecha del panel derecho, en formato compacto. Si la ventana es muy
  angosta y no caben, quedan donde los pone el juego.
- Pantallas muy anchas o con diseños poco comunes de otros mods pueden quedar con algún panel encima de otro elemento.
