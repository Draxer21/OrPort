package port.orespawn;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.FurnaceBlock;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.state.BlockState;

/**
 * The instant builders of OreSpawn 1.7.10: Stairs going Up/Down and the Insta-Bridge (StepUp, StepDown, StepAccross),
 * the Instant Survival Shelter and Garden, the five Zoo Cages, and the Nether Tracker.
 */
final class InstantBuilds {
    private InstantBuilds() {}

    static void register() {
        var items = OreSpawn.ITEMS;
        items.registerItem("step_up", p -> new Steps(p, 1), p -> p.stacksTo(16));
        items.registerItem("step_down", p -> new Steps(p, -1), p -> p.stacksTo(16));
        items.registerItem("step_across", p -> new Steps(p, 0), p -> p.stacksTo(16));
        items.registerItem("instant_shelter", Shelter::new, p -> p.stacksTo(16));
        items.registerItem("instant_garden", Garden::new, p -> p.stacksTo(16));
        int[] sizes = {3, 5, 9, 13, 17};
        String[] ids = {"zoo_cage_2", "zoo_cage_4", "zoo_cage_6", "zoo_cage_8", "zoo_cage_10"};
        for (int i = 0; i < sizes.length; i++) {
            int size = sizes[i];
            items.registerItem(ids[i], p -> new ZooCage(p, size), p -> p.stacksTo(16));
        }
        items.registerItem("nether_tracker", NetherTracker::new,
            p -> p.stacksTo(1).durability(3000).component(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true));
    }

    private static void boom(ServerLevel level, Player player, double x, double y, double z) {
        level.playSound(null, player.blockPosition(), SoundEvents.GENERIC_EXPLODE.value(), SoundSource.PLAYERS, 1f, 1.5f);
        level.sendParticles(ParticleTypes.LARGE_SMOKE, x, y, z, 6, 0.5, 0.5, 0.5, 0);
        level.sendParticles(ParticleTypes.EXPLOSION, x, y, z, 6, 0.5, 0.5, 0.5, 0);
        level.sendParticles(DustParticleOptions.REDSTONE, x, y, z, 6, 0.5, 0.5, 0.5, 0);
    }
    private static void spend(UseOnContext context) {
        Player player = context.getPlayer();
        if (player == null || !player.getAbilities().instabuild) context.getItemInHand().shrink(1);
    }
    private static void set(Level level, int x, int y, int z, BlockState state, int flags) {
        BlockPos p = new BlockPos(x, y, z);
        if (!level.isOutsideBuildHeight(p)) level.setBlock(p, state, flags);
    }

    /** StepUp/StepDown/StepAccross: 32 cobblestone steps in the facing direction (8 ways), an extreme torch every 8. */
    static final class Steps extends Item {
        final int rise;
        Steps(Properties p, int rise) { super(p); this.rise = rise; }
        @Override public InteractionResult useOn(UseOnContext context) {
            Player player = context.getPlayer();
            if (player == null) return InteractionResult.PASS;
            int[][] dirs = {{0, 1}, {-1, 1}, {-1, 0}, {-1, -1}, {0, -1}, {1, -1}, {1, 0}, {1, 1}};
            int[] d = dirs[(int) (Mth.positiveModulo(player.getYHeadRot() + 22.5f, 360f) / 45f) & 7];
            BlockPos c = context.getClickedPos();
            int x = c.getX(), y = c.getY() + 1, z = c.getZ();
            Level level = context.getLevel();
            if (level instanceof ServerLevel server) {
                boom(server, player, x + 0.5, y + 1.5, z + 0.5);
                BlockState cobble = Blocks.COBBLESTONE.defaultBlockState();
                Block torch = ClassicFood.block("extreme_torch");
                for (int k = 1; k < 33; k++) {
                    int sy = rise > 0 ? y + k - 1 : rise < 0 ? y - k - 1 : y - 1;
                    BlockPos step = new BlockPos(x + k * d[0], sy, z + k * d[1]);
                    if (level.isOutsideBuildHeight(step) || !level.getBlockState(step).isAir()) break;
                    level.setBlock(step, cobble, 2);
                    if ((k - 1) % 8 == 0 && level.getBlockState(step.above()).isAir()) level.setBlock(step.above(), torch.defaultBlockState(), 2);
                }
                spend(context);
            }
            return InteractionResult.SUCCESS;
        }
    }

    /** Direction from the player to a block clicked in line with them, or null (the classic needed it straight ahead). */
    private static int[] lineDir(UseOnContext context) {
        Player player = context.getPlayer();
        if (player == null) return null;
        BlockPos c = context.getClickedPos();
        int px = Mth.floor(player.getX()), pz = Mth.floor(player.getZ());
        if (c.getX() != px && c.getZ() != pz) return null;
        int dx = Integer.signum(c.getX() - px), dz = Integer.signum(c.getZ() - pz);
        if (dx == 0 && dz == 0 || dx != 0 && dz != 0) return null;
        return new int[]{dx, dz, px, Mth.floor(player.getY()), pz};
    }

    /** InstantShelter: a 7x7 cobble-floored plank hut with glass windows, door gap, furnace, workbench and a full chest. */
    static final class Shelter extends Item {
        Shelter(Properties p) { super(p); }
        @Override public InteractionResult useOn(UseOnContext context) {
            int[] d = lineDir(context);
            if (d == null) return InteractionResult.PASS;
            Level level = context.getLevel();
            if (!(level instanceof ServerLevel server)) return InteractionResult.SUCCESS;
            int dx = d[0], dz = d[1], x = d[2], y = d[3] - 1, z = d[4];
            boom(server, context.getPlayer(), x + 0.5, y + 2, z + 0.5);
            int w = 3, l = 3, h = 3;
            for (int i = -w; i <= w; i++) for (int j = -l; j <= l; j++) for (int k = 0; k <= h + 1; k++) {
                BlockState s;
                if (k == h + 1) s = Blocks.OAK_PLANKS.defaultBlockState();
                else if (k == 0) s = Blocks.COBBLESTONE.defaultBlockState();
                else if (i == w || j == l || i == -w || j == -l) {
                    if (k == h) s = Blocks.GLASS.defaultBlockState();
                    else if ((k == 1 || k == 2) && i == dx * w && j == dz * l) s = Blocks.AIR.defaultBlockState();
                    else s = Blocks.OAK_PLANKS.defaultBlockState();
                } else s = Blocks.AIR.defaultBlockState();
                set(level, x + i, y + k, z + j, s, 3);
            }
            // The classic metadata 2..5: facing back towards the door.
            Direction facing = dx < 0 ? Direction.SOUTH : dx > 0 ? Direction.NORTH : dz < 0 ? Direction.EAST : Direction.WEST;
            int j = l - 1, k = 1;
            set(level, x + 2 * dx + j * dz, y + k, z + 2 * dz + j * dx, Blocks.FURNACE.defaultBlockState().setValue(FurnaceBlock.FACING, facing), 3);
            set(level, x + dx + j * dz, y + k, z + dz + j * dx, Blocks.CRAFTING_TABLE.defaultBlockState(), 3);
            BlockPos chestPos = new BlockPos(x + j * dz, y + k, z + j * dx);
            level.setBlock(chestPos, Blocks.CHEST.defaultBlockState().setValue(ChestBlock.FACING, facing), 3);
            if (level.getBlockEntity(chestPos) instanceof ChestBlockEntity chest) {
                ItemStack[] stuff = {new ItemStack(Items.COMPASS), new ItemStack(Items.MAP), new ItemStack(Items.PORKCHOP, 8),
                    new ItemStack(Items.TORCH, 32), new ItemStack(Items.COAL, 16), new ItemStack(BuiltInRegistries.ITEM.getValue(Identifier.withDefaultNamespace("red_bed"))), new ItemStack(BuiltInRegistries.ITEM.getValue(Identifier.withDefaultNamespace("red_bed"))),
                    new ItemStack(Items.OAK_DOOR), new ItemStack(Items.IRON_PICKAXE), new ItemStack(Items.IRON_SWORD),
                    new ItemStack(Items.IRON_AXE), new ItemStack(Items.BUCKET), new ItemStack(ClassicFood.item("salt_ore"), 4),
                    new ItemStack(Items.CHEST)};
                for (int s = 0; s < stuff.length; s++) chest.setItem(s, stuff[s]);
            }
            spend(context);
            return InteractionResult.SUCCESS;
        }
    }

    /** InstantGarden: an 18-long, 15-wide grass field with rows of crops on farmland, three water channels and cane. */
    static final class Garden extends Item {
        Garden(Properties p) { super(p); }
        @Override public InteractionResult useOn(UseOnContext context) {
            int[] d = lineDir(context);
            if (d == null) return InteractionResult.PASS;
            Level level = context.getLevel();
            if (!(level instanceof ServerLevel server)) return InteractionResult.SUCCESS;
            int dx = d[0], dz = d[1];
            BlockPos c = context.getClickedPos();
            int x = c.getX(), y = d[3], z = c.getZ();
            boom(server, context.getPlayer(), x + 0.5, y + 1, z + 0.5);
            int height = 10, width = 7, length = 18;
            for (int i = 0; i < height; i++) for (int k = 0; k < length; k++) for (int j = -width; j <= width; j++) {
                int bx = x + k * dx + j * dz, bz = z + k * dz + j * dx;
                set(level, bx, y + i, bz, Blocks.AIR.defaultBlockState(), 2);
                if (i == 0) set(level, bx, y - 1, bz, Blocks.GRASS_BLOCK.defaultBlockState(), 2);
            }
            BlockState farmland = Blocks.FARMLAND.defaultBlockState(), water = Blocks.WATER.defaultBlockState(), cobble = Blocks.COBBLESTONE.defaultBlockState();
            for (int k = 1; k < length - 1; k++) {
                int i = 0;
                for (int j = -width; j <= width; j++, i++) {
                    int bx = x + k * dx + j * dz, bz = z + k * dz + j * dx;
                    switch (i) {
                        case 4, 8, 12 -> { set(level, bx, y - 1, bz, water, 2); set(level, bx, y - 2, bz, cobble, 2); }
                        case 11 -> { set(level, bx, y - 2, bz, cobble, 2); set(level, bx, y - 1, bz, Blocks.SAND.defaultBlockState(), 2);
                                     set(level, bx, y, bz, Blocks.SUGAR_CANE.defaultBlockState(), 2); }
                        case 1, 2, 3, 5, 6, 7, 9, 10, 13 -> {
                            set(level, bx, y - 1, bz, farmland, 2);
                            Block crop = switch (i) {
                                case 1 -> ClassicFood.block("radish_plant");
                                case 2 -> ClassicFood.block("lettuce_0");
                                case 3 -> Blocks.CARROTS;
                                case 5 -> Blocks.POTATOES;
                                case 6 -> Blocks.WHEAT;
                                case 7 -> ClassicFood.block("tomato_0");
                                case 9 -> ClassicFood.block("corn_plant");
                                case 10 -> ClassicFood.block("strawberry_plant");
                                default -> Blocks.MELON_STEM;
                            };
                            set(level, bx, y, bz, crop.defaultBlockState(), 2);
                        }
                        default -> { }
                    }
                }
            }
            spend(context);
            return InteractionResult.SUCCESS;
        }
    }

    /** ZooCage: a glass box with a quartz floor and roof built around the player (inside 3 to 17 wide). */
    static final class ZooCage extends Item {
        final int size;
        ZooCage(Properties p, int size) { super(p); this.size = size; }
        @Override public InteractionResult useOn(UseOnContext context) {
            Player player = context.getPlayer();
            if (player == null) return InteractionResult.PASS;
            Level level = context.getLevel();
            if (!(level instanceof ServerLevel server)) return InteractionResult.SUCCESS;
            int x = Mth.floor(player.getX()), y = Mth.floor(player.getY()) - 1, z = Mth.floor(player.getZ());
            boom(server, player, x + 0.5, y + 1, z + 0.5);
            int w = size / 2 + 1;
            for (int i = -w; i <= w; i++) for (int j = -w; j <= w; j++) for (int k = 0; k <= w + 1; k++) {
                BlockState s = k == 0 || k == w + 1 ? Blocks.QUARTZ_BLOCK.defaultBlockState()
                    : i == w || j == w || i == -w || j == -w ? Blocks.GLASS.defaultBlockState() : Blocks.AIR.defaultBlockState();
                set(level, x + i, y + k, z + j, s, 3);
            }
            spend(context);
            return InteractionResult.SUCCESS;
        }
    }

    /** ItemNetherLost: held in the Nether, the netherrack under your feet turns into quartz, leaving a trail home. */
    static final class NetherTracker extends Item {
        NetherTracker(Properties p) { super(p); }
        @Override public void inventoryTick(ItemStack stack, ServerLevel level, Entity entity, EquipmentSlot slot) {
            if (slot != EquipmentSlot.MAINHAND || !(entity instanceof Player player) || level.dimension() != Level.NETHER) return;
            BlockPos below = BlockPos.containing(player.getX(), player.getY() - 1, player.getZ());
            if (level.getBlockState(below).is(Blocks.NETHERRACK)) level.setBlock(below, Blocks.QUARTZ_BLOCK.defaultBlockState(), 3);
        }
    }
}
