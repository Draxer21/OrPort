package port.orespawn;

import java.util.UUID;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.protocol.game.ClientboundSetSubtitleTextPacket;
import net.minecraft.network.protocol.game.ClientboundSetTitleTextPacket;
import net.minecraft.network.protocol.game.ClientboundSetTitlesAnimationPacket;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.ItemLore;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.registries.DeferredItem;

/**
 * The story around the Ultimate King and the Ultimate Queen once a Prince or Princess turns on its owner:
 * a plea during the countdown, a storm and a lightning strike at zero, a fighting arena, taunts, the two of them
 * talking when they meet (and the survivor's fury when one falls), last words with a keepsake, and advancements.
 * One instance per boss; everything runs on the server.
 */
final class RoyalDrama {
    static final double ARENA_RADIUS = 48, NEAR = 128;
    static DeferredItem<Item> crown, tiara;
    private static final Identifier FURY = Identifier.fromNamespaceAndPath("orespawn", "royal_fury");

    private final Mob boss;
    private final String key;          // "ultimate_king" or "ultimate_queen"
    private final boolean king;
    private boolean pleaded, fleeTaunted, met;
    private int pause, tauntCooldown;
    private Vec3 arena;

    RoyalDrama(Mob boss, boolean king) {
        this.boss = boss;
        this.king = king;
        this.key = king ? "ultimate_king" : "ultimate_queen";
    }

    static void register() {
        crown = OreSpawn.ITEMS.registerItem("ultimate_king_crown", Item::new, p -> p.stacksTo(1).rarity(Rarity.EPIC).fireResistant());
        tiara = OreSpawn.ITEMS.registerItem("ultimate_queen_tiara", Item::new, p -> p.stacksTo(1).rarity(Rarity.EPIC).fireResistant());
    }

    // ------------------------------------------------------------------ speech helpers
    private Component ownerName(ServerLevel level, UUID owner) {
        var player = owner == null ? null : level.getServer().getPlayerList().getPlayer(owner);
        return player != null ? player.getDisplayName() : Component.translatable("message.orespawn." + key + ".speech.nobody");
    }
    private ChatFormatting color() { return king ? ChatFormatting.DARK_PURPLE : ChatFormatting.LIGHT_PURPLE; }

    /** Chat line from this boss to every player within 128 blocks. */
    void say(ServerLevel level, String line, Object... args) {
        MutableComponent text = Component.translatable("message.orespawn." + key + ".speaker")
            .append(Component.translatable("message.orespawn." + key + "." + line, args).withStyle(color()));
        for (var player : level.getPlayers(p -> p.distanceToSqr(boss) < NEAR * NEAR)) player.sendSystemMessage(text);
    }
    static void title(ServerPlayer player, Component title, Component subtitle) {
        player.connection.send(new ClientboundSetTitlesAnimationPacket(5, 50, 15));
        if (subtitle != null) player.connection.send(new ClientboundSetSubtitleTextPacket(subtitle));
        player.connection.send(new ClientboundSetTitleTextPacket(title));
    }

    // ------------------------------------------------------------------ countdown
    /**
     * Called every charging tick. Returns true while the charge should stay paused: the owner crouching close with
     * a diamond block in hand gets one reply and five more seconds, once.
     */
    boolean pauseCharge(ServerLevel level, UUID owner, boolean counting) {
        if (pause > 0) { pause--; return true; }
        if (pleaded || !counting || owner == null) return false;
        var player = level.getServer().getPlayerList().getPlayer(owner);
        if (player == null || player.level() != level || !player.isShiftKeyDown() || player.distanceToSqr(boss) > 24 * 24) return false;
        if (!player.getMainHandItem().is(net.minecraft.world.item.Items.DIAMOND_BLOCK)
            && !player.getOffhandItem().is(net.minecraft.world.item.Items.DIAMOND_BLOCK)) return false;
        pleaded = true;
        pause = 100;
        say(level, "plea", ownerName(level, owner));
        level.playSound(null, boss.getX(), boss.getY(), boss.getZ(), SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.HOSTILE, 4, .6f);
        return true;
    }

    /** First number of the countdown: the sky closes in. */
    void storm(ServerLevel level) {
        if (level.dimensionType().hasSkyLight() && !level.dimensionType().hasCeiling())
            level.setWeatherParameters(0, 6000, true, true);
    }

    /** Zero: a lightning strike next to the boss (harmless) and the arena is drawn where it stands. */
    void zero(ServerLevel level) {
        var bolt = EntityType.LIGHTNING_BOLT.create(level, EntitySpawnReason.TRIGGERED);
        if (bolt != null) {
            bolt.snapTo(boss.getX() + boss.getBbWidth() / 2, boss.getY(), boss.getZ());
            bolt.setVisualOnly(true);
            level.addFreshEntity(bolt);
        }
        arena = new Vec3(boss.getX(), boss.getY(), boss.getZ());
    }

    // ------------------------------------------------------------------ fight
    /** Every tick of the fight (after the countdown). */
    void fightTick(ServerLevel level, UUID owner) {
        if (tauntCooldown > 0) tauntCooldown--;
        if (boss.tickCount % 10 != 0) return;
        if (arena == null) arena = new Vec3(boss.getX(), boss.getY(), boss.getZ());
        // Arena: players near the fight who step out of the ring are slowed back and see its edge.
        for (var player : level.getPlayers(p -> p.distanceToSqr(arena) < NEAR * NEAR && !p.isSpectator() && !p.isCreative())) {
            double dx = player.getX() - arena.x, dz = player.getZ() - arena.z;
            double distance = Math.sqrt(dx * dx + dz * dz);
            if (distance <= ARENA_RADIUS) continue;
            player.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 40, 1, false, true));
            player.sendOverlayMessage(Component.translatable("message.orespawn." + key + ".arena").withStyle(color()));
            double angle = Math.atan2(dz, dx);
            for (int i = -6; i <= 6; i++) {
                double a = angle + i * 0.04;
                level.sendParticles(player, king ? ParticleTypes.PORTAL : ParticleTypes.END_ROD, false, true,
                    arena.x + Math.cos(a) * ARENA_RADIUS, player.getY() + 1, arena.z + Math.sin(a) * ARENA_RADIUS, 2, 0, .6, 0, 0);
            }
        }
        // The owner runs far away: one taunt per fight.
        if (!fleeTaunted && owner != null) {
            var player = level.getServer().getPlayerList().getPlayer(owner);
            if (player != null && player.level() == level && player.distanceToSqr(boss) > NEAR * NEAR) {
                fleeTaunted = true;
                player.sendSystemMessage(Component.translatable("message.orespawn." + key + ".speaker")
                    .append(Component.translatable("message.orespawn." + key + ".flee", player.getDisplayName()).withStyle(color())));
            }
        }
        // King and Queen meet: they speak to each other once (the King starts).
        if (king && !met && boss.tickCount % 40 == 0) {
            var queen = level.getEntitiesOfClass(TheQueen.class, boss.getBoundingBox().inflate(64), TheQueen::isAscended);
            if (!queen.isEmpty()) {
                met = true;
                say(level, "meet");
                queen.get(0).drama().met = true;
                queen.get(0).drama().pendingReply = 40;
            }
        }
        if (pendingReply > 0 && (pendingReply -= 10) <= 0) say(level, "meet");
    }
    private int pendingReply;

    /** The owner died in the fight. */
    void ownerDied(ServerLevel level, ServerPlayer owner) {
        if (tauntCooldown > 0) return;
        tauntCooldown = 1200;
        say(level, "owner_died", owner.getDisplayName());
    }

    /** The partner (King for the Queen, Queen for the King) fell nearby: fury for the rest of the fight. */
    void partnerDied(ServerLevel level) {
        var attack = boss.getAttribute(Attributes.ATTACK_DAMAGE);
        var speed = boss.getAttribute(Attributes.FLYING_SPEED);
        if (attack == null || attack.hasModifier(FURY)) return;
        attack.addPermanentModifier(new AttributeModifier(FURY, 0.25, AttributeModifier.Operation.ADD_MULTIPLIED_BASE));
        if (speed != null) speed.addPermanentModifier(new AttributeModifier(FURY, 0.5, AttributeModifier.Operation.ADD_MULTIPLIED_BASE));
        var move = boss.getAttribute(Attributes.MOVEMENT_SPEED);
        if (move != null) move.addPermanentModifier(new AttributeModifier(FURY, 0.5, AttributeModifier.Operation.ADD_MULTIPLIED_BASE));
        say(level, "fury");
        level.sendParticles(ParticleTypes.ANGRY_VILLAGER, boss.getX(), boss.getY() + boss.getBbHeight() / 2, boss.getZ(),
            40, boss.getBbWidth() / 3, boss.getBbHeight() / 3, boss.getBbWidth() / 3, 0);
        level.playSound(null, boss.getX(), boss.getY(), boss.getZ(), SoundEvents.WITHER_SPAWN, SoundSource.HOSTILE, 6, king ? .7f : 1.2f);
    }

    /** Last words, keepsake for the owner, advancements and the partner's fury. Call before the boss is removed. */
    void died(ServerLevel level, UUID owner, DamageSource source) {
        say(level, "death", ownerName(level, owner));
        ItemStack keepsake = new ItemStack(king ? crown.get() : tiara.get());
        keepsake.set(DataComponents.LORE, new ItemLore(java.util.List.of(
            Component.translatable("item.orespawn." + key + "_keepsake.lore", ownerName(level, owner)).withStyle(ChatFormatting.GRAY))));
        boss.spawnAtLocation(level, keepsake);
        if (source.getEntity() instanceof ServerPlayer killer) {
            award(level, killer, "regicide", king ? "king" : "queen");
            if (killer.getUUID().equals(owner)) award(level, killer, "it_was_fun", "done");
        }
        for (Mob other : level.getEntitiesOfClass(Mob.class, boss.getBoundingBox().inflate(NEAR),
                m -> m != boss && m.isAlive() && (king ? m instanceof TheQueen q && q.isAscended() : m instanceof TheKing k && k.royalPhase() > 0))) {
            if (other instanceof TheQueen q) q.drama().partnerDied(level);
            if (other instanceof TheKing k) k.drama().partnerDied(level);
        }
    }

    private static void award(ServerLevel level, ServerPlayer player, String advancement, String criterion) {
        var holder = level.getServer().getAdvancements().get(Identifier.fromNamespaceAndPath("orespawn", advancement));
        if (holder != null) player.getAdvancements().award(holder, criterion);
    }

    // ------------------------------------------------------------------ persistence
    void save(ValueOutput out) {
        out.putBoolean("RoyalPleaded", pleaded);
        out.putBoolean("RoyalMet", met);
        if (arena != null) { out.putDouble("RoyalArenaX", arena.x); out.putDouble("RoyalArenaY", arena.y); out.putDouble("RoyalArenaZ", arena.z); }
    }
    void load(ValueInput in) {
        pleaded = in.getBooleanOr("RoyalPleaded", false);
        met = in.getBooleanOr("RoyalMet", false);
        double x = in.getDoubleOr("RoyalArenaX", Double.NaN);
        arena = Double.isNaN(x) ? null : new Vec3(x, in.getDoubleOr("RoyalArenaY", 0), in.getDoubleOr("RoyalArenaZ", 0));
    }

    /** A player died: the Ultimate King or Queen that player raised comments on it. */
    @EventBusSubscriber(modid = "orespawn")
    static final class Events {
        private Events() {}
        @SubscribeEvent static void death(LivingDeathEvent event) {
            if (!(event.getEntity() instanceof ServerPlayer player) || !(player.level() instanceof ServerLevel level)) return;
            for (var k : level.getEntitiesOfClass(TheKing.class, player.getBoundingBox().inflate(256), k -> k.royalPhase() > 0 && player.getUUID().equals(k.owner())))
                k.drama().ownerDied(level, player);
            for (var q : level.getEntitiesOfClass(TheQueen.class, player.getBoundingBox().inflate(256), q -> q.isAscended() && player.getUUID().equals(q.owner())))
                q.drama().ownerDied(level, player);
        }
    }

    /** Intro line for the other big bosses the first time they appear (an entity tag remembers it). */
    static void intro(ServerLevel level, Mob mob, String id, SoundEvent sound) {
        if (mob.getTags().contains("orespawn_intro")) return;
        mob.addTag("orespawn_intro");
        Component title = mob.getDisplayName().copy().withStyle(ChatFormatting.DARK_RED);
        Component subtitle = Component.translatable("message.orespawn.intro." + id).withStyle(ChatFormatting.GRAY);
        for (var player : level.getPlayers(p -> p.distanceToSqr(mob) < 96 * 96)) title(player, title, subtitle);
        level.playSound(null, mob.getX(), mob.getY(), mob.getZ(), sound, SoundSource.HOSTILE, 6, 1);
    }
}
