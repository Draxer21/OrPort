"""Prueba de humo del servidor dedicado de NeoForge por RCON.

Se ejecuta en GitHub Actions con el servidor ya arrancado (./gradlew runServer).
Sale con código 1 si falla alguna comprobación obligatoria. Las comprobaciones de IA
dependen del azar, así que se informan sin hacer fallar la prueba.
"""
import re
import socket
import struct
import sys
import time

HOST, PORT, PASSWORD = "127.0.0.1", 25575, "smoke"
Y = -60  # superficie del mundo plano por defecto
START = time.monotonic()


class Rcon:
    def __init__(self):
        self.sock = socket.create_connection((HOST, PORT), timeout=30)
        self.req = 0
        self._send(3, PASSWORD)

    def _send(self, kind, body):
        self.req += 1
        data = struct.pack("<ii", self.req, kind) + body.encode() + b"\x00\x00"
        self.sock.sendall(struct.pack("<i", len(data)) + data)
        size = struct.unpack("<i", self._read(4))[0]
        payload = self._read(size)
        return payload[8:-2].decode(errors="replace")

    def _read(self, n):
        out = b""
        while len(out) < n:
            chunk = self.sock.recv(n - len(out))
            if not chunk:
                raise ConnectionError("RCON cerrado")
            out += chunk
        return out

    def cmd(self, command):
        reply = self._send(2, command)
        print(f"> {command}\n  {reply}")
        return reply


results = []


def check(name, ok, detail="", required=True):
    results.append((name, ok, required))
    mark = "OK " if ok else ("FALLO" if required else "AVISO")
    # Segundos desde el inicio, para ver qué partes de la prueba toman más tiempo.
    print(f"[{mark}] {time.monotonic() - START:6.1f}s {name} {detail}", flush=True)


def count(rc, selector):
    reply = rc.cmd(f"execute if entity {selector}")
    m = re.search(r"count: (\d+)", reply, re.I)
    return int(m.group(1)) if m else 0


def number(reply):
    m = re.search(r"(-?\d+(?:\.\d+)?)", reply.split("is", 1)[-1] if " is " in reply else reply)
    return float(m.group(1)) if m else None


CLASSIC = {  # id: (vida, ataque, armadura, botín característico o None)
    "hammerhead": (240, 75, 20, "orespawn:experience_catcher"), "molenoid": (200, 18, 12, "orespawn:molenoid_nose"),
    "sea_monster": (110, 14, 8, "orespawn:sea_monster_scale"), "sea_viper": (160, 22, 12, "orespawn:sea_viper_tongue"),
    "bomb_omb": (5, 4, 2, None), "robo_pounder": (200, 22, 18, "minecraft:iron_block"), "robo_gunner": (80, 16, 14, "orespawn:laser_ball"),
    "robo_warrior": (170, 12, 18, "orespawn:ray_gun"), "robo_sniper": (20, 5, 6, "orespawn:laser_ball"), "jeffery": (550, 40, 18, "orespawn:laser_ball"),
    "ender_reaper": (90, 18, 8, None), "ender_knight": (60, 12, 6, None), "creeping_horror": (10, 3, 2, None),
    "terrible_terror": (10, 5, 3, None), "lurking_terror": (30, 6, 5, None), "crystal_urchin": (25, 10, 4, None),
    "irukandji": (1, 20, 0, None), "leaf_monster": (6, 2, 1, None), "crab": (250, 24, 18, "orespawn:raw_crab_meat"),
    "nightmare": (250, 30, 12, "orespawn:nightmare_scale"),  # escala 1: /summon con NBT no aplica la escala 4 natural
}


def classic_bosses(rc):
    """Jefes clásicos portados en ClassicMobs: invocación, estadísticas del 1.7.10 y botín característico."""
    rc.cmd("kill @e[type=item]")
    rc.cmd(f"fill -8 {Y} 40 40 {Y+12} 70 minecraft:air")
    for i, (mob, (hp, atk, arm, drop)) in enumerate(CLASSIC.items()):
        x, z = -6 + (i % 5) * 10, 44 + (i // 5) * 8
        reply = rc.cmd(f'summon orespawn:{mob} {x} {Y} {z} {{NoAI:1b,Tags:["classic_stat"]}}')
        check(f"/summon orespawn:{mob}", "Summoned" in reply, reply)
        sel = f"@e[type=orespawn:{mob},tag=classic_stat,limit=1]"
        got = [number(rc.cmd(f"attribute {sel} minecraft:{a} get")) for a in ("max_health", "attack_damage", "armor")]
        check(f"estadísticas clásicas de {mob}", got == [hp, atk, arm], f"{got} esperado {[hp, atk, arm]}")
        rc.cmd(f"kill {sel}")
        time.sleep(1.5)
        if drop:
            check(f"botín de {mob}: {drop}", count(rc, f'@e[type=item,nbt={{Item:{{id:"{drop}"}}}}]') > 0)
        rc.cmd("kill @e[type=item]")
        rc.cmd("kill @e[type=experience_orb]")
    rc.cmd("kill @e[tag=classic_stat]")
    # Galería para la prueba de cliente: los jefes quedan quietos frente al punto de aparición.
    for i, mob in enumerate(CLASSIC):
        x, z = -9 + (i % 10) * 2, 24 + (i // 10) * 5
        rc.cmd(f'summon orespawn:{mob} {x} {Y} {z} {{NoAI:1b,Silent:1b,PersistenceRequired:1b,Rotation:[180f,0f],Tags:["classic_gallery"]}}')


GIANT = ["big_bertha", "slice", "royal", "attitude_adjuster", "battle_axe", "queen_battle_axe", "chainsaw"]


def giant_weapons(rc):
    """Armas gigantes: existen, se pueden equipar y quedan en soportes de armadura para la captura del cliente."""
    for i, item in enumerate(GIANT):
        x = -18 + i * 6
        reply = rc.cmd(f'summon minecraft:armor_stand {x} {Y} 12 {{ShowArms:1b,NoGravity:1b,Invulnerable:1b,Rotation:[180f,0f],Tags:["giant_weapon","giant_{item}"]}}')
        check(f"soporte para {item}", "Summoned" in reply, reply)
        sel = f"@e[type=armor_stand,tag=giant_{item},limit=1]"
        reply = rc.cmd(f"item replace entity {sel} weapon.mainhand with orespawn:{item}")
        check(f"equipar orespawn:{item}", "Replaced" in reply or "replaced" in reply.lower(), reply)


def boss_performance(rc):
    """Jefes grandes sin pathfinding: vuelan o caminan hacia un objetivo y el servidor mantiene el ritmo."""
    rc.cmd("kill @e[type=!player]")
    for rule in ("mobGriefing false", "mob_griefing false"):
        rc.cmd(f"gamerule {rule}")
    for x in (40, 50, 60):
        rc.cmd(f'summon minecraft:cow {x} {Y} -50 {{Tags:["perf_bait"]}}')
    bosses = {
        "the_king": '{KingAscended:1b,KingAscensionCharge:500,Tags:["perf_boss"]}',
        "the_queen": '{Tags:["perf_boss"]}',
        "mobzilla": '{Tags:["perf_boss"]}',
        "vortex": '{Tags:["perf_boss"]}',
        "nightmare": '{Tags:["perf_boss"]}',
    }
    start = {}
    for i, (mob, nbt) in enumerate(bosses.items()):
        reply = rc.cmd(f"summon orespawn:{mob} {20 + i * 8} {Y + (25 if mob in ('the_king', 'the_queen') else 1)} -20 {nbt}")
        check(f"rendimiento: invocar {mob}", "Summoned" in reply, reply)
        start[mob] = rc.cmd(f"data get entity @e[type=orespawn:{mob},tag=perf_boss,limit=1] Pos")
    time.sleep(20)
    query = rc.cmd("tick query")
    m = re.search(r"([0-9]+(?:[.,][0-9]+)?) ?ms", query)
    mspt = float(m.group(1).replace(",", ".")) if m else None
    check("rendimiento: tick medio con 5 jefes grandes activos < 50 ms", mspt is not None and mspt < 50, query)
    for mob in ("the_king", "the_queen", "vortex"):
        now = rc.cmd(f"data get entity @e[type=orespawn:{mob},tag=perf_boss,limit=1] Pos")
        check(f"rendimiento: {mob} se mueve sin navegación", now != start[mob], f"{start[mob]} -> {now}")
    rc.cmd("kill @e[tag=perf_boss]")
    rc.cmd("kill @e[tag=perf_bait]")
    rc.cmd("kill @e[type=minecraft:fireball]")
    rc.cmd("kill @e[type=item]")
    for rule in ("mobGriefing true", "mob_griefing true"):
        rc.cmd(f"gamerule {rule}")


def common_tags(rc):
    """Etiquetas comunes c: de los minerales (las leen otros mods y las recetas del port)."""
    pairs = [("ruby", "#c:gems/ruby"), ("amethyst", "#c:gems/amethyst"), ("tigerseye", "#c:gems/tigerseye"),
             ("uranium_ingot", "#c:ingots/uranium"), ("titanium_nugget", "#c:nuggets/titanium"),
             ("ruby_ore", "#c:ores"), ("titanium_block", "#c:storage_blocks/titanium"),
             ("deepslate_ruby_ore", "#c:ores/ruby"), ("deepslate_uranium_ore", "#c:ores_in_ground/deepslate"),
             ("deepslate_tigerseye_ore", "#c:ores/tigerseye")]
    for i, (item, tag) in enumerate(pairs):
        rc.cmd(f'summon minecraft:armor_stand {-20 + i * 2} {Y} -40 {{NoGravity:1b,Tags:["tagtest_{item}"],'
               f'equipment:{{mainhand:{{id:"orespawn:{item}",count:1}}}}}}')
        reply = rc.cmd(f"execute if items entity @e[tag=tagtest_{item},limit=1] weapon.mainhand {tag}")
        check(f"orespawn:{item} en {tag}", "passed" in reply.lower(), reply)
    rc.cmd("kill @e[type=armor_stand,tag=!giant_weapon]")
    # Encantamientos de fábrica (clásicos) en el botín de The King
    rc.cmd("kill @e[type=item]")
    rc.cmd(f"loot spawn 0 {Y + 1} -40 loot orespawn:entities/the_king")
    time.sleep(1)
    found = count(rc, '@e[type=item,nbt={Item:{id:"orespawn:royal_boots",components:{"minecraft:enchantments":{"minecraft:protection":10,"minecraft:feather_falling":10}}}}]')
    check("armadura Real con encantamientos clásicos (Protección X, Caída de pluma X)", found >= 1, f"{found}")
    rc.cmd("kill @e[type=item]")


def armor_limits(rc):
    """Sets jefe por encima de los topes vanilla: 42 de armadura con la Real y reducción de daño hasta 86 % / 85 %."""
    rc.cmd("kill @e[tag=armor_limit]")
    rc.cmd(f'summon minecraft:husk 0 {Y} -45 {{NoAI:1b,PersistenceRequired:1b,Tags:["armor_limit"]}}')
    husk = "@e[tag=armor_limit,limit=1]"
    for slot, piece in (("head", "helmet"), ("chest", "chestplate"), ("legs", "leggings"), ("feet", "boots")):
        reply = rc.cmd(f"item replace entity {husk} armor.{slot} with orespawn:royal_{piece}[minecraft:enchantments={{\"minecraft:protection\":10}}]")
        if "eplaced" not in reply:
            print("  equipar:", reply)
    rc.cmd(f"attribute {husk} minecraft:max_health base set 1000")
    rc.cmd(f"data merge entity {husk} {{Health:1000f}}")
    time.sleep(1)  # los modificadores del equipo se aplican en el siguiente tick
    armor = number(rc.cmd(f"attribute {husk} minecraft:armor get"))
    check("armadura Real completa pasa el tope de 30 (42 + 2 base del husk)", armor == 44, f"armadura={armor}")
    before = number(rc.cmd(f"data get entity {husk} Health"))
    reply = rc.cmd(f"damage {husk} 100 minecraft:mob_attack")  # generic ignora la armadura
    after = number(rc.cmd(f"data get entity {husk} Health"))
    taken = None if before is None or after is None else before - after
    # vanilla: 30 de armadura y 80 % + 80 % -> ~7.4; con los topes nuevos (44 de armadura: 87 %, y 85 %) -> ~1.95
    check("daño reducido más allá del 80 % vanilla (100 -> ~2.1)", taken is not None and 1.5 <= taken <= 3.0,
          f"salud {before} -> {after}, daño={taken}, {reply}")
    rc.cmd("kill @e[tag=armor_limit]")

def royal_drama(rc):
    """Rey Definitivo: al morir suelta su corona; los jefes grandes marcan su presentación."""
    rc.cmd("kill @e[type=item]")
    rc.cmd(f'summon orespawn:the_king 30 {Y + 20} -45 {{KingAscended:1b,KingAscensionCharge:500,NoAI:1b,Tags:["drama_king"]}}')
    rc.cmd(f'summon orespawn:caterkiller 40 {Y} -45 {{NoAI:0b,Tags:["drama_cater"]}}')
    time.sleep(2)
    rc.cmd("kill @e[tag=drama_king]")
    time.sleep(2)
    crowns = count(rc, '@e[type=item,nbt={Item:{id:"orespawn:ultimate_king_crown"}}]')
    check("El Rey Definitivo suelta su corona al morir", crowns >= 1, f"coronas={crowns}")
    intro = count(rc, "@e[tag=drama_cater,tag=orespawn_intro]")
    check("presentación del Caterkiller", intro == 1, f"{intro}")
    rc.cmd("kill @e[tag=drama_cater]")
    rc.cmd("kill @e[type=orespawn:the_prince]")
    rc.cmd("kill @e[type=item]")


def space_mobzilla(rc):
    """Mobzilla Espacial: estadísticas, escudo de asteroides y caída como estrella al morir el dragón."""
    rc.cmd(f'summon orespawn:space_mobzilla 40 {Y} -20 {{Tags:["space"]}}')
    time.sleep(3)
    sel = "@e[tag=space,limit=1]"
    got = [number(rc.cmd(f"attribute {sel} minecraft:{a} get")) for a in ("max_health", "attack_damage", "armor")]
    check("estadísticas del Mobzilla Espacial (8000 de vida emulada sobre 1024)", got == [1024, 250, 24], f"{got}")
    rocks = count(rc, "@e[type=orespawn:cosmic_asteroid]")
    check("escudo de seis asteroides", rocks == 6, f"asteroides={rocks}")
    before = number(rc.cmd(f"data get entity {sel} Health"))
    rc.cmd(f"damage {sel} 100 minecraft:mob_attack")
    shielded = before - number(rc.cmd(f"data get entity {sel} Health"))
    rc.cmd("kill @e[type=orespawn:cosmic_asteroid]")
    time.sleep(2)
    before = number(rc.cmd(f"data get entity {sel} Health"))
    rc.cmd(f"damage {sel} 100 minecraft:mob_attack")
    bare = before - number(rc.cmd(f"data get entity {sel} Health"))
    check("el escudo reduce el daño", 0 < shielded < bare * 0.4, f"con escudo {shielded:.2f}, sin escudo {bare:.2f}")
    rc.cmd("kill @e[tag=space]")
    time.sleep(1)
    gone = count(rc, "@e[type=orespawn:cosmic_asteroid]")
    check("los asteroides desaparecen con su dueño", gone == 0, f"{gone}")
    rc.cmd("kill @e[type=item]")

    end = "execute in minecraft:the_end run"
    rc.cmd(f"{end} forceload add -48 -48 48 48")
    rc.cmd(f'{end} summon minecraft:ender_dragon 0 90 0 {{Tags:["test_dragon"]}}')
    time.sleep(1)
    rc.cmd(f"{end} damage @e[tag=test_dragon,limit=1] 5000 minecraft:explosion")
    found, rocks = 0, 0
    for _ in range(45):
        time.sleep(1)
        reply = rc.cmd(f"{end} execute if entity @e[type=orespawn:space_mobzilla]")
        m = re.search(r"count: (\d+)", reply, re.I)
        found = int(m.group(1)) if m else 0
        if found:
            break
    check("cae del cielo al morir el Dragón del End", found == 1, f"mobzillas={found}")
    if found:
        for _ in range(20):
            time.sleep(1)
            reply = rc.cmd(f"{end} execute if entity @e[type=orespawn:cosmic_asteroid]")
            m = re.search(r"count: (\d+)", reply, re.I)
            rocks = int(m.group(1)) if m else 0
            if rocks:
                break
        check("aterriza y levanta su escudo", rocks == 6, f"asteroides={rocks}")
    rc.cmd(f"{end} kill @e[type=orespawn:space_mobzilla]")
    rc.cmd(f"{end} kill @e[type=minecraft:ender_dragon]")
    rc.cmd(f"{end} kill @e[type=item]")
    rc.cmd(f"{end} forceload remove all")


def classic_progression(rc):
    """Utopía (hormiga negra), altares del Rey y la Reina y castillos de desafío en Peligro."""
    #    Hormiga negra: 1 de vida y sale del hormiguero clásico (AntBlock)
    rc.cmd(f'summon orespawn:ant 60 {Y} -60 {{Tags:["blackant"]}}')
    hp = number(rc.cmd("attribute @e[tag=blackant,limit=1] minecraft:max_health get"))
    check("hormiga negra (vida 1)", hp == 1, f"vida={hp}")
    rc.cmd("kill @e[tag=blackant]")
    rc.cmd(f"fill 66 {Y} -66 74 {Y + 3} -58 air")
    rc.cmd(f"setblock 70 {Y - 1} -62 orespawn:ant_block")
    rc.cmd(f"setblock 80 {Y - 1} -62 orespawn:red_ant_block")
    time.sleep(7)
    black = count(rc, f"@e[type=orespawn:ant,x=70,y={Y},z=-62,distance=..12]")
    red = count(rc, f"@e[type=orespawn:red_ant,x=80,y={Y},z=-62,distance=..12]")
    check("hormiguero clásico suelta hormigas negras", black >= 1, f"negras={black}")
    check("hormiguero rojo suelta hormigas rojas", red >= 1, f"rojas={red}")
    tagged = count(rc, f"@e[type=orespawn:red_ant,tag=orespawn_nest_ant,tag=orespawn_nest_80_{Y - 1}_-62]")
    check("hormigas del nido llevan la etiqueta de su hormiguero", tagged >= red, f"etiquetadas={tagged} rojas={red}")
    #    Límite de 20 por hormiguero: varias rondas de liberación no deben superar el tope.
    rc.cmd("tick sprint 2400")
    time.sleep(25)
    rc.cmd("tick sprint stop")
    own = count(rc, f"@e[type=orespawn:red_ant,tag=orespawn_nest_80_{Y - 1}_-62]")
    check("hormiguero rojo: máximo 20 hormigas propias", 1 <= own <= 20, f"propias={own}")
    rc.cmd("kill @e[type=orespawn:ant]")
    rc.cmd("kill @e[type=orespawn:red_ant]")
    rc.cmd(f"setblock 70 {Y - 1} -62 grass_block")
    rc.cmd(f"setblock 80 {Y - 1} -62 grass_block")

    reply = rc.cmd(f'summon item 60 {Y} -60 {{Item:{{id:"orespawn:miners_dream",count:16}},Tags:["probe"]}}')
    check("objeto orespawn:miners_dream (Sueño del Minero)", "Summoned" in reply, reply)
    rc.cmd("kill @e[tag=probe]")

    #    Utopía: dimensión propia, pacífica, con su bioma y sus altares reales
    utopia = "execute in orespawn:utopia run"
    biome = rc.cmd(f"{utopia} locate biome orespawn:utopia")
    check("Utopía: bioma propio", "orespawn:utopia" in biome and "nearest" in biome.lower(), biome)
    altar = rc.cmd(f"{utopia} locate structure orespawn:royal_altar")
    check("Utopía: altar del Rey o la Reina", "nearest" in altar.lower(), altar)
    rc.cmd(f"{utopia} forceload add 0 0 63 63")
    time.sleep(3)
    for who, egg in (("king", "the_king_egg"), ("queen", "the_queen_egg")):
        placed = rc.cmd(f"{utopia} place template orespawn:utopia/{who}_altar 0 150 0")
        items = rc.cmd(f"{utopia} data get block 30 154 30 Items")
        check(f"altar {who}: cofre con el huevo", f"orespawn:{egg}" in items, f"{placed} / {items[:160]}")
    rc.cmd(f"{utopia} forceload remove all")

    #    Peligro: castillos de desafío del Rey y la Reina
    danger = "execute in orespawn:danger run"
    castle = rc.cmd(f"{danger} locate structure orespawn:challenge_castle")
    check("Peligro: castillo de desafío", "nearest" in castle.lower(), castle)
    rc.cmd(f"{danger} forceload add 400 400 495 495")
    time.sleep(3)
    rc.cmd(f"{danger} place template orespawn:danger/king_castle_6 400 -58 400")
    prince = rc.cmd(f"{danger} data get block 439 -40 442 Items")
    check("castillo del Rey (6 pisos): huevo del Príncipe arriba", "orespawn:the_prince_egg" in prince, prince[:160])
    royal = rc.cmd(f"{danger} data get block 462 -40 442 Items")
    check("castillo del Rey: armadura real", "orespawn:royal_helmet" in royal, royal[:160])
    loot = rc.cmd(f"{danger} data get block 451 -30 430 LootTable")
    check("castillo: cofre con botín del piso", "orespawn:chests/castle_level5" in loot, loot)
    spawner = rc.cmd(f"{danger} data get block 423 -58 400 SpawnData")
    check("castillo: generador de criaturas", "orespawn:large_worm" in spawner, spawner[:160])
    for mob, (x, y, z) in (("cloud_shark", (435, -40, 426)), ("rotator", (436, -20, 427)), ("bee", (437, -11, 428))):
        got = rc.cmd(f"{danger} data get block {x} {y} {z} SpawnData")
        check(f"castillo del Rey: generador clásico de {mob}", f"orespawn:{mob}" in got, got[:160])
    rc.cmd(f"{danger} place template orespawn:danger/queen_castle_4 400 -58 400")
    queen = rc.cmd(f"{danger} data get block 434 -57 401 SpawnData")
    check("castillo de la Reina: generador", "orespawn:" in queen, queen[:160])
    rc.cmd(f"{danger} forceload remove all")


def water_dragon(rc):
    """Water Dragon: estadísticas y botín clásicos, objetos nuevos y su guarida en el océano."""
    rc.cmd("kill @e[type=item]")
    reply = rc.cmd(f'summon orespawn:water_dragon 30 {Y} -30 {{NoAI:1b,Tags:["wd_stat"]}}')
    check("/summon orespawn:water_dragon", "Summoned" in reply, reply)
    sel = "@e[type=orespawn:water_dragon,tag=wd_stat,limit=1]"
    got = [number(rc.cmd(f"attribute {sel} minecraft:{a} get")) for a in ("max_health", "attack_damage", "armor")]
    check("estadísticas clásicas de water_dragon", got == [150, 20, 8], f"{got} esperado [150, 20, 8]")
    rc.cmd(f"kill {sel}")
    time.sleep(1.5)
    for drop in ("orespawn:water_dragon_scale", "minecraft:item_frame", "minecraft:cod"):
        check(f"botín de water_dragon: {drop}", count(rc, f'@e[type=item,nbt={{Item:{{id:"{drop}"}}}}]') > 0)
    rc.cmd("kill @e[type=item]")
    rc.cmd("kill @e[type=experience_orb]")
    for item in ("water_dragon_egg", "water_dragon_cage", "water_ball", "water_dragon_ore", "raw_uranium", "raw_titanium"):
        reply = rc.cmd(f'summon item 30 {Y} -30 {{Item:{{id:"orespawn:{item}",count:1}},Tags:["probe"]}}')
        check(f"objeto orespawn:{item}", "Summoned" in reply, reply)
    rc.cmd("kill @e[tag=probe]")
    #    Guarida: una pileta de agua a nivel del mar; la guarida busca aire sobre agua quieta entre y 100 y 41.
    rc.cmd("forceload add 80 80 127 127")
    time.sleep(2)
    rc.cmd("fill 94 61 94 113 62 113 minecraft:glass")
    rc.cmd("fill 95 62 95 112 62 112 minecraft:water")
    placed = rc.cmd("place feature orespawn:water_dragon_lair 100 63 100")
    check("guarida del Water Dragon colocada", "placed" in placed.lower() and "fail" not in placed.lower(), placed)
    sand = rc.cmd("fill 86 62 86 121 62 121 minecraft:sandstone replace minecraft:sand")
    check("guarida: islote de arena de 7x7", "49" in sand, sand)
    spawners = rc.cmd("fill 86 65 86 121 65 121 minecraft:stone replace minecraft:spawner")
    check("guarida: cuatro generadores", re.search(r"\b4\b", spawners) is not None, spawners)
    rc.cmd("fill 80 55 80 127 64 127 minecraft:air")
    rc.cmd("fill 80 65 80 127 75 127 minecraft:air")
    rc.cmd("forceload remove 80 80 127 127")


def classic_critters(rc):
    """Tanda 1 de criaturas clásicas: invocación, estadísticas, botín fijo, objetos nuevos y la mazmorra del Ruby Bird."""
    rc.cmd("kill @e[type=item]")
    stats = {"cricket": (3, 0, 0), "frog": (8, 0, 0), "coin": (1, 0, 0), "tshirt": (1, 0, 0), "cliff_racer": (5, 1, 0),
             "goldfish": (6, 1, 0), "flounder": (5, 0, 0), "whale": (100, 0, 0), "peacock": (15, 4, 0), "rat": (5, 3, 1),
             "gold_cow": (10, 2, 0), "enchanted_cow": (10, 2, 0), "gazelle": (15, 0, 0), "ruby_bird": (2, 2, 0),
             "chipmunk": (5, 1, 0), "lizard": (30, 6, 5)}
    for i, (mob, expected) in enumerate(stats.items()):
        reply = rc.cmd(f'summon orespawn:{mob} {40 + (i % 5) * 6} {Y} {-40 - (i // 5) * 6} {{NoAI:1b,Tags:["critter"]}}')
        check(f"/summon orespawn:{mob}", "Summoned" in reply, reply)
        sel = f"@e[type=orespawn:{mob},tag=critter,limit=1]"
        got = [number(rc.cmd(f"attribute {sel} minecraft:{a} get")) for a in ("max_health", "attack_damage", "armor")]
        check(f"estadísticas clásicas de {mob}", got == list(expected), f"{got} esperado {list(expected)}")
    rc.cmd("kill @e[tag=critter]")
    time.sleep(1.5)
    for drop in ("minecraft:cod", "minecraft:slime_ball", "orespawn:raw_peacock", "minecraft:golden_apple", "minecraft:enchanted_golden_apple"):
        check(f"botín clásico: {drop}", count(rc, f'@e[type=item,nbt={{Item:{{id:"{drop}"}}}}]') > 0)
    rc.cmd("kill @e[type=item]")
    rc.cmd("kill @e[type=experience_orb]")
    items = ["raw_peacock", "cooked_peacock", "peacock_feather"]
    for mob in stats:
        if mob != "ruby_bird": items.append(f"{mob}_egg")
        if mob not in ("coin", "ruby_bird"): items.append(f"{mob}_ore")
        if mob not in ("coin", "tshirt", "ruby_bird"): items.append(f"{mob}_cage")
    missing = [item for item in items if "Summoned" not in rc.cmd(f'summon item 40 {Y} -40 {{Item:{{id:"orespawn:{item}",count:1}},Tags:["probe"]}}')]
    check(f"{len(items)} objetos nuevos de la tanda 1", not missing, f"faltan {missing}")
    rc.cmd("kill @e[tag=probe]")
    #    Mazmorra del Ruby Bird: busca lava entre y 50 y 6 en la esquina del chunk y talla la sala de 10x5x10 ahí.
    rc.cmd("forceload add 160 160 191 191")
    time.sleep(2)
    rc.cmd("fill 160 20 160 167 20 167 minecraft:lava")
    placed = rc.cmd("place feature orespawn:ruby_bird_dungeon 160 30 160")
    check("mazmorra del Ruby Bird colocada", "placed" in placed.lower() and "fail" not in placed.lower(), placed)
    spawners = rc.cmd("fill 160 21 160 177 21 177 minecraft:stone replace minecraft:spawner")
    check("mazmorra: un generador de Ruby Bird", re.search(r"\b1\b", spawners) is not None, spawners)
    floor = rc.cmd("fill 160 20 160 177 20 177 minecraft:stone replace minecraft:mossy_cobblestone")
    check("mazmorra: piso de piedra musgosa", re.search(r"\b\d{2,3}\b", floor) is not None, floor)
    rc.cmd("fill 156 15 156 181 30 181 minecraft:air")
    rc.cmd("forceload remove 160 160 191 191")


def classic_foes(rc):
    """Tanda 2 de criaturas clásicas: hostiles y voladores (Bee, Cloud Shark, Rotator, Skate, fantasmas, Fairy, Criminal, Easter Bunny)."""
    rc.cmd("kill @e[type=item]")
    stats = {"bee": (80, 12, 5), "cloud_shark": (15, 6, 5), "rotator": (35, 10, 8), "skate": (8, 8, 4), "ghost": (2, 0, 0),
             "ghost_skelly": (5, 0, 0), "fairy": (40, 3, 4), "criminal": (100, 1, 18), "easter_bunny": (10, 8, 0)}
    for i, (mob, expected) in enumerate(stats.items()):
        reply = rc.cmd(f'summon orespawn:{mob} {40 + (i % 5) * 6} {Y} {-70 - (i // 5) * 6} {{NoAI:1b,Tags:["foe"]}}')
        check(f"/summon orespawn:{mob}", "Summoned" in reply, reply)
        sel = f"@e[type=orespawn:{mob},tag=foe,limit=1]"
        got = [number(rc.cmd(f"attribute {sel} minecraft:{a} get")) for a in ("max_health", "attack_damage", "armor")]
        check(f"estadísticas clásicas de {mob}", got == list(expected), f"{got} esperado {list(expected)}")
    rc.cmd("kill @e[tag=foe]")
    time.sleep(1.5)
    for drop in ("orespawn:butter_candy", "minecraft:sugar", "minecraft:emerald", "minecraft:chicken"):
        check(f"botín clásico: {drop}", count(rc, f'@e[type=item,nbt={{Item:{{id:"{drop}"}}}}]') > 0)
    rc.cmd("kill @e[type=item]")
    rc.cmd("kill @e[type=experience_orb]")
    items = ["butter_candy", "crystal_torch"]
    for mob in stats:
        items.append(f"{mob}_egg")
        if not mob.startswith("ghost"): items += [f"{mob}_ore", f"{mob}_cage"]
    missing = [item for item in items if "Summoned" not in rc.cmd(f'summon item 40 {Y} -70 {{Item:{{id:"orespawn:{item}",count:1}},Tags:["probe"]}}')]
    check(f"{len(items)} objetos nuevos de la tanda 2", not missing, f"faltan {missing}")
    rc.cmd("kill @e[tag=probe]")
    placed = rc.cmd(f"setblock 40 {Y} -70 orespawn:crystal_torch")
    check("antorcha de cristal colocable", "changed" in placed.lower(), placed)
    rc.cmd(f"setblock 40 {Y} -70 minecraft:air")
    # Los fantasmas atraviesan paredes: uno encerrado en piedra sigue vivo tras unos segundos (inmune a la asfixia).
    rc.cmd(f"fill 58 {Y} -82 60 {Y + 2} -80 minecraft:stone")
    rc.cmd(f'summon orespawn:ghost 59 {Y + 1} -81 {{PersistenceRequired:0b,Tags:["walled"]}}')
    time.sleep(3)
    check("el fantasma no se asfixia en un muro", count(rc, "@e[tag=walled]") == 1)
    rc.cmd("kill @e[tag=walled]")
    rc.cmd(f"fill 58 {Y} -82 60 {Y + 2} -80 minecraft:air")


def classic_pets(rc):
    """Tanda 3a de criaturas clásicas: mascotas (Hydrolisc, Rubber Ducky, Stinky)."""
    rc.cmd("kill @e[type=item]")
    stats = {"hydrolisc": (100, 1, 10), "rubber_ducky": (5, 6, 1), "stinky": (100, 10, 6)}
    for i, (mob, expected) in enumerate(stats.items()):
        reply = rc.cmd(f'summon orespawn:{mob} {40 + i * 6} {Y} -56 {{NoAI:1b,Tags:["pet"]}}')
        check(f"/summon orespawn:{mob}", "Summoned" in reply, reply)
        sel = f"@e[type=orespawn:{mob},tag=pet,limit=1]"
        got = [number(rc.cmd(f"attribute {sel} minecraft:{a} get")) for a in ("max_health", "attack_damage", "armor")]
        check(f"estadísticas clásicas de {mob}", got == list(expected), f"{got} esperado {list(expected)}")
    rc.cmd("kill @e[tag=pet]")
    rc.cmd("kill @e[type=item]")
    # Patitos: botín de plumas, y el recuento de muertes se guarda.
    for i in range(16):
        rc.cmd(f'summon orespawn:rubber_ducky {40 + i % 8} {Y} {-58 - i // 8} {{NoAI:1b,Tags:["duck"]}}')
    rc.cmd("kill @e[tag=duck]")
    time.sleep(1.5)
    check("botín clásico del patito: plumas", count(rc, '@e[type=item,nbt={Item:{id:"minecraft:feather"}}]') > 0)
    rc.cmd("kill @e[type=item]")
    rc.cmd("kill @e[type=experience_orb]")
    rc.cmd(f'summon orespawn:rubber_ducky 40 {Y} -60 {{NoAI:1b,KillCount:6,Tags:["evil"]}}')
    kills = rc.cmd("data get entity @e[tag=evil,limit=1] KillCount")
    check("el patito recuerda cuántas veces lo mataron", number(kills) == 6, kills)
    rc.cmd("kill @e[tag=evil]")
    rc.cmd(f'summon orespawn:stinky 46 {Y} -60 {{NoAI:1b,StinkySkin:7,Tags:["stinky"]}}')
    skin = rc.cmd("data get entity @e[tag=stinky,limit=1] StinkySkin")
    check("Stinky guarda su color", number(skin) == 7, skin)
    rc.cmd("kill @e[tag=stinky]")
    rc.cmd("kill @e[type=item]")
    rc.cmd("kill @e[type=experience_orb]")
    items = []
    for mob in stats: items += [f"{mob}_egg", f"{mob}_ore", f"{mob}_cage"]
    missing = [item for item in items if "Summoned" not in rc.cmd(f'summon item 40 {Y} -56 {{Item:{{id:"orespawn:{item}",count:1}},Tags:["probe"]}}')]
    check(f"{len(items)} objetos nuevos de la tanda 3a", not missing, f"faltan {missing}")
    rc.cmd("kill @e[tag=probe]")


def classic_mounts(rc):
    """Tanda 3b de criaturas clásicas: monturas (Ostrich, Cephadrome, Dragon, Leonopteryx)."""
    rc.cmd("kill @e[type=item]")
    stats = {"ostrich": (25, 6, 0), "cephadrome": (300, 70, 16), "dragon": (200, 35, 14), "leonopteryx": (250, 55, 16)}
    for i, (mob, expected) in enumerate(stats.items()):
        reply = rc.cmd(f'summon orespawn:{mob} {20 + i * 8} {Y} -40 {{NoAI:1b,Tags:["mount"]}}')
        check(f"/summon orespawn:{mob}", "Summoned" in reply, reply)
        sel = f"@e[type=orespawn:{mob},tag=mount,limit=1]"
        got = [number(rc.cmd(f"attribute {sel} minecraft:{a} get")) for a in ("max_health", "attack_damage", "armor")]
        check(f"estadísticas clásicas de {mob}", got == list(expected), f"{got} esperado {list(expected)}")
    rc.cmd("kill @e[tag=mount]")
    time.sleep(1.5)
    for drop in ("orespawn:uranium_nugget", "orespawn:kraken_repellent", "minecraft:beef", "minecraft:chicken"):
        check(f"botín clásico de las monturas: {drop}", count(rc, f'@e[type=item,nbt={{Item:{{id:"{drop}"}}}}]') > 0)
    rc.cmd("kill @e[type=item]")
    rc.cmd("kill @e[type=experience_orb]")
    # El dragón no se quema: sigue con toda su vida tras unos segundos en lava.
    rc.cmd(f"fill 18 {Y - 1} -52 20 {Y} -50 minecraft:lava")
    rc.cmd(f'summon orespawn:dragon 19 {Y} -51 {{NoAI:1b,DragonType:1,Tags:["lava_dragon"]}}')
    time.sleep(3)
    health = rc.cmd("data get entity @e[tag=lava_dragon,limit=1] Health")
    check("el dragón no se quema en lava", number(health) == 200, health)
    kind = rc.cmd("data get entity @e[tag=lava_dragon,limit=1] DragonType")
    check("el dragón guarda si es de hielo", number(kind) == 1, kind)
    rc.cmd("kill @e[tag=lava_dragon]")
    rc.cmd(f"fill 18 {Y - 1} -52 20 {Y} -50 minecraft:air")
    rc.cmd(f"fill 18 {Y - 1} -52 20 {Y - 1} -50 minecraft:grass_block")
    rc.cmd("kill @e[type=item]")
    # Un jinete se sienta en la montura (comando /ride con un zombi).
    rc.cmd(f'summon orespawn:ostrich 30 {Y} -50 {{NoAI:1b,Tags:["seat"]}}')
    rc.cmd(f'summon minecraft:zombie 30 {Y} -50 {{NoAI:1b,Tags:["rider"]}}')
    ride = rc.cmd("ride @e[tag=rider,limit=1] mount @e[tag=seat,limit=1]")
    check("se puede montar un avestruz", "mount" in ride.lower() or "started" in ride.lower(), ride)
    rc.cmd("kill @e[tag=rider]")
    rc.cmd("kill @e[tag=seat]")
    items = []
    for mob in stats: items += [f"{mob}_egg", f"{mob}_ore", f"{mob}_cage"]
    missing = [item for item in items if "Summoned" not in rc.cmd(f'summon item 20 {Y} -40 {{Item:{{id:"orespawn:{item}",count:1}},Tags:["probe"]}}')]
    check(f"{len(items)} objetos nuevos de la tanda 3b", not missing, f"faltan {missing}")
    rc.cmd("kill @e[tag=probe]")


def classic_partners(rc):
    """Tanda 3c de criaturas clásicas: Girlfriend y Boyfriend."""
    rc.cmd("kill @e[type=item]")
    for i, mob in enumerate(("girlfriend", "boyfriend")):
        reply = rc.cmd(f'summon orespawn:{mob} {20 + i * 4} {Y} -30 {{NoAI:1b,Tags:["partner"]}}')
        check(f"/summon orespawn:{mob}", "Summoned" in reply, reply)
        sel = f"@e[type=orespawn:{mob},tag=partner,limit=1]"
        got = [number(rc.cmd(f"attribute {sel} minecraft:{a} get")) for a in ("max_health", "attack_damage", "armor")]
        check(f"estadísticas clásicas de {mob}", got == [80, 8, 8], f"{got} esperado [80, 8, 8]")
    rc.cmd("kill @e[tag=partner]")
    time.sleep(1.5)
    for drop in ("orespawn:red_heels", "orespawn:black_heels", "orespawn:slippers", "orespawn:boots", "orespawn:game_controller"):
        check(f"botín clásico de novia y novio: {drop}", count(rc, f'@e[type=item,nbt={{Item:{{id:"{drop}"}}}}]') > 0)
    rc.cmd("kill @e[type=item]")
    rc.cmd("kill @e[type=experience_orb]")
    # La ropa elegida y la princesa rana se guardan; no se queman en lava.
    rc.cmd(f"fill 18 {Y - 1} -34 20 {Y} -32 minecraft:lava")
    rc.cmd(f'summon orespawn:girlfriend 19 {Y} -33 {{NoAI:1b,PartnerSkin:7,PartnerRoyal:2,Tags:["lava_girl"]}}')
    time.sleep(3)
    health = rc.cmd("data get entity @e[tag=lava_girl,limit=1] Health")
    check("la novia no se quema en lava", number(health) == 80, health)
    skin = rc.cmd("data get entity @e[tag=lava_girl,limit=1] PartnerSkin")
    check("la novia guarda su ropa", number(skin) == 7, skin)
    royal = rc.cmd("data get entity @e[tag=lava_girl,limit=1] PartnerRoyal")
    check("la novia guarda si es princesa rana", number(royal) == 2, royal)
    rc.cmd("kill @e[tag=lava_girl]")
    rc.cmd(f"fill 18 {Y - 1} -34 20 {Y} -32 minecraft:air")
    rc.cmd(f"fill 18 {Y - 1} -34 20 {Y - 1} -32 minecraft:grass_block")
    rc.cmd("kill @e[type=item]")
    # Un zapato lanzado existe como entidad.
    reply = rc.cmd(f"summon orespawn:thrown_shoe 24 {Y + 3} -34")
    check("/summon orespawn:thrown_shoe", "Summoned" in reply, reply)
    rc.cmd("kill @e[type=orespawn:thrown_shoe]")
    items = ["red_heels", "black_heels", "slippers", "boots", "game_controller"]
    for mob in ("girlfriend", "boyfriend"): items += [f"{mob}_egg", f"{mob}_ore", f"{mob}_cage"]
    missing = [item for item in items if "Summoned" not in rc.cmd(f'summon item 20 {Y} -30 {{Item:{{id:"orespawn:{item}",count:1}},Tags:["probe"]}}')]
    check(f"{len(items)} objetos nuevos de la tanda 3c", not missing, f"faltan {missing}")
    rc.cmd("kill @e[tag=probe]")


def classic_robots(rc):
    """Tanda 3d de criaturas clásicas: Spider Robot, Red Ant Robot y Spider Driver."""
    rc.cmd("kill @e[type=item]")
    stats = {"spider_robot": (1024, 100, 16), "ant_robot": (300, 30, 16), "spider_driver": (16, 2, 0)}
    for i, (mob, expected) in enumerate(stats.items()):
        reply = rc.cmd(f'summon orespawn:{mob} {20 + i * 8} {Y} -20 {{NoAI:1b,Tags:["robot"]}}')
        check(f"/summon orespawn:{mob}", "Summoned" in reply, reply)
        sel = f"@e[type=orespawn:{mob},tag=robot,limit=1]"
        got = [number(rc.cmd(f"attribute {sel} minecraft:{a} get")) for a in ("max_health", "attack_damage", "armor")]
        check(f"estadísticas clásicas de {mob}", got == list(expected), f"{got} esperado {list(expected)}")
    rc.cmd("kill @e[tag=robot]")
    time.sleep(1.5)
    drops = sum(count(rc, f'@e[type=item,nbt={{Item:{{id:"minecraft:{d}"}}}}]') for d in ("redstone", "repeater", "comparator", "redstone_block", "dispenser", "sticky_piston", "piston", "lever"))
    check("botín clásico de los robots (redstone y mecanismos)", drops > 0, f"{drops}")
    rc.cmd("kill @e[type=item]")
    rc.cmd("kill @e[type=experience_orb]")
    # Un jinete se sube a la araña robot, y la araña piloto se mete sola en una vacía.
    rc.cmd(f'summon orespawn:spider_robot 24 {Y} -10 {{NoAI:1b,Tags:["seat_robot"]}}')
    rc.cmd(f'summon minecraft:zombie 24 {Y} -10 {{NoAI:1b,Tags:["robot_rider"]}}')
    ride = rc.cmd("ride @e[tag=robot_rider,limit=1] mount @e[tag=seat_robot,limit=1]")
    check("se puede montar la araña robot", "mount" in ride.lower() or "started" in ride.lower(), ride)
    rc.cmd("kill @e[tag=robot_rider]")
    rc.cmd("kill @e[tag=seat_robot]")
    rc.cmd(f'summon orespawn:spider_robot 36 {Y} -10 {{NoAI:1b,Tags:["driver_robot"]}}')
    rc.cmd(f'summon orespawn:spider_driver 38 {Y} -10 {{Tags:["driver"]}}')
    time.sleep(4)
    passengers = rc.cmd("data get entity @e[tag=driver_robot,limit=1] Passengers")
    check("la araña piloto se sube a la araña robot", "spider_driver" in passengers, passengers)
    rc.cmd("kill @e[tag=driver]")
    rc.cmd("kill @e[tag=driver_robot]")
    rc.cmd("kill @e[type=item]")
    items = ["spider_robot_egg", "ant_robot_egg", "spider_driver_egg", "spider_driver_ore", "spider_driver_cage", "spider_robot_kit", "ant_robot_kit"]
    missing = [item for item in items if "Summoned" not in rc.cmd(f'summon item 20 {Y} -20 {{Item:{{id:"orespawn:{item}",count:1}},Tags:["probe"]}}')]
    check(f"{len(items)} objetos de la tanda 3d", not missing, f"faltan {missing}")
    rc.cmd("kill @e[tag=probe]")


def classic_islands(rc):
    """Islas flotantes clásicas: Island (clara) e IslandToo (oscura) construyen su isla al aparecer."""
    def blocks(cells, block, negate=False):
        word = "unless" if negate else "if"
        return sum("passed" in rc.cmd(f"execute {word} block {x} {y} {z} {block}") for x, y, z in cells)
    top = Y + 30
    rc.cmd(f'summon orespawn:island -39.5 {top} 40.5 {{Tags:["isle"]}}')
    rc.cmd(f'summon orespawn:island_too 40.5 {top} -39.5 {{Tags:["isle"]}}')
    time.sleep(2)
    check("las dos islas siguen vivas", count(rc, "@e[tag=isle]") == 2)
    light = [(x, top + 1, z) for x in range(-42, -37) for z in range(38, 43)]
    got = blocks(light, "minecraft:mycelium")
    check("la isla clara se cubre de micelio", got >= 10, f"{got}/25")
    under = [(x, top, z) for x in range(-41, -38) for z in range(39, 42)]
    got = blocks(under, "minecraft:end_stone") + blocks(under, "minecraft:diamond_ore")
    check("la isla clara tiene piedra del End debajo", got >= 4, f"{got}/9")
    grass = [(x, y, z) for x in range(39, 42) for z in range(-41, -38) for y in range(top + 1, top + 9)]
    got = blocks(grass, "minecraft:grass_block")
    check("la isla oscura tiene césped encima", got >= 5, f"{got}")
    rock = [(x, top, z) for x in range(39, 42) for z in range(-41, -38)]
    got = blocks(rock, "minecraft:air", negate=True)
    check("la isla oscura tiene roca en la base", got >= 4, f"{got}/9")
    reply = rc.cmd(f"setblock 50 {Y} 50 orespawn:island_block")
    check("el bloque de isla se coloca sobre césped", "changed" in reply.lower(), reply)
    rc.cmd(f"setblock 50 {Y} 50 minecraft:air")
    rc.cmd("kill @e[tag=isle]")
    rc.cmd(f"fill -51 {top - 6} 29 -28 {top + 3} 52 minecraft:air")
    rc.cmd(f"fill 18 {top - 1} -62 63 {top + 10} -17 minecraft:air")
    rc.cmd("kill @e[type=orespawn:triffid]")
    rc.cmd("kill @e[type=item]")


def classic_fossils(rc):
    """Huevos fósiles clásicos que faltaban (0.24.0): 44 bloques nuevos."""
    ids = ['spider_ore', 'bat_ore', 'squid_ore', 'chicken_ore', 'skeleton_ore', 'slime_ore', 'zombified_piglin_ore', 'enderman_ore', 'cave_spider_ore', 'silverfish_ore', 'magma_cube_ore', 'witch_ore', 'sheep_ore', 'wolf_ore', 'mooshroom_ore', 'ocelot_ore', 'blaze_ore', 'wither_skeleton_ore', 'ender_dragon_ore', 'snow_golem_ore', 'iron_golem_ore', 'wither_ore', 'villager_ore', 'jumpy_bug_ore', 'spit_bug_ore', 'creeping_horror_ore', 'terrible_terror_ore', 'triffid_ore', 'nightmare_ore', 'lurking_terror_ore', 'ender_knight_ore', 'ender_reaper_ore', 'mobzilla_part_ore', 'leaf_monster_ore', 'crystal_urchin_ore', 'vortex_ore', 'irukandji_ore', 'hercules_beetle_ore', 'crab_ore', 'caterkiller_ore', 'molenoid_ore', 'sea_monster_ore', 'sea_viper_ore', 'hammerhead_ore']
    missing = [i for i in ids if "Summoned" not in rc.cmd(f'summon item 20 {Y} -20 {{Item:{{id:"orespawn:{i}",count:1}},Tags:["fossil"]}}')]
    check(f"{len(ids)} huevos fósiles clásicos nuevos", not missing, f"faltan {missing}")
    rc.cmd("kill @e[tag=fossil]")
    reply = rc.cmd(f"setblock 22 {Y} -22 orespawn:triffid_ore")
    check("el fósil de Triffid se coloca", "changed" in reply.lower(), reply)
    rc.cmd(f"setblock 22 {Y} -22 minecraft:air")
    cages = ["bird_cage", "jumpy_bug_cage", "nightmare_cage"]
    missing = [i for i in cages if "Summoned" not in rc.cmd(f'summon item 20 {Y} -20 {{Item:{{id:"orespawn:{i}",count:1}},Tags:["fossil"]}}')]
    check("3 jaulas clásicas nuevas", not missing, f"faltan {missing}")
    rc.cmd("kill @e[tag=fossil]")


def classic_food(rc):
    """Comida y cultivos clásicos (0.25.0)."""
    ids = ['salt', 'salt_ore', 'butter', 'cheese', 'raw_bacon', 'bacon', 'raw_corn_dog', 'corn_dog', 'cooked_crab_meat', 'crabby_patty', 'salad', 'blt_sandwich', 'buttered_popcorn', 'buttered_salted_popcorn', 'popcorn_bag', 'strawberry', 'strawberry_seed', 'radish', 'rice', 'tomato', 'lettuce', 'quinoa', 'pizza']
    missing = [i for i in ids if "Summoned" not in rc.cmd(f'summon item 20 {Y} -20 {{Item:{{id:"orespawn:{i}",count:1}},Tags:["food"]}}')]
    check(f"{len(ids)} comidas y cultivos clásicos", not missing, f"faltan {missing}")
    rc.cmd("kill @e[tag=food]")
    rc.cmd(f"setblock 24 {Y-1} -24 minecraft:grass_block")
    for block in ("tomato_0", "lettuce_0", "quinoa_0", "radish_plant", "strawberry_plant", "pizza"):
        reply = rc.cmd(f"setblock 24 {Y} -24 orespawn:{block}")
        check(f"se coloca orespawn:{block}", "changed" in reply.lower(), reply)
        rc.cmd(f"setblock 24 {Y} -24 minecraft:air")
    reply = rc.cmd(f"setblock 24 {Y} -24 orespawn:salt_ore")
    check("se coloca la mena de sal", "changed" in reply.lower(), reply)
    rc.cmd(f"setblock 24 {Y} -24 minecraft:air")


def classic_gear(rc):
    """Herramientas y armaduras clásicas que faltaban (0.26.0)."""
    ids = [f"{m}_{t}" for m in ("crystal_wood", "kyanite", "pink_tourmaline") for t in ("sword", "pickaxe", "shovel", "hoe", "axe")]
    ids += [f"{m}_{p}" for m in ("lava_eel", "experience", "pink_tourmaline", "peacock_feather", "lapis") for p in ("helmet", "chestplate", "leggings", "boots")]
    ids += ["crystal_sticks", "lava_eel", "experience_sword", "pink_tourmaline_block", "ultimate_hammer", "ruby_hammer", "crystal_wood_hammer", "pink_tourmaline_hammer", "ruby_scythe", "ultimate_scythe", "crystal_wood_scythe", "supreme_bow"]
    missing = [i for i in ids if "Summoned" not in rc.cmd(f'summon item 20 {Y} -20 {{Item:{{id:"orespawn:{i}",count:1}},Tags:["gear"]}}')]
    check(f"{len(ids)} herramientas, armaduras y objetos clásicos nuevos", not missing, f"faltan {missing}")
    rc.cmd("kill @e[tag=gear]")
    # Las herramientas de OrPort están en las etiquetas vanilla, para que la mesa ofrezca Eficiencia, Filo, etc.
    for item, tag in (("ultimate_pickaxe", "pickaxes"), ("ultimate_hammer", "pickaxes"), ("kyanite_hammer", "pickaxes"), ("ultimate_scythe", "swords"), ("ruby_axe", "axes"),
                      ("kyanite_shovel", "shovels"), ("emerald_hoe", "hoes"), ("big_bertha", "swords")):
        rc.cmd(f'summon item 20 {Y} -20 {{Item:{{id:"orespawn:{item}",count:1}},Tags:["tagged"],PickupDelay:32767}}')
        reply = rc.cmd(f"execute if items entity @e[tag=tagged,limit=1] contents #minecraft:{tag}")
        check(f"{item} en #minecraft:{tag}", "passed" in reply.lower(), reply)
        rc.cmd("kill @e[tag=tagged]")


def classic_rocks(rc):
    """Piedras clásicas y bola de hielo (0.27.0)."""
    ids = ["small_rock", "rock", "flame_rock", "poison_rock", "slowness_rock", "weakness_rock", "painful_rock",
           "explosive_rock", "flame_crystal", "poison_crystal", "slowness_crystal", "explosive_crystal", "ice_ball"]
    missing = [i for i in ids if "Summoned" not in rc.cmd(f'summon item 20 {Y} -20 {{Item:{{id:"orespawn:{i}",count:1}},Tags:["rocks"]}}')]
    check(f"{len(ids)} piedras clásicas y la bola de hielo", not missing, f"faltan {missing}")
    rc.cmd("kill @e[tag=rocks]")
    rc.cmd(f"setblock 26 {Y-1} -26 minecraft:stone")
    reply = rc.cmd(f"setblock 26 {Y} -26 orespawn:flame_crystal")
    check("una piedra se deja en el suelo", "changed" in reply.lower(), reply)
    rc.cmd(f"setblock 26 {Y} -26 minecraft:air")
    for shot in ("thrown_rock", "ice_ball"):
        reply = rc.cmd(f"summon orespawn:{shot} 26 {Y+5} -26 {{Tags:[\"rocks\"]}}")
        check(f"/summon orespawn:{shot}", "Summoned" in reply, reply)
    rc.cmd("kill @e[tag=rocks]")


def classic_fish(rc):
    """Peces clásicos y la caña de pescar definitiva (0.28.0)."""
    ids = ["green_fish", "blue_fish", "pink_fish", "rock_fish", "wood_fish", "grey_fish", "fire_fish", "sun_fish",
           "spark_fish", "sunspot_urchin", "ultimate_fishing_rod"]
    missing = [i for i in ids if "Summoned" not in rc.cmd(f'summon item 20 {Y} -20 {{Item:{{id:"orespawn:{i}",count:1}},Tags:["fish"]}}')]
    check(f"{len(ids)} peces y la caña definitiva", not missing, f"faltan {missing}")
    rc.cmd("kill @e[tag=fish]")
    reply = rc.cmd(f"summon orespawn:sunspot_urchin 26 {Y+5} -26 {{Tags:[\"fish\"]}}")
    check("/summon orespawn:sunspot_urchin", "Summoned" in reply, reply)
    rc.cmd("kill @e[tag=fish]")


def classic_weapons(rc):
    """Espadas especiales, ácido y bloques cristalizados (0.29.0)."""
    ids = ["nightmare_sword", "poison_sword", "rose_sword", "rat_sword", "fairy_sword", "acid", "crystal_rat", "crystal_fairy", "termite_troll"]
    missing = [i for i in ids if "Summoned" not in rc.cmd(f'summon item 20 {Y} -20 {{Item:{{id:"orespawn:{i}",count:1}},Tags:["weapons"]}}')]
    check(f"{len(ids)} armas y bloques clásicos nuevos", not missing, f"faltan {missing}")
    rc.cmd("kill @e[tag=weapons]")
    reply = rc.cmd(f"summon orespawn:acid 26 {Y+5} -26 {{Tags:[\"weapons\"]}}")
    check("/summon orespawn:acid", "Summoned" in reply, reply)
    rc.cmd("kill @e[tag=weapons]")


def classic_gadgets(rc):
    """Arco de raya, flechas de irukandji, bazuca de calamares, bastón del trueno y llave inglesa (0.30.0)."""
    ids = ["irukandji_arrow", "skate_bow", "squidzooka", "thunder_staff", "wrench"]
    missing = [i for i in ids if "Summoned" not in rc.cmd(f'summon item 20 {Y} -20 {{Item:{{id:"orespawn:{i}",count:1}},Tags:["gadgets"]}}')]
    check(f"{len(ids)} artilugios clásicos nuevos", not missing, f"faltan {missing}")
    rc.cmd("kill @e[tag=gadgets]")
    for shot in ("irukandji_arrow", "thunder_bolt"):
        reply = rc.cmd(f"summon orespawn:{shot} 26 {Y+40} -26 {{Tags:[\"gadgets\"]}}")
        check(f"/summon orespawn:{shot}", "Summoned" in reply, reply)
    rc.cmd("kill @e[tag=gadgets]")


def classic_trees(rc):
    """Árboles frutales, árbol de experiencia, flores, brotes y hojas de cristal y "Love" (0.31.0)."""
    ids = ["apple_tree_seed", "cherry_tree_seed", "peach_tree_seed", "cherries", "peach", "heart", "experience_tree_seed",
           "leaves_apple", "leaves_cherry", "leaves_peach", "leaves_scary", "leaves_experience", "crystal_leaves_2",
           "crystal_leaves_3", "crystal_sapling", "crystal_sapling_2", "crystal_sapling_3", "flower_pink", "flower_blue",
           "flower_black", "flower_scary", "crystal_flower_red", "crystal_flower_green", "crystal_flower_blue",
           "crystal_flower_yellow", "magic_apple"]
    missing = [i for i in ids if "Summoned" not in rc.cmd(f'summon item 20 {Y} -20 {{Item:{{id:"orespawn:{i}",count:1}},Tags:["trees"]}}')]
    check(f"{len(ids)} objetos de árboles y flores", not missing, f"faltan {missing}")
    rc.cmd("kill @e[tag=trees]")
    bad = []
    for n, b in enumerate(["flower_pink", "crystal_flower_red", "crystal_sapling", "experience_sapling"]):
        x = 30 + 2 * n
        rc.cmd(f"setblock {x} {Y - 1} 30 minecraft:grass_block")
        rc.cmd(f"setblock {x} {Y} 30 orespawn:{b}")
        if "passed" not in rc.cmd(f"execute if block {x} {Y} 30 orespawn:{b}"):
            bad.append(b)
    check("flores y brotes se plantan sobre césped", not bad, f"no quedaron: {bad}")
    for n in range(4):
        rc.cmd(f"setblock {30 + 2 * n} {Y} 30 minecraft:air")
    for f in ("fruit_trees", "crystal_flowers", "crystal_tree"):
        reply = rc.cmd(f"place feature orespawn:{f} 40 {Y} 40")
        check(f"rasgo orespawn:{f} registrado", "Unknown" not in reply and "unknown" not in reply and "Invalid" not in reply, reply)


def classic_blocks(rc):
    """Espuma de lava, bloques de perlas y ojos de ender, tierra de molenoide, mesa y horno de cristal, cinta adhesiva
    y maderas del árbol del cielo y duplicador (0.33.0)."""
    ids = ["lava_foam", "ender_pearl_block", "eye_of_ender_block", "molenoid_dirt", "crystal_workbench", "crystal_furnace",
           "duct_tape", "sky_tree_log", "duplicator_log"]
    missing = [i for i in ids if "Summoned" not in rc.cmd(f'summon item 20 {Y} -20 {{Item:{{id:"orespawn:{i}",count:1}},Tags:["blocks33"]}}')]
    check(f"{len(ids)} bloques clásicos nuevos", not missing, f"faltan {missing}")
    rc.cmd("kill @e[tag=blocks33]")
    rc.cmd(f"setblock 34 {Y} 34 orespawn:crystal_furnace")
    reply = rc.cmd(f"data get block 34 {Y} 34")
    check("el horno de cristal tiene su entidad de bloque", "has the following block data" in reply, reply)
    rc.cmd(f"setblock 34 {Y} 34 minecraft:air")
    rc.cmd(f"setblock 36 {Y} 34 orespawn:duct_tape[used=3]")
    check("la cinta adhesiva guarda las tiras usadas", "passed" in rc.cmd(f"execute if block 36 {Y} 34 orespawn:duct_tape[used=3]"))
    rc.cmd(f"setblock 36 {Y} 34 minecraft:air")


def instant_builds(rc):
    """Escaleras y puente instantáneos, refugio, huerto, jaulas de zoológico y rastreador del Nether (0.34.0)."""
    ids = ["step_up", "step_down", "step_across", "instant_shelter", "instant_garden", "zoo_cage_2", "zoo_cage_4",
           "zoo_cage_6", "zoo_cage_8", "zoo_cage_10", "nether_tracker"]
    missing = [i for i in ids if "Summoned" not in rc.cmd(f'summon item 20 {Y} -20 {{Item:{{id:"orespawn:{i}",count:1}},Tags:["inst"]}}')]
    check(f"{len(ids)} objetos de construcción instantánea", not missing, f"faltan {missing}")
    rc.cmd("kill @e[tag=inst]")


def sifter_hoverboard(rc):
    """Tamiz y hoverboard (0.35.0): el hoverboard flota sobre el suelo, cambia de color y cae como objeto al romperse."""
    for i in ("sifter", "hoverboard"):
        reply = rc.cmd(f'summon item 20 {Y} -24 {{Item:{{id:"orespawn:{i}",count:1}},Tags:["sift"]}}')
        check(f"objeto orespawn:{i}", "Summoned" in reply, reply)
    rc.cmd("kill @e[tag=sift]")
    reply = rc.cmd(f'summon orespawn:hoverboard 24.5 {Y} 24.5 {{Tags:["hover"],HoverColor:7}}')
    check("/summon orespawn:hoverboard", "Summoned" in reply, reply)
    time.sleep(3)
    height = number(rc.cmd("data get entity @e[tag=hover,limit=1] Pos[1] 100"))
    check("el hoverboard flota sobre el suelo", height is not None and height > (Y + 0.4) * 100, f"{height}")
    color = number(rc.cmd("data get entity @e[tag=hover,limit=1] HoverColor"))
    check("el hoverboard guarda su color", color == 7, f"{color}")
    rc.cmd("damage @e[tag=hover,limit=1] 10")
    time.sleep(1)
    check("el hoverboard golpeado se rompe", count(rc, "@e[tag=hover]") == 0)
    check("y cae como objeto", count(rc, '@e[type=item,nbt={Item:{id:"orespawn:hoverboard"}}]') > 0)
    rc.cmd("kill @e[tag=hover]")
    rc.cmd("kill @e[type=item]")


CLASSIC_STRUCTURES = ["play_pool", "goldfish_bowl", "frog_pond", "leaf_monster_dungeon", "rubber_ducky_pond", "haunted_house", "small_bee_hive", "mantis_hive", "spit_bug_lair", "igloo_classic", "bouncy_castle", "girlfriend_island", "monster_island", "kyuubi_dungeon", "bee_hive", "shadow_dungeon", "alien_wtf_dungeon", "ender_knight_dungeon", "leon_nest", "cephadrome_altar", "greenhouse_dungeon", "nightmare_rookery", "stinky_house", "white_house", "ender_castle", "inca_pyramid", "robot_lab", "mini_dungeon", "pumpkin", "cloud_shark_dungeon", "rainbow", "danger_dungeon", "rotator_station", "round_rotator", "urchin_spawner", "crystal_haunted_house", "crystal_battle_tower", "damsel_in_distress", "spider_hangout", "red_ant_hangout",
                      "ender_reaper_graveyard", "ender_dragon_hospital", "end_ender_knight_dungeon", "end_ender_castle"]


def classic_structures(rc):
    """Estructuras clásicas generadas desde GenericDungeon (paso 6): cada una se puede colocar con /place structure."""
    bad = []
    for i, name in enumerate(CLASSIC_STRUCTURES):
        x = 2000 + (i % 6) * 256
        z = 2000 + (i // 6) * 256
        rc.cmd(f"forceload add {x - 96} {z - 96} {x + 96} {z + 96}")
        time.sleep(2)
        reply = rc.cmd(f"place structure orespawn:{name} {x} {Y} {z}")
        if "generated" not in reply.lower():
            bad.append(f"{name}: {reply}")
        rc.cmd(f"forceload remove {x - 96} {z - 96} {x + 96} {z + 96}")
    check(f"{len(CLASSIC_STRUCTURES)} estructuras clásicas se colocan", not bad, "; ".join(bad)[:600])
    #    0.40.0: el End vuelve a tener sus estructuras clásicas en las islas exteriores.
    found = rc.cmd("execute in minecraft:the_end run locate structure orespawn:ender_reaper_graveyard")
    check("End: cementerio del Ender Reaper en las islas exteriores", "nearest" in found.lower(), found, required=False)


def classic_loot(rc):
    """0.40.0: botín clásico de Mantis, Vortex, Jumpy Bug y cofre del Basilisco (tablas de botín)."""
    def spawned(table, item, times=1):
        rc.cmd("kill @e[type=item]")
        for _ in range(times):
            rc.cmd(f"loot spawn 30 {Y} 30 loot orespawn:{table}")
        return count(rc, f'@e[type=item,nbt={{Item:{{id:"{item}"}}}}]')
    check("botín de Mantis: pepitas de uranio", spawned("entities/mantis", "orespawn:uranium_nugget") >= 1)
    check("botín de Mantis: diamantes", spawned("entities/mantis", "minecraft:diamond") >= 1)
    check("botín de Vortex: ojo de vórtice", spawned("entities/vortex", "orespawn:vortex_eye") >= 1)
    check("botín de Vortex: Irukandji muerto (al menos una vez en 12)", spawned("entities/vortex", "orespawn:dead_irukandji", 12) >= 1)
    check("botín de Jumpy Bug: equipo de amatista posible", spawned("entities/jumpy_bug", "orespawn:amethyst_block", 20) >= 1)
    # 1/20 por tirada y 1-5 tiradas: en 40 muertes fallaba de vez en cuando; en 120 la probabilidad de no verlo es ínfima.
    check("botín de Cephadrome: bastón del trueno (en 120 muertes)", spawned("entities/cephadrome", "orespawn:thunder_staff", 120) >= 1)
    check("cofre del Basilisco: corn dog (en 20 cofres)", spawned("chests/basilisk_maze", "orespawn:corn_dog", 20) >= 1)
    rc.cmd("kill @e[type=item]")
    #    Turmalina rosa (mena clásica de Crystal) y recetas clásicas que faltaban.
    reply = rc.cmd(f"setblock 30 {Y} 34 orespawn:pink_tourmaline_ore")
    check("bloque orespawn:pink_tourmaline_ore", "Changed" in reply or "changed" in reply, reply)
    rc.cmd(f"setblock 30 {Y} 34 air")
    check("turmalina rosa se suelta a sí misma", spawned("blocks/pink_tourmaline_ore", "orespawn:pink_tourmaline_ore") >= 1)
    rc.cmd("kill @e[type=item]")
    for recipe in ("experience_helmet", "butter_candy", "creeper_launcher", "extreme_torch", "creeper_repellent",
                   "experience_catcher", "ray_gun_recharge", "cobweb_from_string", "oak_door_from_crystal_planks",
                   "white_bed_from_peacock_feathers", "pink_tourmaline_from_smelting"):
        reply = rc.cmd(f"recipe take @a orespawn:{recipe}")
        check(f"receta orespawn:{recipe}", "Unknown recipe" not in reply and "nknown" not in reply, reply)



def classic_worldgen(rc):
    """0.40.0 (tanda 4): rasgos clásicos del Nether, Cristal, Danger, Minería y Utopia, y el cofre de cristal."""
    for f in ("nether_red_ant_nests", "nether_mosquito_plants", "nether_ruby_ore", "crystal_chests_and_spawners",
              "crystal_irukandji_spawner", "crystal_whale_fossil", "danger_ruby_bird_dungeon", "mining_lapis", "utopia_trees"):
        reply = rc.cmd(f"place feature orespawn:{f} 40 {Y} -40")
        check(f"rasgo orespawn:{f} registrado", "Unknown" not in reply and "unknown" not in reply and "Invalid" not in reply, reply)
    rc.cmd("kill @e[type=item]")
    for _ in range(5):
        rc.cmd(f"loot spawn 30 {Y} 30 loot orespawn:chests/crystal_chest")
    check("cofre de cristal suelta objetos", count(rc, "@e[type=item]") >= 1)
    rc.cmd("kill @e[type=item]")
    rc.cmd(f"setblock 34 {Y - 1} 34 minecraft:netherrack")
    rc.cmd(f"setblock 34 {Y} 34 orespawn:mosquito_plant[age=7]")
    rc.cmd(f"setblock 35 {Y} 34 minecraft:stone")
    rc.cmd(f"setblock 35 {Y} 34 minecraft:air")
    check("planta de mosquito aguanta sobre netherrack", "passed" in rc.cmd(f"execute if block 34 {Y} 34 orespawn:mosquito_plant"))
    ids = ["crystal_termite_nest", "random_dungeon", "ender_dragon_cage"]
    missing = [i for i in ids if "Summoned" not in rc.cmd(f'summon item 20 {Y} -20 {{Item:{{id:"orespawn:{i}",count:1}},Tags:["t6"]}}')]
    check("termitero de cristal, mazmorra al azar y jaula del Ender Dragon", not missing, f"faltan {missing}")
    rc.cmd("kill @e[tag=t6]")
    reply = rc.cmd("recipe take @a orespawn:random_dungeon")
    check("receta orespawn:random_dungeon", "nknown" not in reply, reply)
    reply = rc.cmd(f"setblock 36 {Y} 36 orespawn:dungeon_spawner")
    check("bloque orespawn:dungeon_spawner", "hanged" in reply, reply)
    rc.cmd(f"setblock 36 {Y} 36 minecraft:air")
    rc.cmd(f"setblock 34 {Y} 34 minecraft:air")
    rc.cmd("kill @e[type=item]")


def main():
    rc = Rcon()
    # Sin aparición natural ni radio aleatorio de aparición (nombres de 26.x y anteriores).
    for rule in ("spawn_mobs false", "doMobSpawning false", "respawn_radius 0", "spawn_radius 0", "spawnRadius 0"):
        rc.cmd(f"gamerule {rule}")
    rc.cmd("forceload add -64 -64 64 64")
    rc.cmd("kill @e[type=!player]")
    time.sleep(1)

    # 1. Invocación y estadísticas
    for mob, name in (("scorpion", "Scorpion"), ("emperor_scorpion", "Emperor"), ("dungeon_beast", "Dungeon Beast"), ("kraken", "Kraken"), ("attack_squid", "Attack Squid")):
        reply = rc.cmd(f"summon orespawn:{mob} 0 {Y} {0 if mob == 'scorpion' else 20} {{NoAI:1b,Tags:[\"stat\"]}}")
        check(f"/summon orespawn:{mob}", "Summoned" in reply, reply)
    expected = {"scorpion": (15, 4, 10), "emperor_scorpion": (350, 35, 20), "dungeon_beast": (65, 12, 6), "kraken": (1000, 40, 10), "attack_squid": (10, 8, 0)}
    for mob, (hp, atk, arm) in expected.items():
        sel = f"@e[type=orespawn:{mob},tag=stat,limit=1]"
        got = [number(rc.cmd(f"attribute {sel} minecraft:{a} get")) for a in ("max_health", "attack_damage", "armor")]
        check(f"estadísticas de {mob} (vida, ataque, armadura)", got == [hp, atk, arm], f"{got} esperado {[hp, atk, arm]}")
    rc.cmd("kill @e[tag=stat]")
    time.sleep(2)
    for drop in ("orespawn:kraken_tooth", "minecraft:item_frame", "minecraft:ink_sac"):
        check(f"botín de Kraken: {drop}", count(rc, f'@e[type=item,nbt={{Item:{{id:"{drop}"}}}}]') > 0)
    rc.cmd("kill @e[type=item]")

    for i in range(64):
        rc.cmd(f"summon orespawn:dungeon_beast {8+i%16} {Y} {8+i//16} {{NoAI:1b}}")
    rc.cmd("kill @e[type=orespawn:dungeon_beast]")
    time.sleep(2)
    for drop in ("orespawn:pink_tourmaline", "orespawn:crystal_apple", "minecraft:oak_log"):
        check(f"botín de Dungeon Beast: {drop}", count(rc, f'@e[type=item,nbt={{Item:{{id:"{drop}"}}}}]') > 0)
    rc.cmd("kill @e[type=item]")

    # Botín de la vaca de cristal, con tiradas independientes para ambas manzanas.
    for i in range(16):
        rc.cmd(f"summon orespawn:crystal_cow {8+i} {Y} 16 {{NoAI:1b}}")
    rc.cmd("kill @e[type=orespawn:crystal_cow]")
    time.sleep(2)
    for drop in ("orespawn:crystal_apple", "minecraft:apple", "minecraft:beef"):
        check(f"botín de la vaca de cristal: {drop}", count(rc, f'@e[type=item,nbt={{Item:{{id:"{drop}"}}}}]') > 0)
    rc.cmd("kill @e[type=item]")

    # 2. Objetos registrados
    for item in ("scorpion_egg", "emperor_scorpion_egg", "scorpion_cage", "emperor_scorpion_cage",
                 "emperor_scorpion_scale", "scorpion_ore", "emperor_scorpion_ore"):
        reply = rc.cmd(f"summon item 0 {Y} -20 {{Item:{{id:\"orespawn:{item}\",count:1}},Tags:[\"probe\"]}}")
        check(f"objeto orespawn:{item}", "Summoned" in reply, reply)
    rc.cmd("kill @e[tag=probe]")

    # 3. Botín del emperador: la escama es segura
    rc.cmd(f"summon orespawn:emperor_scorpion 40 {Y} 0 {{NoAI:1b}}")
    time.sleep(1)
    rc.cmd("kill @e[type=orespawn:emperor_scorpion]")
    time.sleep(3)
    scale = count(rc, "@e[type=item,nbt={Item:{id:\"orespawn:emperor_scorpion_scale\"}}]")
    obsidian = count(rc, "@e[type=item,nbt={Item:{id:\"minecraft:obsidian\"}}]")
    frame = count(rc, "@e[type=item,nbt={Item:{id:\"minecraft:item_frame\"}}]")
    beef = count(rc, "@e[type=item,nbt={Item:{id:\"minecraft:beef\"}}]")
    check("botín del emperador: escama", scale >= 1, f"escamas={scale}")
    check("botín del emperador: marco, obsidiana y carne", frame >= 1 and obsidian >= 1 and beef >= 1,
          f"marco={frame} obsidiana={obsidian} carne={beef}")
    rc.cmd("kill @e[type=item]")

    # 4. Botín del común: 10 % por pepita de oro, uranio o titanio, de 0 a 2 unidades
    for i in range(40):
        rc.cmd(f"summon orespawn:scorpion {-40 + (i % 8) * 2} {Y} {-40 + (i // 8) * 2} {{NoAI:1b}}")
    time.sleep(1)
    rc.cmd("kill @e[type=orespawn:scorpion]")
    time.sleep(3)
    nuggets = sum(count(rc, f"@e[type=item,nbt={{Item:{{id:\"{n}\"}}}}]")
                  for n in ("minecraft:gold_nugget", "orespawn:uranium_nugget", "orespawn:titanium_nugget"))
    others = count(rc, "@e[type=item]") - nuggets
    check("botín del común: pepitas al matar 40", nuggets >= 1 and others == 0, f"montones de pepitas={nuggets} otros={others}")
    rc.cmd("kill @e[type=item]")

    # 5. Huevos desde un dispensador
    for mob, z in (("scorpion", 30), ("emperor_scorpion", 40)):
        rc.cmd(f"setblock 30 {Y} {z} dispenser[facing=up]{{Items:[{{Slot:0b,id:\"orespawn:{mob}_egg\",count:1}}]}}")
        rc.cmd(f"setblock 31 {Y} {z} redstone_block")
    time.sleep(2)
    check("huevo de escorpión", count(rc, f"@e[type=orespawn:scorpion,x=30,y={Y},z=30,distance=..8]") >= 1)
    check("huevo de emperador", count(rc, f"@e[type=orespawn:emperor_scorpion,x=30,y={Y},z=40,distance=..16]") >= 1)
    rc.cmd("kill @e[type=!player]")
    rc.cmd(f"fill 30 {Y} 30 31 {Y} 40 air")

    # 6. Jaulas: una llena libera al escorpión y deja una jaula vacía
    for mob, z in (("scorpion", -30), ("emperor_scorpion", -50)):
        rc.cmd(f"summon orespawn:thrown_critter_cage 0 {Y + 6} {z} "
               f"{{Item:{{id:\"orespawn:{mob}_cage\",count:1}},Motion:[0.0,-1.0,0.0]}}")
    time.sleep(3)
    check("jaula llena libera escorpión", count(rc, f"@e[type=orespawn:scorpion,x=0,y={Y},z=-30,distance=..8]") >= 1)
    emperors = count(rc, f"@e[type=orespawn:emperor_scorpion,x=0,y={Y},z=-50,distance=..16]")
    if not emperors:
        rc.cmd("execute as @e[type=orespawn:emperor_scorpion] run data get entity @s Pos")
        rc.cmd("execute as @e[type=item] run data get entity @s Pos")
    check("jaula llena libera emperador", emperors >= 1)
    check("jaula vacía devuelta", count(rc, "@e[type=item,nbt={Item:{id:\"orespawn:empty_cage\"}}]") >= 2)
    rc.cmd("kill @e[type=!player]")

    #    y una vacía que golpea a un escorpión puede capturarlo (40 % por intento)
    for i in range(12):
        x = -60 + i * 4
        rc.cmd(f"summon orespawn:scorpion {x} {Y} 50 {{NoAI:1b}}")
        rc.cmd(f"summon orespawn:thrown_critter_cage {x} {Y + 4} 50 "
               f"{{Item:{{id:\"orespawn:empty_cage\",count:1}},Motion:[0.0,-1.0,0.0]}}")
    time.sleep(3)
    caught = count(rc, "@e[type=item,nbt={Item:{id:\"orespawn:scorpion_cage\"}}]")
    check("jaula vacía captura escorpión", caught >= 1, f"capturas={caught}/12")
    rc.cmd("kill @e[type=!player]")

    #    jaulas nuevas de la lista clásica: capturan criaturas de OreSpawn y vanilla, y la llena las libera
    for n, mob in enumerate(("orespawn:crab", "minecraft:villager", "minecraft:sheep")):
        for i in range(8):
            x, z = -60 + i * 4, -60 + n * 5
            rc.cmd(f"summon {mob} {x} {Y} {z} {{NoAI:1b}}")
            rc.cmd(f"summon orespawn:thrown_critter_cage {x} {Y + 4} {z} "
                   f"{{Item:{{id:\"orespawn:empty_cage\",count:1}},Motion:[0.0,-1.0,0.0]}}")
    time.sleep(3)
    for cage in ("crab_cage", "villager_cage", "sheep_cage"):
        got = count(rc, f"@e[type=item,nbt={{Item:{{id:\"orespawn:{cage}\"}}}}]")
        check(f"jaula vacía captura ({cage})", got >= 1, f"capturas={got}/8")
    rc.cmd("kill @e[type=!player]")
    rc.cmd(f"summon orespawn:thrown_critter_cage 20 {Y + 6} -60 {{Item:{{id:\"orespawn:villager_cage\",count:1}},Motion:[0.0,-1.0,0.0]}}")
    time.sleep(3)
    check("jaula con aldeano lo libera", count(rc, f"@e[type=minecraft:villager,x=20,y={Y},z=-60,distance=..8]") >= 1)
    rc.cmd("kill @e[type=!player]")

    # 7. IA (informativo): el común caza una vaca; el emperador invoca escorpiones
    rc.cmd(f"summon orespawn:scorpion 0 {Y} 0")
    rc.cmd(f"summon minecraft:cow 2 {Y} 0 {{NoAI:1b,Tags:[\"prey\"]}}")
    time.sleep(15)
    hurt = rc.cmd("data get entity @e[tag=prey,limit=1] Health")
    alive = count(rc, "@e[tag=prey]")
    check("el común ataca a una vaca cercana", alive == 0 or (number(hurt) or 10) < 10, hurt, required=False)
    rc.cmd("kill @e[type=!player]")
    rc.cmd(f"summon orespawn:emperor_scorpion 0 {Y} 0")
    rc.cmd(f"summon minecraft:villager 6 {Y} 0 {{NoAI:1b,Health:1000f,attributes:[{{id:\"minecraft:max_health\",base:1000d}}],Tags:[\"prey\"]}}")
    time.sleep(30)
    allies = count(rc, "@e[type=orespawn:scorpion]")
    check("el emperador invoca escorpiones", allies >= 1, f"escorpiones={allies}", required=False)
    poisoned = rc.cmd("data get entity @e[tag=prey,limit=1] active_effects")
    check("el emperador puede envenenar", "poison" in poisoned, required=False)
    rc.cmd("kill @e[type=!player]")

    # 8. Hormigas arcoíris e inestable, sus nidos y sus dimensiones
    for mob in ("rainbow_ant", "unstable_ant"):
        rc.cmd(f"summon orespawn:{mob} 0 {Y} -10 {{NoAI:1b,Tags:[\"ant\"]}}")
        got = number(rc.cmd(f"attribute @e[type=orespawn:{mob},limit=1] minecraft:max_health get"))
        check(f"/summon orespawn:{mob} (vida 1)", got == 1, f"vida={got}")
    rc.cmd("kill @e[tag=ant]")
    for item in ("rainbow_ant_egg", "unstable_ant_egg", "rainbow_ant_block", "unstable_ant_block"):
        reply = rc.cmd(f"summon item 0 {Y} -20 {{Item:{{id:\"orespawn:{item}\",count:1}},Tags:[\"probe\"]}}")
        check(f"objeto orespawn:{item}", "Summoned" in reply, reply)
    rc.cmd("kill @e[tag=probe]")
    #    Danger Dimension: plano de lecho de roca, tierra y césped con árboles retorcidos
    rc.cmd("execute in orespawn:danger run forceload add -32 -32 31 31")
    time.sleep(5)
    grass = rc.cmd("execute in orespawn:danger if block 5 -57 5 minecraft:grass_block")
    bedrock = rc.cmd("execute in orespawn:danger if block 5 -64 5 minecraft:bedrock")
    check("Danger Dimension: capas del clásico", "passed" in grass and "passed" in bedrock, f"{grass} / {bedrock}")
    logs = rc.cmd("execute in orespawn:danger run fill -16 -56 -16 15 -36 15 minecraft:stone replace minecraft:oak_log")
    check("Danger Dimension: árboles retorcidos", "successfully" in logs.lower(), logs)
    rc.cmd("execute in orespawn:danger run forceload add 48 48 95 71")
    time.sleep(3)
    ok = 0
    for i in range(3):
        x = 60 + i * 12
        rc.cmd(f"execute in orespawn:danger run fill {x - 4} -57 56 {x + 4} -57 64 minecraft:grass_block")
        rc.cmd(f"execute in orespawn:danger run fill {x - 4} -56 56 {x + 4} -30 64 minecraft:air")
        placed = rc.cmd(f"execute in orespawn:danger run place feature orespawn:scraggly_tree {x} -56 60")
        ok += "placed" in placed.lower() and "fail" not in placed.lower()
        trunk = rc.cmd(f"execute in orespawn:danger if block {x} -56 60 minecraft:oak_log")
        ok += 0 if "passed" in trunk.lower() else -1
    check("árbol retorcido en parcela de césped (3 de 3)", ok == 3, f"colocados={ok}")
    #    Villages: terreno normal y aldeas cada pocos chunks
    found = rc.cmd("execute in orespawn:villages run locate structure orespawn:village")
    m = re.search(r"\((\d+) blocks? away\)", found)
    check("Villages: aldea cercana", m is not None and int(m.group(1)) < 400, found)
    biome = rc.cmd("execute in orespawn:villages run locate biome orespawn:villages")
    check("Villages: bioma propio", "orespawn:villages" in biome and "nearest" in biome.lower(), biome)

    #    Hormigueros para la prueba de supervivencia del cliente; ninguna hormiga preparada.
    rc.cmd("kill @e[type=orespawn:rainbow_ant]")
    rc.cmd("kill @e[type=orespawn:unstable_ant]")
    rc.cmd(f"fill 15 {Y} 15 35 {Y + 4} 30 air")
    rc.cmd(f"setblock 20 {Y - 1} 26 orespawn:rainbow_ant_block")
    rc.cmd("forceload add 208 0 255 47")
    time.sleep(2)
    rc.cmd(f"setblock 230 {Y - 1} 26 orespawn:unstable_ant_block")
    nests = rc.cmd(f"execute if block 20 {Y - 1} 26 orespawn:rainbow_ant_block") + rc.cmd(f"execute if block 230 {Y - 1} 26 orespawn:unstable_ant_block")
    ants = count(rc, "@e[type=orespawn:rainbow_ant]") + count(rc, "@e[type=orespawn:unstable_ant]")
    check("hormigueros colocados y ninguna hormiga preparada", nests.count("passed") == 2 and ants == 0, f"hormigas={ants}")

    # Ambos nidos deben funcionar incluso bajo techo y sin acelerar los ticks.
    for x in (20, 230):
        rc.cmd(f"fill {x - 3} {Y + 3} 23 {x + 3} {Y + 3} 29 minecraft:stone")
    time.sleep(7)
    for mob, x in (("rainbow_ant", 20), ("unstable_ant", 230)):
        emerged = count(rc, f"@e[type=orespawn:{mob},x={x},y={Y},z=26,distance=..16]")
        check(f"{mob} sale del nido colocado", emerged >= 1, f"hormigas={emerged}")
        rc.cmd(f"fill {x - 3} {Y + 3} 23 {x + 3} {Y + 3} 29 air")

    # 9. Los escorpiones ignoran a las tres hormigas, como en el clásico (familia EntityAnt)
    for mob, x in (("scorpion", 50), ("emperor_scorpion", -50)):
        rc.cmd(f"summon orespawn:{mob} {x} {Y} -32")
        for i, ant in enumerate(("red_ant", "rainbow_ant", "unstable_ant")):
            rc.cmd(f"summon orespawn:{ant} {x - 2 + i * 2} {Y} -30 {{NoAI:1b,Tags:[\"bait\"]}}")
    time.sleep(15)
    for mob, x in (("scorpion", 50), ("emperor_scorpion", -50)):
        alive = count(rc, f"@e[tag=bait,x={x},y={Y},z=-30,distance=..4]")
        check(f"{mob} no ataca a las tres hormigas", alive == 3, f"vivas={alive}/3")
    rc.cmd("kill @e[tag=bait]")
    rc.cmd("kill @e[type=orespawn:scorpion]")
    rc.cmd("kill @e[type=orespawn:emperor_scorpion]")

    # 10. Escena para la prueba de cliente (capturas con Xvfb). El jugador aparece en 0,0 mirando al sur.
    rc.cmd("time set noon")
    rc.cmd("weather clear")
    rc.cmd(f"setworldspawn 0 {Y} 0 0 0")
    rc.cmd(f"summon orespawn:scorpion -1 {Y} 3 {{NoAI:1b,PersistenceRequired:1b,Rotation:[150f,0f],Tags:[\"scene\"]}}")
    rc.cmd(f"summon orespawn:scorpion 2 {Y} 5 {{PersistenceRequired:1b,Tags:[\"scene\"]}}")
    rc.cmd(f"summon orespawn:redcow -3.5 {Y} 5 {{NoAI:1b,Invulnerable:1b,PersistenceRequired:1b,Rotation:[120f,0f]}}")
    rc.cmd(f"summon orespawn:emperor_scorpion 2 {Y} 12 {{NoAI:1b,PersistenceRequired:1b,Rotation:[180f,0f],Tags:[\"scene\"]}}")
    time.sleep(2)
    check("escena de cliente preparada", count(rc, "@e[tag=scene]") == 3)
    rc.cmd("kill @e[type=item]")
    # Localizar un bloque generado por el mundo para que el cliente lo recoja en supervivencia.
    crystal = "execute in orespawn:crystal"
    rc.cmd(f"{crystal} run forceload add 32 32 143 143")
    sample = None
    for _ in range(40):
        if "passed" in rc.cmd(f"{crystal} if loaded 143 64 143"):
            break
        time.sleep(1)
    edge = " ".join(f"if block {x} {y} 40 minecraft:air" for x in (47, 48) for y in (25, 26, 27))
    check("pasillo natural entre chunks de Cristal", "passed" in rc.cmd(f"{crystal} {edge}"))
    # Contar en una copia aislada para conservar intacto el laberinto del cliente.
    rc.cmd(f"{crystal} run clone 32 24 32 47 28 47 32 180 32 replace")
    for y, expected_count in ((180, 1), (184, 4)):
        result = rc.cmd(f"{crystal} run fill 32 {y} 32 47 {y} 47 minecraft:glass replace orespawn:crystal_stone")
        check(f"accesos rompibles en capa {y-156}", bool(re.search(rf"\b{expected_count}\b", result)), result)
    walls = rc.cmd(f"{crystal} run fill 32 181 32 47 181 47 minecraft:glass replace minecraft:bedrock")
    check("paredes interiores de roca madre", re.search(r"\b[1-9]\d*\b", walls) is not None, walls)
    rc.cmd(f"{crystal} run fill 32 180 32 47 184 47 minecraft:air")

    def mark_sample(x, z):
        surface = f"{crystal} positioned {x + 0.5} 80 {z + 0.5} positioned over world_surface"
        if "passed" not in rc.cmd(f"{surface} if block ~ ~-1 ~ orespawn:crystal_grass if block ~ ~-2 ~ orespawn:crystal_stone"):
            return False
        return "Summoned" in rc.cmd(f'{surface} run summon minecraft:marker ~ ~ ~ {{Tags:["crystal_sample"]}}')

    # Una semilla puede situar toda la primera zona bajo el océano.
    sample = next(((x, z) for x in range(36, 144, 8) for z in range(36, 144, 8) if mark_sample(x, z)), None)
    if sample is None:
        for x in (-1024, -512, 512, 1024):
            for z in (-1024, -512, 512, 1024):
                rc.cmd(f"{crystal} run forceload add {x} {z}")
                for _ in range(30):
                    if "passed" in rc.cmd(f"{crystal} if loaded {x} 80 {z}"):
                        break
                    time.sleep(1)
                sample = next(((x+dx, z+dz) for dx in (2, 8, 14) for dz in (2, 8, 14) if mark_sample(x+dx, z+dz)), None)
                if sample:
                    break
                rc.cmd(f"{crystal} run forceload remove {x} {z}")
            if sample:
                break
    check("césped natural sobre piedra de cristal", sample is not None, str(sample))
    # Royal succession and the two growth transitions. The tags must survive
    # the entity swap so world scripts can keep tracking their named pet.
    for mob, hp, attack in (("the_queen", 6000, 225), ("the_prince", 500, 10),
                            ("the_prince_teen", 1500, 50), ("the_prince_adult", 3000, 100),
                            ("the_princess", 400, 10), ("the_princess_teen", 1200, 35),
                            ("the_princess_adult", 2400, 75)):
        reply = rc.cmd(f'summon orespawn:{mob} 0 {Y} 24 {{NoAI:1b,Tags:["royal_probe"]}}')
        check(f"invocación real: {mob}", "Summoned" in reply, reply)
        sel = f"@e[type=orespawn:{mob},tag=royal_probe,limit=1]"
        got = [number(rc.cmd(f"attribute {sel} minecraft:{name} get")) for name in ("max_health", "attack_damage")]
        # Minecraft 26.2 caps the attribute at 1024; damage is scaled to retain
        # the original effective health for larger royal creatures.
        expected = [min(hp, 1024), attack]
        check(f"atributos reales: {mob}", got == expected, f"{got} esperado {expected}")
        if mob in ("the_prince_teen", "the_prince_adult"):
            before = number(rc.cmd(f"data get entity {sel} Health"))
            rc.cmd(f"damage {sel} 100 minecraft:generic")
            after = number(rc.cmd(f"data get entity {sel} Health"))
            lost = before - after if before is not None and after is not None else None
            check(f"resistencia clásica: {mob}", lost is not None and abs(lost - 100 * 1024 / hp) < 1,
                  f"perdió {lost}, esperado {100 * 1024 / hp:.2f}")
    rc.cmd("kill @e[tag=royal_probe,type=!orespawn:the_queen]")
    rc.cmd("kill @e[type=item]")
    rc.cmd("kill @e[tag=royal_probe,type=orespawn:the_queen]")
    time.sleep(2)
    check("la Reina deja una Princesa", count(rc, "@e[type=orespawn:the_princess]") >= 1)
    check("la Reina deja huevo del Príncipe", count(rc, '@e[type=item,nbt={Item:{id:"orespawn:the_prince_egg"}}]') >= 1)
    check("la Reina deja escamas", count(rc, '@e[type=item,nbt={Item:{id:"orespawn:queen_scale"}}]') >= 1)
    rc.cmd("kill @e[type=orespawn:the_prince]")
    rc.cmd("kill @e[type=orespawn:the_princess]")
    rc.cmd("kill @e[type=item]")
    rc.cmd(f'summon orespawn:the_prince 0 {Y} 28 {{RoyalKills:26,RoyalFeedings:11,RoyalDays:11,Tags:["royal_growth"],RoyalOwner:"00000000-0000-0000-0000-000000000001",RoyalWaiting:1b}}')
    time.sleep(2)
    check("el Príncipe crece a Teen", count(rc, "@e[type=orespawn:the_prince_teen,tag=royal_growth]") == 1)
    owner = rc.cmd("data get entity @e[type=orespawn:the_prince_teen,tag=royal_growth,limit=1] RoyalOwner")
    check("Teen conserva a su dueño", "00000000-0000-0000-0000-000000000001" in owner, owner)
    rc.cmd("kill @e[tag=royal_growth]")
    rc.cmd(f'summon orespawn:the_prince_teen 0 {Y} 28 {{RoyalKills:26,RoyalDays:11,Tags:["royal_growth"]}}')
    time.sleep(2)
    check("Teen crece a Adult", count(rc, "@e[type=orespawn:the_prince_adult,tag=royal_growth]") == 1)
    rc.cmd("kill @e[tag=royal_growth]")
    rc.cmd(f'summon orespawn:the_prince_adult 0 {Y} 28 {{RoyalAscensionReady:1b,Tags:["royal_ascend"],RoyalOwner:"00000000-0000-0000-0000-000000000001"}}')
    time.sleep(2)
    king = "@e[type=orespawn:the_king,tag=royal_ascend,limit=1]"
    check("Adult asciende a The King", count(rc, king) == 1)
    flag = rc.cmd(f"data get entity {king} KingAscended")
    check("Rey renacido conserva su linaje", "1b" in flag, flag)
    parent = rc.cmd(f"data get entity {king} KingPrinceOwner")
    check("Rey renacido recuerda su antiguo dueño", "00000000-0000-0000-0000-000000000001" in parent, parent)
    rc.cmd("kill @e[tag=royal_ascend]")
    rc.cmd(f'summon orespawn:the_princess 0 {Y} 28 {{RoyalKills:16,RoyalFeedings:9,RoyalDays:9,Tags:["princess_growth"],RoyalOwner:"00000000-0000-0000-0000-000000000001",RoyalWaiting:1b}}')
    time.sleep(2)
    young = "@e[type=orespawn:the_princess_teen,tag=princess_growth,limit=1]"
    check("la Princesa crece a Joven Princesa", count(rc, young) == 1)
    owner = rc.cmd(f"data get entity {young} RoyalOwner")
    check("Joven Princesa conserva a su dueña", "00000000-0000-0000-0000-000000000001" in owner, owner)
    rc.cmd("kill @e[tag=princess_growth]")
    rc.cmd(f'summon orespawn:the_princess_teen 0 {Y} 28 {{RoyalKills:21,RoyalDays:9,Tags:["princess_growth"]}}')
    time.sleep(2)
    check("Joven Princesa crece a Adulta", count(rc, "@e[type=orespawn:the_princess_adult,tag=princess_growth]") == 1)
    rc.cmd("kill @e[tag=princess_growth]")
    rc.cmd(f'summon orespawn:the_princess_adult 0 {Y} 28 {{RoyalAscensionReady:1b,Tags:["princess_ascend"],RoyalOwner:"00000000-0000-0000-0000-000000000001"}}')
    time.sleep(2)
    queen = "@e[type=orespawn:the_queen,tag=princess_ascend,limit=1]"
    check("Princesa Adulta asciende a Ultimate Queen", count(rc, queen) == 1)
    flag = rc.cmd(f"data get entity {queen} QueenAscended")
    check("Reina definitiva conserva el linaje", "1b" in flag, flag)
    owner = rc.cmd(f"data get entity {queen} QueenPrincessOwner")
    check("Reina definitiva recuerda a su cuidador", "00000000-0000-0000-0000-000000000001" in owner, owner)
    rc.cmd("kill @e[tag=princess_ascend]")
    rc.cmd("kill @e[type=orespawn:the_princess]")
    for hp, expected_attack in ((1024, 400), (450, 500), (200, 600)):
        rc.cmd(f'summon orespawn:the_queen 0 {Y} 28 '
               f'{{Health:{hp}.0f,QueenAscended:1b,QueenAscensionCharge:300,Tags:["queen_phase"]}}')
        time.sleep(2)
        target = "@e[type=orespawn:the_queen,tag=queen_phase,limit=1]"
        attack = number(rc.cmd(f"attribute {target} minecraft:attack_damage get"))
        check(f"Reina definitiva con {hp} de salud: {expected_attack} de daño",
              attack == expected_attack, f"daño={attack}")
        rc.cmd("kill @e[tag=queen_phase]")
        rc.cmd("kill @e[type=orespawn:the_princess]")
    rc.cmd(f'summon orespawn:the_queen 0 {Y} 28 '
           '{Health:800.0f,QueenAscended:1b,QueenAscensionCharge:300,Tags:["queen_regen"]}')
    target = "@e[type=orespawn:the_queen,tag=queen_regen,limit=1]"
    initial = number(rc.cmd(f"data get entity {target} Health"))
    time.sleep(6)
    healed = number(rc.cmd(f"data get entity {target} Health"))
    check("Reina definitiva regenera salud", initial is not None and healed is not None and healed > initial,
          f"antes={initial}, después={healed}")
    if not (initial is not None and healed is not None and healed > initial):
        for key in ("Pos", "Fire", "fall_distance", "HurtTime", "OnGround"):
            rc.cmd(f"data get entity {target} {key}")
        rc.cmd(f"execute positioned 0 {Y} 28 run data get entity @e[distance=..20,type=!orespawn:the_queen,sort=nearest,limit=1] id")
    rc.cmd("kill @e[tag=queen_regen]")
    rc.cmd("kill @e[type=orespawn:the_princess]")
    rc.cmd("kill @e[type=item]")
    # Vortex: Crystal boss, original stats and a guaranteed Big Bertha component.
    rc.cmd(f'summon orespawn:vortex 0 {Y} 28 {{NoAI:1b,Tags:["vortex_stat"]}}')
    vortex = "@e[type=orespawn:vortex,tag=vortex_stat,limit=1]"
    stats = [number(rc.cmd(f"attribute {vortex} minecraft:{name} get"))
             for name in ("max_health", "attack_damage", "armor")]
    check("Vortex: salud, daño y armadura", stats == [150, 26, 10], str(stats))
    rc.cmd("kill @e[tag=vortex_stat]")
    time.sleep(2)
    check("Vortex deja su ojo", count(rc, '@e[type=item,nbt={Item:{id:"orespawn:vortex_eye"}}]') >= 1)
    rc.cmd("kill @e[type=item]")
    for item in ("vortex_eye", "vortex_egg"):
        reply = rc.cmd(f'summon item 0 {Y} -20 {{Item:{{id:"orespawn:{item}",count:1}},Tags:["vortex_item"]}}')
        check(f"objeto de Vortex: {item}", "Summoned" in reply, reply)
    rc.cmd("kill @e[tag=vortex_item]")
    # The King and Queen death callbacks leave new heirs nearby; clear them so
    # Vortex chooses the intended target instead of a newly spawned Prince.
    rc.cmd("kill @e[type=!player]")
    rc.cmd("kill @e[type=!player]")
    rc.cmd("kill @e[type=item]")
    rc.cmd(f'summon minecraft:iron_golem 0 {Y} 31 {{Tags:["vortex_target"]}}')
    golem = "@e[type=minecraft:iron_golem,tag=vortex_target,limit=1]"
    ground = number(rc.cmd(f"data get entity {golem} Pos[1]"))
    rc.cmd(f'summon orespawn:vortex 0 {Y + 10} 31 {{Tags:["vortex_ai"]}}')
    heights = []
    for _ in range(10):
        time.sleep(1)
        heights.append(number(rc.cmd(f"data get entity {golem} Pos[1]")))
    check("Vortex levanta a su objetivo", ground is not None and any(
          y is not None and y > ground + 1 for y in heights),
          f"suelo={ground}, alturas={heights}")
    rc.cmd("kill @e[tag=vortex_ai]")
    rc.cmd("kill @e[tag=vortex_target]")
    rc.cmd("kill @e[type=item]")
    rc.cmd(f'summon orespawn:caterkiller 0 {Y} 28 {{NoAI:1b,Tags:["cater_stat"]}}')
    cater = "@e[type=orespawn:caterkiller,tag=cater_stat,limit=1]"
    stats = [number(rc.cmd(f"attribute {cater} minecraft:{name} get"))
             for name in ("max_health", "attack_damage", "armor")]
    check("Caterkiller: salud, daño y armadura", stats == [450, 30, 18], str(stats))
    rc.cmd("kill @e[tag=cater_stat]")
    time.sleep(2)
    check("Caterkiller deja su mandíbula",
          count(rc, '@e[type=item,nbt={Item:{id:"orespawn:caterkiller_jaw"}}]') >= 1)
    rc.cmd("kill @e[type=item]")
    # Troncos a los cuatro lados: si el Caterkiller camina un poco, alguno sigue a menos de 4 bloques.
    for lx, lz in ((12, 28), (4, 28), (8, 24), (8, 32)):
        rc.cmd(f'setblock {lx} {Y} {lz} minecraft:oak_log')
    rc.cmd(f'summon orespawn:caterkiller 8 {Y} 28 '
           '{Health:200.0f,Tags:["cater_heal"],CaterkillerWebCooldown:200}')
    cater = "@e[type=orespawn:caterkiller,tag=cater_heal,limit=1]"
    before = number(rc.cmd(f"data get entity {cater} Health"))
    time.sleep(3)
    after = number(rc.cmd(f"data get entity {cater} Health"))
    check("Caterkiller se cura cerca de troncos", before is not None and after is not None and after > before,
          f"antes={before}, después={after}")
    rc.cmd("kill @e[tag=cater_heal]")
    for lx, lz in ((12, 28), (4, 28), (8, 24), (8, 32)):
        rc.cmd(f'setblock {lx} {Y} {lz} air')
    rc.cmd("kill @e[type=item]")
    rc.cmd(f'summon orespawn:caterkiller 0 {Y} 28 '
           '{Health:400.0f,CaterkillerWoundedTicks:2399,Tags:["cater_morph"]}')
    time.sleep(3)
    check("Caterkiller herido se transforma en Brutalfly",
          count(rc, "@e[type=orespawn:brutalfly,tag=cater_morph]") == 1)
    check("Metamorfosis libera mariposas", count(rc, "@e[type=orespawn:butterfly]") >= 10)
    rc.cmd("kill @e[tag=cater_morph]")
    rc.cmd("kill @e[type=orespawn:butterfly]")
    rc.cmd("kill @e[type=item]")
    rc.cmd("kill @e[type=!player]")
    rc.cmd("kill @e[type=!player]")
    rc.cmd(f'summon minecraft:iron_golem 0 {Y} 12 {{NoAI:1b,Tags:["web_target"]}}')
    rc.cmd(f'summon orespawn:caterkiller 0 {Y} 0 '
           '{CaterkillerWebCooldown:0,Tags:["web_boss"]}')
    target = "@e[type=minecraft:iron_golem,tag=web_target,limit=1]"
    effects = ""
    for _ in range(4):
        time.sleep(1)
        effects = rc.cmd(f"data get entity {target} active_effects")
        if "minecraft:slowness" in effects: break
    check("Telaraña de Caterkiller ralentiza", "minecraft:slowness" in effects, effects)
    rc.cmd("kill @e[tag=web_boss]")
    rc.cmd("kill @e[tag=web_target]")
    rc.cmd("kill @e[type=item]")
    rc.cmd(f'summon orespawn:the_king 0 {Y} 28 {{KingAscended:1b,KingAscensionCharge:499,Tags:["royal_phase"]}}')
    time.sleep(2)
    attack = number(rc.cmd("attribute @e[type=orespawn:the_king,tag=royal_phase,limit=1] minecraft:attack_damage get"))
    check("Rey definitivo entra en fase de combate", attack == 700, f"daño={attack}")
    rc.cmd(f'summon orespawn:the_king 0 {Y} 32 {{NoAI:1b,Tags:["royal_normal"]}}')
    normal = "@e[type=orespawn:the_king,tag=royal_normal,limit=1]"
    ultimate = "@e[type=orespawn:the_king,tag=royal_phase,limit=1]"
    before_normal = number(rc.cmd(f"data get entity {normal} Health"))
    before_ultimate = number(rc.cmd(f"data get entity {ultimate} Health"))
    rc.cmd(f"damage {normal} 100 minecraft:generic")
    rc.cmd(f"damage {ultimate} 100 minecraft:generic")
    after_normal = number(rc.cmd(f"data get entity {normal} Health"))
    after_ultimate = number(rc.cmd(f"data get entity {ultimate} Health"))
    normal_loss = before_normal - after_normal if before_normal is not None and after_normal is not None else None
    ultimate_loss = before_ultimate - after_ultimate if before_ultimate is not None and after_ultimate is not None else None
    check("Rey definitivo resiste mucho más que el Rey normal",
          normal_loss is not None and ultimate_loss is not None and normal_loss > 0 and 0 < ultimate_loss < normal_loss / 2,
          f"pérdida normal={normal_loss}, definitivo={ultimate_loss}")
    rc.cmd("kill @e[tag=royal_normal]")
    rc.cmd("kill @e[tag=royal_phase]")
    rc.cmd(f'summon minecraft:zombie 0 {Y} 38 {{NoAI:1b,Tags:["phase_source"]}}')
    source = "@e[type=minecraft:zombie,tag=phase_source,limit=1]"
    for phase, hp, blocked, allowed in (
        (1, 950, None, f"minecraft:mob_attack by {source}"),
        (2, 700, f"minecraft:mob_attack by {source}", f"minecraft:arrow by {source}"),
        (3, 450, f"minecraft:arrow by {source}", f"minecraft:mob_attack by {source}"),
        (4, 200, "minecraft:explosion", f"minecraft:arrow by {source}"),
    ):
        rc.cmd(f'summon orespawn:the_king 0 {Y} 28 '
               f'{{NoAI:1b,Health:{hp}.0f,KingAscended:1b,KingAscensionCharge:500,Tags:["phase_probe"]}}')
        target = "@e[type=orespawn:the_king,tag=phase_probe,limit=1]"
        state = number(rc.cmd(f"data get entity {target} KingPhase"))
        check(f"fase real según vida: {phase}", state == phase, f"fase={state}")
        initial = number(rc.cmd(f"data get entity {target} Health"))
        if blocked:
            rc.cmd(f"damage {target} 100 {blocked}")
            resisted = number(rc.cmd(f"data get entity {target} Health"))
            check(f"fase {phase} rechaza su ataque", resisted == initial,
                  f"antes={initial}, después={resisted}")
        rc.cmd(f"damage {target} 100 {allowed}")
        damaged = number(rc.cmd(f"data get entity {target} Health"))
        check(f"fase {phase} acepta otro ataque", damaged is not None and initial is not None and damaged < initial,
              f"antes={initial}, después={damaged}")
        rc.cmd("kill @e[tag=phase_probe]")
    rc.cmd("kill @e[tag=phase_source]")
    # Jumpy Bug: statistics, legacy drop and Spit Bug encounter.
    rc.cmd("kill @e[type=item]")
    rc.cmd(f'summon orespawn:jumpy_bug 0 {Y} 28 {{NoAI:1b,Tags:["jumpy_stat"]}}')
    jumpy = '@e[type=orespawn:jumpy_bug,tag=jumpy_stat,limit=1]'
    stats = [number(rc.cmd(f'attribute {jumpy} minecraft:{attribute} get'))
             for attribute in ('max_health', 'attack_damage', 'armor')]
    check('Jumpy Bug: vida, ataque y armadura', stats == [200, 20, 15], f'{stats}')
    rc.cmd('kill @e[tag=jumpy_stat]')
    time.sleep(2)
    check('Jumpy Bug: escama', count(rc, '@e[type=item,nbt={Item:{id:"orespawn:jumpy_bug_scale"}}]') >= 1)
    check('Jumpy Bug: amatistas', count(rc, '@e[type=item,nbt={Item:{id:"orespawn:amethyst"}}]') >= 1)
    rc.cmd('kill @e[type=item]')
    rc.cmd(f'summon orespawn:spit_bug 0 {Y} 28 {{NoAI:1b,Tags:["spit_stat"]}}')
    check('Spit Bug invocable', count(rc, '@e[type=orespawn:spit_bug,tag=spit_stat]') == 1)
    rc.cmd('kill @e[tag=spit_stat]')
    rc.cmd('kill @e[type=item]')
    rc.cmd(f'fill -3 {Y-1} 18 24 {Y-1} 40 minecraft:stone')
    rc.cmd(f'summon orespawn:jumpy_bug 0 {Y} 28 {{Tags:["jumpy_summon"]}}')
    rc.cmd(f'summon minecraft:villager 12 {Y} 28 {{NoAI:1b,Invulnerable:1b,Tags:["jumpy_target"]}}')
    time.sleep(15)
    check('Jumpy Bug invoca Spit Bugs', count(rc, '@e[type=orespawn:spit_bug]') >= 1)
    rc.cmd('kill @e[tag=jumpy_summon]')
    rc.cmd('kill @e[tag=jumpy_target]')
    rc.cmd('kill @e[type=orespawn:spit_bug]')
    common_tags(rc)
    armor_limits(rc)
    royal_drama(rc)
    space_mobzilla(rc)
    classic_progression(rc)
    water_dragon(rc)
    classic_critters(rc)
    classic_foes(rc)
    classic_pets(rc)
    classic_mounts(rc)
    classic_partners(rc)
    classic_robots(rc)
    classic_islands(rc)
    classic_fossils(rc)
    classic_food(rc)
    classic_gear(rc)
    classic_rocks(rc)
    classic_fish(rc)
    classic_weapons(rc)
    classic_gadgets(rc)
    classic_trees(rc)
    classic_blocks(rc)
    instant_builds(rc)
    sifter_hoverboard(rc)
    classic_structures(rc)
    classic_loot(rc)
    classic_worldgen(rc)
    boss_performance(rc)
    classic_bosses(rc)
    giant_weapons(rc)
    # Galería del Mobzilla Espacial (después de las pruebas que limpian el mundo): modelo y cristales en la captura.
    rc.cmd(f'summon orespawn:space_mobzilla 16 {Y} 40 {{NoAI:1b,Silent:1b,Rotation:[160f,0f],Tags:["space_gallery"]}}')
    check("galería del Mobzilla Espacial", count(rc, "@e[tag=space_gallery]") == 1)
    rc.cmd(f'summon orespawn:water_dragon 12 {Y} 24 {{NoAI:1b,Silent:1b,PersistenceRequired:1b,Rotation:[180f,0f],Tags:["wd_gallery"]}}')
    check("galería del Water Dragon", count(rc, "@e[tag=wd_gallery]") == 1)
    # Galería de la tanda 1 de criaturas clásicas, más cerca de la cámara que los jefes.
    critters = ["cricket", "frog", "coin", "tshirt", "cliff_racer", "goldfish", "flounder", "whale", "peacock", "rat",
                "gold_cow", "enchanted_cow", "gazelle", "ruby_bird", "chipmunk", "lizard"]
    for i, mob in enumerate(critters):
        x, z = -7 + (i % 7) * 2.5, 12 + (i // 7) * 4
        rc.cmd(f'summon orespawn:{mob} {x} {Y} {z} {{NoAI:1b,Silent:1b,PersistenceRequired:1b,Rotation:[180f,0f],Tags:["critter_gallery"]}}')
    check("galería de criaturas de la tanda 1", count(rc, "@e[tag=critter_gallery]") == len(critters))
    foes = ["bee", "cloud_shark", "rotator", "skate", "ghost", "ghost_skelly", "fairy", "criminal", "easter_bunny"]
    for i, mob in enumerate(foes):
        rc.cmd(f'summon orespawn:{mob} {-9 + i * 2.2} {Y} 24 {{NoAI:1b,Silent:1b,PersistenceRequired:1b,Rotation:[180f,0f],Tags:["foe_gallery"]}}')
    check("galería de criaturas de la tanda 2", count(rc, "@e[tag=foe_gallery]") == len(foes))
    pets = ["hydrolisc", "rubber_ducky", "stinky"]
    for i, mob in enumerate(pets):
        rc.cmd(f'summon orespawn:{mob} {-2 + i * 2.5} {Y} 9 {{NoAI:1b,Silent:1b,PersistenceRequired:1b,Rotation:[180f,0f],Tags:["pet_gallery"]}}')
    check("galería de mascotas de la tanda 3a", count(rc, "@e[tag=pet_gallery]") == len(pets))
    mounts = ["ostrich", "dragon", "cephadrome"]
    for i, mob in enumerate(mounts):
        rc.cmd(f'summon orespawn:{mob} {6 + i * 4} {Y} 9 {{NoAI:1b,Silent:1b,PersistenceRequired:1b,Rotation:[180f,0f],Tags:["mount_gallery"]}}')
    check("galería de monturas de la tanda 3b", count(rc, "@e[tag=mount_gallery]") == len(mounts))
    for i, mob in enumerate(("girlfriend", "boyfriend")):
        rc.cmd(f'summon orespawn:{mob} {-8 + i * 1.5} {Y} 6 {{NoAI:1b,Silent:1b,PersistenceRequired:1b,Rotation:[180f,0f],Tags:["partner_gallery"]}}')
    check("galería de novia y novio de la tanda 3c", count(rc, "@e[tag=partner_gallery]") == 2)
    for mob, x in (("ant_robot", -14), ("spider_driver", -11)):
        rc.cmd(f'summon orespawn:{mob} {x} {Y} 8 {{NoAI:1b,Silent:1b,PersistenceRequired:1b,Rotation:[180f,0f],Tags:["robot_gallery"]}}')
    check("galería de robots de la tanda 3d", count(rc, "@e[tag=robot_gallery]") == 2)
    rc.cmd("save-all flush")
    time.sleep(3)
    rc.cmd("stop")
    failed = [n for n, ok, req in results if req and not ok]
    print(f"\n{len(results) - len(failed)}/{len(results)} comprobaciones superadas")
    if failed:
        print("Fallos:", *failed, sep="\n - ")
        sys.exit(1)


if __name__ == "__main__":
    main()
