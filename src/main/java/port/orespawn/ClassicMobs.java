package port.orespawn;

import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.SmoothSwimmingMoveControl;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.navigation.WaterBoundPathNavigation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * Bosses and mini-bosses ported from OreSpawn 1.7.10 (Danger, Chaos, Crystal and Villages dimensions,
 * plus the ocean creatures). Stats, experience, knockback and special attacks follow the classic classes.
 */
final class ClassicMobs {
    private ClassicMobs() {}

    /** Classic per-species data: experience, melee knockback (horizontal, vertical) and sounds. */
    record Spec(int xp, double knockH, double knockV, String living, String hurt, String death, float volume) {}

    static final Map<String, Spec> SPECS = Map.ofEntries(
        Map.entry("hammerhead", new Spec(350, 1.1, 1.7, "hammerhead_living", "alo_hurt", "hammerhead_death", 1.2f)),
        Map.entry("molenoid", new Spec(40, 0.8, 0.2, "molenoid_living", "molenoid_hit", "molenoid_death", 1.1f)),
        Map.entry("nightmare", new Spec(200, 1.15, 0.16, "pitchblack_living", "pitchblack_hit", "pitchblack_dead", 0.75f)),
        Map.entry("sea_monster", new Spec(150, 0.6, 0.2, "seamonster_living", "seamonster_hit", "seamonster_death", 1f)),
        Map.entry("sea_viper", new Spec(120, 0.8, 0.28, "seaviper_living", "seaviper_hit", "seaviper_death", 1f)),
        Map.entry("bomb_omb", new Spec(5, 0, 0, "kyuubi_living", "scorpion_hit", "robot1_death", 1f)),
        Map.entry("robo_pounder", new Spec(100, 0, 0, "robot_living", "robot_hurt", "robot_death", 1f)),
        Map.entry("robo_gunner", new Spec(60, 0, 0, "robot_living", "robot_hurt", "robot_death", 1f)),
        Map.entry("robo_warrior", new Spec(120, 2.0, 0.24, "robot_living", "robot_hurt", "robot_death", 1f)),
        Map.entry("robo_sniper", new Spec(20, 0, 0, "robot_living", "robot_hurt", "robot_death", 0.5f)),
        Map.entry("jeffery", new Spec(275, 2.2, 0.5, "robot_living", "robot_hurt", "robot_death", 1f)),
        Map.entry("ender_reaper", new Spec(5, 0, 0, null, null, null, 1f)),
        Map.entry("ender_knight", new Spec(5, 0, 0, null, null, null, 1f)),
        Map.entry("creeping_horror", new Spec(5, 0, 0, "creepinghorror_living", "creepinghorror_hit", "creepinghorror_dead", 0.65f)),
        Map.entry("terrible_terror", new Spec(10, 0, 0, "terribleterror_living", "terribleterror_hit", "terribleterror_dead", 0.45f)),
        Map.entry("lurking_terror", new Spec(20, 0, 0, "lurkinghorror_living", "lurkinghorror_hit", "lurkinghorror_dead", 0.55f)),
        Map.entry("crystal_urchin", new Spec(20, 0, 0, "kyuubi_living", "glasshit", "glassdead", 1.1f)),
        Map.entry("irukandji", new Spec(50, 0, 0, null, "little_splat", "ratdead", 0.25f)),
        Map.entry("leaf_monster", new Spec(5, 0, 0, null, "leaves_hit", "leaves_death", 0.65f)),
        Map.entry("crab", new Spec(150, 1.15, 0.96, null, "leaves_hit", null, 0.75f)));

    /** Classic sound names copied from the 1.7.10 jar; registered as orespawn:entity.classic.<name>. */
    static final String[] SOUNDS = {"hover", "hammerhead_living", "hammerhead_death", "molenoid_living", "molenoid_hit", "molenoid_death",
        "pitchblack_living", "pitchblack_hit", "pitchblack_dead", "seamonster_living", "seamonster_hit", "seamonster_death",
        "seaviper_living", "seaviper_hit", "seaviper_death", "kyuubi_living", "robot1_death", "robot_living", "robot_hurt",
        "robot_death", "creepinghorror_living", "creepinghorror_hit", "creepinghorror_dead", "terribleterror_living",
        "terribleterror_hit", "terribleterror_dead", "lurkinghorror_living", "lurkinghorror_hit", "lurkinghorror_dead",
        "glasshit", "glassdead", "ratdead", "leaves_hit", "leaves_death", "alo_hurt", "scorpion_hit", "little_splat", "chainsawshort", "cricket", "cliffracer", "peacocklive", "peacockhit", "peacockdead", "frog", "ratlive", "rathit", "rubybird", "beebuzz", "dragonfly_hurt", "ghost_sound", "chain_rattles", "mothrawings", "roar", "leon_living", "leon_hit", "leon_death", "b_dark", "b_death_boyfriend", "b_death_single", "b_fight", "b_happy", "b_hurt", "b_ow", "b_rain", "b_taunt", "b_thunder", "b_water", "b_woohoo", "o_dark", "o_death_girlfriend", "o_death_single", "o_fight", "o_happy", "o_hurt", "o_ow", "o_rain", "o_taunt", "o_thunder", "o_water", "o_woohoo", "robotspider", "robotspidermount", "caterkiller_living", "caterkiller_hit", "caterkiller_death", "triffid_living", "triffid_hit", "triffid_dead", "dragonfly_living", "dragonfly_death", "mosquito", "vortexlive", "hercules_death", "wtf_hurt", "crunch", "clatter", "bb_happy", "chainsaw"};

    static boolean water(String id) { return id.equals("sea_monster") || id.equals("sea_viper") || id.equals("irukandji"); }
    static boolean fireImmune(String id) {
        return switch (id) { case "bomb_omb", "robo_pounder", "robo_gunner", "robo_warrior", "robo_sniper", "jeffery", "crystal_urchin", "rotator", "stinky", "dragon", "girlfriend", "boyfriend", "spider_robot", "ant_robot" -> true; default -> false; };
    }
    /** Classic armour (MobStats.defense) for the new species. */
    static int armor(String id) {
        return switch (id) {
            case "hammerhead" -> 20; case "molenoid" -> 12; case "nightmare" -> 12; case "sea_monster" -> 8; case "sea_viper" -> 12;
            case "bomb_omb" -> 2; case "robo_pounder" -> 18; case "robo_gunner" -> 14; case "robo_warrior" -> 18; case "robo_sniper" -> 6;
            case "jeffery" -> 18; case "ender_reaper" -> 8; case "ender_knight" -> 6; case "creeping_horror" -> 2; case "terrible_terror" -> 3;
            case "lurking_terror" -> 5; case "crystal_urchin" -> 4; case "irukandji" -> 0; case "leaf_monster" -> 1; case "crab" -> 18;
            default -> -1;
        };
    }

    private static final DeferredRegister<SoundEvent> SOUND_REGISTER = DeferredRegister.create(Registries.SOUND_EVENT, "orespawn");
    static void register(IEventBus bus) {
        for (String name : SOUNDS) SOUND_REGISTER.register("entity.classic." + name,
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("orespawn", "entity.classic." + name)));
        SOUND_REGISTER.register(bus);
    }
    static SoundEvent sound(String name) {
        return name == null ? null : BuiltInRegistries.SOUND_EVENT.getValue(Identifier.fromNamespaceAndPath("orespawn", "entity.classic." + name));
    }

    static boolean canSpawnInWater(EntityType<Creatures.Creature> type, ServerLevelAccessor level, EntitySpawnReason reason, BlockPos pos, RandomSource random) {
        return (reason == EntitySpawnReason.SPAWNER || level.getDifficulty() != Difficulty.PEACEFUL) && level.getFluidState(pos).is(FluidTags.WATER);
    }

    static final class ClassicMob extends Creatures.Creature {
        private final Spec spec;
        private int attackCooldown, specialCooldown = 40, teleportDelay, shieldTicks;

        ClassicMob(EntityType<? extends PathfinderMob> type, Level level) {
            super(type, level);
            spec = SPECS.get(BuiltInRegistries.ENTITY_TYPE.getKey(type).getPath());
            xpReward = spec == null ? 5 : spec.xp();
            if (water(id())) moveControl = new SmoothSwimmingMoveControl<>(this, 85, 10, 0.05f, 0.1f, true);
        }
        private String id() { return BuiltInRegistries.ENTITY_TYPE.getKey(getType()).getPath(); }

        @Override public boolean canBreatheUnderwater() { return water(id()) || id().startsWith("robo") || id().equals("jeffery") || id().equals("bomb_omb"); }
        @Override protected PathNavigation createNavigation(Level level) {
            return water(id()) ? new WaterBoundPathNavigation(this, level) : super.createNavigation(level);
        }
        @Override protected void registerGoals() {
            if (!water(id())) { super.registerGoals(); return; }
            goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.2, true));
            goalSelector.addGoal(3, new RandomSwimmingGoal(this, 1, 20));
            targetSelector.addGoal(1, new HurtByTargetGoal(this));
            targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
        }

        /** Natural Crystal crabs are small (getCanSpawnHere sets scale 0.35); eggs and spawners keep 1.0. */
        @Override public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, EntitySpawnReason reason, SpawnGroupData data) {
            var result = super.finalizeSpawn(level, difficulty, reason, data);
            float scale = switch (id()) {
                case "crab" -> reason == EntitySpawnReason.NATURAL || reason == EntitySpawnReason.CHUNK_GENERATION ? 0.35f : 1f;
                case "nightmare" -> reason == EntitySpawnReason.SPAWNER ? 1f : 4f;
                default -> 1f;
            };
            if (scale != 1f) applyScale(scale);
            return result;
        }
        /** Classic PitchBlack/Crab: health, attack, armour and speed grow with the scale. */
        private void applyScale(float scale) {
            var size = getAttribute(Attributes.SCALE);
            if (size != null) size.setBaseValue(scale);
            MobConfig.apply(this, true);
            if (id().equals("nightmare")) setBase(Attributes.FLYING_SPEED, 0.2 + 0.1 * scale);
            else setBase(Attributes.MOVEMENT_SPEED, 0.55 * scale);
        }
        private void setBase(net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute> attribute, double value) {
            var instance = getAttribute(attribute);
            if (instance != null) instance.setBaseValue(value);
        }

        @Override protected SoundEvent getAmbientSound() {
            if (id().startsWith("ender_")) return isAggressive() ? SoundEvents.ENDERMAN_SCREAM : SoundEvents.ENDERMAN_AMBIENT;
            var s = spec == null ? null : sound(spec.living());
            return s;
        }
        @Override protected SoundEvent getHurtSound(DamageSource source) {
            if (id().startsWith("ender_")) return SoundEvents.ENDERMAN_HURT;
            var s = spec == null ? null : sound(spec.hurt());
            return s == null ? super.getHurtSound(source) : s;
        }
        @Override protected SoundEvent getDeathSound() {
            if (id().startsWith("ender_")) return SoundEvents.ENDERMAN_DEATH;
            var s = spec == null ? null : sound(spec.death());
            return s == null ? super.getDeathSound() : s;
        }
        @Override protected float getSoundVolume() { return spec == null ? 1 : spec.volume(); }

        @Override public boolean doHurtTarget(ServerLevel level, Entity target) {
            if (!super.doHurtTarget(level, target)) return false;
            if (!(target instanceof LivingEntity victim)) return true;
            float scale = getScale();
            if (spec != null && spec.knockH() > 0) {
                var away = victim.position().subtract(position()).multiply(1, 0, 1).normalize();
                victim.push(away.x * spec.knockH() * scale, spec.knockV() * scale, away.z * spec.knockH() * scale);
                victim.hurtMarked = true;
            }
            switch (id()) {
                case "sea_viper" -> { if (random.nextInt(2) == 0) victim.addEffect(new MobEffectInstance(MobEffects.POISON, 240), this); }
                case "crystal_urchin" -> victim.igniteForSeconds(5);
                default -> {}
            }
            return true;
        }

        /** Crab.dropFewItems: (4 + rand 8) x scale raw crab meat, at least one. */
        @Override protected void dropCustomDeathLoot(ServerLevel level, DamageSource source, boolean recent) {
            super.dropCustomDeathLoot(level, source, recent);
            if (id().equals("crab")) {
                int count = Math.max(1, (int) ((4 + random.nextInt(8)) * getScale()));
                spawnAtLocation(level, new ItemStack(BuiltInRegistries.ITEM.getValue(Identifier.fromNamespaceAndPath("orespawn", "raw_crab_meat")), count));
            }
        }

        @Override public boolean hurtServer(ServerLevel level, DamageSource source, float damage) {
            if (id().startsWith("ender_")) {
                if (source.getDirectEntity() instanceof net.minecraft.world.entity.projectile.Projectile) {
                    for (int i = 0; i < 64; i++) if (teleportRandomly()) return false;
                    return false;
                }
                boolean hurt = super.hurtServer(level, source, damage);
                if (hurt && random.nextInt(10) != 0) teleportRandomly();
                return hurt;
            }
            if (id().equals("robo_warrior") && !source.is(net.minecraft.world.damagesource.DamageTypes.GENERIC_KILL)) {
                // Robot4.attackEntityFrom: after a hit the shield stays up for 65 ticks and blocks everything.
                if (shieldTicks > 0) return false;
                boolean hurt = super.hurtServer(level, source, damage);
                if (hurt) { shieldTicks = 65; setAggressive(true); }
                return hurt;
            }
            return super.hurtServer(level, source, damage);
        }

        @Override public void aiStep() {
            if (shieldTicks > 0) shieldTicks--;
            super.aiStep();
            if (!(level() instanceof ServerLevel server) || !isAlive()) return;
            if (attackCooldown > 0) attackCooldown--;
            if (specialCooldown > 0) specialCooldown--;
            var target = getTarget();
            switch (id()) {
                case "sea_monster", "sea_viper", "irukandji" -> waterLife(server);
                case "crab" -> { if (random.nextInt(120) == 0 && getHealth() < getMaxHealth()) heal(4 * getScale()); }
                case "bomb_omb" -> bomber(server, target);
                case "robo_gunner" -> laser(server, target, 16, 30, 3.0);
                case "robo_warrior" -> laser(server, target, 16, 50, 3.0);
                case "robo_sniper" -> laser(server, target, 32, 40, 1.5);
                case "jeffery" -> laser(server, target, 24, 25, 8.0);
                case "molenoid" -> {
                    dig(server, target);
                    // Out of biting range it heaves up piles of Molenoid dirt around its prey (1 to 4 at a time).
                    double reach = 6 + (target == null ? 0 : target.getBbWidth() / 2);
                    if (target != null && distanceToSqr(target) < reach * reach && distanceToSqr(target) >= 16 && random.nextInt(4) == 0
                            && server.getGameRules().get(net.minecraft.world.level.gamerules.GameRules.MOB_GRIEFING))
                        ClassicBlocks.moleDirtAround(server, target, random);
                }
                case "ender_reaper", "ender_knight" -> ender(server, target);
                default -> {}
            }
        }

        /** SeaMonster/SeaViper/Irukandji: dry out on land, slowly regenerate in water. */
        private void waterLife(ServerLevel server) {
            boolean wet = isInWater();
            int dry = switch (id()) { case "sea_monster" -> 40; case "sea_viper" -> 150; default -> 25; };
            int heal = id().equals("sea_monster") ? 120 : 100;
            if (!wet && random.nextInt(dry) == 0) hurtServer(server, damageSources().dryOut(), 1);
            if (wet && random.nextInt(heal) == 0 && getHealth() < getMaxHealth()) heal(1);
        }

        /** Robot1 ("Bomb-Omb"): walks up to its target and explodes (power 2.5, follows mobGriefing). */
        private void bomber(ServerLevel server, LivingEntity target) {
            if (target == null || !target.isAlive()) return;
            if (random.nextInt(3) == 0) server.sendParticles(ParticleTypes.SMOKE, getX(), getY() + 1, getZ(), 1, 0, 0, 0, 0);
            if (distanceToSqr(target) < 6 && random.nextInt(18) == 0) {
                server.explode(this, getX(), getY(), getZ(), 2.5f, Level.ExplosionInteraction.MOB);
                discard();
            }
        }

        /** Robo-Gunner/Warrior/Sniper and Jeffery fire Robot Laser Charges (16 damage and 1 s of fire on hit). */
        private void laser(ServerLevel server, LivingEntity target, double range, int cooldown, double muzzle) {
            if (target == null || !target.isAlive() || attackCooldown > 0 || distanceToSqr(target) > range * range || !hasLineOfSight(target)) return;
            if (distanceToSqr(target) < 9 && !id().equals("robo_sniper")) return; // close range is handled by melee
            var from = position().add(0, muzzle * getScale(), 0);
            var shot = new LaserBall(this, server);
            shot.setPos(from.add(target.getEyePosition().subtract(from).normalize().scale(1.5)));
            var dir = target.getEyePosition().subtract(shot.position());
            shot.shoot(dir.x, dir.y, dir.z, 1.4f, 5f);
            server.addFreshEntity(shot);
            playSound(SoundEvents.FIREWORK_ROCKET_LAUNCH, 3, 1);
            attackCooldown = cooldown + random.nextInt(cooldown / 2 + 1);
            setAggressive(true);
        }

        /** Molenoid digs through soft terrain towards its prey (classic setBlock to air around the target path). */
        private void dig(ServerLevel server, LivingEntity target) {
            if (target == null || specialCooldown > 0 || !server.getGameRules().get(net.minecraft.world.level.gamerules.GameRules.MOB_GRIEFING)) return;
            if (!horizontalCollision && distanceToSqr(target) > 4) return;
            specialCooldown = 10;
            var look = Vec3.directionFromRotation(0, getYRot());
            int cx = (int) Math.floor(getX() + look.x * 2.5), cz = (int) Math.floor(getZ() + look.z * 2.5);
            for (int dx = -1; dx <= 1; dx++) for (int dz = -1; dz <= 1; dz++) for (int dy = 0; dy <= 2; dy++) {
                var pos = new BlockPos(cx + dx, (int) Math.floor(getY()) + dy, cz + dz);
                var state = server.getBlockState(pos);
                float hardness = state.getDestroySpeed(server, pos);
                if (!state.isAir() && hardness >= 0 && hardness < 3 && state.getFluidState().isEmpty()) server.destroyBlock(pos, false, this);
            }
        }

        /** Ender Reaper/Knight: enderman-style teleports to close in and to dodge water. */
        private void ender(ServerLevel server, LivingEntity target) {
            setAggressive(target != null);
            if (isInWaterOrRain() && random.nextInt(20) == 0) { hurtServer(server, damageSources().drown(), 1); teleportRandomly(); }
            if (target == null) return;
            if (distanceToSqr(target) > 256 && teleportDelay++ >= 30 && teleportTowards(target)) teleportDelay = 0;
        }
        private boolean teleportRandomly() {
            double x = getX() + (random.nextDouble() - 0.5) * 64, y = getY() + (random.nextInt(64) - 32), z = getZ() + (random.nextDouble() - 0.5) * 64;
            return teleport(x, y, z);
        }
        private boolean teleportTowards(Entity target) {
            var dir = new Vec3(getX() - target.getX(), getY(0.5) - target.getEyeY(), getZ() - target.getZ()).normalize();
            return teleport(getX() + (random.nextDouble() - 0.5) * 8 - dir.x * 16, getY() + (random.nextInt(16) - 8) - dir.y * 16,
                getZ() + (random.nextDouble() - 0.5) * 8 - dir.z * 16);
        }
        private boolean teleport(double x, double y, double z) {
            var from = position();
            boolean moved = randomTeleport(x, y, z, true);
            if (moved) {
                level().gameEvent(GameEvent.TELEPORT, from, GameEvent.Context.of(this));
                playSound(SoundEvents.ENDERMAN_TELEPORT, 1, 1);
            }
            return moved;
        }
    }

    /** The classic LaserBall: 16 damage, sets the victim on fire for a second, harmless to blocks. */
    static final class LaserBall extends ThrowableItemProjectile {
        LaserBall(EntityType<? extends LaserBall> type, Level level) { super(type, level); }
        LaserBall(LivingEntity owner, Level level) {
            super((EntityType) Creatures.LASER_BALL.get(), owner, level, new ItemStack(ClassicItems.LASER_BALL.get()));
        }
        @Override protected Item getDefaultItem() { return ClassicItems.LASER_BALL.get(); }
        @Override protected double getDefaultGravity() { return 0; }
        @Override public void tick() {
            super.tick();
            if (tickCount > 100 && !level().isClientSide()) discard();
            if (level().isClientSide()) level().addParticle(ParticleTypes.SMOKE, getX(), getY(), getZ(), 0, 0, 0);
        }
        @Override protected void onHitEntity(EntityHitResult hit) {
            super.onHitEntity(hit);
            if (level() instanceof ServerLevel server && hit.getEntity() != getOwner()) {
                hit.getEntity().hurtServer(server, damageSources().thrown(this, getOwner()), 16);
                if (!hit.getEntity().fireImmune()) hit.getEntity().igniteForSeconds(1);
            }
        }
        @Override protected void onHit(HitResult hit) {
            super.onHit(hit);
            if (!level().isClientSide()) {
                playSound(SoundEvents.GENERIC_EXPLODE.value(), 0.5f, 1 + (random.nextFloat() - random.nextFloat()) * 0.5f);
                if (level() instanceof ServerLevel server) server.sendParticles(ParticleTypes.SMOKE, getX(), getY(), getZ(), 10, 0.2, 0.2, 0.2, 0.02);
                discard();
            }
        }
    }
}
