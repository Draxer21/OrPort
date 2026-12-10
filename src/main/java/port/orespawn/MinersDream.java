package port.orespawn;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Miner's Dream (ItemMinersDream of 1.7.10). Used on a block in line with the player (same column on one axis), it
 * blasts a tunnel 64 blocks long, 11 wide and 5 tall starting at that block, at the player's feet height. Stone, dirt,
 * gravel, netherrack, end stone, crystal stone, water and lava are removed; ores and everything else stay in the walls.
 * Loose or liquid blocks right above the tunnel become a cobblestone ceiling (crystal stone in the Crystal dimension),
 * unless the whole row above is open air. Every 5 blocks along the centre line a torch goes on stone-like floor.
 */
final class MinersDream extends Item {
    static final int HEIGHT = 5, HALF_WIDTH = 5, LENGTH = 64, TORCH_SPACING = 5;

    MinersDream(Properties properties) { super(properties); }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        var player = context.getPlayer();
        if (player == null) return InteractionResult.PASS;
        BlockPos clicked = context.getClickedPos(), feet = player.blockPosition();
        int dx = Integer.signum(clicked.getX() - feet.getX()), dz = Integer.signum(clicked.getZ() - feet.getZ());
        // Only straight along X or Z, like the classic: the clicked block must share one coordinate with the player.
        if ((dx == 0) == (dz == 0)) return InteractionResult.PASS;
        var level = context.getLevel();
        level.playSound(player, player.getX(), player.getY(), player.getZ(), SoundEvents.GENERIC_EXPLODE.value(), SoundSource.PLAYERS, 1, 1.5f);
        if (!(level instanceof ServerLevel server)) return InteractionResult.SUCCESS;
        dig(server, clicked.getX(), feet.getY(), clicked.getZ(), dx, dz);
        if (!player.getAbilities().instabuild) context.getItemInHand().shrink(1);
        return InteractionResult.SUCCESS;
    }

    static void dig(ServerLevel level, int ox, int oy, int oz, int dx, int dz) {
        boolean crystal = level.dimension().equals(Termite.CRYSTAL);
        BlockState ceiling = crystal ? block("crystal_stone").defaultBlockState() : Blocks.COBBLESTONE.defaultBlockState();
        var air = Blocks.AIR.defaultBlockState();
        for (int h = 0; h < HEIGHT; h++) {
            for (int d = 0; d < LENGTH; d++) {
                int covered = 0;
                for (int w = -HALF_WIDTH; w <= HALF_WIDTH; w++) {
                    var pos = new BlockPos(ox + d * dx + w * dz, oy + h, oz + d * dz + w * dx);
                    if (clears(level.getBlockState(pos))) level.setBlock(pos, air, Block.UPDATE_CLIENTS);
                    if (h == HEIGHT - 1) {
                        var above = pos.above();
                        var state = level.getBlockState(above);
                        if (!state.isAir()) covered++;
                        if (state.isAir() || loose(state)) level.setBlock(above, ceiling, Block.UPDATE_CLIENTS);
                    }
                }
                // Nothing at all above this row: it was open sky, so the ceiling just placed comes back off.
                if (h == HEIGHT - 1 && covered == 0)
                    for (int w = -HALF_WIDTH; w <= HALF_WIDTH; w++)
                        level.setBlock(new BlockPos(ox + d * dx + w * dz, oy + h + 1, oz + d * dz + w * dx), air, Block.UPDATE_CLIENTS);
            }
        }
        var torch = block("extreme_torch").defaultBlockState(); // the classic used its crystal torch on crystal stone
        for (int d = 0; d < LENGTH; d += TORCH_SPACING) {
            var pos = new BlockPos(ox + d * dx, oy, oz + d * dz);
            var floor = level.getBlockState(pos.below());
            boolean solid = clears(floor) && floor.getFluidState().isEmpty() || floor.is(Blocks.BEDROCK);
            if (solid && level.isEmptyBlock(pos))
                level.setBlock(pos, torch, Block.UPDATE_CLIENTS);
        }
    }

    /** What the blast removes: plain stone of every kind, dirt, gravel, netherrack, end stone, crystal stone, water, lava. */
    private static boolean clears(BlockState state) {
        return state.is(BlockTags.BASE_STONE_OVERWORLD) || state.is(Blocks.STONE) || state.is(Blocks.DIRT) || state.is(Blocks.GRAVEL)
            || state.is(Blocks.NETHERRACK) || state.is(Blocks.END_STONE) || state.is(block("crystal_stone"))
            || state.is(Blocks.WATER) || state.is(Blocks.LAVA);
    }

    /** Ceiling blocks that would fall or flow into the tunnel. */
    private static boolean loose(BlockState state) {
        return state.is(Blocks.GRAVEL) || state.is(Blocks.SAND) || state.is(Blocks.RED_SAND) || state.is(Blocks.WATER) || state.is(Blocks.LAVA);
    }

    private static Block block(String id) {
        return BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath("orespawn", id));
    }
}
