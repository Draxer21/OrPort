package draxer.inventario.mixin;

import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(AbstractContainerMenu.class)
public interface MenuAccessor {
    @Invoker("addSlot") Slot inventario$addSlot(Slot slot);
    @Invoker("moveItemStackTo") boolean inventario$moveItemStackTo(ItemStack stack, int start, int end, boolean backwards);
}
