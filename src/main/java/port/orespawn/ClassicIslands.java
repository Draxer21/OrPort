package port.orespawn;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.core.Direction;

/**
 * The floating islands of OreSpawn 1.7.10 (Island, IslandToo, IslandBlock). An island is an invisible-ish core (three
 * spinning cubes) that builds a floating island of blocks around itself and, every few seconds, drifts one block at a
 * time, rebuilding its edge at the new place and erasing it at the old one.
 * - Island ("Light Floating Island"): a round island of mycelium with mushrooms over end stone with diamond ore. It
 *   drifts in any direction and grows a Triffid now and then. Where its rim runs into stone, the stone explodes.
 * - IslandToo ("Dark Floating Island"): a square, stepped island of grass with flowers and small trees over stone with
 *   one kind of ore. It drifts along an axis. Where it runs into end stone (a light island), it explodes.
 * The Island Block is a sapling-like plant: placed on solid ground, it sends 1 to 3 islands into the sky 12 to 66
 * blocks above and disappears. It grows on the grass of the Danger Dimension (classic DimensionID4) and is what the
 * island cores drop when killed. The config tweaks IslandSpeedFactor and IslandSizeFactor keep their default value 2.
 */
final class ClassicIslands {
    private ClassicIslands() {}
    static final int SPEED_FACTOR = 2, SIZE_FACTOR = 2;

    static boolean handles(String id) { return id.equals("island") || id.equals("island_too"); }
    static EntityType.EntityFactory<Creatures.Creature> factory(String id) {
        return id.equals("island") ? LightIsland::new : DarkIsland::new;
    }

    static void register() {
        var block = OreSpawn.BLOCKS.registerBlock("island_block", IslandBlock::new,
            p -> p.noCollision().noOcclusion().randomTicks().instabreak().lightLevel(s -> 13).sound(SoundType.GRASS));
        OreSpawn.ITEMS.registerItem("island_block", p -> new BlockItem(block.get(), p.useBlockDescriptionPrefix()));
    }

    private static Block block(String id) {
        return BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("orespawn", id));
    }
    private static void spawnIsland(ServerLevel level, String id, double x, double y, double z) {
        var island = Creatures.SPECIES.get(id).type().get().create(level, EntitySpawnReason.TRIGGERED);
        if (island == null) return;
        island.snapTo(x, y, z, level.getRandom().nextFloat() * 360, 0);
        level.addFreshEntity(island);
    }

    /** IslandBlock (a BlockReed): survives on solid ground, sparkles, and on a random tick launches the islands. */
    static final class IslandBlock extends Block {
        private static final VoxelShape SHAPE = Block.box(2, 0, 2, 14, 16, 14);
        IslandBlock(Properties p) { super(p); }
        @Override protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) { return SHAPE; }
        @Override protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
            return level.getBlockState(pos.below()).isSolid();
        }
        @Override protected BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess ticks, BlockPos pos,
                Direction direction, BlockPos neighborPos, BlockState neighbor, RandomSource random) {
            return direction == Direction.DOWN && !canSurvive(state, level, pos) ? Blocks.AIR.defaultBlockState()
                : super.updateShape(state, level, ticks, pos, direction, neighborPos, neighbor, random);
        }
        @Override public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
            if (random.nextInt(20) != 1) return;
            for (int i = 0; i < 20; i++)
                level.addParticle(ParticleTypes.HAPPY_VILLAGER, pos.getX() + random.nextFloat(), pos.getY() + random.nextFloat(), pos.getZ() + random.nextFloat(), 0, 0, 0);
        }
        @Override protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
            int n = 1 + level.getRandom().nextInt(3);
            int m = SIZE_FACTOR == 1 ? 45 : SIZE_FACTOR == 2 ? 55 : 64;
            for (int i = 0; i < n; i++) {
                int height = 12 + level.getRandom().nextInt(m);
                boolean ok = true;
                for (int k = -10; k <= 10 && ok; k++)
                    for (int j = -10; j <= 10; j++)
                        if (!level.getBlockState(pos.offset(j, height, k)).isAir()) { ok = false; break; }
                if (!ok) continue;
                spawnIsland(level, level.getRandom().nextInt(25) == 1 ? "island" : "island_too", pos.getX(), pos.getY() + height, pos.getZ());
            }
            level.setBlock(pos, Blocks.AIR.defaultBlockState(), 2);
            if (level.getBlockState(pos.above()).is(this)) level.setBlock(pos.above(), Blocks.AIR.defaultBlockState(), 2);
        }
    }

    /** What both island cores share: no AI, no movement physics, never despawn, and drop the Island Block. */
    abstract static class Island extends Creatures.Creature {
        int depth = 3, ticker, dirchange;
        float speed = 0.1f;
        boolean justSpawned = true, once = true;
        double myX, myY, myZ;
        final int timer;

        Island(EntityType<? extends PathfinderMob> type, Level level, int timer, int firstDirchange) {
            super(type, level);
            this.timer = timer;
            setNoGravity(true);
            ticker = level.getRandom().nextInt(50);
            dirchange = level.getRandom().nextInt(firstDirchange);
        }
        @Override protected void registerGoals() {}
        @Override public boolean requiresCustomPersistence() { return true; }
        @Override public boolean removeWhenFarAway(double distance) { return false; }
        @Override public boolean isPushable() { return false; }
        @Override public void aiStep() { if (level().isClientSide()) super.aiStep(); }

        @Override public void tick() {
            super.tick();
            setDeltaMovement(Vec3.ZERO);
            if (!(level() instanceof ServerLevel server) || isRemoved()) return;
            if (once) { myX = getX(); myY = getY(); myZ = getZ(); once = false; }
            if (justSpawned) {
                firstShape(server);
                if (isRemoved()) return;
                ticker = random().nextInt(50);
                dirchange = random().nextInt(this instanceof LightIsland ? 10000 : 5000);
            }
            if (++ticker >= timer) { update(server); ticker = 0; }
            if (isRemoved()) return;
            if (--dirchange <= 0) { dirchange = random().nextInt(5000); newDirection(); }
            justSpawned = false;
        }
        RandomSource random() { return getRandom(); }
        int y() { return Mth.floor(getY()); }
        /** The classic snapped the core to the middle of its block after each step: (int)my ± 0.5. */
        void snapToBlockCentre() {
            double x = (int) myX, z = (int) myZ;
            setPos(myX < 0 ? x - 0.5 : x + 0.5, getY(), myZ < 0 ? z - 0.5 : z + 0.5);
        }
        abstract void firstShape(ServerLevel level);
        abstract void update(ServerLevel level);
        abstract void newDirection();

        void fast(ServerLevel level, int x, int y, int z, Block block) { level.setBlock(new BlockPos(x, y, z), block.defaultBlockState(), 2); }
        void set(ServerLevel level, int x, int y, int z, Block block) { level.setBlock(new BlockPos(x, y, z), block.defaultBlockState(), 3); }
        Block at(ServerLevel level, int x, int y, int z) { return level.getBlockState(new BlockPos(x, y, z)).getBlock(); }

        @Override protected void addAdditionalSaveData(ValueOutput out) {
            super.addAdditionalSaveData(out);
            out.putInt("JustSpawned", justSpawned ? 1 : 0);
            out.putInt("Idepth", depth);
            out.putFloat("Ispeed", speed);
        }
        @Override protected void readAdditionalSaveData(ValueInput in) {
            super.readAdditionalSaveData(in);
            justSpawned = in.getIntOr("JustSpawned", 1) != 0;
            depth = in.getIntOr("Idepth", depth);
            speed = in.getFloatOr("Ispeed", speed);
        }
    }

    /** Island: the round mycelium island. */
    static final class LightIsland extends Island {
        private float dir;
        private int radius = 5;
        private static final double DELTADIR = 0.10471975333333333, DELTAMAG = 0.35f;

        LightIsland(EntityType<? extends PathfinderMob> type, Level level) { super(type, level, 73, 2500); }

        @Override void newDirection() {
            dir = random().nextFloat() * (float) Math.PI;
            if (random().nextInt(2) == 1) dir *= -1;
        }
        @Override void firstShape(ServerLevel level) {
            newDirection();
            if (random().nextInt(40) != 1) {
                radius = 3 + random().nextInt(4);
                depth = 2 + random().nextInt(3);
                speed = random().nextFloat() / 50f * SPEED_FACTOR;
            } else {
                radius = 6 + random().nextInt(5);
                depth = 3 + random().nextInt(4);
                speed = random().nextFloat() / 200f * SPEED_FACTOR;
            }
            create(level);
        }
        /** Surface (layer 0) of the light island: mycelium, now and then a mushroom on it, very rarely lava. */
        private boolean surface(ServerLevel level, int ix, int y, int iz) {
            Block bid = at(level, ix, y, iz);
            if (bid == Blocks.AIR) {
                if (random().nextInt(5000) == 1) { set(level, ix, y, iz, Blocks.LAVA); return true; }
                fast(level, ix, y, iz, Blocks.MYCELIUM);
                if (random().nextInt(20) == 1 && at(level, ix, y + 1, iz) == Blocks.AIR)
                    set(level, ix, y + 1, iz, random().nextInt(2) == 1 ? Blocks.BROWN_MUSHROOM : Blocks.RED_MUSHROOM);
            } else if (bid == Blocks.BEDROCK) {
                discard();
                return false;
            }
            return true;
        }
        private void create(ServerLevel level) {
            int y = y();
            for (int i = 0; i < depth; i++) {
                int ixlast = 0, izlast = 0;
                for (double curdir = -3.1415926; curdir < 3.1415926; curdir += DELTADIR) {
                    double tradius = radius / (double) (i + 1);
                    for (double h = 0.75; h < tradius; h += DELTAMAG) {
                        int ix = (int) (getX() + Math.cos(curdir + dir) * h);
                        int iz = (int) (getZ() + Math.sin(curdir + dir) * h);
                        if (ix == ixlast && iz == izlast) continue;
                        ixlast = ix; izlast = iz;
                        if (i == 0) { if (!surface(level, ix, y - i + 1, iz)) return; continue; }
                        fast(level, ix, y - i + 1, iz, random().nextInt(10) == 1 ? Blocks.DIAMOND_ORE : Blocks.END_STONE);
                    }
                }
            }
            clearCore(level);
        }
        private void clearCore(ServerLevel level) {
            int xoff = getX() < 0 ? -1 : 0, zoff = getZ() < 0 ? -1 : 0;
            set(level, (int) getX() + xoff, y(), (int) getZ() + zoff, Blocks.AIR);
        }
        @Override void update(ServerLevel level) {
            myX += speed * Math.cos(dir);
            myZ += speed * Math.sin(dir);
            int y = y();
            if ((int) myX != (int) getX() || (int) myZ != (int) getZ()) {
                // Erase the rim at the old place.
                for (int i = 0; i < depth; i++) {
                    int ixlast = 0, izlast = 0;
                    for (double curdir = -3.3; curdir < 3.3; curdir += DELTADIR / 2) {
                        double tradius = radius / (double) (i + 1);
                        double h = 0.75;
                        while (h < tradius) h += DELTAMAG;
                        if ((h -= DELTAMAG) < 0.75) h = 0.75;
                        for (; h < tradius + DELTAMAG; h += DELTAMAG / 2) {
                            int ix = (int) (getX() + Math.cos(curdir + dir) * h);
                            int iz = (int) (getZ() + Math.sin(curdir + dir) * h);
                            if (ix == ixlast && iz == izlast) continue;
                            ixlast = ix; izlast = iz;
                            if (i == 0) {
                                Block bid = at(level, ix, y + 2, iz);
                                if (bid == Blocks.RED_MUSHROOM || bid == Blocks.BROWN_MUSHROOM) fast(level, ix, y + 2, iz, Blocks.AIR);
                            }
                            fast(level, ix, y - i + 1, iz, Blocks.AIR);
                        }
                    }
                }
                int xoff = getX() < 0 ? -1 : 0, zoff = getZ() < 0 ? -1 : 0;
                set(level, (int) getX() + xoff, y, (int) getZ() + zoff, Blocks.END_STONE);
                snapToBlockCentre();
                // Rebuild the rim at the new place.
                for (int i = 0; i < depth; i++) {
                    int ixlast = 0, izlast = 0;
                    for (double curdir = -3.1415926; curdir < 3.1415926; curdir += DELTADIR) {
                        double tradius = radius / (double) (i + 1);
                        double h = 0.75;
                        while (h < tradius) h += DELTAMAG;
                        if ((h -= DELTAMAG * 3) < 0.75) h = 0.75;
                        for (; h < tradius; h += DELTAMAG) {
                            int ix = (int) (getX() + Math.cos(curdir + dir) * h);
                            int iz = (int) (getZ() + Math.sin(curdir + dir) * h);
                            if (ix == ixlast && iz == izlast) continue;
                            ixlast = ix; izlast = iz;
                            if (i == 0) { if (!surface(level, ix, y - i + 1, iz)) return; continue; }
                            Block bid = at(level, ix, y - i + 1, iz);
                            if (bid == Blocks.STONE) level.explode(this, ix, y - i + 1.0, iz, 5f, Level.ExplosionInteraction.MOB);
                            else fast(level, ix, y - i + 1, iz, random().nextInt(10) == 1 ? Blocks.DIAMOND_ORE : Blocks.END_STONE);
                            if (isRemoved()) return;
                        }
                    }
                }
                clearCore(level);
            }
            // Now and then a Triffid grows on the island, if there is none on it yet.
            if (random().nextInt(2 + 2000 / timer) == 1) {
                var triffid = Creatures.SPECIES.get("triffid").type().get();
                var box = new AABB(getX() - 10, getY() - 5, getZ() - 10, getX() + 10, getY() + 5, getZ() + 10);
                if (level.getEntitiesOfClass(Triffid.class, box).isEmpty()) {
                    var t = triffid.create(level, EntitySpawnReason.TRIGGERED);
                    if (t != null) {
                        t.snapTo(getX(), getY() + 2.01, getZ(), random().nextFloat() * 360, 0);
                        level.addFreshEntity(t);
                    }
                }
            }
        }
        @Override protected void addAdditionalSaveData(ValueOutput out) {
            super.addAdditionalSaveData(out);
            out.putInt("Iradius", radius);
            out.putFloat("Idir", dir);
        }
        @Override protected void readAdditionalSaveData(ValueInput in) {
            super.readAdditionalSaveData(in);
            radius = in.getIntOr("Iradius", radius);
            dir = in.getFloatOr("Idir", dir);
        }
    }

    /** IslandToo: the square, stepped grass island. */
    static final class DarkIsland extends Island {
        private int dir, length = 10, blocktype;

        DarkIsland(EntityType<? extends PathfinderMob> type, Level level) { super(type, level, 42, 5000); }

        @Override void newDirection() { dir = random().nextInt(4); }
        @Override void firstShape(ServerLevel level) {
            newDirection();
            if (random().nextInt(40) != 1) {
                length = 1 + random().nextInt(5 * SIZE_FACTOR);
                depth = 1 + random().nextInt(4);
                speed = random().nextFloat() / 40f * SPEED_FACTOR;
                if (length * length * depth <= 64) speed *= 2;
                if (length * length * depth <= 32) speed *= 2;
            } else {
                length = 5 + random().nextInt(8 * SIZE_FACTOR);
                depth = 3 + random().nextInt(6);
                speed = random().nextFloat() / 150f * SPEED_FACTOR;
            }
            create(level);
        }
        /** The classic always snapped the core to its block centre when hit, then took the damage but reported none. */
        @Override public boolean hurtServer(ServerLevel level, DamageSource source, float damage) {
            int ix = (int) getX(), iz = (int) getZ();
            setPos(ix < 0 ? ix - 0.5 : ix + 0.5, getY(), iz < 0 ? iz - 0.5 : iz + 0.5);
            super.hurtServer(level, source, damage);
            return false;
        }
        /** Grass surface: very rarely water, else grass with a flower (1 in 30) or a small tree (1 in 100). */
        private boolean surface(ServerLevel level, int ix, int y, int iz) {
            Block bid = at(level, ix, y, iz);
            if (bid == Blocks.AIR) {
                if (random().nextInt(5000) == 1) { set(level, ix, y, iz, Blocks.WATER); return true; }
                fast(level, ix, y, iz, Blocks.GRASS_BLOCK);
                if (random().nextInt(30) == 1) {
                    if (at(level, ix, y + 1, iz) == Blocks.AIR)
                        set(level, ix, y + 1, iz, ClassicFood.block(random().nextInt(2) == 1 ? "flower_pink" : "flower_blue"));
                } else if (random().nextInt(100) == 1 && at(level, ix, y + 1, iz) == Blocks.AIR) {
                    smallTree(level, ix, y + 1, iz);
                }
            } else if (bid == Blocks.BEDROCK) {
                discard();
                return false;
            }
            return true;
        }
        /** Trees.SmallTree of the classic: a 1 to 3 log trunk (sky tree log) with a little crown of apple leaves. */
        private void smallTree(ServerLevel level, int x, int y, int z) {
            if (at(level, x, y - 1, z) != Blocks.GRASS_BLOCK) return;
            int realy = y - 1;
            if (at(level, x, realy + 1, z) == Blocks.AIR) fast(level, x, realy + 1, z, Blocks.OAK_LOG);
            if (random().nextInt(2) == 1) {
                if (at(level, x, realy + 2, z) == Blocks.AIR) fast(level, x, realy + 2, z, Blocks.OAK_LOG);
                if (random().nextInt(2) == 1) {
                    if (at(level, x, realy + 3, z) == Blocks.AIR) fast(level, x, realy + 3, z, Blocks.OAK_LOG);
                } else realy--;
            } else realy -= 2;
            if (at(level, x, realy + 4, z) == Blocks.AIR) fast(level, x, realy + 4, z, Blocks.OAK_LEAVES);
            for (int i = -1; i <= 1; i++)
                for (int j = -1; j <= 1; j++)
                    if (at(level, x + i, realy + 3, z + j) == Blocks.AIR) fast(level, x + i, realy + 3, z + j, Blocks.OAK_LEAVES);
        }
        /** mySetBlock: stone with this island's one ore (chosen once), and very rarely a block of treasure. */
        private void rock(ServerLevel level, int ix, int iy, int iz) {
            Block bid = Blocks.STONE;
            if (blocktype == 0) blocktype = 1 + random().nextInt(8);
            switch (blocktype) {
                case 1 -> { if (random().nextInt(5) == 1) bid = Blocks.COAL_ORE; }
                case 2 -> { if (random().nextInt(10) == 1) bid = Blocks.IRON_ORE; }
                case 3 -> { if (random().nextInt(20) == 1) bid = Blocks.EMERALD_ORE; }
                case 4 -> { if (random().nextInt(30) == 1) bid = block("titanium_ore"); }
                case 5 -> { if (random().nextInt(30) == 1) bid = block("uranium_ore"); }
                case 6 -> { if (random().nextInt(30) == 1) bid = block("ruby_ore"); }
                case 7 -> { if (random().nextInt(30) == 1) bid = block("amethyst_ore"); }
                default -> { if (random().nextInt(20) == 1) bid = Blocks.GOLD_ORE; }
            }
            if (bid == Blocks.STONE) {
                // The classic's Ender Pearl and Eye of Ender blocks (rolls 1 and 2) are not ported yet: those stay stone.
                if (random().nextInt(3000) == 3) bid = block("amethyst_block");
                if (random().nextInt(3000) == 4) bid = block("ruby_block");
                if (random().nextInt(3000) == 5) bid = block("uranium_block");
                if (random().nextInt(3000) == 6) bid = block("titanium_block");
                if (random().nextInt(3000) == 7) bid = Blocks.GOLD_BLOCK;
                if (random().nextInt(3000) == 8) bid = Blocks.DIAMOND_BLOCK;
            }
            fast(level, ix, iy, iz, bid);
        }
        private void create(ServerLevel level) {
            int y = y();
            int xoff = getX() < 0 ? 1 : 0, zoff = getZ() < 0 ? 1 : 0;
            for (int k = 0; k <= depth; k++) {
                int il = Math.max(1, length / (depth - k + 1));
                for (int i = -il; i <= il; i++)
                    for (int j = -il; j <= il; j++) {
                        int ix = (int) getX() + j - xoff, iz = (int) getZ() + i - zoff;
                        if (k == depth) { if (!surface(level, ix, y + k, iz)) return; continue; }
                        rock(level, ix, y + k, iz);
                    }
            }
            set(level, (int) getX() - xoff, y, (int) getZ() - zoff, Blocks.AIR);
        }
        private static boolean flower(Block b) { return b instanceof ClassicTrees.Flower f && !f.crystal(); }
        @Override void update(ServerLevel level) {
            switch (dir) {
                case 0 -> myZ -= speed;
                case 1 -> myZ += speed;
                case 2 -> myX += speed;
                default -> myX -= speed;
            }
            int mx = (int) myX, mz = (int) myZ;
            if (mx == (int) getX() && mz == (int) getZ()) return;
            int y = y();
            // The trailing edge: erase it (with whatever grows on it).
            int[] e = switch (dir) { case 0 -> new int[]{1, 1, -1, 1}; case 1 -> new int[]{-1, -1, -1, 1}; case 2 -> new int[]{-1, 1, -1, -1}; default -> new int[]{-1, 1, 1, 1}; };
            int xoff = getX() < 0 ? 1 : 0, zoff = getZ() < 0 ? 1 : 0;
            for (int i = 0; i <= depth; i++) {
                int il = Math.max(1, length / (depth - i + 1));
                for (int j = e[0] * il; j <= e[1] * il; j++)
                    for (int k = e[2] * il; k <= e[3] * il; k++) {
                        int ix = (int) getX() + k - xoff, iz = (int) getZ() + j - zoff;
                        if (i == depth) {
                            Block bid = at(level, ix, y + i + 1, iz);
                            if (flower(bid)) fast(level, ix, y + i + 1, iz, Blocks.AIR);
                            if (bid == Blocks.WATER) set(level, ix, y + i, iz, Blocks.AIR);
                            if (bid == Blocks.OAK_LOG) {
                                set(level, ix, y + i + 1, iz, Blocks.AIR);
                                if (at(level, ix, y + i + 2, iz) == Blocks.OAK_LOG) {
                                    set(level, ix, y + i + 2, iz, Blocks.AIR);
                                    if (at(level, ix, y + i + 3, iz) == Blocks.OAK_LOG) set(level, ix, y + i + 3, iz, Blocks.AIR);
                                }
                            }
                            if (at(level, ix, y + i, iz) == Blocks.WATER) set(level, ix, y + i, iz, Blocks.AIR);
                        }
                        fast(level, ix, y + i, iz, Blocks.AIR);
                    }
            }
            rock(level, (int) getX() - xoff, y, (int) getZ() - zoff);
            snapToBlockCentre();
            // The leading edge: build it.
            int[] s = switch (dir) { case 0 -> new int[]{-1, -1, -1, 1}; case 1 -> new int[]{1, 1, -1, 1}; case 2 -> new int[]{-1, 1, 1, 1}; default -> new int[]{-1, 1, -1, -1}; };
            xoff = getX() < 0 ? 1 : 0; zoff = getZ() < 0 ? 1 : 0;
            set(level, (int) getX() - xoff, y, (int) getZ() - zoff, Blocks.AIR);
            for (int i = 0; i <= depth; i++) {
                int il = Math.max(1, length / (depth - i + 1));
                for (int j = s[0] * il; j <= s[1] * il; j++)
                    for (int k = s[2] * il; k <= s[3] * il; k++) {
                        int ix = (int) getX() + k - xoff, iz = (int) getZ() + j - zoff;
                        if (i == depth) { if (!surface(level, ix, y + i, iz)) return; continue; }
                        if (at(level, ix, y + i, iz) == Blocks.END_STONE) {
                            level.explode(this, ix, y + i, iz, 5f, Level.ExplosionInteraction.MOB);
                            if (isRemoved()) return;
                            continue;
                        }
                        rock(level, ix, y + i, iz);
                    }
            }
            set(level, (int) getX() - xoff, y, (int) getZ() - zoff, Blocks.AIR);
        }
        @Override protected void addAdditionalSaveData(ValueOutput out) {
            super.addAdditionalSaveData(out);
            out.putInt("Iwidth", length);
            out.putInt("Ilength", length);
            out.putInt("Idir", dir);
            out.putInt("Iblocktype", blocktype);
        }
        @Override protected void readAdditionalSaveData(ValueInput in) {
            super.readAdditionalSaveData(in);
            length = in.getIntOr("Ilength", length);
            dir = in.getIntOr("Idir", dir);
            blocktype = in.getIntOr("Iblocktype", blocktype);
        }
    }
}
