package port.orespawn;

import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

/**
 * Royal and Queen armor against royalty (not in the classic mod). The Ultimate King and Queen hit for 400-700, which
 * vanilla armor barely dents, so each piece worn (Royal or Queen, mixed is fine):
 * <ul>
 * <li>cuts damage from the King and Queen (and their projectiles) before armor, more the lower the player's health: 10% per piece at full health up to 20% at 25% health
 * or less (40% to 80% with four pieces);</li>
 * <li>adds 10 max health (5 hearts): +40 with four pieces;</li>
 * <li>with all four pieces, Regeneration III while worn.</li>
 * </ul>
 */
@EventBusSubscriber(modid = "orespawn")
final class RoyalArmor {
    private RoyalArmor() {}
    /** Cut per piece: 10% at full health, rising linearly to 20% at 25% health or less (40% to 80% with four). */
    static final float CUT_MIN = 0.10f, CUT_MAX = 0.20f;
    static float cutPerPiece(Player player) {
        float frac = player.getHealth() / player.getMaxHealth();
        float t = Math.clamp((1 - frac) / 0.75f, 0f, 1f);
        return CUT_MIN + (CUT_MAX - CUT_MIN) * t;
    }
    static final double HEALTH_PER_PIECE = 10;
    private static final Identifier HEALTH_ID = Identifier.fromNamespaceAndPath("orespawn", "royal_armor_health");
    private static final EquipmentSlot[] SLOTS = {EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};

    static boolean royal(ItemStack stack) {
        if (stack.isEmpty()) return false;
        var id = BuiltInRegistries.ITEM.getKey(stack.getItem());
        if (!id.getNamespace().equals("orespawn")) return false;
        String p = id.getPath();
        return (p.startsWith("royal_") || p.startsWith("queen_"))
            && (p.endsWith("_helmet") || p.endsWith("_chestplate") || p.endsWith("_leggings") || p.endsWith("_boots"));
    }

    static int pieces(Player player) {
        int n = 0;
        for (EquipmentSlot slot : SLOTS) if (royal(player.getItemBySlot(slot))) n++;
        return n;
    }

    @SubscribeEvent static void tick(PlayerTickEvent.Post event) {
        if (!(event.getEntity() instanceof ServerPlayer player) || player.tickCount % 10 != 0) return;
        int n = pieces(player);
        var health = player.getAttribute(Attributes.MAX_HEALTH);
        if (health != null) {
            var current = health.getModifier(HEALTH_ID);
            double want = n * HEALTH_PER_PIECE;
            if (want == 0) { if (current != null) health.removeModifier(HEALTH_ID); }
            else if (current == null || current.amount() != want)
                health.addOrUpdateTransientModifier(new AttributeModifier(HEALTH_ID, want, AttributeModifier.Operation.ADD_VALUE));
            if (player.getHealth() > player.getMaxHealth()) player.setHealth(player.getMaxHealth());
        }
        if (n == 4 && player.tickCount % 40 == 0)
            player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 120, 2, true, false, true));
    }

    @SubscribeEvent static void incoming(LivingIncomingDamageEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;
        var attacker = event.getSource().getEntity();
        if (!(attacker instanceof TheKing) && !(attacker instanceof TheQueen)) return;
        int n = pieces(player);
        if (n > 0) event.setAmount(event.getAmount() * (1 - cutPerPiece(player) * n));
    }

    @SubscribeEvent static void tooltip(ItemTooltipEvent event) {
        if (royal(event.getItemStack()))
            event.getToolTip().add(Component.translatable("tooltip.orespawn.royal_armor").withStyle(ChatFormatting.GOLD));
    }
}
