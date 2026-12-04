package draxer.inventario.mixin;

import net.minecraft.client.gui.screens.inventory.AbstractRecipeBookScreen;
import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(AbstractRecipeBookScreen.class)
public interface RecipeBookScreenAccessor {
    @Accessor("recipeBookComponent") RecipeBookComponent<?> inventario$recipeBook();
    /** Same as pressing the recipe book button (used by TestHook). */
    @Invoker("onRecipeBookButtonClick") void inventario$toggleRecipeBook();
}
