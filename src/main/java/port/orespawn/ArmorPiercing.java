package port.orespawn;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.damagesource.DamageContainer;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;

/**
 * Weapons in #orespawn:armor_piercing (Big Bertha, Slice, Royal Guardian Sword, Attitude Adjuster, Supreme Bow)
 * ignore the armor and protection of any creature they hit, bosses included (King, Queen, their Ultimate forms,
 * Mobzilla...). Not players. Not in the classic mod. Runs last so it also overrides ArmorLimits' raised ceilings.
 */
@EventBusSubscriber(modid = "orespawn")
final class ArmorPiercing {
    private ArmorPiercing() {}
    static final TagKey<Item> PIERCING = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("orespawn", "armor_piercing"));

    @SubscribeEvent(priority = EventPriority.LOWEST)
    static void incoming(LivingIncomingDamageEvent event) {
        LivingEntity target = event.getEntity();
        if (target instanceof Player || !(target.level() instanceof ServerLevel)) return;
        ItemStack weapon = event.getSource().getWeaponItem();
        if (weapon == null || !weapon.is(PIERCING)) return;
        DamageContainer container = event.getContainer();
        container.addModifier(DamageContainer.Reduction.ARMOR, (damage, reduction) -> 0f);
        container.addModifier(DamageContainer.Reduction.ENCHANTMENTS, (damage, reduction) -> 0f);
    }
}
