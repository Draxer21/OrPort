package port.orespawn;

import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.ModConfigSpec;

/**
 * config/orespawn-mobs.toml: health, armour and attack of every OreSpawn creature, defaulting to the
 * classic MobStats. Health above Minecraft's 1024 cap keeps working: damage is scaled so the creature
 * still takes as many hits as the configured value. Changes apply to new creatures at once and to
 * existing ones the next time their chunk loads.
 */
final class MobConfig {
    private MobConfig() {}

    private record Stats(ModConfigSpec.DoubleValue health, ModConfigSpec.DoubleValue armor, ModConfigSpec.DoubleValue attack) {}
    private static final Map<String, Stats> STATS = new LinkedHashMap<>();
    private static final Map<String, double[]> DEFAULTS = new LinkedHashMap<>();
    private static ModConfigSpec spec;
    private static ModConfigSpec.BooleanValue broMode;

    /** Builds the spec once every species is known (end of Creatures.register). */
    static void build() {
        var builder = new ModConfigSpec.Builder();
        builder.push("tweaks");
        broMode = builder.comment("Classic BoyfriendBroMode: boyfriends talk half as much, say \"bro\" when happy and die silently.")
            .define("boyfriendBroMode", false);
        builder.pop();
        builder.comment("Stats of each OreSpawn creature. Defaults are the OreSpawn 1.7.10 values.",
            "health: maximum health (values above 1024 are emulated by scaling the damage taken).",
            "armor: armour points (Minecraft caps armour at 30). attack: melee damage.").push("creatures");
        Creatures.SPECIES.forEach((id, data) -> {
            double armor = Creatures.defaultArmor(id);
            DEFAULTS.put(id, new double[]{data.health(), armor, data.damage()});
            builder.push(id);
            STATS.put(id, new Stats(
                builder.defineInRange("health", data.health(), 1, 1_000_000),
                builder.defineInRange("armor", armor, 0, 30),
                builder.defineInRange("attack", data.damage(), 0, 2048)));
            builder.pop();
        });
        builder.pop();
        spec = builder.build();
    }

    static void register(ModContainer container) {
        container.registerConfig(ModConfig.Type.COMMON, spec, "orespawn-mobs.toml");
    }

    private static double value(String id, int index) {
        var stats = STATS.get(id);
        double fallback = DEFAULTS.containsKey(id) ? DEFAULTS.get(id)[index] : 0;
        if (stats == null || spec == null || !spec.isLoaded()) return fallback;
        try {
            return (index == 0 ? stats.health() : index == 1 ? stats.armor() : stats.attack()).get();
        } catch (IllegalStateException notLoaded) {
            return fallback;
        }
    }
    static boolean broMode() {
        if (broMode == null || spec == null || !spec.isLoaded()) return false;
        try { return broMode.get(); } catch (IllegalStateException notLoaded) { return false; }
    }
    static double health(String id) { return value(id, 0); }
    static double armor(String id) { return value(id, 1); }
    static double attack(String id) { return value(id, 2); }

    /**
     * Applies the configured stats. Nightmare and Crab keep their classic size scaling
     * (health and attack times the scale, two armour points per scale step).
     * @param fresh true for a newly created creature, which starts at full health
     */
    static void apply(Creatures.Creature creature, boolean fresh) {
        String id = creature.species();
        if (!STATS.containsKey(id)) return;
        double scale = creature.getScale();
        boolean scaled = id.equals("nightmare") || id.equals("crab");
        set(creature, Attributes.MAX_HEALTH, Math.min(1024, health(id) * scale));
        set(creature, Attributes.ARMOR, Math.min(30, armor(id) + (scaled ? 2 * (scale - 1) : 0)));
        set(creature, Attributes.ATTACK_DAMAGE, attack(id) * scale);
        if (fresh) creature.setHealth(creature.getMaxHealth());
        else if (creature.getHealth() > creature.getMaxHealth()) creature.setHealth(creature.getMaxHealth());
    }

    private static void set(Creatures.Creature creature, Holder<Attribute> attribute, double value) {
        var instance = creature.getAttribute(attribute);
        if (instance != null && instance.getBaseValue() != value) instance.setBaseValue(value);
    }
}
