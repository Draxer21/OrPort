package port.orespawn;

import java.util.Comparator;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

final class SpitBug extends Creatures.Creature {
    private int spitCooldown = 35;

    SpitBug(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
        xpReward = 50;
    }

    @Override protected void customServerAiStep(ServerLevel level) {
        super.customServerAiStep(level);
        if (tickCount % 150 == 0 && getHealth() < getMaxHealth()) heal(1);
        if (spitCooldown > 0) spitCooldown--;
        LivingEntity target = getTarget();
        if (target != null && !JumpyBug.isPrey(this, target)) {
            setTarget(null);
            target = null;
        }
        if (target == null && tickCount % 20 == 0) {
            target = level.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(20), e -> JumpyBug.isPrey(this, e))
                .stream().min(Comparator.comparingDouble(this::distanceToSqr)).orElse(null);
            if (target != null) setTarget(target);
        }
        setAggressive(target != null && target.isAlive());
        if (target == null || !target.isAlive() || spitCooldown > 0
                || distanceToSqr(target) < 9 || distanceToSqr(target) > 400 || !hasLineOfSight(target)) return;
        var direction = target.getEyePosition().subtract(getEyePosition()).normalize();
        var acid = new AcidShot(this, level);
        acid.setPos(getEyePosition().add(direction.scale(1.1)));
        acid.shoot(direction.x, direction.y, direction.z, 1.3f, 0);
        if (level.addFreshEntity(acid)) spitCooldown = 35 + random.nextInt(20);
    }

    @Override protected void addAdditionalSaveData(ValueOutput out) {
        super.addAdditionalSaveData(out);
        out.putInt("SpitCooldown", spitCooldown);
    }

    @Override protected void readAdditionalSaveData(ValueInput in) {
        super.readAdditionalSaveData(in);
        spitCooldown = Math.max(0, in.getIntOr("SpitCooldown", 35));
    }
}
