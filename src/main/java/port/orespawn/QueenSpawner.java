package port.orespawn;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

final class QueenSpawner extends Block {
   private static final VoxelShape SHAPE = net.minecraft.world.phys.shapes.Shapes.box(0.125, 0.0, 0.125, 0.875, 1.0, 0.875);

   QueenSpawner(Properties var1) {
      super(var1);
   }

   protected VoxelShape getShape(BlockState var1, BlockGetter var2, BlockPos var3, CollisionContext var4) {
      return SHAPE;
   }

   protected void onPlace(BlockState var1, Level var2, BlockPos var3, BlockState var4, boolean var5) {
      super.onPlace(var1, var2, var3, var4, var5);
      if (var2 instanceof ServerLevel var6 && !var4.is(this)) {
         var6.scheduleTick(var3, this, 100);
      }
   }

   protected void tick(BlockState var1, ServerLevel var2, BlockPos var3, RandomSource var4) {
      if (var2.getBlockState(var3).is(this)) {
         if (this.spawnQueen(var2, var3, var4)) {
            var2.removeBlock(var3, false);
         }
      }
   }

   private boolean spawnQueen(ServerLevel var1, BlockPos var2, RandomSource var3) {
      EntityType var4 = (EntityType)Creatures.SPECIES.get("the_queen").type().get();
      Creatures.Creature var5 = (Creatures.Creature)var4.create(var1, EntitySpawnReason.TRIGGERED);
      if (var5 == null) {
         return false;
      } else {
         var5.snapTo(var2.getX() + 0.5, var2.getY() + 8, var2.getZ() + 0.5, var3.nextFloat() * 360.0F, 0.0F);
         if (var1.addFreshEntity(var5)) {
            ((TheQueen)var5).guard(var2);
            return true;
         } else {
            return false;
         }
      }
   }

   public BlockState playerWillDestroy(Level var1, BlockPos var2, BlockState var3, Player var4) {
      if (var1 instanceof ServerLevel var5) {
         this.spawnQueen(var5, var2, var5.getRandom());
      }

      return super.playerWillDestroy(var1, var2, var3, var4);
   }
}
