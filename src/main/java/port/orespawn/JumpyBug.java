package port.orespawn;

import java.util.Comparator;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.BossEvent;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;

/** The classic Trooper Bug, named Jumpy Bug in game, summons Spit Bugs while hunting. */
final class JumpyBug extends FlyingBoss {
    private int leapCooldown = 45;
    private int summonCooldown = 100;
    private boolean leaping;

    /** Prey for the bug swarm: no creative/spectator players, armor stands or fellow bugs. */
    static boolean isPrey(Mob hunter, LivingEntity e) {
        return e != hunter && e.isAlive() && e.attackable()
            && EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(e)
            && !(e instanceof JumpyBug) && !(e instanceof SpitBug) && hunter.canAttack(e);
    }

    JumpyBug(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level, BossEvent.BossBarColor.GREEN);
        keepUnlessNatural = true;
        xpReward = 150;
    }

    @Override public int getMaxSpawnClusterSize() { return 1; }

    static boolean canSpawn(EntityType<Creatures.Creature> type, ServerLevelAccessor level,
            EntitySpawnReason reason, BlockPos pos, RandomSource random) {
        if (level.getDifficulty() == Difficulty.PEACEFUL) return false;
        if (reason != EntitySpawnReason.NATURAL) return true;
        return Mob.checkMobSpawnRules(type, level, reason, pos, random)
            && level.getEntitiesOfClass(JumpyBug.class, new AABB(pos).inflate(48)).isEmpty();
    }

    @Override protected void customServerAiStep(ServerLevel level) {
        super.customServerAiStep(level);
        if (tickCount % 150 == 0 && getHealth() < getMaxHealth()) heal(1);
        if (leapCooldown > 0) leapCooldown--;
        if (summonCooldown > 0) summonCooldown--;
        // A ~9 block leap would otherwise cost the bug ~6 HP of fall damage on every landing.
        if (leaping) {
            resetFallDistance();
            if (onGround() && getDeltaMovement().y <= 0) leaping = false;
        }
        LivingEntity target = getTarget();
        if (target != null && !isPrey(this, target)) {
            setTarget(null);
            target = null;
        }
        // Looking for prey scans a 59-block box: every 10 ticks, spread by entity id so a swarm doesn't search together.
        if (target == null && (tickCount + getId()) % 10 == 0) {
            target = level.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(28), e -> isPrey(this, e))
                .stream().min(Comparator.comparingDouble(this::distanceToSqr)).orElse(null);
            if (target != null) setTarget(target);
        }
        setAggressive(target != null && target.isAlive());
        if (target == null || !target.isAlive()) return;
        if (leapCooldown == 0 && onGround() && distanceToSqr(target) > 16 && distanceToSqr(target) < 400) {
            var horizontal = target.position().subtract(position()).multiply(1, 0, 1).normalize();
            setDeltaMovement(horizontal.x * .55, 1.25, horizontal.z * .55);
            leaping = true;
            leapCooldown = 55 + random.nextInt(35);
        }
        if (summonCooldown != 0 || distanceToSqr(target) > 625) return;
        summonCooldown = 80 + random.nextInt(60);
        if (level.getEntitiesOfClass(SpitBug.class, getBoundingBox().inflate(28)).size() >= 8) return;
        var minion = (SpitBug)Creatures.SPECIES.get("spit_bug").type().get().create(level, EntitySpawnReason.TRIGGERED);
        if (minion == null) return;
        double x = getX() + (random.nextDouble() - .5) * 5;
        double z = getZ() + (random.nextDouble() - .5) * 5;
        BlockPos ground = level.getHeightmapPos(net.minecraft.world.level.levelgen.Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
            BlockPos.containing(x, getY(), z));
        if (ground.getY() < getY() - 5 || ground.getY() > getY() + 5) return;
        minion.snapTo(ground.getX() + .5, ground.getY(), ground.getZ() + .5, random.nextFloat() * 360, 0);
        minion.setTarget(target);
        level.addFreshEntity(minion);
    }

    @Override protected void addAdditionalSaveData(ValueOutput out) {
        super.addAdditionalSaveData(out);
        out.putInt("LeapCooldown", leapCooldown);
        out.putInt("SummonCooldown", summonCooldown);
    }

    @Override protected void readAdditionalSaveData(ValueInput in) {
        super.readAdditionalSaveData(in);
        leapCooldown = Math.max(0, in.getIntOr("LeapCooldown", 45));
        summonCooldown = Math.max(0, in.getIntOr("SummonCooldown", 100));
    }
}
