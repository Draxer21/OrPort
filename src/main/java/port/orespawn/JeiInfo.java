package port.orespawn;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/**
 * JEI information pages for OrPort things that no crafting recipe explains: fossils, cages, ant nests and the
 * creatures that travel between dimensions, the random dungeon and the Ultimate tools. Loaded only when JEI is installed.
 */
@JeiPlugin
public final class JeiInfo implements IModPlugin {
    /** Real ores that also end in _ore; every other orespawn:*_ore item is a fossil. */
    private static final Set<String> ORES = Set.of("uranium_ore", "titanium_ore", "amethyst_ore", "ruby_ore", "tigerseye_ore",
        "crystal_coal_ore", "salt_ore", "pink_tourmaline_ore");

    @Override public Identifier getPluginUid() { return Identifier.fromNamespaceAndPath("orespawn", "info"); }

    private static List<ItemStack> all(java.util.function.Predicate<String> path) {
        var list = new ArrayList<ItemStack>();
        for (Item item : BuiltInRegistries.ITEM) {
            var id = BuiltInRegistries.ITEM.getKey(item);
            if (id.getNamespace().equals("orespawn") && path.test(id.getPath())) list.add(new ItemStack(item));
        }
        return list;
    }
    private static List<ItemStack> items(String... paths) {
        var list = new ArrayList<ItemStack>();
        for (String path : paths) {
            var item = BuiltInRegistries.ITEM.getValue(Identifier.fromNamespaceAndPath("orespawn", path));
            if (item != Items.AIR) list.add(new ItemStack(item));
        }
        return list;
    }
    private static void info(IRecipeRegistration registration, List<ItemStack> stacks, String key) {
        if (!stacks.isEmpty()) registration.addItemStackInfo(stacks, Component.translatable("jei.orespawn." + key));
    }

    @Override public void registerRecipes(IRecipeRegistration registration) {
        info(registration, all(p -> p.endsWith("_ore") && !p.startsWith("deepslate_") && !ORES.contains(p)), "fossil");
        info(registration, all(p -> p.endsWith("_cage") && !p.equals("ender_dragon_cage") && !p.equals("empty_cage")), "cage");
        info(registration, items("empty_cage"), "empty_cage");
        info(registration, items("ender_dragon_cage"), "ender_dragon_cage");
        info(registration, items("red_ant_block", "red_ant_egg"), "travel_mining");
        info(registration, items("ant_block", "ant_egg"), "travel_utopia");
        info(registration, items("rainbow_ant_block", "rainbow_ant_egg"), "travel_villages");
        info(registration, items("unstable_ant_block", "unstable_ant_egg"), "travel_danger");
        info(registration, items("termite_nest", "crystal_termite_nest", "termite_egg"), "travel_crystal");
        info(registration, items("butterfly_plant", "butterfly_egg"), "travel_chaos");
        info(registration, items("random_dungeon"), "random_dungeon");
        info(registration, items("ultimate_hammer", "ultimate_shovel", "emerald_hammer", "amethyst_hammer", "ruby_hammer", "tigerseye_hammer", "crystal_wood_hammer", "kyanite_hammer", "pink_tourmaline_hammer"), "ultimate_area");
        info(registration, items("crystal_wood_scythe", "kyanite_scythe", "emerald_scythe", "pink_tourmaline_scythe", "tigerseye_scythe", "amethyst_scythe", "ruby_scythe", "ultimate_scythe"), "scythe");
        info(registration, items("big_bertha", "slice", "royal", "attitude_adjuster", "supreme_bow"), "armor_piercing");
        info(registration, all(p -> (p.startsWith("royal_") || p.startsWith("queen_")) && (p.endsWith("_helmet") || p.endsWith("_chestplate") || p.endsWith("_leggings") || p.endsWith("_boots"))), "royal_armor");
        info(registration, items("ultimate_axe"), "ultimate_axe");
        info(registration, items("ultimate_hoe"), "ultimate_hoe");
    }
}
