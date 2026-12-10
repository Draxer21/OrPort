package port.orespawn;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.BossEvent;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;

/** Forest boss: trees restore its health; an injured survivor transforms after 2400 ticks. */
final class CaterKiller extends FlyingBoss {
    private int woundedTicks;
    private int webCooldown = 40;

    CaterKiller(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level, BossEvent.BossBarColor.GREEN);
        setPersistenceRequired();
        xpReward = 250;
    }

    @Override public int getMaxSpawnClusterSize() { return 1; }

    static boolean canSpawn(EntityType<Creatures.Creature> type, ServerLevelAccessor level,
            EntitySpawnReason reason, BlockPos pos, RandomSource random) {
        if (level.getDifficulty() == Difficulty.PEACEFUL) return false;
        if (reason != EntitySpawnReason.NATURAL) return true;
        return pos.getY() >= 50 && Mob.checkMobSpawnRules(type, level, reason, pos, random)
            && level.getEntitiesOfClass(CaterKiller.class, new AABB(pos).inflate(48)).isEmpty();
    }

    @Override protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.1, false));
        goalSelector.addGoal(4, new WaterAvoidingRandomStrollGoal(this, .8));
        goalSelector.addGoal(5, new LookAtPlayerGoal(this, Player.class, 24));
        targetSelector.addGoal(1, new HurtByTargetGoal(this));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
        targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Mob.class, true,
            (mob, level) -> mob != this && !(mob instanceof CaterKiller || mob instanceof Brutalfly)));
    }

    @Override protected void customServerAiStep(ServerLevel level) {
        super.customServerAiStep(level);
        RoyalDrama.intro(level, this, "caterkiller", net.minecraft.sounds.SoundEvents.SPIDER_AMBIENT);
        if (getHealth() < getMaxHealth() - 1) {
            if (++woundedTicks > 2400) {
                metamorphose(level);
                return;
            }
            if (tickCount % 20 == 0) {
                // nearTree reads 567 blocks; remember the answer for 5 seconds.
                if (treeCheckTick <= tickCount) { nearTreeCache = nearTree(level); treeCheckTick = tickCount + 100; }
                if (nearTreeCache) heal(4);
            }
        } else {
            // Fully healed: the next wound starts a fresh 2400-tick countdown.
            woundedTicks = 0;
        }
        if (tickCount % 40 == 0 && level.getGameRules().get(GameRules.MOB_GRIEFING)) clearPlant(level);
        if (webCooldown > 0) webCooldown--;
        LivingEntity target = getTarget();
        setAggressive(target != null && target.isAlive());
        if (target == null || !target.isAlive() || webCooldown > 0
                || distanceToSqr(target) > 400 || !hasLineOfSight(target)) return;
        var direction = target.getEyePosition().subtract(getEyePosition()).normalize();
        var web = new CaterWebShot(this, level);
        web.setPos(getEyePosition().add(direction.scale(1.8)));
        web.shoot(direction.x, direction.y, direction.z, 1.6f, 0);
        if (level.addFreshEntity(web)) webCooldown = 65;
    }

    private boolean nearTreeCache;
    private int treeCheckTick;

    private boolean nearTree(ServerLevel level) {
        BlockPos base = blockPosition();
        for (BlockPos pos : BlockPos.betweenClosed(base.offset(-4, -1, -4), base.offset(4, 5, 4))) {
            var block = level.getBlockState(pos);
            if (block.is(BlockTags.LEAVES) || block.is(BlockTags.LOGS)) return true;
        }
        return false;
    }

    private void clearPlant(ServerLevel level) {
        BlockPos base = blockPosition();
        for (int attempt = 0; attempt < 12; attempt++) {
            BlockPos pos = base.offset(random.nextInt(7) - 3, random.nextInt(4), random.nextInt(7) - 3);
            var block = level.getBlockState(pos);
            if ((block.is(BlockTags.LEAVES) || block.is(Blocks.SHORT_GRASS)
                    || block.is(Blocks.TALL_GRASS) || block.is(Blocks.VINE)) && level.mayInteract(this, pos)) {
                level.destroyBlock(pos, false, this);
                return;
            }
        }
    }

    private void metamorphose(ServerLevel level) {
        var grown = (Brutalfly)Creatures.SPECIES.get("brutalfly").type().get().create(level, EntitySpawnReason.TRIGGERED);
        if (grown == null) return;
        grown.snapTo(getX(), getY() + 5, getZ(), getYRot(), 0);
        grown.setPersistenceRequired();
        grown.setCustomName(getCustomName());
        grown.setCustomNameVisible(isCustomNameVisible());
        for (String tag : entityTags()) grown.addTag(tag);
        grown.removeTag("orespawn_intro");
        if (!level.addFreshEntity(grown)) return;
        RoyalDrama.intro(level, grown, "metamorphosis", net.minecraft.sounds.SoundEvents.ENDER_DRAGON_GROWL);
        for (int i = 0; i < 10; i++) {
            var butterfly = Creatures.SPECIES.get("butterfly").type().get().create(level, EntitySpawnReason.TRIGGERED);
            if (butterfly == null) continue;
            butterfly.snapTo(getX() + random.nextDouble() * 5 - 2.5, getY() + 2 + random.nextDouble() * 3,
                getZ() + random.nextDouble() * 5 - 2.5, random.nextFloat() * 360, 0);
            level.addFreshEntity(butterfly);
        }
        level.sendParticles(ParticleTypes.POOF, getX(), getY() + 3, getZ(), 45, 2, 2, 2, .08);
        discard();
    }

    @Override protected void addAdditionalSaveData(ValueOutput out) {
        super.addAdditionalSaveData(out);
        out.putInt("CaterkillerWoundedTicks", woundedTicks);
        out.putInt("CaterkillerWebCooldown", webCooldown);
    }

    @Override protected void readAdditionalSaveData(ValueInput in) {
        super.readAdditionalSaveData(in);
        woundedTicks = Math.max(0, in.getIntOr("CaterkillerWoundedTicks", 0));
        webCooldown = Math.max(0, in.getIntOr("CaterkillerWebCooldown", 40));
    }
}
