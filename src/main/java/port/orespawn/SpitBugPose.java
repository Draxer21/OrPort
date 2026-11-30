package port.orespawn;

import net.minecraft.client.model.geom.ModelPart;

final class SpitBugPose extends CreaturePose {
    private final ModelPart[] legs;
    private final ModelPart jaw;
    SpitBugPose(ModelPart root) {
        super(root, 1, 1);
        legs = new ModelPart[] {root.getChild("leg1start"), root.getChild("leg2start"),
            root.getChild("leg3start"), root.getChild("leg4start")};
        jaw = root.getChild("lowerjawbase");
    }
    @Override void animate(CreatureFrame state, float walk, float amplitude, float age, float yaw, float pitch) {
        float stride = sin(walk * .8f) * Math.min(1, amplitude) * .4f;
        for (int i = 0; i < legs.length; i++) legs[i].xRot = i % 2 == 0 ? stride : -stride;
        jaw.xRot = state.attacking ? sin(age * .24f) * .15f : 0;
    }
}
