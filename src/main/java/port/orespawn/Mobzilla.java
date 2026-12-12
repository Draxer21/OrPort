package port.orespawn;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.BossEvent.BossBarColor;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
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
import net.minecraft.world.entity.projectile.hurtingprojectile.LargeFireball;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

class Mobzilla extends FlyingBoss {
   private int fireCooldown = 75;
   private int lightningCooldown = 160;
   private int stompCooldown = 110;
   private boolean jumped;

   Mobzilla(EntityType<? extends PathfinderMob> var1, Level var2) {
      this(var1, var2, BossBarColor.RED);
   }

   protected Mobzilla(EntityType<? extends PathfinderMob> var1, Level var2, BossBarColor color) {
      super(var1, var2, color);
      this.xpReward = 10000;
      this.keepUnlessNatural = true;
   }

   static boolean canSpawn(EntityType<Creatures.Creature> var0, ServerLevelAccessor var1, EntitySpawnReason var2, BlockPos var3, RandomSource var4) {
      if (var1.getDifficulty() == Difficulty.PEACEFUL) {
         return false;
      } else {
         return var2 != EntitySpawnReason.SPAWNER && var2 != EntitySpawnReason.COMMAND
            ? var1.getLevel().dimension() == Level.OVERWORLD
               && var3.getY() >= 50
               && !var1.getLevel().isRaining()
               && var4.nextInt(40) == 0
               && var1.getEntitiesOfClass(Mobzilla.class, new AABB(var3).inflate(128.0, 48.0, 128.0)).isEmpty()
               && Mob.checkMobSpawnRules(var0, var1, var2, var3, var4)
            : true;
      }
   }

   /**
    * Walks straight at its target instead of pathfinding (a 10x25 box made each node scan ~2,500 blocks and the
    * melee goal recomputed paths every few ticks); crushTerrain already clears what is in the way.
    */
   @Override
   protected net.minecraft.world.entity.ai.navigation.PathNavigation createNavigation(Level level) {
      return new DirectFlight.Navigation(this, level, false);
   }

   @Override
   protected void registerGoals() {
      this.goalSelector.addGoal(0, new FloatGoal(this));
      this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.0, true));
      this.goalSelector.addGoal(5, DirectFlight.Wander.walking(this, 0.8, 240, 12));
      this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 64.0F));
      this.targetSelector.addGoal(1, new HurtByTargetGoal(this, new Class[0]));
      this.targetSelector.addGoal(2, new NearestAttackableTargetGoal(this, Player.class, true));
   }

   @Override
   protected void customServerAiStep(ServerLevel var1) {
      super.customServerAiStep(var1);
      introduce(var1);
      if (this.fireCooldown > 0) {
         this.fireCooldown--;
      }

      if (this.lightningCooldown > 0) {
         this.lightningCooldown--;
      }

      if (this.stompCooldown > 0) {
         this.stompCooldown--;
      }

      if (this.tickCount % 10 == 0 && this.getTarget() != null) {
         this.crushTerrain(var1);
      }

      LivingEntity var2 = this.getTarget();
      if (var2 != null && var2.isAlive()) {
         this.getLookControl().setLookAt(var2);
         double var3 = this.distanceToSqr(var2);
         if (var3 < 576.0 && this.stompCooldown == 0 && this.onGround()) {
            this.setDeltaMovement(this.getDeltaMovement().add(0.0, 0.7, 0.0));
            this.jumped = true;
            this.stompCooldown = 120;
         }

         if (this.jumped && this.onGround() && this.tickCount % 2 == 0) {
            this.jumped = false;

            for (LivingEntity var6 : var1.getEntitiesOfClass(
               LivingEntity.class, this.getBoundingBox().inflate(11.0, 2.0, 11.0), var1x -> var1x != this && var1x.isAlive()
            )) {
               if (var6.hurtServer(var1, this.damageSources().mobAttack(this), 65.0F)) {
                  Vec3 var7 = var6.position().subtract(this.position()).multiply(1.0, 0.0, 1.0).normalize();
                  var6.push(var7.x * 2.5, 0.8, var7.z * 2.5);
               }
            }

            var1.sendParticles(ParticleTypes.EXPLOSION, this.getX(), this.getY() + 1.0, this.getZ(), 20, 5.0, 0.5, 5.0, 0.05);
         }

         this.rangedAttacks(var1, var2, var3);
      }
   }

   /** Title and roar the first time it acts; Space Mobzilla has its own. */
   protected void introduce(ServerLevel level) {
      RoyalDrama.intro(level, this, "mobzilla", net.minecraft.sounds.SoundEvents.ENDER_DRAGON_GROWL);
   }

   /** Fireball fan and lightning strike; Space Mobzilla replaces them with its cosmic attacks. */
   protected void rangedAttacks(ServerLevel var1, LivingEntity var2, double var3) {
      if (var3 > 144.0 && var3 < 4096.0 && this.fireCooldown == 0 && !tooManyShots(9) && this.hasLineOfSight(var2)) {
         Vec3 var9 = var2.getEyePosition().subtract(this.getEyePosition()).normalize();

         for (int var10 = -1; var10 <= 1; var10++) {
            Vec3 var11 = var9.yRot(var10 * 0.12F);
            LargeFireball var8 = new LargeFireball(var1, this, var11, 2);
            var8.setPos(this.getEyePosition().add(var11.scale(5.0)));
            if (var1.addFreshEntity(var8)) trackShot(var8);
         }

         this.fireCooldown = 85;
      }

      if (var3 < 1024.0 && this.lightningCooldown == 0 && this.hasLineOfSight(var2)) {
         if (var2.hurtServer(var1, this.damageSources().mobAttack(this), 100.0F)) {
            var2.igniteForSeconds(5.0F);
         }

         var1.sendParticles(ParticleTypes.ELECTRIC_SPARK, var2.getX(), var2.getY() + var2.getBbHeight() / 2.0F, var2.getZ(), 40, 1.2, 2.0, 1.2, 0.2);
         this.lightningCooldown = 180;
      }
   }

   private void crushTerrain(ServerLevel var1) {
      if ((Boolean)var1.getGameRules().get(GameRules.MOB_GRIEFING)) {
         int var2 = 0;
         BlockPos var3 = this.blockPosition();

         for (int var4 = 0; var4 < 6 && var2 < 12; var4++) {
            for (int var5 = -5; var5 <= 5 && var2 < 12; var5++) {
               for (int var6 = -5; var6 <= 5 && var2 < 12; var6++) {
                  BlockPos var7 = var3.offset(var5, var4, var6);
                  BlockState var8 = var1.getBlockState(var7);
                  float hardness;
                  if (!var8.isAir()
                     && !var8.hasBlockEntity()
                     && var8.getFluidState().isEmpty()
                     && (hardness = var8.getDestroySpeed(var1, var7)) >= 0.0F
                     && hardness <= 5.0F
                     && var1.mayInteract(this, var7)
                     && var1.destroyBlock(var7, false, this)) {
                     var2++;
                  }
               }
            }
         }
      }
   }

   public boolean hurtServer(ServerLevel var1, DamageSource var2, float var3) {
      return !var2.is(DamageTypes.GENERIC_KILL) && !var2.is(DamageTypes.FELL_OUT_OF_WORLD)
         ? super.hurtServer(var1, var2, Math.min(this.damageCap(), var3))
         : super.hurtServer(var1, var2, var3);
   }

   /** Largest single hit it takes, so one-shot weapons cannot skip the fight. */
   protected float damageCap() {
      return 750.0F;
   }

   public boolean removeWhenFarAway(double var1) {
      return false;
   }
}
