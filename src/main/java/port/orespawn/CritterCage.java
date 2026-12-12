package port.orespawn;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.context.UseOnContext;
import net.neoforged.neoforge.registries.DeferredItem;

/**
 * Critter cages, as in 1.7.10: right click throws the cage. An empty cage that hits a creature may shut it inside
 * and drops as the filled cage; a filled cage is opened on a block (or thrown) and releases the creature.
 */
public final class CritterCage extends Item {
    static final Map<String, DeferredItem<CritterCage>> CAGES = new HashMap<>();
    static DeferredItem<CritterCage> empty;
    final String species;

    /**
     * Chance that a thrown empty cage keeps what it hits (EntityCage.onImpact of 1.7.10): every hit first has an
     * 8 in 10 chance, then the strong creatures get a second roll (e.g. Mothra 6/10, Kraken 5/100). Keyed by cage id.
     */
    static final Map<String, Float> CAPTURE_CHANCE = new HashMap<>();
    static final float BASE_CHANCE = 0.8f;
    /** Cage id -> classic texture name in textures/item, for cages added after the first batch. */
    static final Map<String, String> TEXTURE = new LinkedHashMap<>();

    private CritterCage(Properties properties, String species) { super(properties); this.species = species; }

    static void register() {
        add("empty_cage", null);
        // First batch (ids kept for existing worlds)
        add("alosaurus_cage", "orespawn:alosaurus", .6f);
        add("trex_cage", "orespawn:trex", .6f);
        add("cow_cage", "minecraft:cow", 1);
        add("creeper_cage", "minecraft:creeper", 1);
        add("ghast_cage", "minecraft:ghast", .8f);
        add("horse_cage", "minecraft:horse", 1);
        add("pig_cage", "minecraft:pig", 1);
        add("zombie_cage", "minecraft:zombie", 1);
        add("gammametroid_cage", "orespawn:gammametroid", 1);
        add("spyro_cage", "orespawn:spyro", 1);
        add("dragonfly_cage", "orespawn:dragonfly", 1);
        add("firefly_cage", "orespawn:firefly", 1);
        add("nastysaurus_cage", "orespawn:nastysaurus", .3f);
        add("alien_cage", "orespawn:alien", .5f);
        add("velocityraptor_cage", "orespawn:velocityraptor", 1);
        add("smallworm_cage", "orespawn:small_worm", 1);
        add("mediumworm_cage", "orespawn:medium_worm", 1);
        add("largeworm_cage", "orespawn:large_worm", .5f);
        add("kyuubi_cage", "orespawn:kyuubi", .7f);
        add("scorpion_cage", "orespawn:scorpion", 1);
        add("emperor_scorpion_cage", "orespawn:emperor_scorpion", .3f);
        add("mantis_cage", "orespawn:mantis", .7f);
        add("mothra_cage", "orespawn:mothra", .6f);
        add("brutalfly_cage", "orespawn:brutalfly", .5f);
        add("beaver_cage", "orespawn:beaver", 1);
        add("kraken_cage", "orespawn:kraken", .05f);
        add("attack_squid_cage", "orespawn:attack_squid", 1);
        add("dungeon_beast_cage", "orespawn:dungeon_beast", 1);
        add("crystal_cow_cage", "orespawn:crystal_cow", 1);
        add("redcow_cage", "orespawn:redcow", 1);
        add("stinkbug_cage", "orespawn:stinkbug", 1);
        add("cassowary_cage", "orespawn:cassowary", 1);
        // OreSpawn creatures from the classic list that are ported now
        add("crab_cage", "orespawn:crab", 1, "cagecrab");
        add("cryolophosaurus_cage", "orespawn:cryolophosaurus", 1, "cagecryolophosaurus");
        add("camarasaurus_cage", "orespawn:camarasaurus", 1, "cagecamarasaurus");
        add("baryonyx_cage", "orespawn:baryonyx", 1, "cagebaryonyx");
        add("pointysaurus_cage", "orespawn:pointysaurus", .8f, "cagepointysaurus");
        add("basilisk_cage", "orespawn:basilisk", .4f, "cagebasilisc");
        add("cavefisher_cage", "orespawn:cavefisher", 1, "cagecavefisher");
        add("spit_bug_cage", "orespawn:spit_bug", .7f, "cagespit");
        add("hercules_beetle_cage", "orespawn:hercules_beetle", .5f, "cagehercules");
        add("caterkiller_cage", "orespawn:caterkiller", .3f, "cagecaterkiller");
        add("triffid_cage", "orespawn:triffid", .4f, "cagetriffid");
        add("vortex_cage", "orespawn:vortex", .7f, "cagevortex");
        add("leaf_monster_cage", "orespawn:leaf_monster", 1, "cageleafmonster");
        add("crystal_urchin_cage", "orespawn:crystal_urchin", 1, "cageurchin");
        add("irukandji_cage", "orespawn:irukandji", 1, "cageirukandji");
        add("creeping_horror_cage", "orespawn:creeping_horror", 1, "cagecreepinghorror");
        add("terrible_terror_cage", "orespawn:terrible_terror", 1, "cageterribleterror");
        add("lurking_terror_cage", "orespawn:lurking_terror", 1, "cagelurkingterror");
        add("ender_knight_cage", "orespawn:ender_knight", .7f, "cageenderknight");
        add("ender_reaper_cage", "orespawn:ender_reaper", .8f, "cageenderreaper");
        add("molenoid_cage", "orespawn:molenoid", .5f, "cagemolenoid");
        add("sea_monster_cage", "orespawn:sea_monster", .7f, "cageseamonster");
        add("sea_viper_cage", "orespawn:sea_viper", .6f, "cageseaviper");
        add("hammerhead_cage", "orespawn:hammerhead", .3f, "cagehammerhead");
        add("water_dragon_cage", "orespawn:water_dragon", .4f, "cagewaterdragon");
        add("spider_driver_cage", "orespawn:spider_driver", 1f, "cagespiderdriver");
        add("girlfriend_cage", "orespawn:girlfriend", 1f, "cagegirlfriend");
        add("boyfriend_cage", "orespawn:boyfriend", 1f, "cageboyfriend");
        add("ostrich_cage", "orespawn:ostrich", 1f, "cageostrich");
        add("cephadrome_cage", "orespawn:cephadrome", 1f, "cagecephadrome");
        add("dragon_cage", "orespawn:dragon", 1f, "cagedragon");
        add("leonopteryx_cage", "orespawn:leonopteryx", 1f, "cageleon");
        add("hydrolisc_cage", "orespawn:hydrolisc", 1f, "cagehydrolisc");
        add("rubber_ducky_cage", "orespawn:rubber_ducky", 1f, "cagerubberducky");
        add("stinky_cage", "orespawn:stinky", 1f, "cagestinky");
        add("bee_cage", "orespawn:bee", 0.7f, "cagebee");
        add("cloud_shark_cage", "orespawn:cloud_shark", 1f, "cagecloudshark");
        add("rotator_cage", "orespawn:rotator", 1f, "cagerotator");
        add("skate_cage", "orespawn:skate", 1f, "cageskate");
        add("fairy_cage", "orespawn:fairy", 1f, "cagefairy");
        add("criminal_cage", "orespawn:criminal", 1f, "cagecriminal");
        add("easter_bunny_cage", "orespawn:easter_bunny", 1f, "cageeasterbunny");
        add("chipmunk_cage", "orespawn:chipmunk", 1f, "cagechipmunk");
        add("lizard_cage", "orespawn:lizard", 0.8f, "cagelizard");
        add("cricket_cage", "orespawn:cricket", 1f, "cagecricket");
        add("frog_cage", "orespawn:frog", 1f, "cagefrog");
        add("cliff_racer_cage", "orespawn:cliff_racer", 1f, "cagecliffracer");
        add("goldfish_cage", "orespawn:goldfish", 1f, "cagegoldfish");
        add("flounder_cage", "orespawn:flounder", 1f, "cageflounder");
        add("whale_cage", "orespawn:whale", 0.8f, "cagewhale");
        add("peacock_cage", "orespawn:peacock", 1f, "cagepeacock");
        add("rat_cage", "orespawn:rat", 1f, "cagerat");
        add("gold_cow_cage", "orespawn:gold_cow", 1f, "cagegoldcow");
        add("enchanted_cow_cage", "orespawn:enchanted_cow", 1f, "cageenchantedcow");
        add("gazelle_cage", "orespawn:gazelle", 1f, "cagegazelle");
        // Vanilla creatures of the classic list (the Ender Dragon is left out: caging it would break the End fight)
        add("spider_cage", "minecraft:spider", 1, "cagespider");
        add("cave_spider_cage", "minecraft:cave_spider", 1, "cagecavespider");
        add("bat_cage", "minecraft:bat", 1, "cagebat");
        add("squid_cage", "minecraft:squid", 1, "cagesquid");
        add("chicken_cage", "minecraft:chicken", 1, "cagechicken");
        add("sheep_cage", "minecraft:sheep", 1, "cagesheep");
        add("mooshroom_cage", "minecraft:mooshroom", 1, "cagemooshroom");
        add("wolf_cage", "minecraft:wolf", 1, "cagewolf");
        add("ocelot_cage", "minecraft:ocelot", 1, "cageocelot");
        add("villager_cage", "minecraft:villager", 1, "cagevillager");
        add("skeleton_cage", "minecraft:skeleton", 1, "cageskeleton");
        add("wither_skeleton_cage", "minecraft:wither_skeleton", 1, "cagewitherskeleton");
        add("zombified_piglin_cage", "minecraft:zombified_piglin", 1, "cagezombiepigman");
        add("slime_cage", "minecraft:slime", 1, "cageslime");
        add("magma_cube_cage", "minecraft:magma_cube", 1, "cagemagmacube");
        add("silverfish_cage", "minecraft:silverfish", 1, "cagesilverfish");
        add("witch_cage", "minecraft:witch", 1, "cagewitch");
        add("blaze_cage", "minecraft:blaze", 1, "cageblaze");
        add("enderman_cage", "minecraft:enderman", .8f, "cageenderman");
        add("snow_golem_cage", "minecraft:snow_golem", 1, "cagesnowgolem");
        add("iron_golem_cage", "minecraft:iron_golem", 1, "cageirongolem");
        add("wither_cage", "minecraft:wither", .8f, "cagewitherboss");
        // Missing classic cages (0.24.0): bird, Jumpy Bug (fails 6 in 10) and Nightmare (fails 7 in 10).
        add("bird_cage", "orespawn:bird", 1f, "cagecockateil");
        add("jumpy_bug_cage", "orespawn:jumpy_bug", .4f, "cagetrooper");
        add("nightmare_cage", "orespawn:nightmare", .3f, "cagenightmare");
        // Caged Ender Dragon (CritterCage 184): a hit on the dragon or any of its parts keeps it half the time.
        add("ender_dragon_cage", "minecraft:ender_dragon", .5f, "cageenderdragon");
    }
    private static void add(String id, String species, float second, String texture) {
        add(id, species, second);
        TEXTURE.put(id, texture);
    }
    private static void add(String id, String species, float second) {
        add(id, species);
        CAPTURE_CHANCE.put(id, BASE_CHANCE * second);
    }
    private static void add(String id, String species) {
        var item = OreSpawn.ITEMS.registerItem(id, p -> new CritterCage(p.stacksTo(species == null ? 64 : 1), species));
        if (species == null) empty = item;
        else CAGES.put(species, item);
    }

    /** Right click (in the air or on a creature) throws the cage, like the classic one. */
    @Override public InteractionResult use(net.minecraft.world.level.Level level, Player player, InteractionHand hand) {
        if (level instanceof ServerLevel server) {
            var stack = player.getItemInHand(hand);
            var shot = new CageProjectile(player, server, stack.copyWithCount(1));
            shot.shootFromRotation(player, player.getXRot(), player.getYRot(), 0, 1.5f, 1);
            if (!server.addFreshEntity(shot)) return InteractionResult.FAIL;
            server.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.ARROW_SHOOT, SoundSource.PLAYERS,
                0.5f, 0.4f / (server.getRandom().nextFloat() * 0.4f + 0.8f));
            stack.consume(1, player);
        }
        return InteractionResult.SUCCESS;
    }

    /** A filled cage used on a block lets the creature out there and leaves an empty cage. */
    @Override public InteractionResult useOn(UseOnContext context) {
        var player = context.getPlayer();
        if (player == null) return InteractionResult.PASS;
        if (species == null) return use(context.getLevel(), player, context.getHand());
        if (context.getLevel() instanceof ServerLevel server) {
            var type = BuiltInRegistries.ENTITY_TYPE.getValue(Identifier.parse(species));
            var pos = context.getClickedPos().relative(context.getClickedFace());
            if (type == null || !player.mayUseItemAt(pos, context.getClickedFace(), context.getItemInHand())) return InteractionResult.FAIL;
            var mob = type.spawn(server, context.getItemInHand(), player, pos, EntitySpawnReason.BUCKET, true, false);
            if (mob == null) return InteractionResult.FAIL;
            if (mob instanceof Companion pet) pet.unpack(context.getItemInHand());
            if (mob instanceof WaterDragon dragon) dragon.unpack(context.getItemInHand());
            if (mob instanceof Mob living) living.setPersistenceRequired();
            puff(server, mob.getX(), mob.getY() + 0.5, mob.getZ());
            player.setItemInHand(context.getHand(), ItemUtils.createFilledResult(context.getItemInHand(), player, new ItemStack(empty.get())));
        }
        return InteractionResult.SUCCESS;
    }

    /** Classic cage effect: smoke, explosion puffs, red dust and a high-pitched explosion sound. Server side. */
    static void puff(ServerLevel level, double x, double y, double z) {
        level.sendParticles(ParticleTypes.SMOKE, x, y, z, 4, .25, .25, .25, 0);
        level.sendParticles(ParticleTypes.POOF, x, y, z, 4, .25, .25, .25, 0);
        level.sendParticles(new DustParticleOptions(0xFF0000, 1), x, y, z, 4, .25, .25, .25, 0);
        level.playSound(null, x, y, z, SoundEvents.GENERIC_EXPLODE.value(), SoundSource.NEUTRAL, 1, 1.5f);
    }
}
