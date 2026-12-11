package port.orespawn;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;

/**
 * Elevator (the Hoverboard) of OreSpawn 1.7.10 and its item. The board floats about a block over whatever is below it,
 * climbs over the terrain ahead, and with a rider speeds up while forward is held (0.025 a tick up to 0.85; 0.35 going
 * back). Its nose follows the rider's view with a lag that grows with speed. Smashing into a wall faster than 0.75
 * breaks it into sticks and two diamonds; hits add up like a boat's and past 40 it drops as an item. Right-clicking it
 * with the Ultimate Sword changes among its ten colours.
 */
final class Hoverboard extends Creatures.Creature {
    private static final EntityDataAccessor<Integer> COLOR = SynchedEntityData.defineId(Hoverboard.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> EXPLODING = SynchedEntityData.defineId(Hoverboard.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> HIT_TIME = SynchedEntityData.defineId(Hoverboard.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> FORWARD = SynchedEntityData.defineId(Hoverboard.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Float> DAMAGE = SynchedEntityData.defineId(Hoverboard.class, EntityDataSerializers.FLOAT);
    private int playing, exploding;
    private double lastSpeed;

    Hoverboard(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
        setNoGravity(true);
        xpReward = 0;
    }

    static void registerItem() {
        OreSpawn.ITEMS.registerItem("hoverboard", HoverboardItem::new, p -> p.stacksTo(1));
    }

    @Override protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(COLOR, 1);
        builder.define(EXPLODING, 0);
        builder.define(HIT_TIME, 0);
        builder.define(FORWARD, 1);
        builder.define(DAMAGE, 0f);
    }
    int color() { return entityData.get(COLOR); }
    float hitTime(float partial) { return entityData.get(HIT_TIME) - partial; }
    float damageTaken(float partial) { return Math.max(0, entityData.get(DAMAGE) - partial); }
    int forward() { return entityData.get(FORWARD); }

    @Override protected void registerGoals() {}
    @Override public boolean requiresCustomPersistence() { return true; }
    @Override public boolean removeWhenFarAway(double distance) { return false; }
    @Override public boolean isPushable() { return true; }
    @Override public boolean shouldRiderSit() { return false; }
    @Override public LivingEntity getControllingPassenger() { return getFirstPassenger() instanceof Player p ? p : null; }
    @Override protected void tickRidden(Player player, Vec3 input) {}
    @Override protected Vec3 getRiddenInput(Player player, Vec3 input) { return Vec3.ZERO; }

    /** The classic onUpdate, run where the movement is simulated: by the rider's client, or the server when empty. */
    @Override public void travel(Vec3 input) {
        var m = getDeltaMovement();
        double mx = m.x, my = m.y, mz = m.z;
        double velocity = Math.sqrt(mx * mx + mz * mz);
        Player rider = getControllingPassenger() instanceof Player p ? p : null;
        double gh = rider != null ? 1.25 : 0.75;
        var below = BlockPos.containing(getX(), getY() - gh, getZ());
        var ground = level().getBlockState(below);
        double lift = 0;
        if (!ground.isAir()) {
            my += 0.06;
            lift += 0.1;
            if (rider != null && level() instanceof ServerLevel server && random.nextInt(200) == 1
                    && server.getGameRules().get(GameRules.MOB_GRIEFING)) {
                if (ground.is(Blocks.SHORT_GRASS) || ground.is(Blocks.TALL_GRASS)) server.removeBlock(below, false);
                else if (ground.is(Blocks.GRASS_BLOCK)) server.setBlockAndUpdate(below, Blocks.DIRT.defaultBlockState());
            }
        } else my -= 0.01;
        if (rider != null) {
            double obstruction = 0;
            int dist = 3 + (int)(velocity * 8);
            double yaw = Math.toRadians(getYRot() + 90);
            for (int k = 1; k < dist; k++)
                for (int i = 1; i < dist * 2; i++) {
                    var ahead = BlockPos.containing(getX() + i * Math.cos(yaw), Math.floor(getY()) - k, getZ() + i * Math.sin(yaw));
                    if (!level().getBlockState(ahead).isAir()) obstruction += 0.05;
                }
            my += obstruction * 0.11;
            lift += obstruction * 0.11;
            // The nose turns toward the rider's view, slower the faster it goes.
            double want = ((rider.getYRot() % 360) + 360) % 360, have = ((getYRot() % 360) + 360) % 360;
            double rel = (want - have) % 180;
            if (rel < 0) rel += 180;
            if (rel > 90) rel -= 180;
            if (velocity > 0.01) {
                double lag = Math.min(0.9, Math.max(0.01, Math.abs(1.85 - velocity)));
                setYRot(rider.getYRot() + (float)(rel * lag));
            } else setYRot(rider.getYRot());
            setXRot(10f * (float)velocity);
            yRotO = getYRot();
            yBodyRot = yHeadRot = getYRot();
            double speed = velocity;
            if (entityData.get(EXPLODING) != 0) speed = Math.max(0, speed - 0.05);
            double heading = Math.toRadians(getYRot() + 90);
            double rdv = Math.abs(Math.atan2(mz, mx) - heading) % (Math.PI * 2);
            if (rdv > Math.PI) rdv -= Math.PI * 2;
            rdv = Math.abs(rdv);
            if (Math.abs(speed) < 0.01) rdv = 0;
            if (rdv > 1.5) speed = -speed;
            float im = rider.zza;
            double max = 0.85;
            if (Math.abs(im) > 0.001f) {
                double delta;
                if (im > 0) delta = 0.025;
                else { max = 0.35; delta = -0.02; }
                speed += delta;
                speed = Math.max(-max, Math.min(max, speed));
            }
            mx = Math.cos(heading) * speed;
            mz = Math.sin(heading) * speed;
        } else { mx = 0; mz = 0; }
        if (lift != 0) move(MoverType.SELF, new Vec3(0, lift, 0));
        move(MoverType.SELF, new Vec3(mx, my, mz));
        setDeltaMovement(mx * 0.98, my * 0.94, mz * 0.98);
        calculateEntityAnimation(false);
    }

    @Override public void tick() {
        super.tick();
        resetFallDistance();
        clearFire();
        var rider = getControllingPassenger();
        double velocity = Math.hypot(getX() - xo, getZ() - zo);
        if (level() instanceof ServerLevel server) {
            if (entityData.get(HIT_TIME) > 0) entityData.set(HIT_TIME, entityData.get(HIT_TIME) - 1);
            if (entityData.get(DAMAGE) > 0) entityData.set(DAMAGE, entityData.get(DAMAGE) - 1);
            if (exploding > 0) exploding--;
            if (exploding == 0 && velocity > 0.65 && random.nextInt(20000) == 1) exploding = 45;
            entityData.set(EXPLODING, exploding);
            if (rider != null && exploding > 0 && random.nextInt(10) == 1)
                playSound(SoundEvents.GENERIC_EXPLODE.value(), 0.55f, 0.75f + random.nextFloat());
            // A rider-driven board moves on the rider's side: a sudden stop against a wall at speed is the crash.
            if (rider != null && lastSpeed > 0.75 && velocity < 0.2 && wallAhead()) { crash(server); return; }
            lastSpeed = velocity;
            if (rider != null && playing > 0) playing--;
            if (rider != null && playing == 0 && random.nextInt(80) == 1) {
                var hover = ClassicMobs.sound("hover");
                if (hover != null) playSound(hover, 0.45f, 1f);
                playing = 55;
            }
            return;
        }
        if (rider != null && velocity > 0.15) trail(velocity);
        if (entityData.get(EXPLODING) > 0 && rider != null)
            for (int i = 0; i < 15; i++) {
                level().addParticle(i % 2 == 0 ? ParticleTypes.EXPLOSION : ParticleTypes.LARGE_SMOKE,
                    getX() + (random.nextFloat() - random.nextFloat()) * 3, getY() + (random.nextFloat() - random.nextFloat()) * 3,
                    getZ() + (random.nextFloat() - random.nextFloat()) * 3, 0, 0, 0);
            }
    }

    private boolean wallAhead() {
        var d = position().subtract(xo, yo, zo);
        double yaw = Math.toRadians(getYRot() + 90);
        var dir = d.horizontalDistanceSqr() > 1e-4 ? d.normalize() : new Vec3(Math.cos(yaw), 0, Math.sin(yaw));
        for (double y = 0; y <= 1; y += 1) {
            var pos = BlockPos.containing(getX() + dir.x * (getBbWidth() / 2 + 0.6), getY() + y, getZ() + dir.z * (getBbWidth() / 2 + 0.6));
            if (level().getBlockState(pos).blocksMotion()) return true;
        }
        return false;
    }

    private void crash(ServerLevel server) {
        ejectPassengers();
        int sticks = 6 + random.nextInt(10);
        for (int k = 0; k < sticks; k++) spawnAtLocation(server, new ItemStack(Items.STICK));
        for (int k = 0; k < 2; k++) spawnAtLocation(server, new ItemStack(Items.DIAMOND));
        discard();
    }

    /** Smoke and red dust behind the board, and splashes when skimming over water. */
    private void trail(double velocity) {
        double c = Math.cos(Math.toRadians(getYRot() + 270)), s = Math.sin(Math.toRadians(getYRot() + 270));
        var m = getDeltaMovement();
        boolean water = false;
        int depth = 1;
        for (; depth < 10; depth++) {
            var st = level().getBlockState(BlockPos.containing(getX(), getY() - depth, getZ()));
            if (!st.isAir()) { water = st.is(Blocks.WATER); break; }
        }
        for (int j = 0; j < 1 + velocity * 10; j++) {
            double d6 = random.nextFloat() * 2 - 1, d7 = (random.nextInt(2) * 2 - 1) * 0.7;
            double x, z, y;
            if (random.nextBoolean()) { x = getX() - c * d6 * 0.8 + s * d7; z = getZ() - s * d6 * 0.8 - c * d7; y = getY() - 0.25; }
            else { x = getX() + c + s * d6 * 0.7; z = getZ() + s - c * d6 * 0.7; y = getY() - 0.225; }
            if (random.nextBoolean()) level().addParticle(ParticleTypes.SMOKE, x, y, z, m.x, m.y, m.z);
            else level().addParticle(new DustParticleOptions(0xFF0000, 1f), x, y, z, m.x, m.y, m.z);
            if (water) for (int k = 0; k < 5; k++)
                level().addParticle(ParticleTypes.SPLASH, getX() + random.nextFloat(), getY() - depth + 1.25, getZ() + random.nextFloat(), m.x / 2, m.y + velocity, m.z / 2);
        }
    }

    /** Hits add up like a boat's; another mob can't hurt it while it carries someone. */
    @Override public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
        if (source.is(DamageTypes.GENERIC_KILL)) return super.hurtServer(level, source, amount);
        boolean byPlayer = source.getEntity() instanceof Player;
        if (isVehicle() && !byPlayer) return false;
        if (source.is(DamageTypes.IN_WALL) || isRemoved()) return false;
        entityData.set(FORWARD, -forward());
        entityData.set(HIT_TIME, 10);
        entityData.set(DAMAGE, entityData.get(DAMAGE) + amount * 10);
        boolean creative = source.getEntity() instanceof Player p && p.isCreative();
        if (creative || entityData.get(DAMAGE) > 40) {
            ejectPassengers();
            if (!creative) spawnAtLocation(level, new ItemStack(ClassicFood.item("hoverboard")));
            discard();
        }
        return true;
    }

    @Override protected InteractionResult mobInteract(Player player, InteractionHand hand) {
        var stack = player.getItemInHand(hand);
        if (stack.is(ClassicFood.item("ultimate_sword")) && distanceToSqr(player) < 16) {
            if (!level().isClientSide()) entityData.set(COLOR, color() % 10 + 1);
            return InteractionResult.SUCCESS;
        }
        if (getFirstPassenger() instanceof Player other && other != player) return InteractionResult.SUCCESS;
        if (!level().isClientSide()) player.startRiding(this);
        return InteractionResult.SUCCESS;
    }

    @Override protected void addAdditionalSaveData(ValueOutput out) {
        super.addAdditionalSaveData(out);
        out.putInt("HoverColor", color());
    }
    @Override protected void readAdditionalSaveData(ValueInput in) {
        super.readAdditionalSaveData(in);
        entityData.set(COLOR, Math.max(1, Math.min(10, in.getIntOr("HoverColor", 1))));
    }

    /** ItemElevator: sets the board down over the clicked block, facing a random way. */
    static final class HoverboardItem extends Item {
        HoverboardItem(Properties p) { super(p); }
        @Override public InteractionResult useOn(UseOnContext context) {
            if (!(context.getLevel() instanceof ServerLevel server)) return InteractionResult.SUCCESS;
            var pos = context.getClickedPos();
            var board = Creatures.SPECIES.get("hoverboard").type().get().create(server, EntitySpawnReason.SPAWN_ITEM_USE);
            if (board == null) return InteractionResult.FAIL;
            board.snapTo(pos.getX() + 0.5, pos.getY() + 1.2, pos.getZ() + 0.5, server.getRandom().nextFloat() * 360, 0);
            server.addFreshEntity(board);
            if (context.getPlayer() == null || !context.getPlayer().isCreative()) context.getItemInHand().shrink(1);
            return InteractionResult.SUCCESS;
        }
    }
}
