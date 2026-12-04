package draxer.inventario.mixin;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

/**
 * The creative inventory syncs every slot it changes with its own packet, and vanilla only accepts the 45 slots of the
 * player's inventory menu. Let the extra cells (which come after them in that menu) through too.
 */
@Mixin(ServerGamePacketListenerImpl.class)
public abstract class CreativeSlotPacketMixin {
    @Shadow public ServerPlayer player;

    @ModifyConstant(method = "handleSetCreativeModeSlot", constant = @Constant(intValue = 45))
    private int inventario$lastSlot(int vanilla) {
        return Math.max(vanilla, player.inventoryMenu.slots.size() - 1);
    }
}
