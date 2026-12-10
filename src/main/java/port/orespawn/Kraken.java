package port.orespawn;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;

final class Kraken extends FlyingBoss {
    private int life = 3600;
    private int weatherCooldown = 10;
    private int damageCooldown;
    private int grabCooldown;
    private boolean provoked;
    private boolean calledHelp;
    private Vec3 destination;

    Kraken(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level, BossEvent.BossBarColor.PURPLE);
        xpReward = 500;
        setNoGravity(true);
    }

    /** Moves itself in customServerAiStep; no path search at all. */
    @Override protected net.minecraft.world.entity.ai.navigation.PathNavigation createNavigation(Level level) {
        return new DirectFlight.Navigation(this, level, true);
    }

    @Override protected void registerGoals() {
        targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, true));
        targetSelector.addGoal(2, new DirectFlight.CappedTarget<>(this, Mob.class, 46,
            (mob, level) -> !(mob instanceof Kraken || mob instanceof AttackSquid)));
    }

    static void arrive(ServerLevel level, LivingEntity source, int count, int radius) {
        for (int i = 0; i < count; i++) {
            var kraken = Creatures.SPECIES.get("kraken").type().get().create(level, EntitySpawnReason.TRIGGERED);
            if (kraken == null) continue;
            var random = source.getRandom();
            kraken.snapTo(source.getX() + random.nextInt(radius) - random.nextInt(radius),
                Math.clamp(170, level.getMinY(), level.getMaxY() - 15),
                source.getZ() + random.nextInt(radius) - random.nextInt(radius), random.nextFloat() * 360, 0);
            level.addFreshEntity(kraken);
        }
    }

    @Override protected void customServerAiStep(ServerLevel level) {
        super.customServerAiStep(level);
        RoyalDrama.intro(level, this, "kraken", net.minecraft.sounds.SoundEvents.ELDER_GUARDIAN_CURSE);
        if (life > 0) life--;
        if (damageCooldown > 0) damageCooldown--;
        if (grabCooldown > 0) grabCooldown--;
        if (--weatherCooldown <= 0) {
            weatherCooldown = 100;
            if (level.canHaveWeather()) level.getServer().setWeatherParameters(0, 300, true, true);
        }
        if (random.nextInt(400) == 0) {
            var bolt = net.minecraft.world.entity.EntityTypes.LIGHTNING_BOLT.create(level, EntitySpawnReason.TRIGGERED);
            if (bolt != null) {
                bolt.snapTo(getX(), getY() - 16, getZ(), 0, 0);
                level.addFreshEntity(bolt);
            }
        }
        var victim = getFirstPassenger();
        var target = getTarget();
        if (victim != null) {
            destination = position().add(0, 12, 0);
            if (random.nextInt(50) == 0) doHurtTarget(level, victim);
            if (!victim.isAlive() || getY() > 190 || random.nextInt(250) == 0) release();
        } else if (life <= 0 || getHealth() < getMaxHealth() / 4) {
            destination = position().add(0, 20, 0);
            if (provoked && !calledHelp && getY() > 130 && getHealth() < getMaxHealth() / 8) {
                calledHelp = true;
                arrive(level, this, 10, 10);
            }
            if (life <= 0 && getY() > 180 && !isPersistenceRequired()) { discard(); return; }
        } else if (target != null && target.isAlive() && !target.isPassenger()) {
            destination = target.position().add(0, 15, 0);
            if (grabCooldown == 0 && position().distanceToSqr(destination) < 30 && hasLineOfSight(target))
                target.startRiding(this, true, false);
        } else if (destination == null || position().distanceToSqr(destination) < 9 || tickCount % 100 == 0) {
            int x = getBlockX() + random.nextInt(33) - 16, z = getBlockZ() + random.nextInt(33) - 16;
            destination = new Vec3(x, level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x, z) + 20, z);
        }
        setAggressive(isVehicle());
        if (destination != null) {
            Vec3 delta = destination.subtract(position());
            Vec3 motion = getDeltaMovement().scale(0.75).add(delta.normalize().scale(0.24));
            setDeltaMovement(motion);
            if (motion.horizontalDistanceSqr() > 0.001)
                setYRot((float)Math.toDegrees(Math.atan2(-motion.x, motion.z)));
        }
    }

    @Override public Vec3 getPassengerRidingPosition(Entity passenger) {
        return position().add(0, -15, 0);
    }

    @Override public Vec3 getDismountLocationForPassenger(LivingEntity passenger) {
        return getPassengerRidingPosition(passenger);
    }

    @Override public boolean removeWhenFarAway(double distance) {
        return life <= 0 || (getY() > 150 && getHealth() < getMaxHealth() / 2);
    }

    private void release() {
        ejectPassengers();
        grabCooldown = 40;
        setAggressive(false);
    }

    @Override public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
        if (source.is(DamageTypes.LIGHTNING_BOLT) || (damageCooldown > 0 && !source.is(DamageTypes.GENERIC_KILL))) return false;
        if (!super.hurtServer(level, source, amount)) return false;
        damageCooldown = 30;
        if (source.getEntity() instanceof Player player) { provoked = true; setTarget(player); }
        if (isVehicle() && random.nextBoolean()) release();
        return true;
    }

    @Override protected void addAdditionalSaveData(ValueOutput out) {
        super.addAdditionalSaveData(out);
        out.putInt("KrakenLife", life);
        out.putBoolean("KrakenProvoked", provoked);
        out.putBoolean("KrakenCalledHelp", calledHelp);
    }

    @Override protected void readAdditionalSaveData(ValueInput in) {
        super.readAdditionalSaveData(in);
        life = in.getIntOr("KrakenLife", 3600);
        provoked = in.getBooleanOr("KrakenProvoked", false);
        calledHelp = in.getBooleanOr("KrakenCalledHelp", false);
    }
}
