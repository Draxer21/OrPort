package port.orespawn;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.BossEvent.BossBarColor;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

/**
 * Space Mobzilla, an original boss of this port: a Mobzilla made of night sky with crystals on its shoulders and knees.
 * It falls on the End as a burning star once the Ender Dragon dies. Harder than Mobzilla, easier than the Ultimate King.
 * <ul>
 *   <li>Asteroid shield: six rocks circle its legs; while any is left it takes a fifth of the damage.</li>
 *   <li>Gravity: pulls nearby players in and lifts them up, so they fall (cosmic armor ignores the fall).</li>
 *   <li>Meteor rain: marks spots around its target, then meteors explode there.</li>
 *   <li>Cosmic breath: a charged beam instead of Mobzilla's fireballs.</li>
 *   <li>Below half health it gets faster, attacks more often and its shield comes back.</li>
 * </ul>
 */
class SpaceMobzilla extends Mobzilla {
   static final int SHIELD_ROCKS = 6;
   private static final Identifier FRENZY = Identifier.fromNamespaceAndPath("orespawn", "space_frenzy");
   private boolean arriving, frenzy;
   private int breathCooldown = 100, gravityCooldown = 260, meteorCooldown = 200, shieldRegen, shieldLeft;
   private int breathCharge, gravityCharge, meteorWarning;
   private Vec3 breathAim;
   private final List<Vec3> meteorSpots = new ArrayList<>();

   SpaceMobzilla(EntityType<? extends PathfinderMob> type, Level level) {
      super(type, level, BossBarColor.PURPLE);
      this.xpReward = 12000;
      this.setPersistenceRequired(); // arrives by its own event, never through natural spawning
   }

   // ------------------------------------------------------------------ arrival
   @Override
   protected void customServerAiStep(ServerLevel level) {
      if (arriving) {
         arrive(level);
         return;
      }
      super.customServerAiStep(level);
      if (tickCount % 20 == 0) shieldLeft = shieldRocks(level).size();
      if (!frenzy && getHealth() < getMaxHealth() / 2) enterFrenzy(level);
      if (frenzy && shieldLeft == 0 && ++shieldRegen >= 900) {
         shieldRegen = 0;
         raiseShield(level);
      }
      tickBreath(level);
      tickGravity(level);
      tickMeteors(level);
   }

   /** Falling from the sky: a trail of fire and stars, then a crater-shaking landing. */
   private void arrive(ServerLevel level) {
      Vec3 v = getDeltaMovement();
      setDeltaMovement(v.x * 0.9, Math.max(v.y, -1.6), v.z * 0.9);
      level.sendParticles(ParticleTypes.FLAME, getX(), getY() + 4, getZ(), 30, 3, 4, 3, 0.05);
      level.sendParticles(ParticleTypes.END_ROD, getX(), getY() + 10, getZ(), 15, 4, 8, 4, 0.1);
      level.sendParticles(ParticleTypes.LARGE_SMOKE, getX(), getY() + 20, getZ(), 10, 3, 4, 3, 0.02);
      if (!onGround() && tickCount < 600) return;
      arriving = false;
      level.sendParticles(ParticleTypes.EXPLOSION_EMITTER, getX(), getY() + 1, getZ(), 6, 6, 1, 6, 0);
      level.sendParticles(ParticleTypes.END_ROD, getX(), getY() + 1, getZ(), 120, 10, 1, 10, 0.3);
      level.playSound(null, getX(), getY(), getZ(), SoundEvents.GENERIC_EXPLODE.value(), SoundSource.HOSTILE, 8, 0.5f);
      for (LivingEntity near : level.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(14, 4, 14), e -> e != this)) {
         if (near.hurtServer(level, damageSources().mobAttack(this), 40)) {
            near.push(near.position().subtract(position()).multiply(1, 0, 1).normalize().scale(2).add(0, 0.8, 0));
            near.hurtMarked = true;
         }
      }
   }

   @Override
   protected void introduce(ServerLevel level) {
      if (entityTags().contains("orespawn_intro")) return;
      RoyalDrama.intro(level, this, "space_mobzilla", SoundEvents.ENDER_DRAGON_GROWL);
      raiseShield(level);
   }

   // ------------------------------------------------------------------ shield
   private List<CosmicAsteroid> shieldRocks(ServerLevel level) {
      return level.getEntitiesOfClass(CosmicAsteroid.class, getBoundingBox().inflate(24),
         rock -> rock.getOwner() == this && !rock.isMeteor());
   }

   private void raiseShield(ServerLevel level) {
      for (CosmicAsteroid old : shieldRocks(level)) old.discard();
      for (int i = 0; i < SHIELD_ROCKS; i++) level.addFreshEntity(CosmicAsteroid.shield(this, level, i, SHIELD_ROCKS));
      shieldLeft = SHIELD_ROCKS;
      announce(level, "shield_up");
      level.playSound(null, getX(), getY(), getZ(), SoundEvents.BEACON_ACTIVATE, SoundSource.HOSTILE, 6, 0.5f);
   }

   void asteroidBroken(ServerLevel level) {
      shieldLeft = Math.max(0, shieldLeft - 1);
      if (shieldLeft == 0) {
         announce(level, "shield_broken");
         level.playSound(null, getX(), getY(), getZ(), SoundEvents.BEACON_DEACTIVATE, SoundSource.HOSTILE, 6, 0.5f);
      }
   }

   boolean shielded() { return shieldLeft > 0; }

   // ------------------------------------------------------------------ phase 2
   private void enterFrenzy(ServerLevel level) {
      frenzy = true;
      var move = getAttribute(Attributes.MOVEMENT_SPEED);
      if (move != null && !move.hasModifier(FRENZY))
         move.addPermanentModifier(new AttributeModifier(FRENZY, 0.35, AttributeModifier.Operation.ADD_MULTIPLIED_BASE));
      setBossBarPhase(getDisplayName(), BossBarColor.BLUE);
      announce(level, "frenzy");
      level.playSound(null, getX(), getY(), getZ(), SoundEvents.WITHER_SPAWN, SoundSource.HOSTILE, 6, 0.6f);
      raiseShield(level);
   }

   private int cooldown(int ticks) { return frenzy ? ticks * 2 / 3 : ticks; }

   // ------------------------------------------------------------------ attacks
   /** Mobzilla's fireballs and lightning give way to the beam, the gravity pull and the meteors. */
   @Override
   protected void rangedAttacks(ServerLevel level, LivingEntity target, double distanceSq) {
      if (breathCooldown > 0) breathCooldown--;
      if (gravityCooldown > 0) gravityCooldown--;
      if (meteorCooldown > 0) meteorCooldown--;
      boolean busy = breathCharge > 0 || gravityCharge > 0 || meteorWarning > 0;
      if (!busy && breathCooldown == 0 && distanceSq > 100 && distanceSq < 64 * 64 && hasLineOfSight(target)) {
         breathCharge = 30;
         breathAim = target.position().add(0, target.getBbHeight() / 2, 0);
         level.playSound(null, getX(), getY(), getZ(), SoundEvents.BEACON_POWER_SELECT, SoundSource.HOSTILE, 6, 0.5f);
      } else if (!busy && gravityCooldown == 0 && distanceSq < 40 * 40) {
         gravityCharge = 30;
         level.playSound(null, getX(), getY(), getZ(), SoundEvents.PORTAL_TRIGGER, SoundSource.HOSTILE, 4, 0.6f);
      } else if (!busy && meteorCooldown == 0 && distanceSq < 80 * 80) {
         markMeteors(level, target);
      }
   }

   private Vec3 mouth() {
      return getEyePosition().add(getLookAngle().scale(7));
   }

   private void tickBreath(ServerLevel level) {
      if (breathCharge <= 0) return;
      LivingEntity target = getTarget();
      if (target != null && target.isAlive()) breathAim = breathAim.lerp(target.position().add(0, target.getBbHeight() / 2, 0), 0.15);
      Vec3 from = mouth();
      level.sendParticles(ParticleTypes.END_ROD, from.x, from.y, from.z, 6, 0.8, 0.8, 0.8, 0.02);
      if (--breathCharge > 0) return;
      Vec3 dir = breathAim.subtract(from).normalize();
      Vec3 to = from.add(dir.scale(64));
      for (double d = 0; d < 64; d += 1.5) {
         Vec3 p = from.add(dir.scale(d));
         level.sendParticles(d % 6 < 1.5 ? ParticleTypes.REVERSE_PORTAL : ParticleTypes.END_ROD, p.x, p.y, p.z, 2, 0.3, 0.3, 0.3, 0.01);
      }
      for (LivingEntity hit : level.getEntitiesOfClass(LivingEntity.class, new AABB(from, to).inflate(2),
            e -> e != this && e.isAlive() && distanceToSegment(e.position().add(0, e.getBbHeight() / 2, 0), from, to) < 2.2)) {
         if (hit.hurtServer(level, damageSources().mobAttack(this), 80)) hit.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 60, 1), this);
      }
      level.playSound(null, from.x, from.y, from.z, SoundEvents.WARDEN_SONIC_BOOM, SoundSource.HOSTILE, 5, 0.7f);
      breathCooldown = cooldown(130);
   }

   private static double distanceToSegment(Vec3 p, Vec3 a, Vec3 b) {
      Vec3 ab = b.subtract(a);
      double t = Math.max(0, Math.min(1, p.subtract(a).dot(ab) / ab.lengthSqr()));
      return p.distanceTo(a.add(ab.scale(t)));
   }

   private void tickGravity(ServerLevel level) {
      if (gravityCharge <= 0) return;
      double r = 40 - gravityCharge;
      for (int i = 0; i < 24; i++) {
         double a = i * Math.PI / 12 + tickCount * 0.1;
         level.sendParticles(ParticleTypes.REVERSE_PORTAL, getX() + Math.cos(a) * r, getY() + 1, getZ() + Math.sin(a) * r, 1, 0, 0.3, 0, 0);
      }
      if (--gravityCharge > 0) return;
      for (Player player : level.getEntitiesOfClass(Player.class, getBoundingBox().inflate(40, 20, 40), p -> !p.isSpectator() && !p.isCreative())) {
         Vec3 pull = position().subtract(player.position()).multiply(1, 0, 1);
         player.push(pull.normalize().scale(Math.min(1.8, pull.length() * 0.08)).add(0, 0.4, 0));
         player.hurtMarked = true;
         player.addEffect(new MobEffectInstance(MobEffects.LEVITATION, 45, 1), this);
      }
      announce(level, "gravity");
      level.playSound(null, getX(), getY(), getZ(), SoundEvents.ENDER_DRAGON_FLAP, SoundSource.HOSTILE, 6, 0.5f);
      gravityCooldown = cooldown(340);
   }

   private void markMeteors(ServerLevel level, LivingEntity target) {
      meteorSpots.clear();
      int count = frenzy ? 9 : 6;
      for (int i = 0; i < count; i++) {
         double x = target.getX() + (random.nextDouble() - 0.5) * 18, z = target.getZ() + (random.nextDouble() - 0.5) * 18;
         if (i == 0) { x = target.getX(); z = target.getZ(); }
         int y = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, (int) Math.floor(x), (int) Math.floor(z));
         meteorSpots.add(new Vec3(x, y < level.getMinY() + 1 ? target.getY() : y, z));
      }
      meteorWarning = 50;
      level.playSound(null, target.getX(), target.getY(), target.getZ(), SoundEvents.FIRECHARGE_USE, SoundSource.HOSTILE, 3, 0.5f);
   }

   private void tickMeteors(ServerLevel level) {
      if (meteorWarning <= 0) return;
      if (meteorWarning % 5 == 0) {
         for (Vec3 spot : meteorSpots) {
            for (int i = 0; i < 12; i++) {
               double a = i * Math.PI / 6;
               level.sendParticles(ParticleTypes.FLAME, spot.x + Math.cos(a) * 2.5, spot.y + 0.2, spot.z + Math.sin(a) * 2.5, 1, 0, 0, 0, 0);
            }
         }
      }
      if (--meteorWarning > 0) return;
      for (Vec3 spot : meteorSpots) level.addFreshEntity(CosmicAsteroid.meteor(this, level, spot));
      meteorSpots.clear();
      meteorCooldown = cooldown(260);
   }

   private void announce(ServerLevel level, String line) {
      Component text = Component.translatable("message.orespawn.space_mobzilla." + line).withStyle(ChatFormatting.LIGHT_PURPLE);
      for (ServerPlayer player : level.getPlayers(p -> p.distanceToSqr(this) < 96 * 96)) player.sendSystemMessage(text);
   }

   // ------------------------------------------------------------------ damage, saving
   @Override
   public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
      if (source.is(DamageTypeTags.IS_FALL) || source.getEntity() == this) return false;
      if (shielded() && !source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
         amount *= 0.2f;
         level.sendParticles(ParticleTypes.REVERSE_PORTAL, getX(), getY() + getBbHeight() / 2, getZ(), 20, getBbWidth() / 2, getBbHeight() / 3, getBbWidth() / 2, 0.1);
      }
      return super.hurtServer(level, source, amount);
   }

   @Override
   protected float damageCap() {
      return 600.0F;
   }

   @Override
   protected void addAdditionalSaveData(ValueOutput out) {
      super.addAdditionalSaveData(out);
      out.putBoolean("SpaceArriving", arriving);
      out.putBoolean("SpaceFrenzy", frenzy);
   }

   @Override
   protected void readAdditionalSaveData(ValueInput in) {
      super.readAdditionalSaveData(in);
      arriving = in.getBooleanOr("SpaceArriving", false);
      frenzy = in.getBooleanOr("SpaceFrenzy", false);
      if (frenzy) setBossBarPhase(getDisplayName(), BossBarColor.BLUE);
   }

   // ------------------------------------------------------------------ the falling star
   /** When the Ender Dragon dies in the End, a star falls a few seconds after its death animation ends. */
   @EventBusSubscriber(modid = "orespawn")
   static final class Events {
      /** Seconds-to-ticks wait: the dragon's death animation lasts 200 ticks. */
      static final int DELAY = 240;
      private static final List<Pending> PENDING = new ArrayList<>();
      private record Pending(ServerLevel level, Vec3 near, int[] ticks) {}

      @SubscribeEvent
      static void onDeath(LivingDeathEvent event) {
         if (event.getEntity().getType() != net.minecraft.world.entity.EntityTypes.ENDER_DRAGON
               || !(event.getEntity().level() instanceof ServerLevel level) || level.dimension() != Level.END) return;
         PENDING.add(new Pending(level, event.getEntity().position(), new int[]{DELAY}));
         Component text = Component.translatable("message.orespawn.space_mobzilla.omen").withStyle(ChatFormatting.LIGHT_PURPLE);
         for (ServerPlayer player : level.players()) player.sendSystemMessage(text);
      }

      @SubscribeEvent
      static void onServerTick(ServerTickEvent.Post event) {
         if (PENDING.isEmpty()) return;
         PENDING.removeIf(p -> {
            if (--p.ticks()[0] > 0) return false;
            fall(p.level(), p.near());
            return true;
         });
      }

      static void fall(ServerLevel level, Vec3 near) {
         double angle = level.getRandom().nextDouble() * Math.PI * 2;
         int x = (int) Math.floor(near.x * 0.5 + Math.cos(angle) * 28), z = (int) Math.floor(near.z * 0.5 + Math.sin(angle) * 28);
         level.getChunk(x >> 4, z >> 4);
         int ground = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x, z);
         if (ground <= level.getMinY() + 1) {
            x = 24; z = 0;
            level.getChunk(x >> 4, z >> 4);
            ground = Math.max(level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x, z), 64);
         }
         var type = Creatures.SPECIES.get("space_mobzilla").type().get();
         if (!(type.create(level, EntitySpawnReason.EVENT) instanceof SpaceMobzilla star)) return;
         star.snapTo(x + 0.5, ground + 70, z + 0.5, level.getRandom().nextFloat() * 360, 0);
         star.arriving = true;
         star.setDeltaMovement(0, -1.2, 0);
         level.addFreshEntity(star);
         Component text = Component.translatable("message.orespawn.space_mobzilla.falling").withStyle(ChatFormatting.LIGHT_PURPLE);
         for (ServerPlayer player : level.players()) {
            player.sendSystemMessage(text);
            RoyalDrama.title(player, Component.translatable("message.orespawn.space_mobzilla.title").withStyle(ChatFormatting.DARK_PURPLE), text);
         }
      }
   }
}
