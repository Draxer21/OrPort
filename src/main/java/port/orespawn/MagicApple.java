package port.orespawn;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.VineBlock;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.state.BlockState;

/**
 * ItemMagicApple: used on grass, dirt or farmland it explodes into a gigantic tree. 60% square trees with a spiral
 * staircase of mossy cobblestone, chests and iron golems on the branches; 20% round trees; 1% a "ginormous" tree of
 * gold and emerald guarded by The King or of obsidian and ruby guarded by The Queen; the rest circular trees.
 * The wood is oak, spruce, birch or jungle (jungle trees get vines); one in ten non-jungle trees has apple leaves.
 */
final class MagicApple extends Item {
    MagicApple(Properties p) { super(p); }

    static void register() {
        OreSpawn.ITEMS.registerItem("magic_apple", MagicApple::new,
            p -> p.stacksTo(1).component(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true));
    }

    @Override public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        BlockState clicked = level.getBlockState(pos);
        if (!clicked.is(Blocks.GRASS_BLOCK) && !clicked.is(Blocks.FARMLAND) && !clicked.is(Blocks.DIRT)) return InteractionResult.PASS;
        if (level instanceof ServerLevel server) {
            server.setBlock(pos, Blocks.GOLD_BLOCK.defaultBlockState(), 2);
            server.sendParticles(ParticleTypes.LARGE_SMOKE, pos.getX() + 0.5, pos.getY() + 1.25, pos.getZ() + 0.5, 6, 0, 0, 0, 0);
            server.sendParticles(ParticleTypes.EXPLOSION, pos.getX() + 0.5, pos.getY() + 1.25, pos.getZ() + 0.5, 6, 0, 0, 0, 0);
            server.playSound(null, pos, SoundEvents.GENERIC_EXPLODE.value(), SoundSource.PLAYERS, 2.8f, 1.5f);
            new Builder(server, server.getRandom()).grow(pos);
            if (context.getPlayer() == null || !context.getPlayer().getAbilities().instabuild) context.getItemInHand().shrink(1);
        }
        return InteractionResult.SUCCESS;
    }

    /** The tree generators of ItemMagicApple, kept with the classic numbers. */
    static final class Builder {
        private static final int RADIUS = 6;
        private static final Block[] LOGS = {Blocks.OAK_LOG, Blocks.SPRUCE_LOG, Blocks.BIRCH_LOG, Blocks.JUNGLE_LOG};
        private static final Block[] LEAVES = {Blocks.OAK_LEAVES, Blocks.SPRUCE_LEAVES, Blocks.BIRCH_LEAVES, Blocks.JUNGLE_LEAVES};
        private final net.minecraft.world.level.WorldGenLevel level;
        /** When grown by world generation, blocks outside the 3x3 chunks the feature may touch are skipped. */
        private int minX = Integer.MIN_VALUE, maxX = Integer.MAX_VALUE, minZ = Integer.MIN_VALUE, maxZ = Integer.MAX_VALUE;
        private final RandomSource rand;
        private boolean noCritters;
        private BlockState log, leaf;
        private Block step;
        private int type;

        Builder(net.minecraft.world.level.WorldGenLevel level, RandomSource rand) { this.level = level; this.rand = rand; }

        Builder bounded(BlockPos chunkOrigin) {
            int cx = (chunkOrigin.getX() & ~15) + 8, cz = (chunkOrigin.getZ() & ~15) + 8;
            minX = cx - 23; maxX = cx + 23; minZ = cz - 23; maxZ = cz + 23;
            return this;
        }
        private boolean outside(BlockPos p) {
            return level.isOutsideBuildHeight(p) || p.getX() < minX || p.getX() > maxX || p.getZ() < minZ || p.getZ() > maxZ;
        }

        /** OreSpawnWorld.addHugeTree (Utopia): the world-generation odds of the same three trees. */
        void growHuge(BlockPos pos) {
            type = rand.nextInt(4);
            noCritters = rand.nextInt(100) > 25;
            log = LOGS[type].defaultBlockState();
            leaf = Blocks.OAK_LEAVES.defaultBlockState().setValue(LeavesBlock.PERSISTENT, true);
            step = Blocks.MOSSY_COBBLESTONE;
            int roll = rand.nextInt(100);
            int x = pos.getX(), y = pos.getY(), z = pos.getZ();
            if (roll > 75) {
                if (type != 3 && rand.nextInt(20) == 0) leaf = ClassicTrees.block("leaves_apple").defaultBlockState().setValue(LeavesBlock.DISTANCE, 1);
                squareTree(x, y, z);
            } else if (roll == 0) {
                type = -1;
                noCritters = true;
                if (rand.nextInt(2) == 0) {
                    log = Blocks.GOLD_BLOCK.defaultBlockState(); leaf = Blocks.EMERALD_BLOCK.defaultBlockState(); step = Blocks.DIAMOND_BLOCK;
                } else {
                    log = Blocks.OBSIDIAN.defaultBlockState(); leaf = ClassicTrees.block("ruby_block").defaultBlockState();
                    step = ClassicTrees.block("amethyst_block");
                }
                squareTree(x, y, z);
            } else if (roll > 15) {
                circularTree(x, y, z);
            } else {
                roundTree(x, y, z);
            }
        }

        void grow(BlockPos pos) {
            type = rand.nextInt(4);
            noCritters = rand.nextInt(2) != 1;
            log = LOGS[type].defaultBlockState();
            leaf = LEAVES[type].defaultBlockState().setValue(LeavesBlock.PERSISTENT, true);
            step = Blocks.MOSSY_COBBLESTONE;
            int roll = rand.nextInt(100);
            int x = pos.getX(), y = pos.getY(), z = pos.getZ();
            if (roll >= 40) {
                if (type != 3 && rand.nextInt(10) == 1) leaf = ClassicTrees.block("leaves_apple").defaultBlockState().setValue(LeavesBlock.DISTANCE, 1);
                squareTree(x, y, z);
            } else if (roll >= 20) {
                roundTree(x, y, z);
            } else if (roll == 1) {
                type = -1;
                noCritters = true;
                if (rand.nextInt(2) == 0) {
                    log = Blocks.GOLD_BLOCK.defaultBlockState(); leaf = Blocks.EMERALD_BLOCK.defaultBlockState(); step = Blocks.DIAMOND_BLOCK;
                } else {
                    log = Blocks.OBSIDIAN.defaultBlockState(); leaf = ClassicTrees.block("ruby_block").defaultBlockState();
                    step = ClassicTrees.block("amethyst_block");
                }
                squareTree(x, y, z);
            } else {
                circularTree(x, y, z);
            }
        }

        // ---- block helpers ----
        private BlockPos at(int x, int y, int z) { return new BlockPos(x, y, z); }
        /** isBoringBlock: air, grass, cactus, flowers, leaves, snow, strawberries, apple leaves. */
        private boolean boring(int x, int y, int z) {
            BlockPos p = at(x, y, z);
            if (outside(p)) return false;
            BlockState s = level.getBlockState(p);
            return s.isAir() || s.is(Blocks.SHORT_GRASS) || s.is(Blocks.FERN) || s.is(Blocks.CACTUS) || s.is(Blocks.POPPY) || s.is(Blocks.DANDELION)
                || s.is(Blocks.OAK_LEAVES) || s.is(Blocks.SPRUCE_LEAVES) || s.is(Blocks.BIRCH_LEAVES) || s.is(Blocks.JUNGLE_LEAVES)
                || s.is(Blocks.SNOW) || s.is(ClassicTrees.block("strawberry_plant")) || s.is(ClassicTrees.block("leaves_apple"));
        }
        /** isBoringBaseBlock: anything but stone and bedrock. */
        private boolean boringBase(int x, int y, int z) {
            BlockPos p = at(x, y, z);
            if (outside(p)) return false;
            BlockState s = level.getBlockState(p);
            return s.isAir() || !s.is(Blocks.STONE) && !s.is(Blocks.BEDROCK);
        }
        private void set(int x, int y, int z, BlockState s) {
            BlockPos p = at(x, y, z);
            if (!outside(p)) level.setBlock(p, s, 2);
        }
        private boolean air(int x, int y, int z) { return !outside(at(x, y, z)) && level.isEmptyBlock(at(x, y, z)); }
        /** A downward pillar of wood under the base ring, up to 20 deep, until it meets stone. */
        private void root(int x, int y, int z) {
            if (!boringBase(x, y, z)) return;
            for (int j = 0; j < 20; j++) {
                if (y - j <= level.getMinY()) continue;
                if (!boringBase(x, y - j, z)) return;
                set(x, y - j, z, log);
            }
        }

        private void chest(int x, int y, int z, int picks) {
            set(x, y, z, Blocks.CHEST.defaultBlockState());
            if (!outside(at(x, y, z)) && level.getBlockEntity(at(x, y, z)) instanceof ChestBlockEntity chest)
                for (int i = 0; i < picks; i++) chest.setItem(rand.nextInt(chest.getContainerSize()), loot());
        }
        private record Loot(Item item, int min, int max, int weight) {}
        private static Loot[] table() {
            Item c = ClassicTrees.item("girlfriend_cage");
            return new Loot[]{
                new Loot(Items.ENDER_PEARL, 1, 2, 3), new Loot(Items.DIAMOND, 1, 5, 15), new Loot(Items.BLAZE_ROD, 1, 3, 10),
                new Loot(ClassicTrees.item("empty_cage"), 1, 10, 7), new Loot(c, 1, 2, 6), new Loot(Items.IRON_INGOT, 1, 10, 16),
                new Loot(Items.GOLD_INGOT, 1, 6, 16), new Loot(ClassicTrees.item("uranium_nugget"), 1, 6, 6),
                new Loot(ClassicTrees.item("titanium_nugget"), 1, 4, 6), new Loot(Items.BREAD, 1, 8, 20), new Loot(Items.APPLE, 1, 8, 20),
                new Loot(Items.COOKIE, 1, 16, 20), new Loot(Items.COOKED_BEEF, 1, 8, 20), new Loot(Items.COOKED_CHICKEN, 1, 8, 20),
                new Loot(Items.COOKED_COD, 1, 8, 20), new Loot(Items.COOKED_PORKCHOP, 1, 8, 20), new Loot(Items.PUMPKIN_PIE, 1, 4, 20),
                new Loot(Items.CARROT, 1, 16, 20), new Loot(Items.POTATO, 1, 16, 20), new Loot(ClassicTrees.item("sun_fish"), 1, 4, 6),
                new Loot(ClassicTrees.item("fire_fish"), 1, 8, 6), new Loot(ClassicTrees.item("popcorn_bag"), 1, 4, 16),
                new Loot(Items.IRON_PICKAXE, 1, 1, 20), new Loot(Items.IRON_SWORD, 1, 1, 20), new Loot(Items.DIAMOND_PICKAXE, 1, 1, 5),
                new Loot(Items.DIAMOND_SWORD, 1, 1, 5), new Loot(Items.BOW, 1, 1, 20), new Loot(Items.ARROW, 1, 64, 20),
                new Loot(ClassicTrees.item("ultimate_pickaxe"), 1, 1, 2), new Loot(ClassicTrees.item("ultimate_sword"), 1, 1, 1),
                new Loot(ClassicTrees.item("ultimate_fishing_rod"), 1, 1, 5), new Loot(Items.IRON_HELMET, 1, 1, 20),
                new Loot(Items.IRON_CHESTPLATE, 1, 1, 20), new Loot(Items.IRON_LEGGINGS, 1, 1, 20), new Loot(Items.IRON_BOOTS, 1, 1, 20),
                new Loot(Items.DIAMOND_HELMET, 1, 1, 5), new Loot(Items.DIAMOND_CHESTPLATE, 1, 1, 5), new Loot(Items.DIAMOND_LEGGINGS, 1, 1, 5),
                new Loot(Items.DIAMOND_BOOTS, 1, 1, 5), new Loot(Items.GOLDEN_APPLE, 1, 1, 5)};
        }
        private ItemStack loot() {
            Loot[] t = table();
            int total = 0;
            for (Loot l : t) if (l.item() != Items.AIR) total += l.weight();
            int r = rand.nextInt(total);
            for (Loot l : t) {
                if (l.item() == Items.AIR) continue;
                if ((r -= l.weight()) < 0) return new ItemStack(l.item(), l.min() + rand.nextInt(l.max() - l.min() + 1));
            }
            return ItemStack.EMPTY;
        }
        private void golem(int x, int y, int z) {
            if (outside(at(x, y, z))) return;
            var golem = net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getValue(net.minecraft.resources.Identifier.withDefaultNamespace("iron_golem"))
                .create(level.getLevel(), EntitySpawnReason.TRIGGERED);
            if (golem == null) return;
            golem.snapTo(x + 0.5, y + 1.01, z + 0.5, rand.nextFloat() * 360f, 0f);
            level.addFreshEntity(golem);
        }
        private void vines(int x, int y, int z, int side, int len) {
            if (!air(x, y, z)) return;
            BlockState vine = Blocks.VINE.defaultBlockState().setValue(switch (side) {
                case 1 -> VineBlock.SOUTH; case 2 -> VineBlock.WEST; case 4 -> VineBlock.NORTH; default -> VineBlock.EAST;
            }, true);
            set(x, y, z, vine);
            while (len-- > 0) {
                if (!air(x, --y, z)) return;
                set(x, y, z, vine);
            }
        }

        // ---- make_branch ----
        private void branch(int x, int y, int z, int width, int dirx, int dirz) {
            int current = width, lastBranch = 0, side = rand.nextInt(2) == 0 ? -1 : 1;
            int xacc = dirx, zacc = dirz;
            while (current >= 0) {
                int length = width * 3 + rand.nextInt(width + 3);
                for (int i = 0; i < length; i++) {
                    for (int j = -current; j <= current; j++) {
                        int rx = x + j * dirz + xacc, rz = z + j * dirx + zacc;
                        if (boring(rx, y, rz)) set(rx, y, rz, log);
                        if (i <= 0 || j != 0 || current < 3) continue;
                        if (type >= 0 && rand.nextInt(75) == 0 || type < 0 && rand.nextInt(50) == 0) {
                            if (!noCritters && air(rx, y + 1, rz)) chest(rx, y + 1, rz, 1 + rand.nextInt(8));
                            continue;
                        }
                        if (rand.nextInt(50) != 0 || noCritters || !air(rx, y + 1, rz) || !air(rx, y + 2, rz) || !air(rx, y + 3, rz)) continue;
                        golem(rx, y, rz);
                    }
                    if (current < 3 || width <= 1) {
                        int depth = 2 + rand.nextInt(2), lwidth = 2 + rand.nextInt(3);
                        for (int n = 0; n < depth; n++) {
                            int lw = current + lwidth - n;
                            if (current == 0 && length - i <= 2 && lw >= length - i) lw = length - i - 1;
                            if (lw < 0) lw = 0;
                            for (int j = -lw; j <= lw; j++) {
                                int rx = x + j * Math.abs(dirz) + xacc + dirx, rz = z + j * Math.abs(dirx) + zacc + dirz;
                                if (!boring(rx, y + n, rz)) continue;
                                if (type >= 0) {
                                    set(rx, y + n, rz, leaf);
                                    if (n != 0 || type != 3 || lw == 0 || j != lw && j != -lw || rand.nextInt(5) != 0) continue;
                                    if (dirx == 0) {
                                        if (j == lw) vines(rx + 1, y, rz, 2, rand.nextInt(10)); else vines(rx - 1, y, rz, 8, rand.nextInt(10));
                                    } else {
                                        if (j == lw) vines(rx, y, rz + 1, 4, rand.nextInt(10)); else vines(rx, y, rz - 1, 1, rand.nextInt(10));
                                    }
                                    continue;
                                }
                                BlockState local = leaf;
                                if (rand.nextInt(20) == 1) {
                                    if (rand.nextInt(3) != 0) local = Blocks.REDSTONE_BLOCK.defaultBlockState();
                                    else local = ClassicTrees.block(new String[]{"uranium_block", "titanium_block", "ruby_block", "amethyst_block"}[rand.nextInt(4)]).defaultBlockState();
                                }
                                set(rx, y + n, rz, local);
                            }
                        }
                    }
                    if (current > 0 && lastBranch > current && current != width && rand.nextInt(current + 1) == 0) {
                        int sx = dirx != 0 ? 0 : side, sz = dirx != 0 ? side : 0;
                        branch(x + xacc + current * sx, y, z + zacc + current * sz, current - 1, sx, sz);
                        lastBranch = 0;
                        side = side < 0 ? 1 : -1;
                    }
                    xacc += dirx;
                    zacc += dirz;
                    lastBranch++;
                }
                current--;
            }
        }

        // ---- MakeBigSquareTree ----
        private void squareTree(int x, int y, int z) {
            int r = RADIUS, height = r + rand.nextInt(r), width = r, base = r * 3;
            int last = -1, lastLast = -1;
            for (int i = -r; i <= r; i++) { root(x + i, y, z - r); root(x + i, y, z + r); root(x - r, y, z + i); root(x + r, y, z + i); }
            int cy = y, spiral = -width;
            BlockState stepState = step.defaultBlockState();
            while (width >= 0) {
                if (width != r) base = 0;
                for (int j = 0; j < height + base; j++) {
                    boolean floor = false;
                    for (int i = -width; i <= width; i++) {
                        if (boringBase(x + i, cy, z - width)) set(x + i, cy, z - width, log);
                        if (boringBase(x + i, cy, z + width)) set(x + i, cy, z + width, log);
                        if (boringBase(x - width, cy, z + i)) set(x - width, cy, z + i, log);
                        if (boringBase(x + width, cy, z + i)) set(x + width, cy, z + i, log);
                    }
                    if (width != 0 || j < height / 2) {
                        int loops = 1;
                        if (spiral == 0 && width >= 2 || spiral == width || spiral == width - 1 && j == height + base - 1) {
                            loops++;
                            if (spiral != 0 && width >= 3) loops++;
                            if (spiral == 0) floor = true;
                        }
                        for (int k = 0; k < loops; k++) {
                            for (int d = 1; d <= (width >= 3 ? 2 : 1); d++) {
                                if (boring(x - spiral, cy, z - width - d)) set(x - spiral, cy, z - width - d, stepState);
                                if (boring(x + spiral, cy, z + width + d)) set(x + spiral, cy, z + width + d, stepState);
                                if (boring(x - width - d, cy, z + spiral)) set(x - width - d, cy, z + spiral, stepState);
                                if (boring(x + width + d, cy, z - spiral)) set(x + width + d, cy, z - spiral, stepState);
                            }
                            if (loops != 1) spiral++;
                        }
                        if (floor) {
                            for (int m = -width; m <= width; m++) for (int n = -width; n <= width; n++) {
                                if (!boring(x + m, cy, z + n)) continue;
                                set(x + m, cy, z + n, log);
                                if (m != 0 || n != 0 || rand.nextInt(2) != 0 || noCritters || !air(x, cy + 1, z)) continue;
                                chest(x, cy + 1, z, r - width + rand.nextInt(10));
                            }
                        }
                    }
                    if (width != r) {
                        int next = rand.nextInt(4 + width);
                        while (next == last || next == lastLast) next = rand.nextInt(4 + width);
                        if (next < 4) { lastLast = last; last = next; }
                        switch (next) {
                            case 0 -> branch(x + width, cy, z, width, 1, 0);
                            case 1 -> branch(x - width, cy, z, width, -1, 0);
                            case 2 -> branch(x, cy, z + width, width, 0, 1);
                            case 3 -> branch(x, cy, z - width, width, 0, -1);
                            default -> { }
                        }
                    }
                    cy++;
                    if (!floor) spiral++;
                    if (spiral > width) spiral = -width;
                }
                if (Math.abs(spiral) > --width) spiral = -width;
                height += rand.nextInt(r);
            }
            if (boringBase(x, cy, z)) {
                set(x, cy, z, Blocks.EMERALD_BLOCK.defaultBlockState());
                set(x, cy + 1, z, Blocks.EMERALD_BLOCK.defaultBlockState());
                String royal = step == Blocks.DIAMOND_BLOCK ? "the_king" : step == ClassicTrees.block("amethyst_block") ? "the_queen" : null;
                if (royal != null) {
                    var type = Creatures.SPECIES.get(royal).type().get();
                    var boss = type.create(level.getLevel(), EntitySpawnReason.TRIGGERED);
                    if (boss != null) {
                        boss.snapTo(x, cy + 4, z, rand.nextFloat() * 360f, 0f);
                        if (level.addFreshEntity(boss)) {
                            if (boss instanceof TheKing king) king.guard(at(x, cy, z));
                            if (boss instanceof TheQueen queen) queen.guard(at(x, cy, z));
                        }
                    }
                }
            }
        }

        // ---- MakeBigCircularTree ----
        private void circularBranch(int angle, int len, int width, int sx, int sy, int sz, int twist) {
            int cur = angle;
            double cx = sx, cz = sz;
            for (double l = 0; l < len; l += 0.5) {
                cx += 0.5 * Math.sin(Math.toRadians(cur));
                cz += 0.5 * Math.cos(Math.toRadians(cur));
                double tw = width - width * l / len;
                for (double wd = 0; wd <= tw; wd += 0.5) {
                    BlockState id = wd < tw / 2 && tw >= 0.9 ? log : leaf;
                    for (int sign : new int[]{1, -1}) {
                        int ta = cur + 90 * sign;
                        if (ta > 360) ta -= 360;
                        if (ta < 0) ta += 360;
                        int wx = (int) (cx + wd * Math.sin(Math.toRadians(ta))), wz = (int) (cz + wd * Math.cos(Math.toRadians(ta)));
                        if (boring(wx, sy, wz)) set(wx, sy, wz, id);
                        if (id == log && boring(wx, sy + 1, wz)) set(wx, sy + 1, wz, leaf);
                    }
                }
                cur += twist;
                if (cur < 0) cur += 360;
                if (cur >= 360) cur -= 360;
            }
        }

        private void circularTree(int x, int y, int z) {
            double rad = RADIUS;
            int stepIndex = rand.nextInt(360), ibranch = 0;
            for (int i = 0; i < 360; i++)
                root(x + (int) (rad * Math.sin(Math.toRadians(i)) + 0.5), y, z + (int) (rad * Math.cos(Math.toRadians(i)) + 0.5));
            int cury = 1;
            BlockState stepState = step.defaultBlockState();
            while (rad > 0) {
                for (int i = 0; i < 360; i++) {
                    int cx = (int) (rad * Math.sin(Math.toRadians(i)) + 0.5), cz = (int) (rad * Math.cos(Math.toRadians(i)) + 0.5);
                    if (boringBase(x + cx, y + cury, z + cz)) set(x + cx, y + cury, z + cz, log);
                    if (i < stepIndex - 1 || i > stepIndex + 1 || rad <= 1) continue;
                    cx = (int) ((rad + 1.9) * Math.sin(Math.toRadians(i)) + 0.5);
                    cz = (int) ((rad + 1.9) * Math.cos(Math.toRadians(i)) + 0.5);
                    for (int m = -1; m <= 1; m++) for (int n = -1; n <= 1; n++)
                        if (boringBase(x + cx + m, y + cury, z + cz + n)) set(x + cx + m, y + cury, z + cz + n, stepState);
                }
                if (cury > (int) rad) {
                    ibranch += 80 + rand.nextInt(80);
                    if (ibranch > 360) ibranch -= 360;
                    int len = (int) (rad * 5) + rand.nextInt((int) rad + 2);
                    int cx = (int) (rad * Math.sin(Math.toRadians(ibranch)) + 0.5), cz = (int) (rad * Math.cos(Math.toRadians(ibranch)) + 0.5);
                    circularBranch(ibranch, len, (int) rad + 1, x + cx, y + cury, z + cz, rand.nextInt(2) * (rand.nextInt(2) == 0 ? -1 : 1));
                }
                if (cury % 6 == 0 && rad > 3) {
                    fillDisc(x + 0.0, y + cury, z + 0.0, rad, true);
                    if (rand.nextInt(2) == 0 && !noCritters && air(x, y + cury + 1, z)) chest(x, y + cury + 1, z, RADIUS - (int) rad + rand.nextInt(10));
                }
                stepIndex += 15 + (int) ((RADIUS - rad) * 3);
                if (stepIndex > 360) stepIndex -= 360;
                cury++;
                rad -= 0.01 * rand.nextInt(15);
                if (rad <= 0 && boringBase(x, y + cury, z)) set(x, y + cury, z, Blocks.DIAMOND_BLOCK.defaultBlockState());
            }
        }

        private void fillDisc(double fx, int y, double fz, double rad, boolean rounded) {
            for (double dr = rad - 0.25; dr > 0; dr -= 0.25)
                for (int i = 0; i < 360; i++) {
                    double dx = dr * Math.sin(Math.toRadians(i)) + (rounded ? 0.5 : 0), dz = dr * Math.cos(Math.toRadians(i)) + (rounded ? 0.5 : 0);
                    int px = (int) (fx + dx), pz = (int) (fz + dz);
                    if (boringBase(px, y, pz)) set(px, y, pz, log);
                }
        }

        // ---- MakeBigRoundTree ----
        private void roundTree(int inx, int y, int inz) {
            double rad = RADIUS;
            int ibranch = 0;
            float fx = inx + 0.5f, fz = inz + 0.5f;
            for (int i = 0; i < 360; i++)
                root((int) (fx + (float) (rad * Math.sin(Math.toRadians(i)))), y, (int) (fz + (float) (rad * Math.cos(Math.toRadians(i)))));
            int cury = 1;
            while (rad > 0) {
                for (int i = 0; i < 360; i++) {
                    int px = (int) (fx + (float) (rad * Math.sin(Math.toRadians(i)))), pz = (int) (fz + (float) (rad * Math.cos(Math.toRadians(i))));
                    if (boringBase(px, y + cury, pz)) set(px, y + cury, pz, log);
                }
                if (cury > (int) rad) {
                    ibranch += 80 + rand.nextInt(80);
                    if (ibranch > 360) ibranch -= 360;
                    int len = (int) (rad * 5) + rand.nextInt((int) rad + 2);
                    roundBranch(ibranch, len, fx + (float) (rad * Math.sin(Math.toRadians(ibranch))), y + cury,
                        fz + (float) (rad * Math.cos(Math.toRadians(ibranch))));
                }
                if (cury % 6 == 0 && rad > 3) fillDisc(fx, y + cury, fz, rad, false);
                cury++;
                rad -= 0.01 * rand.nextInt(15);
                if (rad <= 0 && boringBase((int) fx, y + cury, (int) fz)) set((int) fx, y + cury, (int) fz, Blocks.DIAMOND_BLOCK.defaultBlockState());
            }
        }

        private void roundBranch(int angle, int len, float sx, int sy, float sz) {
            int radius = len / 2, lastX = 0, lastZ = 0;
            float cx = (float) (sx + radius * Math.sin(Math.toRadians(angle))), cz = (float) (sz + radius * Math.cos(Math.toRadians(angle)));
            for (double dir = -3.1415926; dir < 3.1415926; dir += 0.06283185200000001)
                for (double h = 0.75; h < radius; h += 0.35f) {
                    int ix = (int) (cx + Math.cos(dir) * h), iz = (int) (cz + Math.sin(dir) * h);
                    if (ix == lastX && iz == lastZ) continue;
                    lastX = ix;
                    lastZ = iz;
                    if (boring(ix, sy, iz)) set(ix, sy, iz, radius - h < 2 ? leaf : log);
                }
        }
    }
}
