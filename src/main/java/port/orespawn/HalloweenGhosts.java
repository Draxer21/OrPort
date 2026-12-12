package port.orespawn;

import java.time.LocalDate;
import java.time.Month;
import net.minecraft.util.random.Weighted;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.neoforged.neoforge.event.level.LevelEvent;

/**
 * OreSpawnMain (1.7.10): on October 31 the ghost and the pumpkin ghost skeleton join the ambient spawns of every
 * overworld biome (weight 15, groups of 3 to 6). The classic checked the date once at start-up; this checks each day.
 */
final class HalloweenGhosts {
    private HalloweenGhosts() {}

    static boolean halloween() {
        LocalDate today = LocalDate.now();
        return today.getMonth() == Month.OCTOBER && today.getDayOfMonth() == 31;
    }

    static void onPotentialSpawns(LevelEvent.PotentialSpawns event) {
        if (event.getMobCategory() != MobCategory.AMBIENT || !halloween()) return;
        if (!(event.getLevel() instanceof net.minecraft.server.level.ServerLevel level)
            || level.dimension() != net.minecraft.world.level.Level.OVERWORLD) return;
        for (String species : new String[]{"ghost", "ghost_skelly"})
            event.addSpawnerData(new Weighted<>(new MobSpawnSettings.SpawnerData(Creatures.SPECIES.get(species).type().get(), 3, 6), 15));
    }
}
