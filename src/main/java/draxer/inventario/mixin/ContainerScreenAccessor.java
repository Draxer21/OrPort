package draxer.inventario.mixin;

import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

/** Used by TestHook to shift-click a cell like the player would. */
@Mixin(AbstractContainerScreen.class)
public interface ContainerScreenAccessor {
    @Invoker("slotClicked") void inventario$slotClicked(Slot slot, int index, int button, ContainerInput input);
}
