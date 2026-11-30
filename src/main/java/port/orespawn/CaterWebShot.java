package port.orespawn;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

final class CaterWebShot extends ThrowableItemProjectile {
    CaterWebShot(EntityType<? extends CaterWebShot> type, Level level) { super(type, level); }
    CaterWebShot(LivingEntity owner, Level level) {
        super((EntityType)Creatures.CATER_WEB.get(), owner, level, new ItemStack(Items.COBWEB));
    }

    @Override protected Item getDefaultItem() { return Items.COBWEB; }

    @Override protected void onHitEntity(EntityHitResult hit) {
        super.onHitEntity(hit);
        if (level() instanceof ServerLevel && hit.getEntity() instanceof LivingEntity target)
            target.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 100, 2), getOwner());
    }

    @Override protected void onHit(HitResult hit) {
        super.onHit(hit);
        if (!level().isClientSide()) discard();
    }
}
