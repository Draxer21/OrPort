package port.orespawn;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

/** Full cosmic armor (crafted from Space Mobzilla's cosmic scales): no fall damage and Jump Boost II. */
@EventBusSubscriber(modid = "orespawn")
final class CosmicArmor {
    private CosmicArmor() {}

    static boolean fullSet(LivingEntity entity) {
        for (EquipmentSlot slot : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
            var id = BuiltInRegistries.ITEM.getKey(entity.getItemBySlot(slot).getItem());
            if (!id.getNamespace().equals("orespawn") || !id.getPath().startsWith("cosmic_") || id.getPath().equals("cosmic_scale")) return false;
        }
        return true;
    }

    @SubscribeEvent
    static void onPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide() || player.tickCount % 20 != 0 || !fullSet(player)) return;
        player.addEffect(new MobEffectInstance(MobEffects.JUMP_BOOST, 60, 1, true, false, true));
    }

    @SubscribeEvent
    static void onDamage(LivingIncomingDamageEvent event) {
        if (event.getSource().is(DamageTypeTags.IS_FALL) && fullSet(event.getEntity())) event.setCanceled(true);
    }
}
