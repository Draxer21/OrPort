package draxer.inventario.mixin;

import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

/** Slot positions are final in vanilla; the extra cells are placed after the screen knows its size (Panels#arrange). */
@Mixin(Slot.class)
public interface SlotAccessor {
    @Mutable @Accessor("x") void inventario$setX(int x);
    @Mutable @Accessor("y") void inventario$setY(int y);
}
