package port.orespawn;

import java.util.List;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.block.SoundType;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

/**
 * Classic gear that the audit found missing: crystal sticks, pink tourmaline block, lava eel, Experience Sword, and the
 * set effects of Peacock Feather boots (slow glide, 1.7.10 ItemOreSpawnArmor.onArmorTick) and Experience armour (XP
 * trickle while an Experience Sword is carried, 1.7.10 ExperienceSword.onUpdate). The tool and armour sets themselves
 * are registered in OreSpawn with the classic WeaponStats/ArmorStats values.
 */
@EventBusSubscriber(modid = "orespawn")
final class ClassicGear {
    private ClassicGear() {}

    static void register() {
        var items = OreSpawn.ITEMS;
        // CrystalSticks: 2 crystal planks make 6.
        items.registerSimpleItem("crystal_sticks");
        // MyCrystalPinkBlock: storage block of 9 pink tourmaline.
        items.registerSimpleBlockItem(OreSpawn.BLOCKS.registerSimpleBlock("pink_tourmaline_block",
            p -> p.strength(5f, 6f).sound(SoundType.METAL).requiresCorrectToolForDrops()));
        // ItemLavaEel: food 2 / 0.6, always edible, Fire Resistance for 30 s.
        items.registerItem("lava_eel", p -> new ClassicFood.EffectFood(p, () -> List.of(
                new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 600, 0))),
            p -> p.food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.6f).alwaysEdible().build()));
        // ExperienceSword: emerald material, 1400 uses, Sharpness II and Unbreaking III.
        ToolMaterial emerald = new ToolMaterial(ToolMaterial.DIAMOND.incorrectBlocksForDrops(), 1300, 10, 6, 75,
            TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("orespawn", "repairs_emerald")));
        items.registerSimpleItem("experience_sword", p -> p.sword(emerald, 3, -2.4f).durability(1400));
    }

    private static boolean is(ItemStack stack, String path) {
        var id = BuiltInRegistries.ITEM.getKey(stack.getItem());
        return id.getNamespace().equals("orespawn") && id.getPath().equals(path);
    }

    @SubscribeEvent
    static void onPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        // Peacock Feather boots: fall no faster than 0.1 blocks per tick and take no fall damage. Movement is
        // client-side for the local player, so this runs on both sides.
        if (is(player.getItemBySlot(EquipmentSlot.FEET), "peacock_feather_boots") && !player.onGround()) {
            var v = player.getDeltaMovement();
            if (v.y < -0.1) player.setDeltaMovement(v.x, -0.1, v.z);
            player.resetFallDistance();
        }
        if (!(player.level() instanceof ServerLevel level)) return;
        var inventory = player.getInventory();
        for (int i = 0; i < inventory.getContainerSize(); i++) {
            ItemStack stack = inventory.getItem(i);
            if (!is(stack, "experience_sword")) continue;
            keepEnchanted(stack, level);
            if (level.getRandom().nextInt(60) != 1) continue;
            // Each Experience armour piece worn: a chance of 1 XP (helmet 1/10 ... boots 1/40) and portal sparkles.
            Object[][] pieces = {{EquipmentSlot.HEAD, "experience_helmet", 10, 1.5}, {EquipmentSlot.CHEST, "experience_chestplate", 20, 1.25},
                {EquipmentSlot.LEGS, "experience_leggings", 30, 0.75}, {EquipmentSlot.FEET, "experience_boots", 40, 0.25}};
            for (Object[] piece : pieces) {
                if (!is(player.getItemBySlot((EquipmentSlot) piece[0]), (String) piece[1])) continue;
                if (level.getRandom().nextInt((Integer) piece[2]) == 1) player.giveExperiencePoints(1);
                level.sendParticles(ParticleTypes.PORTAL, player.getX(), player.getY() + (Double) piece[3], player.getZ(), 1, 0.5, 0.5, 0.5, 1.0);
            }
        }
    }

    /** The classic sword puts Sharpness II and Unbreaking III back whenever it has no Sharpness. */
    private static void keepEnchanted(ItemStack stack, ServerLevel level) {
        var lookup = level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT);
        var sharpness = lookup.get(ResourceKey.create(Registries.ENCHANTMENT, Identifier.withDefaultNamespace("sharpness")));
        var unbreaking = lookup.get(ResourceKey.create(Registries.ENCHANTMENT, Identifier.withDefaultNamespace("unbreaking")));
        if (sharpness.isEmpty() || unbreaking.isEmpty() || EnchantmentHelper.getItemEnchantmentLevel(sharpness.get(), stack) > 0) return;
        EnchantmentHelper.updateEnchantments(stack, e -> {
            e.set(sharpness.get(), 2);
            e.set(unbreaking.get(), 3);
        });
    }
}
