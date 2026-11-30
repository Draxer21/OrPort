package port.orespawn;

import net.minecraft.client.model.geom.ModelPart;

final class VortexPose extends CreaturePose {
    private final ModelPart eyes;
    VortexPose(ModelPart root) { super(root, 1, 1); eyes = root.getChild("eyes"); }

    @Override void animate(CreatureFrame state, float walk, float amplitude, float age, float yaw, float pitch) {
        eyes.zRot = state.attacking ? sin(age * .15f) * .08f : sin(age * .06f) * .025f;
    }
}
