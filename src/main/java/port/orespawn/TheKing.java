package port.orespawn;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.BossEvent.BossBarColor;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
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
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;

final class TheKing extends FlyingBoss {
   private static final EntityDataAccessor<Integer> ULTIMATE_PHASE =
      SynchedEntityData.defineId(TheKing.class, EntityDataSerializers.INT);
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
   private final RoyalDrama drama = new RoyalDrama(this, true);
   RoyalDrama drama() { return drama; }
   java.util.UUID owner() { return princeOwner; }
   private int lastImmuneNoticeTick = -100;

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

   @Override protected void defineSynchedData(SynchedEntityData.Builder builder) {
      super.defineSynchedData(builder);
      builder.define(ULTIMATE_PHASE, 0);
   }

   int royalPhase() { return entityData.get(ULTIMATE_PHASE); }

   private int phaseFromHealth() {
      if (!ascended) return 0;
      float remaining = getHealth() / getMaxHealth();
      return remaining > .75f ? 1 : remaining > .5f ? 2 : remaining > .25f ? 3 : 4;
   }

   private Component phaseName(int phase) {
      return Component.translatable(phase == 1 ? "entity.orespawn.the_ultimate_king"
         : "entity.orespawn.the_ultimate_king.phase." + phase);
   }

   private void updatePhase(ServerLevel level) {
      int phase = phaseFromHealth();
      if (royalPhase() == phase) return;
      entityData.set(ULTIMATE_PHASE, phase);
      Component name = phaseName(phase);
      setCustomName(name);
      setBossBarPhase(name, switch (phase) {
         case 2 -> BossBarColor.WHITE;
         case 3 -> BossBarColor.BLUE;
         case 4 -> BossBarColor.RED;
         default -> BossBarColor.PURPLE;
      });
      if (phase > 1) {
         for (var player : level.getPlayers(p -> p.distanceToSqr(this) < 128 * 128))
            player.sendSystemMessage(Component.translatable("message.orespawn.ultimate_king.phase." + phase));
      }
   }

   /**
    * What the new Ultimate King says while it charges (500 ticks), to every player within 128 blocks: it thanks its
    * owner, turns on them and counts down from 5. At 0 the charge ends and it starts attacking.
    */
   private void ascensionSpeech(ServerLevel level) {
      int line = switch (ascensionCharge) {
         case 20 -> 1; case 100 -> 2; case 180 -> 3; case 260 -> 4; case 340 -> 5;
         default -> 0;
      };
      boolean count = ascensionCharge >= 400 && ascensionCharge % 20 == 0;
      if (line == 0 && !count) return;
      var ownerPlayer = princeOwner == null ? null : level.getServer().getPlayerList().getPlayer(princeOwner);
      Component ownerName = ownerPlayer != null ? ownerPlayer.getDisplayName()
         : Component.translatable("message.orespawn.ultimate_king.speech.nobody");
      int seconds = (500 - ascensionCharge) / 20;
      Component title = count ? Component.literal(seconds == 0 ? "0" : String.valueOf(seconds))
         .withStyle(seconds == 0 ? net.minecraft.ChatFormatting.DARK_RED : net.minecraft.ChatFormatting.GOLD) : null;
      Component speech = line > 0 ? Component.translatable("message.orespawn.ultimate_king.speech." + line, ownerName)
         .withStyle(net.minecraft.ChatFormatting.DARK_PURPLE)
         : seconds == 0 ? Component.translatable("message.orespawn.ultimate_king.speech.zero").withStyle(net.minecraft.ChatFormatting.DARK_RED)
         : null;
      for (var player : level.getPlayers(p -> p.distanceToSqr(this) < 128 * 128)) {
         if (speech != null) player.sendSystemMessage(Component.translatable("message.orespawn.ultimate_king.speaker").append(speech));
         if (title != null) {
            player.connection.send(new net.minecraft.network.protocol.game.ClientboundSetTitlesAnimationPacket(0, 20, 5));
            player.connection.send(new net.minecraft.network.protocol.game.ClientboundSetTitleTextPacket(title));
            if (seconds == 0) player.connection.send(new net.minecraft.network.protocol.game.ClientboundSetSubtitleTextPacket(
               Component.translatable("message.orespawn.ultimate_king.speech.zero").withStyle(net.minecraft.ChatFormatting.DARK_PURPLE)));
         }
      }
      var sound = seconds == 0 && count ? net.minecraft.sounds.SoundEvents.ENDER_DRAGON_GROWL
         : count ? net.minecraft.sounds.SoundEvents.NOTE_BLOCK_BASS.value() : net.minecraft.sounds.SoundEvents.ENDER_DRAGON_AMBIENT;
      level.playSound(null, getX(), getY(), getZ(), sound, net.minecraft.sounds.SoundSource.HOSTILE, count && seconds > 0 ? 3 : 6, 1);
   }

   void ascend(java.util.UUID owner) {
      ascended = true;
      princeOwner = owner;
      guardHome = null;
      setCustomName(net.minecraft.network.chat.Component.translatable("entity.orespawn.the_ultimate_king"));
      entityData.set(ULTIMATE_PHASE, 1);
      setHealth(getMaxHealth());
      setPersistenceRequired();
      xpReward = 50000;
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
            new DirectFlight.CappedTarget<>(this, Mob.class, 48, (var1, var2) -> var1 != this && !(var1 instanceof TheKing) && !(var1 instanceof TheQueen) && !(var1 instanceof RoyalChild) && !(var1 instanceof Mobzilla))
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
         updatePhase(var1);
         if (ascensionCharge < 500) {
            if (!drama.pauseCharge(var1, princeOwner, ascensionCharge >= 400)) {
               ascensionCharge++;
               ascensionSpeech(var1);
               if (ascensionCharge == 400) drama.storm(var1);
               if (ascensionCharge == 500) drama.zero(var1);
            }
            setTarget(null);
            getNavigation().stop();
            if (ascensionCharge % 10 == 0)
               var1.sendParticles(net.minecraft.core.particles.ParticleTypes.PORTAL,
                  getX(), getY() + getBbHeight() / 2, getZ(), 8, 4, 5, 4, .02);
            return;
         }
         drama.fightTick(var1, princeOwner);
         if (tickCount % 12 == 0 && royalPhase() > 1) {
            var particle = switch (royalPhase()) {
               case 2 -> net.minecraft.core.particles.ParticleTypes.END_ROD;
               case 3 -> net.minecraft.core.particles.ParticleTypes.ENCHANT;
               default -> net.minecraft.core.particles.ParticleTypes.PORTAL;
            };
            var1.sendParticles(particle, getX(), getY() + getBbHeight() / 2,
               getZ(), 12, getBbWidth() / 3, getBbHeight() / 3, getBbWidth() / 3, .01);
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
            this.volleyCooldown = this.fireVolley(var1, var2) ? (ascended ? ULTIMATE_VOLLEY_COOLDOWN : 80) : 10;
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
               ascended ? (var4 == 0 && var6 == 0 ? 5 : 3) : (var4 == 0 && var6 == 0 ? 3 : 1));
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

      int phase = phaseFromHealth();
      boolean projectile = var2.is(DamageTypeTags.IS_PROJECTILE) || var2.getDirectEntity() instanceof Projectile;
      boolean fireOrExplosion = var2.is(DamageTypeTags.IS_FIRE) || var2.is(DamageTypeTags.IS_EXPLOSION);
      boolean melee = var2.getDirectEntity() instanceof LivingEntity && !projectile && !fireOrExplosion;
      if (phase == 2 && melee || phase == 3 && projectile || phase == 4 && fireOrExplosion) {
         if (tickCount - lastImmuneNoticeTick >= 20) {
            lastImmuneNoticeTick = tickCount;
            if (var2.getEntity() instanceof net.minecraft.server.level.ServerPlayer attacker)
               attacker.sendOverlayMessage(Component.translatable("message.orespawn.ultimate_king.immune." + phase));
            var1.sendParticles(net.minecraft.core.particles.ParticleTypes.SMOKE,
               getX(), getY() + getBbHeight() / 2, getZ(), 16, 3, 4, 3, .03);
         }
         return false;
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
      if (heirs && ascended && level() instanceof ServerLevel server) drama.died(server, princeOwner, source);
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
      drama.save(var1);
      var1.putInt("KingPhase", phaseFromHealth());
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
      drama.load(var1);
      try { princeOwner = java.util.UUID.fromString(var1.getStringOr("KingPrinceOwner", "")); }
      catch (IllegalArgumentException ignored) { princeOwner = null; }
      if (ascended) {
         int phase = phaseFromHealth();
         entityData.set(ULTIMATE_PHASE, phase);
         Component name = phaseName(phase);
         setCustomName(name);
         setBossBarPhase(name, switch (phase) {
            case 2 -> BossBarColor.WHITE;
            case 3 -> BossBarColor.BLUE;
            case 4 -> BossBarColor.RED;
            default -> BossBarColor.PURPLE;
         });
      }
      if (ascended) xpReward = 50000;
      if (var1.getBooleanOr("KingGuard", false)) {
         this.guardHome = new BlockPos(var1.getIntOr("KingHomeX", 0), var1.getIntOr("KingHomeY", 64), var1.getIntOr("KingHomeZ", 0));
      }
   }
}
