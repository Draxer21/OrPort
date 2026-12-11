# OrPort · OreSpawn para Minecraft 26.2

Port de **OreSpawn 1.7.10 (v20.3)** a **Minecraft 26.2** con **NeoForge 26.2.0.93** y Java 25. Busca recuperar las
criaturas, jefes, dimensiones y la progresión de supervivencia del original. Cuando algo se cambia o se inventa, se
indica como *adaptado* o *propio del port*.

**Versión actual:** 0.18.0 · **Última actualización de este README:** 11 de diciembre de 2026

## Descargar
Cada versión de `main` que compila y pasa las pruebas de servidor y cliente se publica sola en
[**Releases**](https://github.com/Draxer21/OrPort/releases) con su JAR. Requisitos: Minecraft 26.2, NeoForge 26.2.0.93,
Java 25. El JAR va en la carpeta `mods`.

## Qué hay hoy
| Área | Estado |
|---|---|
| Criaturas | 118 registradas: las 114 criaturas clásicas, más 4 propias (Doom Worm, Mobzilla Espacial, Princesa adolescente y adulta). Lista completa en [ENTIDADES.md](ENTIDADES.md). |
| Jefes | Mobzilla, Mobzilla Espacial, Kraken, Vortex, Caterkiller → Brutalfly, Mantis, Jumpy Bug, el Rey y la Reina (con su forma definitiva, diálogos, arena y música). El Rey Definitivo es el más difícil del mod. |
| Dimensiones | 6: **Minera** (hormiga roja), **Aldeas** (hormiga arcoíris), **Peligro** (hormiga inestable), **Utopía** (hormiga negra), **Cristal** (termita, con inventario vacío) y **Caos** (mariposa). |
| Estructuras | Laberinto del basilisco, mazmorra minera, aldeas, **altares del Rey y la Reina** en Utopía **castillos de desafío** del Rey y la Reina en Peligro la **guarida del Water Dragon** en el océano y la **mazmorra del Ruby Bird** bajo tierra. Las cinco últimas salen del código original de 1.7.10. |
| Equipo | Herramientas y armaduras de esmeralda, amatista, rubí, ojo de tigre, Ultimate, polilla, Mobzilla, Real, de la Reina y cósmica. Armas gigantes (Big Bertha, Slice, Royal Guardian, Battle Axe, Chainsaw, Attitude Adjuster…), Ray Gun, arco Ultimate y Sueño del Minero. |
| Jaulas | 112 jaulas que se lanzan y capturan con las probabilidades clásicas. |
| Compatibilidad | Etiquetas `c:` (gemas, lingotes, minerales) y archivo de materiales para mods de forja. Límite de armadura ampliado (hasta 100) para que las armaduras de jefe cuenten. |
| Configuración | Vida, armadura y ataque de cada criatura en `config/orespawn-mobs.toml`. |

Detalle de cada versión, valores y qué se adaptó: [LEEME.md](LEEME.md). Trasfondo narrativo: [LORE.md](LORE.md).

## Qué falta (hoja de ruta)
Se trabaja en la rama `faltantes-clasicos`. En 0.16.0 llegaron el **Water Dragon**, su escama y su guarida, y Big Bertha
recuperó sus cuatro recetas clásicas. En 0.17.0, la primera tanda de criaturas pequeñas (grillo, rana, moneda, polera,
Cliff Racer, pez dorado, lenguado, ballena, pavo real, rata, vacas dorada y encantada, gacela, Ruby Bird, ardilla listada y lagartija, con sus soldados de sombrero).
En 0.18.0, la segunda tanda: abeja gigante, tiburón de las nubes, Rotator, raya, fantasma, esqueleto fantasma de
calabaza, hada, delincuente y conejo de Pascua. En 0.19.0, las mascotas Hydrolisc, Rubber Ducky y Stinky. En 0.20.0, las monturas: avestruz, Cephadrome, Dragon y Leonopteryx. En 0.21.0, Girlfriend y Boyfriend (y el beso de la rana). En 0.22.0, la araña robot, el robot hormiga roja y la araña piloto. En 0.23.0, las islas flotantes (Island e IslandToo), con lo que ya están las 114 criaturas clásicas. Desde 0.24.0 se trabaja en la rama `faltantes-objetos` sobre lo que marcó la auditoría: objetos, recetas y estructuras.
- **Mazmorras y encuentros.** Torre de batalla de Cristal, laboratorios de robots, puestos de Ender Knight, colmenas,
  pirámide inca, casa de Stinky, criadero de Nightmare y los demás encuentros de Peligro y Utopía. Árbol gigante y
  manzanos de Utopía.
- **Equipo.** Ultimate Fishing Rod y pesca en lava, Hoverboard, arco de Skate, Fairy Sword, flechas de Irukandji, armaduras de cristal
  rosa, de experiencia y de anguila de lava, Magic Apple, Thunder Staff, Squid Zooka, Zoo Keeper y planeo de las botas Royal Guardian.
- **Mecánicas.** Battle Mobs (equipos y modo guardia), montura del avestruz y comportamiento clásico de parte de la fauna.

## Cómo se trabaja
- `main` es la versión estable y la única que publica releases. Cada entrega sube la versión en `build.gradle`.
- El trabajo nuevo va en ramas. Solo se fusiona a `main` con el visto bueno del dueño del repositorio.
- GitHub Actions compila y ejecuta tres pruebas: servidor (más de 230 comprobaciones por RCON), cliente con capturas de
  pantalla y viaje con hormigas. Esta última arrastra 4 fallos conocidos y no bloquea las releases.

## Compilar
Con Java 25: `./gradlew build` (en Windows, `gradlew.bat build`). El JAR queda en `build/libs`.
