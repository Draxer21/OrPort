# OrPort · Historial y notas detalladas
Resumen del estado actual, descarga y hoja de ruta: [README.md](README.md). Este archivo guarda el detalle de cada
versión en orden: valores, recetas, comportamiento y qué se adaptó. Las secciones antiguas describen el estado de su
versión; cuando algo cambió después, manda la sección más nueva. Los JAR se publican en
[Releases](https://github.com/Draxer21/OrPort/releases).

## Compilar en Windows
Con Java 25, abre una terminal en la carpeta proyecto y ejecuta `gradlew.bat build`. Gradle descarga las dependencias la primera vez. El mod compilado se encuentra en `build/libs`. Usa NeoForge 26.2.0.93.

## Escorpiones
El común aparece en grupos y el emperador, solo en desiertos y sabanas. También se pueden invocar con `/summon orespawn:scorpion` y `/summon orespawn:emperor_scorpion`. Sus fósiles se hidratan con agua. Cada uno dispone de huevo y jaula. La escama garantizada del emperador se usa para la guarda de Big Bertha. Su receta actual es una adaptación con los ingredientes ya disponibles.

El emperador regenera dos puntos ocasionalmente, puede invocar escorpiones y su picadura tiene una probabilidad de un tercio de aplicar veneno. El común carece de este efecto. Los modelos proceden del JAR clásico y las animaciones se adaptaron al port. Sigue pendiente probarlos en cliente y servidor con NeoForge.

## Qué probar en supervivencia
- **Basilisco.** Custodia su laberinto en el bioma minero o se invoca hidratando su fósil en la mesa. Su mirada causa fatiga minera VI y su mordedura puede envenenar. Entra a la dimensión minera con una hormiga roja y usa `/locate structure orespawn:basilisk_maze` para localizar la entrada en terreno nuevo.
- **T-Rex.** Da un diente, un marco, siete piezas de carne de vacuno y de dos a cinco pepitas de cada metal. La cantidad de uranio y titanio coincide.
- **Alien, Kyuubi y gusano grande.** El Alien lleva ojos de araña, pedernal, mapa vacío, reloj y brújula. Kyuubi deja carbón y bloques de redstone y cuarzo. El gusano grande suelta diamantes, metales, cuero, carne podrida, tierra, marco y un diente.
- **Mothra y Brutalfly.** Al morir liberan veinte polillas o veinte mariposas respectivamente. Cada uno deja 53 pepitas de oro. Mothra también deja estrella del Nether, varas de blaze, marco y escama.
- **Luciérnaga y chinche.** La luciérnaga brilla y deja la antorcha extrema. La chinche provoca náuseas a los seres vivos cercanos al morir. La termita busca madera y puede multiplicarse cerca de ella. La modificación de madera por termitas y castores respeta la regla de daño de criaturas al terreno.
- **Compañeros.** Para domesticar a Camarasaurus o Velocity Raptor, usa manzanas. Spyro acepta carne de vacuno cruda y Gamma Metroid, lingotes de hierro. Pueden hacer falta varios intentos. Los corazones indican éxito. Con la mano vacía, el dueño alterna entre esperar y seguir. Si están heridos, su alimento los cura. Las jaulas compatibles conservan dueño, orden y salud de una mascota.
- **Cría y ordeño.** Alimenta dos vacas rojas adultas con trigo y usa un balde para ordeñar una adulta. Baryonyx y Camarasaurus se reproducen con manzanas doradas. Dos Velocity Raptor pueden reproducirse con manzanas y dos Gamma Metroid con hierro. Pon a los compañeros en modo seguir.
- **Hormigas rojas.** Clic derecho con la mano principal vacía para viajar entre el mundo principal y la dimensión minera. En la primera llegada se busca suelo seguro y aparece una hormiga de regreso si hace falta.
- **Fósiles.** Cada uno de los cuatro minerales fósiles de gusano admite un balde de agua en la mesa para recuperar el huevo. La receta devuelve el balde vacío según las reglas de fabricación de Minecraft.
- **Equipo.** Las herramientas y la armadura Ultimate recuperan sus encantamientos al entrar sin encantamientos al inventario. El pico de esmeralda recibe Toque de seda. La azada Ultimate prepara e hidrata hasta nueve parcelas y admite un bloque de desnivel. La pala de amatista tiene receta.
- **Doom Worm.** Atraviesa el terreno y sus cien segmentos siguen el recorrido de la cabeza. El atributo de salud del motor llega a 1024. El daño normal se ajusta para que 300 puntos consuman una décima parte de su vida efectiva. La orden de muerte directa conserva su efecto.

## Contenido adaptado a partir de texturas del JAR antiguo (0.3.x)
> Big Bertha: la tabla de abajo fue la receta adaptada hasta 0.15.0. Desde 0.16.0 rige la clásica (ver la sección
> del Water Dragon al final).

El archivo 1.12.2 contiene imágenes de objetos que esa compilación nunca registró. Para esta edición se añadieron recetas y valores propios para Big Bertha, el arco Ultimate, los equipos de rubí y ojo de tigre y las palomitas. Los materiales se pueden obtener en supervivencia. El libro de recetas desbloquea las fórmulas al encontrar un ingrediente.
 
| Objeto | Cómo se obtiene |
|---|---|
| Hoja de Big Bertha | Dos dientes de T-Rex en el centro superior e inferior. En la fila central, espada Ultimate, diente de gusano y espada Ultimate. |
| Guarda de Big Bertha | Receta sin forma con un lingote de titanio y una escama de polilla, de basilisco y de escorpión emperador. |
| Empuñadura de Big Bertha | Combina un gran martillo, una garra de mantis, una baba verde y un lingote de uranio en cualquier orden. |
| Big Bertha | Hoja, guarda y empuñadura en una columna, de arriba abajo. |
| Arco Ultimate | Arco, hilo, titanio y uranio. Dispara flechas y recibe Poder V e Irrompibilidad III. |
| Rubí y ojo de tigre | Busca sus menas al explorar terreno nuevo. Cada gema tiene bloque de almacenamiento, cinco herramientas y cuatro piezas de armadura. |
| Palomitas | Cocina maíz en un horno. |

## Alcance y verificación
Se incluyeron las 35 criaturas registradas, 35 huevos, 106 recetas y 25 tablas de botín de entidades. Los compañeros con botín condicionado por domesticación lo sueltan mediante su lógica de servidor. Las hormigas y algunos insectos carecían de botín propio en el JAR antiguo. Los dientes de gusano, la garra de mantis y la escama de polilla se conservan como materiales de progresión del port. Las texturas de los pájaros, mariposas y polillas varían entre individuos.
 
En las pruebas de versiones anteriores se construyeron las 35 especies, comprueba los huevos, genera la mazmorra y ejecuta el viaje de ida y vuelta con un jugador simulado. Comprueba muertes y botín de varias especies, enjambres, domesticación, cría de la vaca roja, azada de área, encantamiento de espada, equipo y daño efectivo del Doom Worm. El escenario plano del servidor de pruebas incorpora la definición minera del mod. Una prueba independiente evalúa 24 poses para cada una de las 35 especies y comprueba movimiento y coordenadas finitas. Falta comprobar visualmente en una partida la escala y las transiciones de cada modelo.
 
Varias especies todavía comparten parte de la IA de navegación y combate. Quedan diferencias con los ciclos de emboscada de los gusanos, la selección de presas, la generación de terreno y algunos ataques especiales del original. La jaula conserva el nombre y los datos indicados de mascotas; el estado individual de otras criaturas se recrea al liberarlas.
 
## Código fuente
El directorio proyecto contiene src, la configuración y el wrapper de Gradle. Con JDK 25 puedes ejecutar gradlew.bat build en Windows. El binario distribuido se compiló con javac de JDK 25 contra Minecraft 26.2 y NeoForge 26.2.0.93. El wrapper requiere descargar sus dependencias y su ejecución completa queda sin verificar.


## Mantis en 0.2.1
La mantis es un minijefe volador con barra de jefe, 120 puntos de vida, 10 de armadura y 16 de ataque base. Al derrotarla suelta una garra. La garra sirve para fabricar Big Bertha o como arma de mano principal. Un golpe normal completamente cargado causa 7 puntos contra un objetivo sin armadura y recupera 1 punto de salud del portador herido. El valor de 7 es un ajuste de esta edición.

Vortex aparece raramente sobre el suelo de la Dimensión de Cristal y tiene huevo invocador. Su textura y modelo plano proceden del JAR 1.7.10; posee 150 puntos de salud, 10 de armadura, 26 de ataque y barra de jefe. Levanta a una criatura próxima en un remolino visible y termina lanzándola. Siempre suelta un Ojo de Vortex, además de un pequeño surtido de minerales. El ojo será un componente de Big Bertha al recuperar los demás ingredientes originales; la receta temporal de la hoja aún no lo exige.

Caterkiller se encuentra raramente en bosques y junglas, con 450 puntos de salud, 18 de armadura y 30 de ataque. Recupera 4 de salud cada segundo mientras permanezca cerca de troncos u hojas; dispara telarañas que ralentizan a sus objetivos y destruye una planta cercana ocasionalmente si `mobGriefing` está activo. Al sobrevivir herido durante 2.400 ticks se transforma en Brutalfly y libera diez mariposas. Al derrotarlo suelta una Mandíbula de Caterkiller y botín de rubí. El modelo de 31 piezas y sus texturas provienen del JAR 1.7.10; el huevo permite invocarlo. Como el Ojo de Vortex, la mandíbula se reservará para reconstruir la receta completa de Big Bertha.

## Combate clásico en 0.2.2
El T-Rex tiene 160 de vida, 22 de ataque y 14 de armadura. Mothra tiene 150 de vida, 12 de ataque y 8 de armadura. En Fácil lanza bolas pequeñas, en Normal elige al azar entre pequeñas y explosivas y en Difícil lanza explosivas. Recupera un punto de salud por disparo. El proyectil explosivo usa la implementación de Minecraft 26.2.



## Criaturas nuevas en 0.3.0
En supervivencia, el escarabajo Hércules y el Triffid aparecen como encuentros poco frecuentes en los bosques y selvas definidos por el port. Para probarlos con comandos usa /summon orespawn:hercules_beetle y /summon orespawn:triffid.

El Hércules tiene 250 puntos de vida, 30 de ataque y 19 de armadura. Su ataque levanta al objetivo. Suelta el gran martillo, un marco, de cuatro a once piezas de carne y puede soltar diamantes o equipo de diamante. Su equipo de diamante admite los sorteos de encantamientos del clásico. El martillo tiene 9000 de durabilidad e impulsa hacia arriba al enemigo golpeado.

El Triffid tiene 100 puntos de vida, 20 de ataque y 12 de armadura. Se abre para atacar. Al recibir un golpe se cierra durante 300 ticks y los golpes mientras está cerrado reinician la espera. Deja de cuatro a nueve unidades de baba verde y un marco. Para esta versión se adaptó como emboscador inmóvil.

Ambas criaturas incluyen su modelo y textura clásicos, pose animada y huevo. ENTIDADES.md contiene la comparación de registros. Las ubicaciones de aparición y la empuñadura de Big Bertha son adaptaciones temporales mientras avanzan las dimensiones y las demás criaturas.

## Laberinto del basilisco en 0.3.2

La pirámide de arenisca marca la entrada. Hay tres trazados obtenidos del generador clásico. Cada uno contiene tres basiliscos persistentes y tres cofres. La frecuencia y ubicación en la dimensión minera son adaptaciones. El fósil sigue disponible.

Los cofres sortean de cinco a diez recompensas. Las 31 entradas del clásico están disponibles (desde 0.40.0 también la jaula con novia, los peces, el corn dog, la caña Ultimate, el bastón del trueno y la manzana mágica). La obsidiana ocupa el lugar de los bloques de teletransporte aleatorio. El equipo de esmeralda del basilisco y el de diamante del escarabajo Hércules recuperan sus sorteos independientes de encantamiento.

Se comprobó la conectividad del espacio interior de las tres plantillas, la ubicación de cofres y guardianes, las tablas y la integridad del paquete. La generación natural y la partida gráfica de esta versión quedan por comprobar en Minecraft 26.2.


## Escorpiones en 0.3.4

Primera versión compilada y probada automáticamente en un servidor NeoForge 26.2.0.93 con Java 25. Cada envío ejecuta `.github/smoke/server_test.py` por RCON y abre el cliente en una pantalla virtual para tomar capturas.

- **Animación.** Se tradujo la de ModelScorpion y ModelEmperorScorpion. Las patas oscilan con el paso; las del emperador además se levantan al avanzar. Pinzas y cola se mueven en cadena, como en el clásico, y en combate lo hacen con más frecuencia. El emperador mueve las mandíbulas.
- **Presas.** El común caza animales, aldeanos, jugadores, arañas, creepers y Velocity Raptor, a 8 bloques. El emperador ataca a todo salvo endermans, creepers, otros escorpiones e insectos pequeños, a 24 bloques. Ninguno recibe daño de cactus.
- **Aparición natural.** Solo con poca luz, como los monstruos del clásico. El emperador, además, a partir de la altura 50 y si no hay otro emperador en 20 bloques.
- **Comprobado en servidor.** Estadísticas, botín de ambos, huevos desde dispensador, jaulas llenas que liberan, jaulas vacías que capturan, caza de una vaca, veneno e invocación de escorpiones del emperador.
- **Mantis.** Aparecía con peso 10 en todo el mundo principal y a cualquier altura; en una prueba surgieron cuatro jefes en minutos. Ahora sigue al clásico: peso 1, altura 50 o más y ninguna otra mantis en 32 bloques. Los biomas siguen siendo todos los del mundo principal; el clásico la limitaba a bosques, colinas boscosas, jungla, llanuras, pantanos y bosque de abedules, entre otros.
- **Aviso de ajustes experimentales.** Al abrir un mundo con el mod, Minecraft avisa una vez de ajustes experimentales por la dimensión minera. Basta con aceptar.


## Hormigas arcoíris e inestable en 0.3.5

Clic derecho con la mano principal vacía sobre la hormiga. Desde cualquier dimensión lleva a la suya; dentro de ella, devuelve al mundo principal. Al llegar aparece una hormiga de vuelta si no hay ninguna cerca. Ambas son pasivas, tienen 1 de vida y huyen al recibir daño.

| Hormiga | Dimensión | Cómo es |
|---|---|---|
| Arcoíris | `orespawn:villages` (Villages del clásico) | Terreno normal sin océanos (las cuencas se rellenan hasta la altura 64), con un solo bioma de llanura y aldeas cada 9 chunks, en vez de 32. Aparecen luciérnagas, vacas rojas, mariposas y polillas, y hay hormigueros rojo, arcoíris e inestable. |
| Inestable | `orespawn:danger` (Danger Dimension) | Mundo plano: lecho de roca, seis capas de tierra y césped, con entre 1 y 10 árboles retorcidos por chunk. Aparecen mariposas, polillas, luciérnagas y el escarabajo Hércules. |

Los hormigueros arcoíris e inestable aparecen sobre césped en el mundo principal (uno cada 120 chunks de media, la frecuencia del clásico) y generan sus hormigas como el rojo. También hay huevos.

Comandos para probar:
- `/summon orespawn:rainbow_ant` y `/summon orespawn:unstable_ant`
- `/give @s orespawn:rainbow_ant_block` y `/give @s orespawn:unstable_ant_block`
- `/execute in orespawn:villages run locate structure orespawn:village`
- `/execute in orespawn:danger run tp @s 0 -56 0`

Adaptaciones provisionales:
- **Criaturas de estas dimensiones.** Desde 0.23.0 todas las criaturas clásicas están portadas y aparecen en sus dimensiones.
- **Hojas de manzano.** Los árboles retorcidos usan hojas de roble persistentes en lugar de las hojas de manzano.
- **Mascotas.** El clásico llevaba consigo las mascotas que no estaban sentadas; el port todavía no lo hace.
- **Vaca roja.** Se dibuja con el modelo de vaca de 1.7.10 que usaba el clásico. El modelo de vaca actual tiene otra disposición de textura y deformaba `red_cow.png`.


## Correcciones de 0.3.6

- **Escorpiones y hormigas.** El escorpión común y el emperador ya no atacan a ninguna de las tres hormigas (roja, arcoíris e inestable), como en el clásico, donde todas heredan de EntityAnt.
- **Clic sobre las hormigas.** Se restauró el margen de clic de 1.7.10 (0,1 por lado). Con la caja de 0,1 bloques, el clic solía dar en el suelo.
- **Llegada.** El jugador y la hormiga de vuelta ya no aterrizan sobre troncos ni hojas; con 1 de vida, la hormiga moría al bajar de un árbol retorcido.
- **Prueba de supervivencia obligatoria.** El servidor solo coloca los hormigueros. Con un jugador al lado, cada hormiguero genera su primera hormiga; se viaja con ella y se regresa con la que aparece al llegar, sin preparar hormigas en el destino. Los comandos de la prueba solo aceleran los ticks aleatorios, inmovilizan a la hormiga elegida, orientan la cámara y, para el regreso, nivelan unos bloques de suelo frente a la hormiga.
- **Nota.** La hormiga de vuelta aparece donde llega el jugador, pero se mueve: si tardas, puede alejarse unos bloques.

## Jefes clásicos en 0.10.0

Se portan 20 criaturas del JAR 1.7.10 que faltaban. Los modelos y las animaciones se generaron desde las clases `Model*` originales (geometría, pivotes y rotaciones exactos; la animación traduce `render`/`setRotationAngles` instrucción por instrucción). Vida, ataque, armadura y experiencia salen de `MobStats` y de cada constructor; el botín, de `dropFewItems`. Las hitboxes se midieron sobre cada modelo.

- **Danger Dimension:** Creeping Horror, Terrible Terror, Lurking Terror, Nightmare (PitchBlack, escala 4 como en el clásico salvo desde spawner), Leaf Monster y Ender Reaper, con los pesos de `setIslandCreatures`.
- **Villages:** Bomb-Omb (explota junto a su objetivo), Robo-Pounder, Robo-Gunner, Robo-Warrior, Robo-Sniper y Jeffery. Los cuatro últimos disparan Cargas láser de robot (16 de daño y 1 s de fuego).
- **Crystal:** Crystal Urchin (incendia 5 s), Crab (escala 0,35 natural, 1 desde huevo) e Irukandji en el agua.
- **Chaos:** la lista de `setChaosCreatures`, incluidos Hammerhead y Molenoid (excava terreno blando hacia su presa si `mobGriefing` está activo).
- **Océano y pantano:** Sea Monster y Sea Viper (veneno al 50 %); se secan fuera del agua y se curan dentro.
- **Objetos de botín nuevos:** Carga láser de robot, Pistola de rayos (dispara cargas del inventario), Ajustador de Actitud (Bertha con el material HAMMY: 82 de daño), carne de cangrejo, escamas y lengua, nariz de Molenoide, Irukandji muerta, fragmento de Cuidador del Zoo, kits de robots, lanzacreepers, atrapaorbes, semilla de árbol de experiencia y repelente de creepers. Los cinco últimos todavía no tienen su función clásica.
- Las criaturas genéricas ya portadas ahora dan la experiencia del clásico (antes daban 0).

Adaptado: Jeffery no tiene la animación procedural de piernas del clásico; el Robo-Warrior no usa su escudo; Ender Reaper y Ender Knight se teletransportan con la lógica del enderman.

## Configuración de vida, armadura y ataque (0.10.1)

`config/orespawn-mobs.toml` (se crea al iniciar) tiene una sección `creatures.<id>` por criatura con `health`, `armor` y `attack`.
Los valores por defecto son los del port; los cambios se aplican a las criaturas nuevas y a las que se cargan desde el mundo.

## Armas gigantes (0.11.0)

Modelos 3D en mano generados desde ModelBertha, ModelSlice, ModelHammy, ModelBattleAxe, ModelQueenBattleAxe y ModelChainsaw,
con el tamaño del 1.7.10 (un píxel del modelo = escala clásica en bloques). En el inventario, el suelo y los marcos se ve el icono plano.

| Arma | Alcance del golpe | Efecto al golpear lejos |
|---|---|---|
| Big Bertha, Slice | 9 bloques | 10 s de fuego, empuje fuerte |
| Royal Guardian Sword (`orespawn:royal`) | 10 bloques | empuje |
| Attitude Adjuster | 8 bloques | explosión pequeña (respeta mobGriefing) |
| Battle Axe, Queen Scale Battle Axe, Chainsaw | normal | solo modelo grande; la motosierra suena al blandirla |

Recetas clásicas: Slice = Big Bertha + lingote de hierro; Attitude Adjuster = 2 Ultimate Sword + Big Hammer + Green Goo;
Battle Axe = Ultimate Sword + Ultimate Axe + Green Goo; Queen Scale Battle Axe = 4 escamas de la Reina + 3 lingotes de hierro;
Chainsaw = Ultimate Axe rodeada de 8 bloques de redstone.

En 0.11.1 Big Bertha, Slice y la Royal Guardian Sword tienen modelos nuevos más detallados (hoja afilada por tramos,
nervio central, guarda ornamentada, pomo y empuñadura con textura de cuero), conservando colores y tamaño del original.
La Royal deja de compartir el modelo de Slice.
En 0.11.2 también se rehicieron Attitude Adjuster (mazo de madera con bandas de hierro), Battle Axe, Queen Scale Battle Axe
(metal morado con filos rosados y gema) y Motosierra (motor rojo, espada con cadena).

## Etiquetas comunes y compatibilidad (0.11.5)

Los minerales del mod usan las etiquetas comunes `c:` de NeoForge, para que otros mods los reconozcan y para aceptar los suyos:

| Material | Gema / lingote | Pepita | Mineral | Bloque |
|---|---|---|---|---|
| Rubí | `c:gems/ruby` | | `c:ores/ruby` | `c:storage_blocks/ruby` |
| Amatista | `c:gems/amethyst` | | `c:ores/amethyst` | `c:storage_blocks/amethyst` |
| Ojo de tigre | `c:gems/tigerseye` | | `c:ores/tigerseye` | `c:storage_blocks/tigerseye` |
| Uranio | `c:ingots/uranium` | `c:nuggets/uranium` | `c:ores/uranium` | `c:storage_blocks/uranium` |
| Titanio | `c:ingots/titanium` | `c:nuggets/titanium` | `c:ores/titanium` | `c:storage_blocks/titanium` |

Además: `c:gems`, `c:ingots`, `c:nuggets`, `c:ores`, `c:storage_blocks`, `c:ores_in_ground/stone` y `c:ore_rates/singular`.
Las recetas de herramientas, armaduras y bloques aceptan la etiqueta (sirve el rubí o el titanio de otro mod), y las
herramientas de rubí, amatista y ojo de tigre se reparan con cualquier gema de su etiqueta. La amatista vanilla también
está en `c:gems/amethyst`, así que sirve en esas recetas.

## Materiales, minerales y generación (0.11.6)

Herramientas con los valores clásicos de OreSpawn (usos, velocidad, daño, encantabilidad); el nivel 3 clásico es diamante y
4–5 (que pasaba al diamante) es el nivel netherite actual:

| Material | Nivel | Usos | Velocidad | Daño extra (espada) | Encantabilidad |
|---|---|---|---|---|---|
| Esmeralda | diamante | 1300 | 10 | 6 (10) | 75 |
| Ojo de tigre | netherite | 1600 | 12 | 8 (12) | 75 |
| Amatista | netherite | 2000 | 11 | 11 (15) | 70 |
| Rubí | netherite | 1500 | 11 | 16 (20) | 85 |
| Ultimate (titanio + uranio) | netherite | 3000 | 15 | 36 (40) | 100 |

Armaduras con la protección clásica por pieza (casco, peto, grebas, botas) —antes estaban invertidas— y dureza y
resistencia al empuje modernas: rubí 4/9/8/4, ojo de tigre 4/8/7/4, amatista 4/8/7/3, esmeralda 3/8/6/3, polilla 2/7/5/2,
Ultimate 6/12/10/6, Mobzilla 7/13/11/7, Real 8/14/12/8, Reina 9/16/14/9.

Generación adaptada al mundo actual (el suelo pasó de y=0 a y=-64; las profundidades clásicas se desplazan igual) y
variantes de pizarra profunda para cada mineral:

| Mineral | Altura Y | Vetas por chunk | Tamaño |
|---|---|---|---|
| Rubí | −64 a −14, y 0 a 48 | 32 + 9 | 3 |
| Amatista | −64 a −39, y 0 a 32 | 8 + 3 | 6 |
| Uranio | −64 a −34, y 0 a 40 | 12 + 6 | 4 |
| Titanio | −64 a −44, y 0 a 32 | 12 + 6 | 4 |
| Ojo de tigre | −64 a −24, y 0 a 24 | 4 + 3 | 4 |
| Criaturas (33 tipos) | 50 a 128 | ~0,75 por tipo (≈25 en total, cerca de las 28 del clásico) | 4 |
| Mobzilla, The King, The Queen y partes | 50 a 128 | igual que antes (1 cada 10–45 chunks) | 2–3 |

`data/factorycraft/data_maps/item/forge_materials.json` trae las estadísticas de forja de estos materiales para FactoriaCraft
(durabilidad, velocidad, daño, encantabilidad, nivel, color): las gemas con los valores clásicos y el daño en la escala de
FactoriaCraft; el titanio y el uranio, que forman el equipo Ultimate, entre la netherite y el Ultimate. Si
FactoriaCraft no está instalado, el archivo no hace nada.

### Encantamientos de fábrica de las armaduras (0.11.8)

Como en el 1.7.10 (ArmorStats), al fabricarlas, en el botín y en el inventario creativo. Protecciones e Irrompibilidad en
todas las piezas, Respiración y Afinidad acuática en el casco, Caída de pluma en las botas:

| Armadura | Todas las piezas | Casco | Botas |
|---|---|---|---|
| Polilla | Protección III, contra fuego III, contra explosiones III | | Caída de pluma V |
| Ultimate | Protección V, fuego V, explosiones V, proyectiles V, Irrompibilidad V | Respiración III, Afinidad acuática | Caída de pluma III |
| Mobzilla | Protección X, fuego X, explosiones X, proyectiles X, Irrompibilidad V | | Caída de pluma X |
| Real | Protección X, fuego X, explosiones X, proyectiles X, Irrompibilidad V | Respiración I, Afinidad acuática | Caída de pluma X |

La Reina no traía encantamientos en el original. Respiración III e Irrompibilidad V del Ultimate son una mejora sobre el
original (traía Respiración II y nada de Irrompibilidad). El juego corta la protección total en un 80 % de reducción.

### Topes de armadura para los sets jefe (0.11.9)

Los valores clásicos pasan los topes vanilla (Real 42 de armadura, Reina 48; Protección X en Mobzilla y Real), y los jefes
pegan acorde. Por eso:

- Armadura hasta 100 (antes 30) y dureza hasta 50 (antes 20).
- Reducción por armadura: la fórmula vanilla, pero sobre 30 de armadura el tope de 80 % sube 0,5 % por punto, hasta 90 % con
  50 (Ultimate 34: 82 %, Real 42: 86 %, Reina 48: 89 %).
- Encantamientos de protección: sobre 20 puntos el tope de 80 % sube 0,25 % por punto, hasta 85 % con 40 (Protección X
  en las 4 piezas).

Con 30 de armadura o menos y 20 puntos de protección o menos, todo funciona igual que en vanilla.

### Diálogo de la transformación en El Rey Definitivo (0.11.10)

Durante los 25 s en que el Príncipe adulto recién transformado carga su poder, habla a los jugadores a 128 bloques: agradece
a su dueño por nombre ("Fue divertido, …"), anuncia que es momento de terminar con todo y muestra una cuenta regresiva en
pantalla de 5 a 0. Al llegar a 0 empieza a atacar.

La Princesa adulta, al convertirse en La Reina Definitiva, también habla durante sus 15 s de carga (más triste que el Rey:
se despide de su dueño) y cuenta de 3 a 0 antes de atacar.

### La historia del Rey y la Reina Definitivos (0.12.0)

- **Último intento:** durante la cuenta regresiva, si el dueño se agacha cerca (24 bloques) con un bloque de diamante en la
  mano, el jefe le responde y le da 5 segundos más. Una sola vez; la pelea no se evita.
- **Tormenta:** al empezar la cuenta el cielo se cierra en tormenta; en el 0 cae un rayo (solo visual) junto al jefe.
- **Arena:** donde terminó la cuenta queda una arena de 48 bloques de radio. Quien sale (en supervivencia, a menos de 128
  bloques) recibe Lentitud II y ve el borde.
- **Música de jefe** (la de la pelea del dragón) mientras haya un Rey o Reina Definitivos a 128 bloques.
- **Burlas:** si el dueño muere en la pelea o huye a más de 128 bloques, el jefe lo comenta.
- **Rey y Reina juntos:** se hablan una vez si están a 64 bloques; si uno muere, el otro entra en furia (+25 % de daño y
  +50 % de velocidad) con su propia línea.
- **Últimas palabras y recuerdo:** al morir dicen unas palabras al dueño y sueltan la *Corona del Rey Definitivo* o la
  *Tiara de la Reina Definitiva*, con el nombre del dueño en la descripción.
- **Logros:** pestaña OreSpawn con *Fue divertido* (derrota al Rey o Reina que criaste) y *Regicidio* (derrota a ambos).
- **Presentaciones:** Mobzilla, Kraken, Vortex y Caterkiller aparecen con título y sonido la primera vez; la metamorfosis
  del Caterkiller en Brutalfly también.

## Mobzilla Espacial (criatura propia del port, 0.13.0)
No existe en OreSpawn clásico. Es un Mobzilla hecho de cielo nocturno, con cúmulos de cristal en los hombros y las
rodillas (se mueven con brazos y piernas).
- **Aparición:** unos 12 s después de que muere el Dragón del End en el End, cae como estrella fugaz cerca de la isla
  central y aterriza con una onda de choque. No aparece de forma natural. También tiene huevo y `/summon orespawn:space_mobzilla`.
- **Dificultad:** 8000 de vida, 250 de daño, 24 de armadura, golpe máximo recibido 600. Más que Mobzilla (4000/175/21) y
  bastante menos que el Rey Definitivo (21 000/700), que sigue siendo el jefe más difícil.
- **Escudo de asteroides:** seis rocas giran alrededor de sus piernas, al alcance de la espada; cada una se rompe con
  3 golpes (cuerpo a cuerpo o flechas). Mientras quede alguna recibe solo el 20 % del daño.
- **Gravedad:** marca un anillo de partículas y luego atrae a los jugadores cercanos y los eleva (Levitación); la caída duele.
- **Lluvia de meteoritos:** marca con fuego 6 puntos alrededor de su objetivo y 2,5 s después caen meteoritos que explotan
  (respetan la regla de daño de criaturas al terreno).
- **Aliento cósmico:** en lugar de bolas de fuego carga 1,5 s y dispara un rayo de 64 bloques (80 de daño y Lentitud II).
- **Fase 2 (mitad de vida):** +35 % de velocidad, ataques un tercio más frecuentes, 9 meteoritos y el escudo vuelve
  (y se regenera 45 s después de romperse).
- **Botín:** 44–68 escamas cósmicas, estrellas del Nether, cristales del End y gemas.
- **Armadura cósmica:** se fabrica con escamas cósmicas (mismos patrones que la de Mobzilla). 7/14/12/7, dureza 4,5,
  durabilidad 1500, Protección X y Caída de pluma X en las botas. Con el set completo: sin daño por caída y Salto II.

## Progresión clásica: Utopía, altares reales y castillos de desafío (0.14.0)
Las estructuras se generaron ejecutando los métodos originales de 1.7.10 (`GenericDungeon.makeKingAltar`,
`makeQueenAltar`, `makeEnormousCastle`, `makeEnormousCastleQ`) en un intérprete del bytecode, con los mismos números
aleatorios de Java: cada bloque, cofre y generador sale de ahí y se guardó como plantilla de estructura.
- **Hormiga negra (EntityAnt).** 1 de vida, pasiva. Sale del hormiguero clásico (`ant_block`, el más común en el mundo
  normal) y con clic derecho y la mano vacía lleva a **Utopía** o devuelve al mundo normal. Las hormigas rojas ahora
  salen de su propio hormiguero (`red_ant_block`), como en el clásico.
- **Utopía.** Dimensión pacífica sin monstruos, terreno de llanuras con flores, minerales del mod y criaturas pasivas
  (mariposas, luciérnagas, vacas rojas, polillas). Se puede dormir y reaparecer allí.
- **Altares del Rey y la Reina (Utopía).** Estructuras raras de 61×59×61: cuarzo y oro para el Rey, obsidiana, rubí y
  amatista para la Reina. En el centro hay un cofre con el **huevo del Rey** o de la **Reina**.
- **Castillos de desafío (Peligro).** Torres de 1 a 6 pisos (más probable 4–6) de lecho de roca o de obsidiana, con
  generadores de criaturas en cada piso, cofres con botín creciente (esmeralda → rubí → huevos) y bloques
  teletransportadores. El castillo de 6 pisos guarda arriba el **huevo del Príncipe** (o de la Princesa) y la armadura
  Real (o de la Reina).
- **Sueño del Minero (Miner's Dream).** Se usa sobre un bloque alineado con el jugador (misma fila en X o en Z) y abre
  un túnel recto de 64 bloques de largo, 11 de ancho y 5 de alto a la altura de los pies. Quita piedra, tierra, grava,
  netherrack, piedra del End, piedra de cristal, agua y lava; los minerales quedan en las paredes. La grava, la arena y
  los líquidos que quedan justo encima se tapan con piedra labrada (piedra de cristal en la Dimensión de Cristal), salvo
  que encima de esa fila no haya nada. Pone una antorcha cada 5 bloques sobre suelo de piedra. Se apila de a 16 y vuelve
  al botín del primer piso de los castillos. Receta clásica: 3 cactus, 3 bloques de redstone y 3 pólvoras.
  Adaptado: también quita granito, diorita, andesita, toba y pizarra profunda, que no existían en 1.7.10, y usa la
  antorcha extrema donde el clásico ponía la de cristal.
- **Bloque teletransportador (RTPBlock).** Al pisarlo, lanza al jugador a 8–24 bloques a un lugar seguro.
- **Generadores de los pisos:** desde 0.24.0 son los del clásico. Rey: Cloud Shark, Lurking Terror, Rotator, Bee,
  Mantis y Mothra. Reina: Rotator, Bee, Mantis, Mothra, Brutalfly y Vortex, con el CaterKiller como guardián del primer
  piso del castillo más difícil (antes eran Gammametroid, Mantis y cerdos).
- **Adaptado:** la antorcha de cristal se reemplazó por la antorcha extrema. Los objetos de cofre que no existen en el port
  (armaduras de cristal rosa y de experiencia, Magic Apple, espadas de rata, hada, veneno, pesadilla,
  Thunder Staff, Squid Zooka, Zoo Keeper y huevos de criaturas faltantes) se omiten del botín.

## Jaulas (0.12.0, integradas en main en 0.15.0)

Como en el 1.7.10, clic derecho lanza la jaula (también apuntando a una criatura). Una jaula vacía que golpea una criatura
se cierra 8 de cada 10 veces (humo, chispas rojas y un estallido agudo) y, si la criatura cabe en una jaula, la atrapa con su
segunda probabilidad clásica (p. ej. Mothra 6/10, Caterkiller 3/10, Kraken 5/100). Cae la jaula llena; si falla, cae la vacía.
Una jaula llena se abre usándola sobre un bloque o lanzándola, y deja una jaula vacía.
Hay 78 jaulas: las 32 anteriores, 24 criaturas de OreSpawn ya portadas y 22 de vanilla de la lista clásica. Se dejó fuera
al dragón del End (capturarlo rompería la pelea del End). Las mascotas domesticadas no se pueden enjaular.

## Water Dragon, su guarida y Big Bertha clásica (0.16.0)
Copiado de `WaterDragon`, `ModelWaterDragon`, `WaterBall`, `OreSpawnWorld.addWaterDragonLair` y
`GenericDungeon.makeWaterDragonLair` del JAR 1.7.10.
- **Water Dragon.** 150 de vida, 20 de ataque, 8 de armadura y 100 de experiencia; 1,25 × 1,9 bloques. Camina en tierra
  (velocidad 0,25) y nada en la superficie (0,55). Aparece de día, solo, a y 50 o más, en ríos (peso 5), pantanos (3),
  océanos (2) y costas pedregosas (2). Si sale del agua busca agua a unos 11 bloques; si no la encuentra, se va secando
  (1 de vida de vez en cuando) y desaparece al llegar a 0. En el agua recupera vida poco a poco. Modelo de 24 piezas con
  su animación clásica: la cola ondula por tramos, las patas reman, las aletas y orejas se mecen, la mandíbula muerde o
  queda abierta mientras escupe.
- **Ataque.** Los salvajes atacan a jugadores (no en creativo), monstruos, aldeanos y a Mothra, Spyro, Gammametroid y la
  realeza en 14 bloques. De cerca muerde y empuja fuerte (el doble de alto a los jugadores); de lejos lanza un chorro de
  8 **cargas de agua** (2 de daño, 5 a los creepers, apagan el fuego, 1 de cada 10 deja una carga) y a veces una bola de
  fuego pequeña. No le hacen daño los cactus, otros Water Dragon, los calamares atacantes ni las cargas de agua.
- **Domesticar.** Pescado crudo (bacalao, salmón, pez tropical o globo): 1 de cada 3 lo domestica y lo cura entero; al
  dueño le cura con pescado. Clic derecho del dueño lo sienta o lo levanta; un arbusto muerto lo libera. Domesticado solo
  ataca monstruos, sigue al dueño y no desaparece. Dos Water Dragon se cruzan con **manzana de cristal**; la cría es del
  mismo dueño y crece hasta adulto.
- **Botín.** Siempre una **escama de Water Dragon**, un marco y 9–14 bacalaos; además, 14 de cada 20 veces, uno de
  estos: hacha, pico o pala Ultimate, lingote o bloque de hierro, o una herramienta o armadura de hierro con los
  encantamientos clásicos.
- **Objetos.** Huevo, jaula (se atrapa 32 de cada 100 veces y guarda al dueño), carga de agua (se lanza a mano) y huevo
  fósil (mineral entre y 50 y 128, como los demás fósiles; con un balde de agua da el huevo).
- **Guarida.** En océanos abiertos, muy rara (1 de cada 2.100 chunks, como el clásico: 1 de 6 en la tirada de mazmorras
  por 1 de 350). Sobre el agua quieta construye un islote de arena de 7 × 7 con un árbol cuya copa esconde **4
  generadores** de Water Dragon y un cofre al pie (pescado, herramientas Ultimate, atrapaorbes, bloques de hierro y carne
  podrida). A 10 bloques, un muro circular de piedra luminosa, lapislázuli y huevos fósiles de Water Dragon, y encima un
  techo de lecho de roca con un anillo y una cruz de hierro, abierto en el centro.
- **Big Bertha clásica.** Empuñadura: Ray Gun, gran martillo, garra de mantis, escama de Water Dragon y baba verde. Guarda:
  nariz de Molenoid y escamas de Sea Monster, polilla, basilisco, Nightmare, escorpión emperador y Jumpy Bug. Hoja: dientes
  de Kraken, gusano y T-Rex, espada Ultimate, mandíbula de Caterkiller, lengua de Sea Viper y ojo de Vortex. Big Bertha:
  empuñadura, guarda y hoja. Las cuatro son sin forma, como en el original; los lingotes de titanio y uranio ya no se piden.
- **Adaptado:** el pescado del clásico (un solo objeto) son los cuatro peces crudos de hoy; los pantanos incluyen el de
  manglar; la guarida también sale en océanos cálidos, templados y fríos (en 1.7.10 había un solo océano); la puntería del
  chorro se convirtió a la escala actual. El jefe Dragon, que las cargas no dañan en el clásico, aún no existe.
- **Falta probar jugando:** la IA (buscar agua, morder, el chorro, seguir al dueño, cruzarse) y la guarida en un mundo
  nuevo. La prueba de servidor revisa estadísticas, botín, objetos y que la guarida se construya sobre agua.

## Criaturas pequeñas, tanda 1 (0.17.0)
Copiadas una por una de sus clases del JAR 1.7.10 (entidad, modelo y `ClientProxyOreSpawn`). Los modelos se tradujeron
caja por caja con su animación original (`render()` del modelo clásico, línea a línea).
- **Grillo.** 3 de vida, 0,1 bloques. Huye si lo golpean, salta cada tanto y canta (la mitad de sus llamadas, levantando
  las patas traseras). Sin botín. Bosques, selvas, llanuras, abedules, bosque oscuro, taigas y meseta de sabana (y Utopía).
- **Rana.** 8 de vida. Salta, croa y se come hormigas, mariposas, grillos, mosquitos, luciérnagas y gusanos pequeños
  (3 de daño, se cura al matar). Al recibir un golpe salta lejos. Suelta 4 bolas de slime. Ríos, pantanos, selva,
  Utopía y Cristal. *Pendiente:* besarla (agacharse con la mano vacía) la convierte en príncipe o princesa; llega con
  Girlfriend y Boyfriend.
- **Moneda y polera.** No se mueven (la moneda gira). Aparecen de día, a y 50 o más y solas en 20 bloques. La moneda
  suelta una sola cosa al azar: diamante, esmeralda, pepita de uranio o titanio, una herramienta de esmeralda o su propio
  huevo. La polera suelta 0–2 esmeraldas. Moneda en taigas, bosques y selvas; ambas en la dimensión de Aldeas.
- **Cliff Racer y pez dorado.** Voladores del estilo murciélago: eligen un punto libre y visible a 5–15 bloques, van
  hacia él y eligen otro al llegar. El pez dorado nada por el aire entre y 120 y 140 y se va de noche. Botín (0–2 del
  objeto elegido): Cliff Racer, a veces carne, pepita de uranio o titanio; pez dorado, **bloque de oro**, pepita de uranio
  o titanio. Peligro (islas) y Caos.
- **Lenguado y ballena.** Caminan por el fondo y flotan en la superficie. En tierra buscan agua a 10 bloques; si no hay,
  se secan (la ballena cuatro veces más rápido). En el agua se curan. Se cruzan con manzana de cristal; la ballena sigue
  al pescado y cada tanto lanza un chorro de burbujas y agua. Botín: 1–2 bacalaos el lenguado, 20–44 la ballena. Ballena
  en océanos profundos; ambos en Utopía y Cristal.
- **Pavo real.** 15 de vida. Huye de jugadores y monstruos, caza termitas (6 de daño), pone huevos de pavo real (1 de
  cada 5.000 ticks) y abre y cierra la cola. Suelta **pavo real crudo** (se cocina en horno, ahumador o fogata) y a veces
  una **pluma de pavo real**. Badlands, Cristal y Caos.
- **Rata.** 5 de vida, 3 de ataque, 1 de armadura. En la oscuridad, en grupos grandes. Muerde a todo lo vivo en 9
  bloques salvo ratas, fantasmas, Dungeon Beast y criaturas marinas (no a jugadores en creativo); no se asfixia en
  bloques. Suelta carne podrida. Bosque oscuro, taiga, Cristal y Caos.
- **Vacas dorada y encantada.** Vacas rojas (se ordeñan y se cruzan con trigo) con la textura dorada. La dorada suelta
  manzanas y una manzana dorada; la encantada, más manzanas, dos manzanas doradas y una **manzana dorada encantada**.
  Llanuras, bosques, taigas, champiñones (la encantada), Utopía, Aldeas y Caos.
- **Gacela.** 15 de vida, 1,8 de alto. Mascota como las demás: una manzana la domestica la mitad de las veces, clic del
  dueño la sienta, un arbusto muerto la libera. Salvaje huye de jugadores y monstruos, pasta zanahorias, papas y pasto
  (con `mobGriefing`) y busca a otras gacelas. Domesticada no recibe más de 10 de daño por golpe. Se cruza con manzana de
  cristal. Suelta carne (domesticada, amapolas). Solo en Utopía.
- **Ruby Bird.** La cacatúa de color rubí. Canta de día sin lluvia; matada por un jugador suelta rubí 1 de cada 3 veces
  (si no, plumas). Sale de la **mazmorra del Ruby Bird**: bajo tierra, junto a lava entre y 50 y 6 (1 de cada 15
  chunks), una sala de 10 × 5 × 10 de piedra y piedra musgosa con mineral de rubí, un generador de Ruby Bird y un cofre
  (jaulas vacías, rubíes, herramientas y armadura de rubí).
- **Ardilla listada y lagartija (los "soldados").** Una zanahoria, betarraga o papa le pone un sombrero rojo, azul o
  verde (quien se la da pasa a ser su dueño y la cura); el siguiente clic del dueño la enrola: armadura 3, pluma en el
  sombrero, y cada pocos ticks pelea contra monstruos, soldados de otro color y jugadores que no sean sus dueños (3 de
  daño la ardilla, 6 la lagartija). Un clic la deja vigilando un punto (12 bloques a la redonda) o la suelta; el choclo
  la clona. La **ardilla** (5 de vida) además se domestica con manzana la mitad de las veces, se libera con un arbusto
  muerto, huye de jugadores y monstruos y a veces excava un bloque de tierra; suelta trigo (domesticada, amapolas). La
  **lagartija** (30 de vida, 6 de ataque, 5 de armadura) sigue unos minutos a quien le da tinte, busca agua, caza
  calamares atacantes, arañas y gallinas, y no le hacen daño los cactus. Ardilla en bosques, selvas, llanuras, taigas,
  Utopía, Aldeas y Caos; lagartija en ríos, pantanos y océanos. Ambas se cruzan con manzana de cristal.
- **Objetos.** Huevo de cada una (salvo el Ruby Bird, que no tenía), huevo fósil (salvo la moneda) y jaula para las que
  la tenían en el clásico (la ballena se escapa 2 de cada 10 veces, como en el original).
- **Adaptado:** las criaturas que el clásico ponía como ambientales (grillo, moneda, polera, Cliff Racer, pez dorado,
  pavo real y Ruby Bird) usan la categoría ambiental de hoy, la de los murciélagos; la rata usa la de monstruos para
  respetar la oscuridad y el modo pacífico; la rana y la gacela aparecen como animales. Los biomas de 1.7.10 se pasaron a
  sus equivalentes actuales (megataiga → taigas de abetos y pinos viejos, mesa → badlands). La quinoa del sombrero azul,
  que aún no existe en el port, se cambió por betarraga. El pescado del clásico es
  bacalao. La espada de ratas (que invoca ratas con dueño) aún no existe.
- **Falta probar jugando:** los saltos del grillo y la rana, el vuelo del Cliff Racer y el pez dorado, que lenguado y
  ballena vuelvan al agua, la caza del pavo real y la rata, y la mazmorra del Ruby Bird en un mundo nuevo. La prueba de
  servidor revisa estadísticas, botín fijo, los 45 objetos nuevos y que la mazmorra se construya sobre lava.

## Hostiles y voladores, tanda 2 (0.18.0)
Copiados de sus clases del JAR 1.7.10 como la tanda 1, con sus modelos traducidos caja por caja.
- **Abeja (Bee).** 80 de vida, 12 de ataque, 5 de armadura, 1,5 × 2,5 bloques. Vuela de a 4–12 bloques (si se atasca,
  cambia de rumbo) y cada tanto persigue a quien la golpeó o al jugador, aldeano o novio/novia más cercano que no esté en
  el agua; pica a 4 bloques y envenena 1 de cada 3 veces. En el agua se pica a sí misma. De día, sobre y 50. Suelta 2–11
  de cada uno: pepitas de oro, **caramelo de mantequilla** (nuevo, 4 de comida), dientes de león y azúcar. Bosques, selvas,
  abedules, taigas, sabanas y Caos. La jaula falla 3 de cada 10 veces.
- **Tiburón de las nubes (Cloud Shark).** 15 de vida, 6 de ataque. Nada en el cielo de las islas entre y 120 y 140 y
  muerde a jugadores, mariposas, pájaros, mosquitos, luciérnagas, peces dorados y Cliff Racers. Se va de noche. Suelta
  papel, hilo o hueso. Peligro (islas) y Caos.
- **Rotator.** 35 de vida, 10 de ataque, 8 de armadura. Tres anillos de cristal que giran. Sale de noche en Cristal y
  Caos, rodea a su presa a 2,5 bloques, ataca a 3, lanza chispas, no se quema y las flechas no le hacen nada. De día se
  desvanece si no está peleando (salvo los de generador). Suelta turmalina rosa, ojo de tigre, mineral de carbón de
  cristal o hierro.
- **Raya (Skate).** 8 de vida, 8 de ataque, 4 de armadura. Vive en los mares de Cristal y muerde a jugadores a 2 bloques;
  fuera del agua busca agua y si no hay se seca. Suelta hilo.
- **Fantasma y esqueleto fantasma de calabaza.** 2 y 5 de vida, inofensivos, translúcidos. De noche atraviesan paredes
  hacia el jugador más cercano, gimen o hacen sonar cadenas; al esqueleto a veces le gira la cabeza. Con nombre dejan de
  atravesar bloques. Taiga nevada, taiga, río helado, selva y bosque oscuro. Sin botín ni jaula, como en el clásico.
- **Hada (Fairy).** 40 de vida, 4 de armadura, nueve colores. Revolotea, ataca a monstruos a 8 bloques (2 de daño), brilla
  al parpadear y suelta chispas de noche. Suelta **antorchas de cristal** (nuevo bloque: 6 con mineral de carbón de
  cristal y un palo). Bosque oscuro, Cristal y Caos. El hada con dueño (la que invoca la Fairy Sword, pendiente) lo sigue.
- **Delincuente (Criminal).** 100 de vida, 18 de armadura, 1.000 de experiencia. Abre puertas y persigue a jugadores,
  aldeanos y novios/novias a 20 bloques; cada golpe a un jugador le **roba** la pieza de armadura de más arriba (o, sin
  armadura, el último objeto del inventario). Al morir devuelve lo robado y suelta 10–14 esmeraldas; uno de cada dos
  además pepitas de uranio y titanio. Con botín no desaparece.
- **Conejo de Pascua (Easter Bunny).** 10 de vida. Huye de jugadores y monstruos y cada tanto pone 1–3 **huevos de
  aparición al azar** del mod. Se cruza con manzana de cristal y suelta pollo crudo. Solo aparece el **20 de abril**, la
  fecha que el clásico usaba como Pascua.
- **Objetos.** Huevo de cada una, huevo fósil y jaula (salvo los fantasmas, que no tenían).
- **Adaptado:** la categoría de aparición es la de la lista clásica (ambiental para casi todas, monstruo para el Rotator,
  acuática para la raya). El delincuente conserva la condición clásica (y 100 o más con un aldeano a 36 bloques), así que
  en el mundo normal es muy raro; en la dimensión de Aldeas aparece por su lista. Los fantasmas de Halloween (31 de
  octubre en todos los biomas) se portaron en 0.40.0. El Spider Driver pasa a la tanda 3 junto al Spider Robot que conduce.
- **Falta probar jugando:** el vuelo y los ataques de abeja, tiburón y Rotator, el robo del delincuente, el paso de
  los fantasmas por las paredes, el brillo del hada y los huevos del conejo.

## Mascotas, tanda 3a (0.19.0)
Copiadas de sus clases del JAR 1.7.10 con los modelos traducidos caja por caja. Las tres se domestican con su comida,
se sientan con la mano vacía y siguen a su dueño como el resto de los compañeros del port.
- **Hydrolisc.** 100 de vida, 10 de armadura, nunca recibe más de 10 de daño de un golpe. Vive en pantanos, selvas y
  costas pedregosas. Respira bajo el agua y flota; herido (o cada tanto) busca agua a 10 bloques y se cura en ella. Con
  dueño, le pasa vida mientras tenga más de 20. Se domestica y se cura con bacalao; se cruza con manzana de cristal. No
  desaparece por distancia. Domesticado suelta 2–6 bacalaos.
- **Patito de goma (Rubber Ducky).** 5 de vida. Ríos y costas pedregosas, en bandadas. Flota, busca agua y picotea
  calamares y Attack Squids. Si lo mata un jugador, **vuelve** al lado recordando cuántas veces murió (hasta 10); con 5
  o más es un patito malvado (otra textura), picotea a los jugadores y no se sienta. El recuerdo se borra con el tiempo.
  Bacalao para domesticar, trigo para cruzar. Suelta plumas o su propio huevo.
- **Stinky.** 100 de vida, 6 de armadura, no se quema y los cactus no le hacen daño. 19 colores que cambian cada tanto.
  Camina (y se come el mineral de carbón cercano si mobGriefing está activo) o vuela: herido, cuando su dueño vuela o
  está lejos. Pelea con monstruos a 12 bloques (10 de daño, salvo Mothra) y huye si está casi muerto. Eructa carbón y
  se tira pedos que dejan un objeto según su color (polvo de blaze, semillas, esmeralda, diamante, retoños...).
  Aparece de día en el Nether, las badlands y las islas de Peligro. Se domestica con carne de res.
- **Objetos.** Huevo, huevo fósil y jaula de las tres.
- **Adaptado:** las semillas de árboles frutales del clásico son retoños de vainilla; el recuerdo del patito se guarda
  en el propio patito, no en una lista global. La casa de Stinky sigue pendiente.
- **Falta probar jugando:** el vuelo de Stinky y su minería de carbón, la vuelta del patito al morir y su versión
  malvada, y la curación del Hydrolisc a su dueño.

## Monturas, tanda 3b (0.20.0)
Copiadas de sus clases del JAR 1.7.10 con los modelos traducidos caja por caja. Con la mano vacía uno se sube; la
montura gira con el jinete. Las voladoras van hacia donde mira el jinete mientras avanza y se quedan flotando al
soltar la tecla. Con agacharse uno se baja.
- **Avestruz (Ostrich).** 25 de vida. Cualquiera la monta; corre rápido y salta sola los bloques que encuentra. Con
  manzana se domestica la mitad de las veces y se cura; con un arbusto seco se libera; con otro objeto se sienta sobre
  arena, grava, tierra o pasto. Desierto, costa pedregosa, sabanas y Utopía. Suelta plumas (domesticada, amapolas).
- **Cephadrome.** 300 de vida, 70 de ataque, 16 de armadura. Llanuras y taigas nevadas. No se domestica: cualquiera la
  monta y solo vuela con jinete. Carne de res, pollo o pescado la curan. Pelea con monstruos, Mothra, Leonopteryx,
  Gamma Metroids y Water Dragons salvajes, el dragón del End y los jugadores que la hieren mucho. Suelta 4–9 pepitas
  de uranio y de titanio y 1–5 premios de rubí (espada, herramientas, armadura encantadas) o diamante.
- **Dragón (Dragon).** 200 de vida, 35 de ataque, 14 de armadura, no se quema. Carne de res lo domestica una de cada
  cinco veces; solo lo monta su dueño. El mechero enciende sus bolas de fuego, la pólvora las potencia y el hielo las
  apaga; con bola de nieve pasa a dragón de hielo (blanco, lanza bolas de agua) y con carbón vuelve al fuego. Volando
  con jinete, **A** dispara la bola chica y **D** la grande. Un diamante lo devuelve a dragón bebé, y un diamante al
  dragón bebé domesticado lo hace crecer. Se cura en lava y pelea con monstruos, Mothra y el Kraken. Utopía.
- **Leonopteryx.** 250 de vida, 55 de ataque, 16 de armadura. Utopía, muy raro. Carne de res lo domestica una de cada
  tres veces y un bloque de diamante al instante; solo lo monta su dueño. Salvaje caza monstruos, jugadores y
  animales; domesticado, solo monstruos. Suelta pollo, 16–21 plumas, repelente de Kraken y a veces un hacha de batalla.
- **Objetos.** Huevo, huevo fósil y jaula de las cuatro.
- **Adaptado:** el control de vuelo usa la mirada en vez de la tecla de subir del clásico; la caja del Leonopteryx es
  de 3,5 × 3,5 (en el clásico medía 8,25 de alto y no cabía en ningún lado); los sombreros de soldado del avestruz y el
  bastón del trueno del botín del Cephadrome no se portaron.
- **Falta probar jugando:** montar y volar las cuatro, los disparos del dragón, la caza de las monturas salvajes y el
  crecimiento del dragón bebé con diamante.

## Novia y novio, tanda 3c (0.21.0)
Copiados de Girlfriend y Boyfriend del JAR 1.7.10, con el modelo bípedo clásico (64 × 32) y todas sus texturas.
- **Comunes.** 80 de vida, 8 de ataque, 8 de armadura (más la que lleven puesta), no se queman, nunca reciben más de 10
  de daño por golpe, el cactus no les hace nada, se curan 1 cada 5 segundos y no desaparecen. Siguen a su dueño, pelean
  con creepers y monstruos cercanos y les tiran zapatos (ellas) o controles de videojuego (ellos); con un Ultimate Bow
  en la mano disparan flechas. Con un objeto en la mano también golpean de cerca (Big Bertha llega a 10 bloques). Un
  domesticado ataca a los salvajes de su mismo tipo que se le acercan (celos).
- **Dueño.** Comida los cura (nutrición × 5); cualquier otro objeto pasa a su mano y devuelven lo que tenían (con un
  diamante se sientan); una pieza de armadura se la ponen si tenían la mano vacía. Con la mano vacía devuelven lo que
  llevan o dicen cuánta vida tienen. Rubí los calla, amatista les devuelve la voz, arbusto seco los libera, etiqueta
  los nombra. Un bloque de diamante se los queda (a cualquiera que lo use).
- **Novia.** Una amapola la domestica una de cada tres veces; el diente de león le cambia la ropa (41 tenidas y 18
  bikinis cuando está mojada). Suelta 4–19 tacones rojos, tacones negros, pantuflas y botas (domesticada, también
  amapolas y lo que llevaba).
- **Novio.** Carne de res cocida o pavo real cocido lo domestica una de cada tres veces; cuero o pluma de pavo real le
  cambia la ropa (28 tenidas y 18 trajes de baño). Suelta 10–35 controles de videojuego.
- **Baile.** De noche, sobre o junto a bloques de oro, diamante, esmeralda, rubí, amatista, titanio o uranio, se juntan
  al centro y bailan; los que están cerca copian el paso del más antiguo.
- **Rana.** Agachado y con la mano vacía, besar una rana la convierte en una princesa o un príncipe rana.
- **Aparición.** Playas (mucho), bosques, ríos, costas pedregosas, llanuras, bosques de abedules, taigas, sabanas y
  Utopía. Huevo, huevo fósil y jaula de ambos; la jaula solo atrapa a los salvajes. Los zapatos se pueden lanzar.
- **Adaptado:** no muestran en el cuerpo lo que tienen en la mano ni la armadura puesta (sí la usan); aceptan cualquier
  armadura (el clásico solo la de cristal rosa y la de ojo de tigre); el modo San Valentín, el modo "bro" y el viaje en
  ascensor no se portaron; el tope de armadura de 23 no se aplica.
- **Falta probar jugando:** domesticar, dar objetos y armadura, el baile, el beso de la rana, los celos y que las
  voces suenen con su tono.

## Robots, tanda 3d (0.22.0)
Copiados de SpiderRobot, AntRobot y SpiderDriver del JAR 1.7.10. Las patas de los robots se portaron tal cual: cada
pie se agarra de un bloque hasta que el cuerpo se aleja demasiado y entonces busca apoyo más adelante.
- **Araña robot (Robot Spider).** 1500 de vida, 100 de ataque, 16 de armadura, no se quema. Flota sobre ocho patas
  enormes. Con la mano vacía cualquiera se sube (queda más alta al montarla); avanza hasta 0,45 por tick y gira con el
  jinete. Montada, muerde lo que tiene delante a 12 bloques y pisotea lo que está entre 12 y 18 (un décimo del daño).
  No ataca arañas ni robots araña. Lingotes de hierro la reparan (hasta 100). Suelta 14–27 piezas de redstone
  (polvo, repetidores, comparadores, bloques, dispensadores, pistones, palancas y placas de presión).
- **Robot hormiga roja (Robot Red Ant).** 300 de vida, 30 de ataque, 16 de armadura, seis patas. Hecho con su kit es
  tuyo y se monta igual (muerde a 6 y pisotea entre 6 y 9); encontrado sin dueño, persigue y ataca lo que ve en 24
  bloques y no deja que lo monten. Suelta 7–13 piezas de redstone o hierro.
- **Araña piloto (Spider Driver).** Araña de 16 de vida y 20 de armadura (8 manejando). Busca una araña robot vacía a
  25 bloques, se sube y la lleva hacia lo que ve a 35 bloques; mientras la maneja, el robot ataca. Su mordida envenena
  la mitad de las veces. Huevo, huevo fósil y jaula.
- **Kits.** El kit de araña robot y el de robot hormiga roja (ya estaban en el botín de castillos y de Jeffery) ahora
  construyen el robot sobre el bloque donde se usan.
- **Adaptado:** la araña piloto no trepa paredes; los robots no pisan el pasto (en el clásico solo pasaba en la
  pantalla del jugador); el refugio de arañas y el de hormigas rojas (mazmorras) siguen pendientes.
- **Falta probar jugando:** montar y manejar los dos robots, que las patas se vean bien al caminar y subir cuestas, y
  la araña piloto manejando un robot.

## Islas flotantes (0.23.0)
Copiadas de Island, IslandToo e IslandBlock del JAR 1.7.10. Con ellas ya están portadas las 114 criaturas clásicas.
- **Bloque de isla.** Planta brillante (luz 13) que se pone sobre un bloque sólido. Al primer tick aleatorio lanza de 1
  a 3 islas entre 12 y 66 bloques más arriba (solo donde hay 21×21 de aire libre) y desaparece: 1 de cada 25 es clara
  y el resto oscuras. Aparece sobre el césped de la Danger Dimension (1 de cada 10 chunks), que es la dimensión de
  las islas del clásico, y lo sueltan los núcleos de isla al morir (0 a 2).
- **Isla flotante clara (Island).** Isla redonda de 3 a 6 bloques de radio (1 de cada 40, de 6 a 10): micelio con
  hongos encima, piedra del End con mena de diamante debajo y, muy rara vez, lava. Cada 73 ticks avanza en una
  dirección cualquiera, que cambia de vez en cuando, y a veces le crece un Triffid. Si su borde choca con piedra, la
  piedra explota.
- **Isla flotante oscura (IslandToo).** Isla cuadrada y escalonada de césped con flores y árboles pequeños, sobre
  piedra con un solo tipo de mena por isla (carbón, hierro, esmeralda, oro, titanio, uranio, rubí o amatista) y muy rara
  vez un bloque de tesoro. Avanza en línea recta por un eje cada 42 ticks. Si choca con piedra del End (una isla
  clara), explota. Los golpes la recentran en su bloque y no la empujan.
- Los núcleos son tres cubos que giran dentro de la isla, no despawnean y no tienen huevo (tampoco en el clásico).
- **Adaptado:** las flores rosa y azul del clásico son tulipanes rosados y acianos; el tronco y las hojas de los
  árboles pequeños son de roble; los bloques de perla de Ender y de ojo de Ender todavía no existen en el port y esas
  tiradas quedan en piedra. Las explosiones respetan `mobGriefing`. IslandSpeedFactor e IslandSizeFactor quedan fijos
  en su valor por defecto (2).
- **Falta probar jugando:** que las islas avancen sin dejar restos, los choques entre islas, el bloque de isla en la
  Danger Dimension y el aspecto de los núcleos.

## Huevos fósiles, jaulas y castillos (0.24.0)
Primera tanda de lo que marcó la auditoría frente a la 1.7.10.
- **44 huevos fósiles nuevos** (Ancient Dried ... Spawn Egg), con su textura clásica. Aparecen en la piedra del mundo
  principal como los demás (altura 50–128). Con un cubo de agua dan el huevo de la criatura. Los de mobs vanilla
  (araña, murciélago, calamar, gallina, esqueleto, slime, piglin zombificado, enderman, araña de cueva, lepisma, cubo de
  magma, bruja, oveja, lobo, champiñaca, ocelote, blaze, esqueleto wither, dragón, gólems, Wither y aldeano) dan el
  huevo de vanilla. Los del mod: Jumpy Bug, Spit Bug, Creeping Horror, Terrible Terror, Triffid, Nightmare, Lurking
  Terror, Ender Knight, Ender Reaper, Leaf Monster, Crystal Urchin, Vortex, Irukandji, Hercules Beetle, Crab,
  CaterKiller, Molenoid, Sea Monster, Sea Viper y Hammerhead. Nueve piezas de huevo fósil de Mobzilla hacen el huevo
  fósil de Mobzilla.
- **Jaulas nuevas:** pájaro, Jumpy Bug (falla 6 de cada 10 veces, como en el clásico) y Nightmare (falla 7 de cada
  10). La del dragón del End sigue fuera a propósito.
- **Castillos de desafío:** los generadores de cada piso son ahora los clásicos (ver la sección de los castillos).


## Comida y cultivos (0.25.0)
Segunda tanda de la auditoría, copiada de la 1.7.10.
- **Sal:** mena de sal en la piedra del mundo principal (altura 50–128). Da 8 de sal al fundirla. Las hormigas de viaje
  y las hormigas rojas se hacen daño al pisarla, como en el clásico.
- **Comidas nuevas:** mantequilla, queso, tocino (crudo y cocido; el cocido da regeneración y fuerza), perrito de maíz
  (crudo y frito), carne de cangrejo cocida, Crabby Patty, ensalada, sándwich BLT, palomitas con mantequilla, con
  mantequilla y sal, bolsa de palomitas y pizza. La pizza se pone en el suelo y se come en 6 porciones, como la tarta.
  El caramelo de mantequilla ahora da velocidad y salto.
- **Cultivos:** rábano, fresa y arroz se plantan en tierra trabajada (el arroz también en hierba de cristal). Tomate,
  lechuga y quinoa crecen como en el clásico: el tomate y la quinoa suben como tallo y la lechuga crece en su sitio.
- **Dónde aparecen:** rábanos y lechugas en la hierba del mundo principal, fresas en los bosques, tomates en llanuras,
  Utopía y aldeas, arroz y quinoa en la hierba de cristal de la dimensión de cristal.
- **Adaptado:** los cultivos salvajes aparecen ya maduros. Las recetas siguen las clásicas, con ingredientes de vanilla
  donde el clásico usaba ids numéricos.
- **Por probar jugando:** el crecimiento de los tallos y que las recetas salgan en el libro de recetas (no tienen logro
  propio todavía).

## Herramientas y armaduras (0.26.0)
Tercera tanda de la auditoría, con los valores clásicos de WeaponStats y ArmorStats.
- **Herramientas nuevas:** madera de cristal (300 usos, nivel hierro), cianita (piedra de cristal, 800 usos, nivel
  diamante) y turmalina rosa (1100 usos, nivel netherita). Todas llevan astillas de cristal como mango: 2 tablones de
  cristal dan 6 astillas.
- **Armaduras nuevas:** anguila de lava, experiencia, turmalina rosa, plumas de pavo real y lapislázuli, con sus
  encantamientos clásicos de serie. La de polilla ya existía. Las botas de plumas de pavo real hacen planear: no se cae
  a más de 0,1 bloques por tick y no hay daño por caída.
- **Espada de experiencia:** espada de esmeralda rodeada de 8 frascos de experiencia. Trae Filo II e Irrompibilidad III
  y los recupera si se pierden. Mientras se lleva en el inventario, cada pieza de armadura de experiencia puesta da
  de vez en cuando 1 punto de experiencia, como en el clásico.
- **Otros:** bloque de turmalina rosa (9 lingotes), cubo hecho con turmalina rosa, anguila de lava como comida
  (resistencia al fuego 30 s).
- **Dónde salen:** la armadura de experiencia se hace (desde 0.40.0) con la pieza de esmeralda rodeada de 8 botellas de experiencia, como en el clásico. También sale en las mazmorras genéricas
  (junto con la de polilla, la de anguila de lava y la anguila) y en el botín del Kraken, que ahora tiene los 53
  premios clásicos.
- **Adaptado:** dureza y resistencia al empuje no existían en 1.7.10; se dieron según el rango del material.
- **Por probar jugando:** el planeo de las botas de pavo real y la experiencia de la armadura de experiencia.

## Piedras y bola de hielo (0.27.0)
Cuarta tanda de la auditoría, copiada de ItemRock, EntityThrownRock y RockBase.
- **12 piedras:** pequeña, grande, de fuego, venenosa, de lentitud, de debilidad, dolorosa, explosiva y los cuatro
  cristales (fuego, veneno, lentitud y explosivo). Se lanzan con clic derecho al aire. Contra un mob pegan desde 2
  (pequeña) hasta 250 (cristal explosivo), lo empujan y suman su efecto: fuego, veneno, lentitud, debilidad o explosión.
  Contra un bloque rompen el vidrio de alrededor y caen de vuelta como objeto. Rebotan en el agua si se lanzan rasantes.
- **En el suelo:** con clic derecho sobre un bloque la piedra se deja encima, y se recoge de un golpe. Aparecen sueltas
  sobre hierba, arena y hierba de cristal en ríos, colinas y desiertos del mundo principal, en Utopía, en la dimensión
  peligrosa y en la de cristal (allí solo cristales). Las raras salen con la misma probabilidad que en el clásico.
- **Bola de hielo:** se lanza, pega 16 y estalla, como la del clásico. No tiene receta (en el clásico tampoco).
- **Dispensadores:** disparan piedras y bolas de hielo.
- **Adaptado:** la piedra en el suelo era una entidad diminuta; aquí es un bloque pequeño con el mismo modelo. Los
  cristales del modelo están inclinados en ángulos que los bloques no permiten; se usaron los más cercanos.
- **También en Utopía:** los huevos fósiles nuevos, la mena de sal, los rábanos y las lechugas, como en el clásico.
- **Por probar jugando:** lanzar piedras a mobs y ver el modelo de las piedras en el suelo.

## Peces y caña de pescar definitiva (0.28.0)
Quinta tanda de la auditoría, copiada de UltimateFishingRod y UltimateFishHook.
- **Peces de agua:** verde, azul, rosado, roca, madera y gris. Se comen crudos (1 de cada 4 veces dan un segundo de
  hambre) o se cocinan en bacalao cocido.
- **Peces de lava:** pez de fuego, pez sol y pez chispa dan resistencia al fuego (60 s, 5 min y 5 s). El erizo de
  mancha solar se lanza: pega 3 (6 a los creepers), quema y enciende fuego donde cae; a los jugadores no les hace daño.
- **Caña de pescar definitiva:** 3000 usos, Irrompibilidad II, receta clásica (titanio, uranio, hierro e hilo). En
  agua pesca como una caña normal, pero la mitad de los peces son de OreSpawn (azul, rosado, roca, madera y gris; el
  verde no sale pescando, como en el clásico). Lanzada a la lava pesca erizos, anguilas de lava, peces sol, chispa y de
  fuego con los pesos del clásico.
- **Adaptado:** en el clásico el anzuelo flotaba en la lava. Aquí la caña deja un corcho a prueba de fuego sobre la
  lava; cuando salta humo y lava es que pica, y se recoge usando la caña otra vez. El corcho no tiene hilo dibujado.
- **Por probar jugando:** la pesca en lava y la mitad de peces de OreSpawn en agua.

## Espadas especiales, ácido y bloques cristalizados (0.29.0)
Sexta tanda de la auditoría.
- **Espada de pesadilla:** 30 de daño, 1200 usos, Filo I, Empuje III y Aspecto ígneo I de serie. Receta clásica con
  escamas de Nightmare, diamante, redstone, titanio y hierro.
- **Espada venenosa:** espada de esmeralda rodeada de 8 chinches apestosas muertas. Cada golpe pone veneno, Wither y
  debilidad de 10 a 19 s.
- **Espada de rosas:** espada de esmeralda hecha con 2 amapolas y un palo.
- **Espadas de ratas y de hadas:** cada golpe hace salir de 1 a 6 ratas o de 1 a 3 hadas que son del jugador: lo
  siguen y no atacan a jugadores ni a mascotas domesticadas. Se hacen con ratas o hadas cristalizadas y astillas de
  cristal.
- **Ratas y hadas cristalizadas:** bloques de la piedra de cristal, en lo más hondo de la dimensión de cristal. Al
  picarlos salen de 1 a 10 ratas o de 1 a 6 hadas. El **bloque trampa de termitas** aparece en la piedra del mundo
  principal (altura 5 a 50) y suelta de 15 a 20 termitas.
- **Ácido:** se lanza, pega 16 y quema un segundo. No daña a Jumpy Bugs ni a Spit Bugs. Sale de los dispensadores.
- **Por probar jugando:** que las ratas de la espada sigan al dueño y no lo ataquen.

## Arco de raya, bazuca de calamares, bastón del trueno y llave inglesa (0.30.0)
Séptima tanda de la auditoría.
- **Arco de cuerda de raya:** 300 usos. Solo dispara flechas de irukandji (pluma de pavo real, irukandji muerto y
  astilla de cristal). Cada flecha pega 100 sin importar cuánto se tense, pero rebota en jugadores, novias, novios y
  mascotas domesticadas. Una de cada 20 sale crítica.
- **Bazuca de calamares:** 6 lingotes de hierro y 3 bolsas de tinta. Cada disparo lanza un calamar de ataque que vuela
  hacia donde se mira, ataca a cualquier mob durante 12 s, no recibe daño por caída y desaparece. 100 disparos; se
  recarga con una bolsa de tinta.
- **Bastón del trueno:** diamante y 3 rubíes. Dispara un rayo que pega 40, explota y hace caer un relámpago. Tiene 50
  cargas y se recarga solo durante las tormentas eléctricas.
- **Llave inglesa:** 4 lingotes de hierro. Un golpe a un robot araña sin jinete lo guarda en su kit. Un robot hormiga
  también se guarda si es tuyo o si le queda menos de la mitad de la vida (y pasa a ser tuyo).
- **Adaptado:** la flecha de irukandji se ve como una flecha normal. El kit no guarda la vida que le faltaba al robot.
- **Por probar jugando:** el arco, la bazuca y el bastón.

## Árboles frutales, árbol de experiencia, flores y árboles de cristal (0.31.0)
Octava tanda de la auditoría.
- **Manzanos, cerezos y durazneros:** una manzana da 6 semillas de manzano; las cerezas y el durazno dan su cuesco.
  Usada sobre césped, tierra o tierra de cultivo, la semilla hace crecer el árbol al tiro, con las mismas medidas del
  original. En el mundo normal (y en Villages) aparecen grupos de árboles en el césped entre y 50 y 100, más raros
  lejos del origen: 80 % manzanos, 10 % cerezos y 10 % durazneros.
- **Hojas con fruta:** las hojas de manzano dejan caer manzanas (1 en 25), manzanas doradas (1 en 500) y encantadas
  (1 en 1000) bajo ellas cuando hay aire; las de cerezo y duraznero, cerezas y duraznos. En la dimensión peligrosa
  las de manzano se vuelven "hojas aterradoras" de noche y vuelven de día.
- **Árbol de experiencia:** semilla de manzano rodeada de 8 frascos de experiencia (o del botín del tiburón martillo).
  Planta un brote que crece en un árbol enorme de tronco 2x2. De noche sus hojas sueltan frascos de experiencia y
  experiencia hacia abajo, con chispas.
- **Flores:** rosada y azul (en las islas flotantes oscuras); de noche se vuelven negra y muerta, y vuelven de día.
  Cuatro flores de cristal (roja, verde, azul, amarilla) aparecen en grupos de un color en la dimensión de cristal.
- **Árboles de cristal:** los árboles de la dimensión de cristal ahora son los del original (altos con hojas rosadas o
  desordenados con hojas verdes). Sus hojas dejan manzanas de cristal (1 en 100) y brotes (1 en 50). Los tres brotes
  de cristal crecen en su árbol (el tercero, de hojas azules).
- **Manzana de cristal:** ahora da regeneración y fuerza por 2:30, como en el original.
- **"Love":** una novia golpeada con la espada de rosa el 14 de febrero suelta corazones (1 en 4: de 10 a 19). Comerlo
  da regeneración IV, fuerza III, visión nocturna III, resistencia II, velocidad y salto.
- **Adaptado:** las hojas se caen con el sistema de distancia normal (6 bloques de un tronco), no con el radio de 3 del
  original, así que las esquinas de los manzanos grandes se pueden caer al cortar el árbol. Las hojas solo se
  obtienen con tijeras. El verde de las hojas va pintado en la textura (no cambia con el bioma). "De noche" es cuando
  el cielo está oscuro. La manzana mágica (1 en 10 000) llega en la próxima tanda.
- **Por probar jugando:** crecimiento de los brotes, caída de fruta y el árbol de experiencia.

## Manzana mágica (0.32.0)
Novena tanda de la auditoría.
- **Manzana mágica:** 8 bloques de redstone alrededor de una manzana, o 1 en 10 000 desde las hojas de manzano. Usada
  sobre césped, tierra o tierra de cultivo explota y hace crecer un árbol gigante, con los generadores del original:
  60 % cuadrado con escalera en espiral de piedra musgosa, pisos con cofres y golems de hierro en las ramas; 20 %
  redondo; el resto circular con escalera y cofres; y 1 % "descomunal" de oro y esmeralda custodiado por El Rey o de
  obsidiana y rubí custodiado por La Reina. La madera es de roble, abeto, abedul o jungla (la de jungla trae
  enredaderas); uno de cada diez no-jungla lleva hojas de manzano.
- **Adaptado:** las hojas del árbol gigante son persistentes (no se caen), como pasaba en la práctica en el original.
  El raíz baja hasta 20 bloques atravesando todo menos piedra y roca madre, igual que antes.
- **Por probar jugando:** los cuatro tipos de árbol (son enormes; mejor en un mundo de prueba).

## Bloques varios (0.33.0)
Décima tanda de la auditoría.
- **Espuma de lava:** aparece en vetas en el Nether (y 10 a 117). Dura como piedra, resbalosa como hielo, echa
  chispas rojas y humo, y empuja hacia afuera a lo que quede metido en ella.
- **Bloques de perlas de ender y de ojos de ender:** 9 de cada uno, y se deshacen en 9.
- **Tierra de molenoide:** cuando su presa está fuera del alcance de la mordida, el molenoide levanta montones de
  esta tierra a su alrededor. Frena al 30 % lo que pasa por ella y se desmorona sola al rato.
- **Mesa de trabajo de cristal** (4 tablas de cristal) y **horno de cristal** (8 de piedra de cristal). En el horno
  de cristal los troncos de cristal duran 800 y las tablas 400. La "energía de cristal" (mena de carbón de cristal)
  sirve de combustible por 20 000 ticks.
- **¡Cinta adhesiva!:** 3 bolas de slime sobre 3 hilos. Se pone en el suelo; usarla con una herramienta o armadura
  gastada le repara un sexto de su durabilidad por tira (seis tiras).
- **Madera de árbol del cielo:** al romper un bloque se cae todo el tronco conectado. **Madera de árbol duplicador:**
  aparece muy rara vez en Utopía, Caos, ríos y pantanos; crece en un arbolito con hojas de manzano y luego copia los
  bloques que tiene al lado en los huecos de su alrededor. Ambas dan 4 tablas de roble.
- **Adaptado:** el horno de cristal cuece a la velocidad normal (el original tardaba 150 ticks en vez de 200) y la
  energía de cristal también sirve en hornos normales. El duplicador no copia bloques con inventario (cofres, hornos)
  para no duplicar su contenido. Los árboles del cielo y del viento de Utopía llegan con las estructuras.
- **Por probar jugando:** el horno, la cinta y el duplicador.

## Construcciones instantáneas (0.34.0)
Undécima tanda de la auditoría.
- **Escalera hacia arriba, hacia abajo y puente instantáneo:** pólvora y 3 adoquines (8 de cada uno). Usados sobre un
  bloque construyen 32 escalones de adoquín hacia donde se mira (8 direcciones), con una antorcha extrema cada 8.
  Se detienen al chocar con algo.
- **Refugio de supervivencia instantáneo:** bloque de redstone, palo y adoquín. Usado sobre un bloque en línea recta
  con el jugador construye una casita de 7x7 de tablas con ventanas, puerta abierta hacia ese lado, horno, mesa de
  trabajo y un cofre con brújula, mapa, comida, antorchas, carbón, 2 camas, puerta, herramientas de hierro, balde,
  sal y otro cofre.
- **Huerto de supervivencia instantáneo:** bloque de redstone, trigo y pólvora. Limpia un terreno de 18x15 y planta
  rábanos, lechugas, zanahorias, papas, trigo, tomates, maíz, frutillas y melones con tres canales de agua y caña.
- **Jaulas de zoológico** (extrapequeña a extragrande): bloque de hierro, vidrio y bloque de cuarzo (cada una se hace
  con la anterior). Encierran al jugador en una caja de vidrio con piso y techo de cuarzo, de 3 a 17 por dentro.
- **Rastreador del Nether:** estrella del Nether y netherrack. En la mano, en el Nether, convierte el netherrack bajo
  los pies en cuarzo para dejar un camino de vuelta.
- **Adaptado:** la carne del refugio va cruda, como en el original. La mazmorra aleatoria llega con las estructuras.
- **Por probar jugando:** todas (cambian bloques alrededor del jugador).

## Tamiz y hoverboard (0.35.0)
Duodécima tanda de la auditoría.
- **Tamiz:** 8 palos alrededor de una cuerda, 600 usos. Usado sobre agua (o el fondo de un estanque), arena, grava,
  tierra o césped saca de vez en cuando un objeto con las probabilidades clásicas (1 de cada 160 en agua, 1 de 60 en
  lo demás; las tiradas de esmeralda, rubí, amatista y diamante a veces dan grava).
- **Hoverboard:** 3 tablas sobre diamante, redstone, diamante. Se coloca sobre un bloque y flota a casi un bloque del
  suelo; clic derecho para subirse. Acelera mientras se avanza (hasta 0,85; hacia atrás hasta 0,35), sube por el
  terreno que tiene delante y la punta sigue la vista del jugador, más lento cuanto más rápido va. Deja humo y polvo
  rojo (y salpica sobre el agua). Chocar contra una pared a más de 0,75 lo rompe en palos y 2 diamantes; los golpes se
  suman como en un bote y pasado 40 cae como objeto. Con la Espada Definitiva se cambia entre sus 10 colores.
- **Adaptado:** el jugador lo maneja desde su cliente, así que el servidor detecta el choque por el frenazo junto a una
  pared. La tecla clásica de "subir" (más velocidad) no existe en el port. El jugador va de pie a 0,1 sobre la tabla.
- **Por probar jugando:** manejo, choque y que la tabla no se hunda con jugador.

## Estructuras clásicas del mundo normal (0.36.0)
Paso 6 de la auditoría, primera tanda. Como los castillos, las plantillas salen de ejecutar los métodos originales de
`GenericDungeon` (1.7.10) sobre un mundo de prueba y guardar cada bloque, cofre y generador; los cofres con lista
aleatoria usan una tabla de botín con las mismas probabilidades y cantidades del clásico.
- **Océano** (una de seis, 1 de 350 fragmentos en el clásico): piscina de calamares (cuatro generadores de Attack
  Squid flotando sobre el mar), pecera de peces dorados, isla de la novia e isla de los monstruos.
- **Llanuras:** charca de ranas, mazmorra del Leaf Monster y estanque de patitos de goma.
- **Llanuras, taiga y pantano:** casa embrujada (ratas y fantasmas; cofres de supervivencia).
- **Bosques y selvas:** colmena pequeña de abejas o colmena de mantis, mitad y mitad.
- **Pantano:** guarida del Spit Bug. **Llanura nevada:** iglú clásico. **Desierto:** castillo inflable.
- **Adaptado:** se colocan como estructuras modernas (sin chocar entre sí, con terreno ajustado debajo en tierra); la
  frecuencia se aproximó con el espaciado de cada estructura. Las variantes aleatorias del clásico (por ejemplo, qué
  hay en los cofres de la casa embrujada o del iglú) se guardaron como varias plantillas.
- **Por probar jugando:** que aparezcan a la altura correcta (sobre todo las del océano) y que no queden flotando.

## Estructuras clásicas de las dimensiones (0.37.0)
Paso 6 de la auditoría, segunda tanda, con el mismo método (los métodos originales de `GenericDungeon` ejecutados
bloque a bloque).
- **Minería:** mazmorra del Kyuubi, colmena gigante, mazmorra de las sombras, mazmorra alienígena (WTF?), mazmorra del
  Ender Knight y nido del Leonopteryx (1 de cada 95 fragmentos en el clásico, uno de siete tipos).
- **Peligro:** altar del Cephadrome, invernadero, nidal de Nightmares, casa de Stinky, Casa Blanca, castillo del End,
  pirámide inca, laboratorio de robots, mini mazmorra, calabaza gigante, arcoíris (flota en el aire) y mazmorra
  genérica; la nube de los Cloud Sharks flota a altura 150.
- **Cristal:** estación de Rotators (cuadrada y redonda), generador de erizos, casa embrujada de cristal y torre de
  batalla de cristal.
- **Aldeas:** damisela en apuros (con su novia), guarida de las arañas robot y de las hormigas robot.
- **Adaptado:** el nido del Leonopteryx ya no exige montañas de más de 80 de altura; la pirámide, el laboratorio y el
  castillo del End pueden quedar parcialmente enterrados según el terreno.
- **Pendiente:** árboles enormes y del cielo de Utopía, mazmorra del Rubí en Peligro, cofres de cristal sueltos y el
  hospital del dragón del End.
- **Por probar jugando:** todas (altura sobre el terreno, botín y generadores).

## Uranio y titanio en bruto, Fortuna en gemas (0.38.0)

- Los minerales de uranio y titanio (normal y de pizarra profunda) ya no sueltan el bloque: sueltan **uranio en bruto** o **titanio en bruto**, igual que el hierro moderno. Fortuna aumenta la cantidad y Toque de seda sigue dando el mineral.
- El material en bruto (y también el mineral, si se sacó con Toque de seda) se funde en el horno a **un lingote** (antes daba una pepita, o sea 9 minerales por lingote) o en el alto horno en la mitad del tiempo.
- Etiquetas `c:raw_materials/uranium` y `c:raw_materials/titanium` para que otros mods (trituradoras, etc.) los reconozcan.
- Fortuna ahora aumenta las gemas de rubí, amatista y ojo de tigre como los minerales vanilla (en el clásico siempre daban 1–2).

## Hormigueros con límite (0.39.0)

- Cada hormiguero (negro, rojo, arcoíris, inestable y de termitas) mantiene como máximo 20 de sus propias hormigas vivas. Antes contaba solo las que estaban a menos de 16 bloques; como las hormigas se alejan, el nido volvía a soltar y se acumulaban cientos (un perfil de spark mostró 728 en el Overworld).
- Las hormigas que salen de un nido llevan las etiquetas `orespawn_nest_ant` y `orespawn_nest_<x>_<y>_<z>` y desaparecen lejos del jugador como cualquier mob, salvo que tengan nombre o queden fijas (por ejemplo, al soltarlas de una jaula).
- `neoforge.mods.toml` ya no decía la versión real (0.9.6) ni una descripción correcta.
- **Recetas clásicas que faltaban:** armadura de experiencia (pieza de esmeralda rodeada de 8 botellas de experiencia), caramelo de mantequilla (x4), lanzador de creepers (x4), antorcha extrema (x4 con carbón, o 1 con una antorcha), repelente de creepers, atrapa-experiencia, recarga de la pistola de rayos con un bloque de redstone, telaraña con 8 hilos, puerta con tablones de cristal y cama con plumas de pavo real y tablones de cristal. *Adaptado:* la puerta da 3, como la de roble moderna.
- **Turmalina rosa (mena):** columnas inclinadas de cristal rosa en la Dimensión de Cristal (1 de cada 30 fragmentos, de Y 30 hacia arriba), como en el clásico. Brilla, suelta chispas, se funde en un lingote y al romperla puede explotar (1 de cada 10). Ya no hace falta sacar el lingote de las estructuras.
- **El End:** sus islas exteriores (tierras altas y medias) vuelven a tener las cuatro estructuras clásicas de OreSpawn: el cementerio del Ender Reaper (8 tumbas con generadores), el hospital del dragón (con cristales del End), la mazmorra del Ender Knight y el castillo del End. Las dos primeras salen del código original de `GenericDungeon`; las otras dos reutilizan las plantillas de Minería y Peligro, donde siguen apareciendo. *Adaptado:* no aparecen en la isla central, para no estorbar la pelea con el dragón.
- **Aparición natural en el mundo normal:** la polilla luna, el Ender Reaper, el Ender Knight, el monstruo de hojas, el basilisco, el gusano grande, el molenoide, el cangrejo y el escupebichos vuelven a aparecer solos, con los pesos y biomas del clásico. La Dimensión de Minería vuelve a tener sus dinosaurios y bichos clásicos (alosaurio, T-rex, nastysaurio, pointysaurio, gammametroide, alien, cavefisher, criolofosaurio, spyro, velocirraptor, libélula, camarasaurio y barionix).
- **El Nether:** hormigueros de hormigas rojas y plantas de mosquito sobre la netherrack (1 de cada 25 fragmentos, de Y 90 a 20) y vetas pequeñas de rubí, como en el clásico. La planta de mosquito ahora aguanta sobre netherrack.
- **Minería:** mena extra (lapislázuli, rubí, carbón, hierro, oro, redstone y diamante, unas tres veces lo normal) y el doble de hormigueros y plantas de mosquito.
- **Cristal:** vuelven los "fósiles" de criaturas en la piedra de cristal (erizo, lenguado, raya, rotator, pavo real, hada, vórtice, rata, ballena e Irukandji), los cofres de cristal sueltos y los generadores de Dungeon Beast o rata en las cuevas, y los generadores de Irukandji sobre el agua (1 de cada 80 fragmentos). *Adaptado:* el cofre o generador busca suelo en la capa de cuevas (Y -45 a -20), donde el clásico usaba Y 25 fijo. La tabla del cofre de cristal tiene todas las entradas del clásico salvo el nido de termitas de cristal.
- **Peligro:** hormigueros de hormigas inestables sobre el césped (1 de cada 30 fragmentos, 3 por vez) y la mazmorra del pájaro rubí sobre la superficie, como `addD4RubyDungeon` (muy rara, 1 de cada 1900 fragmentos).
- **Utopía:** los árboles gigantes de la manzana mágica (1 de cada 50 fragmentos, con la misma probabilidad de cada forma y del árbol de oro y esmeralda o de obsidiana y rubí) y los árboles de viento y del cielo (1 de cada 30: 4 de viento o 3 del cielo, con tronco de árbol del cielo hasta Y 190-205). *Adaptado:* lo que se sale de los 3x3 fragmentos que puede tocar un rasgo se corta, así que las ramas más largas de los árboles del cielo quedan más cortas.
- **Sonidos que faltaban:** CaterKiller (vive, herido, muere), Triffid (los tres), libélula (vive y muere; herida ya estaba), mosquito, Vórtice, muerte del escarabajo Hércules, castañeteo y crujido del escupebichos y del Jumpy Bug, la motosierra del castor al roer troncos, y los sonidos que quedaban sin uso (gammametroide herido, "bro" feliz). El gammametroide ahora suena 1 de cada 5 veces, como en el clásico.
- **Termitero de cristal:** vuelve a ser un bloque propio (texturas de cristal) que sale en la Dimensión de Cristal y en los cofres de cristal. El termitero del mundo normal recupera el aspecto clásico de hormiguero.
- **Mazmorra al azar:** 8 bloques de redstone y un carbón. Usada sobre piedra, roca, césped o tierra a Y 40 o más, deja un generador que chispea y, 20 segundos después, se convierte en una de las estructuras clásicas al azar (la misma lista de 50 del original). *Adaptado:* los huecos sin equivalente (árboles de hada) vuelven a sortear.
- **Jaula con Ender Dragon:** una jaula vacía que golpea al dragón (o a cualquiera de sus partes) lo atrapa la mitad de las veces, como en el clásico.
- **Fantasmas de Halloween:** el 31 de octubre el fantasma y el esqueleto fantasma de calabaza se suman a la aparición ambiental de todo el mundo normal (peso 15, grupos de 3 a 6), como en el clásico. *Adaptado:* se mira la fecha cada vez, no solo al arrancar el juego.
