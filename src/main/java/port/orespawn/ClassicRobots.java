package port.orespawn;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.Difficulty;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;

/**
 * The robots of OreSpawn 1.7.10: the giant Spider Robot (anyone climbs on), the Red Ant Robot (built from a kit it is
 * yours; found wild it attacks) and the Spider Driver, a spider that climbs into an empty Spider Robot and drives it at
 * whatever it wants to kill. The robots hover over the ground on legs that look for footing (RobotLegs) and, while
 * someone rides them, bite whatever is in front and stamp on what is a bit further away.
 */
final class ClassicRobots {
    private ClassicRobots() {}

    static boolean handles(String id) {
        return switch (id) { case "spider_robot", "ant_robot", "spider_driver" -> true; default -> false; };
    }
    static EntityType.EntityFactory<Creatures.Creature> factory(String id) {
        return switch (id) {
            case "spider_robot" -> SpiderRobot::new;
            case "ant_robot" -> AntRobot::new;
            default -> SpiderDriver::new;
        };
    }
    static Vec3 seat(String id) {
        return id.equals("spider_robot") ? new Vec3(0, 2.625, -3.0) : new Vec3(0, 0.55, -1.25);
    }
    private static boolean spiderKin(LivingEntity e) {
        var key = net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(e.getType()).getPath();
        return e instanceof SpiderRobot || e instanceof SpiderDriver || key.equals("spider") || key.equals("cave_spider");
    }
    /** MyUtils.isIgnoreable: the bugs nobody bothers with. */
    private static boolean ignorable(LivingEntity e) {
        return ClassicCritters.isSpecies(e, "red_ant", "rainbow_ant", "unstable_ant", "ant", "termite", "butterfly", "moth", "mosquito", "dragonfly", "firefly");
    }

    abstract static class Robot extends Creatures.Creature implements ClassicCritters.Animated {
        private static final EntityDataAccessor<Integer> ATTACKING = SynchedEntityData.defineId(Robot.class, EntityDataSerializers.INT);
        /** Client only: the legs. */
        RobotLegs legs;
        int playing, rideTicker;

        Robot(EntityType<? extends PathfinderMob> type, Level level) {
            super(type, level);
            setNoGravity(true);
            setPersistenceRequired();
            xpReward = (int)(MobConfig.health(species()) / 2);
        }
        abstract boolean ant();
        /** Hover height over the ground, alone and ridden. */
        abstract double hover(boolean ridden);
        abstract double maxSpeed();
        abstract double strikeReach();
        abstract int strikeOneIn();
        abstract int stampOneIn();
        abstract double stampMin();
        abstract double stampMax();
        abstract double strikeKnock();
        abstract boolean spares(LivingEntity e);

        @Override protected void defineSynchedData(SynchedEntityData.Builder builder) { super.defineSynchedData(builder); builder.define(ATTACKING, 0); }
        @Override public int activity() { return entityData.get(ATTACKING); }
        boolean attacking() { return activity() != 0; }
        void setAttacking(boolean a) { entityData.set(ATTACKING, a ? 1 : 0); }

        @Override protected void registerGoals() {
            goalSelector.addGoal(0, new LookAtPlayerGoal(this, Player.class, 12));
            goalSelector.addGoal(1, new RandomLookAroundGoal(this));
        }
        @Override public boolean removeWhenFarAway(double distance) { return false; }
        @Override public boolean isPushable() { return false; }
        @Override public LivingEntity getControllingPassenger() { return getFirstPassenger() instanceof Player p ? p : null; }

        /** The classic attackEntityFrom: walls, cactus, fire, magic and hunger do nothing. */
        @Override public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            if (source.is(DamageTypes.IN_WALL) || source.is(DamageTypes.CACTUS) || source.is(DamageTypes.IN_FIRE) || source.is(DamageTypes.ON_FIRE)
                    || source.is(DamageTypes.MAGIC) || source.is(DamageTypes.STARVE) || source.is(DamageTypes.FALL)) return false;
            return super.hurtServer(level, source, amount);
        }

        @Override protected void tickRidden(Player player, Vec3 input) {
            super.tickRidden(player, input);
            setYRot(Mth.rotLerp(0.25f, getYRot(), player.getYRot()));
            setXRot(0);
            yRotO = getYRot();
            yBodyRot = yHeadRot = getYRot();
        }
        @Override protected Vec3 getRiddenInput(Player player, Vec3 input) { return new Vec3(0, 0, player.zza); }

        /** onLivingUpdate with a rider: speed builds up by 0.05 a tick to the top speed (backwards a quarter) and fades. */
        @Override public void travel(Vec3 input) {
            if (getControllingPassenger() instanceof Player) {
                double speed = getDeltaMovement().horizontalDistance();
                var m = getDeltaMovement();
                double heading = Math.atan2(m.z, m.x), facing = Math.toRadians(getYRot() + 90);
                double off = Math.abs(Mth.wrapDegrees(Math.toDegrees(heading - facing)));
                if (speed > 0.01 && off > 86) speed = -speed;
                if (input.z > 0) speed = Math.min(speed + 0.05, maxSpeed());
                else if (input.z < 0) speed = Math.max(speed - 0.05, -0.25);
                double vx = Math.cos(facing) * speed, vz = Math.sin(facing) * speed;
                setDeltaMovement(vx, m.y, vz);
                move(MoverType.SELF, getDeltaMovement());
                setDeltaMovement(getDeltaMovement().multiply(0.98, 0.98, 0.98));
                calculateEntityAnimation(false);
                return;
            }
            super.travel(input);
            setDeltaMovement(getDeltaMovement().multiply(0.8, 1, 0.8));
        }
        void goThisWay(double mx, double mz) { var m = getDeltaMovement(); setDeltaMovement(mx, m.y, mz); }

        @Override public void aiStep() {
            super.aiStep();
            resetFallDistance();
            clearFire();
            yBodyRot = getYRot();
            if (level().isClientSide()) {
                if (legs == null) legs = new RobotLegs(ant(), this);
                legs.update(this);
                exhaust();
                return;
            }
            // Hover: rise while the ground is within the hover height, sink slowly when there is none.
            double gh = hover(isVehicle());
            var below = BlockPos.containing(getX(), getY() - gh + 1, getZ());
            boolean ground = solid(below) || solid(below.below());
            var m = getDeltaMovement();
            double dy = ground ? Math.min(m.y + (isVehicle() ? 0.06 : 0.12), 0.3) : m.y - (isVehicle() ? 0.02 : 0.03);
            setDeltaMovement(Mth.clamp(m.x, -1.25, 1.25), Mth.clamp(dy, -0.85, 0.85), Mth.clamp(m.z, -1.25, 1.25));
            rideTicker += random.nextInt(3);
            if (playing > 0) playing--;
            if (isVehicle() && playing == 0 && random.nextInt(80) == 1) {
                var s = ClassicMobs.sound("robotspider");
                if (s != null) playSound(s, ant() ? 0.35f : 0.45f, 1);
                playing = 125;
            }
            if (isVehicle() && level().getDifficulty() != Difficulty.PEACEFUL) ridden((ServerLevel)level());
        }
        private boolean solid(BlockPos pos) {
            var state = level().getBlockState(pos);
            return !state.isAir() && state.getFluidState().isEmpty();
        }
        /** Smoke, flames and sparks from the tail end. */
        private void exhaust() {
            float f = ant() ? 3 : 8;
            double dx = f * Math.cos(Math.toRadians(getYRot() - 90)), dz = f * Math.sin(Math.toRadians(getYRot() - 90)), y = getY() + (ant() ? 0.5 : 2);
            if (random.nextInt(ant() ? 18 : 8) == 0) level().addParticle(ParticleTypes.FLAME, getX() + dx, y, getZ() + dz, dx / f / 20, 0, dz / f / 20);
            if (random.nextInt(ant() ? 7 : 2) == 0) level().addParticle(ParticleTypes.SMOKE, getX() + dx, y, getZ() + dz, dx / f / 20, 0, dz / f / 20);
            if (random.nextInt(ant() ? 16 : 10) == 0) level().addParticle(ParticleTypes.FIREWORK, getX() + dx, y, getZ() + dz, dx / f / 20, (random.nextFloat() - random.nextFloat()) / 5, dz / f / 20);
        }

        /** With a rider: stamp on what is a bit away now and then, bite what is in front and close. */
        void ridden(ServerLevel level) {
            if (random.nextInt(stampOneIn()) == 0) stamp(level);
            if (random.nextInt(strikeOneIn()) == 0) {
                var e = findTarget(20, 12, true);
                if (e == null) { setAttacking(false); return; }
                double reach = strikeReach() + e.getBbWidth() / 2;
                if (distanceToSqr(e) < reach * reach) { setAttacking(true); strike(level, e, (float)getAttributeValue(Attributes.ATTACK_DAMAGE), strikeKnock(), 0.15); }
            }
        }
        void stamp(ServerLevel level) {
            for (var e : level.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(20, 8, 20), e -> e != this && e.isAlive() && !spares(e) && !hasPassenger(e))) {
                double d = Math.sqrt(distanceToSqr(e));
                if (d < stampMin() || d > stampMax() || e instanceof Player p && p.isCreative()) continue;
                strike(level, e, (float)getAttributeValue(Attributes.ATTACK_DAMAGE) / 10, 0.6, 0.1);
            }
        }
        void strike(ServerLevel level, LivingEntity e, float damage, double knock, double lift) {
            boolean hit = e.hurtServer(level, damageSources().mobAttack(this), damage);
            if (!hit) return;
            double angle = Math.atan2(e.getZ() - getZ(), e.getX() - getX());
            e.push(Math.cos(angle) * knock, lift * (!e.isAlive() || e instanceof Player ? 2 : 1), Math.sin(angle) * knock);
        }
        /** isSuitableTarget: not the rider nor its own kind, seen, and close or in front (within 0.75 rad). */
        LivingEntity findTarget(double h, double v, boolean ahead) {
            var rider = getFirstPassenger();
            return level().getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(h, v, h), e -> {
                if (e == this || !e.isAlive() || e == rider || spares(e) || ignorable(e) || !getSensing().hasLineOfSight(e)) return false;
                if (e instanceof Player p && (p.isCreative() || p.isSpectator())) return false;
                if (!ahead || distanceToSqr(e) < 36) return true;
                double rr = Math.atan2(e.getZ() - getZ(), e.getX() - getX()), facing = Math.toRadians((getYRot() + 90) % 360);
                return Math.abs(Mth.wrapDegrees(Math.toDegrees(rr - facing))) <= Math.toDegrees(0.75);
            }).stream().min(java.util.Comparator.comparingDouble(this::distanceToSqr)).orElse(null);
        }

        /** Iron ingots repair up to 100; an empty hand climbs on (if nobody else is riding). */
        @Override protected InteractionResult mobInteract(Player player, InteractionHand hand) {
            var stack = player.getItemInHand(hand);
            if (stack.is(Items.IRON_INGOT) && distanceToSqr(player) < 25) {
                if (!level().isClientSide()) {
                    float missing = Math.min(100, getMaxHealth() - getHealth());
                    if (missing > 0) heal(missing);
                    stack.consume(1, player);
                }
                return InteractionResult.SUCCESS;
            }
            if (isVehicle()) return InteractionResult.SUCCESS;
            if (!level().isClientSide() && distanceToSqr(player) < 16 + getBbWidth() * getBbWidth()) {
                player.startRiding(this);
                var s = ClassicMobs.sound("robotspidermount");
                if (s != null) playSound(s, ant() ? 0.45f : 0.65f, 1);
            }
            return InteractionResult.SUCCESS;
        }

        /** Redstone gear: dust, repeaters, comparators, blocks, dispensers, pistons, levers and pressure plates. */
        @Override protected void dropCustomDeathLoot(ServerLevel level, DamageSource source, boolean recent) {
            super.dropCustomDeathLoot(level, source, recent);
            Item[] loot = {Items.REDSTONE, Items.REPEATER, Items.COMPARATOR, Items.REDSTONE_BLOCK, Items.DISPENSER, Items.STICKY_PISTON,
                Items.PISTON, Items.LEVER, Items.REDSTONE_BLOCK, Items.HEAVY_WEIGHTED_PRESSURE_PLATE, Items.IRON_INGOT};
            int rolls = ant() ? 7 + random.nextInt(7) : 14 + random.nextInt(14);
            for (int i = 0; i < rolls; i++) {
                int pick = random.nextInt(ant() ? 12 : 15);
                if (pick < 10 || ant() && pick == 10) spawnAtLocation(level, new ItemStack(loot[pick]));
            }
        }
    }

    /** Spider Robot: 1500 health, 100 attack, 16 armour; 3.25 wide. Bites 12 blocks ahead, stamps 12 to 18 away. */
    static final class SpiderRobot extends Robot {
        SpiderRobot(EntityType<? extends PathfinderMob> type, Level level) { super(type, level); }
        @Override boolean ant() { return false; }
        @Override double hover(boolean ridden) { return ridden ? 4.25 : 1.55; }
        @Override double maxSpeed() { return 0.45; }
        @Override double strikeReach() { return 12; }
        @Override int strikeOneIn() { return 15; }
        @Override int stampOneIn() { return 40; }
        @Override double stampMin() { return 12; }
        @Override double stampMax() { return 18; }
        @Override double strikeKnock() { return 1.2; }
        @Override boolean spares(LivingEntity e) { return spiderKin(e); }
    }

    /** Red Ant Robot: 300 health, 30 attack, 16 armour. Built from a kit it waits for a rider; wild, it hunts. */
    static final class AntRobot extends Robot {
        boolean owned;
        AntRobot(EntityType<? extends PathfinderMob> type, Level level) { super(type, level); }
        @Override boolean ant() { return true; }
        @Override double hover(boolean ridden) { return ridden ? 2.25 : 1.75; }
        @Override double maxSpeed() { return 0.3; }
        @Override double strikeReach() { return 6; }
        @Override int strikeOneIn() { return 9; }
        @Override int stampOneIn() { return 50; }
        @Override double stampMin() { return 6; }
        @Override double stampMax() { return 9; }
        @Override double strikeKnock() { return 0.7; }
        @Override boolean spares(LivingEntity e) { return e instanceof AntRobot; }
        @Override protected InteractionResult mobInteract(Player player, InteractionHand hand) {
            return owned ? super.mobInteract(player, hand) : InteractionResult.PASS;
        }
        /** updateAITasks of a wild one: stamp, chase what it sees within 24 blocks and bite within 6. */
        @Override protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            if (owned || isVehicle() || level.getDifficulty() == Difficulty.PEACEFUL) return;
            if (random.nextInt(20) == 0) stamp(level);
            if (random.nextInt(150) == 0) setTarget(null);
            var e = getTarget();
            if (e != null && !e.isAlive()) { setTarget(null); e = null; }
            if (e == null) e = findTarget(24, 12, false);
            if (e == null) { setAttacking(false); return; }
            getLookControl().setLookAt(e, 10, 10);
            if (distanceToSqr(e) > 16) {
                double dd = Math.atan2(e.getZ() - getZ(), e.getX() - getX());
                goThisWay(0.2 * Math.cos(dd), 0.2 * Math.sin(dd));
                setYRot((float)Math.toDegrees(dd) - 90);
                yBodyRot = getYRot();
            }
            if (random.nextInt(15) == 0) {
                double reach = 6 + e.getBbWidth() / 2;
                boolean close = distanceToSqr(e) < reach * reach;
                setAttacking(close);
                if (close) strike(level, e, (float)getAttributeValue(Attributes.ATTACK_DAMAGE), 0.7, 0.1);
            }
        }
        @Override protected void addAdditionalSaveData(ValueOutput out) { super.addAdditionalSaveData(out); out.putBoolean("AntRobotOwned", owned); }
        @Override protected void readAdditionalSaveData(ValueInput in) { super.readAdditionalSaveData(in); owned = in.getBooleanOr("AntRobotOwned", false); }
    }

    /**
     * Spider Driver: a spider (16 health, 20 armour on foot, 8 when driving) that heads for an empty Spider Robot within
     * 25 blocks, climbs in and steers it towards anything it sees within 35 blocks. Bites poison half of the time.
     */
    static final class SpiderDriver extends Creatures.Creature {
        SpiderDriver(EntityType<? extends PathfinderMob> type, Level level) { super(type, level); xpReward = 5; }
        @Override public int getArmorValue() { return isPassenger() ? 8 : 20; }
        @Override public boolean removeWhenFarAway(double distance) { return !isPassenger() && super.removeWhenFarAway(distance); }
        @Override protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            if (level.getDifficulty() == Difficulty.PEACEFUL) return;
            if (!isPassenger() && random.nextInt(5) == 0) {
                var robot = level.getEntitiesOfClass(SpiderRobot.class, getBoundingBox().inflate(25, 15, 25), r -> !r.isVehicle())
                    .stream().min(java.util.Comparator.comparingDouble(this::distanceToSqr)).orElse(null);
                if (robot != null) {
                    getLookControl().setLookAt(robot, 10, 10);
                    double reach = 4 + robot.getBbWidth() / 2;
                    if (distanceToSqr(robot) < reach * reach) startRiding(robot);
                    else getNavigation().moveTo(robot, 1.0);
                }
            }
            if (getVehicle() instanceof SpiderRobot robot && random.nextInt(4) == 0) {
                var e = level.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(35, 15, 35), t -> t != this && t.isAlive() && !spiderKin(t) && !ignorable(t)
                        && getSensing().hasLineOfSight(t) && (t instanceof Player p ? !p.isCreative() && !p.isSpectator() : distanceToSqr(t) >= 36))
                    .stream().min(java.util.Comparator.comparingDouble(this::distanceToSqr)).orElse(null);
                if (e != null) {
                    double reach = 11 + e.getBbWidth() / 2;
                    if (distanceToSqr(e) >= reach * reach) {
                        double dd = Math.atan2(e.getZ() - getZ(), e.getX() - getX());
                        robot.goThisWay(0.35 * Math.cos(dd), 0.35 * Math.sin(dd));
                        robot.setYRot((float)Math.toDegrees(dd) - 90);
                        robot.yBodyRot = robot.getYRot();
                    }
                }
            }
        }
        @Override public boolean doHurtTarget(ServerLevel level, Entity target) {
            if (!super.doHurtTarget(level, target)) return false;
            if (target instanceof LivingEntity victim && random.nextInt(2) == 0) victim.addEffect(new MobEffectInstance(MobEffects.POISON, 60, 0), this);
            return true;
        }
        @Override protected net.minecraft.sounds.SoundEvent getAmbientSound() { return SoundEvents.SPIDER_AMBIENT; }
        @Override protected net.minecraft.sounds.SoundEvent getHurtSound(DamageSource source) { return SoundEvents.SPIDER_HURT; }
        @Override protected net.minecraft.sounds.SoundEvent getDeathSound() { return SoundEvents.SPIDER_DEATH; }
    }

    /** ItemSpiderRobotKit: used on a block it builds the robot there (an ant robot built this way is yours). */
    static final class RobotKit extends Item {
        final String robot;
        RobotKit(Properties properties, String robot) { super(properties); this.robot = robot; }
        @Override public InteractionResult useOn(UseOnContext context) {
            if (!(context.getLevel() instanceof ServerLevel server)) return InteractionResult.SUCCESS;
            var pos = context.getClickedPos();
            var mob = Creatures.SPECIES.get(robot).type().get().create(server, EntitySpawnReason.SPAWN_ITEM_USE);
            if (mob == null) return InteractionResult.FAIL;
            mob.snapTo(pos.getX() + 0.5, pos.getY() + 1.01, pos.getZ() + 0.5, context.getRotation(), 0);
            var stack = context.getItemInHand();
            if (stack.has(net.minecraft.core.component.DataComponents.CUSTOM_NAME)) mob.setCustomName(stack.get(net.minecraft.core.component.DataComponents.CUSTOM_NAME));
            if (mob instanceof AntRobot ant) ant.owned = true;
            server.addFreshEntity(mob);
            server.playSound(null, pos, SoundEvents.GENERIC_EXPLODE.value(), SoundSource.BLOCKS, 1, server.getRandom().nextFloat() * 0.2f + 0.9f);
            if (context.getPlayer() != null) stack.consume(1, context.getPlayer());
            return InteractionResult.SUCCESS;
        }
    }
}
