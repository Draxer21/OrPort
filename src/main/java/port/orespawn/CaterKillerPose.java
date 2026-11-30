package port.orespawn;

import net.minecraft.client.model.geom.ModelPart;

final class CaterKillerPose extends CreaturePose {
    private final ModelPart head, falsehead, seg2, seg3, leftLeg, rightLeg, leftFoot, rightFoot;

    CaterKillerPose(ModelPart root) {
        super(root, 1, 1);
        head = root.getChild("Head");
        falsehead = root.getChild("falsehead");
        seg2 = root.getChild("seg2");
        seg3 = root.getChild("seg3");
        leftLeg = root.getChild("seg1lleg");
        rightLeg = root.getChild("seg1rleg");
        leftFoot = root.getChild("seg2lfoot");
        rightFoot = root.getChild("seg2rfoot");
    }

    @Override void animate(CreatureFrame state, float walk, float amplitude, float age, float yaw, float pitch) {
        float stride = Math.min(1, amplitude) * sin(walk * .7f);
        head.yRot = state.attacking ? sin(age * .11f) * .12f : 0;
        falsehead.xRot = -.1570796f + (state.attacking ? sin(age * .2f) * .07f : 0);
        seg2.yRot = sin(age * .1f) * .06f + stride * .12f;
        seg3.yRot = -sin(age * .1f) * .08f - stride * .16f;
        leftLeg.xRot = stride * .55f;
        rightLeg.xRot = -stride * .55f;
        leftFoot.xRot = -stride * .4f;
        rightFoot.xRot = stride * .4f;
    }
}
