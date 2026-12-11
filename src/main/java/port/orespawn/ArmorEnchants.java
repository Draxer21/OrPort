package port.orespawn;

import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;

/**
 * Built-in enchantments of the classic armour sets (ArmorStats e_* values of 1.7.10). Protection kinds and unbreaking
 * go on every piece, respiration and aqua affinity on the helmet, feather falling on the boots. Crafting recipes and
 * loot tables carry the same values as data; this class enchants the copies shown in the creative tab.
 */
final class ArmorEnchants {
    private ArmorEnchants() {}

    private static final Map<String, Map<String, Integer>> ALL = new LinkedHashMap<>();
    private static final Map<String, Map<String, Integer>> HEAD = new LinkedHashMap<>();
    private static final Map<String, Map<String, Integer>> FEET = new LinkedHashMap<>();
    static {
        ALL.put("moth", Map.of("protection", 3, "fire_protection", 3, "blast_protection", 3));
        ALL.put("ultimate", Map.of("protection", 5, "fire_protection", 5, "blast_protection", 5, "projectile_protection", 5, "unbreaking", 5));
        ALL.put("cosmic", Map.of("protection", 10, "fire_protection", 10, "blast_protection", 10, "projectile_protection", 10, "unbreaking", 5));
        ALL.put("mobzilla", Map.of("protection", 10, "fire_protection", 10, "blast_protection", 10, "projectile_protection", 10, "unbreaking", 5));
        ALL.put("royal", Map.of("protection", 10, "fire_protection", 10, "blast_protection", 10, "projectile_protection", 10, "unbreaking", 5));
        ALL.put("experience", Map.of("protection", 2, "blast_protection", 1));
        ALL.put("lava_eel", Map.of("protection", 3, "fire_protection", 2, "blast_protection", 10));
        ALL.put("lapis", Map.of("protection", 1, "projectile_protection", 1));
        ALL.put("peacock_feather", Map.of());
        HEAD.put("lava_eel", Map.of("respiration", 1, "aqua_affinity", 2));
        HEAD.put("lapis", Map.of("respiration", 1, "aqua_affinity", 1));
        FEET.put("experience", Map.of("feather_falling", 1));
        FEET.put("lava_eel", Map.of("feather_falling", 2));
        FEET.put("peacock_feather", Map.of("feather_falling", 10));
        HEAD.put("ultimate", Map.of("respiration", 3, "aqua_affinity", 1));
        HEAD.put("royal", Map.of("respiration", 1, "aqua_affinity", 1));
        FEET.put("moth", Map.of("feather_falling", 5));
        FEET.put("ultimate", Map.of("feather_falling", 3));
        FEET.put("mobzilla", Map.of("feather_falling", 10));
        FEET.put("cosmic", Map.of("feather_falling", 10));
        FEET.put("royal", Map.of("feather_falling", 10));
    }

    /** The stack, enchanted if it is a piece of one of those sets. */
    static ItemStack apply(ItemStack stack, HolderLookup.Provider registries) {
        String id = BuiltInRegistries.ITEM.getKey(stack.getItem()).getPath();
        int cut = id.lastIndexOf('_');
        if (cut < 0) return stack;
        String set = id.substring(0, cut), piece = id.substring(cut + 1);
        var all = ALL.get(set);
        if (all == null || !(piece.equals("helmet") || piece.equals("chestplate") || piece.equals("leggings") || piece.equals("boots"))) return stack;
        Map<String, Integer> levels = new LinkedHashMap<>(all);
        if (piece.equals("helmet")) levels.putAll(HEAD.getOrDefault(set, Map.of()));
        if (piece.equals("boots")) levels.putAll(FEET.getOrDefault(set, Map.of()));
        var lookup = registries.lookupOrThrow(Registries.ENCHANTMENT);
        EnchantmentHelper.updateEnchantments(stack, enchantments -> levels.forEach((name, level) ->
            lookup.get(ResourceKey.create(Registries.ENCHANTMENT, Identifier.withDefaultNamespace(name)))
                .ifPresent(holder -> enchantments.set(holder, level))));
        return stack;
    }
}
