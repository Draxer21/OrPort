package port.orespawn;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
final class CreatureFrame extends LivingEntityRenderState {
    boolean attacking,sitting;
    float healthFraction, rf1;
    int ri1,ri2,ri3,ri4,royalPhase,activity;
    float rf2,rf3,rf4;
    boolean ridden;
    float lspeed, yawDelta;
    /** Leg state of the classic robots (ClassicRobots), copied by reference. */
    RobotLegs legs;
    /** Vertical speed (the classic frog model spreads its legs while airborne). */
    float motionY;
    /** Texture chosen by the entity (hat colours of the soldiers); -1 picks one per individual. */
    int skin = -1;
    /** Drawn translucent and grey (the classic ghosts). */
    boolean ghostly;
    long individual;
    float[][] trail;
    final java.util.Random random=new java.util.Random(0);
}
