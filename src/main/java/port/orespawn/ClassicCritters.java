package port.orespawn;

import java.util.Comparator;
import java.util.function.Predicate;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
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
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.navigation.GroundPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.SpawnerBlockEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/**
 * Small classic creatures of OreSpawn 1.7.10, each copied from its own class: Cricket, Frog, Coin, T-shirt, Cliff Racer,
 * Gold Fish, Flounder, Whale, Peacock, Rat and Ruby Bird. Gold and Enchanted Cows are Red Cows with richer drops, and the
 * Gazelle is a Companion; both live elsewhere.
 */
final class ClassicCritters {
    private ClassicCritters() {}

    /** What the classic model reads from the entity (singing, blinking, attacking): CreatureFrame.activity. */
    interface Animated { int activity(); }

    static boolean handles(String id) {
        return switch (id) {
            case "cricket", "frog", "coin", "tshirt", "cliff_racer", "goldfish", "flounder", "whale", "peacock", "rat", "ruby_bird" -> true;
            default -> false;
        };
    }

    static EntityType.EntityFactory<Creatures.Creature> factory(String id) {
        return switch (id) {
            case "cricket" -> Cricket::new;
            case "frog" -> Frog::new;
            case "coin", "tshirt" -> Trinket::new;
            case "cliff_racer", "goldfish" -> Glider::new;
            case "flounder", "whale" -> Amphibian::new;
            case "peacock" -> Peacock::new;
            case "rat" -> Rat::new;
            case "ruby_bird" -> RubyBird::new;
            default -> throw new IllegalArgumentException(id);
        };
    }

    /** The classic registered most of them as ambient creatures (bats' category), whales and flounders in the water. */
    static MobCategory category(String id) {
        return switch (id) {
            case "cricket", "coin", "tshirt", "cliff_racer", "goldfish", "peacock", "ruby_bird", "chipmunk" -> MobCategory.AMBIENT;
            case "flounder", "whale" -> MobCategory.WATER_CREATURE;
            case "rat" -> MobCategory.MONSTER;
            default -> null;
        };
    }

    static int xp(String id) {
        return switch (id) {
            case "cricket" -> 1; case "frog", "cliff_racer", "goldfish", "flounder", "rat", "gazelle" -> 5; case "peacock" -> 8;
            case "coin" -> 10; case "tshirt", "whale" -> 40; case "ruby_bird" -> 5;
            default -> -1;
        };
    }

    static SoundEvent sound(String name) { return ClassicMobs.sound(name); }
    static SoundEvent orespawn(String name) {
        return net.minecraft.core.registries.BuiltInRegistries.SOUND_EVENT.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("orespawn", name));
    }

    private static int buddies(ServerLevelAccessor level, EntityType<?> type, BlockPos pos, double h, double v) {
        return level.getEntitiesOfClass(Entity.class, new AABB(pos).inflate(h, v, h), e -> e.getType() == type).size();
    }
    private static boolean nearSpawner(ServerLevelAccessor level, BlockPos pos) {
        for (BlockPos near : BlockPos.betweenClosed(pos.offset(-2, 0, -2), pos.offset(1, 4, 1)))
            if (level.getBlockEntity(near) instanceof SpawnerBlockEntity) return true;
        return false;
    }

    /** getCanSpawnHere of each classic class. */
    static boolean canSpawn(EntityType<Creatures.Creature> type, ServerLevelAccessor level, EntitySpawnReason reason, BlockPos pos, RandomSource random) {
        if (reason == EntitySpawnReason.SPAWNER || reason == EntitySpawnReason.COMMAND) return true;
        String id = net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(type).getPath();
        boolean day = level.getLevel().isBrightOutside();
        return switch (id) {
            case "cricket" -> pos.getY() >= 30 && buddies(level, type, pos, 20, 10) <= 5;
            case "frog" -> pos.getY() >= 50 && day && (!level.getLevel().dimension().equals(Termite.CRYSTAL) || random.nextInt(20) == 1)
                && buddies(level, type, pos, 20, 8) <= 5;
            case "coin", "tshirt" -> day && pos.getY() >= 50 && buddies(level, type, pos, 20, 8) == 0;
            case "cliff_racer" -> pos.getY() >= 50;
            case "flounder" -> pos.getY() >= 50 && day && random.nextInt(20) == 1 && buddies(level, type, pos, 16, 8) <= 10;
            case "whale" -> pos.getY() >= 50 && day && random.nextInt(50) == 1 && buddies(level, type, pos, 32, 8) == 0;
            case "peacock" -> {
                for (int k = -1; k < 1; k++) for (int j = -1; j < 1; j++) for (int i = 1; i < 3; i++)
                    if (!level.isEmptyBlock(pos.offset(j, i, k))) yield false;
                yield day && pos.getY() >= 50 && pos.getY() <= 100 && buddies(level, type, pos, 16, 10) <= 2;
            }
            case "rat" -> {
                if (nearSpawner(level, pos)) yield true;
                if (level.getDifficulty() == Difficulty.PEACEFUL || !Monster.isDarkEnoughToSpawn(level, pos, random)) yield false;
                if (level.getLevel().dimension().equals(Termite.CRYSTAL)) {
                    if (pos.getY() > 50) yield false;
                    int air = 0;
                    for (int k = -1; k <= 1; k++) for (int j = -1; j <= 1; j++) if (level.isEmptyBlock(pos.offset(j, 1, k))) air++;
                    if (air < 4) yield false;
                }
                yield buddies(level, type, pos, 20, 10) <= 8;
            }
            default -> true;
        };
    }

    /** jumpAround of Cricket and Frog: a hop of random height and length. */
    static void hop(Creatures.Creature mob, float up, float upRandom, float push, float pushRandom, boolean randomDirection) {
        var random = mob.getRandom();
        float f = push + Math.abs(random.nextFloat() * pushRandom);
        double angle = randomDirection ? random.nextFloat() * Math.PI * 2 : Math.toRadians(mob.getYRot());
        var motion = mob.getDeltaMovement();
        double dx = randomDirection ? f * Math.sin(angle) : -f * Math.sin(angle);
        mob.setDeltaMovement(motion.x + dx, motion.y + up + Math.abs(random.nextFloat() * upRandom), motion.z + f * Math.cos(angle));
        mob.setPos(mob.getX(), mob.getY() + (randomDirection ? 0.25 : 0.35), mob.getZ());
    }

    /** scan_it of Flounder and Whale: nearest water in growing shells around the feet, up to ten blocks out. */
    static boolean seekWater(PathfinderMob mob) {
        BlockPos best = nearest(mob, BlockPos.containing(mob.getX(), mob.getY() - 1, mob.getZ()), 10, 4, 5,
            pos -> mob.level().getFluidState(pos).is(FluidTags.WATER));
        if (best == null) return false;
        mob.getNavigation().moveTo(best.getX(), best.getY() - 1, best.getZ(), 1.0);
        return true;
    }

    /** The classic shell scan: rings of growing radius (height capped), skipping every other ring past {@code skipFrom}. */
    static BlockPos nearest(PathfinderMob mob, BlockPos center, int reach, int heightCap, int skipFrom, Predicate<BlockPos> wanted) {
        BlockPos best = null;
        int closest = Integer.MAX_VALUE;
        for (int i = 1; i <= reach; i++) {
            int dy = Math.min(i, heightCap);
            for (BlockPos pos : BlockPos.betweenClosed(center.offset(-i, -dy, -i), center.offset(i, dy, i))) {
                int dx = pos.getX() - center.getX(), y = pos.getY() - center.getY(), dz = pos.getZ() - center.getZ();
                if (Math.abs(dx) != i && Math.abs(y) != dy && Math.abs(dz) != i) continue;
                if (!wanted.test(pos)) continue;
                int d = dx * dx + y * y + dz * dz;
                if (d < closest) { closest = d; best = pos.immutable(); }
            }
            if (best != null) break;
            if (i >= skipFrom) i++;
        }
        return best;
    }

    static LivingEntity closest(Mob mob, AABB box, Predicate<LivingEntity> wanted) {
        return mob.level().getEntitiesOfClass(LivingEntity.class, box, e -> e != mob && e.isAlive() && mob.getSensing().hasLineOfSight(e) && wanted.test(e))
            .stream().min(Comparator.comparingDouble(mob::distanceToSqr)).orElse(null);
    }

    static boolean isSpecies(Entity e, String... ids) {
        if (!(e instanceof Creatures.Creature c)) return false;
        for (String id : ids) if (c.species().equals(id)) return true;
        return false;
    }

    // ---------------------------------------------------------------------------------------------------------------

    /** Cricket: hops about now and then and sings (half of its calls), which lifts its back legs in the model. */
    static class Cricket extends Creatures.Creature implements Animated {
        private static final EntityDataAccessor<Integer> SINGING = SynchedEntityData.defineId(Cricket.class, EntityDataSerializers.INT);
        int singing, jumpcount;
        Cricket(EntityType<? extends PathfinderMob> type, Level level) { super(type, level); xpReward = xp(species()); }
        @Override protected void defineSynchedData(SynchedEntityData.Builder builder) { super.defineSynchedData(builder); builder.define(SINGING, 0); }
        @Override public int activity() { return entityData.get(SINGING); }
        @Override protected void registerGoals() {
            goalSelector.addGoal(0, new PanicGoal(this, 1.4));
            goalSelector.addGoal(1, new WaterAvoidingRandomStrollGoal(this, 1.0));
        }
        int jumpChance() { return 50; }
        void hopNow() { hop(this, 0.55f, 0.35f, 0.3f, 0.25f, true); }
        @Override public void aiStep() {
            super.aiStep();
            resetFallDistance();
            if (level().isClientSide()) return;
            if (singing != 0 && --singing <= 0) entityData.set(SINGING, 0);
            if (jumpcount > 0) jumpcount--;
            if (jumpcount == 0 && random.nextInt(jumpChance()) == 1) { hopNow(); jumpcount = 50; }
        }
        int singTime() { return 40; }
        String call() { return "cricket"; }
        @Override protected SoundEvent getAmbientSound() {
            if (random.nextInt(2) == 0) return null;
            singing = singTime();
            entityData.set(SINGING, singing);
            return sound(call());
        }
        @Override protected SoundEvent getHurtSound(DamageSource source) { return null; }
        @Override protected SoundEvent getDeathSound() { return null; }
        @Override protected float getSoundVolume() { return 0.7f; }
    }

    /**
     * Frog: a bigger cricket that eats bugs (ants, butterflies, crickets, mosquitoes, fireflies and small worms) and hops
     * away when hit. Drops four slime balls. Kissing it (sneak with an empty hand) turns it into a princess or a prince.
     */
    static final class Frog extends Cricket {
        Frog(EntityType<? extends PathfinderMob> type, Level level) { super(type, level); }
        @Override protected void registerGoals() {
            goalSelector.addGoal(0, new FloatGoal(this));
            goalSelector.addGoal(1, new PanicGoal(this, 1.4));
            goalSelector.addGoal(2, new RandomStrollGoal(this, 1.0));
        }
        @Override public boolean canBreatheUnderwater() { return true; }
        @Override int jumpChance() { return 70; }
        @Override void hopNow() { hop(this, 0.75f, 0.55f, 0.7f, 0.75f, false); }
        /** Kissing a frog (sneaking, empty hand) turns it into a princess or a prince (ClassicPartners). */
        @Override protected net.minecraft.world.InteractionResult mobInteract(net.minecraft.world.entity.player.Player player, net.minecraft.world.InteractionHand hand) {
            var kissed = ClassicPartners.kiss(this, player, hand);
            return kissed != net.minecraft.world.InteractionResult.PASS ? kissed : super.mobInteract(player, hand);
        }
        @Override int singTime() { return 35; }
        @Override String call() { return "frog"; }
        @Override protected SoundEvent getHurtSound(DamageSource source) { return sound("scorpion_hit"); }
        @Override protected SoundEvent getDeathSound() { return orespawn("entity.misc.big_splat"); }
        @Override public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            boolean hurt = super.hurtServer(level, source, amount);
            if (jumpcount <= 0) { hopNow(); jumpcount = 25; }
            return hurt;
        }
        @Override protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            if (random.nextInt(12) != 0 || level.getDifficulty() == Difficulty.PEACEFUL) return;
            var prey = closest(this, getBoundingBox().inflate(8, 3, 8),
                e -> isSpecies(e, "ant", "red_ant", "rainbow_ant", "unstable_ant", "butterfly", "cricket", "mosquito", "firefly", "small_worm"));
            if (prey == null) return;
            getNavigation().moveTo(prey, 1.25);
            if (distanceToSqr(prey) < 6) {
                prey.hurtServer(level, damageSources().mobAttack(this), 3);
                if (!prey.isAlive()) heal(1);
            }
        }
    }

    /** Coin and T-shirt: they just sit there (the coin turning) until someone knocks them over for loot. */
    static final class Trinket extends Creatures.Creature {
        Trinket(EntityType<? extends PathfinderMob> type, Level level) { super(type, level); xpReward = xp(species()); }
        @Override protected void registerGoals() { if (species().equals("coin")) goalSelector.addGoal(0, new RandomLookAroundGoal(this)); }
        @Override protected SoundEvent getAmbientSound() { return null; }
        @Override protected SoundEvent getHurtSound(DamageSource source) { return null; }
        @Override protected SoundEvent getDeathSound() { return null; }
        @Override public boolean isPushable() { return false; }
    }

    /**
     * Cliff Racer and Gold Fish: bat-style fliers. They pick a free spot 5 to 15 blocks away that they can see, steer
     * towards it and pick another when they arrive (or one time in 300); gravity stays on but is damped. The gold fish
     * swims through the air of the island sky between heights 120 and 140 and leaves at night.
     */
    static final class Glider extends Creatures.Creature {
        private BlockPos flightTarget;
        Glider(EntityType<? extends PathfinderMob> type, Level level) { super(type, level); xpReward = xp(species()); }
        private boolean fish() { return species().equals("goldfish"); }
        @Override protected void registerGoals() { goalSelector.addGoal(0, new RandomLookAroundGoal(this)); }
        @Override public void tick() {
            super.tick();
            var motion = getDeltaMovement();
            setDeltaMovement(motion.x, motion.y * 0.6, motion.z);
            resetFallDistance();
        }
        @Override public boolean canBreatheUnderwater() { return fish(); }
        private boolean canSee(BlockPos to) {
            var from = new Vec3(getX(), getY() + 0.75, getZ());
            return level().clip(new ClipContext(from, Vec3.atLowerCornerOf(to), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this)).getType() == HitResult.Type.MISS;
        }
        @Override protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            if (flightTarget == null) flightTarget = blockPosition();
            int updown = !fish() ? 0 : getY() < 120 ? 2 : getY() > 140 ? -2 : 0;
            if (random.nextInt(300) == 0 || flightTarget.closerToCenterThan(position(), 2.1)) {
                int spread = fish() ? 5 : 10;
                for (int tries = 50; tries > 0; tries--) {
                    int dx = (random.nextInt(spread) + 5) * (random.nextBoolean() ? -1 : 1), dz = (random.nextInt(spread) + 5) * (random.nextBoolean() ? -1 : 1);
                    var spot = BlockPos.containing(getX() + dx, getY() + random.nextInt(11) - 5 + updown, getZ() + dz);
                    if (level.isEmptyBlock(spot) && canSee(spot)) { flightTarget = spot; break; }
                }
            }
            double vx = flightTarget.getX() + 0.4 - getX(), vy = flightTarget.getY() + 0.1 - getY(), vz = flightTarget.getZ() + 0.4 - getZ();
            var m = getDeltaMovement();
            setDeltaMovement(m.x + (Math.signum(vx) * 0.4 - m.x) * 0.3, m.y + (Math.signum(vy) * 0.7 - m.y) * 0.2, m.z + (Math.signum(vz) * 0.4 - m.z) * 0.3);
            m = getDeltaMovement();
            float heading = (float)(Math.atan2(m.z, m.x) * 180 / Math.PI) - 90;
            setYRot(getYRot() + Mth.wrapDegrees(heading - getYRot()) / 6);
            yBodyRot = getYRot();
        }
        @Override public boolean removeWhenFarAway(double distance) {
            return fish() ? !level().isBrightOutside() && super.removeWhenFarAway(distance) : super.removeWhenFarAway(distance);
        }
        @Override protected SoundEvent getAmbientSound() { return fish() ? SoundEvents.GENERIC_SPLASH : sound("cliffracer"); }
        @Override protected SoundEvent getHurtSound(DamageSource source) { return fish() ? SoundEvents.GENERIC_SPLASH : null; }
        @Override protected SoundEvent getDeathSound() { return fish() ? sound("little_splat") : null; }
        @Override protected float getSoundVolume() { return 0.45f; }
    }

    /**
     * Flounder and Whale: they walk the sea floor and float at the surface. On land they look for water up to ten blocks
     * away and dry out if there is none (the whale four times faster); in the water they heal. Crystal apples breed them;
     * the whale follows fish and now and then blows a spout of bubbles and spray.
     */
    static final class Amphibian extends BreedingCreature {
        private int spray, sprayTimer;
        Amphibian(EntityType<? extends PathfinderMob> type, Level level) { super(type, level); xpReward = xp(species()); }
        private boolean whale() { return species().equals("whale"); }
        @Override public boolean canBreatheUnderwater() { return true; }
        @Override protected PathNavigation createNavigation(Level level) {
            var navigation = new GroundPathNavigation(this, level);
            navigation.setCanFloat(true);
            return navigation;
        }
        @Override protected void registerGoals() {
            goalSelector.addGoal(0, new FloatGoal(this));
            if (whale()) goalSelector.addGoal(2, new TemptGoal(this, 1.2, Ingredient.of(Items.COD, Items.SALMON, Items.TROPICAL_FISH, Items.PUFFERFISH), false));
            else goalSelector.addGoal(3, new AvoidEntityGoal<>(this, Player.class, 8, 1.0, 1.4));
            goalSelector.addGoal(4, new PanicGoal(this, 1.5));
            goalSelector.addGoal(5, new LookAtPlayerGoal(this, Player.class, 12));
            goalSelector.addGoal(6, new RandomStrollGoal(this, 1.0));
            goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        }
        @Override public void tick() {
            super.tick();
            if (!whale()) return;
            if (spray == 0) {
                if (sprayTimer > 0) sprayTimer--;
                if (sprayTimer == 0) { sprayTimer = 250 + random.nextInt(250); spray = 25 + random.nextInt(25); }
            }
            if (spray > 0) {
                if (level().isClientSide()) for (int i = 0; i < 20; i++) {
                    double d = random.nextDouble() * 0.75; d *= d;
                    double dir = random.nextDouble() * 2 * Math.PI - Math.PI;
                    double dx = Math.cos(dir) * d / 2, dz = Math.sin(dir) * d / 2;
                    dir += Math.PI / 2;
                    level().addParticle(i < 10 ? ParticleTypes.BUBBLE : ParticleTypes.SPLASH, getX() + dx, getY() + 1 + d, getZ() + dz,
                        Math.cos(dir) * random.nextFloat() / 4, random.nextFloat() * 2, Math.sin(dir) * random.nextFloat() / 4);
                }
                spray--;
            }
            if (!level().isClientSide() && random.nextInt(200) == 1) heal(1);
        }
        @Override protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            if (random.nextInt(200) == 1) setLastHurtByMob(null);
            if (!isInWater() && random.nextInt(20) == 0 && !seekWater(this)) {
                if (random.nextInt(25) == 1) setHealth(getHealth() - (whale() ? 4 : 1));
                if (getHealth() <= 0) { discard(); return; }
            }
            if (isInWater() && random.nextInt(50) == 0) {
                playSound(SoundEvents.GENERIC_SPLASH, 1, random.nextFloat() * 0.2f + 0.9f);
                heal(1);
            }
        }
        @Override public boolean removeWhenFarAway(double distance) { return !isBaby() && super.removeWhenFarAway(distance); }
        @Override protected SoundEvent getAmbientSound() { return SoundEvents.GENERIC_SPLASH; }
        @Override protected SoundEvent getHurtSound(DamageSource source) { return sound("little_splat"); }
        @Override protected SoundEvent getDeathSound() { return whale() ? orespawn("entity.misc.big_splat") : sound("ratdead"); }
        @Override protected float getSoundVolume() { return whale() ? 0.9f : 0.4f; }
    }

    /**
     * Peacock: shy of players and monsters, hunts termites (6 damage), lays a peacock egg now and then and blinks its
     * tail feathers open and shut. Crystal apples breed it.
     */
    static final class Peacock extends BreedingCreature implements Animated {
        private int blink, blinkCount, blinker;
        Peacock(EntityType<? extends PathfinderMob> type, Level level) {
            super(type, level);
            xpReward = xp(species());
            blink = 20 + random.nextInt(50);
        }
        @Override public int activity() { return blinker; }
        @Override protected void registerGoals() {
            goalSelector.addGoal(0, new FloatGoal(this));
            goalSelector.addGoal(2, new AvoidEntityGoal<>(this, Monster.class, 8, 1.0, 1.4));
            goalSelector.addGoal(3, new AvoidEntityGoal<>(this, Player.class, 12, 1.2, 1.6));
            goalSelector.addGoal(4, new PanicGoal(this, 1.5));
            goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 1.0));
            goalSelector.addGoal(6, new RandomLookAroundGoal(this));
        }
        @Override public void tick() {
            super.tick();
            if (++blinkCount > blink) {
                blinkCount = 0;
                if (blinker > 0) { blinker = 0; blink = 50 + random.nextInt(300); }
                else { blinker = 1; blink = 25 + random.nextInt(100); }
            }
        }
        @Override protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            if (random.nextInt(200) == 1) setLastHurtByMob(null);
            if (level.getDifficulty() == Difficulty.PEACEFUL) return;
            if (random.nextInt(10) == 1) {
                var termite = closest(this, getBoundingBox().inflate(10, 2, 10), e -> isSpecies(e, "termite"));
                if (termite != null) {
                    if (distanceToSqr(termite) < 4) termite.hurtServer(level, damageSources().mobAttack(this), 6);
                    else getNavigation().moveTo(termite, 1.2);
                }
            }
            if (random.nextInt(5000) == 1) {
                var egg = net.minecraft.core.registries.BuiltInRegistries.ITEM.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("orespawn", "peacock_egg"));
                spawnAtLocation(level, new ItemStack(egg, 1 + random.nextInt(3)));
            }
        }
        @Override public boolean removeWhenFarAway(double distance) { return !isBaby() && super.removeWhenFarAway(distance); }
        @Override protected SoundEvent getAmbientSound() { return random.nextInt(8) == 1 ? sound("peacocklive") : null; }
        @Override protected SoundEvent getHurtSound(DamageSource source) { return sound("peacockhit"); }
        @Override protected SoundEvent getDeathSound() { return sound("peacockdead"); }
        @Override protected float getSoundVolume() { return 0.4f; }
    }

    /**
     * Rat: a pack biter of dark places. One time in five it looks nine blocks around for anything alive that is not
     * a rat, ghost, dungeon beast or sea creature (creative players excepted), runs at it and bites. It cannot suffocate.
     */
    static final class Rat extends Creatures.Creature implements Animated {
        private static final EntityDataAccessor<Integer> ATTACKING = SynchedEntityData.defineId(Rat.class, EntityDataSerializers.INT);
        /** Rats called up by the Rat Sword belong to the player who swung it: they spare players and tamed pets and follow. */
        private java.util.UUID owner;
        Rat(EntityType<? extends PathfinderMob> type, Level level) { super(type, level); xpReward = xp(species()); }
        void setOwner(Player player) { owner = player.getUUID(); setPersistenceRequired(); }
        @Override public boolean removeWhenFarAway(double distance) { return owner == null && super.removeWhenFarAway(distance); }
        @Override protected void addAdditionalSaveData(net.minecraft.world.level.storage.ValueOutput out) {
            super.addAdditionalSaveData(out);
            out.putString("MyOwner", owner == null ? "" : owner.toString());
        }
        @Override protected void readAdditionalSaveData(net.minecraft.world.level.storage.ValueInput in) {
            super.readAdditionalSaveData(in);
            String s = in.getStringOr("MyOwner", "");
            try { owner = s.isEmpty() ? null : java.util.UUID.fromString(s); } catch (IllegalArgumentException e) { owner = null; }
        }
        @Override protected void defineSynchedData(SynchedEntityData.Builder builder) { super.defineSynchedData(builder); builder.define(ATTACKING, 0); }
        @Override public int activity() { return entityData.get(ATTACKING); }
        @Override protected void registerGoals() {
            goalSelector.addGoal(0, new FloatGoal(this));
            goalSelector.addGoal(1, new PanicGoal(this, 1.35));
            goalSelector.addGoal(3, new WaterAvoidingRandomStrollGoal(this, 1.0));
            goalSelector.addGoal(4, new LookAtPlayerGoal(this, Player.class, 8));
            goalSelector.addGoal(5, new RandomLookAroundGoal(this));
            targetSelector.addGoal(1, new HurtByTargetGoal(this));
        }
        @Override public void jumpFromGround() {
            super.jumpFromGround();
            var m = getDeltaMovement();
            setDeltaMovement(m.x, m.y + 0.25, m.z);
        }
        private boolean prey(LivingEntity e) {
            if (e instanceof Player p) return owner == null && !p.isCreative() && !p.isSpectator();
            if (!(e instanceof Mob)) return false;
            if (owner != null && e instanceof TamableAnimal pet && pet.isTame()) return false;
            return !isSpecies(e, "irukandji", "skate", "whale", "flounder", "rat", "ghost", "ghost_skelly", "dungeon_beast");
        }
        @Override protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            if (random.nextInt(200) == 1) setLastHurtByMob(null);
            if (random.nextInt(5) == 1) {
                var victim = closest(this, getBoundingBox().inflate(9, 2, 9), this::prey);
                if (victim != null) {
                    entityData.set(ATTACKING, 1);
                    getNavigation().moveTo(victim, 1.25);
                    if (distanceToSqr(victim) < 4 && (random.nextInt(8) == 0 || random.nextInt(7) == 1)) doHurtTarget(level, victim);
                } else {
                    entityData.set(ATTACKING, 0);
                    Player p = owner == null ? null : level.getPlayerByUUID(owner);
                    if (p != null && distanceToSqr(p) > 64) getNavigation().moveTo(p, 1.75);
                    if (p != null && distanceToSqr(p) > 256)
                        setPos(p.getX() + random.nextFloat() - random.nextFloat(), p.getY(), p.getZ() + random.nextFloat() - random.nextFloat());
                }
            }
            if (random.nextInt(250) == 1) heal(1);
        }
        @Override public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            return !source.is(DamageTypes.IN_WALL) && super.hurtServer(level, source, amount);
        }
        @Override protected SoundEvent getAmbientSound() { return sound("ratlive"); }
        @Override protected SoundEvent getHurtSound(DamageSource source) { return sound("rathit"); }
        @Override protected SoundEvent getDeathSound() { return sound("ratdead"); }
        @Override protected float getSoundVolume() { return 0.45f; }
    }

    /** Ruby Bird: the ruby-coloured cockatiel of the ruby dungeons. Sings by day; killed by a player it may drop rubies. */
    static final class RubyBird extends Creatures.Creature {
        RubyBird(EntityType<? extends PathfinderMob> type, Level level) { super(type, level); xpReward = xp(species()); }
        @Override protected SoundEvent getAmbientSound() {
            return level().isBrightOutside() && !level().isRaining() ? sound("rubybird") : null;
        }
        @Override protected SoundEvent getHurtSound(DamageSource source) { return orespawn("entity.duck.hurt"); }
        @Override protected SoundEvent getDeathSound() { return orespawn("entity.duck.hurt"); }
    }
}
