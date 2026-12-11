package port.orespawn;

import net.minecraft.core.BlockPos;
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
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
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

/** Classic pets of OreSpawn 1.7.10 with behaviour of their own: Rubber Ducky and Stinky (the Hydrolisc is a Companion). */
final class ClassicPets {
    private ClassicPets() {}

    static SoundEvent orespawn(String name) {
        return BuiltInRegistries.SOUND_EVENT.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("orespawn", name));
    }

    static boolean canSpawn(EntityType<Creatures.Creature> type, ServerLevelAccessor level, EntitySpawnReason reason, BlockPos pos, RandomSource random) {
        if (reason == EntitySpawnReason.SPAWNER || reason == EntitySpawnReason.COMMAND) return true;
        String id = BuiltInRegistries.ENTITY_TYPE.getKey(type).getPath();
        return switch (id) {
            case "stinky" -> level.getLevel().isBrightOutside()
                && level.getEntitiesOfClass(Entity.class, new AABB(pos).inflate(20, 10, 20), e -> e.getType() == type).size() <= 2;
            default -> true;
        };
    }

    /**
     * Rubber Ducky: a little duck of rivers and stony shores that floats, looks for water, pecks squids and is tamed with
     * fish. Killed by a player, it comes back as a new duck nearby that remembers (up to ten); at five or more it turns
     * evil, pecks players for 2 and will not sit. The memory fades now and then.
     */
    static final class RubberDucky extends Companion implements ClassicCritters.Animated {
        private static final EntityDataAccessor<Integer> KILLS = SynchedEntityData.defineId(RubberDucky.class, EntityDataSerializers.INT);
        private static final EntityDataAccessor<Integer> ATTACKING = SynchedEntityData.defineId(RubberDucky.class, EntityDataSerializers.INT);
        private LivingEntity buddy;
        private boolean died;
        RubberDucky(EntityType<? extends PathfinderMob> type, Level level) { super(type, level); xpReward = 15; }
        @Override protected void defineSynchedData(SynchedEntityData.Builder builder) { super.defineSynchedData(builder); builder.define(KILLS, 0); builder.define(ATTACKING, 0); }
        int kills() { return entityData.get(KILLS); }
        void setKills(int kills) { entityData.set(KILLS, kills); }
        boolean evil() { return kills() >= 5; }
        @Override public int activity() { return entityData.get(ATTACKING); }
        @Override public boolean canBreatheUnderwater() { return true; }
        @Override public void tick() {
            super.tick();
            if (isInWater()) {
                var m = getDeltaMovement();
                setDeltaMovement(m.x, Math.max(m.y + 0.1, -0.05), m.z);
            }
            resetFallDistance();
        }
        @Override protected InteractionResult mobInteract(Player player, InteractionHand hand) {
            if (player.getItemInHand(hand).isEmpty() && player.getUUID().equals(owner) && evil() && !isResting()) return InteractionResult.PASS;
            return super.mobInteract(player, hand);
        }
        private static boolean isVanillaSquid(Entity e) {
            var id = BuiltInRegistries.ENTITY_TYPE.getKey(e.getType());
            return id.getNamespace().equals("minecraft") && (id.getPath().equals("squid") || id.getPath().equals("glow_squid"));
        }
        private boolean prey(LivingEntity e) {
            if (ClassicCritters.isSpecies(e, "attack_squid") || isVanillaSquid(e)) return true;
            if (e instanceof RubberDucky) { if (random.nextInt(10) == 1) buddy = e; return false; }
            return evil() && e instanceof Player p && !p.isCreative() && !p.isSpectator();
        }
        @Override protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            if (!isInWater() && random.nextInt(50) == 0) {
                var water = ClassicCritters.nearest(this, blockPosition().below(), 13, 5, 5, p -> level.getFluidState(p).is(FluidTags.WATER));
                if (water != null) getNavigation().moveTo(water.getX(), water.getY() - 1, water.getZ(), 1.33);
            }
            if (kills() > 0 && random.nextInt(200) == 1) setKills(kills() - 1);
            if (getHealth() < getMaxHealth() && random.nextInt(300) == 1) heal(1);
            if (level.getDifficulty() != Difficulty.PEACEFUL && random.nextInt(5) == 1) {
                var e = ClassicCritters.closest(this, getBoundingBox().inflate(8, 4, 8), this::prey);
                if (e != null) {
                    if (distanceToSqr(e) < 12) {
                        entityData.set(ATTACKING, 1);
                        if (random.nextInt(4) == 0 || random.nextInt(5) == 1) e.hurtServer(level, damageSources().mobAttack(this), evil() ? 2 : 1);
                    } else getNavigation().moveTo(e, 1.2);
                } else entityData.set(ATTACKING, 0);
            }
            if (buddy != null && buddy.isAlive() && random.nextInt(20) == 1) getNavigation().moveTo(buddy, 1.0);
        }
        @Override public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            boolean hurt = super.hurtServer(level, source, amount);
            setResting(false);
            if (source.getEntity() instanceof Player && !isAlive() && !died) {
                died = true;
                int kills = kills() + 1;
                if (kills < 10) comeBack(level, kills);
            }
            return hurt;
        }
        /** The classic tried 20 spots up to 2 blocks away for one with air above solid ground, and put the new duck there. */
        private void comeBack(ServerLevel level, int kills) {
            for (int m = 0; m < 20; m++) {
                int i = random.nextInt(3) * (random.nextInt(2) == 1 ? -1 : 1), k = random.nextInt(3) * (random.nextInt(2) == 1 ? -1 : 1);
                for (int j = 3; j > -3; j--) {
                    var ground = BlockPos.containing(getX() + i, getY() + j, getZ() + k);
                    if (!level.isEmptyBlock(ground.above()) || level.isEmptyBlock(ground)) continue;
                    var duck = (RubberDucky)getType().create(level, EntitySpawnReason.TRIGGERED);
                    if (duck == null) return;
                    duck.snapTo(ground.getX() + 1, ground.getY() + 1, ground.getZ(), random.nextFloat() * 360, 0);
                    duck.setKills(kills);
                    level.addFreshEntity(duck);
                    return;
                }
            }
        }
        @Override protected void addAdditionalSaveData(ValueOutput out) { super.addAdditionalSaveData(out); out.putInt("KillCount", kills()); }
        @Override protected void readAdditionalSaveData(ValueInput in) { super.readAdditionalSaveData(in); setKills(in.getIntOr("KillCount", 0)); }
        @Override protected SoundEvent getAmbientSound() { return random.nextInt(10) == 1 ? orespawn("entity.duck.hurt") : null; }
        @Override protected SoundEvent getHurtSound(DamageSource source) { return orespawn("entity.duck.hurt"); }
        @Override protected SoundEvent getDeathSound() { return orespawn("entity.duck.hurt"); }
        @Override protected float getSoundVolume() { return 0.8f; }
        @Override public float getVoicePitch() { return 1.2f; }
    }

    /**
     * Stinky: a little dragon of the islands, the Nether and the badlands, tamed with beef. It walks (and digs out coal ore
     * to eat), or flies (when hurt, now and then, when its owner flies or is far away); it fights monsters within 12
     * blocks for 10 damage and flees when a tamed one is nearly dead. Its skin changes colour now and then; it burps up
     * coal and farts out something that depends on the colour. It cannot burn and cactus does not hurt it.
     */
    static final class Stinky extends Companion implements ClassicCritters.Animated {
        private static final EntityDataAccessor<Integer> ACTIVITY = SynchedEntityData.defineId(Stinky.class, EntityDataSerializers.INT);
        private static final EntityDataAccessor<Integer> SKIN = SynchedEntityData.defineId(Stinky.class, EntityDataSerializers.INT);
        private BlockPos flightTarget;
        private boolean ownerFlying;
        Stinky(EntityType<? extends PathfinderMob> type, Level level) { super(type, level); xpReward = 35; }
        @Override protected void defineSynchedData(SynchedEntityData.Builder builder) {
            super.defineSynchedData(builder);
            builder.define(ACTIVITY, 1);
            builder.define(SKIN, 0);
        }
        @Override public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, net.minecraft.world.DifficultyInstance difficulty, EntitySpawnReason reason, SpawnGroupData data) {
            entityData.set(SKIN, random.nextInt(19));
            return super.finalizeSpawn(level, difficulty, reason, data);
        }
        @Override public int activity() { return entityData.get(ACTIVITY); }
        int skin() { return entityData.get(SKIN); }
        private void setActivity(int a) { entityData.set(ACTIVITY, a); }
        private boolean flying() { return activity() == 2; }
        @Override public void tick() {
            super.tick();
            if (flying()) {
                var m = getDeltaMovement();
                setDeltaMovement(m.x, m.y * 0.6, m.z);
            }
            if (isInWater()) {
                var m = getDeltaMovement();
                setDeltaMovement(m.x, m.y + 0.07, m.z);
            }
            resetFallDistance();
            if (!(level() instanceof ServerLevel level)) return;
            if (random.nextInt(1750) == 1) {
                playSound(SoundEvents.PLAYER_BURP, 1, 1);
                drop(level, new ItemStack(Items.COAL), 0.75f, 0.9);
            }
            if (random.nextInt(2000) == 2) {
                playSound(orespawn("entity.stinkbug.fart1"), 1, 1.5f);
                drop(level, new ItemStack(fart(skin())), -0.55f, 0.25);
            }
            if (random.nextInt(2000) == 1) entityData.set(SKIN, random.nextInt(19));
        }
        /** What each of the 19 skins drops behind it (the classic's fruit-tree seeds are saplings here). */
        private static Item fart(int skin) {
            return switch (skin) {
                case 0 -> Items.BLAZE_POWDER; case 1 -> Items.ROTTEN_FLESH; case 2 -> Items.MELON_SEEDS;
                case 3 -> BuiltInRegistries.ITEM.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("orespawn", "uranium_nugget"));
                case 4 -> Items.WHEAT; case 5 -> Items.CLAY_BALL; case 6 -> Items.TORCH; case 7 -> Items.EMERALD; case 8 -> Items.GOLD_INGOT;
                case 9 -> Items.OAK_LEAVES;
                case 10 -> BuiltInRegistries.ITEM.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("orespawn", "titanium_nugget"));
                case 11 -> Items.OAK_SAPLING; case 12 -> Items.DIAMOND; case 13 -> Items.SAND; case 14 -> Items.COBBLESTONE; case 15 -> Items.BONE;
                case 16 -> Items.STRING; case 17 -> Items.CHERRY_SAPLING; default -> Items.ACACIA_SAPLING;
            };
        }
        private void drop(ServerLevel level, ItemStack stack, float ahead, double up) {
            float f = Math.abs(ahead) + Math.abs(random.nextFloat() * Math.abs(ahead)) * Math.signum(ahead);
            if (ahead < 0) f = -f;
            double yaw = Math.toRadians(yHeadRot);
            var item = new net.minecraft.world.entity.item.ItemEntity(level, getX() - f * Math.sin(yaw), getY() + up, getZ() + f * Math.cos(yaw), stack);
            level.addFreshEntity(item);
        }
        private boolean canSee(BlockPos to) {
            var from = new Vec3(getX(), getY() + 0.75, getZ());
            return level().clip(new ClipContext(from, Vec3.atLowerCornerOf(to), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this)).getType() == HitResult.Type.MISS;
        }
        @Override protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            if (random.nextInt(100) == 1 && getHealth() < getMaxHealth()) heal(1);
            if (isResting()) { setActivity(1); return; }
            if (random.nextInt(100) == 1) setActivity(random.nextInt(20) == 1 ? 2 : 1);
            var leader = owner == null ? null : level.getPlayerByUUID(owner);
            ownerFlying = leader != null && leader.getAbilities().flying;
            if (ownerFlying || leader != null && activity() == 1 && distanceToSqr(leader) > 256) setActivity(2);
            move(level, leader);
        }
        private void move(ServerLevel level, Player leader) {
            boolean fresh = flightTarget == null;
            if (fresh) flightTarget = blockPosition();
            if (flying() && random.nextInt(300) == 0) fresh = true;
            if (leader != null && (distanceToSqr(leader) > 100 || ownerFlying && distanceToSqr(leader) > 36)) fresh = true;
            if (random.nextInt(7) == 1 && level.getDifficulty() != Difficulty.PEACEFUL) {
                var e = ClassicCritters.closest(this, getBoundingBox().inflate(12, 6, 12),
                    m -> m instanceof Monster && !ClassicCritters.isSpecies(m, "mothra") && canSee(m.blockPosition()));
                if (e != null) {
                    setActivity(2);
                    fresh = false;
                    if (owner != null && getHealth() / getMaxHealth() < 0.25f)
                        flightTarget = BlockPos.containing(getX() + (getX() - e.getX()), getY() + 1, getZ() + (getZ() - e.getZ()));
                    else {
                        flightTarget = BlockPos.containing(e.getX(), e.getY() + 1, e.getZ());
                        float reach = 3 + e.getBbWidth() / 2;
                        if (distanceToSqr(e) < reach * reach) e.hurtServer(level, damageSources().mobAttack(this), 10);
                    }
                }
            }
            if (!flying()) {
                if (random.nextInt(50) == 0 && level.getGameRules().get(net.minecraft.world.level.gamerules.GameRules.MOB_GRIEFING)) {
                    var coal = ClassicCritters.nearest(this, blockPosition(), 8, 2, 4, p -> level.getBlockState(p).is(Blocks.COAL_ORE) || level.getBlockState(p).is(Blocks.DEEPSLATE_COAL_ORE));
                    if (coal != null) {
                        getNavigation().moveTo(coal.getX(), coal.getY(), coal.getZ(), 1.25);
                        if (coal.distToCenterSqr(position()) < 9) {
                            level.setBlock(coal, Blocks.AIR.defaultBlockState(), 2);
                            heal(1);
                            playSound(SoundEvents.PLAYER_BURP, 0.5f, random.nextFloat() * 0.2f + 1.5f);
                        }
                    }
                }
                return;
            }
            if (flightTarget.closerToCenterThan(position(), 2.1)) fresh = true;
            if (fresh) for (int tries = 50; tries > 0; tries--) {
                double gx = leader != null ? leader.getX() : getX(), gy = leader != null ? leader.getY() : getY(), gz = leader != null ? leader.getZ() : getZ();
                int xd, zd;
                if (leader != null && ownerFlying) { xd = random.nextInt(8); zd = random.nextInt(8); }
                else if (leader != null) { xd = random.nextInt(4) + 6; zd = random.nextInt(4) + 6; }
                else { xd = random.nextInt(5) + 6; zd = random.nextInt(5) + 6; }
                if (random.nextBoolean()) zd = -zd;
                if (random.nextBoolean()) xd = -xd;
                var spot = BlockPos.containing(gx + xd, gy + random.nextInt(6 + (ownerFlying ? 2 : 0)) - 2, gz + zd);
                if (level.isEmptyBlock(spot) && canSee(spot)) { flightTarget = spot; break; }
            }
            double speed = !ownerFlying ? 1 : leader != null && distanceToSqr(leader) > 49 ? 3.5 : 1.75;
            double vx = flightTarget.getX() + 0.5 - getX(), vy = flightTarget.getY() + 0.1 - getY(), vz = flightTarget.getZ() + 0.5 - getZ();
            var m = getDeltaMovement();
            setDeltaMovement(m.x + (Math.signum(vx) * 0.5 - m.x) * 0.15 * speed, m.y + (Math.signum(vy) * 0.7 - m.y) * 0.21 * speed,
                m.z + (Math.signum(vz) * 0.5 - m.z) * 0.15 * speed);
            m = getDeltaMovement();
            float heading = (float)(Math.atan2(m.z, m.x) * 180 / Math.PI) - 90;
            setYRot(getYRot() + Mth.wrapDegrees(heading - getYRot()) / 3);
            yBodyRot = getYRot();
        }
        @Override public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            if (source.is(DamageTypes.CACTUS)) return false;
            boolean hurt = super.hurtServer(level, source, amount);
            setResting(false);
            setActivity(2);
            return hurt;
        }
        @Override public boolean removeWhenFarAway(double distance) { return owner == null && super.removeWhenFarAway(distance); }
        @Override protected void addAdditionalSaveData(ValueOutput out) {
            super.addAdditionalSaveData(out);
            out.putInt("SpyroActivity", activity());
            out.putInt("StinkySkin", skin());
        }
        @Override protected void readAdditionalSaveData(ValueInput in) {
            super.readAdditionalSaveData(in);
            setActivity(in.getIntOr("SpyroActivity", 1));
            entityData.set(SKIN, in.getIntOr("StinkySkin", 0));
        }
        @Override protected SoundEvent getAmbientSound() { return null; }
        @Override protected SoundEvent getHurtSound(DamageSource source) { return orespawn("entity.duck.hurt"); }
        @Override protected SoundEvent getDeathSound() { return orespawn("entity.cryo.death"); }
        @Override protected float getSoundVolume() { return 0.6f; }
    }
}
