package port.orespawn;

import java.util.EnumSet;
import java.util.UUID;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomFlyingGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.hurtingprojectile.SmallFireball;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;

/** The prince and princess have their own textures, health, and entity IDs. */
final class RoyalChild extends Creatures.Creature {
    private UUID owner;
    private boolean waiting;
    private boolean fireEnabled = true;
    private int fireCooldown;
    private int kills, feedings, days;
    private long lastObservedDay = -1;
    private int ascensionTicks;
    private boolean ascensionReady;

    RoyalChild(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
        setPersistenceRequired();
        xpReward = stage() == 2 || princessStage() == 2 ? 3000
            : stage() == 1 || princessStage() == 1 ? 300 : 50;
    }

    private int stage() {
        return switch (species()) {
            case "the_prince" -> 0;
            case "the_prince_teen" -> 1;
            case "the_prince_adult" -> 2;
            default -> -1;
        };
    }

    private int princessStage() {
        return switch (species()) {
            case "the_princess" -> 0;
            case "the_princess_teen" -> 1;
            case "the_princess_adult" -> 2;
            default -> -1;
        };
    }

    static void onVictimDeath(LivingDeathEvent event) {
        if (event.getSource().getEntity() instanceof RoyalChild child
                && event.getEntity() != child && child.level() instanceof ServerLevel) {
            child.kills = Math.min(1000, child.kills + 1);
        }
    }

    /** Teen and adult stages (3+ blocks wide) fly without pathfinding; the small stages keep vanilla flight paths. */
    @Override protected PathNavigation createNavigation(Level level) {
        return DirectFlight.bigFlier(this) ? new DirectFlight.Navigation(this, level, true) : new FlyingPathNavigation(this, level);
    }

    @Override public boolean isResting() { return waiting; }

    @Override protected InteractionResult mobInteract(Player player, InteractionHand hand) {
        var stack = player.getItemInHand(hand);
        if (stack.is(Items.DIAMOND_BLOCK) && (owner == null || owner.equals(player.getUUID()))) {
            if (level() instanceof ServerLevel server) {
                if (owner == null) owner = player.getUUID();
                stack.consume(1, player);
                heal(getMaxHealth());
                if (stage() == 0 || stage() == 1 || princessStage() == 0 || princessStage() == 1) {
                    // Each diamond block advances exactly one Prince stage.
                    kills = 1000;
                    feedings = 1000;
                    days = 1000;
                } else if (stage() == 2 || princessStage() == 2) {
                    ascensionReady = true;
                }
                server.sendParticles(ParticleTypes.HEART, getX(), getEyeY(), getZ(), 9, .2, .2, .2, .02);
            }
            return InteractionResult.SUCCESS;
        }
        if (player.getUUID().equals(owner) && stack.is(Items.BEEF)) {
            if (level() instanceof ServerLevel) {
                heal(80);
                feedings = Math.min(1000, feedings + 1);
                stack.consume(1, player);
            }
            return InteractionResult.SUCCESS;
        }
        if (player.getUUID().equals(owner) && stack.is(Items.FLINT_AND_STEEL)) {
            if (level() instanceof ServerLevel) {
                fireEnabled = !fireEnabled;
                player.sendSystemMessage(net.minecraft.network.chat.Component.translatable(
                    fireEnabled ? "message.orespawn.royal_fire_on" : "message.orespawn.royal_fire_off"));
            }
            return InteractionResult.SUCCESS;
        }
        if (player.getUUID().equals(owner) && stack.isEmpty()) {
            if (level() instanceof ServerLevel) {
                waiting = !waiting;
                setTarget(null);
                getNavigation().stop();
            }
            return InteractionResult.SUCCESS;
        }
        return super.mobInteract(player, hand);
    }

    @Override public boolean canAttack(LivingEntity other) {
        if (owner != null && (other instanceof Player || other instanceof RoyalChild child && owner.equals(child.owner))) return false;
        return super.canAttack(other);
    }

    @Override protected void registerGoals() {
        goalSelector.addGoal(1, new Goal() {
            { setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK, Flag.JUMP)); }
            public boolean canUse() { return waiting; }
            public void start() { getNavigation().stop(); }
        });
        goalSelector.addGoal(2, new Goal() {
            Player leader;
            { setFlags(EnumSet.of(Flag.MOVE)); }
            public boolean canUse() {
                leader = owner == null ? null : level().getPlayerByUUID(owner);
                return leader != null && !waiting && distanceToSqr(leader) > 100;
            }
            public boolean canContinueToUse() {
                return leader != null && leader.isAlive() && leader.level() == level() && !waiting && distanceToSqr(leader) > 6;
            }
            public void tick() { if (tickCount % 5 == 0 || getNavigation().isDone()) getNavigation().moveTo(leader, 1.25); }
            public void stop() { leader = null; getNavigation().stop(); }
        });
        goalSelector.addGoal(3, new MeleeAttackGoal(this, 1.0, true));
        goalSelector.addGoal(5, DirectFlight.bigFlier(this) ? DirectFlight.Wander.flying(this, .8, 10, 2, 8) : new WaterAvoidingRandomFlyingGoal(this, .8));
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 8));
        targetSelector.addGoal(1, new HurtByTargetGoal(this));
    }

    @Override protected void customServerAiStep(ServerLevel server) {
        super.customServerAiStep(server);
        long today = server.getOverworldClockTime() / 24000L;
        if (lastObservedDay >= 0 && today > lastObservedDay) {
            days = (int)Math.min(1000L, days + Math.min(today - lastObservedDay, 1000L));
        }
        lastObservedDay = today;
        if (stage() == 0 && kills > 25 && feedings > 10 && days > 10) {
            grow(server, "the_prince_teen");
            return;
        }
        if (stage() == 1 && kills > 25 && days > 10) {
            grow(server, "the_prince_adult");
            return;
        }
        if (princessStage() == 0 && kills > 15 && feedings > 8 && days > 8) {
            grow(server, "the_princess_teen");
            return;
        }
        if (princessStage() == 1 && kills > 20 && days > 8) {
            grow(server, "the_princess_adult");
            return;
        }
        if (stage() == 2 || princessStage() == 2) {
            // Original FullPowerKingEnable stage: twelve days when tamed and idle,
            // or immediately after feeding a diamond block to the adult.
            if (owner != null && getTarget() == null && getVehicle() == null
                    && server.getDifficulty() != net.minecraft.world.Difficulty.PEACEFUL)
                ascensionTicks++;
            if (ascensionReady || ascensionTicks > 288000) {
                if (stage() == 2) becomeKing(server);
                else becomeQueen(server);
                return;
            }
        }
        if (fireCooldown > 0) fireCooldown--;
        if (waiting || owner == null) return;
        Player player = server.getPlayerByUUID(owner);
        if (player == null || player.level() != server) return;
        LivingEntity attacker = player.getLastHurtByMob();
        if (attacker == null || !attacker.isAlive() || !canAttack(attacker) || distanceToSqr(attacker) > 1024) return;
        setTarget(attacker);
        if (!fireEnabled || fireCooldown > 0 || !hasLineOfSight(attacker) || distanceToSqr(attacker) < 16) return;
        var direction = attacker.getEyePosition().subtract(getEyePosition()).normalize();
        var shot = new SmallFireball(server, this, direction);
        shot.setPos(getEyePosition().add(direction.scale(.8)));
        server.addFreshEntity(shot);
        fireCooldown = stage() == 2 || princessStage() == 2 ? 35
            : stage() == 1 || princessStage() == 1 ? 50 : 65;
    }

    private void grow(ServerLevel server, String nextType) {
        var grown = (RoyalChild)Creatures.SPECIES.get(nextType).type().get().create(server, EntitySpawnReason.TRIGGERED);
        if (grown == null) return;
        grown.snapTo(position());
        grown.setYRot(getYRot());
        grown.owner = owner;
        grown.waiting = waiting;
        grown.fireEnabled = fireEnabled;
        grown.lastObservedDay = server.getOverworldClockTime() / 24000L;
        grown.setCustomName(getCustomName());
        grown.setCustomNameVisible(isCustomNameVisible());
        for (String tag : entityTags()) grown.addTag(tag);
        grown.setHealth(Math.max(1, grown.getMaxHealth() * getHealth() / getMaxHealth()));
        if (!server.addFreshEntity(grown)) return;
        server.sendParticles(ParticleTypes.HAPPY_VILLAGER, getX(), getEyeY(), getZ(), 35, 1, 1, 1, .06);
        discard();
    }

    private void becomeKing(ServerLevel server) {
        var king = (TheKing)Creatures.SPECIES.get("the_king").type().get().create(server, EntitySpawnReason.TRIGGERED);
        if (king == null) return;
        king.snapTo(position());
        king.setYRot(getYRot());
        king.ascend(owner);
        for (String tag : entityTags()) king.addTag(tag);
        if (!server.addFreshEntity(king)) return;
        server.sendParticles(ParticleTypes.HAPPY_VILLAGER, getX(), getEyeY(), getZ(), 80, 3, 3, 3, .1);
        discard();
    }

    private void becomeQueen(ServerLevel server) {
        var queen = (TheQueen)Creatures.SPECIES.get("the_queen").type().get().create(server, EntitySpawnReason.TRIGGERED);
        if (queen == null) return;
        queen.snapTo(position());
        queen.setYRot(getYRot());
        queen.ascend(owner);
        for (String tag : entityTags()) queen.addTag(tag);
        if (!server.addFreshEntity(queen)) return;
        server.sendParticles(ParticleTypes.HEART, getX(), getEyeY(), getZ(), 80, 3, 3, 3, .1);
        discard();
    }

    @Override protected void addAdditionalSaveData(ValueOutput out) {
        super.addAdditionalSaveData(out);
        if (owner != null) out.putString("RoyalOwner", owner.toString());
        out.putBoolean("RoyalWaiting", waiting);
        out.putInt("RoyalFireCooldown", fireCooldown);
        out.putBoolean("RoyalFireEnabled", fireEnabled);
        out.putInt("RoyalKills", kills);
        out.putInt("RoyalFeedings", feedings);
        out.putInt("RoyalDays", days);
        out.putLong("RoyalLastObservedDay", lastObservedDay);
        out.putInt("RoyalAscensionTicks", ascensionTicks);
        out.putBoolean("RoyalAscensionReady", ascensionReady);
    }

    @Override protected void readAdditionalSaveData(ValueInput in) {
        super.readAdditionalSaveData(in);
        try { owner = UUID.fromString(in.getStringOr("RoyalOwner", "")); }
        catch (IllegalArgumentException ignored) { owner = null; }
        waiting = in.getBooleanOr("RoyalWaiting", false);
        fireCooldown = in.getIntOr("RoyalFireCooldown", 0);
        fireEnabled = in.getBooleanOr("RoyalFireEnabled", true);
        kills = Math.max(0, in.getIntOr("RoyalKills", 0));
        feedings = Math.max(0, in.getIntOr("RoyalFeedings", 0));
        days = Math.max(0, in.getIntOr("RoyalDays", 0));
        lastObservedDay = in.getLongOr("RoyalLastObservedDay", -1);
        ascensionTicks = Math.max(0, in.getIntOr("RoyalAscensionTicks", 0));
        ascensionReady = in.getBooleanOr("RoyalAscensionReady", false);
    }
}
