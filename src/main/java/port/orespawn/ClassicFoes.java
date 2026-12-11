package port.orespawn;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.function.Predicate;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.entity.SpawnerBlockEntity;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/**
 * Classic hostiles and odd fliers of OreSpawn 1.7.10, each copied from its own class: Bee, Cloud Shark, Rotator, Skate,
 * Ghost, Ghost Pumpkin Skelly, Fairy, Criminal (BandP) and the Easter Bunny.
 */
final class ClassicFoes {
    private ClassicFoes() {}

    static boolean handles(String id) {
        return switch (id) {
            case "bee", "cloud_shark", "rotator", "skate", "ghost", "ghost_skelly", "fairy", "criminal", "easter_bunny" -> true;
            default -> false;
        };
    }

    static EntityType.EntityFactory<Creatures.Creature> factory(String id) {
        return switch (id) {
            case "bee" -> Bee::new;
            case "cloud_shark" -> CloudShark::new;
            case "rotator" -> Rotator::new;
            case "skate" -> Skate::new;
            case "ghost", "ghost_skelly" -> Spook::new;
            case "fairy" -> Fairy::new;
            case "criminal" -> Criminal::new;
            case "easter_bunny" -> EasterBunny::new;
            default -> throw new IllegalArgumentException(id);
        };
    }

    /** The spawn list each one was added to in the classic (ambient for most, as the mod did). */
    static MobCategory category(String id) {
        return switch (id) {
            case "bee", "cloud_shark", "ghost", "ghost_skelly", "fairy", "criminal", "easter_bunny" -> MobCategory.AMBIENT;
            case "rotator" -> MobCategory.MONSTER;
            case "skate" -> MobCategory.WATER_CREATURE;
            default -> null;
        };
    }

    static int xp(String id) {
        return switch (id) {
            case "bee" -> 25; case "cloud_shark", "ghost", "easter_bunny" -> 5; case "rotator" -> 35; case "skate", "ghost_skelly" -> 10;
            case "criminal" -> 1000; default -> 0;
        };
    }

    /** MobStats.defense of the classic, and the fixed armour of the fairy. */
    static double armor(String id) {
        return switch (id) { case "bee", "cloud_shark" -> 5; case "rotator" -> 8; case "skate", "fairy" -> 4; case "criminal" -> 18; default -> -1; };
    }

    private static SoundEvent sound(String name) { return ClassicMobs.sound(name); }
    private static SoundEvent orespawn(String name) {
        return BuiltInRegistries.SOUND_EVENT.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("orespawn", name));
    }
    private static boolean creative(LivingEntity e) { return e instanceof Player p && (p.isCreative() || p.isSpectator()); }
    private static boolean villager(LivingEntity e) { return BuiltInRegistries.ENTITY_TYPE.getKey(e.getType()).getPath().equals("villager"); }
    private static boolean nearSpawner(ServerLevelAccessor level, BlockPos pos, int reach, int up) {
        for (BlockPos near : BlockPos.betweenClosed(pos.offset(-reach, 0, -reach), pos.offset(reach - 1, up, reach - 1)))
            if (level.getBlockEntity(near) instanceof SpawnerBlockEntity) return true;
        return false;
    }
    private static boolean airAbove(ServerLevelAccessor level, BlockPos pos, int r, int from, int to) {
        for (int k = -r; k <= r; k++) for (int j = -r; j <= r; j++) for (int i = from; i < to; i++)
            if (!level.isEmptyBlock(pos.offset(j, i, k))) return false;
        return true;
    }
    private static boolean alone(ServerLevelAccessor level, EntityType<?> type, BlockPos pos, double h, double v) {
        return level.getEntitiesOfClass(Entity.class, new AABB(pos).inflate(h, v, h), e -> e.getType() == type).isEmpty();
    }

    /** getCanSpawnHere of each classic class. */
    static boolean canSpawn(EntityType<Creatures.Creature> type, ServerLevelAccessor level, EntitySpawnReason reason, BlockPos pos, RandomSource random) {
        if (reason == EntitySpawnReason.SPAWNER || reason == EntitySpawnReason.COMMAND) return true;
        String id = BuiltInRegistries.ENTITY_TYPE.getKey(type).getPath();
        boolean day = level.getLevel().isBrightOutside();
        return switch (id) {
            case "bee" -> level.getLevel().dimension().equals(TravelAnt.DANGER) || nearSpawner(level, pos, 2, 4)
                || airAbove(level, pos, 1, 1, 5) && pos.getY() >= 50 && day;
            case "cloud_shark" -> true;
            case "rotator" -> nearSpawner(level, pos, 2, 3) || Monster.isDarkEnoughToSpawn(level, pos, random) && airAbove(level, pos, 1, 1, 3) && !day;
            case "skate" -> pos.getY() >= 50 && day && random.nextInt(30) == 1
                && level.getEntitiesOfClass(Entity.class, new AABB(pos).inflate(16, 8, 16), e -> e.getType() == type).size() <= 6;
            case "ghost", "ghost_skelly" -> nearSpawner(level, pos, 2, 4) || !day;
            case "fairy" -> {
                int air = 0;
                for (int k = -1; k <= 1; k++) for (int j = -1; j <= 1; j++) if (level.isEmptyBlock(pos.offset(j, 0, k))) air++;
                yield air >= 6 && pos.getY() >= 50;
            }
            // The classic asked for y >= 100 and a villager within 36 blocks, which made it rare outside the village dimension.
            case "criminal" -> nearSpawner(level, pos, 3, 4) || day && pos.getY() >= 100 && alone(level, type, pos, 32, 12)
                && !level.getEntitiesOfClass(LivingEntity.class, new AABB(pos).inflate(36, 12, 36), ClassicFoes::villager).isEmpty();
            // Only on the classic's Easter (April 20, the date OreSpawnMain checked), on the surface, by day, one per area.
            case "easter_bunny" -> {
                var today = java.time.LocalDate.now();
                yield today.getMonthValue() == 4 && today.getDayOfMonth() == 20 && pos.getY() >= 50 && day && alone(level, type, pos, 32, 8);
            }
            default -> true;
        };
    }

    // ---------------------------------------------------------------------------------------------------------------

    /**
     * The classic flight of the Bee, Cloud Shark, Rotator, Fairy and the ghosts: steer towards a block, pick a new free
     * one in sight when there (or now and then), and damp the fall so the steering keeps them up.
     */
    abstract static class Flier extends Creatures.Creature {
        BlockPos flightTarget;
        Flier(EntityType<? extends PathfinderMob> type, Level level) { super(type, level); xpReward = xp(species()); }
        double damping() { return 0.6; }
        @Override public void tick() {
            super.tick();
            var m = getDeltaMovement();
            setDeltaMovement(m.x, m.y * damping(), m.z);
            resetFallDistance();
        }
        boolean canSee(BlockPos to, double eye) {
            var from = new Vec3(getX(), getY() + eye, getZ());
            return level().clip(new ClipContext(from, Vec3.atLowerCornerOf(to), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this)).getType() == HitResult.Type.MISS;
        }
        /** Up to {@code tries} random spots {@code min..min+spread-1} away on each axis, {@code up} more or less in height. */
        void pickSpot(ServerLevel level, int min, int spread, int upRandom, int upOffset, int tries, double eye) {
            for (; tries > 0; tries--) {
                int dx = random.nextInt(spread) + min, dz = random.nextInt(spread) + min;
                if (random.nextBoolean()) dz = -dz;
                if (random.nextBoolean()) dx = -dx;
                var spot = BlockPos.containing(getX() + dx, getY() + random.nextInt(upRandom) + upOffset, getZ() + dz);
                if (level.isEmptyBlock(spot) && canSee(spot, eye)) { flightTarget = spot; return; }
            }
        }
        void steer(double horizontal, double horizontalRate, double verticalRate, float turn) {
            double vx = flightTarget.getX() + 0.5 - getX(), vy = flightTarget.getY() + 0.1 - getY(), vz = flightTarget.getZ() + 0.5 - getZ();
            var m = getDeltaMovement();
            setDeltaMovement(m.x + (Math.signum(vx) * horizontal - m.x) * horizontalRate, m.y + (Math.signum(vy) * 0.7 - m.y) * verticalRate,
                m.z + (Math.signum(vz) * horizontal - m.z) * horizontalRate);
            m = getDeltaMovement();
            float heading = (float)(Math.atan2(m.z, m.x) * 180 / Math.PI) - 90;
            setYRot(getYRot() + Mth.wrapDegrees(heading - getYRot()) / turn);
            yBodyRot = getYRot();
        }
        LivingEntity nearestTarget(double h, double v, Predicate<LivingEntity> wanted) {
            if (level().getDifficulty() == Difficulty.PEACEFUL && !(this instanceof Fairy)) return null;
            return ClassicCritters.closest(this, getBoundingBox().inflate(h, v, h), wanted);
        }
        void goAt(Entity e, double up) { flightTarget = BlockPos.containing(e.getX(), e.getY() + up, e.getZ()); }
        @Override public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            boolean hurt = super.hurtServer(level, source, amount);
            if (source.getEntity() instanceof LivingEntity attacker && flightTarget != null) onAttacked(attacker);
            return hurt;
        }
        void onAttacked(LivingEntity attacker) { goAt(attacker, 0); }
    }

    /**
     * Bee: the giant bee of the jungles and taigas. It roams 4 to 12 blocks at a time (and moves on when stuck), and
     * every 15 ticks or so chases its last attacker or the nearest player, villager or girl/boyfriend that is not in the
     * water, stinging within four blocks (12 damage, and poison one time in three). In the water it stings itself.
     */
    static final class Bee extends Flier implements ClassicCritters.Animated {
        private static final EntityDataAccessor<Integer> ATTACKING = SynchedEntityData.defineId(Bee.class, EntityDataSerializers.INT);
        private int stuck, lastX, lastZ;
        private LivingEntity revenge;
        Bee(EntityType<? extends PathfinderMob> type, Level level) { super(type, level); }
        @Override protected void defineSynchedData(SynchedEntityData.Builder builder) { super.defineSynchedData(builder); builder.define(ATTACKING, 0); }
        @Override public int activity() { return entityData.get(ATTACKING); }
        @Override protected void registerGoals() {}
        private boolean prey(LivingEntity e) {
            if (e.isInWater()) return false;
            if (e instanceof Player) return !creative(e);
            return villager(e) || ClassicCritters.isSpecies(e, "girlfriend", "boyfriend");
        }
        private void sting(ServerLevel level, Entity victim) {
            float damage = (float)getAttributeValue(net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);
            victim.hurtServer(level, damageSources().mobAttack(this), damage);
            if (random.nextInt(3) == 1 && victim instanceof LivingEntity living) living.addEffect(new MobEffectInstance(MobEffects.POISON, 50, 0), this);
        }
        @Override public void tick() {
            super.tick();
            if (level() instanceof ServerLevel level && isInWater() && random.nextInt(4) == 1) sting(level, this);
        }
        @Override protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            if ((int)getX() == lastX && (int)getZ() == lastZ) stuck++;
            else { stuck = 0; lastX = (int)getX(); lastZ = (int)getZ(); }
            if (flightTarget == null) flightTarget = blockPosition();
            if (stuck > 50 || random.nextInt(300) == 0 || flightTarget.closerToCenterThan(position(), 2.1)) {
                stuck = 0;
                pickSpot(level, 4, 9, 6, -3, 50, 0.75);
            } else if (random.nextInt(15) == 0) {
                if (revenge != null && !revenge.isAlive()) revenge = null;
                var e = revenge != null ? revenge : nearestTarget(10, 6, this::prey);
                if (e != null) {
                    entityData.set(ATTACKING, 1);
                    goAt(e, 1);
                    if (distanceToSqr(e) < 16) sting(level, e);
                } else entityData.set(ATTACKING, 0);
            }
            steer(0.5, 0.3, 0.2, 4);
        }
        @Override void onAttacked(LivingEntity attacker) { revenge = attacker; goAt(attacker, 0); }
        @Override public boolean removeWhenFarAway(double distance) { return true; }
        @Override protected SoundEvent getAmbientSound() { return sound("beebuzz"); }
        @Override protected SoundEvent getHurtSound(DamageSource source) { return sound("dragonfly_hurt"); }
        @Override protected SoundEvent getDeathSound() { return orespawn("entity.alosaurus.death"); }
        @Override protected float getSoundVolume() { return 0.25f; }
    }

    /**
     * Cloud Shark: swims through the island sky between heights 120 and 140, 8 to 17 blocks a leg, and one time in nine
     * goes for the nearest player, butterfly, bird, mosquito, firefly, gold fish or cliff racer within 12 blocks, biting
     * within three. Leaves at night.
     */
    static final class CloudShark extends Flier {
        CloudShark(EntityType<? extends PathfinderMob> type, Level level) { super(type, level); }
        @Override protected void registerGoals() {}
        private boolean prey(LivingEntity e) {
            if (e instanceof Player) return !creative(e);
            return ClassicCritters.isSpecies(e, "butterfly", "bird", "mosquito", "firefly", "goldfish", "cliff_racer");
        }
        @Override public boolean canBreatheUnderwater() { return true; }
        @Override protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            if (flightTarget == null) flightTarget = blockPosition();
            int updown = getY() < 120 ? 2 : getY() > 140 ? -2 : 0;
            if (random.nextInt(300) == 0 || flightTarget.closerToCenterThan(position(), 2.1)) pickSpot(level, 8, 10, 5, -2 + updown, 50, 0.75);
            if (random.nextInt(9) == 2) {
                var e = nearestTarget(12, 10, this::prey);
                if (e != null) {
                    goAt(e, 0);
                    if (distanceToSqr(e) < 9) doHurtTarget(level, e);
                }
            }
            steer(0.5, 0.3, 0.2, 4);
        }
        @Override public boolean removeWhenFarAway(double distance) { return !level().isBrightOutside() && super.removeWhenFarAway(distance); }
        @Override protected SoundEvent getAmbientSound() { return SoundEvents.GENERIC_SPLASH; }
        @Override protected SoundEvent getHurtSound(DamageSource source) { return sound("little_splat"); }
        @Override protected SoundEvent getDeathSound() { return orespawn("entity.misc.big_splat"); }
        @Override protected float getSoundVolume() { return 0.25f; }
    }

    /**
     * Rotator: the spinning crystal rings of the Crystal dimension's nights. It circles its prey 2.5 blocks to the side
     * and strikes within three, ignores arrows, cannot burn, and spits sparks at whatever it is fighting. Unless it came
     * from a spawner (or is fighting) it may fade away by day.
     */
    static final class Rotator extends Flier {
        private boolean spawnered, fighting;
        Rotator(EntityType<? extends PathfinderMob> type, Level level) { super(type, level); }
        @Override protected void registerGoals() {}
        private boolean prey(LivingEntity e) {
            if (e instanceof Player) return !creative(e);
            if (!(e instanceof Mob)) return false;
            return !ClassicCritters.isSpecies(e, "termite", "vortex", "rotator", "dungeon_beast", "peacock", "crystal_cow", "irukandji", "skate",
                "whale", "flounder", "crystal_urchin", "terrible_terror", "lurking_terror", "cloud_shark", "mothra", "bee", "mantis");
        }
        @Override public void tick() {
            super.tick();
            if (level().isClientSide()) {
                if (random.nextInt(10) == 1) level().addParticle(ParticleTypes.FIREWORK, getX(), getY() + 1.4, getZ(),
                    (random.nextFloat() - random.nextFloat()) / 4, (random.nextFloat() - random.nextFloat()) / 4, (random.nextFloat() - random.nextFloat()) / 4);
                return;
            }
            var e = nearestTarget(12, 10, this::prey);
            fighting = e != null;
            if (e != null && level() instanceof ServerLevel server) {
                double a = Math.atan2(e.getZ() - getZ(), e.getX() - getX());
                server.sendParticles(ParticleTypes.FIREWORK, getX(), getY() + 1.4, getZ(), 0, Math.cos(a), (e.getY() - getY()) / 10, Math.sin(a), 1);
            }
            if (isPersistenceRequired() || fighting || spawnered) return;
            if (level().isBrightOutside() && random.nextInt(400) == 1) discard();
        }
        @Override protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            if (flightTarget == null) flightTarget = blockPosition();
            LivingEntity e;
            if (random.nextInt(300) == 0 || flightTarget.closerToCenterThan(position(), 2.1)) pickSpot(level, 8, 10, 6, -3, 50, 0.75);
            else if (random.nextInt(9) == 2 && (e = nearestTarget(12, 10, this::prey)) != null) {
                double a = Math.atan2(e.getZ() - getZ(), e.getX() - getX()) + Math.PI / 2;
                flightTarget = BlockPos.containing(e.getX() + 2.5 * Math.cos(a), e.getY(), e.getZ() + 2.5 * Math.sin(a));
                if (distanceToSqr(e) < 9) doHurtTarget(level, e);
            }
            steer(0.4, 0.2, 0.2, 4);
        }
        @Override public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            if (source.getDirectEntity() instanceof AbstractArrow) return false;
            return super.hurtServer(level, source, amount);
        }
        @Override public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, net.minecraft.world.DifficultyInstance difficulty, EntitySpawnReason reason, SpawnGroupData data) {
            if (reason == EntitySpawnReason.SPAWNER) spawnered = true;
            return super.finalizeSpawn(level, difficulty, reason, data);
        }
        @Override public boolean removeWhenFarAway(double distance) { return !fighting && !spawnered && super.removeWhenFarAway(distance); }
        @Override protected void addAdditionalSaveData(ValueOutput out) { super.addAdditionalSaveData(out); out.putBoolean("Spawnered", spawnered); }
        @Override protected void readAdditionalSaveData(ValueInput in) { super.readAdditionalSaveData(in); spawnered = in.getBooleanOr("Spawnered", false); }
        @Override protected SoundEvent getAmbientSound() { return null; }
        @Override protected SoundEvent getHurtSound(DamageSource source) { return sound("glasshit"); }
        @Override protected SoundEvent getDeathSound() { return sound("glassdead"); }
        @Override protected float getSoundVolume() { return 0.75f; }
    }

    /**
     * Skate: a flat ray of the Crystal seas that bites players. Out of the water it looks for water up to eleven blocks
     * away and dries out if there is none; one time in eight it goes for a player within ten blocks and bites within two.
     */
    static final class Skate extends Creatures.Creature implements ClassicCritters.Animated {
        private static final EntityDataAccessor<Integer> ATTACKING = SynchedEntityData.defineId(Skate.class, EntityDataSerializers.INT);
        Skate(EntityType<? extends PathfinderMob> type, Level level) { super(type, level); xpReward = xp(species()); }
        @Override protected void defineSynchedData(SynchedEntityData.Builder builder) { super.defineSynchedData(builder); builder.define(ATTACKING, 0); }
        @Override public int activity() { return entityData.get(ATTACKING); }
        @Override public boolean canBreatheUnderwater() { return true; }
        @Override protected net.minecraft.world.entity.ai.navigation.PathNavigation createNavigation(Level level) {
            var navigation = new net.minecraft.world.entity.ai.navigation.GroundPathNavigation(this, level);
            navigation.setCanFloat(true);
            return navigation;
        }
        @Override protected void registerGoals() {
            goalSelector.addGoal(0, new FloatGoal(this));
            goalSelector.addGoal(1, new RandomStrollGoal(this, 1.0));
            goalSelector.addGoal(2, new LookAtPlayerGoal(this, Player.class, 8));
            goalSelector.addGoal(3, new RandomLookAroundGoal(this));
            targetSelector.addGoal(1, new HurtByTargetGoal(this, Skate.class));
        }
        @Override protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            if (!isInWater() && random.nextInt(10) == 0) {
                var water = ClassicCritters.nearest(this, BlockPos.containing(getX(), getY() - 1, getZ()), 11, 5, 5,
                    pos -> level.getFluidState(pos).is(FluidTags.WATER));
                if (water != null) getNavigation().moveTo(water.getX(), water.getY() - 1, water.getZ(), 1.33);
                else {
                    if (random.nextInt(25) == 1) setHealth(getHealth() - 1);
                    if (getHealth() <= 0) { discard(); return; }
                }
            }
            if (random.nextInt(8) == 1) {
                LivingEntity e = getTarget() != null && getTarget().isAlive() ? getTarget() : null;
                if (e == null) {
                    setTarget(null);
                    if (level.getDifficulty() != Difficulty.PEACEFUL)
                        e = ClassicCritters.closest(this, getBoundingBox().inflate(10, 4, 10), p -> p instanceof Player && !creative(p));
                }
                if (e != null) {
                    if (distanceToSqr(e) < 4) {
                        entityData.set(ATTACKING, 1);
                        if (random.nextInt(4) == 0 || random.nextInt(5) == 1) doHurtTarget(level, e);
                    } else getNavigation().moveTo(e, 1.2);
                } else entityData.set(ATTACKING, 0);
            }
        }
        @Override protected SoundEvent getAmbientSound() { return null; }
        @Override protected SoundEvent getHurtSound(DamageSource source) { return null; }
        @Override protected SoundEvent getDeathSound() { return sound("ratdead"); }
        @Override protected float getSoundVolume() { return 0.33f; }
        @Override public float getVoicePitch() { return 1.75f; }
    }

    /**
     * Ghost and Ghost Pumpkin Skelly: harmless night spirits that drift through walls towards the nearest player within
     * 16 blocks (or about the place a few blocks off the ground), and moan or rattle their chains. Named ones stay solid.
     */
    static final class Spook extends Flier {
        Spook(EntityType<? extends PathfinderMob> type, Level level) { super(type, level); }
        private boolean skelly() { return species().equals("ghost_skelly"); }
        @Override double damping() { return 0.65; }
        @Override protected void registerGoals() {}
        @Override public void tick() {
            noPhysics = !isPersistenceRequired();
            super.tick();
            noPhysics = false;
        }
        @Override public boolean isPushable() { return false; }
        @Override protected void pushEntities() {}
        @Override protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            if (flightTarget == null) flightTarget = blockPosition();
            if (random.nextInt(40) == 1 || flightTarget.closerToCenterThan(position(), 2.0)) {
                var target = level.getNearestPlayer(this, 16);
                if (target != null && target.getBoundingBox().intersects(getBoundingBox().inflate(16)))
                    flightTarget = BlockPos.containing(target.getX() + random.nextInt(3) - random.nextInt(3), target.getY() + 1, target.getZ() + random.nextInt(3) - random.nextInt(3));
                else {
                    int i = 0, j = -1;
                    while (i < 3 && !level.isEmptyBlock(BlockPos.containing(getX(), getY() + i, getZ()))) i++;
                    while (j >= -3 && level.isEmptyBlock(BlockPos.containing(getX(), getY() + j, getZ()))) j--;
                    flightTarget = BlockPos.containing(getX() + random.nextInt(10) - random.nextInt(10), getY() + i + j + random.nextInt(4) + 1,
                        getZ() + random.nextInt(10) - random.nextInt(10));
                }
            }
            steer(0.1, 0.05, 0.1, 6);
        }
        @Override public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            return !source.is(DamageTypes.IN_WALL) && super.hurtServer(level, source, amount);
        }
        @Override protected SoundEvent getAmbientSound() { return random.nextInt(2) == 0 ? sound(skelly() ? "chain_rattles" : "ghost_sound") : null; }
        @Override protected SoundEvent getHurtSound(DamageSource source) { return null; }
        @Override protected SoundEvent getDeathSound() { return null; }
        @Override protected float getSoundVolume() { return skelly() ? 0.5f : 0.3f; }
        @Override public float getVoicePitch() { return 1.5f; }
    }

    /**
     * Fairy: one of nine colours, it flutters about and one time in twelve darts at the nearest monster within eight
     * blocks (2 damage). It glows when it blinks, and sheds sparks at night. A fairy with an owner keeps near that player
     * and comes back when more than 16 blocks away (the Fairy Sword that gives them owners is still to come).
     */
    static final class Fairy extends Flier {
        private static final EntityDataAccessor<Integer> KIND = SynchedEntityData.defineId(Fairy.class, EntityDataSerializers.INT);
        private final int myBlink = 20 + random.nextInt(20);
        private int blinker;
        private UUID owner;
        Fairy(EntityType<? extends PathfinderMob> type, Level level) { super(type, level); }
        @Override protected void defineSynchedData(SynchedEntityData.Builder builder) { super.defineSynchedData(builder); builder.define(KIND, 0); }
        int kind() { return entityData.get(KIND); }
        boolean glowing() { return blinker < myBlink / 2; }
        void setOwner(Player player) { owner = player.getUUID(); setPersistenceRequired(); }
        @Override public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, net.minecraft.world.DifficultyInstance difficulty, EntitySpawnReason reason, SpawnGroupData data) {
            entityData.set(KIND, random.nextInt(9));
            return super.finalizeSpawn(level, difficulty, reason, data);
        }
        @Override protected void registerGoals() {
            goalSelector.addGoal(0, new LookAtPlayerGoal(this, Mob.class, 8));
            goalSelector.addGoal(1, new RandomLookAroundGoal(this));
        }
        @Override public void tick() {
            super.tick();
            if (++blinker > myBlink) blinker = 0;
            if (level().isClientSide() && !level().isBrightOutside() && random.nextInt(5) == 0 && glowing())
                level().addParticle(ParticleTypes.FIREWORK, getX(), getY() - 0.15, getZ(), (random.nextFloat() - random.nextFloat()) / 8, -random.nextFloat() / 8, (random.nextFloat() - random.nextFloat()) / 8);
        }
        @Override protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            if (flightTarget == null) flightTarget = blockPosition();
            Player p;
            if (random.nextInt(200) == 0 || flightTarget.closerToCenterThan(position(), 2.5)) pickSpot(level, 0, 8, 5, -2, 25, 0.25);
            else if (random.nextInt(12) == 0 && level.getDifficulty() != Difficulty.PEACEFUL) {
                var e = nearestTarget(8, 8, m -> m instanceof Monster);
                if (e != null) {
                    goAt(e, 1);
                    if (distanceToSqr(e) < 6) e.hurtServer(level, damageSources().mobAttack(this), 2);
                }
            } else if (owner != null && (p = level.getPlayerByUUID(owner)) != null) {
                if (distanceToSqr(p) > 64)
                    flightTarget = BlockPos.containing(p.getX() + random.nextInt(3) - random.nextInt(3), p.getY() + 1, p.getZ() + random.nextInt(3) - random.nextInt(3));
                if (distanceToSqr(p) > 256)
                    setPos(p.getX() + random.nextFloat() - random.nextFloat(), p.getY(), p.getZ() + random.nextFloat() - random.nextFloat());
            }
            if (random.nextInt(250) == 1) heal(1);
            steer(0.2, 0.1, 0.1, 4);
        }
        @Override public boolean removeWhenFarAway(double distance) { return owner == null && super.removeWhenFarAway(distance); }
        @Override protected void addAdditionalSaveData(ValueOutput out) {
            super.addAdditionalSaveData(out);
            out.putString("MyOwner", owner == null ? "" : owner.toString());
            out.putInt("FairyType", kind());
        }
        @Override protected void readAdditionalSaveData(ValueInput in) {
            super.readAdditionalSaveData(in);
            String s = in.getStringOr("MyOwner", "");
            try { owner = s.isEmpty() ? null : UUID.fromString(s); } catch (IllegalArgumentException e) { owner = null; }
            entityData.set(KIND, in.getIntOr("FairyType", 0));
        }
        @Override protected SoundEvent getAmbientSound() { return null; }
        @Override protected SoundEvent getHurtSound(DamageSource source) { return sound("rathit"); }
        @Override protected SoundEvent getDeathSound() { return orespawn("entity.misc.big_splat"); }
        @Override protected float getSoundVolume() { return 0.25f; }
        @Override public float getVoicePitch() { return 1.7f; }
    }

    /**
     * Criminal (BandP): a thief that roams villages, opens doors and goes for players, villagers and girl/boyfriends
     * within 20 blocks. Each hit on a player also steals the top armour piece (or, with no armour, the last stack of the
     * inventory), which it keeps and drops when killed, along with 10 to 14 emeralds. One kind in two also carries uranium
     * and titanium nuggets. A criminal with loot never despawns.
     */
    static final class Criminal extends Creatures.Creature {
        private static final EntityDataAccessor<Integer> WHAT = SynchedEntityData.defineId(Criminal.class, EntityDataSerializers.INT);
        private final List<ItemStack> loot = new ArrayList<>();
        Criminal(EntityType<? extends PathfinderMob> type, Level level) { super(type, level); xpReward = xp(species()); }
        @Override protected void defineSynchedData(SynchedEntityData.Builder builder) { super.defineSynchedData(builder); builder.define(WHAT, 0); }
        @Override public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, net.minecraft.world.DifficultyInstance difficulty, EntitySpawnReason reason, SpawnGroupData data) {
            entityData.set(WHAT, random.nextInt(2));
            return super.finalizeSpawn(level, difficulty, reason, data);
        }
        int what() { return entityData.get(WHAT); }
        @Override protected void registerGoals() {
            goalSelector.addGoal(0, new FloatGoal(this));
            goalSelector.addGoal(1, new WaterAvoidingRandomStrollGoal(this, 0.5));
            goalSelector.addGoal(2, new LookAtPlayerGoal(this, Player.class, 10));
            goalSelector.addGoal(3, new RandomLookAroundGoal(this));
            goalSelector.addGoal(4, new OpenDoorGoal(this, true));
        }
        @Override protected net.minecraft.world.entity.ai.navigation.PathNavigation createNavigation(Level level) {
            var navigation = new net.minecraft.world.entity.ai.navigation.GroundPathNavigation(this, level);
            navigation.setCanOpenDoors(true);
            return navigation;
        }
        private boolean prey(LivingEntity e) {
            if (e instanceof Player) return !creative(e);
            return villager(e) || ClassicCritters.isSpecies(e, "girlfriend", "boyfriend");
        }
        @Override protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            if (random.nextInt(12) != 1 || level.getDifficulty() == Difficulty.PEACEFUL) return;
            var e = ClassicCritters.closest(this, getBoundingBox().inflate(20, 6, 20), this::prey);
            if (e == null) return;
            getLookControl().setLookAt(e, 10, 10);
            if (distanceToSqr(e) < 9) {
                doHurtTarget(level, e);
                if (e instanceof Player p && loot.size() < 100) steal(p);
            } else getNavigation().moveTo(e, 1.25);
        }
        private void steal(Player p) {
            for (var slot : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
                var worn = p.getItemBySlot(slot);
                if (worn.isEmpty()) continue;
                loot.add(worn.copy());
                p.setItemSlot(slot, ItemStack.EMPTY);
                setPersistenceRequired();
                return;
            }
            var inventory = p.getInventory();
            for (int i = 35; i >= 0; i--) {
                if (inventory.getItem(i).isEmpty()) continue;
                loot.add(inventory.removeItemNoUpdate(i));
                setPersistenceRequired();
                return;
            }
        }
        @Override protected void dropCustomDeathLoot(ServerLevel level, DamageSource source, boolean recent) {
            super.dropCustomDeathLoot(level, source, recent);
            if (what() == 0) {
                var uranium = BuiltInRegistries.ITEM.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("orespawn", "uranium_nugget"));
                var titanium = BuiltInRegistries.ITEM.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("orespawn", "titanium_nugget"));
                int n = 2 + random.nextInt(3);
                spawnAtLocation(level, new ItemStack(uranium, n));
                spawnAtLocation(level, new ItemStack(titanium, n));
            }
            for (var stack : loot) spawnAtLocation(level, stack);
            loot.clear();
        }
        @Override protected void addAdditionalSaveData(ValueOutput out) {
            super.addAdditionalSaveData(out);
            out.store("Inventory", ItemStack.CODEC.listOf(), List.copyOf(loot));
            out.putInt("GotStuff", loot.size());
            out.putInt("What", what());
        }
        @Override protected void readAdditionalSaveData(ValueInput in) {
            super.readAdditionalSaveData(in);
            loot.clear();
            in.read("Inventory", ItemStack.CODEC.listOf()).ifPresent(loot::addAll);
            entityData.set(WHAT, in.getIntOr("What", 0));
        }
        @Override public boolean removeWhenFarAway(double distance) { return loot.isEmpty() && super.removeWhenFarAway(distance); }
        @Override protected SoundEvent getAmbientSound() { return SoundEvents.VILLAGER_AMBIENT; }
        @Override protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.VILLAGER_HURT; }
        @Override protected SoundEvent getDeathSound() { return SoundEvents.VILLAGER_DEATH; }
        @Override protected float getSoundVolume() { return 1.5f; }
    }

    /**
     * Easter Bunny: a shy hopper (shy of monsters and players) that now and then lays one to three random spawn eggs of
     * the mod. Crystal apples breed it. It only comes on Easter, which for the classic was April 20.
     */
    static final class EasterBunny extends BreedingCreature {
        EasterBunny(EntityType<? extends PathfinderMob> type, Level level) { super(type, level); xpReward = xp(species()); }
        @Override protected void registerGoals() {
            super.registerGoals();
            goalSelector.addGoal(2, new AvoidEntityGoal<>(this, Monster.class, 8, 1.0, 1.4));
            goalSelector.addGoal(3, new AvoidEntityGoal<>(this, Player.class, 8, 1.0, 1.4));
            goalSelector.addGoal(4, new PanicGoal(this, 1.5));
            goalSelector.addGoal(5, new LookAtPlayerGoal(this, Mob.class, 8));
        }
        @Override protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            if (random.nextInt(200) == 1) setLastHurtByMob(null);
            if (random.nextInt(600) == 1) layAnEgg(level, 1 + random.nextInt(3));
        }
        /** LayAnEgg: 109 of the 115 draws were a spawn egg of the mod (any of them), the rest nothing. */
        private void layAnEgg(ServerLevel level, int count) {
            int i = random.nextInt(115);
            if (i < 5 || i > 113) return;
            var eggs = BuiltInRegistries.ITEM.stream().filter(item -> item instanceof SpawnEggItem
                && BuiltInRegistries.ITEM.getKey(item).getNamespace().equals("orespawn")).toList();
            if (eggs.isEmpty()) return;
            var egg = new ItemStack(eggs.get(random.nextInt(eggs.size())), count);
            var drop = new net.minecraft.world.entity.item.ItemEntity(level, getX() + random.nextInt(2) - random.nextInt(2), getY() + 1, getZ() + random.nextInt(2) - random.nextInt(2), egg);
            level.addFreshEntity(drop);
        }
        @Override public boolean removeWhenFarAway(double distance) { return !isBaby() && super.removeWhenFarAway(distance); }
        @Override protected SoundEvent getAmbientSound() { return null; }
        @Override protected SoundEvent getHurtSound(DamageSource source) { return orespawn("entity.duck.hurt"); }
        @Override protected SoundEvent getDeathSound() { return orespawn("entity.duck.hurt"); }
        @Override protected float getSoundVolume() { return 0.4f; }
    }
}
