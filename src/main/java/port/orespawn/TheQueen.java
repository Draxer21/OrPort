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
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;

final class TheQueen extends FlyingBoss {
   private static final EntityDataAccessor<Boolean> ULTIMATE_QUEEN =
      SynchedEntityData.defineId(TheQueen.class, EntityDataSerializers.BOOLEAN);
   private static final float ULTIMATE_HEALTH = 15000f;
   private int volleyCooldown = 45;
   private int meleeCooldown;
   private int hurtCooldown;
   private int combatPhase;
   private BlockPos guardHome;
   private boolean ascended;
   private int ascensionCharge;
   private java.util.UUID princessOwner;
   private final RoyalDrama drama = new RoyalDrama(this, false);
   RoyalDrama drama() { return drama; }
   java.util.UUID owner() { return princessOwner; }

   TheQueen(EntityType<? extends PathfinderMob> var1, Level var2) {
      super(var1, var2, BossBarColor.PINK);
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

   @Override protected void defineSynchedData(SynchedEntityData.Builder builder) {
      super.defineSynchedData(builder);
      builder.define(ULTIMATE_QUEEN, false);
   }

   boolean isAscended() { return entityData.get(ULTIMATE_QUEEN); }

   /**
    * What the new Ultimate Queen says while it charges (300 ticks), to every player within 128 blocks: softer than
    * the King, she says goodbye to her owner and counts down from 3. At 0 the charge ends and she starts attacking.
    */
   private void ascensionSpeech(ServerLevel level) {
      int line = switch (ascensionCharge) {
         case 20 -> 1; case 75 -> 2; case 135 -> 3; case 195 -> 4;
         default -> 0;
      };
      boolean count = ascensionCharge >= 240 && ascensionCharge % 20 == 0;
      if (line == 0 && !count) return;
      var ownerPlayer = princessOwner == null ? null : level.getServer().getPlayerList().getPlayer(princessOwner);
      Component ownerName = ownerPlayer != null ? ownerPlayer.getDisplayName()
         : Component.translatable("message.orespawn.ultimate_queen.speech.nobody");
      int seconds = (300 - ascensionCharge) / 20;
      Component speech = line > 0 ? Component.translatable("message.orespawn.ultimate_queen.speech." + line, ownerName)
         .withStyle(net.minecraft.ChatFormatting.LIGHT_PURPLE)
         : seconds == 0 ? Component.translatable("message.orespawn.ultimate_queen.speech.zero").withStyle(net.minecraft.ChatFormatting.DARK_RED)
         : null;
      for (var player : level.getPlayers(p -> p.distanceToSqr(this) < 128 * 128)) {
         if (speech != null) player.sendSystemMessage(Component.translatable("message.orespawn.ultimate_queen.speaker").append(speech));
         if (count) {
            player.connection.send(new net.minecraft.network.protocol.game.ClientboundSetTitlesAnimationPacket(0, 20, 5));
            player.connection.send(new net.minecraft.network.protocol.game.ClientboundSetTitleTextPacket(Component.literal(String.valueOf(seconds))
               .withStyle(seconds == 0 ? net.minecraft.ChatFormatting.DARK_RED : net.minecraft.ChatFormatting.LIGHT_PURPLE)));
            if (seconds == 0) player.connection.send(new net.minecraft.network.protocol.game.ClientboundSetSubtitleTextPacket(
               Component.translatable("message.orespawn.ultimate_queen.speech.zero").withStyle(net.minecraft.ChatFormatting.LIGHT_PURPLE)));
         }
      }
      var sound = count && seconds == 0 ? net.minecraft.sounds.SoundEvents.ENDER_DRAGON_GROWL
         : count ? net.minecraft.sounds.SoundEvents.NOTE_BLOCK_CHIME.value() : net.minecraft.sounds.SoundEvents.AMETHYST_BLOCK_RESONATE;
      level.playSound(null, getX(), getY(), getZ(), sound, net.minecraft.sounds.SoundSource.HOSTILE, count && seconds > 0 ? 3 : 6, 1);
   }

   void ascend(java.util.UUID owner) {
      ascended = true;
      princessOwner = owner;
      guardHome = null;
      entityData.set(ULTIMATE_QUEEN, true);
      Component name = Component.translatable("entity.orespawn.the_ultimate_queen");
      setCustomName(name);
      setBossBarPhase(name, BossBarColor.PINK);
      setHealth(getMaxHealth());
      setPersistenceRequired();
      xpReward = 45000;
   }

   @Override protected float healthScale() {
      return ascended ? Math.min(super.healthScale(), getMaxHealth() / ULTIMATE_HEALTH) : super.healthScale();
   }

   /** No pathfinding: the 22x24 box made every path node scan ~12,000 blocks (see DirectFlight). */
   @Override
   protected PathNavigation createNavigation(Level var1) {
      return new DirectFlight.Navigation(this, var1, true);
   }

   @Override
   protected void registerGoals() {
      this.goalSelector.addGoal(3, DirectFlight.Wander.flying(this, 1.0, 12, 4, 16));
      this.goalSelector.addGoal(4, new LookAtPlayerGoal(this, Player.class, 96.0F));
      this.targetSelector.addGoal(1, new HurtByTargetGoal(this, new Class[0]));
      this.targetSelector.addGoal(2, new NearestAttackableTargetGoal(this, Player.class, true));
      this.targetSelector
         .addGoal(
            3,
            new DirectFlight.CappedTarget<>(this, Mob.class, 48, (var1, var2) -> var1 != this && !(var1 instanceof TheKing) && !(var1 instanceof TheQueen) && !(var1 instanceof Mobzilla) && !(var1 instanceof RoyalChild))
         );
   }

   /** noPhysics lets the royal fly through terrain; never let it sink under the surface or into the void. */
   private void keepAboveGround(ServerLevel level) {
      int surface = level.getHeight(net.minecraft.world.level.levelgen.Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, getBlockX(), getBlockZ());
      if (getY() < surface - 8 || getY() < level.getMinY()) {
         setPos(getX(), surface + 2, getZ());
         setDeltaMovement(getDeltaMovement().multiply(1, 0, 1));
      } else if (getY() < surface) {
         getMoveControl().setWantedPosition(getX(), surface + 8, getZ(), 1.0);
      }
   }

   @Override
   protected void customServerAiStep(ServerLevel var1) {
      super.customServerAiStep(var1);
      keepAboveGround(var1);
      if (ascended) {
         if (ascensionCharge < 300) {
            if (!drama.pauseCharge(var1, princessOwner, ascensionCharge >= 240)) {
               ascensionCharge++;
               ascensionSpeech(var1);
               if (ascensionCharge == 240) drama.storm(var1);
               if (ascensionCharge == 300) drama.zero(var1);
            }
            setTarget(null);
            getNavigation().stop();
            if (ascensionCharge % 10 == 0)
               var1.sendParticles(net.minecraft.core.particles.ParticleTypes.HEART,
                  getX(), getY() + getBbHeight() / 2, getZ(), 8, 4, 5, 4, .02);
            return;
         }
         drama.fightTick(var1, princessOwner);
         if (tickCount % 100 == 0) {
            heal(60);
            var1.sendParticles(net.minecraft.core.particles.ParticleTypes.HAPPY_VILLAGER,
               getX(), getY() + getBbHeight() / 2, getZ(), 16, 4, 5, 4, .03);
         }
      }
      int nextPhase = getHealth() < getMaxHealth() * 0.25f ? 2 : getHealth() < getMaxHealth() * 0.5f ? 1 : 0;
      if (nextPhase != combatPhase) {
         combatPhase = nextPhase;
      }
      double strength = ascended ? (nextPhase == 2 ? 600 : nextPhase == 1 ? 500 : 400)
          : (nextPhase == 2 ? 400 : nextPhase == 1 ? 300 : 225);
      var attack = getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);
      if (attack != null && attack.getBaseValue() != strength) attack.setBaseValue(strength);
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
            this.meleeCooldown = ascended ? 18 : 25;
         }

         if (var3 < 10000.0 && this.volleyCooldown == 0 && this.hasLineOfSight(var2)) {
            this.volleyCooldown = !this.fireVolley(var1, var2) ? 10 : ascended ? (combatPhase == 2 ? 25 : combatPhase == 1 ? 35 : 50)
               : combatPhase == 2 ? 30 : combatPhase == 1 ? 50 : 75;
         }
      } else {
         this.setAggressive(false);
         if (this.guardHome != null && this.distanceToSqr(Vec3.atCenterOf(this.guardHome)) > 900.0) {
            this.getMoveControl().setWantedPosition(this.guardHome.getX() + 0.5, this.guardHome.getY() + 16, this.guardHome.getZ() + 0.5, 0.8);
         }
      }
   }

   /** Nine fireballs; skipped (retried 10 ticks later) while three volleys are still in the air. */
   private boolean fireVolley(ServerLevel var1, LivingEntity var2) {
      if (tooManyShots(27)) return false;
      float var3 = (float)Math.toRadians(this.yBodyRot);

      for (int var4 = -1; var4 <= 1; var4++) {
         Vec3 var5 = this.position().add(Math.cos(var3) * var4 * 5.2, this.getBbHeight() * 0.62, Math.sin(var3) * var4 * 5.2);

         for (int var6 = -1; var6 <= 1; var6++) {
            Vec3 var7 = var2.getEyePosition().subtract(var5).normalize().yRot(var6 * 0.09F);
            LargeFireball var8 = new LargeFireball(var1, this, var7,
               ascended ? (var4 == 0 && var6 == 0 ? 4 : 2) : (var4 == 0 && var6 == 0 ? 3 : 1));
            var8.setPos(var5.add(var7.scale(2.0)));
            if (var1.addFreshEntity(var8)) trackShot(var8);
         }
      }
      return true;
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

      if (!(var2.getEntity() instanceof TheQueen) && !var2.is(DamageTypes.IN_WALL) && this.hurtCooldown <= 0) {
         boolean var4 = super.hurtServer(var1, var2, Math.min(750.0F, var3));
         if (var4) {
            this.hurtCooldown = 20;
         }

         return var4;
      } else {
         return false;
      }
   }

   @Override
   public void die(DamageSource source) {
      boolean heirs = !dead && level() instanceof ServerLevel;
      if (heirs && ascended && level() instanceof ServerLevel server) drama.died(server, princessOwner, source);
      super.die(source);
      if (heirs && level() instanceof ServerLevel server) {
         var princess = Creatures.SPECIES.get("the_princess").type().get().create(server, EntitySpawnReason.TRIGGERED);
         if (princess != null) {
            princess.snapTo(getX(), getY() + 10, getZ(), getYRot(), 0);
            princess.setPersistenceRequired();
            server.addFreshEntity(princess);
         }
      }
   }

   public boolean removeWhenFarAway(double var1) {
      return false;
   }

   protected void addAdditionalSaveData(ValueOutput var1) {
      super.addAdditionalSaveData(var1);
      var1.putBoolean("QueenAscended", ascended);
      var1.putInt("QueenAscensionCharge", ascensionCharge);
      drama.save(var1);
      if (princessOwner != null) var1.putString("QueenPrincessOwner", princessOwner.toString());
      if (this.guardHome != null) {
         var1.putInt("QueenHomeX", this.guardHome.getX());
         var1.putInt("QueenHomeY", this.guardHome.getY());
         var1.putInt("QueenHomeZ", this.guardHome.getZ());
         var1.putBoolean("QueenGuard", true);
      }
   }

   protected void readAdditionalSaveData(ValueInput var1) {
      super.readAdditionalSaveData(var1);
      ascended = var1.getBooleanOr("QueenAscended", false);
      ascensionCharge = Math.max(0, var1.getIntOr("QueenAscensionCharge", 0));
      drama.load(var1);
      try { princessOwner = java.util.UUID.fromString(var1.getStringOr("QueenPrincessOwner", "")); }
      catch (IllegalArgumentException ignored) { princessOwner = null; }
      entityData.set(ULTIMATE_QUEEN, ascended);
      if (ascended) {
         Component name = Component.translatable("entity.orespawn.the_ultimate_queen");
         setCustomName(name);
         setBossBarPhase(name, BossBarColor.PINK);
         xpReward = 45000;
      }
      if (var1.getBooleanOr("QueenGuard", false)) {
         this.guardHome = new BlockPos(var1.getIntOr("QueenHomeX", 0), var1.getIntOr("QueenHomeY", 64), var1.getIntOr("QueenHomeZ", 0));
      }
   }
}
