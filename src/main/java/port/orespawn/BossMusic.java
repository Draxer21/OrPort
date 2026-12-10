package port.orespawn;

import net.minecraft.client.Minecraft;
import net.minecraft.sounds.Musics;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.SelectMusicEvent;

/** Client: the boss music plays while an Ultimate King or Ultimate Queen is within 128 blocks. */
@EventBusSubscriber(modid = "orespawn", value = Dist.CLIENT)
public final class BossMusic {
    private BossMusic() {}

    @SubscribeEvent public static void select(SelectMusicEvent event) {
        var mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null) return;
        var area = mc.player.getBoundingBox().inflate(128);
        boolean royal = !mc.level.getEntitiesOfClass(TheKing.class, area, king -> king.royalPhase() > 0).isEmpty()
            || !mc.level.getEntitiesOfClass(TheQueen.class, area, TheQueen::isAscended).isEmpty();
        if (royal) event.setMusic(Musics.END_BOSS);
    }
}
