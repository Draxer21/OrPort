package port.orespawn;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
final class CreatureFrame extends LivingEntityRenderState {
    boolean attacking,sitting;
    float healthFraction, rf1;
    int ri1,ri2,ri3,ri4,royalPhase,activity;
    float rf2,rf3,rf4;
    boolean ridden;
    /** Vertical speed (the classic frog model spreads its legs while airborne). */
    float motionY;
    long individual;
    float[][] trail;
    final java.util.Random random=new java.util.Random(0);
}
