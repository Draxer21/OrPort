package port.orespawn;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

/**
 * WaterBall of OreSpawn 1.7.10 ("WaterDragon Charge"): spat by the Water Dragon or thrown by hand. 2 damage (5 to
 * creepers), puts out fire, leaves bubbles and a splash; one hit in ten drops a charge. Water dragons, attack squids
 * and players riding something are not hit.
 */
final class WaterBall extends ThrowableItemProjectile {
    WaterBall(EntityType<? extends WaterBall> type, Level level) { super(type, level); }
    WaterBall(LivingEntity owner, Level level) {
        super((EntityType) Creatures.WATER_BALL.get(), owner, level, new ItemStack(ClassicItems.WATER_BALL.get()));
    }

    @Override protected Item getDefaultItem() { return ClassicItems.WATER_BALL.get(); }

    @Override public void tick() {
        super.tick();
        if (level().isClientSide()) level().addParticle(ParticleTypes.SPLASH, getX(), getY(), getZ(), 0, 0, 0);
    }

    @Override protected void onHitEntity(EntityHitResult hit) {
        super.onHitEntity(hit);
        var target = hit.getEntity();
        if (!(level() instanceof ServerLevel server) || target == getOwner()) return;
        if (target instanceof WaterDragon || target instanceof AttackSquid || target instanceof Player p && p.isPassenger()) return;
        target.hurtServer(server, damageSources().thrown(this, getOwner()), target instanceof Creeper ? 5 : 2);
        if (random.nextInt(10) == 1) target.spawnAtLocation(server, new ItemStack(ClassicItems.WATER_BALL.get()));
        target.clearFire();
    }

    @Override protected void onHit(HitResult hit) {
        super.onHit(hit);
        if (level() instanceof ServerLevel server) {
            server.sendParticles(ParticleTypes.BUBBLE, getX(), getY(), getZ(), 8, 0.5, 0.5, 0.5, 0);
            server.sendParticles(ParticleTypes.SPLASH, getX(), getY(), getZ(), 8, 0.5, 0.5, 0.5, 0);
            playSound(SoundEvents.GENERIC_SPLASH, 0.5f, 1 + (random.nextFloat() - random.nextFloat()) * 0.5f);
            discard();
        }
    }
}
