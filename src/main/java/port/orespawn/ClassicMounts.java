package port.orespawn;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.hurtingprojectile.LargeFireball;
import net.minecraft.world.entity.projectile.hurtingprojectile.SmallFireball;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/**
 * The classic mounts of OreSpawn 1.7.10: Ostrich, Cephadrome, Dragon and Leonopteryx. An empty hand climbs on (the
 * Ostrich and the Cephadrome let anyone ride; the Dragon and the Leonopteryx only their owner). Riding, the mount turns
 * with the rider; the fliers go where the rider looks while moving forward and hover when the rider stops.
 */
final class ClassicMounts {
    private ClassicMounts() {}

    static boolean handles(String id) {
        return switch (id) { case "ostrich", "cephadrome", "dragon", "leonopteryx" -> true; default -> false; };
    }
    static EntityType.EntityFactory<Creatures.Creature> factory(String id) {
        return switch (id) {
            case "ostrich" -> Ostrich::new;
            case "cephadrome" -> Cephadrome::new;
            case "dragon" -> Dragon::new;
            default -> Leon::new;
        };
    }
    /** Mounted Y offset (getMountedYOffset) and how far forward the rider sits, from each 1.7.10 class. */
    static Vec3 seat(String id) {
        return switch (id) {
            case "ostrich" -> new Vec3(0, 1.4, 0);
            case "cephadrome" -> new Vec3(0, 2.5, 0.75);
            case "dragon" -> new Vec3(0, 1.3, 0.65);
            default -> new Vec3(0, 3.75, 1.0);
        };
    }

    static boolean monster(LivingEntity e) {
        return e instanceof Monster || e.getType().getCategory() == MobCategory.MONSTER;
    }
    private static boolean tamedPet(LivingEntity e) { return e instanceof Companion c && c.owner != null; }

    /** getCanSpawnHere of each class: by day, high enough and with no other of its kind nearby. */
    static boolean canSpawn(EntityType<Creatures.Creature> type, ServerLevelAccessor level, EntitySpawnReason reason, BlockPos pos, RandomSource random) {
        if (reason == EntitySpawnReason.SPAWNER || reason == EntitySpawnReason.COMMAND) return true;
        if (!level.getLevel().isBrightOutside()) return false;
        String id = BuiltInRegistries.ENTITY_TYPE.getKey(type).getPath();
        double reach = id.equals("leonopteryx") ? 48 : 16, up = id.equals("leonopteryx") ? 16 : 6;
        if (!level.getEntitiesOfClass(Mount.class, new AABB(pos).inflate(reach, up, reach), e -> e.getType() == type).isEmpty()) return false;
        boolean utopia = level.getLevel().dimension().equals(TravelAnt.UTOPIA);
        return switch (id) {
            case "ostrich" -> (utopia || pos.getY() >= 50) && random.nextInt(4) == 1;
            case "dragon" -> utopia || pos.getY() >= 50;
            case "leonopteryx" -> (utopia || pos.getY() >= 50) && random.nextInt(16) == 0;
            default -> {
                if (pos.getY() < 50) yield false;
                for (int x = -2; x < 2; x++) for (int z = -2; z < 2; z++) for (int y = 1; y < 5; y++)
                    if (!level.isEmptyBlock(pos.offset(x, y, z))) yield false;
                yield true;
            }
        };
    }

    abstract static class Mount extends Companion implements ClassicCritters.Animated {
        private static final EntityDataAccessor<Integer> ACTIVITY = SynchedEntityData.defineId(Mount.class, EntityDataSerializers.INT);
        private static final EntityDataAccessor<Integer> ATTACKING = SynchedEntityData.defineId(Mount.class, EntityDataSerializers.INT);
        BlockPos flightTarget;
        boolean targetInSight;
        int hurtTimer, flyaway, stuck, unstick, lastX, lastZ, wingSound;
        Mount(EntityType<? extends PathfinderMob> type, Level level) { super(type, level); }

        @Override protected void defineSynchedData(SynchedEntityData.Builder builder) {
            super.defineSynchedData(builder);
            builder.define(ACTIVITY, 0);
            builder.define(ATTACKING, 0);
        }
        /** 0 on the ground, 1 flying (the classic getActivity). */
        @Override public int activity() { return entityData.get(ACTIVITY); }
        void setActivity(int a) { if (a == 0 || flier()) entityData.set(ACTIVITY, a); }
        boolean attacking() { return entityData.get(ATTACKING) != 0; }
        void setAttacking(boolean a) { entityData.set(ATTACKING, a ? 1 : 0); }
        boolean flying() { return activity() == 1; }

        abstract boolean flier();
        /** The classic attackEntityAsMob: knockback strength and lift (doubled for players and the dead). */
        abstract double knock();
        abstract double lift();
        abstract int hurtCooldown();
        abstract boolean wildTarget(LivingEntity e);
        /** Fastest speed when ridden through the air (max_speed of the classic). */
        double flySpeed() { return 1.0; }
        /** Can this player climb on with an empty hand? */
        boolean mayRide(Player player) { return player.getUUID().equals(owner); }
        boolean immune(DamageSource source) { return source.is(DamageTypes.CACTUS) || source.is(DamageTypes.IN_WALL); }

        @Override public LivingEntity getControllingPassenger() {
            return getFirstPassenger() instanceof Player p ? p : null;
        }
        @Override protected void tickRidden(Player player, Vec3 input) {
            super.tickRidden(player, input);
            setYRot(Mth.rotLerp(0.4f, getYRot(), player.getYRot()));
            setXRot(0);
            yRotO = getYRot();
            yBodyRot = yHeadRot = getYRot();
        }
        @Override protected Vec3 getRiddenInput(Player player, Vec3 input) {
            float forward = player.zza;
            if (forward < 0) forward *= 0.35f;
            return new Vec3(flier() ? 0 : player.xxa * 0.5f, 0, forward);
        }
        @Override protected float getRiddenSpeed(Player player) {
            return (float)getAttributeValue(Attributes.MOVEMENT_SPEED);
        }
        @Override public void travel(Vec3 input) {
            if (flying() && getControllingPassenger() instanceof Player rider) { flyRidden(rider, input); return; }
            super.travel(input);
        }
        /** The classic fly_with_rider, simplified: speed builds up while moving forward and fades when stopped. */
        private void flyRidden(Player rider, Vec3 input) {
            var look = Vec3.directionFromRotation(rider.getXRot(), getYRot());
            double max = flySpeed();
            var want = input.z > 0 ? look.scale(max) : input.z < 0 ? look.scale(-0.35) : Vec3.ZERO;
            var m = getDeltaMovement();
            m = m.add(want.subtract(m).scale(input.z != 0 ? 0.06 : 0.04));
            move(MoverType.SELF, m);
            setDeltaMovement(m);
            calculateEntityAnimation(true);
        }

        @Override public void tick() {
            super.tick();
            resetFallDistance();
            if (hurtTimer > 0) hurtTimer--;
            if (flying() && !isVehicle()) {
                var m = getDeltaMovement();
                setDeltaMovement(m.x, m.y * 0.6, m.z);
            }
            if (isInWater()) {
                var m = getDeltaMovement();
                setDeltaMovement(m.x, m.y + 0.07, m.z);
            }
            if (!level().isClientSide() && flying() && ++wingSound > 20) {
                wingSound = 0;
                var wings = ClassicMobs.sound("mothrawings");
                if (wings != null) playSound(wings, 0.5f, 1);
            }
        }

        @Override protected InteractionResult mobInteract(Player player, InteractionHand hand) {
            var stack = player.getItemInHand(hand);
            if (stack.is(Items.NAME_TAG)) return super.mobInteract(player, hand);
            if (stack.isEmpty()) {
                if (isVehicle() || distanceToSqr(player) > 49 || !mayRide(player)) return InteractionResult.PASS;
                if (!level().isClientSide()) {
                    player.startRiding(this);
                    setResting(false);
                    setActivity(1);
                    getNavigation().stop();
                }
                return InteractionResult.SUCCESS;
            }
            return interactWith(player, stack);
        }
        /** Each mount's items: taming, healing, setting free and sitting down. */
        abstract InteractionResult interactWith(Player player, ItemStack stack);

        void tameWith(Player player, ItemStack stack, int oneIn) {
            if (!(level() instanceof ServerLevel server)) return;
            stack.consume(1, player);
            boolean ok = oneIn <= 1 || random.nextInt(oneIn) == (oneIn == 2 ? 0 : 1);
            if (ok) { owner = player.getUUID(); setPersistenceRequired(); setTarget(null); heal(getMaxHealth()); }
            effect(server, ok);
        }
        void healWith(Player player, ItemStack stack) {
            if (!(level() instanceof ServerLevel server)) return;
            stack.consume(1, player);
            heal(getMaxHealth());
            effect(server, true);
        }
        void setFree(Player player, ItemStack stack) {
            if (!(level() instanceof ServerLevel server)) return;
            stack.consume(1, player);
            owner = null;
            setResting(false);
            effect(server, false);
        }
        void toggleSit() {
            if (level().isClientSide()) return;
            setResting(!isResting());
            setActivity(0);
            getNavigation().stop();
        }
        void effect(ServerLevel server, boolean happy) {
            server.sendParticles(happy ? ParticleTypes.HEART : ParticleTypes.SMOKE, getX(), getY() + 1, getZ(), 20, getBbWidth() / 2, 0.75, getBbWidth() / 2, 0.08);
        }
        @Override Item food() { return Items.BEEF; }

        /** attackEntityAsMob of the classic: heavy damage (more to the Kraken) and a shove. */
        void strike(ServerLevel level, LivingEntity e) {
            float krakenFactor = ClassicCritters.isSpecies(e, "kraken") ? krakenMultiplier() : 1;
            e.hurtServer(level, damageSources().mobAttack(this), krakenFactor * (float)getAttributeValue(Attributes.ATTACK_DAMAGE));
            double angle = Math.atan2(e.getZ() - getZ(), e.getX() - getX());
            double up = lift() * (!e.isAlive() || e instanceof Player ? 2 : 1);
            e.push(Math.cos(angle) * knock(), up, Math.sin(angle) * knock());
        }
        float krakenMultiplier() { return 2; }

        LivingEntity findTarget(double h, double v) {
            if (level().getDifficulty() == Difficulty.PEACEFUL) return null;
            return ClassicCritters.closest(this, getBoundingBox().inflate(h, v, h), e -> e != this && e.isAlive() && wildTarget(e) && hasLineOfSight(e)
                && !(e instanceof Player p && (p.isCreative() || p.isSpectator())));
        }

        @Override public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            if (hurtTimer > 0 || immune(source)) return false;
            if (source.getEntity() != null && source.getEntity().getType() == getType()) return false;
            boolean hurt = super.hurtServer(level, source, amount);
            if (hurt) hurtTimer = hurtCooldown();
            setResting(false);
            if (flier()) setActivity(1);
            if (source.getEntity() instanceof LivingEntity attacker && !(owner != null && attacker instanceof Player) && attacker != getControllingPassenger())
                setTarget(attacker);
            return hurt;
        }

        boolean canSee(BlockPos to) {
            var from = new Vec3(getX(), getY() + 0.75, getZ());
            return level().clip(new ClipContext(from, Vec3.atCenterOf(to), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this)).getType() == HitResult.Type.MISS;
        }

        @Override protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            if (isVehicle()) {
                getNavigation().stop();
                if (flier()) setActivity(1);
                rideAttack(level);
                return;
            }
            if (flying()) getNavigation().stop();
            always(level);
            if (flying() && !isResting()) flyAround(level);
        }

        /** fly_with_rider: every few ticks the mount bites the nearest suitable target within reach of its jaws. */
        void rideAttack(ServerLevel level) {
            if (random.nextInt(7) != 1 || level.getDifficulty() == Difficulty.PEACEFUL) { return; }
            var e = getTarget();
            if (e != null && (!e.isAlive() || random.nextInt(250) == 0)) { setTarget(null); e = null; }
            if (e == null) e = findTarget(20, 20);
            if (e == null || e == getControllingPassenger()) { setAttacking(false); return; }
            setAttacking(true);
            float reach = 7 + e.getBbWidth() / 2;
            if (distanceToSqr(e) < reach * reach) strike(level, e);
        }

        /** always_do: heal, follow a flying or distant owner into the air, now and then take off or land. */
        void always(ServerLevel level) {
            if (random.nextInt(250) == 1 && getHealth() < getMaxHealth()) heal(2);
            if (isResting()) { setActivity(0); return; }
            Player leader = owner == null ? null : level.getPlayerByUUID(owner);
            if (leader != null && leader.getAbilities().flying) setActivity(1);
            if (leader != null && distanceToSqr(leader) > 400) setActivity(1);
            if (random.nextInt(50) == 1 && !targetInSight) setActivity(random.nextInt(15) == 1 ? 1 : 0);
            if (!flying() && random.nextInt(10) == 1 && findTarget(20, 20) != null) setActivity(1);
        }

        /** fly_without_rider: wander 6 to 10 blocks at a time (around the owner when tamed), dive at targets and strike. */
        void flyAround(ServerLevel level) {
            boolean fresh = flightTarget == null;
            if (fresh) flightTarget = blockPosition();
            if (unstick > 0) unstick--;
            if (lastX == getBlockX() && lastZ == getBlockZ()) {
                if (++stuck > 50) { stuck = 0; unstick = 100; targetInSight = false; setAttacking(false); fresh = true; }
            } else { stuck = 0; lastX = getBlockX(); lastZ = getBlockZ(); }
            if (random.nextInt(300) == 1) fresh = true;
            Player leader = owner == null ? null : level.getPlayerByUUID(owner);
            boolean tooFar = leader != null && distanceToSqr(leader) > 144;
            if (tooFar) { targetInSight = false; setAttacking(false); flyaway = 0; fresh = true; }
            if (flyaway > 0) flyaway--;
            if (!tooFar && unstick == 0 && flyaway == 0 && random.nextInt(attackOneIn()) == 1) {
                var e = getTarget() != null && getTarget().isAlive() ? getTarget() : findTarget(20, 20);
                if (e != null) {
                    targetInSight = true;
                    fresh = false;
                    if (owner != null && getHealth() / getMaxHealth() < 0.25f) {
                        targetInSight = false;
                        setAttacking(false);
                        flightTarget = BlockPos.containing(getX() + (getX() - e.getX()), getY() + 1, getZ() + (getZ() - e.getZ()));
                    } else {
                        setAttacking(true);
                        flightTarget = BlockPos.containing(e.getX(), e.getY() + 1, e.getZ());
                        float reach = 5 + e.getBbWidth() / 2;
                        if (distanceToSqr(e) < reach * reach) {
                            strike(level, e);
                            flyaway = 5 + random.nextInt(10);
                            fresh = true;
                        } else rangedAttack(level, e);
                    }
                } else { targetInSight = false; flyaway = 0; setAttacking(false); }
            }
            if (flightTarget.closerToCenterThan(position(), 2.1)) fresh = true;
            if (fresh && (!targetInSight || flyaway != 0)) {
                double cx = leader != null ? leader.getX() : getX(), cy = leader != null ? leader.getY() : getY(), cz = leader != null ? leader.getZ() : getZ();
                for (int tries = 50; tries > 0; tries--) {
                    int dx = random.nextInt(5) + 6, dz = random.nextInt(5) + 6;
                    if (random.nextBoolean()) dx = -dx;
                    if (random.nextBoolean()) dz = -dz;
                    var spot = BlockPos.containing(cx + dx, cy + random.nextInt(7) - 2, cz + dz);
                    if (level.isEmptyBlock(spot) && canSee(spot)) { flightTarget = spot; break; }
                }
            }
            double vx = flightTarget.getX() + 0.5 - getX(), vy = flightTarget.getY() + 0.1 - getY(), vz = flightTarget.getZ() + 0.5 - getZ();
            var m = getDeltaMovement();
            double speed = 0.5;
            setDeltaMovement(m.x + (Math.signum(vx) * speed - m.x) * 0.15, m.y + (Math.signum(vy) * 0.7 - m.y) * 0.21, m.z + (Math.signum(vz) * speed - m.z) * 0.15);
            m = getDeltaMovement();
            float heading = (float)(Math.atan2(m.z, m.x) * 180 / Math.PI) - 90;
            setYRot(getYRot() + Mth.wrapDegrees(heading - getYRot()) / 4);
            yBodyRot = getYRot();
        }
        int attackOneIn() { return 9; }
        void rangedAttack(ServerLevel level, LivingEntity e) {}

        @Override protected void addAdditionalSaveData(ValueOutput out) {
            super.addAdditionalSaveData(out);
            out.putInt("MountActivity", activity());
        }
        @Override protected void readAdditionalSaveData(ValueInput in) {
            super.readAdditionalSaveData(in);
            entityData.set(ACTIVITY, in.getIntOr("MountActivity", 0));
        }
        @Override public boolean removeWhenFarAway(double distance) { return owner == null && !isVehicle() && super.removeWhenFarAway(distance); }
        @Override protected SoundEvent getHurtSound(DamageSource source) { return ClassicMobs.sound("alo_hurt"); }
        @Override protected SoundEvent getDeathSound() { return ClassicCritters.orespawn("entity.alosaurus.death"); }
    }

    /** Ostrich: tamed with an apple half the time, it carries anyone at a run and climbs blocks; it never flies. */
    static final class Ostrich extends Mount {
        Ostrich(EntityType<? extends PathfinderMob> type, Level level) { super(type, level); xpReward = 10; }
        @Override boolean flier() { return false; }
        @Override double knock() { return 0.5; }
        @Override double lift() { return 0.1; }
        @Override int hurtCooldown() { return 0; }
        @Override boolean wildTarget(LivingEntity e) { return false; }
        @Override boolean mayRide(Player player) { return true; }
        @Override boolean immune(DamageSource source) { return source.is(DamageTypes.CACTUS); }
        @Override Item food() { return Items.APPLE; }
        @Override protected float getRiddenSpeed(Player player) { return (float)getAttributeValue(Attributes.MOVEMENT_SPEED) * 1.25f; }
        @Override public void tick() {
            super.tick();
            if (isVehicle() && onGround() && horizontalCollision) jumpFromGround();
        }
        @Override public void jumpFromGround() {
            super.jumpFromGround();
            setDeltaMovement(getDeltaMovement().add(0, 0.25, 0));
        }
        @Override InteractionResult interactWith(Player player, ItemStack stack) {
            if (stack.is(Items.APPLE)) {
                if (owner == null) tameWith(player, stack, 2);
                else if (player.getUUID().equals(owner)) healWith(player, stack);
                return InteractionResult.SUCCESS;
            }
            if (owner == null || !player.getUUID().equals(owner)) return InteractionResult.PASS;
            if (stack.is(Items.DEAD_BUSH)) { setFree(player, stack); return InteractionResult.SUCCESS; }
            var ground = level().getBlockState(blockPosition().below());
            if (isResting() || ground.is(Blocks.SAND) || ground.is(Blocks.GRAVEL) || ground.is(Blocks.DIRT) || ground.is(Blocks.FARMLAND) || ground.is(Blocks.GRASS_BLOCK))
                toggleSit();
            return InteractionResult.SUCCESS;
        }
        @Override protected void customServerAiStep(ServerLevel level) {
            if (random.nextInt(200) == 1) setLastHurtByMob(null);
            if (random.nextInt(250) == 0) heal(1);
            if (isVehicle()) { getNavigation().stop(); return; }
            super.customServerAiStep(level);
        }
        @Override void always(ServerLevel level) {}
        @Override protected SoundEvent getHurtSound(DamageSource source) { return ClassicCritters.orespawn("entity.cryo.hurt"); }
        @Override protected SoundEvent getDeathSound() { return ClassicCritters.orespawn("entity.cryo.death"); }
        @Override protected float getSoundVolume() { return 0.4f; }
    }

    /**
     * Cephadrome: the great winged beast of the snowy plains. It cannot be tamed; anyone climbs on with an empty hand
     * (it flies only with a rider) and feeding it beef, chicken or fish heals it. It fights monsters, Mothra, wild
     * Leonopteryxes, Gamma Metroids and Water Dragons, the Ender Dragon, and players who hurt it badly.
     */
    static final class Cephadrome extends Mount {
        private boolean hitByPlayer, badMood;
        Cephadrome(EntityType<? extends PathfinderMob> type, Level level) { super(type, level); xpReward = 200; }
        @Override boolean flier() { return true; }
        @Override double knock() { return 2.5; }
        @Override double lift() { return 0.35; }
        @Override int hurtCooldown() { return 25; }
        @Override float krakenMultiplier() { return 1.5f; }
        @Override double flySpeed() { return 1.15; }
        @Override boolean mayRide(Player player) { return true; }
        @Override boolean immune(DamageSource source) { return source.is(DamageTypes.CACTUS); }
        @Override boolean wildTarget(LivingEntity e) {
            if (e instanceof Cephadrome) return false;
            if (e instanceof Player) return hitByPlayer || badMood;
            if (ClassicCritters.isSpecies(e, "leonopteryx", "gammametroid", "water_dragon")) return !tamedPet(e);
            return monster(e) || ClassicCritters.isSpecies(e, "mothra") || BuiltInRegistries.ENTITY_TYPE.getKey(e.getType()).getPath().equals("ender_dragon");
        }
        @Override InteractionResult interactWith(Player player, ItemStack stack) {
            if (stack.is(Items.BEEF) || stack.is(Items.CHICKEN) || stack.is(Items.COD) || stack.is(Items.SALMON)) {
                healWith(player, stack);
                return InteractionResult.SUCCESS;
            }
            return InteractionResult.PASS;
        }
        @Override public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            boolean hurt = super.hurtServer(level, source, amount);
            if (source.getEntity() instanceof Player && getHealth() < getMaxHealth() * 0.9f) hitByPlayer = true;
            return hurt;
        }
        @Override protected void customServerAiStep(ServerLevel level) {
            if (random.nextInt(100) == 1 && getHealth() < getMaxHealth()) heal(2);
            if (isVehicle()) { super.customServerAiStep(level); return; }
            setActivity(0);
            if (random.nextInt(7) == 1 && level.getDifficulty() != Difficulty.PEACEFUL) {
                var e = getTarget() != null && getTarget().isAlive() ? getTarget() : findTarget(16, 20);
                if (e != null && !(e instanceof Player && !wildTarget(e))) {
                    getNavigation().moveTo(e, 1.7);
                    getLookControl().setLookAt(e, 10, 10);
                    setAttacking(true);
                    float reach = 6 + e.getBbWidth() / 2;
                    if (distanceToSqr(e) < reach * reach) strike(level, e);
                } else setAttacking(false);
            }
        }
        @Override protected void addAdditionalSaveData(ValueOutput out) {
            super.addAdditionalSaveData(out);
            out.putBoolean("CephaHitByPlayer", hitByPlayer);
            out.putBoolean("CephaBadMood", badMood);
        }
        @Override protected void readAdditionalSaveData(ValueInput in) {
            super.readAdditionalSaveData(in);
            hitByPlayer = in.getBooleanOr("CephaHitByPlayer", false);
            badMood = in.getBooleanOr("CephaBadMood", false);
        }
        @Override public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, net.minecraft.world.DifficultyInstance difficulty, EntitySpawnReason reason, SpawnGroupData data) {
            if (reason == EntitySpawnReason.SPAWNER) badMood = true; // the guardians of the classic's Cephadrome spawners were angry
            return super.finalizeSpawn(level, difficulty, reason, data);
        }
        @Override protected SoundEvent getAmbientSound() { return !flying() && random.nextInt(6) == 1 ? ClassicMobs.sound("mothrawings") : null; }
        @Override protected float getSoundVolume() { return 1.5f; }
    }

    /**
     * Dragon: the grown-up Baby Dragon. Tamed with beef one time in five, ridden by its owner only. Flint and steel lights
     * its fireballs, gunpowder supercharges them and ice puts them out; a snowball turns it into an ice dragon (water and
     * ice balls) and coal back into a fire dragon. A diamond turns it back into a Baby Dragon. It cannot burn, heals in
     * lava and fights monsters, Mothra and the Kraken. Riding, strafe left and right shoot (small and big).
     */
    static final class Dragon extends Mount {
        private static final EntityDataAccessor<Integer> FIRE = SynchedEntityData.defineId(Dragon.class, EntityDataSerializers.INT);
        private static final EntityDataAccessor<Integer> KIND = SynchedEntityData.defineId(Dragon.class, EntityDataSerializers.INT);
        private int fireTicker;
        Dragon(EntityType<? extends PathfinderMob> type, Level level) { super(type, level); xpReward = 100; }
        @Override protected void defineSynchedData(SynchedEntityData.Builder builder) {
            super.defineSynchedData(builder);
            builder.define(FIRE, 0);
            builder.define(KIND, 0);
        }
        int fire() { return entityData.get(FIRE); }
        /** 0 fire dragon, 1 ice dragon (white skin). */
        int kind() { return entityData.get(KIND); }
        @Override boolean flier() { return true; }
        @Override double knock() { return 1.75; }
        @Override double lift() { return 0.1; }
        @Override int hurtCooldown() { return 20; }
        @Override double flySpeed() { return 0.75; }
        @Override boolean immune(DamageSource source) {
            if (source.is(DamageTypes.CACTUS) || source.is(DamageTypes.IN_FIRE) || source.is(DamageTypes.ON_FIRE) || source.is(DamageTypes.LAVA)
                || source.is(DamageTypes.IN_WALL)) return true;
            var direct = source.getDirectEntity();
            if (direct instanceof SmallFireball || direct instanceof LargeFireball) return kind() == 0 || source.getEntity() == this;
            if (direct instanceof WaterBall) return kind() != 0;
            return source.getEntity() != null && ClassicCritters.isSpecies(source.getEntity(), "spyro");
        }
        @Override boolean wildTarget(LivingEntity e) {
            if (ClassicCritters.isSpecies(e, "lurking_terror", "ender_reaper", "terrible_terror", "leaf_monster", "creeping_horror", "triffid")) return false;
            if (e instanceof Player || e instanceof Dragon) return false;
            return monster(e) || ClassicCritters.isSpecies(e, "mothra", "kraken");
        }
        @Override InteractionResult interactWith(Player player, ItemStack stack) {
            if (owner == null) {
                if (stack.is(Items.BEEF) && distanceToSqr(player) < 25) { tameWith(player, stack, 5); return InteractionResult.SUCCESS; }
                return InteractionResult.PASS;
            }
            if (!player.getUUID().equals(owner) || distanceToSqr(player) > 25) return InteractionResult.PASS;
            if (level().isClientSide()) return InteractionResult.SUCCESS;
            var server = (ServerLevel)level();
            if (stack.is(Items.BEEF)) healWith(player, stack);
            else if (stack.is(Items.DEAD_BUSH)) setFree(player, stack);
            else if (stack.is(Items.ICE)) setFire(player, stack, 0, "Dragon fireballs extinguished.");
            else if (stack.is(Items.FLINT_AND_STEEL)) setFire(player, null, 1, "Dragon fireballs lit!");
            else if (stack.is(Items.GUNPOWDER) && fire() > 0) setFire(player, stack, 2, "Dragon fireballs supercharged!");
            else if (stack.is(Items.SNOWBALL)) { stack.consume(1, player); entityData.set(KIND, 1); effect(server, true); }
            else if (stack.is(Items.COAL)) { stack.consume(1, player); entityData.set(KIND, 0); effect(server, true); }
            else if (stack.is(Items.DIAMOND)) { stack.consume(1, player); shrink(server, player); }
            else toggleSit();
            return InteractionResult.SUCCESS;
        }
        private void setFire(Player player, ItemStack stack, int fire, String message) {
            if (stack != null) stack.consume(1, player);
            entityData.set(FIRE, fire);
            effect((ServerLevel)level(), fire > 0);
            player.sendSystemMessage(Component.literal(message));
        }
        /** A diamond turns the Dragon back into a Baby Dragon (and a diamond fed to a tamed Baby Dragon grows it up). */
        private void shrink(ServerLevel server, Player player) {
            var baby = Creatures.SPECIES.get("spyro").type().get().create(server, EntitySpawnReason.CONVERSION);
            if (baby == null) return;
            baby.snapTo(getX(), getY(), getZ(), getYRot(), 0);
            if (baby instanceof Companion c) { c.owner = player.getUUID(); baby.setPersistenceRequired(); }
            server.addFreshEntity(baby);
            discard();
        }
        @Override void always(ServerLevel level) {
            super.always(level);
            if (isResting() || targetInSight || random.nextInt(25) != 0) return;
            var lava = ClassicCritters.nearest(this, blockPosition().below(), 10, 4, 6, p -> level.getFluidState(p).is(FluidTags.LAVA));
            if (lava != null) {
                setActivity(0);
                getNavigation().moveTo(lava.getX(), lava.getY() - 1, lava.getZ(), 1);
                if (isInLava()) { heal(1); playSound(SoundEvents.GENERIC_SPLASH, 1, random.nextFloat() * 0.2f + 0.9f); }
            }
        }
        @Override void rangedAttack(ServerLevel level, LivingEntity e) {
            if (fire() < 1 || isInWater() || distanceToSqr(e) > 256) return;
            var dir = new Vec3(e.getX() - getX(), e.getY(0.5) - (getY() + 1.25), e.getZ() - getZ()).normalize();
            shoot(level, dir, fire() == 2);
        }
        private void shoot(ServerLevel level, Vec3 dir, boolean big) {
            double yaw = Math.toRadians(getYRot());
            var at = new Vec3(getX() - 2.25 * Math.sin(yaw), getY() + 1.25, getZ() + 2.25 * Math.cos(yaw));
            if (kind() == 0) {
                var shot = big ? new LargeFireball(level, this, dir, 1) : new SmallFireball(level, this, dir);
                shot.setPos(at);
                level.addFreshEntity(shot);
                playSound(big ? SoundEvents.TNT_PRIMED : SoundEvents.ARROW_SHOOT, 0.75f, 1 / (random.nextFloat() * 0.4f + 0.8f));
            } else {
                var ball = new WaterBall(this, level);
                ball.setPos(at);
                ball.shoot(dir.x, dir.y + 0.1, dir.z, big ? 2.8f : 1.4f, 5);
                level.addFreshEntity(ball);
                playSound(big ? SoundEvents.FIREWORK_ROCKET_LAUNCH : SoundEvents.ARROW_SHOOT, 0.75f, 1 / (random.nextFloat() * 0.4f + 0.8f));
            }
        }
        @Override void rideAttack(ServerLevel level) {
            super.rideAttack(level);
            if (fireTicker > 0) { fireTicker--; return; }
            if (!(getControllingPassenger() instanceof ServerPlayer rider)) return;
            var input = rider.getLastClientInput();
            if (!input.left() && !input.right()) return;
            var dir = Vec3.directionFromRotation(rider.getXRot(), rider.getYHeadRot());
            boolean big = input.right();
            shoot(level, dir, big);
            fireTicker = kind() == 0 ? (big ? 20 : 10) : (big ? 15 : 5);
        }
        @Override protected void addAdditionalSaveData(ValueOutput out) {
            super.addAdditionalSaveData(out);
            out.putInt("DragonFire", fire());
            out.putInt("DragonType", kind());
        }
        @Override protected void readAdditionalSaveData(ValueInput in) {
            super.readAdditionalSaveData(in);
            entityData.set(FIRE, in.getIntOr("DragonFire", 0));
            entityData.set(KIND, in.getIntOr("DragonType", 0));
        }
        @Override protected SoundEvent getAmbientSound() { return attacking() && !isVehicle() && !isResting() ? ClassicMobs.sound("roar") : null; }
        @Override protected float getSoundVolume() { return 0.6f; }
        @Override public float getVoicePitch() { return 0.75f; }
    }

    /**
     * Leonopteryx: the giant flying beast of Utopia. Beef tames it one time in three, a diamond block at once; only its
     * owner rides it. Wild, it hunts monsters, players and animals; tamed, only monsters.
     */
    static final class Leon extends Mount {
        Leon(EntityType<? extends PathfinderMob> type, Level level) { super(type, level); xpReward = 300; }
        @Override boolean flier() { return true; }
        @Override double knock() { return 1.25; }
        @Override double lift() { return 0.15; }
        @Override int hurtCooldown() { return 15; }
        @Override float krakenMultiplier() { return 4; }
        @Override int attackOneIn() { return 8; }
        @Override boolean immune(DamageSource source) { return source.is(DamageTypes.IN_WALL); }
        @Override boolean wildTarget(LivingEntity e) {
            if (e instanceof Leon) return false;
            if (monster(e)) return true;
            if (e instanceof Player) return owner == null;
            return owner == null && e.getType().getCategory() == MobCategory.CREATURE && !tamedPet(e);
        }
        @Override InteractionResult interactWith(Player player, ItemStack stack) {
            if (distanceToSqr(player) > 49) return InteractionResult.PASS;
            if (stack.is(Items.DIAMOND_BLOCK)) {
                if (level() instanceof ServerLevel server) { owner = player.getUUID(); setPersistenceRequired(); setTarget(null); heal(getMaxHealth()); effect(server, true); }
                return InteractionResult.SUCCESS;
            }
            if (owner == null) {
                if (stack.is(Items.BEEF)) { tameWith(player, stack, 3); return InteractionResult.SUCCESS; }
                return InteractionResult.PASS;
            }
            if (!player.getUUID().equals(owner)) return InteractionResult.PASS;
            if (stack.is(Items.BEEF)) healWith(player, stack);
            else if (stack.is(Items.DEAD_BUSH)) setFree(player, stack);
            else if (!isVehicle()) toggleSit();
            return InteractionResult.SUCCESS;
        }
        @Override protected SoundEvent getAmbientSound() { return isResting() ? null : ClassicMobs.sound("leon_living"); }
        @Override protected SoundEvent getHurtSound(DamageSource source) { return ClassicMobs.sound("leon_hit"); }
        @Override protected SoundEvent getDeathSound() { return ClassicMobs.sound("leon_death"); }
        @Override protected float getSoundVolume() { return 1.75f; }
        @Override public float getVoicePitch() { return 0.85f; }
    }
}
