package port.orespawn;

import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.InsideBlockEffectApplier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.CraftingMenu;
import net.minecraft.world.inventory.FurnaceMenu;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CraftingTableBlock;
import net.minecraft.world.level.block.FurnaceBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.FuelValues;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * Building and odd blocks of OreSpawn 1.7.10: Lava Foam (Nether), the Ender-Pearl and Eye-of-Ender blocks, Molenoid
 * dirt, the crystal workbench and furnace, Duct Tape, and the Sky Tree and Duplicator Tree woods.
 */
final class ClassicBlocks {
    private ClassicBlocks() {}

    private static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, "orespawn");
    static DeferredHolder<BlockEntityType<?>, BlockEntityType<CrystalFurnaceEntity>> CRYSTAL_FURNACE;

    static void register(IEventBus bus) {
        var items = OreSpawn.ITEMS;
        var blocks = OreSpawn.BLOCKS;
        // Lava Foam: stone-hard (5/5) and slippery (1.1); it shoves whatever stands in it out sideways.
        items.registerSimpleBlockItem(blocks.registerBlock("lava_foam", LavaFoam::new,
            p -> p.strength(5f, 5f).friction(1.1f).requiresCorrectToolForDrops()));
        // OreGenericEgg-based storage blocks (hardness 0.5, gravel sound).
        items.registerSimpleBlockItem(blocks.registerSimpleBlock("ender_pearl_block", p -> p.strength(0.5f, 1f).sound(SoundType.GRAVEL)));
        items.registerSimpleBlockItem(blocks.registerSimpleBlock("eye_of_ender_block", p -> p.strength(0.5f, 1f).sound(SoundType.GRAVEL)));
        items.registerSimpleBlockItem(blocks.registerBlock("molenoid_dirt", MoleDirt::new,
            p -> p.strength(0.6f).sound(SoundType.GRAVEL).randomTicks()));
        items.registerSimpleBlockItem(blocks.registerBlock("crystal_workbench", CrystalWorkbench::new,
            p -> p.strength(1f, 5f).sound(SoundType.WOOD)));
        var furnace = blocks.registerBlock("crystal_furnace", CrystalFurnace::new,
            p -> p.strength(2f, 10f).requiresCorrectToolForDrops().lightLevel(s -> s.getValue(FurnaceBlock.LIT) ? 13 : 0));
        items.registerSimpleBlockItem(furnace);
        CRYSTAL_FURNACE = BLOCK_ENTITIES.register("crystal_furnace",
            () -> new BlockEntityType<>(CrystalFurnaceEntity::new, Set.of(furnace.get())));
        var tape = blocks.registerBlock("duct_tape", DuctTape::new, p -> p.strength(0.5f).sound(SoundType.WOOL).noOcclusion());
        items.registerItem("duct_tape", p -> new BlockItem(tape.get(), p), p -> p.stacksTo(1));
        items.registerSimpleBlockItem(blocks.registerBlock("sky_tree_log", SkyTreeLog::new, p -> p.strength(0.2f).sound(SoundType.WOOD)));
        items.registerSimpleBlockItem(blocks.registerBlock("duplicator_log", DuplicatorLog::new,
            p -> p.strength(0.2f).sound(SoundType.WOOD).randomTicks()));
        BLOCK_ENTITIES.register(bus);
    }

    /** Lavafoam: red sparks and smoke; entities inside are pushed out of the side they are nearest, hurt if fast. */
    static final class LavaFoam extends Block {
        LavaFoam(Properties p) { super(p); }
        @Override public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
            if (random.nextInt(20) != 0) return;
            for (int i = 0; i < 6; i++) {
                double x = pos.getX() + random.nextFloat(), y = pos.getY() + random.nextFloat(), z = pos.getZ() + random.nextFloat();
                switch (i) {
                    case 0 -> { if (!level.getBlockState(pos.above()).canOcclude()) y = pos.getY() + 1.0625; else continue; }
                    case 1 -> { if (!level.getBlockState(pos.below()).canOcclude()) y = pos.getY() - 0.0625; else continue; }
                    case 2 -> { if (!level.getBlockState(pos.south()).canOcclude()) z = pos.getZ() + 1.0625; else continue; }
                    case 3 -> { if (!level.getBlockState(pos.north()).canOcclude()) z = pos.getZ() - 0.0625; else continue; }
                    case 4 -> { if (!level.getBlockState(pos.east()).canOcclude()) x = pos.getX() + 1.0625; else continue; }
                    default -> { if (!level.getBlockState(pos.west()).canOcclude()) x = pos.getX() - 0.0625; else continue; }
                }
                int which = random.nextInt(10);
                if (which == 1) level.addParticle(ParticleTypes.SMOKE, x, y, z, 0, 0, 0);
                if (which == 2) level.addParticle(DustParticleOptions.REDSTONE, x, y, z, 0, 0, 0);
            }
        }
        @Override protected void entityInside(BlockState state, Level level, BlockPos pos, Entity entity, InsideBlockEffectApplier effects, boolean intersects) {
            if (!(entity instanceof LivingEntity)) return;
            double d = Math.atan2(entity.getX() - (pos.getX() + 0.5), entity.getZ() - (pos.getZ() + 0.5));
            if (d < 0) d += Math.PI * 2;
            double q = Math.PI / 4, h = Math.PI / 2;
            Vec3 v = entity.getDeltaMovement();
            double mx = v.x, mz = v.z;
            if (d > h - q && d < h + q) { mx = 0.45; mz *= 1.35; }
            else if (d > Math.PI - q && d < Math.PI + q) { mz = -0.45; mx *= 1.35; }
            else if (d > Math.PI + h - q && d < Math.PI + h + q) { mx = -0.45; mz *= 1.35; }
            else { mz = 0.45; mx *= 1.35; }
            entity.setDeltaMovement(mx, v.y, mz);
            double speed = Math.sqrt(mx * mx + mz * mz);
            if (speed > 1 && level instanceof ServerLevel server) entity.hurtServer(server, server.damageSources().fall(), (float) speed);
        }
    }

    /** MoleDirtBlock: left by Molenoids; slows anything in it to 30% and crumbles on its first random tick. */
    static final class MoleDirt extends Block {
        private static final VoxelShape COLLISION = Block.box(0, 0, 0, 16, 14, 16);
        MoleDirt(Properties p) { super(p); }
        @Override protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) { return COLLISION; }
        @Override protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
            level.setBlock(pos, Blocks.AIR.defaultBlockState(), 2);
        }
        @Override protected void entityInside(BlockState state, Level level, BlockPos pos, Entity entity, InsideBlockEffectApplier effects, boolean intersects) {
            Vec3 v = entity.getDeltaMovement();
            entity.setDeltaMovement(v.x * 0.3, v.y, v.z * 0.3);
        }
    }

    /** Places 1 to 4 piles of Molenoid dirt around a target (Molenoid's ranged "attack"). */
    static void moleDirtAround(ServerLevel level, LivingEntity target, RandomSource random) {
        Block dirt = ClassicFood.block("molenoid_dirt");
        int n = 1 + random.nextInt(4);
        for (int k = 0; k < n; k++) {
            int x = (int) Math.floor(target.getX() + (random.nextFloat() - random.nextFloat()) * 2);
            int z = (int) Math.floor(target.getZ() + (random.nextFloat() - random.nextFloat()) * 2);
            for (int i = 4; i > -3; i--) {
                BlockPos at = new BlockPos(x, (int) Math.floor(target.getY()) + i + 1, z);
                if (!level.getBlockState(at).isAir() || level.getBlockState(at.below()).isAir()) continue;
                level.setBlock(at, dirt.defaultBlockState(), 3);
                break;
            }
        }
    }

    /** CrystalWorkbench: a crafting table made of crystal planks. */
    static final class CrystalWorkbench extends CraftingTableBlock {
        CrystalWorkbench(Properties p) { super(p); }
        @Override protected MenuProvider getMenuProvider(BlockState state, Level level, BlockPos pos) {
            return new SimpleMenuProvider((id, inventory, player) -> new CraftingMenu(id, inventory, ContainerLevelAccess.create(level, pos)) {
                @Override public boolean stillValid(Player p) {
                    return p.distanceToSqr(Vec3.atCenterOf(pos)) <= 64 && level.getBlockState(pos).is(CrystalWorkbench.this);
                }
            }, Component.translatable("container.crafting"));
        }
    }

    /** CrystalFurnace: a furnace of kyanite; crystal wood burns longer in it (log 800, planks 400). */
    static final class CrystalFurnace extends FurnaceBlock {
        CrystalFurnace(Properties p) { super(p); }
        @Override public BlockEntity newBlockEntity(BlockPos pos, BlockState state) { return new CrystalFurnaceEntity(pos, state); }
        @Override public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
            return createFurnaceTicker(level, type, CRYSTAL_FURNACE.get());
        }
        @Override protected void openContainer(Level level, BlockPos pos, Player player) {
            if (level.getBlockEntity(pos) instanceof CrystalFurnaceEntity furnace) player.openMenu(furnace);
        }
    }

    static final class CrystalFurnaceEntity extends AbstractFurnaceBlockEntity {
        CrystalFurnaceEntity(BlockPos pos, BlockState state) { super(CRYSTAL_FURNACE.get(), pos, state, RecipeType.SMELTING); }
        @Override protected Component getDefaultName() { return Component.translatable("block.orespawn.crystal_furnace"); }
        @Override protected AbstractContainerMenu createMenu(int id, Inventory inventory) { return new FurnaceMenu(id, inventory, this, this.dataAccess); }
        @Override protected int getBurnDuration(FuelValues fuel, ItemStack stack) {
            if (stack.is(ClassicFood.item("crystal_log"))) return 800;
            if (stack.is(ClassicFood.item("crystal_planks"))) return 400;
            return super.getBurnDuration(fuel, stack);
        }
    }

    /** BlockDuctTape: six strips; using it with a damaged tool or armor mends a sixth of its durability per strip. */
    static final class DuctTape extends Block {
        static final IntegerProperty USED = IntegerProperty.create("used", 0, 5);
        private static final VoxelShape[] SHAPES = new VoxelShape[6];
        static { for (int l = 0; l < 6; l++) SHAPES[l] = Block.box(1 + l * 2, 0, 1, 15, 4, 15); }
        DuctTape(Properties p) { super(p); registerDefaultState(stateDefinition.any().setValue(USED, 0)); }
        @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) { builder.add(USED); }
        @Override protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) { return SHAPES[state.getValue(USED)]; }
        @Override protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player,
                InteractionHand hand, BlockHitResult hit) {
            if (stack.getCount() != 1 || !stack.isDamageableItem() || stack.getDamageValue() <= 0) return InteractionResult.TRY_WITH_EMPTY_HAND;
            if (!level.isClientSide()) {
                int strip = Math.max(1, stack.getMaxDamage() / 6);
                stack.setDamageValue(Math.max(0, stack.getDamageValue() - strip));
                int used = state.getValue(USED) + 1;
                if (used >= 6) level.removeBlock(pos, false);
                else level.setBlock(pos, state.setValue(USED, used), 2);
            }
            return InteractionResult.SUCCESS;
        }
    }

    /** BlockSkyTreeLog: break one block and the whole connected tree comes down with it. */
    static final class SkyTreeLog extends Block {
        SkyTreeLog(Properties p) { super(p); }
        @Override public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
            if (level instanceof ServerLevel server) fell(server, pos, pos, 0);
            return super.playerWillDestroy(level, pos, state, player);
        }
        private void fell(ServerLevel level, BlockPos at, BlockPos from, int depth) {
            if (depth > 1000) return;
            for (int dx = -1; dx <= 1; dx++) for (int dy = -1; dy <= 1; dy++) for (int dz = -1; dz <= 1; dz++) {
                if (dx == 0 && dy == 0 && dz == 0) continue;
                BlockPos p = at.offset(dx, dy, dz);
                if (p.equals(from) || depth > 0 && Math.abs(p.getX() - from.getX()) <= 1 && Math.abs(p.getY() - from.getY()) <= 1
                    && Math.abs(p.getZ() - from.getZ()) <= 1) continue;
                if (!level.getBlockState(p).is(this)) continue;
                level.destroyBlock(p, true);
                fell(level, p, at, depth + 1);
            }
        }
    }

    /**
     * BlockDuplicatorLog: each random tick grows its little tree (three logs, an apple-leaf crown) and, once grown,
     * copies a block it finds next to the trunk into an empty spot around it.
     */
    static final class DuplicatorLog extends Block {
        DuplicatorLog(Properties p) { super(p); }
        private static boolean soil(BlockState s) { return s.is(Blocks.GRASS_BLOCK) || s.is(Blocks.DIRT) || s.is(Blocks.FARMLAND); }
        @Override protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
            if (!soil(level.getBlockState(pos.below()))) return;
            int x = pos.getX(), z = pos.getZ(), y = pos.getY() - 1;
            BlockState leaf = ClassicFood.block("leaves_apple").defaultBlockState().setValue(net.minecraft.world.level.block.LeavesBlock.DISTANCE, 1);
            for (int h = 2; h <= 3; h++) {
                if (!level.getBlockState(new BlockPos(x, y + h, z)).is(this)) { level.setBlock(new BlockPos(x, y + h, z), defaultBlockState(), 2); return; }
            }
            if (!level.getBlockState(new BlockPos(x, y + 4, z)).is(leaf.getBlock())) { level.setBlock(new BlockPos(x, y + 4, z), leaf, 2); return; }
            for (int i = -1; i <= 1; i++) for (int j = -1; j <= 1; j++) {
                BlockPos p = new BlockPos(x + i, y + 3, z + j);
                if ((i != 0 || j != 0) && !level.getBlockState(p).is(leaf.getBlock())) { level.setBlock(p, leaf, 2); return; }
            }
            for (int tries = 0; tries < 20; tries++) {
                BlockPos src = new BlockPos(x + random.nextInt(5) - 2, y + 1, z + random.nextInt(5) - 2);
                BlockState copy = level.getBlockState(src);
                if (copy.isAir() || copy.is(this) || copy.hasBlockEntity()) continue;
                for (int k = 0; k < 20; k++) {
                    BlockPos dst = new BlockPos(x + random.nextInt(5) - 2, y + 1, z + random.nextInt(5) - 2);
                    if (!level.getBlockState(dst).isAir()) continue;
                    level.setBlock(dst, copy, 2);
                    return;
                }
                return;
            }
        }
    }
}
