# Crónicas de OreSpawn: el linaje real

Este texto fija una narrativa para la adaptación a Minecraft 26.2. Las relaciones indicadas como **clásico** proceden del comportamiento de OreSpawn 1.7.10; los motivos y relatos son una **interpretación nueva** de este port.

## La corona que no termina

Antes de que existieran caminos seguros entre los hormigueros, las criaturas gigantes ya disputaban los cielos. Los viajeros encontraron escamas reales en lugares donde ni siquiera el Kraken se atrevía a salir del agua. Nadie sabe quién creó las primeras armaduras Royal; se sabe que su material permanece tras la muerte de quien lo llevó.

The King vigila el poder y el territorio. The Queen protege la continuidad del linaje. Sus ataques son distintos, pero ambos combaten desde el aire y reúnen fuerzas suficientes para convertir una expedición en una batalla contra un jefe. **Clásico:** el Rey y la Reina sueltan recursos Royal. En esta adaptación, su derrota marca también la aparición de una nueva generación.

## The Queen

Una Reina no deja su legado en un trono vacío. **Clásico:** al morir deja un huevo de The Prince y aparece The Princess. Su botín incluye Royal y escamas de Reina. La aparición de la Princesa es un evento de combate, no una generación natural: quien venza a la Reina todavía tendrá que decidir qué hacer con la heredera.

Cuando su salud cae por debajo de la mitad y después de una cuarta parte, sus ataques cuerpo a cuerpo ganan fuerza y el intervalo entre ráfagas disminuye. Esta progresión es una adaptación jugable del aumento de poder por fases que aparece en el código clásico.

*Texto para explorar:* «Cuando caen las alas de la Reina, otra sombra aprende a volar».

## The Prince

**Clásico:** es una criatura propia, con 500 de salud y 10 de daño; puede vincularse a un jugador mediante un bloque de diamante. Sigue a su dueño, responde a sus agresores y acepta carne para curarse.

Ahora crece a **Joven Príncipe** (Teen, 1500 de salud y 50 de daño) tras más de 25 victorias, más de 10 comidas y más de 10 días de juego. El Joven Príncipe crece a **Príncipe Adulto Joven** (Adult, 3000 de salud y 100 de daño) tras otras 26 victorias y 11 días. Al vincular con un bloque de diamante a un Príncipe sin dueño, el clásico le concede inmediatamente los hitos necesarios para crecer una etapa. Se conservan dueño, nombre, orden de esperar y proporción de salud al cambiar de etapa. Los golpes directos y las bolas de fuego letales cuentan como victorias. El crecimiento no convierte a la Princesa en otra criatura.

Cada bloque de diamante entregado por su dueño acelera **una** etapa: juvenil → Teen → Adult. En Adult, otro bloque devuelve a **The King**. También puede regresar por sí solo tras 288.000 ticks (12 días de juego) siendo un Adult vinculado, en paz y sin jinete. En OreSpawn 1.7.10 este final dependía de `FullPowerKingEnable` y venía desactivado; aquí está activo para que la línea completa sea jugable. El Rey renacido no permanece domesticado. Primero carga durante 500 ticks y después combate con una ventaja marcada sobre el Rey normal: 21.000 puntos de resistencia efectiva frente a 7.000, 700 de daño frente a 350, ráfagas cada 30 ticks frente a 80 y explosiones más grandes. Estas cifras y el ritmo de los ataques son ajustes de este port, no valores verificados del original.

### Armaduras cambiantes del Rey Definitivo

Esta es una mecánica nueva del port; solo se aplica al Rey que renace de The Prince Adult. La textura cambia de tinte, el nombre y el color de la barra de jefe indican la fase; un mensaje anuncia cada cambio y los golpes rechazados muestran partículas y un aviso al atacante.

| Vida restante | Aspecto | Ataque que deja de dañarlo | Ataques que siguen sirviendo |
| --- | --- | --- | --- |
| Más del 75 % | Escamas reales | Ninguno | Cuerpo a cuerpo, proyectiles, fuego, explosiones y otros tipos |
| 75 % a más del 50 % | Piel de hierro | Cuerpo a cuerpo | Flechas y otros proyectiles, magia, fuego y explosiones |
| 50 % a más del 25 % | Coraza de cristal | Proyectiles | Cuerpo a cuerpo, magia, fuego y explosiones |
| 25 % o menos | Corazón de obsidiana | Fuego y explosiones | Cuerpo a cuerpo, proyectiles y magia |

Las inmunidades se sustituyen al entrar en la fase siguiente; no se acumulan. Los comandos de eliminación y el daño del vacío siguen funcionando en todas las fases para permitir la administración del mundo. Al recargar el mundo, la fase se reconstruye desde la salud actual.

Minecraft 26.2 limita el atributo de salud máxima a 1024. Para criaturas cuya vida clásica supera ese valor, el port reduce el daño recibido y la curación en la misma proporción: mantienen una resistencia efectiva aproximada a la original, aunque `/attribute ... minecraft:max_health get` muestre 1024.

*Texto para explorar:* «Un heredero no nace sabiendo mandar; primero aprende a defender».

## The Princess

**Clásico:** es una criatura propia, con 400 de salud, y puede vincularse con un bloque de diamante. En el port aparece al vencer a The Queen, sigue al jugador que la vincula y defiende a ese jugador. No se la considera una versión del Príncipe: conserva identidad, huevo y textura propios.

**Nueva ruta de este port:** la Princesa juvenil llega a **Joven Princesa** (1200 de resistencia efectiva y 35 de daño) tras 16 victorias, 9 comidas y 9 días. Esta crece a **Princesa Adulta** (2400 de resistencia efectiva y 75 de daño) tras otras 21 victorias y 9 días. También se puede adelantar una etapa por bloque de diamante entregado por su dueño. Otro bloque en la etapa adulta la convierte en **Ultimate Queen**; alternativamente, ocurre tras 288.000 ticks en paz, sin jinete y vinculada. Cada cambio conserva nombre, dueño, orden de esperar y proporción de salud. La Reina resultante recuerda quién la crio, pero combate como un jefe libre y no recibe órdenes de mascota. En el OreSpawn original la Princesa no tenía etapas Teen ni Adult; todo este recorrido y sus cifras son una adición jugable.

La Ultimate Queen empieza con 15.000 de resistencia efectiva y 400 de daño; carga durante 300 ticks antes de atacar. Bajo el 50 % de salud golpea con 500 y bajo el 25 % con 600. Recupera 60 de resistencia efectiva cada 100 ticks y lanza ráfagas de bolas de fuego más rápidas y potentes. Su brillo rosa permite reconocerla sin alterar a las Reinas normales. Su derrota vuelve a dejar una Princesa: el ciclo del linaje materno continúa.

*Texto para explorar:* «La última en llegar al campo puede ser la primera en recordar su historia».

## El mundo que rodea al linaje

### Vortex, los ojos de Cristal

Vortex custodia la Dimensión de Cristal. Su cuerpo parece una mirada suspendida: atrae a los intrusos en un remolino y los lanza por el aire. Su ojo sobrevive al combate; una crónica de los artesanos de Big Bertha lo identifica como parte de su hoja. El botín está disponible ahora, mientras que la receta actual de la hoja permanece como adaptación temporal hasta recuperar los demás componentes clásicos. Su aparición natural se limita a Cristal; el huevo invocador permite crear encuentros controlados en cualquier dimensión.

### Caterkiller, el hambre del bosque

Caterkiller devora plantas y persigue a quienes se acercan a los árboles. Su mandíbula es otro componente clásico de la hoja de Big Bertha. Si se le hiere y tarda demasiado en caer, después de 2.400 ticks herido cambia a Brutalfly y diez mariposas salen de la metamorfosis. Cerca de troncos y hojas recupera salud; lejos de ellos se puede terminar el combate antes de que cambie. Sus disparos de telaraña ralentizan a la presa sin dejar cobwebs permanentes en el mundo. La destrucción limitada de vegetación obedece a `mobGriefing`.

El Kraken domina el mar, Mobzilla arrasa la superficie y las hormigas abren rutas a dimensiones remotas. **Interpretación nueva:** ninguno sirve formalmente a la familia real. Su presencia explica por qué el linaje necesita guardianes y por qué una corona no basta para gobernar OreSpawn.

### Relatos para otras criaturas

- **El Kraken:** los pescadores dicen que sus tentáculos no buscan barcos; persiguen a cualquier criatura capaz de escapar del mar. Sus dientes son el único rastro que permanece en la costa.
- **Mobzilla:** los pueblos conservan mapas de los lugares donde pasó. Sus escamas se usan para hacer armaduras porque quien encontró una intacta ya sobrevivió a su paso.
- **The King:** considera las tierras altas una extensión de su guarida. Su caída deja a un Príncipe, y así el peligro vuelve incluso cuando termina el combate.
- **Mantis:** en historias antiguas es la guardiana de las primeras armas de garra. El daño de sus garras importa porque fueron hechas para cazadores, no para reyes.
- **Mariposas y cristal:** algunas crónicas relacionan sus colores con los paisajes de cristal. Esta es una pista de la historia propuesta, no una afirmación de que todas las mariposas abran un portal.
- **Hormigas rojas y otros hormigueros:** sus rutas atraviesan mundos ajenos al territorio real. Un nido pequeño puede ser una puerta demasiado grande para quien desconozca lo que hay al otro lado.

La **Crónica del Linaje Real** convierte seis relatos en páginas consultables: cada clic derecho lee el siguiente pasaje. Puede fabricarse con un libro y una reliquia Royal. Los avances de la corona registran la reliquia, las derrotas del Rey y la Reina, el encuentro con el Príncipe y la ascensión. Otros relatos siguen siendo semillas para estructuras futuras; sus efectos jugables solo existen cuando se indican expresamente aquí o en el código del port.

## Secuencia jugable

1. Encontrar los fragmentos del huevo seco de The Queen en la generación de minerales; reconstruir el huevo seco y usar agua para obtener su huevo invocador.
2. Invocar a The Queen mediante su huevo o el bloque invocador y luchar contra ella.
3. Recoger su botín y el huevo de The Prince; fabricar armadura de Reina con las escamas y conocer a The Princess que aparece cuando muere la Reina.
4. Vincular a cualquiera de los dos herederos con un bloque de diamante. Cada bloque acelera una etapa; después de Adult, el siguiente convierte al Príncipe en un Rey hostil o a la Princesa en una Ultimate Queen. Los combates y amaneceres también les permiten crecer. La carne les devuelve salud, una mano vacía alterna entre seguir y esperar, y el pedernal y acero enciende o apaga sus bolas de fuego.
5. Fabricar la Crónica con un libro y Royal, y pasar sus páginas con clic derecho.

La derrota de The King también da paso a un Príncipe. Los fragmentos de lore visibles en las descripciones de Royal, las escamas y los huevos sirven como pistas dentro del juego.
