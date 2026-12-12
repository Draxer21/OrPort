package port.orespawn;

import java.util.function.Consumer;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/**
 * The oversized OreSpawn weapons. In 1.7.10 Big Bertha, Slice, the Royal Guardian Sword and the Attitude Adjuster
 * threw an invisible "BerthaHit" along the swing, so their reach matched the length of the drawn blade
 * (9, 9, 10 and 8 blocks). The Battle Axes and the Chainsaw were only drawn big. The 3D models live in
 * GiantWeaponRenderer (client).
 */
final class GiantWeapons {
    private GiantWeapons() {}

    /** BerthaHit types: reach in blocks, horizontal and vertical knockback, seconds of fire, explosion on entity / block. */
    enum Hit {
        BERTHA(9, 2.25, 0.7, 10, 0, 0), ROYAL(Math.sqrt(101), 1.5, 0.5, 0, 0, 0), HAMMY(8, 1.25, 1.3, 0, 1.5f, 2.1f), NONE(0, 0, 0, 0, 0, 0);
        final double reach, push, lift; final int fire; final float boom, blockBoom;
        Hit(double reach, double push, double lift, int fire, float boom, float blockBoom) {
            this.reach = reach; this.push = push; this.lift = lift; this.fire = fire; this.boom = boom; this.blockBoom = blockBoom;
        }
    }

    private static TagKey<Item> repair(String name) {
        return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("orespawn", "repairs_" + name));
    }
    /** ToolMaterial from the classic WeaponStats(harvest, uses, efficiency, damage, enchantability). */
    static ToolMaterial material(int uses, float speed, float damage, int enchant, String repair) {
        return new ToolMaterial(ToolMaterial.NETHERITE.incorrectBlocksForDrops(), uses, speed, damage, enchant, repair(repair));
    }

    static void register() {
        // Big Bertha keeps the port's balance (96); the rest use the classic WeaponStats damage.
        OreSpawn.ITEMS.registerItem("big_bertha", p -> new Weapon(p, Hit.BERTHA, false), p -> p.sword(material(5000, 15, 96, 8, "ultimate"), 3, -3f));
        // "Slice" (Bertha + iron ingot): same BerthaHit and stats as Bertha (toolBERTHA).
        OreSpawn.ITEMS.registerItem("slice", p -> new Weapon(p, Hit.BERTHA, false), p -> p.sword(material(5000, 15, 96, 8, "ultimate"), 3, -3f));
        // "Royal Guardian Sword": dropped by The King; Royal stats 10000 uses, damage 746, enchantability 150.
        OreSpawn.ITEMS.registerItem("royal", p -> new Weapon(p, Hit.ROYAL, true), p -> p.sword(material(10000, 15, 746, 150, "royal"), 3, -3f));
        // "Attitude Adjuster" (Hammy): BerthaHit type 3, small explosions; damage 82.
        OreSpawn.ITEMS.registerItem("attitude_adjuster", p -> new Weapon(p, Hit.HAMMY, false), p -> p.sword(material(2000, 15, 82, 100, "ultimate"), 3, -3f));
        // UltimateSword class: normal melee reach, big model.
        OreSpawn.ITEMS.registerItem("battle_axe", p -> new Weapon(p, Hit.NONE, false), p -> p.sword(material(1500, 15, 46, 75, "ultimate"), 3, -3f));
        OreSpawn.ITEMS.registerItem("queen_battle_axe", p -> new Weapon(p, Hit.NONE, true), p -> p.sword(material(2200, 15, 662, 100, "queen"), 3, -3f));
        OreSpawn.ITEMS.registerItem("chainsaw", p -> new Weapon(p, Hit.NONE, false), p -> p.sword(material(1500, 10, 56, 75, "ultimate"), 3, -2.4f));
    }

    static final class Weapon extends Item {
        private final Hit hit; private final boolean lore;
        Weapon(Properties properties, Hit hit, boolean lore) { super(properties); this.hit = hit; this.lore = lore; }

        @Override public boolean onEntitySwing(ItemStack stack, LivingEntity entity, InteractionHand hand) {
            if (hand == InteractionHand.MAIN_HAND && entity instanceof Player player && player.level() instanceof ServerLevel level) {
                if (stack.is(net.minecraft.core.registries.BuiltInRegistries.ITEM.getValue(Identifier.fromNamespaceAndPath("orespawn", "chainsaw"))))
                    level.playSound(null, player.getX(), player.getY(), player.getZ(), ClassicMobs.sound("chainsawshort"), SoundSource.PLAYERS,
                        1, level.getRandom().nextFloat() * 0.2f + 0.9f);
                if (hit != Hit.NONE && player.getAttackStrengthScale(0.5f) > 0.9f) bigSwing(level, player, stack);
            }
            return super.onEntitySwing(stack, entity, hand);
        }

        /** The BerthaHit: the first thing along the look line within the blade's length takes the blow. */
        private void bigSwing(ServerLevel level, Player player, ItemStack stack) {
            Vec3 eye = player.getEyePosition(), end = eye.add(player.getLookAngle().scale(hit.reach));
            var block = level.clip(new ClipContext(eye, end, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, player));
            double limit = block.getType() == HitResult.Type.MISS ? hit.reach * hit.reach : block.getLocation().distanceToSqr(eye);
            Entity target = null; double best = limit;
            for (Entity e : level.getEntities(player, new AABB(eye, end).inflate(1.5), e -> e.isPickable() && e.isAlive() && !e.isSpectator())) {
                var clip = e.getBoundingBox().inflate(0.4 + e.getPickRadius()).clip(eye, end);
                if (clip.isEmpty()) continue;
                double d = clip.get().distanceToSqr(eye);
                if (d < best) { best = d; target = e; }
            }
            double vanilla = player.entityInteractionRange();
            if (target != null) {
                if (best <= vanilla * vanilla) return; // within normal reach: the ordinary attack already lands
                float damage = (float) player.getAttributeValue(Attributes.ATTACK_DAMAGE);
                if (target.hurtServer(level, player.damageSources().playerAttack(player), damage)) {
                    if (hit.fire > 0) target.igniteForSeconds(hit.fire);
                    double angle = Math.atan2(target.getZ() - player.getZ(), target.getX() - player.getX());
                    target.push(Math.cos(angle) * hit.push, hit.lift, Math.sin(angle) * hit.push);
                    target.hurtMarked = true;
                    if (hit.boom > 0) level.explode(player, target.getX(), target.getY(), target.getZ(), hit.boom, Level.ExplosionInteraction.MOB);
                    stack.hurtAndBreak(1, player, EquipmentSlot.MAINHAND);
                }
            } else if (hit.blockBoom > 0 && block.getType() == HitResult.Type.BLOCK) {
                var at = block.getLocation();
                level.explode(player, at.x, at.y, at.z, hit.blockBoom, Level.ExplosionInteraction.MOB);
                stack.hurtAndBreak(1, player, EquipmentSlot.MAINHAND);
            }
        }

        @Override public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay display,
                Consumer<Component> tooltip, TooltipFlag flag) {
            super.appendHoverText(stack, context, display, tooltip, flag);
            if (lore) RoyalLore.add(stack, tooltip);
            if (stack.is(ArmorPiercing.PIERCING)) tooltip.accept(Component.translatable("tooltip.orespawn.armor_piercing")
                .withStyle(net.minecraft.ChatFormatting.GRAY));
            if (hit != Hit.NONE) tooltip.accept(Component.translatable("tooltip.orespawn.giant_reach", Mth.floor(hit.reach))
                .withStyle(net.minecraft.ChatFormatting.GRAY));
        }
    }
}
