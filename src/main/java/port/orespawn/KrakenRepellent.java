package port.orespawn;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.StandingAndWallBlockItem;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.TorchBlock;
import net.minecraft.world.level.block.WallTorchBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

final class KrakenRepellent {
    static void register() {
        var floor = OreSpawn.BLOCKS.registerBlock("kraken_repellent", p -> new TorchBlock(ParticleTypes.FLAME, p) {
            @Override protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState old, boolean moved) {
                super.onPlace(state, level, pos, old, moved);
                if (!old.is(this)) level.scheduleTick(pos, this, 10);
            }
            @Override protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
                repel(level, pos, state);
            }
        }, p -> p.noCollision().instabreak().lightLevel(s -> 15));
        var wall = OreSpawn.BLOCKS.registerBlock("kraken_repellent_wall", p -> new WallTorchBlock(ParticleTypes.FLAME, p) {
            @Override protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState old, boolean moved) {
                super.onPlace(state, level, pos, old, moved);
                if (!old.is(this)) level.scheduleTick(pos, this, 10);
            }
            @Override protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
                repel(level, pos, state);
            }
        }, p -> p.noCollision().instabreak().lightLevel(s -> 15));
        OreSpawn.ITEMS.registerItem("kraken_repellent", p -> new StandingAndWallBlockItem(
            floor.get(), wall.get(), Direction.DOWN, p.useBlockDescriptionPrefix()));
    }

    private static void repel(ServerLevel level, BlockPos pos, BlockState state) {
        var origin = Vec3.atCenterOf(pos);
        var area = new AABB(pos).inflate(20, 10, 20).expandTowards(0, 30, 0);
        for (var mob : level.getEntitiesOfClass(Creatures.Creature.class, area,
                e -> e instanceof Kraken || e instanceof RedAnt || e instanceof TravelAnt)) {
            var delta = mob.position().add(0, mob instanceof Kraken ? -15 : 0, 0).subtract(origin);
            double force = Math.max(0, 20 - delta.length()) * 0.4;
            var direction = new Vec3(delta.x, 0, delta.z).normalize();
            mob.push(direction.x * force, 0.1 * force, direction.z * force);
        }
        level.scheduleTick(pos, state.getBlock(), 10);
    }
}
