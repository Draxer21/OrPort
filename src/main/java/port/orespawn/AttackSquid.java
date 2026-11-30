package port.orespawn;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.control.SmoothSwimmingMoveControl;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomSwimmingGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.navigation.WaterBoundPathNavigation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;

final class AttackSquid extends Creatures.Creature {
    AttackSquid(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
        moveControl = new SmoothSwimmingMoveControl<>(this, 85, 10, 0.05f, 0.1f, true);
        xpReward = 15;
    }

    @Override public boolean canBreatheUnderwater() { return true; }

    @Override protected PathNavigation createNavigation(Level level) { return new WaterBoundPathNavigation(this, level); }

    @Override protected void registerGoals() {
        goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.2, true));
        goalSelector.addGoal(3, new RandomSwimmingGoal(this, 1, 20));
        targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    static boolean canSpawn(EntityType<Creatures.Creature> type, ServerLevelAccessor level,
            EntitySpawnReason reason, BlockPos pos, RandomSource random) {
        return level.getDifficulty() != Difficulty.PEACEFUL && pos.getY() >= 50 && level.getLevel().isBrightOutside()
            && level.getFluidState(pos).is(FluidTags.WATER);
    }

    @Override public void die(DamageSource source) {
        boolean callsKraken = !dead && level() instanceof ServerLevel && source.getEntity() instanceof Player
            && !level().dimension().equals(Termite.CRYSTAL) && random.nextInt(15) == 0;
        super.die(source);
        if (callsKraken) Kraken.arrive((ServerLevel)level(), this, 1 + random.nextInt(3), 4);
    }
}
