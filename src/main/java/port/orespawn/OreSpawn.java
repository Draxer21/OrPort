package port.orespawn;

import java.util.Map;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.*;
import net.minecraft.world.item.equipment.*;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

@Mod("orespawn")
public final class OreSpawn {
    static final DeferredRegister.Items ITEMS = DeferredRegister.createItems("orespawn");
    static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks("orespawn");

    public OreSpawn(IEventBus bus, net.neoforged.fml.ModContainer container) {
        ArmorLimits.raise();
        for (String id : new String[]{"uranium_nugget", "titanium_nugget", "raw_uranium", "raw_titanium", "uranium_ingot", "titanium_ingot", "trextooth", "worm_tooth", "worm_food", "moth_scale", "amethyst","ruby","tigerseye"}) ITEMS.registerSimpleItem(id);
        for (String id : new String[]{"uranium_ore", "uranium_block", "titanium_ore", "titanium_block", "amethyst_ore", "amethyst_block","ruby_ore","ruby_block","tigerseye_ore","tigerseye_block"}) {
            ITEMS.registerSimpleBlockItem(BLOCKS.registerSimpleBlock(id,
                p -> p.strength(5, 5).requiresCorrectToolForDrops().lightLevel(s -> 3)));
        }
        // Deepslate variants: the modern underground below y=0 is deepslate, where the classic depths now fall.
        for (String id : new String[]{"deepslate_uranium_ore", "deepslate_titanium_ore", "deepslate_amethyst_ore", "deepslate_ruby_ore", "deepslate_tigerseye_ore"}) {
            ITEMS.registerSimpleBlockItem(BLOCKS.registerSimpleBlock(id,
                p -> p.strength(6.5f, 5).requiresCorrectToolForDrops().lightLevel(s -> 3).sound(net.minecraft.world.level.block.SoundType.DEEPSLATE)));
        }
        for (String id : new String[]{"alosaurus_ore", "baryonyx_ore", "camarasaurus_ore", "cryolophosaurus_ore", "pointysaurus_ore", "trex_ore", "cow_ore", "creeper_ore", "ghast_ore", "horse_ore", "pig_ore", "zombie_ore", "bird_ore", "alien_ore", "cavefisher_ore", "nastysaurus_ore", "velocityraptor_ore", "gammametroid_ore", "spyro_ore", "dragonfly_ore", "smallworm_ore", "mediumworm_ore", "largeworm_ore", "doomworm_ore", "scorpion_ore", "emperor_scorpion_ore", "basilisk_ore", "mantis_ore", "beaver_ore", "brutalfly_ore", "kyuubi_ore", "mothra_ore", "cassowary_ore", "redcow_ore", "crystal_cow_ore", "dungeon_beast_ore", "kraken_ore", "attack_squid_ore", "water_dragon_ore", "spider_driver_ore", "girlfriend_ore", "boyfriend_ore", "ostrich_ore", "cephadrome_ore", "dragon_ore", "leonopteryx_ore", "hydrolisc_ore", "rubber_ducky_ore", "stinky_ore", "bee_ore", "cloud_shark_ore", "rotator_ore", "skate_ore", "fairy_ore", "criminal_ore", "easter_bunny_ore", "chipmunk_ore", "lizard_ore", "cricket_ore", "frog_ore", "tshirt_ore", "cliff_racer_ore", "goldfish_ore", "flounder_ore", "whale_ore", "peacock_ore", "rat_ore", "gold_cow_ore", "enchanted_cow_ore", "gazelle_ore", "stinkbug_ore", "mobzilla_ore", "the_king_ore", "the_king_part_ore", "the_queen_ore", "the_queen_part_ore", "spider_ore", "bat_ore", "squid_ore", "chicken_ore", "skeleton_ore", "slime_ore", "zombified_piglin_ore", "enderman_ore", "cave_spider_ore", "silverfish_ore", "magma_cube_ore", "witch_ore", "sheep_ore", "wolf_ore", "mooshroom_ore", "ocelot_ore", "blaze_ore", "wither_skeleton_ore", "ender_dragon_ore", "snow_golem_ore", "iron_golem_ore", "wither_ore", "villager_ore", "jumpy_bug_ore", "spit_bug_ore", "creeping_horror_ore", "terrible_terror_ore", "triffid_ore", "nightmare_ore", "lurking_terror_ore", "ender_knight_ore", "ender_reaper_ore", "mobzilla_part_ore", "leaf_monster_ore", "crystal_urchin_ore", "vortex_ore", "irukandji_ore", "hercules_beetle_ore", "crab_ore", "caterkiller_ore", "molenoid_ore", "sea_monster_ore", "sea_viper_ore", "hammerhead_ore"}) {
            ITEMS.registerSimpleBlockItem(BLOCKS.registerSimpleBlock(id, p -> p.strength(0.5f, 1)));
        }
        for (String part : new String[]{"big_bertha_blade","big_bertha_guard","big_bertha_handle"}) ITEMS.registerSimpleItem(part);
        GiantWeapons.register();
        RoyalDrama.register();
        // Crystal Apple (ItemSunFish 5, 0.85): regeneration and strength for 3000 ticks.
        ITEMS.registerItem("crystal_apple", p -> new ClassicFood.EffectFood(p, () -> java.util.List.of(
                new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.REGENERATION, 3000, 0),
                new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.STRENGTH, 3000, 0))),
            p -> p.food(new net.minecraft.world.food.FoodProperties.Builder().nutrition(5).saturationModifier(0.85f).alwaysEdible().build()));
        ITEMS.registerSimpleItem("popcorn", p -> p.food(new net.minecraft.world.food.FoodProperties.Builder().nutrition(4).saturationModifier(0.4f).build()));
        ITEMS.registerItem("ultimate_bow",BowItem::new,p->p.durability(3000).enchantable(25));
        ITEMS.registerItem("supreme_bow", SupremeBow::new, p -> p.durability(5000).enchantable(25));
        ITEMS.registerSimpleItem("emperor_scorpion_scale");
        ITEMS.registerSimpleItem("kraken_tooth");
        ITEMS.registerItem("vortex_eye", RoyalLore.ItemWithLore::new);
        ITEMS.registerItem("caterkiller_jaw", RoyalLore.ItemWithLore::new);
        ITEMS.registerItem("jumpy_bug_scale", RoyalLore.ItemWithLore::new);
        ITEMS.registerSimpleItem("dead_stinkbug");
        KrakenRepellent.register();
        ITEMS.registerSimpleItem("pink_tourmaline");
        ITEMS.registerSimpleItem("basilisk_scale");
        ITEMS.registerSimpleItem("mobzilla_scale");
        ITEMS.registerSimpleBlockItem(BLOCKS.registerSimpleBlock("mobzilla_scale_block", p -> p.strength(25, 1200).requiresCorrectToolForDrops()));
        armor("mobzilla", 1000, 150, 7, 13, 11, 7, 4, 0.2f);
        ITEMS.registerSimpleItem("cosmic_scale");
        armor("cosmic", 1500, 175, 7, 14, 12, 7, 4.5f, 0.2f);
        ITEMS.registerItem("royal_chronicle",RoyalChronicle::new,p -> p.stacksTo(1));
        armor("royal", 2000, 200, 8, 14, 12, 8, 5, 0.25f);
        ITEMS.registerItem("queen_scale",RoyalLore.ItemWithLore::new);
        armor("queen", 1500, 150, 9, 16, 14, 9, 5, 0.25f);
        ITEMS.registerSimpleBlockItem(BLOCKS.registerBlock("king_spawner", KingSpawner::new, p -> p.strength(0.5f).noOcclusion().noCollision()));
        ITEMS.registerSimpleBlockItem(BLOCKS.registerBlock("random_teleporter", RandomTeleporter::new, p -> p.strength(50f, 1200f).requiresCorrectToolForDrops()));
        ITEMS.registerSimpleBlockItem(BLOCKS.registerBlock("queen_spawner", QueenSpawner::new, p -> p.strength(0.5f).noOcclusion().noCollision()));
        ITEMS.registerSimpleItem("green_goo");
        ITEMS.registerItem("big_hammer",BigHammer::new);
        ITEMS.registerItem("mantis_claw", MantisClaw::new);
        // Classic WeaponStats (harvest, uses, efficiency, damage, enchantability) of OreSpawn 1.7.10. Harvest level
        // 3 is diamond; 4-5 went past diamond, which today is the netherite tier.
        tools("emerald", ToolMaterial.DIAMOND, 1300, 10, 6, 75);
        tools("amethyst", ToolMaterial.NETHERITE, 2000, 11, 11, 70);
        tools("ultimate", ToolMaterial.NETHERITE, 3000, 15, 36, 100);
        tools("ruby", ToolMaterial.NETHERITE, 1500, 11, 16, 85);
        tools("tigerseye", ToolMaterial.NETHERITE, 1600, 12, 8, 75);
        tools("crystal_wood", ToolMaterial.IRON, 300, 3, 2, 15);
        tools("kyanite", ToolMaterial.DIAMOND, 800, 6, 5, 45);
        tools("pink_tourmaline", ToolMaterial.NETHERITE, 1100, 10, 7, 65);
        // Classic ArmorStats (durability factor, helmet, chestplate, leggings, boots, enchantability) plus modern
        // toughness and knockback resistance by rank (netherite is 3 / 0.1).
        armor("ruby", 90, 40, 4, 9, 8, 4, 3, 0.05f);
        armor("tigerseye", 80, 55, 4, 8, 7, 4, 2.5f, 0);
        armor("ultimate", 200, 100, 6, 12, 10, 6, 4, 0.15f);
        armor("emerald", 60, 40, 3, 8, 6, 3, 2, 0);
        armor("moth", 50, 50, 2, 7, 5, 2, 1, 0);
        armor("amethyst", 100, 40, 4, 8, 7, 3, 2.5f, 0);
        armor("lava_eel", 40, 35, 2, 7, 5, 2, 1, 0);
        armor("experience", 70, 50, 5, 9, 7, 4, 2, 0);
        armor("pink_tourmaline", 50, 40, 3, 7, 5, 2, 1.5f, 0);
        armor("peacock_feather", 40, 30, 2, 5, 4, 2, 0, 0);
        armor("lapis", 60, 60, 2, 7, 5, 2, 1, 0);
        // 1.7.10: AntBlock releases black ants (to Utopia) and RedAntBlock red ants (to the Mining dimension).
        for (String[] nest : new String[][]{{"ant_block", "ant"}, {"red_ant_block", "red_ant"}, {"rainbow_ant_block", "rainbow_ant"}, {"unstable_ant_block", "unstable_ant"}})
            ITEMS.registerSimpleBlockItem(BLOCKS.registerBlock(nest[0], p -> new AntNest(p, nest[1]), p -> p.strength(0.6f).randomTicks()));
        CrystalBlocks.register();
        ClassicFood.register();
        ClassicGear.register();
        ClassicRocks.register(bus);
        ClassicFish.register(bus);
        ClassicWeapons.register(bus);
        ClassicGadgets.register(bus);
        ClassicTrees.register(bus);
        MagicApple.register();
        ClassicBlocks.register(bus);
        InstantBuilds.register();
        RandomDungeon.register();
        Sifter.register(); Hoverboard.registerItem();
        Landscape.register(bus);
        CritterCage.register();
        Creatures.register(bus);
        MobConfig.register(container);
        net.neoforged.neoforge.common.NeoForge.EVENT_BUS.addListener(RoyalChild::onVictimDeath);
        net.neoforged.neoforge.common.NeoForge.EVENT_BUS.addListener(HalloweenGhosts::onPotentialSpawns);
        BLOCKS.register(bus);
        ITEMS.register(bus);
        bus.addListener(OreSpawn::creative);
    }

    private static void creative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey().identifier().equals(Identifier.withDefaultNamespace("ingredients"))) {
            var registries = event.getParameters().holders();
            ITEMS.getEntries().forEach(entry -> event.accept(ArmorEnchants.apply(new ItemStack(entry.get()), registries)));
        }
    }

    private static TagKey<Item> repairTag(String name) {
        return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("orespawn", "repairs_" + name));
    }

    private static void tools(String name, ToolMaterial tier, int uses, float speed, float damage, int enchantability) {
        ToolMaterial m = new ToolMaterial(tier.incorrectBlocksForDrops(), uses, speed, damage, enchantability, repairTag(name));
        ITEMS.registerSimpleItem(name + "_sword", p -> p.sword(m, 3, -2.4f));
        ITEMS.registerSimpleItem(name + "_pickaxe", p -> p.pickaxe(m, 1, -2.8f));
        boolean ultimate = name.equals("ultimate");
        ITEMS.registerItem(name + "_axe", p -> ultimate ? new UltimateAxe(m, 5, -3f, p) : new AxeItem(m, 5, -3f, p));
        ITEMS.registerItem(name + "_shovel", p -> ultimate ? new UltimateShovel(m, 1.5f, -3f, p) : new ShovelItem(m, 1.5f, -3f, p));
        ITEMS.registerItem(name + "_hoe", p -> name.equals("ultimate") ? new UltimateHoe(m,-damage,p) : new HoeItem(m, -damage, -1f, p));
        // Every ore set gets a 3x3 hammer (not in the classic mod); slower and heavier than its pickaxe.
        ITEMS.registerItem(name + "_hammer", UltimateHammer::new, p -> p.pickaxe(m, 4, -3.2f));
        // Every ore set also gets a scythe (not in the classic mod): fan of lines by tier, +1.5 reach, slower than a sword.
        int lines = switch (name) { case "crystal_wood" -> 3; case "kyanite" -> 4; case "emerald" -> 5; case "pink_tourmaline" -> 6;
            case "tigerseye" -> 7; case "amethyst" -> 8; case "ruby" -> 10; default -> 12; };
        ITEMS.registerItem(name + "_scythe", p -> new Scythe(lines, p),
            p -> p.sword(m, 4, -2.6f).attributes(Scythe.attributes(4 + damage, -2.6f)));
    }

    /** Arguments in the classic ArmorStats order: helmet, chestplate, leggings, boots. */
    private static void armor(String name, int durability, int enchant, int head, int chest, int legs, int feet,
                              float toughness, float knockbackResistance) {
        var material = new ArmorMaterial(durability, Map.of(ArmorType.BOOTS, feet, ArmorType.LEGGINGS, legs,
            ArmorType.CHESTPLATE, chest, ArmorType.HELMET, head), enchant, SoundEvents.ARMOR_EQUIP_IRON, toughness, knockbackResistance,
            repairTag(name), ResourceKey.create(EquipmentAssets.ROOT_ID, Identifier.fromNamespaceAndPath("orespawn", name)));
        for (ArmorType slot : new ArmorType[]{ArmorType.HELMET, ArmorType.CHESTPLATE, ArmorType.LEGGINGS, ArmorType.BOOTS}) {
            if (name.equals("royal") || name.equals("queen"))
                ITEMS.registerItem(name + "_" + slot.getName(), RoyalLore.ItemWithLore::new, p -> p.humanoidArmor(material, slot));
            else ITEMS.registerSimpleItem(name + "_" + slot.getName(), p -> p.humanoidArmor(material, slot));
        }
    }
}


