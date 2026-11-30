package port.orespawn;

import net.minecraft.client.model.geom.ModelPart;

final class RoyalChildPose extends CreaturePose {
    private final ModelPart[] leftWings = new ModelPart[3], rightWings = new ModelPart[3];
    private final ModelPart[] heads = new ModelPart[3], jaws = new ModelPart[3];

    RoyalChildPose(ModelPart root) {
        super(root, 0.65f, 1f);
        for (int i = 0; i < 3; i++) {
            leftWings[i] = root.getChild("Lwing" + (i == 0 ? "" : i + 1));
            rightWings[i] = root.getChild("Rwing" + (i == 0 ? "" : i + 1));
        }
        heads[0] = root.getChild("Lhead");
        heads[1] = root.getChild("head");
        heads[2] = root.getChild("Rhead");
        jaws[0] = root.getChild("Ljaw");
        jaws[1] = root.getChild("jaw");
        jaws[2] = root.getChild("Rjaw");
    }

    @Override void animate(CreatureFrame state, float limbSwing, float limbSwingAmount, float age, float yaw, float pitch) {
        float wing = sin(age * wingspeed) * 0.27f;
        for (int i = 0; i < 3; i++) {
            leftWings[i].zRot += wing;
            rightWings[i].zRot -= wing;
            heads[i].yRot += yaw * ((float)Math.PI / 180f) * 0.4f;
            heads[i].xRot += pitch * ((float)Math.PI / 180f) * 0.4f;
            jaws[i].xRot += state.attacking ? 0.15f : 0;
        }
    }
}
