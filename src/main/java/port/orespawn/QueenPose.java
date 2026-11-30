package port.orespawn;

import net.minecraft.client.model.geom.ModelPart;

final class QueenPose extends CreaturePose {
    private final ModelPart[] leftWings = new ModelPart[6], rightWings = new ModelPart[6];
    private final ModelPart[] leftHead = new ModelPart[3], centerHead = new ModelPart[3], rightHead = new ModelPart[3];
    private final ModelPart[] leftJaw = new ModelPart[3], centerJaw = new ModelPart[3], rightJaw = new ModelPart[3];

    QueenPose(ModelPart root) {
        super(root, 0.26f, 1f);
        for (int i = 0; i < 6; i++) {
            leftWings[i] = root.getChild("Lwing" + (i + 1));
            rightWings[i] = root.getChild("Rwing" + (i + 1));
        }
        for (int i = 0; i < 3; i++) {
            leftHead[i] = root.getChild("LHead" + (i + 1));
            centerHead[i] = root.getChild("CHead" + (i + 1));
            rightHead[i] = root.getChild("RHead" + (i + 1));
            leftJaw[i] = root.getChild("LJaw" + (i + 1));
            centerJaw[i] = root.getChild("CJaw" + (i + 1));
            rightJaw[i] = root.getChild("RJaw" + (i + 1));
        }
    }

    @Override void animate(CreatureFrame state, float limbSwing, float limbSwingAmount, float age, float yaw, float pitch) {
        float wing = sin(age * wingspeed) * 0.22f;
        for (int i = 0; i < 6; i++) {
            leftWings[i].zRot += wing;
            rightWings[i].zRot -= wing;
        }
        for (int i = 0; i < 3; i++) {
            leftHead[i].yRot += sin(age * 0.08f) * 0.08f;
            centerHead[i].xRot += state.attacking ? sin(age * 0.15f) * 0.07f : 0;
            rightHead[i].yRot -= sin(age * 0.08f) * 0.08f;
            if (state.attacking) {
                leftJaw[i].xRot += 0.12f;
                centerJaw[i].xRot += 0.15f;
                rightJaw[i].xRot += 0.12f;
            }
        }
    }
}
