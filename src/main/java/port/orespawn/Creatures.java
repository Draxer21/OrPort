package port.orespawn;

import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.*;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;

public final class Creatures {
    record Species(DeferredHolder<EntityType<?>, EntityType<Creature>> type, double health, double speed, double damage) {}
    static final Map<String, Species> SPECIES = new LinkedHashMap<>();
    private static final DeferredRegister<EntityType<?>> TYPES = DeferredRegister.create(Registries.ENTITY_TYPE, "orespawn");
    static final DeferredHolder<EntityType<?>,EntityType<CageProjectile>> PROJECTILE = TYPES.register("thrown_critter_cage", key ->
        EntityType.Builder.<CageProjectile>of(CageProjectile::new, MobCategory.MISC).sized(0.25f,0.25f)
            .clientTrackingRange(5).build(ResourceKey.create(Registries.ENTITY_TYPE,key)));
    static final DeferredHolder<EntityType<?>,EntityType<SquidShot>> SQUID_SHOT = TYPES.register("squid_shot", key ->
        EntityType.Builder.<SquidShot>of(SquidShot::new, MobCategory.MISC).sized(0.25f,0.25f)
            .clientTrackingRange(5).build(ResourceKey.create(Registries.ENTITY_TYPE,key)));
    static final DeferredHolder<EntityType<?>,EntityType<CaterWebShot>> CATER_WEB = TYPES.register("cater_web", key ->
        EntityType.Builder.<CaterWebShot>of(CaterWebShot::new, MobCategory.MISC).sized(0.25f,0.25f)
            .clientTrackingRange(5).build(ResourceKey.create(Registries.ENTITY_TYPE,key)));
    static final DeferredHolder<EntityType<?>,EntityType<AcidShot>> ACID_SHOT = TYPES.register("acid_shot", key ->
        EntityType.Builder.<AcidShot>of(AcidShot::new, MobCategory.MISC).sized(0.25f,0.25f)
            .clientTrackingRange(5).build(ResourceKey.create(Registries.ENTITY_TYPE,key)));

    static final DeferredHolder<EntityType<?>,EntityType<ClassicMobs.LaserBall>> LASER_BALL = TYPES.register("laser_ball", key ->
        EntityType.Builder.<ClassicMobs.LaserBall>of(ClassicMobs.LaserBall::new, MobCategory.MISC).sized(0.25f,0.25f)
            .clientTrackingRange(8).build(ResourceKey.create(Registries.ENTITY_TYPE,key)));
    static final DeferredHolder<EntityType<?>,EntityType<WaterBall>> WATER_BALL = TYPES.register("water_ball", key ->
        EntityType.Builder.<WaterBall>of(WaterBall::new, MobCategory.MISC).sized(0.25f,0.25f)
            .clientTrackingRange(5).build(ResourceKey.create(Registries.ENTITY_TYPE,key)));
    /** Shoes and game controllers thrown by the Girlfriend, the Boyfriend and players (ClassicPartners). */
    static final DeferredHolder<EntityType<?>,EntityType<ClassicPartners.ShoeShot>> SHOE = TYPES.register("thrown_shoe", key ->
        EntityType.Builder.<ClassicPartners.ShoeShot>of(ClassicPartners.ShoeShot::new, MobCategory.MISC).sized(0.25f,0.25f)
            .clientTrackingRange(5).build(ResourceKey.create(Registries.ENTITY_TYPE,key)));
    /** Space Mobzilla's shield rocks and meteors. */
    static final DeferredHolder<EntityType<?>,EntityType<CosmicAsteroid>> ASTEROID = TYPES.register("cosmic_asteroid", key ->
        EntityType.Builder.<CosmicAsteroid>of(CosmicAsteroid::new, MobCategory.MISC).sized(1.5f,1.5f)
            .clientTrackingRange(10).updateInterval(1).build(ResourceKey.create(Registries.ENTITY_TYPE,key)));

    static void register(IEventBus bus) {
        add("alosaurus", 1.9f, 3.6f, 50, 0.35, 18.0, true, "alosaurus_egg");
        add("trex", 2.0f, 4.2f, 160, 0.38, 22.0, true, "trex_egg");
        add("baryonyx", 1.5f, 2.8f, 40, 0.25, 8.0, false, "baryonyx_egg");
        add("camarasaurus", 0.5f, 1.2f, 20, 0.2, 1.0, false, "camarasaurus_egg");
        add("pointysaurus", 2.9f, 2.9f, 40, 0.35, 15.0, true, "pointysaurus_egg");
        add("cryolophosaurus", 0.75f, 0.75f, 45, 0.25, 8.0, true, "cryolophosaurus_egg");
        add("cavefisher", 1.35f, 0.75f, 20, 0.2, 4.0, true, "cavefisher_egg");
        add("ant", 0.2f, 0.2f, 1, 0.15, 0, false, "ant_egg");
        add("red_ant", 0.2f, 0.2f, 2, 0.2, 1.0, false, "red_ant_egg");
        add("rainbow_ant", 0.1f, 0.1f, 1, 0.15, 0, false, "rainbow_ant_egg");
        add("unstable_ant", 0.1f, 0.1f, 1, 0.15, 0, false, "unstable_ant_egg");
        add("bird", 0.4f, 0.4f, 2, 0.1, 2, false, "bird_egg");
        add("butterfly", 0.4f, 0.4f, 1, 0.1, 2, false, "butterfly_egg");
        add("gammametroid", 1.5f, 1.5f, 100, 0.15, 10.0, true, "gammametroid_egg");
        add("spyro", 0.5f, 0.5f, 200, 0.3, 5.0, false, "spyro_egg");
        add("dragonfly", 1.5f, 0.5f, 10, 0.25, 2.0, false, "dragonfly_egg");
        add("firefly", 0.4f, 0.8f, 1, 0.25, 0.0, false, "firefly_egg");
        add("mosquito", 0.2f, 0.2f, 2, 0.25, 0.0, false, "mosquito_egg");
        add("nastysaurus", 2.2f, 4.6f, 200, 0.35, 32.0, true, "nastysaurus_egg");
        add("alien", 1.1f, 3.25f, 100, 0.65, 12.0, true, "alien_egg");
        add("velocityraptor", 0.5f, 0.6f, 10, 0.55, 2.0, false, "velocityraptor_egg");
        add("small_worm", 0.25f, 1.0f, 10, 0.25, 5.0, true, "smallworm_egg");
        add("medium_worm", 0.5f, 2.0f, 30, 0.25, 10.0, true, "mediumworm_egg");
        add("large_worm", 1.55f, 2.5f, 90, 0.25, 18.0, true, "largeworm_egg");
        add("moth", 0.5f, 0.5f, 1, 0.1, 0.0, false, "moth_egg");
        add("kyuubi", 0.5f, 1.25f, 125, 0.25, 10.0, true, "kyuubi_egg");
        add("hercules_beetle", 3.25f, 2.75f, 250, 0.25, 30, true, "hercules_beetle_egg");
        add("triffid", 2f, 4f, 100, 0, 20, true, "triffid_egg");
        add("scorpion", 0.85f, 0.55f, 15, 0.2, 4, true, "scorpion_egg");
        add("emperor_scorpion", 3.5f, 3f, 350, 0.35, 35, true, "emperor_scorpion_egg");
        add("basilisk", 1.6f, 3.5f, 200, 0.4, 24, true, "basilisk_egg");
        add("mantis", 2.2f, 3f, 120, 0.32, 16, true, "mantis_egg");
        add("mothra", 5.0f, 2.0f, 150, 0.35, 12.0, true, "mothra_egg");
        add("brutalfly", 5.0f, 2.0f, 110, 0.35, 10.0, true, "brutalfly_egg");
        add("caterkiller", 2.9f, 4.6f, 450, 0.35, 30.0, true, "caterkiller_egg");
        add("jumpy_bug", 3f, 3.5f, 200, 0.4, 20, true, "jumpy_bug_egg");
        add("spit_bug", 2f, 2f, 40, 0.33, 6, true, "spit_bug_egg");
        add("vortex", 8.0f, 4.0f, 150, 0.38, 26.0, true, "vortex_egg");
        add("beaver", 0.6f, 0.8f, 15, 0.15, 1.0, false, "beaver_egg");
        add("cassowary", 0.5f, 1.2f, 10, 0.25, 8.0, false, "cassowary_egg");
        add("termite", 0.2f, 0.2f, 5, 0.2, 2.0, false, "termite_egg");
        add("kraken", 4f, 15f, 1000, 0.37, 40, true, "kraken_egg");
        add("attack_squid", 1f, 1.25f, 10, 0.25, 8, true, "attack_squid_egg");
        add("water_dragon", 1.25f, 1.9f, 150, 0.25, 20, true, "water_dragon_egg");
        add("dungeon_beast", 1.15f, 1.1f, 65, 0.29, 12, true, "dungeon_beast_egg");
        add("crystal_cow", 0.9f, 1.4f, 10, 0.2, 0, false, "crystal_cow_egg");
        add("redcow", 0.8f, 0.8f, 10, 0.25, 2, false, "redcow_egg");
        add("stinkbug", 0.55f, 0.55f, 5, 0.15, 0.0, false, "stinkbug_egg");
        add("doom_worm", 0.8f, 0.8f, 3000, 0.1, 2, true, "doomworm_egg");
        add("mobzilla", 9.9f, 25f, 4000, 0.75, 175, true, "mobzilla_egg");
        add("space_mobzilla", 9.9f, 25f, 8000, 0.8, 250, true, "space_mobzilla_egg");
        add("the_king", 22f, 24f, 7000, 0.62, 350, true, "the_king_egg");
        add("the_queen", 22f, 24f, 6000, 0.62, 225, true, "the_queen_egg");
        add("the_prince", 0.75f, 1.25f, 500, 0.32, 10, false, "the_prince_egg");
        add("the_prince_teen", 3.25f, 4.25f, 1500, 0.32, 50, false, null);
        add("the_prince_adult", 6.25f, 10.25f, 3000, 0.32, 100, false, null);
        add("the_princess", 0.75f, 1.25f, 400, 0.32, 10, false, "the_princess_egg");
        add("the_princess_teen", 1.4f, 2.2f, 1200, 0.34, 35, false, null);
        add("the_princess_adult", 2.6f, 4.0f, 2400, 0.36, 75, false, null);
        // Classic bosses and mini-bosses (ClassicMobs): hitboxes measured from each classic model.
        add("hammerhead", 4.8f, 4.6f, 240, 0.35, 75, true, "hammerhead_egg");
        add("molenoid", 3.95f, 1.45f, 200, 0.35, 18, true, "molenoid_egg");
        add("nightmare", 2.7f, 2.55f, 250, 0.2, 30, true, "nightmare_egg");
        add("sea_monster", 1.35f, 3.0f, 110, 0.55, 14, true, "sea_monster_egg");
        add("sea_viper", 1.5f, 1.6f, 160, 0.75, 22, true, "sea_viper_egg");
        add("bomb_omb", 0.5f, 0.7f, 5, 0.2, 4, true, "bomb_omb_egg");
        add("robo_pounder", 2.6f, 6.1f, 200, 0.3, 22, true, "robo_pounder_egg");
        add("robo_gunner", 1.5f, 4.3f, 80, 0.35, 16, true, "robo_gunner_egg");
        add("robo_warrior", 1.6f, 3.1f, 170, 0.34, 12, true, "robo_warrior_egg");
        add("robo_sniper", 1.0f, 1.65f, 20, 0.3, 5, true, "robo_sniper_egg");
        add("jeffery", 3.0f, 10.1f, 550, 0.55, 40, true, "jeffery_egg");
        add("ender_reaper", 1.1f, 3.35f, 90, 0.37, 18, true, "ender_reaper_egg");
        add("ender_knight", 0.5f, 3.25f, 60, 0.32, 12, true, "ender_knight_egg");
        add("creeping_horror", 0.35f, 0.45f, 10, 0.25, 3, true, "creeping_horror_egg");
        add("terrible_terror", 0.4f, 0.7f, 10, 0.3, 5, true, "terrible_terror_egg");
        add("lurking_terror", 1.05f, 1.4f, 30, 0.25, 6, true, "lurking_terror_egg");
        add("crystal_urchin", 1.35f, 2.1f, 25, 0.3, 10, true, "crystal_urchin_egg");
        add("irukandji", 0.25f, 0.3f, 1, 0.15, 20, true, "irukandji_egg");
        add("leaf_monster", 2.5f, 2.95f, 6, 0.25, 2, true, "leaf_monster_egg");
        add("crab", 5.0f, 2.15f, 250, 0.55, 24, true, "crab_egg");
        // Small classic creatures (ClassicCritters), sizes and stats from each 1.7.10 class.
        add("cricket", 0.1f, 0.1f, 3, 0.15, 0, false, "cricket_egg");
        add("frog", 0.75f, 0.75f, 8, 0.1, 0, false, "frog_egg");
        add("coin", 1.5f, 1.5f, 1, 0, 0, false, "coin_egg");
        add("tshirt", 4f, 4f, 1, 0, 0, false, "tshirt_egg");
        add("cliff_racer", 0.75f, 0.5f, 5, 0.33, 1, false, "cliff_racer_egg");
        add("goldfish", 0.75f, 0.5f, 6, 0.22, 1, false, "goldfish_egg");
        add("flounder", 0.55f, 0.25f, 5, 0.25, 0, false, "flounder_egg");
        add("whale", 1.5f, 2.5f, 100, 0.35, 0, false, "whale_egg");
        add("peacock", 0.65f, 1.2f, 15, 0.38, 4, false, "peacock_egg");
        add("rat", 0.25f, 0.5f, 5, 0.25, 3, true, "rat_egg");
        add("gold_cow", 0.8f, 0.8f, 10, 0.25, 2, false, "gold_cow_egg");
        add("enchanted_cow", 0.8f, 0.8f, 10, 0.25, 2, false, "enchanted_cow_egg");
        add("gazelle", 0.6f, 1.8f, 15, 0.3, 0, false, "gazelle_egg");
        add("ruby_bird", 0.4f, 0.4f, 2, 0.1, 2, false, null);
        add("chipmunk", 0.35f, 0.35f, 5, 0.38, 1, false, "chipmunk_egg");
        add("lizard", 1.5f, 1.25f, 30, 0.3, 6, false, "lizard_egg");
        // Classic hostiles and odd fliers (ClassicFoes): size, health, speed and attack of each 1.7.10 class.
        add("bee", 1.5f, 2.5f, 80, 0.32, 12, true, "bee_egg");
        add("cloud_shark", 1.0f, 0.75f, 15, 0.3, 6, true, "cloud_shark_egg");
        add("rotator", 1.0f, 2.0f, 35, 0.25, 10, true, "rotator_egg");
        add("skate", 0.75f, 0.25f, 8, 0.25, 8, true, "skate_egg");
        add("ghost", 0.5f, 1.5f, 2, 0.1, 0, false, "ghost_egg");
        add("ghost_skelly", 1.5f, 2.0f, 5, 0.1, 0, false, "ghost_skelly_egg");
        add("fairy", 0.4f, 0.8f, 40, 0.1, 3, false, "fairy_egg");
        add("criminal", 0.75f, 1.75f, 100, 0.32, 1, true, "criminal_egg");
        add("easter_bunny", 0.5f, 0.75f, 10, 0.45, 8, false, "easter_bunny_egg");
        // Classic pets, tanda 3 (Companion / ClassicPets).
        add("hydrolisc", 0.5f, 0.5f, 100, 0.25, 1, false, "hydrolisc_egg");
        add("rubber_ducky", 0.33f, 0.5f, 5, 0.22, 6, false, "rubber_ducky_egg");
        add("stinky", 0.75f, 0.75f, 100, 0.3, 10, false, "stinky_egg");
        // Classic mounts, tanda 3b (ClassicMounts). The Leonopteryx's 8.25-block-tall box is kept as tall as it is wide.
        add("ostrich", 0.85f, 2.1f, 25, 0.38, 6, false, "ostrich_egg");
        add("cephadrome", 2.5f, 2.25f, 300, 0.25, 70, false, "cephadrome_egg");
        add("dragon", 1.5f, 1.25f, 200, 0.32, 35, false, "dragon_egg");
        add("leonopteryx", 3.5f, 3.5f, 250, 0.25, 55, false, "leonopteryx_egg");
        // Classic partners, tanda 3c (ClassicPartners).
        add("girlfriend", 0.5f, 1.6f, 80, 0.3, 8, false, "girlfriend_egg");
        add("boyfriend", 0.5f, 1.6f, 80, 0.3, 8, false, "boyfriend_egg");
        // Classic robots, tanda 3d (ClassicRobots).
        add("spider_robot", 3.25f, 2.25f, 1500, 0.35, 100, false, "spider_robot_egg");
        add("ant_robot", 2.75f, 1.25f, 300, 0.3, 30, false, "ant_robot_egg");
        add("spider_driver", 1.4f, 0.9f, 16, 0.3, 2, true, "spider_driver_egg");
        // Classic floating islands (ClassicIslands): cores with no spawn egg, as in the classic.
        add("island", 0.5f, 0.5f, 20, 0.1, 0, false, null);
        add("island_too", 0.5f, 0.5f, 20, 0.1, 0, false, null);
        // Classic Elevator (the Hoverboard): rideable board placed with its item, no spawn egg.
        add("hoverboard", 1.25f, 1.0f, 60, 1.33, 0, false, null);
        ClassicItems.register();
        ClassicPartners.register();
        ClassicIslands.register();
        ClassicMobs.register(bus);
        MobConfig.build();
        TYPES.register(bus);
        CreatureSounds.register(bus);
        bus.addListener(Creatures::placements);
        bus.addListener(Creatures::attributes);
    }
    private static void add(String id, float width, float height, double health, double speed, double damage, boolean hostile, String egg) {
        var category = ClassicCritters.category(id) != null ? ClassicCritters.category(id) : ClassicFoes.category(id) != null ? ClassicFoes.category(id) : id.equals("rubber_ducky") ? MobCategory.WATER_CREATURE : ClassicMounts.handles(id) ? MobCategory.AMBIENT : id.equals("stinky") ? MobCategory.MONSTER : id.equals("attack_squid") || id.equals("water_dragon") || ClassicMobs.water(id) ? MobCategory.WATER_CREATURE : hostile ? MobCategory.MONSTER : MobCategory.CREATURE;
        EntityType.EntityFactory<Creature> factory=switch(id){
            case "scorpion" -> Scorpion::new;
            case "emperor_scorpion" -> EmperorScorpion::new;
            case "basilisk" -> Basilisk::new;
            case "triffid" -> Triffid::new;
            case "mantis" -> Mantis::new;
            case "brutalfly" -> Brutalfly::new;
            case "caterkiller" -> CaterKiller::new;
            case "jumpy_bug" -> JumpyBug::new;
            case "spit_bug" -> SpitBug::new;
            case "vortex" -> Vortex::new;
            case "butterfly" -> Butterfly::new;
            case "termite" -> Termite::new;
            case "red_ant" -> RedAnt::new;
            case "ant" -> TravelAnt::new;
            case "rainbow_ant", "unstable_ant" -> TravelAnt::new;
            case "doom_worm" -> DoomWorm::new;
            case "kraken" -> Kraken::new;
            case "mobzilla" -> Mobzilla::new;
            case "space_mobzilla" -> SpaceMobzilla::new;
            case "the_king" -> TheKing::new;
            case "the_queen" -> TheQueen::new;
            case "the_prince", "the_prince_teen", "the_prince_adult", "the_princess", "the_princess_teen", "the_princess_adult" -> RoyalChild::new;
            case "attack_squid" -> AttackSquid::new;
            case "water_dragon" -> WaterDragon::new;
            case "hammerhead","molenoid","nightmare","sea_monster","sea_viper","bomb_omb","robo_pounder","robo_gunner","robo_warrior","robo_sniper","jeffery","ender_reaper","ender_knight","creeping_horror","terrible_terror","lurking_terror","crystal_urchin","irukandji","leaf_monster","crab" -> ClassicMobs.ClassicMob::new;
            case "dungeon_beast" -> DungeonBeast::new;
            case "crystal_cow" -> CrystalCow::new;
            case "redcow","baryonyx","gold_cow","enchanted_cow" -> BreedingCreature::new;
            case "chipmunk", "lizard" -> CannonFodder::new;
            case "rubber_ducky" -> ClassicPets.RubberDucky::new;
            case "stinky" -> ClassicPets.Stinky::new;
            case "ostrich", "cephadrome", "dragon", "leonopteryx" -> ClassicMounts.factory(id);
            case "girlfriend", "boyfriend" -> ClassicPartners.factory(id);
            case "spider_robot", "ant_robot", "spider_driver" -> ClassicRobots.factory(id);
            case "island", "island_too" -> ClassicIslands.factory(id);
            case "hoverboard" -> Hoverboard::new;
            default -> ClassicCritters.handles(id) ? ClassicCritters.factory(id) : ClassicFoes.handles(id) ? ClassicFoes.factory(id) : Companion.supports(id)?Companion::new:Creature::new;
        };
        var type = TYPES.register(id, key -> {
            var builder = EntityType.Builder.<Creature>of(factory, ClassicIslands.handles(id) || id.equals("hoverboard") ? MobCategory.MISC : category).sized(width, height).clientTrackingRange(id.equals("jeffery") || ClassicIslands.handles(id) ? 16 : 10);
            if (ClassicMobs.fireImmune(id)) builder = builder.fireImmune();
            if (ClassicMounts.handles(id)) builder = builder.passengerAttachments(ClassicMounts.seat(id));
            if (id.equals("spider_robot") || id.equals("ant_robot")) builder = builder.passengerAttachments(ClassicRobots.seat(id));
            if (id.equals("hoverboard")) builder = builder.passengerAttachments(new net.minecraft.world.phys.Vec3(0, 0.1, 0));
            return builder.build(ResourceKey.create(Registries.ENTITY_TYPE, key));
        });
        SPECIES.put(id, new Species(type, health, speed, damage));
        if (egg != null) OreSpawn.ITEMS.registerItem(egg,
            id.startsWith("the_") || id.equals("vortex") ? RoyalLore.EggWithLore::new : SpawnEggItem::new, p -> p.spawnEgg(type.get()));
    }
    private static void placements(net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent event) {
        SPECIES.forEach((id, data) -> event.register(data.type.get(),
            switch (id) {
                case "attack_squid", "water_dragon", "sea_monster", "sea_viper", "irukandji", "flounder", "whale", "skate", "rubber_ducky" -> SpawnPlacementTypes.IN_WATER;
                case "cliff_racer", "goldfish", "ruby_bird", "bee", "cloud_shark", "rotator", "ghost", "ghost_skelly", "fairy", "cephadrome", "dragon", "leonopteryx" -> SpawnPlacementTypes.NO_RESTRICTIONS;
                case "dungeon_beast", "kraken", "the_king", "the_queen" -> SpawnPlacementTypes.NO_RESTRICTIONS;
                default -> SpawnPlacementTypes.ON_GROUND;
            },
            net.minecraft.world.level.levelgen.Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
            switch (id) {
                case "scorpion" -> Scorpion::canSpawn;
                case "emperor_scorpion" -> Scorpion::canSpawnEmperor;
                case "attack_squid" -> AttackSquid::canSpawn;
                case "water_dragon" -> WaterDragon::canSpawn;
                case "sea_monster", "sea_viper", "irukandji" -> ClassicMobs::canSpawnInWater;
                case "dungeon_beast" -> DungeonBeast::canSpawn;
                case "mantis" -> Creatures::canSpawnMantis;
                case "caterkiller" -> CaterKiller::canSpawn;
                case "jumpy_bug" -> JumpyBug::canSpawn;
                case "vortex" -> Vortex::canSpawn;
                case "kraken" -> (type, world, reason, pos, random) -> world.getDifficulty() != net.minecraft.world.Difficulty.PEACEFUL
                    && (reason == EntitySpawnReason.COMMAND || reason == EntitySpawnReason.SPAWNER || pos.getY() >= 50
                    && world.getLevel().isRaining() && !world.getLevel().dimension().equals(Termite.CRYSTAL)
                    && Mob.checkMobSpawnRules(type, world, reason, pos, random));
                case "mobzilla" -> Mobzilla::canSpawn;
                case "cricket", "frog", "coin", "tshirt", "cliff_racer", "goldfish", "flounder", "whale", "peacock", "rat", "ruby_bird" -> ClassicCritters::canSpawn;
                case "gazelle" -> Companion::canSpawnGazelle;
                case "chipmunk", "lizard" -> CannonFodder::canSpawn;
                case "bee", "cloud_shark", "rotator", "skate", "ghost", "ghost_skelly", "fairy", "criminal", "easter_bunny" -> ClassicFoes::canSpawn;
                case "stinky" -> ClassicPets::canSpawn;
                case "ostrich", "cephadrome", "dragon", "leonopteryx" -> ClassicMounts::canSpawn;
                case "the_king" -> TheKing::canSpawn;
                case "the_queen" -> TheQueen::canSpawn;
                default -> Mob::checkMobSpawnRules;
            },
            net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent.Operation.REPLACE));
    }
    /** Mantis.getCanSpawnHere del clásico: altura 50 o más y ninguna otra mantis en 32 bloques. */
    private static boolean canSpawnMantis(EntityType<Creature> type, net.minecraft.world.level.ServerLevelAccessor level,
            EntitySpawnReason reason, net.minecraft.core.BlockPos pos, net.minecraft.util.RandomSource random) {
        if (!Mob.checkMobSpawnRules(type, level, reason, pos, random)) return false;
        if (reason == EntitySpawnReason.SPAWNER) return true;
        return pos.getY() >= 50 && level.getEntitiesOfClass(Mantis.class, new net.minecraft.world.phys.AABB(pos).inflate(32, 16, 32)).isEmpty();
    }
    /** Classic armour (MobStats.defense); the configurable default in orespawn-mobs.toml. */
    static double defaultArmor(String id) {
        return ClassicMobs.armor(id) >= 0 ? ClassicMobs.armor(id) : ClassicFoes.armor(id) >= 0 ? ClassicFoes.armor(id) : switch(id){case "mobzilla", "the_king", "the_queen" -> 21; case "space_mobzilla" -> 24; case "trex" -> 14; case "hercules_beetle" -> 19; case "caterkiller" -> 18; case "jumpy_bug" -> 15; case "scorpion", "kraken", "vortex" -> 10; case "emperor_scorpion" -> 20; case "basilisk" -> 15; case "triffid" -> 12; case "mantis" -> 10; case "mothra", "water_dragon" -> 8; case "brutalfly", "dungeon_beast" -> 6; case "rat" -> 1; case "lizard" -> 5; case "hydrolisc" -> 10; case "rubber_ducky" -> 1; case "stinky" -> 6; case "cephadrome", "leonopteryx" -> 16; case "dragon" -> 14; case "girlfriend", "boyfriend" -> 8; case "spider_robot", "ant_robot" -> 16; default -> 0;};
    }
    private static void attributes(EntityAttributeCreationEvent event) {
        SPECIES.forEach((id,data)->event.put(data.type.get(), Mob.createMobAttributes()
            .add(Attributes.MAX_HEALTH, data.health).add(Attributes.MOVEMENT_SPEED, data.speed)
            .add(Attributes.ARMOR, defaultArmor(id))
            .add(Attributes.FOLLOW_RANGE, switch(id){case "jeffery", "hammerhead" -> 32; case "nightmare" -> 40; case "robo_sniper" -> 40; case "robo_gunner", "robo_warrior", "robo_pounder" -> 24; case "mobzilla", "space_mobzilla" -> 96; case "the_king", "the_queen" -> 128; case "scorpion" -> 8; case "emperor_scorpion" -> 24; case "kraken" -> 46; case "girlfriend", "boyfriend" -> 20; default -> 16;})
            .add(Attributes.TEMPT_RANGE, 10).add(Attributes.FLYING_SPEED, data.speed).add(Attributes.ATTACK_DAMAGE, data.damage).build()));
    }
    private static String speciesKey(EntityType<?> type) {
        return net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(type).getPath();
    }
    public static class Creature extends PathfinderMob {
        public Creature(EntityType<? extends PathfinderMob> type, Level level) { super(type, level);
            // Classic experienceValue (OreSpawn 1.7.10); subclasses with their own value overwrite it.
            MobConfig.apply(this, true);
            xpReward = switch (speciesKey(type)) { case "red_ant", "termite" -> 1; case "crystal_cow", "redcow", "stinkbug", "gold_cow", "enchanted_cow" -> 2; case "gazelle", "hydrolisc" -> 5; case "rubber_ducky" -> 15; case "stinky" -> 35; case "baryonyx", "camarasaurus", "dragonfly", "mosquito", "velocityraptor", "beaver", "cassowary" -> 5; case "cryolophosaurus", "cavefisher", "scorpion" -> 10; case "gammametroid" -> 20; case "kyuubi" -> 30; case "spyro" -> 35; case "alosaurus", "pointysaurus", "nastysaurus" -> 40; case "triffid", "the_prince", "the_princess" -> 50; case "alien", "mantis", "mothra", "brutalfly" -> 100; case "trex", "basilisk" -> 150; case "hercules_beetle", "emperor_scorpion" -> 200; case "the_prince_teen" -> 300; case "large_worm" -> 2050; case "the_prince_adult" -> 3000; default -> 0; };
            if (flies()) {
                moveControl = new net.minecraft.world.entity.ai.control.FlyingMoveControl<>(this, 18, true);
                setNoGravity(true);
            }
        }
        /** Vanilla clamps max_health to 1024; preserve classical effective health for larger creatures. */
        protected float healthScale() {
            double health = MobConfig.health(species()) * getScale();
            return health > getMaxHealth() ? (float)(getMaxHealth() / health) : 1f;
        }
        @Override public boolean hurtServer(net.minecraft.server.level.ServerLevel level, net.minecraft.world.damagesource.DamageSource source, float damage) {
            if (!source.is(net.minecraft.world.damagesource.DamageTypes.GENERIC_KILL)
                    && !source.is(net.minecraft.world.damagesource.DamageTypes.FELL_OUT_OF_WORLD))
                damage *= healthScale();
            return super.hurtServer(level, source, damage);
        }
        @Override public void heal(float amount) {
            super.heal(amount * healthScale());
        }
        @Override protected net.minecraft.sounds.SoundEvent getAmbientSound() {
            String sound = switch (net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(getType()).getPath()) {
                case "mobzilla", "space_mobzilla" -> "entity.mobzilla.living";
                case "the_king", "the_queen" -> "entity.the_king.living";
                case "kraken" -> getRandom().nextInt(5) == 0 ? "entity.kraken.ambient" : null;
                case "basilisk" -> getRandom().nextBoolean() ? "entity.basilisk.ambient" : null;
                case "alosaurus" -> "entity.alosaurus.living";
                case "trex" -> "entity.trex.ambient";
                case "pointysaurus" -> "entity.alosaurus.living";
                case "cryolophosaurus" -> "entity.cryo.living";
                case "gammametroid" -> getRandom().nextInt(5) == 1 ? "entity.gammametroid.living" : null;
                case "caterkiller" -> getRandom().nextInt(3) == 0 ? "entity.classic.caterkiller_living" : null;
                case "triffid" -> "entity.classic.triffid_living";
                case "dragonfly" -> "entity.classic.dragonfly_living";
                case "mosquito" -> "entity.classic.mosquito";
                case "vortex" -> "entity.classic.vortexlive";
                case "spit_bug", "jumpy_bug" -> getRandom().nextInt(4) == 0 ? "entity.classic.clatter" : null;
                case "nastysaurus" -> "entity.alosaurus.living";
                case "alien" -> "entity.alien.living";
                case "bird" -> "entity.birds.birds"+(1+getRandom().nextInt(23));
                default -> null;
            };
            return sound == null ? super.getAmbientSound() : net.minecraft.core.registries.BuiltInRegistries.SOUND_EVENT.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("orespawn", sound));
        }
        @Override protected net.minecraft.sounds.SoundEvent getHurtSound(net.minecraft.world.damagesource.DamageSource cause) {
            String sound = switch (net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(getType()).getPath()) {
                case "the_king", "the_queen" -> "entity.the_king.hurt";
                case "basilisk" -> "entity.basilisk.hurt";
                case "attack_squid" -> "entity.attack_squid.hurt";
                case "water_dragon" -> "entity.water_dragon.hurt";
                case "dungeon_beast" -> "entity.dungeon_beast.hurt";
                case "scorpion" -> "entity.scorpion.hit";
                case "emperor_scorpion" -> "entity.basilisk.hurt";
                case "alosaurus" -> "entity.alosaurus.hurt";
                case "trex" -> "entity.alosaurus.hurt";
                case "baryonyx" -> "entity.duck.hurt";
                case "camarasaurus" -> "entity.cryo.hurt";
                case "pointysaurus" -> "entity.alosaurus.hurt";
                case "cryolophosaurus" -> "entity.cryo.hurt";
                case "gammametroid" -> "entity.duck.hurt";
                case "spyro" -> "entity.duck.hurt";
                case "nastysaurus" -> "entity.alosaurus.hurt";
                case "alien" -> "entity.alien.hurt";
                case "velocityraptor" -> "entity.cryo.hurt";
                case "kyuubi" -> "entity.alosaurus.hurt";
                case "cassowary" -> "entity.duck.hurt";
                case "doom_worm" -> "entity.alosaurus.hurt";
                case "small_worm" -> "entity.misc.little_splat";
                case "medium_worm" -> "entity.misc.big_splat";
                case "caterkiller" -> "entity.classic.caterkiller_hit";
                case "triffid" -> "entity.classic.triffid_hit";
                case "dragonfly" -> "entity.classic.dragonfly_hurt";
                case "hercules_beetle" -> "entity.classic.alo_hurt";
                case "spit_bug", "jumpy_bug" -> "entity.classic.crunch";
                default -> null;
            };
            return sound == null ? super.getHurtSound(cause) : net.minecraft.core.registries.BuiltInRegistries.SOUND_EVENT.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("orespawn", sound));
        }
        @Override protected net.minecraft.sounds.SoundEvent getDeathSound() {
            String sound = switch (net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(getType()).getPath()) {
                case "mobzilla", "space_mobzilla" -> "entity.mobzilla.death";
                case "the_king", "the_queen" -> "entity.trex.death";
                case "basilisk" -> "entity.basilisk.death";
                case "dungeon_beast" -> "entity.dungeon_beast.death";
                case "scorpion" -> "entity.cryo.death";
                case "emperor_scorpion" -> "entity.basilisk.death";
                case "attack_squid" -> "entity.attack_squid.death";
                case "water_dragon" -> "entity.water_dragon.death";
                case "alosaurus", "kraken" -> "entity.alosaurus.death";
                case "trex" -> "entity.trex.death";
                case "baryonyx" -> "entity.duck.hurt";
                case "camarasaurus" -> "entity.cryo.death";
                case "pointysaurus" -> "entity.alosaurus.death";
                case "cryolophosaurus" -> "entity.cryo.death";
                case "cavefisher" -> "entity.alosaurus.death";
                case "gammametroid" -> "entity.alosaurus.death";
                case "doom_worm" -> "entity.alosaurus.death";
                case "stinkbug" -> "entity.stinkbug.fart"+(1+getRandom().nextInt(9));
                case "caterkiller" -> "entity.classic.caterkiller_death";
                case "triffid" -> "entity.classic.triffid_dead";
                case "dragonfly" -> "entity.classic.dragonfly_death";
                case "vortex" -> "entity.classic.vortexlive";
                case "hercules_beetle" -> "entity.classic.hercules_death";
                default -> null;
            };
            return sound == null ? super.getDeathSound() : net.minecraft.core.registries.BuiltInRegistries.SOUND_EVENT.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("orespawn", sound));
        }
        private int fireCooldown;
        @Override public void aiStep() {
            super.aiStep();
            if (!(level() instanceof net.minecraft.server.level.ServerLevel server)) return;
            if (fireCooldown > 0) fireCooldown--;
            var id = species();
            if (!id.equals("mothra") && !id.equals("spyro") && !id.equals("kyuubi") && !id.equals("brutalfly")) return;
            var target = getTarget();
            if (target == null || !target.isAlive() || fireCooldown != 0) return;
            if (distanceToSqr(target) < 16 || distanceToSqr(target) > 1024 || !hasLineOfSight(target)) return;
            var direction = target.getEyePosition().subtract(getEyePosition()).normalize();
            boolean mothra=id.equals("mothra");
            var difficulty=server.getDifficulty();
            if(mothra && difficulty==net.minecraft.world.Difficulty.PEACEFUL)return;
            boolean explosive=mothra && (difficulty==net.minecraft.world.Difficulty.HARD ||
                difficulty==net.minecraft.world.Difficulty.NORMAL && getRandom().nextBoolean());
            var fire = explosive
                ? new net.minecraft.world.entity.projectile.hurtingprojectile.LargeFireball(server,this,direction,1)
                : new net.minecraft.world.entity.projectile.hurtingprojectile.SmallFireball(server,this,direction);
            fire.setPos(getEyePosition().add(direction.scale(mothra || id.equals("brutalfly") ? getBbWidth()/2+.3 : .75)));
            if(!server.addFreshEntity(fire))return;
            if(mothra)heal(1);
            fireCooldown = id.equals("mothra") ? 35 : 55;
        }
        public boolean isResting() {return false;}
        @Override public boolean doHurtTarget(net.minecraft.server.level.ServerLevel level,Entity target){
            if(!super.doHurtTarget(level,target))return false;
            if(!(target instanceof LivingEntity victim))return true;
            if (species().equals("scorpion") || species().equals("emperor_scorpion")) {
                String sound = species().equals("emperor_scorpion") && random.nextInt(3) != 1
                    ? "entity.scorpion.living" : "entity.scorpion.attack";
                playSound(net.minecraft.core.registries.BuiltInRegistries.SOUND_EVENT.getValue(
                    net.minecraft.resources.Identifier.fromNamespaceAndPath("orespawn", sound)), 1, 1);
            }
            double strength=switch(species()){case "alien" -> 1.1;case "trex","alosaurus","nastysaurus" -> 1.2;case "pointysaurus" -> .8;default -> 0;};
            if(species().equals("hercules_beetle")){
                var away=victim.position().subtract(position()).multiply(1,0,1).normalize();
                victim.push(away.x*.45,random.nextFloat()*(victim instanceof Player?2.5:1.25),away.z*.45);
            }
            if(strength>0){
                var away=victim.position().subtract(position()).multiply(1,0,1).normalize();
                victim.push(away.x*strength,victim instanceof Player?.2:.1,away.z*strength);
            }
            if(species().equals("alien") && random.nextInt(5)==0)victim.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.POISON,level.getDifficulty()==net.minecraft.world.Difficulty.EASY?40:30),this);
            return true;
        }
        @Override public void die(net.minecraft.world.damagesource.DamageSource source){
            if(!dead && species().equals("stinkbug") && level() instanceof net.minecraft.server.level.ServerLevel server)
                for(var nearby:server.getEntitiesOfClass(LivingEntity.class,getBoundingBox().inflate(8,5,8),e->e!=this && e.isAlive()))
                    nearby.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.NAUSEA,300),this);
            super.die(source);
        }
        /** Ants released by a nest despawn far from players unless named or kept (persistence is checked first). */
        @Override public boolean removeWhenFarAway(double distance) {
            return AntNest.fromNest(this) ? !hasCustomName() : super.removeWhenFarAway(distance);
        }
        /** Re-apply the configured stats to creatures loaded from disk, keeping their current health. */
        @Override protected void readAdditionalSaveData(net.minecraft.world.level.storage.ValueInput input) {
            super.readAdditionalSaveData(input);
            MobConfig.apply(this, false);
        }
        private String speciesId;
        /** Registry path of the type, looked up once (it was resolved several times per tick). */
        final String species(){
            if (speciesId == null) speciesId = net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(getType()).getPath();
            return speciesId;
        }
        @Override protected void dropCustomDeathLoot(net.minecraft.server.level.ServerLevel level,net.minecraft.world.damagesource.DamageSource source,boolean recent){
            super.dropCustomDeathLoot(level,source,recent);
            String swarm=switch(species()){case "brutalfly" -> "butterfly";case "mothra" -> "moth";default -> null;};
            if(swarm!=null)for(int i=0;i<20;i++){
                var mob=SPECIES.get(swarm).type().get().create(level,EntitySpawnReason.TRIGGERED);
                if(mob!=null){mob.snapTo(getX()+random.nextDouble()-.5,getY()+1,getZ()+random.nextDouble()-.5,random.nextFloat()*360,0);level.addFreshEntity(mob);}
            }
        }
        private boolean flies() {
            String id = species();
            return switch (id) {
                case "nightmare", "terrible_terror", "lurking_terror", "mantis", "bird", "ruby_bird", "butterfly", "firefly", "mosquito", "dragonfly", "moth", "mothra", "brutalfly", "vortex", "spyro", "gammametroid", "the_prince", "the_prince_teen", "the_prince_adult", "the_princess", "the_princess_teen", "the_princess_adult" -> true;
                default -> false;
            };
        }
        /**
         * Big fliers (2+ blocks wide) never pathfind: DirectFlight.Navigation moves them straight with the
         * MoveControl. Big walkers (2.5+ wide) keep pathfinding but with half the node budget.
         */
        @Override protected net.minecraft.world.entity.ai.navigation.PathNavigation createNavigation(Level level) {
            if (flies()) return DirectFlight.bigFlier(this) ? new DirectFlight.Navigation(this, level, true)
                : new net.minecraft.world.entity.ai.navigation.FlyingPathNavigation(this, level);
            var navigation = super.createNavigation(level);
            if (DirectFlight.bigWalker(this)) navigation.setMaxVisitedNodesMultiplier(0.5f);
            return navigation;
        }

        @Override protected void registerGoals() {
            goalSelector.addGoal(0, new FloatGoal(this));
            if(species().equals("termite") || species().equals("beaver"))goalSelector.addGoal(4,new WoodForagingGoal(this));
            switch(species()){
                case "beaver","cassowary","stinkbug" -> goalSelector.addGoal(4,new AvoidEntityGoal<>(this,Player.class,species().equals("stinkbug")?4:8,1,1.4));
            }
            switch(species()){
                case "baryonyx","beaver","cassowary","camarasaurus","spyro","gazelle" -> goalSelector.addGoal(3,new AvoidEntityGoal<>(this,net.minecraft.world.entity.monster.Monster.class,8,1,1.4));
            }
            switch(species()){
                case "baryonyx","beaver","cassowary","termite","stinkbug","cryolophosaurus","velocityraptor","spyro","camarasaurus","kyuubi","gazelle" -> goalSelector.addGoal(3,new PanicGoal(this,1.4));
            }
            if (getType().getCategory() == MobCategory.MONSTER) {
                targetSelector.addGoal(1, new HurtByTargetGoal(this));
                targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
                goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.1, false));
            }
            targetSelector.addGoal(3, new HurtByTargetGoal(this));
            if (flies() && DirectFlight.bigFlier(this)) goalSelector.addGoal(5, DirectFlight.Wander.flying(this, 1.0, 10, 2, 9));
            else if (flies()) goalSelector.addGoal(5, new WaterAvoidingRandomFlyingGoal(this, 1.0));
            else {
                var stroll = new WaterAvoidingRandomStrollGoal(this, 1.0);
                if (DirectFlight.bigWalker(this)) stroll.setInterval(240);
                goalSelector.addGoal(5, stroll);
            }
            goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 8));
            goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        }
    }
}



