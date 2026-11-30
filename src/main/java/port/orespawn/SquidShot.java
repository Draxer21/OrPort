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
import net.minecraft.world.phys.Vec3;

final class SquidShot extends ThrowableItemProjectile {
   SquidShot(EntityType<? extends SquidShot> var1, Level var2) {
      super(var1, var2);
   }

   SquidShot(LivingEntity var1, Level var2, ItemStack var3) {
      super((EntityType)Creatures.SQUID_SHOT.get(), var1, var2, var3);
   }

   protected Item getDefaultItem() {
      return Items.SNOWBALL;
   }

   protected void onHitEntity(EntityHitResult var1) {
      super.onHitEntity(var1);
      if (this.level() instanceof ServerLevel && var1.getEntity() instanceof LivingEntity var2) {
         boolean var5 = this.getItem().is(Items.INK_SAC);
         if (var2.hurtServer((ServerLevel)this.level(), this.damageSources().thrown(this, this.getOwner()), var5 ? 3.0F : 5.0F)) {
            if (var5) {
               var2.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 80), this.getOwner());
            } else {
               Vec3 var4 = var2.position().subtract(this.position()).multiply(1.0, 0.0, 1.0).normalize();
               var2.push(var4.x * 0.6, 0.25, var4.z * 0.6);
            }
         }
      }
   }

   protected void onHit(HitResult var1) {
      super.onHit(var1);
      if (!this.level().isClientSide()) {
         this.discard();
      }
   }
}
