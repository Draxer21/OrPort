package port.orespawn;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.damagesource.DamageContainer;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;

/**
 * Lets the OreSpawn boss sets go past the vanilla ceilings, which the classic values exceed (Royal 42 armor, Queen 48;
 * Mobzilla and Royal Protection X on every piece), since the bosses they are made for hit that much harder.
 *
 * <ul>
 * <li>Armor attribute up to 100 (was 30) and toughness up to 50 (was 20).</li>
 * <li>Armor reduction: the vanilla formula, but above 30 armor its 80% ceiling rises 0.5% per point, up to 90% at
 *     50 armor (Ultimate 34: 82%, Royal 42: 86%, Queen 48: 89%).</li>
 * <li>Protection enchantments: above 20 protection points the 80% ceiling rises 0.25% per point, up to 85% at 40
 *     (four pieces with Protection X).</li>
 * </ul>
 * Below 30 armor and 20 protection points nothing changes. Server side only (damage is resolved on the server).
 */
@EventBusSubscriber(modid = "orespawn")
public final class ArmorLimits {
    private ArmorLimits() {}
    static final double ARMOR_MAX = 100, TOUGHNESS_MAX = 50;

    static void raise() {
        ((RangedAttribute) Attributes.ARMOR.value()).maxValue = ARMOR_MAX;
        ((RangedAttribute) Attributes.ARMOR_TOUGHNESS.value()).maxValue = TOUGHNESS_MAX;
    }

    /** Vanilla CombatRules.getDamageAfterAbsorb with a ceiling that grows past 30 armor. */
    static float afterArmor(float damage, float armor, float toughness) {
        float ceiling = 20 + Math.min(2.5f, Math.max(0, armor - 30) * 0.125f);
        float toughnessFactor = 2 + toughness / 4;
        float effective = Math.clamp(armor - damage / toughnessFactor, armor * 0.2f, ceiling);
        return damage * (1 - effective / 25);
    }

    /** Vanilla CombatRules.getDamageAfterMagicAbsorb with a ceiling that grows past 20 protection points. */
    static float afterProtection(float damage, float protection) {
        float ceiling = 20 + Math.min(1.25f, Math.max(0, protection - 20) * 0.0625f);
        return damage * (1 - Math.clamp(protection, 0, ceiling) / 25);
    }

    @SubscribeEvent public static void incoming(LivingIncomingDamageEvent event) {
        LivingEntity entity = event.getEntity();
        if (!(entity.level() instanceof ServerLevel level)) return;
        var container = event.getContainer();
        if (entity.getArmorValue() > 30)
            container.addModifier(DamageContainer.Reduction.ARMOR, (damage, vanilla) -> {
                float before = damage.getNewDamage();
                float after = afterArmor(before, entity.getArmorValue(), (float) entity.getAttributeValue(Attributes.ARMOR_TOUGHNESS));
                return Math.max(vanilla, before - after);
            });
        container.addModifier(DamageContainer.Reduction.ENCHANTMENTS, (damage, vanilla) -> {
            float protection = EnchantmentHelper.getDamageProtection(level, entity, damage.getSource());
            if (protection <= 20) return vanilla;
            float before = damage.getNewDamage();
            return Math.max(vanilla, before - afterProtection(before, protection));
        });
    }
}
