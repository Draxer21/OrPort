package port.orespawn;

import java.util.EnumSet;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.Difficulty;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

/**
 * EntityCannonFodder of OreSpawn 1.7.10 with its Chipmunk and Lizard. A carrot, beetroot or potato puts a red, blue or
 * green hat on one (the giver becomes its owner and it is healed); the owner's next click enlists it as a soldier
 * (armour 3, the hat gets a plume). Soldiers fight monsters, soldiers of other colours and players who are not their
 * owners, every few ticks; a click makes them hold a patrol point (12 blocks) or leave it, and corn clones them.
 *
 * <p>Chipmunk: tamed with an apple half of the times, freed with a dead bush, sits on its owner's click; digs a dirt or
 * farmland block now and then. Lizard: follows whoever gives it dye for a few minutes, looks for water, hunts attack
 * squids, spiders and chickens (6 damage) and is not hurt by cactus.
 */
final class CannonFodder extends BreedingCreature implements ClassicCritters.Animated {
    private static final EntityDataAccessor<Integer> HAT = SynchedEntityData.defineId(CannonFodder.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> ACTIVATED = SynchedEntityData.defineId(CannonFodder.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> SITTING = SynchedEntityData.defineId(CannonFodder.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> ATTACKING = SynchedEntityData.defineId(CannonFodder.class, EntityDataSerializers.INT);
    private UUID owner, nameOne, nameTwo;
    private BlockPos patrol = BlockPos.ZERO;
    private Player buddy;
    private int followTime;

    CannonFodder(EntityType<? extends PathfinderMob> type, Level level) { super(type, level); xpReward = lizard() ? 15 : 5; }
    static boolean supports(String id) { return id.equals("chipmunk") || id.equals("lizard"); }
    private boolean lizard() { return species().equals("lizard"); }

    @Override protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(HAT, 0); builder.define(ACTIVATED, 0); builder.define(SITTING, false); builder.define(ATTACKING, 0);
    }
    int hat() { return entityData.get(HAT); }
    int activated() { return entityData.get(ACTIVATED); }
    @Override public int activity() { return entityData.get(ATTACKING); }
    @Override public boolean isResting() { return entityData.get(SITTING); }
    /** Texture of the classic renderers: the red hat uses the plain skin, blue and green their own. */
    int skin() { return activated() == 0 ? 0 : hat() == 2 ? 1 : hat() == 3 ? 2 : 0; }
    private boolean tamed() { return owner != null; }
    private boolean isOwner(Player p) { return p.getUUID().equals(owner); }

    @Override protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(2, new Goal() {
            Player leader;
            { setFlags(EnumSet.of(Flag.MOVE)); }
            @Override public boolean canUse() {
                leader = owner == null ? null : level().getPlayerByUUID(owner);
                return leader != null && !isResting() && distanceToSqr(leader) > 100;
            }
            @Override public boolean canContinueToUse() { return leader != null && leader.isAlive() && leader.level() == level() && !isResting() && distanceToSqr(leader) > 4; }
            @Override public void tick() { if (tickCount % 5 == 0) getNavigation().moveTo(leader, 2.0); }
            @Override public void stop() { leader = null; getNavigation().stop(); }
        });
        if (lizard()) {
            goalSelector.addGoal(3, new TemptGoal(this, 1.25, Ingredient.of(Items.INK_SAC, Items.BONE_MEAL, Items.LAPIS_LAZULI, Items.COCOA_BEANS,
                Items.RED_DYE, Items.GREEN_DYE, Items.PURPLE_DYE, Items.CYAN_DYE, Items.LIGHT_GRAY_DYE, Items.GRAY_DYE, Items.PINK_DYE,
                Items.LIME_DYE, Items.YELLOW_DYE, Items.LIGHT_BLUE_DYE, Items.MAGENTA_DYE, Items.ORANGE_DYE, Items.WHITE_DYE,
                Items.BLACK_DYE, Items.BLUE_DYE, Items.BROWN_DYE), false));
            goalSelector.addGoal(4, new RandomStrollGoal(this, 1.0));
            goalSelector.addGoal(5, new LookAtPlayerGoal(this, Player.class, 8));
            goalSelector.addGoal(5, new RandomLookAroundGoal(this));
            targetSelector.addGoal(1, new HurtByTargetGoal(this));
        } else {
            goalSelector.addGoal(3, new AvoidEntityGoal<>(this, Monster.class, 8, 1.0, 1.6));
            goalSelector.addGoal(4, new TemptGoal(this, 1.2, Ingredient.of(Items.APPLE), false));
            goalSelector.addGoal(5, new PanicGoal(this, 1.5));
            goalSelector.addGoal(6, new AvoidEntityGoal<>(this, Player.class, 8, 1.0, 1.4) {
                @Override public boolean canUse() { return owner == null && super.canUse(); }
            });
            goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 6));
            goalSelector.addGoal(9, new WaterAvoidingRandomStrollGoal(this, 1.0));
            goalSelector.addGoal(10, new RandomLookAroundGoal(this));
        }
    }

    private void giveHat(Player player, int color) {
        entityData.set(HAT, color);
        if (nameOne == null) nameOne = player.getUUID();
        if (activated() == 0) entityData.set(ACTIVATED, 1);
        owner = nameOne;
        heal(getMaxHealth());
        setPersistenceRequired();
    }
    private boolean close(Player player) { return distanceToSqr(player) < 16; }
    private static boolean crystalApple(ItemStack stack) {
        return net.minecraft.core.registries.BuiltInRegistries.ITEM.getKey(stack.getItem()).getPath().equals("crystal_apple");
    }

    @Override protected InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (level().isClientSide()) return InteractionResult.SUCCESS;
        // The second click of the owner (or of the other owner of a traded soldier) enlists it.
        if (nameOne != null && tamed()) {
            UUID me = player.getUUID();
            if (me.equals(nameOne)) {
                if (nameTwo == null) { nameTwo = nameOne; owner = me; entityData.set(ACTIVATED, 2); }
            } else if (nameTwo == null || nameTwo.equals(me)) {
                nameTwo = nameOne; nameOne = me; owner = me; entityData.set(ACTIVATED, 2);
            } else return InteractionResult.SUCCESS;
        }
        int color = !close(player) ? 0 : stack.is(Items.CARROT) ? 1 : stack.is(Items.BEETROOT) ? 2 : stack.is(Items.POTATO) ? 3 : 0;
        if (color != 0) { giveHat(player, color); stack.consume(1, player); return InteractionResult.SUCCESS; }
        if (activated() == 2 && close(player) && net.minecraft.core.registries.BuiltInRegistries.ITEM.getKey(stack.getItem()).toString().equals("orespawn:corn")) {
            var clone = (CannonFodder)getType().create(level(), EntitySpawnReason.BREEDING);
            if (clone != null && level() instanceof ServerLevel server) {
                clone.snapTo(getX() + random.nextFloat(), getY() + 0.01, getZ() + random.nextFloat(), random.nextFloat() * 360, 0);
                clone.owner = owner; clone.nameOne = nameOne; clone.nameTwo = nameTwo;
                clone.entityData.set(HAT, hat()); clone.entityData.set(ACTIVATED, activated());
                clone.setPersistenceRequired();
                server.addFreshEntity(clone);
                server.sendParticles(ParticleTypes.HEART, getX(), getEyeY(), getZ(), 5, .2, .2, .2, .02);
            }
            level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.FIREWORK_ROCKET_LAUNCH, net.minecraft.sounds.SoundSource.NEUTRAL, 0.75f, 2.0f);
            stack.consume(1, player);
            return InteractionResult.SUCCESS;
        }
        if (activated() == 2 && close(player)) {
            boolean sit = !isResting();
            entityData.set(SITTING, sit);
            if (sit) patrol = blockPosition();
            return InteractionResult.SUCCESS;
        }
        return lizard() ? lizardInteract(player, hand, stack) : chipmunkInteract(player, hand, stack);
    }

    private InteractionResult lizardInteract(Player player, InteractionHand hand, ItemStack stack) {
        if (crystalApple(stack)) return super.mobInteract(player, hand);
        if (stack.getItem() instanceof net.minecraft.world.item.DyeItem || stack.is(Items.INK_SAC) || stack.is(Items.BONE_MEAL) || stack.is(Items.LAPIS_LAZULI) || stack.is(Items.COCOA_BEANS)) {
            if (close(player)) {
                buddy = player;
                followTime = 3000 + random.nextInt(2000);
                stack.consume(1, player);
                if (level() instanceof ServerLevel server) server.sendParticles(ParticleTypes.HEART, getX(), getEyeY(), getZ(), 5, .3, .2, .3, .02);
                return InteractionResult.SUCCESS;
            }
        }
        buddy = null; followTime = 0;
        return InteractionResult.SUCCESS;
    }

    private InteractionResult chipmunkInteract(Player player, InteractionHand hand, ItemStack stack) {
        if (stack.is(Items.APPLE) && close(player)) {
            if (level() instanceof ServerLevel server) {
                if (!tamed()) {
                    boolean success = random.nextInt(2) == 0;
                    if (success) { owner = player.getUUID(); heal(getMaxHealth()); setPersistenceRequired(); }
                    server.sendParticles(success ? ParticleTypes.HEART : ParticleTypes.SMOKE, getX(), getEyeY(), getZ(), 7, .25, .15, .25, .02);
                } else if (isOwner(player)) heal(getMaxHealth());
            }
            stack.consume(1, player);
            return InteractionResult.SUCCESS;
        }
        if (tamed() && stack.is(Items.DEAD_BUSH) && close(player) && isOwner(player)) {
            owner = null; nameOne = nameTwo = null; entityData.set(ACTIVATED, 0); entityData.set(SITTING, false);
            stack.consume(1, player);
            return InteractionResult.SUCCESS;
        }
        if (tamed() && isOwner(player) && close(player) && !stack.is(Items.NAME_TAG) && !crystalApple(stack)) {
            entityData.set(SITTING, !isResting());
            getNavigation().stop();
            return InteractionResult.SUCCESS;
        }
        return super.mobInteract(player, hand);
    }

    /** isSuitableTarget of the soldiers: monsters, soldiers of another colour, players who do not own it. */
    private boolean enemy(LivingEntity e) {
        if (isResting() && e.distanceToSqr(patrol.getX(), patrol.getY(), patrol.getZ()) > 144) return false;
        if (e instanceof Monster) return true;
        if (e instanceof CannonFodder other) return other.hat() != 0 && other.hat() != hat();
        if (e instanceof Player p) return !p.isCreative() && !p.isSpectator() && !p.getUUID().equals(nameOne) && !p.getUUID().equals(nameTwo);
        return false;
    }
    /** Lizard prey: attack squids, spiders, cave spiders and chickens. */
    private boolean prey(LivingEntity e) {
        if (ClassicCritters.isSpecies(e, "attack_squid")) return true;
        String id = net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(e.getType()).toString();
        return id.equals("minecraft:spider") || id.equals("minecraft:cave_spider") || id.equals("minecraft:chicken");
    }

    @Override protected void customServerAiStep(ServerLevel level) {
        super.customServerAiStep(level);
        if (!isAlive()) return;
        if (random.nextInt(200) == 1) setLastHurtByMob(null);
        var armor = getAttribute(Attributes.ARMOR);
        if (armor != null) armor.setBaseValue(lizard() ? 5 : activated() == 2 ? 3 : 0);
        if (activated() == 2) {
            int pfreq = 5, sfreq = lizard() ? 8 : 6;
            float damage = lizard() ? 6 : 3;
            if (level.getDifficulty() != Difficulty.PEACEFUL && random.nextInt(pfreq) == 1) {
                var foe = ClassicCritters.closest(this, getBoundingBox().inflate(10, 4, 10), this::enemy);
                if (foe != null) {
                    getNavigation().moveTo(foe, 1.25);
                    if (distanceToSqr(foe) < 9 && (random.nextInt(sfreq + 1) == 0 || random.nextInt(sfreq) == 1))
                        foe.hurtServer(level, damageSources().mobAttack(this), damage);
                } else if (isResting()) getNavigation().moveTo(patrol.getX(), patrol.getY(), patrol.getZ(), 0.65);
            }
            if (random.nextInt(250) == 1) heal(1);
        }
        if (lizard()) lizardStep(level);
        else {
            if (random.nextInt(250) == 0) heal(1);
            BlockPos below = blockPosition().below();
            if (random.nextInt(600) == 1 && (level.getBlockState(below).is(Blocks.DIRT) || level.getBlockState(below).is(Blocks.FARMLAND))
                    && level.getGameRules().get(GameRules.MOB_GRIEFING)) level.setBlock(below, Blocks.AIR.defaultBlockState(), 2);
        }
    }

    private void lizardStep(ServerLevel level) {
        if (followTime > 0) followTime--;
        if (!isInWater() && random.nextInt(100) == 0) {
            var water = ClassicCritters.nearest(this, BlockPos.containing(getX(), getY() - 1, getZ()), 13, 5, 5,
                pos -> level.getFluidState(pos).is(net.minecraft.tags.FluidTags.WATER));
            if (water != null) getNavigation().moveTo(water.getX(), water.getY() - 1, water.getZ(), 1.33);
        }
        if (getHealth() < getMaxHealth() && random.nextInt(300) == 1) heal(1);
        if (level.getDifficulty() != Difficulty.PEACEFUL && random.nextInt(10) == 1) {
            if (random.nextInt(100) == 0) setTarget(null);
            LivingEntity foe = getTarget() != null && getTarget().isAlive() ? getTarget() : ClassicCritters.closest(this, getBoundingBox().inflate(12, 4, 12), this::prey);
            if (foe != null) {
                followTime = 0;
                if (distanceToSqr(foe) < 12) {
                    entityData.set(ATTACKING, 1);
                    if (random.nextInt(4) == 0 || random.nextInt(5) == 1) foe.hurtServer(level, damageSources().mobAttack(this), 6);
                } else getNavigation().moveTo(foe, 1.2);
            } else {
                if (buddy != null && buddy.isAlive() && random.nextInt(15) == 1) getNavigation().moveTo(buddy, 1.0);
                entityData.set(ATTACKING, 0);
            }
        }
        if (buddy != null && buddy.isAlive() && followTime > 0 && random.nextInt(20) == 1) getNavigation().moveTo(buddy, 1.0);
    }

    @Override public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
        if (lizard()) {
            followTime = 0;
            if (source.is(DamageTypes.CACTUS)) return false;
        }
        if (source.is(DamageTypes.FALL) && !lizard()) amount = Math.min(amount, 2);
        return super.hurtServer(level, source, amount);
    }

    @Override protected void dropCustomDeathLoot(ServerLevel server, DamageSource cause, boolean recent) {
        super.dropCustomDeathLoot(server, cause, recent);
        if (lizard()) return;
        if (tamed()) spawnAtLocation(server, new ItemStack(Items.POPPY, 2 + random.nextInt(5)));
        else { int wheat = random.nextInt(3); if (wheat > 0) spawnAtLocation(server, new ItemStack(Items.WHEAT, wheat)); }
    }

    @Override public boolean removeWhenFarAway(double distance) {
        if (isBaby() || tamed()) return false;
        return lizard() ? followTime <= 0 : super.removeWhenFarAway(distance);
    }
    @Override protected SoundEvent getAmbientSound() { return null; }
    @Override protected SoundEvent getHurtSound(DamageSource source) { return lizard() ? ClassicMobs.sound("alo_hurt") : ClassicMobs.sound("scorpion_hit"); }
    @Override protected SoundEvent getDeathSound() { return ClassicCritters.orespawn(lizard() ? "entity.alosaurus.death" : "entity.cryo.death"); }
    @Override protected float getSoundVolume() { return lizard() ? 1.0f : 0.4f; }

    @Override protected void addAdditionalSaveData(ValueOutput out) {
        super.addAdditionalSaveData(out);
        out.putString("NameOne", nameOne == null ? "" : nameOne.toString());
        out.putString("NameTwo", nameTwo == null ? "" : nameTwo.toString());
        out.putString("PetOwner", owner == null ? "" : owner.toString());
        out.putInt("IsActivated", activated());
        out.putInt("HatColor", hat());
        out.putBoolean("Waiting", isResting());
        out.putInt("PatrolX", patrol.getX()); out.putInt("PatrolY", patrol.getY()); out.putInt("PatrolZ", patrol.getZ());
    }
    private static UUID uuid(String s) { try { return s.isEmpty() ? null : UUID.fromString(s); } catch (IllegalArgumentException e) { return null; } }
    @Override protected void readAdditionalSaveData(ValueInput in) {
        super.readAdditionalSaveData(in);
        nameOne = uuid(in.getStringOr("NameOne", ""));
        nameTwo = uuid(in.getStringOr("NameTwo", ""));
        owner = uuid(in.getStringOr("PetOwner", ""));
        entityData.set(ACTIVATED, in.getIntOr("IsActivated", 0));
        entityData.set(HAT, in.getIntOr("HatColor", 0));
        entityData.set(SITTING, in.getBooleanOr("Waiting", false));
        patrol = new BlockPos(in.getIntOr("PatrolX", 0), in.getIntOr("PatrolY", 0), in.getIntOr("PatrolZ", 0));
        if (owner != null) setPersistenceRequired();
    }

    /** Chipmunk.getCanSpawnHere: y 50 or more, at most two others within 20 blocks. Lizard: y 50 or more. */
    static boolean canSpawn(EntityType<Creatures.Creature> type, net.minecraft.world.level.ServerLevelAccessor level, EntitySpawnReason reason, BlockPos pos, net.minecraft.util.RandomSource random) {
        if (reason == EntitySpawnReason.SPAWNER || reason == EntitySpawnReason.COMMAND) return true;
        if (pos.getY() < 50) return false;
        if (net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(type).getPath().equals("lizard")) return true;
        return level.getEntitiesOfClass(CannonFodder.class, new net.minecraft.world.phys.AABB(pos).inflate(20, 10, 20), e -> e.getType() == type).size() <= 2;
    }
}
