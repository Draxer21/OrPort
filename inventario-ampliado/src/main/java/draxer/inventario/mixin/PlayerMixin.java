package draxer.inventario.mixin;

import draxer.inventario.Inventario;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** On death the extra cells drop together with the inventory (only when keepInventory is off). */
@Mixin(Player.class)
public abstract class PlayerMixin {
    @Inject(method = "dropEquipment", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Inventory;dropAll()V"))
    private void inventario$dropExtra(ServerLevel level, CallbackInfo ci) {
        Inventario.dropAll((Player) (Object) this);
    }
}
