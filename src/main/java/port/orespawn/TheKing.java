package port.orespawn;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.BossEvent.BossBarColor;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomFlyingGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.hurtingprojectile.LargeFireball;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;

final class TheKing extends FlyingBoss {
   private static final float ULTIMATE_HEALTH = 21000f;
   private static final double ULTIMATE_DAMAGE = 700;
   private static final int ULTIMATE_VOLLEY_COOLDOWN = 30;
   private int volleyCooldown = 55;
   private int meleeCooldown;
   private int hurtCooldown;
   private BlockPos guardHome;
   private boolean ascended;
   private int ascensionCharge;
   private java.util.UUID princeOwner;

   TheKing(EntityType<? extends PathfinderMob> var1, Level var2) {
      super(var1, var2, BossBarColor.PURPLE);
      this.moveControl = new FlyingMoveControl(this, 18, true);
      this.setNoGravity(true);
      this.noPhysics = true;
      this.setPersistenceRequired();
      this.xpReward = 25000;
   }

   static boolean canSpawn(EntityType<Creatures.Creature> var0, ServerLevelAccessor var1, EntitySpawnReason var2, BlockPos var3, RandomSource var4) {
      return var1.getDifficulty() != Difficulty.PEACEFUL && var2 != EntitySpawnReason.NATURAL;
   }

   void guard(BlockPos var1) {
      this.guardHome = var1.immutable();
   }

   void ascend(java.util.UUID owner) {
      ascended = true;
      princeOwner = owner;
      guardHome = null;
      setCustomName(net.minecraft.network.chat.Component.translatable("entity.orespawn.the_ultimate_king"));
      setHealth(getMaxHealth());
      setPersistenceRequired();
      xpReward = 50000;
   }

   @Override protected float healthScale() {
      return ascended ? Math.min(super.healthScale(), getMaxHealth() / ULTIMATE_HEALTH) : super.healthScale();
   }

   @Override
   protected PathNavigation createNavigation(Level var1) {
      return new FlyingPathNavigation(this, var1);
   }

   @Override
   protected void registerGoals() {
      this.goalSelector.addGoal(3, new WaterAvoidingRandomFlyingGoal(this, 1.0));
      this.goalSelector.addGoal(4, new LookAtPlayerGoal(this, Player.class, 96.0F));
      this.targetSelector.addGoal(1, new HurtByTargetGoal(this, new Class[0]));
      this.targetSelector.addGoal(2, new NearestAttackableTargetGoal(this, Player.class, true));
      this.targetSelector
         .addGoal(
            3,
            new NearestAttackableTargetGoal(this, Mob.class, true, (var1, var2) -> var1 != this && !(var1 instanceof TheKing) && !(var1 instanceof TheQueen) && !(var1 instanceof RoyalChild) && !(var1 instanceof Mobzilla))
         );
   }

   @Override
   protected void customServerAiStep(ServerLevel var1) {
      super.customServerAiStep(var1);
      if (ascended) {
         if (ascensionCharge < 500) {
            ascensionCharge++;
            setTarget(null);
            getNavigation().stop();
            if (ascensionCharge % 10 == 0)
               var1.sendParticles(net.minecraft.core.particles.ParticleTypes.PORTAL,
                  getX(), getY() + getBbHeight() / 2, getZ(), 8, 4, 5, 4, .02);
            return;
         }
         var attack = getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);
         if (attack != null && attack.getBaseValue() != ULTIMATE_DAMAGE) attack.setBaseValue(ULTIMATE_DAMAGE);
      }
      if (this.volleyCooldown > 0) {
         this.volleyCooldown--;
      }

      if (this.meleeCooldown > 0) {
         this.meleeCooldown--;
      }

      if (this.hurtCooldown > 0) {
         this.hurtCooldown--;
      }

      LivingEntity var2 = this.getTarget();
      if (this.guardHome != null && var2 != null && var2.distanceToSqr(Vec3.atCenterOf(this.guardHome)) > 25600.0) {
         this.setTarget(null);
         var2 = null;
      }

      if (var2 != null && var2.isAlive()) {
         this.setAggressive(true);
         this.getLookControl().setLookAt(var2);
         double var3 = this.distanceToSqr(var2);
         if (var3 > 576.0) {
            this.getMoveControl().setWantedPosition(var2.getX(), var2.getY() + 16.0, var2.getZ(), 1.1);
         } else if (var3 < 144.0) {
            this.getMoveControl()
               .setWantedPosition(
                  this.getX() - (var2.getX() - this.getX()), Math.min(var1.getMaxY() - 30, this.getY() + 8.0), this.getZ() - (var2.getZ() - this.getZ()), 0.7
               );
         }

         if (var3 < 625.0 && this.meleeCooldown == 0 && this.doHurtTarget(var1, var2)) {
            this.meleeCooldown = ascended ? 12 : 30;
         }

         if (var3 < 10000.0 && this.volleyCooldown == 0 && this.hasLineOfSight(var2)) {
            this.fireVolley(var1, var2);
            this.volleyCooldown = ascended ? ULTIMATE_VOLLEY_COOLDOWN : 80;
         }
      } else {
         this.setAggressive(false);
         if (this.guardHome != null && this.distanceToSqr(Vec3.atCenterOf(this.guardHome)) > 900.0) {
            this.getMoveControl().setWantedPosition(this.guardHome.getX() + 0.5, this.guardHome.getY() + 16, this.guardHome.getZ() + 0.5, 0.8);
         }
      }
   }

   private void fireVolley(ServerLevel var1, LivingEntity var2) {
      float var3 = (float)Math.toRadians(this.yBodyRot);

      for (int var4 = -1; var4 <= 1; var4++) {
         Vec3 var5 = this.position().add(Math.cos(var3) * var4 * 5.2, this.getBbHeight() * 0.62, Math.sin(var3) * var4 * 5.2);

         for (int var6 = -1; var6 <= 1; var6++) {
            Vec3 var7 = var2.getEyePosition().subtract(var5).normalize().yRot(var6 * 0.09F);
            LargeFireball var8 = new LargeFireball(var1, this, var7,
               ascended ? (var4 == 0 && var6 == 0 ? 5 : 3) : (var4 == 0 && var6 == 0 ? 3 : 1));
            var8.setPos(var5.add(var7.scale(2.0)));
            var1.addFreshEntity(var8);
         }
      }
   }

   @Override
   public boolean doHurtTarget(ServerLevel var1, Entity var2) {
      boolean var3 = super.doHurtTarget(var1, var2);
      if (var3 && var2 instanceof LivingEntity var4) {
         Vec3 var5 = var4.position().subtract(this.position()).multiply(1.0, 0.0, 1.0).normalize();
         var4.push(var5.x * 3.3, 0.45, var5.z * 3.3);
      }

      return var3;
   }

   public boolean hurtServer(ServerLevel var1, DamageSource var2, float var3) {
      if (var2.is(DamageTypes.GENERIC_KILL) || var2.is(DamageTypes.FELL_OUT_OF_WORLD)) {
         return super.hurtServer(var1, var2, var3);
      }

      if (!(var2.getEntity() instanceof TheKing) && !var2.is(DamageTypes.IN_WALL) && this.hurtCooldown <= 0) {
         boolean var4 = super.hurtServer(var1, var2, Math.min(750.0F, var3));
         if (var4) {
            this.hurtCooldown = 20;
         }

         return var4;
      } else {
         return false;
      }
   }

   public boolean removeWhenFarAway(double var1) {
      return false;
   }

   @Override
   public void die(DamageSource source) {
      boolean heirs = !dead && level() instanceof ServerLevel;
      super.die(source);
      if (heirs && level() instanceof ServerLevel server) {
         var prince = Creatures.SPECIES.get("the_prince").type().get().create(server, EntitySpawnReason.TRIGGERED);
         if (prince != null) {
            prince.snapTo(getX(), getY() + 10, getZ(), getYRot(), 0);
            prince.setPersistenceRequired();
            server.addFreshEntity(prince);
         }
      }
   }

   protected void addAdditionalSaveData(ValueOutput var1) {
      super.addAdditionalSaveData(var1);
      var1.putBoolean("KingAscended", ascended);
      var1.putInt("KingAscensionCharge", ascensionCharge);
      if (princeOwner != null) var1.putString("KingPrinceOwner", princeOwner.toString());
      if (this.guardHome != null) {
         var1.putInt("KingHomeX", this.guardHome.getX());
         var1.putInt("KingHomeY", this.guardHome.getY());
         var1.putInt("KingHomeZ", this.guardHome.getZ());
         var1.putBoolean("KingGuard", true);
      }
   }

   protected void readAdditionalSaveData(ValueInput var1) {
      super.readAdditionalSaveData(var1);
      ascended = var1.getBooleanOr("KingAscended", false);
      ascensionCharge = Math.max(0, var1.getIntOr("KingAscensionCharge", 0));
      try { princeOwner = java.util.UUID.fromString(var1.getStringOr("KingPrinceOwner", "")); }
      catch (IllegalArgumentException ignored) { princeOwner = null; }
      if (ascended) setCustomName(net.minecraft.network.chat.Component.translatable("entity.orespawn.the_ultimate_king"));
      if (ascended) xpReward = 50000;
      if (var1.getBooleanOr("KingGuard", false)) {
         this.guardHome = new BlockPos(var1.getIntOr("KingHomeX", 0), var1.getIntOr("KingHomeY", 64), var1.getIntOr("KingHomeZ", 0));
      }
   }
}
