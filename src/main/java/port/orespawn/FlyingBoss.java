package port.orespawn;

import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.BossEvent;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.level.Level;
import net.minecraft.network.chat.Component;

class FlyingBoss extends Creatures.Creature {
    private final ServerBossEvent bar;

    FlyingBoss(EntityType<? extends PathfinderMob> type, Level level, BossEvent.BossBarColor color) {
        super(type, level);
        bar = new ServerBossEvent(java.util.UUID.randomUUID(), getDisplayName(), color, BossEvent.BossBarOverlay.PROGRESS);
    }

    /** Projectiles of this boss still in the world (server side), to cap volleys that miss and keep flying. */
    private final java.util.List<net.minecraft.world.entity.Entity> shots = new java.util.ArrayList<>();
    protected final void trackShot(net.minecraft.world.entity.Entity shot) { shots.add(shot); }
    protected final boolean tooManyShots(int max) {
        shots.removeIf(shot -> !shot.isAlive());
        return shots.size() >= max;
    }

    @Override protected void customServerAiStep(ServerLevel level) {
        super.customServerAiStep(level);
        bar.setProgress(getHealth() / getMaxHealth());
    }
    protected void setBossBarPhase(Component name, BossEvent.BossBarColor color) {
        bar.setName(name);
        bar.setColor(color);
    }
    @Override public void startSeenByPlayer(ServerPlayer player) {
        super.startSeenByPlayer(player);
        bar.setName(getDisplayName());
        bar.setProgress(getHealth() / getMaxHealth());
        bar.addPlayer(player);
    }
    @Override public void stopSeenByPlayer(ServerPlayer player) {
        super.stopSeenByPlayer(player);
        bar.removePlayer(player);
    }
}

