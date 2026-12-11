package port.orespawn;

import java.util.Comparator;
import java.util.EnumSet;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.navigation.GroundPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.hurtingprojectile.SmallFireball;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.entity.SpawnerBlockEntity;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/**
 * WaterDragon of OreSpawn 1.7.10: a river and sea dragon that walks on land and swims at the surface. Wild ones
 * attack players and monsters with bites and a stream of water charges (now and then a small fireball); fish tames
 * one in three tries, a dead bush sets it free again, and a crystal apple puts two in love. Out of the water it looks
 * for water within about eleven blocks and slowly dries out if there is none. Always drops its scale.
 */
final class WaterDragon extends BreedingCreature {
    private static final EntityDataAccessor<Boolean> RESTING = SynchedEntityData.defineId(WaterDragon.class, EntityDataSerializers.BOOLEAN);
    /** getAttacking() of the classic: 0 idle, 1 biting, 2 spitting water. Drives the jaw. */
    private static final EntityDataAccessor<Integer> MODE = SynchedEntityData.defineId(WaterDragon.class, EntityDataSerializers.INT);
    private static final Ingredient FISH = Ingredient.of(Items.COD, Items.SALMON, Items.TROPICAL_FISH, Items.PUFFERFISH);
    private UUID owner;
    private int streamCount;

    WaterDragon(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
        xpReward = 100;
    }

    @Override protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(RESTING, false);
        builder.define(MODE, 0);
    }
    @Override public boolean isResting() { return entityData.get(RESTING); }
    int attackMode() { return entityData.get(MODE); }
    boolean isTame() { return owner != null; }
    private boolean isOwner(Player player) { return player.getUUID().equals(owner); }

    @Override public boolean canBreatheUnderwater() { return true; }

    /** Classic navigator with water allowed; EntityAISwimming keeps it at the surface. */
    @Override protected PathNavigation createNavigation(Level level) {
        var navigation = new GroundPathNavigation(this, level);
        navigation.setCanFloat(true);
        return navigation;
    }

    @Override protected void registerGoals() {
        super.registerGoals();
        goalSelector.addGoal(1, new Goal() {
            { setFlags(EnumSet.of(Flag.MOVE, Flag.JUMP)); }
            @Override public boolean canUse() { return isResting() && !isInWater(); }
            @Override public void start() { getNavigation().stop(); }
        });
        goalSelector.addGoal(2, new Goal() {
            Player leader;
            { setFlags(EnumSet.of(Flag.MOVE)); }
            @Override public boolean canUse() {
                leader = owner == null ? null : level().getPlayerByUUID(owner);
                return leader != null && !isResting() && getTarget() == null && distanceToSqr(leader) > 100;
            }
            @Override public boolean canContinueToUse() {
                return leader != null && leader.isAlive() && leader.level() == level() && !isResting() && distanceToSqr(leader) > 4;
            }
            @Override public void tick() { if (tickCount % 5 == 0) getNavigation().moveTo(leader, 2.0); }
            @Override public void stop() { leader = null; getNavigation().stop(); }
        });
        goalSelector.addGoal(3, new TemptGoal(this, 1.2, FISH, false));
        goalSelector.addGoal(4, new RandomStrollGoal(this, 1.0));
        goalSelector.addGoal(5, new LookAtPlayerGoal(this, Player.class, 8));
        goalSelector.addGoal(6, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new HurtByTargetGoal(this, WaterDragon.class));
    }

    @Override protected InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (BuiltInRegistries.ITEM.getKey(stack.getItem()).getPath().equals("crystal_apple")) return super.mobInteract(player, hand);
        boolean close = distanceToSqr(player) < 25;
        if (FISH.test(stack) && close) {
            if (level() instanceof ServerLevel server) {
                if (owner == null) {
                    boolean tamed = random.nextInt(3) == 0;
                    if (tamed) { owner = player.getUUID(); setTarget(null); getNavigation().stop(); setPersistenceRequired(); heal(getMaxHealth()); }
                    server.sendParticles(tamed ? ParticleTypes.HEART : ParticleTypes.SMOKE, getX(), getEyeY(), getZ(), 7, .25, .15, .25, .02);
                } else if (isOwner(player)) {
                    server.sendParticles(ParticleTypes.HEART, getX(), getEyeY(), getZ(), 7, .25, .15, .25, .02);
                    heal(getMaxHealth());
                }
            }
            stack.consume(1, player);
            return InteractionResult.SUCCESS;
        }
        if (owner != null && stack.is(Items.DEAD_BUSH) && close && isOwner(player)) {
            if (level() instanceof ServerLevel server) {
                owner = null;
                entityData.set(RESTING, false);
                server.sendParticles(ParticleTypes.SMOKE, getX(), getEyeY(), getZ(), 7, .25, .15, .25, .02);
            }
            stack.consume(1, player);
            return InteractionResult.SUCCESS;
        }
        if (owner != null && isOwner(player) && close && !stack.is(Items.NAME_TAG)) {
            if (!level().isClientSide()) { entityData.set(RESTING, !isResting()); getNavigation().stop(); }
            return InteractionResult.SUCCESS;
        }
        return super.mobInteract(player, hand);
    }

    /** Babies of a tamed dragon belong to the same owner. */
    @Override protected void bornFrom(BreedingCreature parent) {
        if (parent instanceof WaterDragon mother && mother.owner != null) { owner = mother.owner; setPersistenceRequired(); }
    }

    @Override public boolean removeWhenFarAway(double distance) { return owner == null && !isBaby(); }

    @Override public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
        if (source.is(DamageTypes.CACTUS)) return false;
        var attacker = source.getEntity();
        if (attacker instanceof WaterDragon || attacker instanceof AttackSquid || source.getDirectEntity() instanceof WaterBall) return false;
        return super.hurtServer(level, source, amount);
    }

    /** Bite: classic attack strength and a knock back of 1.1, twice as high for players. */
    @Override public boolean doHurtTarget(ServerLevel level, Entity target) {
        if (!super.doHurtTarget(level, target)) return false;
        if (target instanceof LivingEntity) {
            double angle = Math.atan2(target.getZ() - getZ(), target.getX() - getX());
            double up = target instanceof Player || !target.isAlive() ? 0.28 : 0.14;
            target.push(Math.cos(angle) * 1.1, up, Math.sin(angle) * 1.1);
        }
        return true;
    }

    @Override public void aiStep() {
        var speed = getAttribute(Attributes.MOVEMENT_SPEED);
        if (speed != null) speed.setBaseValue(isInWater() ? 0.55 : 0.25);
        super.aiStep();
    }

    @Override protected void customServerAiStep(ServerLevel level) {
        super.customServerAiStep(level);
        if (!isAlive()) return;
        if (!isInWater() && random.nextInt(25) == 0 && !isResting() && !seekWater()) {
            if (random.nextInt(50) == 1) {
                setHealth(getHealth() - 1);
                if (getHealth() <= 0) { discard(); return; }
            }
        }
        if (random.nextInt(200) == 0) setTarget(null);
        if (level.getDifficulty() != Difficulty.PEACEFUL && random.nextInt(5) == 1) {
            LivingEntity enemy = findSomethingToAttack(level);
            if (enemy != null) {
                getLookControl().setLookAt(enemy, 10, 10);
                double reach = 4 + enemy.getBbWidth() / 2;
                if (distanceToSqr(enemy) < reach * reach) {
                    entityData.set(MODE, 1);
                    if (random.nextInt(4) == 0 || random.nextInt(5) == 1) doHurtTarget(level, enemy);
                } else {
                    if (!isResting()) getNavigation().moveTo(enemy, 1.0);
                    waterCannon(level, enemy);
                }
            } else entityData.set(MODE, 0);
        }
        if (random.nextInt(100) == 1 && isInWater() && getHealth() < getMaxHealth()) {
            playSound(SoundEvents.GENERIC_SPLASH, 1.5f, random.nextFloat() * 0.2f + 0.9f);
            heal(1);
        }
    }

    /** scan_it of the classic: nearest water in growing shells around the feet, up to eleven blocks out. */
    private boolean seekWater() {
        BlockPos center = BlockPos.containing(getX(), getY() - 1, getZ());
        BlockPos best = null;
        int closest = Integer.MAX_VALUE;
        for (int i = 1; i < 12; i++) {
            int dy = Math.min(i, 10);
            for (BlockPos pos : BlockPos.betweenClosed(center.offset(-i, -dy, -i), center.offset(i, dy, i))) {
                int dx = pos.getX() - center.getX(), y = pos.getY() - center.getY(), dz = pos.getZ() - center.getZ();
                if (Math.abs(dx) != i && Math.abs(y) != dy && Math.abs(dz) != i) continue;
                if (!level().getFluidState(pos).is(FluidTags.WATER)) continue;
                int d = dx * dx + y * y + dz * dz;
                if (d < closest) { closest = d; best = pos.immutable(); }
            }
            if (best != null) break;
            if (i >= 5) i++;
        }
        if (best == null) return false;
        getNavigation().moveTo(best.getX(), best.getY() - 1, best.getZ(), 1.33);
        return true;
    }

    private void waterCannon(ServerLevel level, LivingEntity target) {
        if (streamCount > 0) {
            entityData.set(MODE, 2);
            double yaw = Math.toRadians(yHeadRot);
            Vec3 mouth = new Vec3(getX() - 1.5 * Math.sin(yaw), getY() + 1.75, getZ() + 1.5 * Math.cos(yaw));
            if (random.nextInt(15) == 1) {
                var fire = new SmallFireball(level, this, new Vec3(target.getX() - getX(), target.getY() + 0.75 - mouth.y, target.getZ() - getZ()));
                fire.setPos(mouth);
                level.addFreshEntity(fire);
                playSound(SoundEvents.ARROW_SHOOT, 0.75f, 1 / (random.nextFloat() * 0.4f + 0.8f));
            }
            var ball = new WaterBall(this, level);
            ball.setPos(mouth);
            double dx = target.getX() - mouth.x, dy = target.getY() + 0.25 - mouth.y, dz = target.getZ() - mouth.z;
            // 1.7.10 inaccuracy 5 (x0.0075) is about 2.2 in today's scale (x0.0172275).
            ball.shoot(dx, dy + Math.sqrt(dx * dx + dz * dz) * 0.2, dz, 1.4f, 2.2f);
            level.addFreshEntity(ball);
            playSound(SoundEvents.ARROW_SHOOT, 0.75f, 1 / (random.nextFloat() * 0.4f + 0.8f));
            streamCount--;
        } else entityData.set(MODE, 0);
        if (streamCount <= 0 && random.nextInt(4) == 1) streamCount = 8;
    }

    private boolean suitable(LivingEntity e) {
        if (e == this || !e.isAlive() || !getSensing().hasLineOfSight(e) || e instanceof WaterDragon) return false;
        if (e instanceof Monster) return true;
        if (owner != null) return false;
        if (e instanceof Player p) return !p.isCreative() && !p.isSpectator();
        return attackableNonMob(e);
    }

    /** MyUtils.isAttackableNonMob, limited to what the port has. */
    private static boolean attackableNonMob(LivingEntity e) {
        if (BuiltInRegistries.ENTITY_TYPE.getKey(e.getType()).toString().equals("minecraft:villager")) return true;
        if (e instanceof Creatures.Creature c) return switch (c.species()) {
            case "mothra", "spyro", "gammametroid", "the_king", "the_queen", "the_prince", "the_prince_teen", "the_prince_adult",
                 "the_princess", "the_princess_teen", "the_princess_adult" -> true;
            default -> false;
        };
        return false;
    }

    private LivingEntity findSomethingToAttack(ServerLevel level) {
        if (isBaby()) return null;
        LivingEntity current = getTarget();
        if (current != null && current.isAlive()) return current;
        setTarget(null);
        return level.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(14, 4, 14), this::suitable).stream()
            .min(Comparator.comparingDouble(this::distanceToSqr)).orElse(null);
    }

    /** getCanSpawnHere: next to a Water Dragon spawner always; else in daylight, at y 50 or more, alone within 16. */
    static boolean canSpawn(EntityType<Creatures.Creature> type, ServerLevelAccessor level, EntitySpawnReason reason, BlockPos pos, RandomSource random) {
        if (reason == EntitySpawnReason.SPAWNER) return true;
        for (BlockPos near : BlockPos.betweenClosed(pos.offset(-3, 0, -3), pos.offset(2, 4, 2)))
            if (level.getBlockEntity(near) instanceof SpawnerBlockEntity) return true;
        return pos.getY() >= 50 && level.getLevel().isBrightOutside() && level.getFluidState(pos).is(FluidTags.WATER)
            && level.getEntitiesOfClass(WaterDragon.class, new AABB(pos).inflate(16, 5, 16)).isEmpty();
    }

    @Override protected void addAdditionalSaveData(ValueOutput out) {
        super.addAdditionalSaveData(out);
        if (owner != null) out.putString("PetOwner", owner.toString());
        out.putBoolean("Waiting", isResting());
    }
    @Override protected void readAdditionalSaveData(ValueInput in) {
        super.readAdditionalSaveData(in);
        restore(in.getStringOr("PetOwner", ""), in.getBooleanOr("Waiting", false));
    }
    private void restore(String id, boolean sitting) {
        try { owner = id.isEmpty() ? null : UUID.fromString(id); } catch (IllegalArgumentException ignored) { owner = null; }
        entityData.set(RESTING, owner != null && sitting);
        if (owner != null) setPersistenceRequired();
    }
    /** A caged dragon keeps its owner, as the Companion pets do. */
    void pack(ItemStack cage) {
        if (owner != null) CustomData.update(DataComponents.CUSTOM_DATA, cage, tag -> {
            tag.putString("PetOwner", owner.toString()); tag.putBoolean("Waiting", isResting()); tag.putFloat("PetHealth", getHealth());
        });
    }
    void unpack(ItemStack cage) {
        var data = cage.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
        restore(data.getStringOr("PetOwner", ""), data.getBooleanOr("Waiting", false));
        if (owner != null) setHealth(Math.clamp(data.getFloatOr("PetHealth", getMaxHealth()), 1, getMaxHealth()));
    }
}
