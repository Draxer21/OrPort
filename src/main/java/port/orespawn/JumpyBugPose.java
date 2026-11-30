package port.orespawn;

import net.minecraft.client.model.geom.ModelPart;

final class JumpyBugPose extends CreaturePose {
    private final ModelPart[] legs;
    private final ModelPart jaw;
    JumpyBugPose(ModelPart root) {
        super(root, 1, 1);
        legs = new ModelPart[] {root.getChild("leg1start"), root.getChild("leg2start"),
            root.getChild("leg3start"), root.getChild("leg4start")};
        jaw = root.getChild("jawbase");
    }
    @Override void animate(CreatureFrame state, float walk, float amplitude, float age, float yaw, float pitch) {
        float stride = sin(walk * .75f) * Math.min(1, amplitude) * .38f;
        for (int i = 0; i < legs.length; i++) legs[i].xRot = i % 2 == 0 ? stride : -stride;
        jaw.xRot = state.attacking ? sin(age * .22f) * .12f : 0;
    }
}
