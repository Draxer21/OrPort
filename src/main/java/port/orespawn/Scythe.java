package port.orespawn;

import java.util.HashSet;
import java.util.Set;
import java.util.function.Consumer;
import net.minecraft.ChatFormatting;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.AttackEntityEvent;

/**
 * Scythe (not in the classic mod): one per ore set. A charged swing cuts a horizontal fan of lines (3 for crystal
 * wood up to 12 for Ultimate); each line hits the first creature it crosses, so a fan can hit several at once.
 * Reach is 1.5 blocks longer than a sword. The fan fires on a miss too (swing) or alongside a normal hit.
 */
@EventBusSubscriber(modid = "orespawn")
final class Scythe extends Item {
    static final double EXTRA_REACH = 1.5;
    private static final Identifier REACH_ID = Identifier.fromNamespaceAndPath("orespawn", "scythe_reach");
    final int lines;

    Scythe(int lines, Properties properties) { super(properties); this.lines = lines; }

    /** Sword-like stats, a bit heavier and slower, plus extra entity reach. Call after Properties.sword(...). */
    static ItemAttributeModifiers attributes(float damage, float speed) {
        return ItemAttributeModifiers.builder()
            .add(Attributes.ATTACK_DAMAGE, new AttributeModifier(Identifier.fromNamespaceAndPath("minecraft", "base_attack_damage"),
                damage, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
            .add(Attributes.ATTACK_SPEED, new AttributeModifier(Identifier.fromNamespaceAndPath("minecraft", "base_attack_speed"),
                speed, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
            .add(Attributes.ENTITY_INTERACTION_RANGE, new AttributeModifier(REACH_ID, EXTRA_REACH,
                AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
            .build();
    }

    /** Arc of the fan in degrees: wider with more lines (3 lines = 60°, 12 lines = 150°). */
    double arc() { return 30 + 10 * lines; }

    @Override public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay display,
            Consumer<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, context, display, tooltip, flag);
        tooltip.accept(Component.translatable("tooltip.orespawn.scythe", lines, (int) arc()).withStyle(ChatFormatting.GRAY));
    }

    /** A miss: no attack packet comes, only the swing, with the charge still intact. */
    @Override public boolean onEntitySwing(ItemStack stack, LivingEntity entity, InteractionHand hand) {
        if (hand == InteractionHand.MAIN_HAND && entity instanceof Player player && player.level() instanceof ServerLevel level
                && player.getAttackStrengthScale(0.5f) > 0.9f)
            fan(level, player, stack, null, 1f);
        return super.onEntitySwing(stack, entity, hand);
    }

    /** A hit: fires before the attack resets the charge; the struck target is left to the normal attack. */
    @SubscribeEvent static void onAttack(AttackEntityEvent event) {
        Player player = event.getEntity();
        ItemStack stack = player.getMainHandItem();
        if (stack.getItem() instanceof Scythe scythe && player.level() instanceof ServerLevel level) {
            float charge = player.getAttackStrengthScale(0.5f);
            if (charge > 0.9f) scythe.fan(level, player, stack, event.getTarget(), charge);
        }
    }

    private void fan(ServerLevel level, Player player, ItemStack stack, Entity skip, float charge) {
        double reach = player.entityInteractionRange();
        Vec3 eye = player.getEyePosition();
        float pitch = Mth.clamp(player.getXRot(), -30f, 30f); // a mostly horizontal cut
        double half = Math.toRadians(arc() / 2);
        Set<Entity> struck = new HashSet<>();
        if (skip != null) struck.add(skip);
        float damage = (float) player.getAttributeValue(Attributes.ATTACK_DAMAGE) * charge;
        boolean hitAny = false;
        for (int i = 0; i < lines; i++) {
            double t = lines == 1 ? 0 : -half + 2 * half * i / (lines - 1);
            Vec3 dir = Vec3.directionFromRotation(pitch, player.getYRot() + (float) Math.toDegrees(t));
            Vec3 end = eye.add(dir.scale(reach));
            var block = level.clip(new ClipContext(eye, end, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, player));
            double best = block.getType() == HitResult.Type.MISS ? reach * reach : block.getLocation().distanceToSqr(eye);
            Entity target = null;
            for (Entity e : level.getEntities(player, new AABB(eye, end).inflate(1), e -> e.isPickable() && e.isAlive()
                    && !e.isSpectator() && e != player.getVehicle())) {
                var clip = e.getBoundingBox().inflate(0.3 + e.getPickRadius()).clip(eye, end);
                if (clip.isEmpty()) continue;
                double d = clip.get().distanceToSqr(eye);
                if (d < best) { best = d; target = e; }
            }
            Vec3 mid = eye.add(dir.scale(Math.min(Math.sqrt(best), reach) * 0.7));
            level.sendParticles(ParticleTypes.SWEEP_ATTACK, mid.x, mid.y - 0.3, mid.z, 1, 0, 0, 0, 0);
            if (target == null || !struck.add(target)) continue;
            if (target.hurtServer(level, player.damageSources().playerAttack(player), damage)) {
                double angle = Math.atan2(target.getZ() - player.getZ(), target.getX() - player.getX());
                target.push(Math.cos(angle) * 0.4, 0.1, Math.sin(angle) * 0.4);
                target.hurtMarked = true;
                hitAny = true;
            }
        }
        level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.PLAYER_ATTACK_SWEEP, SoundSource.PLAYERS, 1, 0.8f);
        if (hitAny) stack.hurtAndBreak(1, player, EquipmentSlot.MAINHAND);
    }
}
