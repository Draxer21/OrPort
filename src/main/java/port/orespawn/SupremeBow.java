package port.orespawn;

import java.util.function.Consumer;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.Level;

/**
 * Supreme Bow (not in the classic mod): shoots normal arrows that hit like the giant swords, about 100 damage at
 * full pull (base damage 33.5 x arrow speed 3), and pierce armor (#orespawn:armor_piercing).
 */
final class SupremeBow extends BowItem {
    static final double BASE_DAMAGE = 33.5;
    SupremeBow(Properties properties) { super(properties); }

    @Override protected Projectile createProjectile(Level level, LivingEntity shooter, ItemStack weapon, ItemStack ammo, boolean crit) {
        Projectile projectile = super.createProjectile(level, shooter, weapon, ammo, crit);
        if (projectile instanceof AbstractArrow arrow) arrow.setBaseDamage(BASE_DAMAGE);
        return projectile;
    }

    @Override public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay display,
            Consumer<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, context, display, tooltip, flag);
        tooltip.accept(Component.translatable("tooltip.orespawn.supreme_bow").withStyle(ChatFormatting.GRAY));
    }
}
