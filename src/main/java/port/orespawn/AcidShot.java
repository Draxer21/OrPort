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

final class AcidShot extends ThrowableItemProjectile {
    AcidShot(EntityType<? extends AcidShot> type, Level level) { super(type, level); }
    AcidShot(LivingEntity owner, Level level) {
        super((EntityType)Creatures.ACID_SHOT.get(), owner, level, new ItemStack(Items.SLIME_BALL));
    }
    @Override protected Item getDefaultItem() { return Items.SLIME_BALL; }
    @Override protected void onHitEntity(EntityHitResult hit) {
        super.onHitEntity(hit);
        if (level() instanceof ServerLevel server && hit.getEntity() instanceof LivingEntity target
                && target != getOwner() && !(target instanceof JumpyBug) && !(target instanceof SpitBug)) {
            target.hurtServer(server, damageSources().thrown(this, getOwner()), 4);
            target.addEffect(new MobEffectInstance(MobEffects.POISON, 80), getOwner());
        }
    }
    @Override protected void onHit(HitResult hit) {
        super.onHit(hit);
        if (!level().isClientSide()) discard();
    }
}
