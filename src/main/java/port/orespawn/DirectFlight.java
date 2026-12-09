package port.orespawn;

import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Stream;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.pathfinder.Node;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/**
 * Movement without pathfinding for the big OreSpawn creatures, in the style of the vanilla Ghast, Phantom and Vex.
 *
 * <p>The node evaluators check every block inside the mob's bounding box for every node they visit, so a 22x24 King
 * looked at ~12,000 blocks per node and thousands of nodes per path (the 54 s freeze). Here the destination goes
 * straight to the MoveControl every tick; nothing walks the block grid. Everything in this class runs only on the
 * server: goals and navigation are ticked from Mob.serverAiStep.
 */
final class DirectFlight {
    private DirectFlight() {}

    /** Flying creatures this wide stop using FlyingPathNavigation. */
    static final float BIG_FLIER = 2.0f;
    /** Walking creatures this wide keep pathfinding, with a smaller search and rarer wandering. */
    static final float BIG_WALKER = 2.5f;

    static boolean bigFlier(Mob mob) { return mob.getType().getWidth() >= BIG_FLIER; }
    static boolean bigWalker(Mob mob) { return mob.getType().getWidth() >= BIG_WALKER; }

    /**
     * Navigation that never builds a path. moveTo keeps a destination (a point or an entity) and hands it to the
     * MoveControl every tick, so vanilla goals written for navigation (MeleeAttackGoal, follow goals) keep working:
     * createPath returns a one-node path to the goal, which only tells them that the target is "reachable".
     */
    static final class Navigation extends FlyingPathNavigation {
        private final boolean flying;
        private Vec3 point;
        private Entity entity;
        private double speed = 1;
        private int ticks, stuckTicks;
        private Vec3 lastCheck = Vec3.ZERO;

        Navigation(Mob mob, Level level, boolean flying) { super(mob, level); this.flying = flying; }

        private static Path dummy(BlockPos target) { return new Path(List.of(new Node(target.getX(), target.getY(), target.getZ())), target, true); }
        @Override public Path createPath(Entity target, int accuracy) { return target == null ? null : dummy(target.blockPosition()); }
        @Override public Path createPath(BlockPos target, int accuracy) { return target == null ? null : dummy(target); }
        @Override public Path createPath(BlockPos target, int regionOffset, int accuracy) { return createPath(target, accuracy); }
        @Override public Path createPath(Set<BlockPos> targets, int accuracy) { return targets.isEmpty() ? null : dummy(targets.iterator().next()); }
        @Override public Path createPath(Stream<BlockPos> targets, int accuracy) { return targets.findFirst().map(DirectFlight.Navigation::dummy).orElse(null); }
        @Override protected Path createPath(Set<BlockPos> targets, int regionOffset, boolean offsetUpward, int accuracy, float range) { return null; }

        @Override public boolean moveTo(double x, double y, double z, double speed) { return go(new Vec3(x, y, z), null, speed); }
        @Override public boolean moveTo(double x, double y, double z, int accuracy, double speed) { return moveTo(x, y, z, speed); }
        @Override public boolean moveTo(Entity target, double speed) { return target != null && go(null, target, speed); }
        @Override public boolean moveTo(Path path, double speed) {
            if (path == null || path.getTarget() == null) { stop(); return false; }
            return go(Vec3.atBottomCenterOf(path.getTarget()), null, speed);
        }
        private boolean go(Vec3 point, Entity entity, double speed) {
            this.point = point; this.entity = entity; this.speed = speed;
            ticks = stuckTicks = 0; lastCheck = mob.position();
            return true;
        }

        @Override public void tick() {
            if (point == null && entity == null) return;
            if (entity != null && (!entity.isAlive() || entity.level() != mob.level())) { stop(); return; }
            Vec3 goal = entity != null ? new Vec3(entity.getX(), entity.getY() + (flying ? entity.getBbHeight() * 0.5 : 0), entity.getZ()) : point;
            double reach = Math.max(1.5, mob.getBbWidth() * 0.5);
            double dx = goal.x - mob.getX(), dy = flying ? goal.y - mob.getY() : 0, dz = goal.z - mob.getZ();
            if (entity == null && dx * dx + dy * dy + dz * dz < reach * reach) { stop(); return; }
            // Give up on a fixed point the mob cannot get closer to (stuck against terrain), like vanilla stuck detection.
            if (++ticks % 40 == 0) {
                if (entity == null && mob.position().distanceToSqr(lastCheck) < 1 && ++stuckTicks >= 2) { stop(); return; }
                lastCheck = mob.position();
            }
            mob.getMoveControl().setWantedPosition(goal.x, flying ? goal.y : mob.getY(), goal.z, speed);
        }
        @Override public boolean isDone() { return point == null && entity == null; }
        @Override public boolean isInProgress() { return !isDone(); }
        @Override public void stop() { point = null; entity = null; super.stop(); }
        @Override public boolean isStuck() { return false; }
    }

    /**
     * Ghast-style wandering: pick a random point at a height above the terrain (heightmap, no block scan), fly
     * straight to it. Replaces WaterAvoidingRandomFlyingGoal / RandomStrollGoal on the big creatures.
     */
    static final class Wander extends Goal {
        private final PathfinderMob mob;
        private final double speed;
        private final int interval, range, minAltitude, maxAltitude;
        private final boolean flying;
        private Vec3 destination;

        Wander(PathfinderMob mob, double speed, int interval, int range, int minAltitude, int maxAltitude, boolean flying) {
            this.mob = mob; this.speed = speed; this.interval = interval; this.range = range;
            this.minAltitude = minAltitude; this.maxAltitude = maxAltitude; this.flying = flying;
            setFlags(EnumSet.of(Flag.MOVE));
        }
        static Wander flying(PathfinderMob mob, double speed, int range, int minAltitude, int maxAltitude) {
            return new Wander(mob, speed, 120, range, minAltitude, maxAltitude, true);
        }
        static Wander walking(PathfinderMob mob, double speed, int interval, int range) {
            return new Wander(mob, speed, interval, range, 0, 0, false);
        }

        @Override public boolean canUse() {
            if (mob.getTarget() != null || mob.isVehicle() || !mob.getNavigation().isDone()) return false;
            if (mob.getRandom().nextInt(reducedTickDelay(interval)) != 0) return false;
            destination = pick();
            return destination != null;
        }
        private Vec3 pick() {
            Level level = mob.level();
            for (int attempt = 0; attempt < 3; attempt++) {
                int x = Mth.floor(mob.getX()) + mob.getRandom().nextInt(range * 2 + 1) - range;
                int z = Mth.floor(mob.getZ()) + mob.getRandom().nextInt(range * 2 + 1) - range;
                if (!level.hasChunkAt(new BlockPos(x, mob.getBlockY(), z))) continue;
                double y;
                if (flying) {
                    int ground = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x, z);
                    y = ground + minAltitude + mob.getRandom().nextInt(Math.max(1, maxAltitude - minAltitude + 1));
                    y = Mth.clamp(y, level.getMinY() + 1, level.getMaxY() - mob.getBbHeight() - 1);
                } else y = mob.getY();
                Vec3 to = new Vec3(x + 0.5, y, z + 0.5);
                // One ray instead of a path search; creatures that pass through blocks (King, Queen) skip it.
                if (!mob.noPhysics && flying) {
                    Vec3 from = mob.position().add(0, mob.getBbHeight() * 0.5, 0);
                    var hit = level.clip(new ClipContext(from, to.add(0, mob.getBbHeight() * 0.5, 0),
                        ClipContext.Block.COLLIDER, ClipContext.Fluid.ANY, mob));
                    if (hit.getType() != HitResult.Type.MISS) continue;
                }
                return to;
            }
            return null;
        }
        @Override public void start() { mob.getNavigation().moveTo(destination.x, destination.y, destination.z, speed); }
        @Override public boolean canContinueToUse() { return mob.getTarget() == null && !mob.getNavigation().isDone(); }
        @Override public void stop() { mob.getNavigation().stop(); }
    }

    /**
     * NearestAttackableTargetGoal with a capped search box and a slower search, for the "attack other mobs" goals of
     * bosses whose FOLLOW_RANGE is 128: the vanilla goal scans a 256x8x256 box (plus line-of-sight rays) every
     * ~10 ticks. Players are still found at the full range (that uses the player list, not a box).
     */
    static final class CappedTarget<T extends LivingEntity> extends NearestAttackableTargetGoal<T> {
        private final double cap;
        CappedTarget(Mob mob, Class<T> type, double cap, TargetingConditions.Selector selector) {
            super(mob, type, 20, true, false, selector);
            this.cap = cap;
        }
        @Override protected AABB getTargetSearchArea(double distance) { return super.getTargetSearchArea(Math.min(distance, cap)); }
    }
}
