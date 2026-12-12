package port.orespawn;

import java.util.EnumSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.RangedAttackGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.monster.RangedAttackMob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.entity.projectile.arrow.Arrow;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.neoforged.neoforge.registries.DeferredItem;

/**
 * Girlfriend and Boyfriend of OreSpawn 1.7.10: tameable people who follow their owner, fight monsters with whatever
 * they are given, throw shoes (or game controllers) at what they target, wear armour, dance at night on precious
 * blocks and talk (or keep quiet). Kissing a frog (sneak with an empty hand) turns it into a princess or a prince.
 * The Valentine's day mode and the elevator ride of the classic are not ported.
 */
final class ClassicPartners {
    private ClassicPartners() {}

    /** ItemShoes: thrown by hand like a snowball; the girls throw the first four, the boys the game controller. */
    static final DeferredItem<Item> RED_HEELS = OreSpawn.ITEMS.registerItem("red_heels", ShoeItem::new);
    static final DeferredItem<Item> BLACK_HEELS = OreSpawn.ITEMS.registerItem("black_heels", ShoeItem::new);
    static final DeferredItem<Item> SLIPPERS = OreSpawn.ITEMS.registerItem("slippers", ShoeItem::new);
    static final DeferredItem<Item> BOOTS = OreSpawn.ITEMS.registerItem("boots", ShoeItem::new);
    static final DeferredItem<Item> GAME_CONTROLLER = OreSpawn.ITEMS.registerItem("game_controller", ShoeItem::new);

    static void register() {}

    static boolean handles(String id) { return id.equals("girlfriend") || id.equals("boyfriend"); }
    static EntityType.EntityFactory<Creatures.Creature> factory(String id) {
        return id.equals("girlfriend") ? Girlfriend::new : Boyfriend::new;
    }

    static boolean item(ItemStack stack, String id) {
        var key = BuiltInRegistries.ITEM.getKey(stack.getItem());
        return key.getNamespace().equals("orespawn") && key.getPath().equals(id);
    }
    /** MyEntityAIDance.is_dance_block: gold, diamond, emerald, ruby, amethyst, titanium and uranium blocks. */
    static boolean danceBlock(BlockState state) {
        if (state.is(Blocks.GOLD_BLOCK) || state.is(Blocks.DIAMOND_BLOCK) || state.is(Blocks.EMERALD_BLOCK)) return true;
        var key = BuiltInRegistries.BLOCK.getKey(state.getBlock());
        return key.getNamespace().equals("orespawn") && switch (key.getPath()) {
            case "ruby_block", "amethyst_block", "titanium_block", "uranium_block" -> true;
            default -> false;
        };
    }

    /** Frog.interact: a sneaking player with an empty hand kisses the frog, which bursts into a princess or a prince. */
    static InteractionResult kiss(Creatures.Creature frog, Player player, InteractionHand hand) {
        if (!player.isShiftKeyDown() || !player.getItemInHand(hand).isEmpty()) return InteractionResult.PASS;
        var level = frog.level();
        level.playSound(null, frog.getX(), frog.getY(), frog.getZ(), SoundEvents.GENERIC_EXPLODE.value(), SoundSource.NEUTRAL, 1, level.getRandom().nextFloat() * 0.2f + 0.9f);
        if (level instanceof ServerLevel server) {
            String id = server.getRandom().nextInt(2) == 0 ? "boyfriend" : "girlfriend";
            if (Creatures.SPECIES.get(id).type().get().create(server, EntitySpawnReason.CONVERSION) instanceof Partner royal) {
                royal.snapTo(frog.getX(), frog.getY() + 0.01, frog.getZ(), frog.getYRot(), 0);
                royal.setRoyal(1 + server.getRandom().nextInt(2));
                server.addFreshEntity(royal);
            }
            server.sendParticles(ParticleTypes.SMOKE, frog.getX(), frog.getY() + 0.5, frog.getZ(), 16, 0.5, 0.5, 0.5, 0);
            server.sendParticles(ParticleTypes.EXPLOSION, frog.getX(), frog.getY() + 0.5, frog.getZ(), 8, 0.5, 0.5, 0.5, 0);
            frog.discard();
        }
        return InteractionResult.SUCCESS;
    }

    abstract static class Partner extends Companion implements RangedAttackMob {
        private static final EntityDataAccessor<Integer> SKIN = SynchedEntityData.defineId(Partner.class, EntityDataSerializers.INT);
        private static final EntityDataAccessor<Integer> WET_SKIN = SynchedEntityData.defineId(Partner.class, EntityDataSerializers.INT);
        private static final EntityDataAccessor<Integer> ROYAL = SynchedEntityData.defineId(Partner.class, EntityDataSerializers.INT);
        /** Bit 1 wet, bit 2 muted, bit 4 squatting while dancing. */
        private static final EntityDataAccessor<Integer> FLAGS = SynchedEntityData.defineId(Partner.class, EntityDataSerializers.INT);
        int voice, wetCount, autoHeal = 200, fightSound, tauntSound, attackCooldown;
        boolean hadTarget;
        /** Came from an egg, a cage, a spawner or a command rather than natural spawning; such a partner stays. */
        boolean placed;
        Dance dance;

        Partner(EntityType<? extends PathfinderMob> type, Level level) {
            super(type, level);
            voice = random.nextInt(10);
            entityData.set(SKIN, random.nextInt(skins()));
            entityData.set(WET_SKIN, random.nextInt(wetSkins()));
        }

        abstract int skins();
        abstract int wetSkins();
        /** Sound prefix: o_ for the girls, b_ for the boys. */
        abstract String prefix();
        abstract boolean tames(ItemStack stack);
        abstract boolean recolors(ItemStack stack);
        abstract Item shoe();
        abstract String deathSound();

        @Override protected void defineSynchedData(SynchedEntityData.Builder builder) {
            super.defineSynchedData(builder);
            builder.define(SKIN, 0);
            builder.define(WET_SKIN, 0);
            builder.define(ROYAL, 0);
            builder.define(FLAGS, 0);
        }
        private boolean flag(int bit) { return (entityData.get(FLAGS) & bit) != 0; }
        private void flag(int bit, boolean on) {
            int f = entityData.get(FLAGS);
            entityData.set(FLAGS, on ? f | bit : f & ~bit);
        }
        boolean wet() { return flag(1); }
        boolean muted() { return flag(2); }
        boolean danceSquat() { return flag(4); }
        void setRoyal(int royal) { entityData.set(ROYAL, royal); }
        /** Index in the renderer's list: the dry skins, then the wet ones, then the two frog royals. */
        int textureIndex() {
            int royal = entityData.get(ROYAL);
            if (royal > 0 && !wet()) return skins() + wetSkins() + royal - 1;
            return wet() ? skins() + entityData.get(WET_SKIN) : entityData.get(SKIN);
        }

        /*
         * Only a partner with an owner, a name tag, or one placed by a player (egg, cage, command) is kept for good. Wild ones count toward the creature cap and
         * vanish far from players like other wild mobs; until now every one was persistent, so the cap ignored
         * them and they piled up by the hundred (15% of the server tick in a spark profile). Old saves carry the
         * vanilla persistence flag, so this decides from the owner instead of that flag.
         */
        @Override public boolean isPersistenceRequired() { return owner != null || placed || hasCustomName(); }
        @Override public net.minecraft.world.entity.SpawnGroupData finalizeSpawn(net.minecraft.world.level.ServerLevelAccessor level,
                net.minecraft.world.DifficultyInstance difficulty, net.minecraft.world.entity.EntitySpawnReason reason,
                net.minecraft.world.entity.SpawnGroupData data) {
            if (reason != net.minecraft.world.entity.EntitySpawnReason.NATURAL && reason != net.minecraft.world.entity.EntitySpawnReason.CHUNK_GENERATION) placed = true;
            return super.finalizeSpawn(level, difficulty, reason, data);
        }
        @Override public boolean removeWhenFarAway(double distance) { return !isPersistenceRequired(); }
        @Override public boolean canBreatheUnderwater() { return true; }
        @Override protected float getSoundVolume() { return 0.3f; }
        @Override public float getVoicePitch() { return (voice - 5) * 0.02f + 1; }

        SoundEvent say(String what) { return ClassicMobs.sound(prefix() + what); }
        void voice(String what, float volume) {
            var sound = say(what);
            if (!muted() && sound != null) playSound(sound, volume, getVoicePitch());
        }

        /** Classic BoyfriendBroMode (config): the boyfriend talks half as much, says "bro" when happy and dies silently. */
        boolean bro() { return prefix().equals("b_") && MobConfig.broMode(); }
        @Override protected SoundEvent getAmbientSound() {
            if (bro() && random.nextBoolean()) return null;
            if (isResting() || muted() || dance != null && dance.dancing || random.nextInt(11) != 1 || getTarget() != null) return null;
            if (isInWater()) return say("water");
            if (random.nextInt(4) != 0) {
                if (getY() < 60) return null;
                if (level().isThundering()) return say("thunder");
                if (level().isRaining()) return say("rain");
                if (!level().isBrightOutside() && level().canSeeSky(blockPosition())) return random.nextInt(3) == 0 ? say("dark") : null;
            }
            if (owner == null) return null;
            if (getHealth() < getMaxHealth()) return say("hurt");
            return bro() ? ClassicMobs.sound("bb_happy") : say("happy");
        }
        @Override protected SoundEvent getHurtSound(DamageSource source) { return muted() || bro() && random.nextBoolean() ? null : say("ow"); }
        @Override protected SoundEvent getDeathSound() { return bro() ? null : say(owner != null ? deathSound() : "death_single"); }

        @Override protected void registerGoals() {
            super.registerGoals();
            dance = new Dance();
            goalSelector.addGoal(3, dance);
            goalSelector.addGoal(4, new RangedAttackGoal(this, 1.25, 20, 10));
            targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Creeper.class, true));
            targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Mob.class, 10, true, false,
                (e, level) -> (e instanceof Enemy || e.getType().getCategory() == MobCategory.MONSTER) && !(e instanceof Partner) && distanceToSqr(e) < 225));
            // MyEntityAIJealousy: a tamed partner goes for wild ones of the same kind that come close.
            targetSelector.addGoal(4, new NearestAttackableTargetGoal<>(this, Partner.class, 5, true, false, (e, level) -> jealousOf(e, 6)));
            targetSelector.addGoal(5, new NearestAttackableTargetGoal<>(this, Partner.class, 15, true, false, (e, level) -> jealousOf(e, 3)));
        }
        private boolean jealousOf(LivingEntity e, double reach) {
            return owner != null && !isResting() && e.getType() == getType() && e instanceof Partner p && p.owner == null && distanceToSqr(e) < reach * reach;
        }

        @Override public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            if (source.is(DamageTypes.CACTUS)) return false;
            if (source.is(DamageTypes.GENERIC_KILL) || source.is(DamageTypes.FELL_OUT_OF_WORLD)) return super.hurtServer(level, source, amount);
            // On Valentine's Day a girlfriend hit with the rose sword drops "Love" (1 in 4: 10 to 19 of them).
            var today = java.time.LocalDate.now();
            if (today.getMonthValue() == 2 && today.getDayOfMonth() == 14 && source.getEntity() instanceof Player hitter
                    && hitter.getMainHandItem().is(ClassicFood.item("rose_sword"))
                    && net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(getType()).getPath().equals("girlfriend")) {
                int n = getRandom().nextInt(4) == 1 ? 10 + getRandom().nextInt(10) : 1;
                for (int i = 0; i < n; i++) spawnAtLocation(level, new net.minecraft.world.item.ItemStack(ClassicFood.item("heart")));
            }
            return super.hurtServer(level, source, Math.min(amount, 10));
        }

        @Override public void aiStep() {
            super.aiStep();
            if (level().isClientSide()) return;
            if (isInWaterOrRain()) wetCount = 500;
            else if (wetCount > 0) wetCount--;
            if (wet() != wetCount > 0) flag(1, wetCount > 0);
            if (--autoHeal <= 0) {
                if (getHealth() < getMaxHealth()) heal(1);
                autoHeal = 100;
            }
        }

        /** updateAITasks: hit with the held item when close (Big Bertha reaches 10 blocks), taunt and close in otherwise. */
        @Override protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            if (random.nextInt(100) == 1) setLastHurtByMob(null);
            if (random.nextInt(200) == 1) setTarget(null);
            var held = getMainHandItem();
            if (held.isEmpty() || isResting()) return;
            var victim = getTarget();
            if (victim != null && victim.isAlive()) {
                double d = distanceTo(victim);
                if (d < 4 || item(held, "big_bertha") && d < 10) {
                    if (--attackCooldown <= 0) {
                        attackCooldown = 25;
                        swing(InteractionHand.MAIN_HAND);
                        doHurtTarget(level, victim);
                        if (--fightSound <= 0) { voice("fight", 0.5f); fightSound = 3; }
                        hadTarget = true;
                    }
                } else if (d < 7 && !item(held, "ultimate_bow")) {
                    if (--tauntSound <= 0) { voice("taunt", 0.5f); tauntSound = 300; }
                    getNavigation().moveTo(victim, 1.25);
                }
            } else {
                fightSound = 0;
                attackCooldown = 0;
                if (hadTarget) { hadTarget = false; voice("woohoo", 0.4f); }
            }
        }

        /** attackEntityWithRangedAttack: arrows from an Ultimate Bow, otherwise a shoe. */
        @Override public void performRangedAttack(LivingEntity target, float power) {
            if (swinging || !(level() instanceof ServerLevel server)) return;
            var held = getMainHandItem();
            double dx = target.getX() - getX(), dz = target.getZ() - getZ();
            double lift = Math.sqrt(dx * dx + dz * dz) * 0.2;
            if (item(held, "ultimate_bow")) {
                var arrow = new Arrow(server, this, new ItemStack(Items.ARROW), held.copy());
                arrow.setBaseDamage(10);
                if (random.nextInt(4) == 1) arrow.setCritArrow(true);
                arrow.pickup = AbstractArrow.Pickup.DISALLOWED;
                arrow.shoot(dx, target.getY(0.33) - arrow.getY() + lift, dz, 2.0f, 4);
                held.hurtAndBreak(1, this, EquipmentSlot.MAINHAND);
                playSound(SoundEvents.ARROW_SHOOT, 1, 1 / (random.nextFloat() * 0.4f + 1.2f) + 0.5f);
                server.addFreshEntity(arrow);
            } else {
                var shot = new ShoeShot(this, server, new ItemStack(shoe()));
                shot.shoot(dx, target.getEyeY() - 1.1 - shot.getY() + lift, dz, 1.8f, 4);
                playSound(SoundEvents.ARROW_SHOOT, 0.75f, 1 / (random.nextFloat() * 0.4f + 0.8f));
                server.addFreshEntity(shot);
            }
            swing(InteractionHand.MAIN_HAND);
        }

        private void happy(boolean yes) {
            if (level() instanceof ServerLevel server)
                server.sendParticles(yes ? ParticleTypes.HEART : ParticleTypes.SMOKE, getX(), getEyeY(), getZ(), 7, 0.25, 0.15, 0.25, 0.02);
        }

        @Override protected InteractionResult mobInteract(Player player, InteractionHand hand) {
            var stack = player.getItemInHand(hand);
            boolean mine = player.getUUID().equals(owner);
            if (distanceToSqr(player) >= 16) return InteractionResult.PASS;
            if (tames(stack)) {
                if (!level().isClientSide()) {
                    if (owner == null) {
                        boolean ok = random.nextInt(3) == 0;
                        if (ok) { owner = player.getUUID(); setTarget(null); heal(getMaxHealth()); }
                        happy(ok);
                    } else if (mine) { heal(getMaxHealth()); happy(true); }
                    stack.consume(1, player);
                }
                return InteractionResult.SUCCESS;
            }
            if (owner == null) return InteractionResult.PASS;
            if (stack.is(Items.DIAMOND_BLOCK)) {
                // Anyone can win a partner over with a block of diamond.
                if (!level().isClientSide()) {
                    owner = player.getUUID();
                    setResting(false);
                    happy(true);
                    stack.consume(1, player);
                }
                return InteractionResult.SUCCESS;
            }
            if (!mine) return stack.is(Items.NAME_TAG) ? InteractionResult.SUCCESS : InteractionResult.PASS;
            if (stack.is(Items.NAME_TAG)) return InteractionResult.PASS;
            if (stack.is(Items.DEAD_BUSH)) {
                if (!level().isClientSide()) { owner = null; setResting(false); happy(false); stack.consume(1, player); }
                return InteractionResult.SUCCESS;
            }
            if (item(stack, "ruby") || item(stack, "amethyst")) {
                if (!level().isClientSide()) { flag(2, item(stack, "ruby")); happy(true); stack.consume(1, player); }
                return InteractionResult.SUCCESS;
            }
            if (recolors(stack)) {
                if (!level().isClientSide()) {
                    if (wetCount > 0 || isInWaterOrRain()) entityData.set(WET_SKIN, (entityData.get(WET_SKIN) + 1) % wetSkins());
                    else { entityData.set(SKIN, (entityData.get(SKIN) + 1) % skins()); entityData.set(ROYAL, 0); }
                    happy(true);
                    stack.consume(1, player);
                }
                return InteractionResult.SUCCESS;
            }
            if (!stack.isEmpty()) {
                if (level().isClientSide()) return InteractionResult.SUCCESS;
                var food = stack.get(DataComponents.FOOD);
                if (food != null) {
                    if (getHealth() < getMaxHealth()) heal(food.nutrition() * 5);
                    happy(true);
                    stack.consume(1, player);
                    return InteractionResult.SUCCESS;
                }
                // Anything else goes into her or his hand (a diamond sits them down); armour goes on when the hand was empty.
                happy(true);
                var old = getMainHandItem();
                setItemSlot(EquipmentSlot.MAINHAND, stack.copy());
                setResting(stack.is(Items.DIAMOND));
                player.setItemInHand(hand, old);
                var slot = getEquipmentSlotForItem(stack);
                if (old.isEmpty() && slot.getType() == EquipmentSlot.Type.HUMANOID_ARMOR) {
                    var worn = getItemBySlot(slot);
                    setItemSlot(slot, getMainHandItem());
                    setItemSlot(EquipmentSlot.MAINHAND, worn);
                }
                return InteractionResult.SUCCESS;
            }
            if (level().isClientSide()) return InteractionResult.SUCCESS;
            // Empty hand: take back what they hold or wear, or ask how they are.
            for (var slot : new EquipmentSlot[]{EquipmentSlot.MAINHAND, EquipmentSlot.FEET, EquipmentSlot.LEGS, EquipmentSlot.CHEST, EquipmentSlot.HEAD}) {
                var item = getItemBySlot(slot);
                if (item.isEmpty()) continue;
                player.setItemInHand(hand, item);
                setItemSlot(slot, ItemStack.EMPTY);
                setResting(false);
                happy(false);
                return InteractionResult.SUCCESS;
            }
            setResting(false);
            happy(true);
            player.sendSystemMessage(Component.literal(String.format("I have %d health. Thank you for asking! xoxo", (int)getHealth())));
            return InteractionResult.SUCCESS;
        }

        /** Tamed partners drop what they hold and wear (the poppies come from Companion). */
        @Override protected void dropCustomDeathLoot(ServerLevel server, DamageSource cause, boolean recent) {
            if (owner != null) for (var slot : EquipmentSlot.values()) {
                var item = getItemBySlot(slot);
                if (!item.isEmpty()) { spawnAtLocation(server, item.copy()); setItemSlot(slot, ItemStack.EMPTY); }
            }
            super.dropCustomDeathLoot(server, cause, recent);
        }

        @Override protected void addAdditionalSaveData(ValueOutput out) {
            super.addAdditionalSaveData(out);
            out.putInt("PartnerSkin", entityData.get(SKIN));
            out.putInt("PartnerWetSkin", entityData.get(WET_SKIN));
            out.putInt("PartnerVoice", voice);
            out.putBoolean("PartnerMuted", muted());
            out.putInt("PartnerRoyal", entityData.get(ROYAL));
            out.putBoolean("PartnerPlaced", placed);
        }
        @Override protected void readAdditionalSaveData(ValueInput in) {
            super.readAdditionalSaveData(in);
            entityData.set(SKIN, Math.floorMod(in.getIntOr("PartnerSkin", entityData.get(SKIN)), skins()));
            entityData.set(WET_SKIN, Math.floorMod(in.getIntOr("PartnerWetSkin", entityData.get(WET_SKIN)), wetSkins()));
            voice = in.getIntOr("PartnerVoice", voice);
            flag(2, in.getBooleanOr("PartnerMuted", false));
            entityData.set(ROYAL, in.getIntOr("PartnerRoyal", 0));
            placed = in.getBooleanOr("PartnerPlaced", false);
        }
        @Override void pack(ItemStack cage) {
            super.pack(cage);
            CustomData.update(DataComponents.CUSTOM_DATA, cage, tag -> {
                tag.putInt("PartnerSkin", entityData.get(SKIN));
                tag.putInt("PartnerWetSkin", entityData.get(WET_SKIN));
                tag.putInt("PartnerVoice", voice);
                tag.putInt("PartnerRoyal", entityData.get(ROYAL));
            });
        }
        @Override void unpack(ItemStack cage) {
            super.unpack(cage);
            var data = cage.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
            entityData.set(SKIN, Math.floorMod(data.getIntOr("PartnerSkin", entityData.get(SKIN)), skins()));
            entityData.set(WET_SKIN, Math.floorMod(data.getIntOr("PartnerWetSkin", entityData.get(WET_SKIN)), wetSkins()));
            voice = data.getIntOr("PartnerVoice", voice);
            entityData.set(ROYAL, data.getIntOr("PartnerRoyal", 0));
            placed = true;
        }

        /**
         * MyEntityAIDance: at night (14000 to 22000) on or next to gold, diamond, emerald, ruby, amethyst, titanium or
         * uranium blocks, they gather on the middle of the floor and dance. Moves last 160 ticks; partners nearby copy
         * the move of the oldest one so they dance together.
         */
        final class Dance extends Goal {
            static final int CYCLE = 20, HALF = CYCLE / 2, MOVER = CYCLE * 8;
            int ticker, move;
            boolean dancing;
            Dance() { setFlags(EnumSet.of(Flag.MOVE, Flag.JUMP)); }
            private BlockPos floor() {
                int count = 0, sx = 0, sz = 0;
                var base = BlockPos.containing(getX(), getY() - 1, getZ());
                for (int i = -3; i < 4; i++) for (int j = -3; j < 4; j++)
                    if (danceBlock(level().getBlockState(base.offset(i, 0, j)))) { count++; sx += i; sz += j; }
                return count == 0 ? null : new BlockPos(sx / count, count, sz / count);
            }
            private boolean night() {
                long t = ((ServerLevel)level()).getOverworldClockTime() % 24000L;
                return t >= 14000 && t <= 22000;
            }
            @Override public boolean canUse() { return !isResting() && getTarget() == null && night() && floor() != null; }
            @Override public boolean canContinueToUse() { return canUse(); }
            @Override public void start() { ticker = 0; move = 0; dancing = true; flag(4, false); }
            @Override public void stop() { ticker = 0; move = 0; dancing = false; flag(4, false); }
            @Override public boolean requiresUpdateEveryTick() { return true; }
            @Override public void tick() {
                if (ticker % CYCLE == 0) {
                    var f = floor();
                    if (f != null && (f.getY() < 40 || random.nextInt(3) == 1))
                        getNavigation().moveTo(getBlockX() + (f.getY() < 40 ? f.getX() : 0) + 0.5, getY(), getBlockZ() + (f.getY() < 40 ? f.getZ() : 0) + 0.5, 1.0);
                }
                int lead = getId();
                for (var other : level().getEntitiesOfClass(Partner.class, getBoundingBox().inflate(4, 3, 4), p -> p != Partner.this)) {
                    if (other.getId() >= lead) continue;
                    if (other.dance != null && other.dance.dancing) { ticker = other.dance.ticker; move = other.dance.move; }
                    lead = other.getId();
                }
                ticker++;
                if (move == 0) {
                    move = 1 + random.nextInt(10);
                    var m = getDeltaMovement();
                    setDeltaMovement(0, m.y, 0);
                    ticker = 0;
                    flag(4, false);
                }
                boolean squatTime = ticker % CYCLE >= HALF, beat = ticker % HALF == 1;
                switch (move) {
                    case 1 -> sway(0);
                    case 2 -> sway(1);
                    case 3 -> flag(4, squatTime);
                    case 4 -> { if (beat) { swing(InteractionHand.MAIN_HAND); hop(); } }
                    case 5 -> { if (beat) swing(InteractionHand.MAIN_HAND); sway(0); }
                    case 6 -> { if (beat) swing(InteractionHand.MAIN_HAND); sway(1); }
                    case 7 -> { flag(4, squatTime); sway(0); sway(2); }
                    case 8 -> { flag(4, squatTime); sway(1); sway(2); }
                    case 9 -> { flag(4, squatTime); if (beat) swing(InteractionHand.MAIN_HAND); sway(0); sway(3); }
                    case 10 -> { flag(4, squatTime); if (!squatTime) hop(); if (beat) swing(InteractionHand.MAIN_HAND); sway(1); sway(3); }
                    default -> move = 0;
                }
                if (ticker > MOVER) move = 0;
            }
            private void hop() { if (onGround()) { var m = getDeltaMovement(); setDeltaMovement(m.x, 0.25, m.z); } }
            /** move_it: a small step sideways, forwards, a turn of the body or of the head, back and forth to the beat. */
            private void sway(int dir) {
                float dx = dir == 0 ? 0.02f : 0, dz = dir == 1 ? 0.02f : 0, yaw = dir == 2 ? 10 : 0, head = dir == 3 ? 10 : 0;
                int t = ticker % CYCLE;
                if (t >= HALF) { dx = -dx; dz = -dz; yaw = -yaw; head = -head; }
                if (t % HALF >= CYCLE / 4) { yaw = -yaw; head = -head; }
                setDeltaMovement(getDeltaMovement().add(dx, 0, dz));
                setYRot(getYRot() + yaw);
                yBodyRot = getYRot();
                yHeadRot += head;
            }
        }
    }

    /** Girlfriend: tamed with a poppy (one in three); dandelions change her clothes, 41 outfits and 18 bikinis. */
    static final class Girlfriend extends Partner {
        Girlfriend(EntityType<? extends PathfinderMob> type, Level level) { super(type, level); }
        @Override int skins() { return 41; }
        @Override int wetSkins() { return 18; }
        @Override String prefix() { return "o_"; }
        @Override boolean tames(ItemStack stack) { return stack.is(Items.POPPY); }
        @Override boolean recolors(ItemStack stack) { return stack.is(Items.DANDELION); }
        @Override Item food() { return Items.POPPY; }
        @Override Item shoe() {
            return switch (random.nextInt(4)) { case 0 -> RED_HEELS.get(); case 1 -> BLACK_HEELS.get(); case 2 -> SLIPPERS.get(); default -> BOOTS.get(); };
        }
        @Override String deathSound() { return "death_girlfriend"; }
    }

    /** Boyfriend: tamed with cooked beef or cooked peacock (one in three); leather or a peacock feather changes his clothes. */
    static final class Boyfriend extends Partner {
        Boyfriend(EntityType<? extends PathfinderMob> type, Level level) { super(type, level); }
        @Override int skins() { return 28; }
        @Override int wetSkins() { return 18; }
        @Override String prefix() { return "b_"; }
        @Override boolean tames(ItemStack stack) { return stack.is(Items.COOKED_BEEF) || item(stack, "cooked_peacock"); }
        @Override boolean recolors(ItemStack stack) { return stack.is(Items.LEATHER) || item(stack, "peacock_feather"); }
        @Override Item food() { return Items.COOKED_BEEF; }
        @Override Item shoe() { return GAME_CONTROLLER.get(); }
        @Override String deathSound() { return "death_boyfriend"; }
    }

    /** Shoes: 2 damage (6 for a game controller), 4 more to creepers, 1 to partners and none to players. */
    static final class ShoeShot extends ThrowableItemProjectile {
        ShoeShot(EntityType<? extends ShoeShot> type, Level level) { super(type, level); }
        @SuppressWarnings({"unchecked", "rawtypes"})
        ShoeShot(LivingEntity owner, Level level, ItemStack stack) { super((EntityType) Creatures.SHOE.get(), owner, level, stack); }
        @Override protected Item getDefaultItem() { return RED_HEELS.get(); }
        @Override protected void onHitEntity(EntityHitResult hit) {
            super.onHitEntity(hit);
            var target = hit.getEntity();
            if (!(level() instanceof ServerLevel server) || target == getOwner()) return;
            float damage = getItem().is(GAME_CONTROLLER.get()) ? 6 : 2;
            if (target instanceof Creeper) damage += 4;
            if (target instanceof Partner) damage = 1;
            if (target instanceof Player) damage = 0;
            if (damage > 0) target.hurtServer(server, damageSources().thrown(this, getOwner()), damage);
        }
        @Override protected void onHit(HitResult hit) {
            super.onHit(hit);
            if (level() instanceof ServerLevel server) {
                server.sendParticles(ParticleTypes.ITEM_SNOWBALL, getX(), getY(), getZ(), 4, 0.1, 0.1, 0.1, 0);
                discard();
            }
        }
    }

    static final class ShoeItem extends Item {
        ShoeItem(Properties properties) { super(properties); }
        @Override public InteractionResult use(Level level, Player player, InteractionHand hand) {
            var stack = player.getItemInHand(hand);
            level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.ARROW_SHOOT, SoundSource.PLAYERS,
                0.5f, 0.4f / (level.getRandom().nextFloat() * 0.4f + 0.8f));
            if (level instanceof ServerLevel) {
                var shot = new ShoeShot(player, level, stack.copyWithCount(1));
                shot.shootFromRotation(player, player.getXRot(), player.getYRot(), 0, 1.5f, 1);
                level.addFreshEntity(shot);
            }
            stack.consume(1, player);
            return InteractionResult.SUCCESS;
        }
    }
}
