package port.orespawn;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

/**
 * Space Mobzilla's rocks. As a shield asteroid it circles its owner and breaks after a few hits (melee or arrows); while
 * any is left the boss takes far less damage. As a meteor it falls on a marked spot and explodes.
 */
final class CosmicAsteroid extends ThrowableItemProjectile {
    static final int SHIELD_HITS = 3;
    private int slot, slots = 1, hitsLeft = SHIELD_HITS, touchCooldown;

    CosmicAsteroid(EntityType<? extends CosmicAsteroid> type, Level level) { super(type, level); }

    static CosmicAsteroid shield(SpaceMobzilla owner, ServerLevel level, int slot, int slots) {
        CosmicAsteroid rock = new CosmicAsteroid((EntityType) Creatures.ASTEROID.get(), level);
        rock.setItem(new ItemStack(Items.CRYING_OBSIDIAN));
        rock.setOwner(owner);
        rock.slot = slot;
        rock.slots = slots;
        rock.setPos(rock.orbit(owner));
        return rock;
    }

    static CosmicAsteroid meteor(SpaceMobzilla owner, ServerLevel level, Vec3 target) {
        CosmicAsteroid rock = new CosmicAsteroid((EntityType) Creatures.ASTEROID.get(), level);
        rock.setItem(new ItemStack(Items.MAGMA_BLOCK));
        rock.setOwner(owner);
        rock.setPos(target.x + (level.getRandom().nextDouble() - 0.5) * 6, target.y + 36, target.z + (level.getRandom().nextDouble() - 0.5) * 6);
        rock.setDeltaMovement(target.subtract(rock.position()).normalize().scale(1.6));
        return rock;
    }

    /** Told apart by the rock shown, which is synced and saved, so clients and reloaded worlds agree. */
    boolean isMeteor() { return getItem().is(Items.MAGMA_BLOCK); }

    @Override protected Item getDefaultItem() { return Items.CRYING_OBSIDIAN; }
    @Override protected double getDefaultGravity() { return isMeteor() ? 0.03 : 0; }

    /** Where this shield rock should be now: a tilted ring around the boss's legs, within sword reach of the ground. */
    private Vec3 orbit(Entity owner) {
        double angle = owner.tickCount * 0.045 + slot * Math.PI * 2 / slots;
        double bob = Math.sin(owner.tickCount * 0.08 + slot) * 2;
        return owner.position().add(Math.cos(angle) * 11.5, 3.5 + bob + (slot % 2) * 2.5, Math.sin(angle) * 11.5);
    }

    @Override public void tick() {
        if (!isMeteor()) {
            Entity owner = getOwner();
            if (!level().isClientSide() && (!(owner instanceof SpaceMobzilla) || !owner.isAlive())) {
                discard();
                return;
            }
            if (owner != null) setDeltaMovement(orbit(owner).subtract(position()));
            if (touchCooldown > 0) touchCooldown--;
        } else if (tickCount > 200 && !level().isClientSide()) {
            discard();
            return;
        }
        super.tick();
        if (level().isClientSide()) {
            level().addParticle(isMeteor() ? ParticleTypes.FLAME : ParticleTypes.REVERSE_PORTAL, getX(), getY(), getZ(), 0, 0, 0);
            if (isMeteor()) level().addParticle(ParticleTypes.LARGE_SMOKE, getX(), getY(), getZ(), 0, 0.05, 0);
        }
    }

    @Override public boolean isPickable() { return !isMeteor(); }

    @Override public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
        if (isMeteor() || source.getEntity() == getOwner()) return false;
        if (--hitsLeft > 0) {
            level.sendParticles(ParticleTypes.CRIT, getX(), getY(), getZ(), 12, 0.4, 0.4, 0.4, 0.2);
            level.playSound(null, getX(), getY(), getZ(), SoundEvents.AMETHYST_BLOCK_HIT, SoundSource.HOSTILE, 2, 0.6f);
            return true;
        }
        level.sendParticles(ParticleTypes.END_ROD, getX(), getY(), getZ(), 30, 0.6, 0.6, 0.6, 0.15);
        level.playSound(null, getX(), getY(), getZ(), SoundEvents.AMETHYST_CLUSTER_BREAK, SoundSource.HOSTILE, 3, 0.5f);
        if (getOwner() instanceof SpaceMobzilla boss) boss.asteroidBroken(level);
        discard();
        return true;
    }

    @Override protected void onHitEntity(EntityHitResult hit) {
        if (!(level() instanceof ServerLevel server) || hit.getEntity() == getOwner() || hit.getEntity() instanceof CosmicAsteroid) return;
        if (isMeteor()) {
            explode(server);
        } else if (touchCooldown == 0 && hit.getEntity() instanceof LivingEntity target) {
            target.hurtServer(server, damageSources().thrown(this, getOwner()), 30);
            target.push(target.position().subtract(position()).normalize().scale(1.2));
            touchCooldown = 20;
        }
    }

    @Override protected void onHitBlock(BlockHitResult hit) {
        if (isMeteor() && level() instanceof ServerLevel server) explode(server);
    }

    private void explode(ServerLevel level) {
        level.explode(this, getX(), getY(), getZ(), 3.5f, Level.ExplosionInteraction.MOB);
        level.sendParticles(ParticleTypes.END_ROD, getX(), getY(), getZ(), 25, 1.5, 1, 1.5, 0.2);
        discard();
    }
}
