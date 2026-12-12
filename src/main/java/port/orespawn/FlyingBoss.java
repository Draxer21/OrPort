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

    /*
     * A boss that comes from an egg, a spawner, a command or a structure is kept for good. One that appears through
     * natural spawning is not: the spawn cap skips persistent mobs, so persistent natural spawns pile up without
     * limit (the Girlfriend/Boyfriend lag). Only subclasses that set keepUnlessNatural use this rule; the rest keep
     * their own (a subclass that must always stay calls setPersistenceRequired itself).
     */
    protected boolean keepUnlessNatural;
    @Override public net.minecraft.world.entity.SpawnGroupData finalizeSpawn(net.minecraft.world.level.ServerLevelAccessor level,
            net.minecraft.world.DifficultyInstance difficulty, net.minecraft.world.entity.EntitySpawnReason reason,
            net.minecraft.world.entity.SpawnGroupData data) {
        if (keepUnlessNatural && reason != net.minecraft.world.entity.EntitySpawnReason.NATURAL && reason != net.minecraft.world.entity.EntitySpawnReason.CHUNK_GENERATION)
            setPersistenceRequired();
        return super.finalizeSpawn(level, difficulty, reason, data);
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

