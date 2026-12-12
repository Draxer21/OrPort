package port.orespawn;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.BossEvent;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomFlyingGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/** Crystal Dimension boss. Lifts a victim in a visible whirlwind, then hurls it away. */
final class Vortex extends FlyingBoss {
    private int windup;
    private int cycloneCooldown;
    private int meleeCooldown;

    Vortex(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level, BossEvent.BossBarColor.BLUE);
        moveControl = new FlyingMoveControl(this, 18, true);
        setNoGravity(true);
        keepUnlessNatural = true;
        xpReward = 100;
    }

    static boolean canSpawn(EntityType<Creatures.Creature> type, ServerLevelAccessor level,
            EntitySpawnReason reason, BlockPos pos, RandomSource random) {
        if (level.getDifficulty() == Difficulty.PEACEFUL) return false;
        if (reason != EntitySpawnReason.NATURAL && reason != EntitySpawnReason.CHUNK_GENERATION) return true;
        if (!level.getLevel().dimension().equals(Termite.CRYSTAL)
                || !level.getBlockState(pos.below()).isSolid()
                || !level.isEmptyBlock(pos) || !level.isEmptyBlock(pos.above())) return false;
        return level.getLevel().getEntitiesOfClass(Vortex.class, new AABB(pos).inflate(96)).isEmpty();
    }

    @Override public int getMaxSpawnClusterSize() { return 1; }

    @Override protected PathNavigation createNavigation(Level level) {
        return new DirectFlight.Navigation(this, level, true);
    }

    @Override protected void registerGoals() {
        goalSelector.addGoal(3, DirectFlight.Wander.flying(this, 1, 10, 3, 10));
        goalSelector.addGoal(4, new LookAtPlayerGoal(this, Player.class, 64));
        targetSelector.addGoal(1, new HurtByTargetGoal(this));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
        targetSelector.addGoal(3, new DirectFlight.CappedTarget<>(this, Mob.class, 48,
            (mob, level) -> mob != this && !(mob instanceof Vortex)));
    }

    @Override protected void customServerAiStep(ServerLevel level) {
        super.customServerAiStep(level);
        RoyalDrama.intro(level, this, "vortex", net.minecraft.sounds.SoundEvents.ENDER_DRAGON_FLAP);
        if (cycloneCooldown > 0) cycloneCooldown--;
        if (meleeCooldown > 0) meleeCooldown--;

        LivingEntity target = getTarget();
        if (target == null || !target.isAlive()) {
            windup = 0;
            setAggressive(false);
            return;
        }
        setAggressive(true);
        getLookControl().setLookAt(target);
        double distance = distanceToSqr(target);
        if (distance > 100 || Math.abs(getY() - target.getY()) > 10)
            getMoveControl().setWantedPosition(target.getX(), target.getY() + 5, target.getZ(), 1);
        else if (distance < 20 && cycloneCooldown > 0)
            getMoveControl().setWantedPosition(getX(), target.getY() + 7, getZ(), .6);

        if (distance < 9 && meleeCooldown == 0 && doHurtTarget(level, target)) meleeCooldown = 30;
        if (cycloneCooldown > 0 || distance > 24 * 24 || !hasLineOfSight(target)) {
            windup = 0;
            return;
        }
        windup++;
        if (windup % 4 == 0) {
            Vec3 toward = position().subtract(target.position());
            Vec3 drift = toward.lengthSqr() > .01 ? toward.normalize().scale(.12) : Vec3.ZERO;
            Vec3 old = target.getDeltaMovement();
            target.setDeltaMovement(old.x * .65 + drift.x, Math.min(.48, old.y + .24), old.z * .65 + drift.z);
            target.hurtMarked = true;
            level.sendParticles(ParticleTypes.CLOUD, target.getX(), target.getY() + .6, target.getZ(),
                9, 1.5, .3, 1.5, .03);
        }
        if (windup >= 48) {
            Vec3 away = target.position().subtract(position());
            if (away.horizontalDistanceSqr() < .01) away = new Vec3(1, 0, 0);
            away = away.multiply(1, 0, 1).normalize();
            target.setDeltaMovement(away.x * 1.25, .95, away.z * 1.25);
            target.hurtMarked = true;
            level.sendParticles(ParticleTypes.CLOUD, target.getX(), target.getY(), target.getZ(),
                32, 2, 2, 2, .15);
            windup = 0;
            cycloneCooldown = 70;
        }
    }

    @Override protected void addAdditionalSaveData(ValueOutput out) {
        super.addAdditionalSaveData(out);
        out.putInt("VortexCycloneCooldown", cycloneCooldown);
    }

    @Override protected void readAdditionalSaveData(ValueInput in) {
        super.readAdditionalSaveData(in);
        setNoGravity(true);
        cycloneCooldown = Math.max(0, in.getIntOr("VortexCycloneCooldown", 0));
    }
}
