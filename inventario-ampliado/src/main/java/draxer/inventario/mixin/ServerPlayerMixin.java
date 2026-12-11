package draxer.inventario.mixin;

import draxer.inventario.Inventario;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.inventory.AbstractContainerMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Server side of the extra cells in other menus: added right before the menu starts syncing to the client,
 * which builds the same slots in ContainerScreenMixin while it opens the screen (same packet handler, earlier).
 */
@Mixin(ServerPlayer.class)
public abstract class ServerPlayerMixin {
    @Inject(method = "initMenu", at = @At("HEAD"))
    private void inventario$extraCells(AbstractContainerMenu menu, CallbackInfo ci) {
        var self = (ServerPlayer) (Object) this;
        if (Inventario.eligible(menu, self.getInventory()))
            Inventario.addSlots(self, ((MenuAccessor) menu)::inventario$addSlot);
    }
}
