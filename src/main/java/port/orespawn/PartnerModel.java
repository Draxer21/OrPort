package port.orespawn;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/**
 * ModelBiped of Minecraft 1.7.10 (texture 64x32), used by RenderGirlfriend and RenderBoyfriend: head with hat layer,
 * body, arms and legs, with setRotationAngles' walk, idle arm sway, sword swing and the riding pose (shown here while
 * they sit or squat in a dance).
 */
final class PartnerModel {
    private PartnerModel() {}
    static ModelPart create() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4F, -8F, -4F, 8F, 8F, 8F), PartPose.offset(0F, 0F, 0F));
        root.addOrReplaceChild("hat", CubeListBuilder.create().texOffs(32, 0).addBox(-4F, -8F, -4F, 8F, 8F, 8F, new CubeDeformation(0.5F)), PartPose.offset(0F, 0F, 0F));
        root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(16, 16).addBox(-4F, 0F, -2F, 8F, 12F, 4F), PartPose.offset(0F, 0F, 0F));
        root.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(40, 16).addBox(-3F, -2F, -2F, 4F, 12F, 4F), PartPose.offset(-5F, 2F, 0F));
        root.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(40, 16).mirror().addBox(-1F, -2F, -2F, 4F, 12F, 4F), PartPose.offset(5F, 2F, 0F));
        root.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(0, 16).addBox(-2F, 0F, -2F, 4F, 12F, 4F), PartPose.offset(-1.9F, 12F, 0F));
        root.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(0, 16).mirror().addBox(-2F, 0F, -2F, 4F, 12F, 4F), PartPose.offset(1.9F, 12F, 0F));
        return LayerDefinition.create(mesh, 64, 32).bakeRoot();
    }

    static final class Pose extends CreaturePose {
        private final ModelPart head, hat, body, rightArm, leftArm, rightLeg, leftLeg;
        Pose(ModelPart root) {
            super(root, 1f, 1f);
            head = root.getChild("head");
            hat = root.getChild("hat");
            body = root.getChild("body");
            rightArm = root.getChild("right_arm");
            leftArm = root.getChild("left_arm");
            rightLeg = root.getChild("right_leg");
            leftLeg = root.getChild("left_leg");
        }
        @Override void animate(CreatureFrame state, float f, float f1, float f2, float f3, float f4) {
            float pi = (float)Math.PI;
            head.yRot = f3 / (180F / pi);
            head.xRot = f4 / (180F / pi);
            hat.yRot = head.yRot;
            hat.xRot = head.xRot;
            rightArm.xRot = cos(f * 0.6662F + pi) * 2.0F * f1 * 0.5F;
            leftArm.xRot = cos(f * 0.6662F) * 2.0F * f1 * 0.5F;
            rightArm.zRot = 0;
            leftArm.zRot = 0;
            rightLeg.xRot = cos(f * 0.6662F) * 1.4F * f1;
            leftLeg.xRot = cos(f * 0.6662F + pi) * 1.4F * f1;
            rightLeg.yRot = 0;
            leftLeg.yRot = 0;
            if (state.sitting) {
                rightArm.xRot += -pi / 5F;
                leftArm.xRot += -pi / 5F;
                rightLeg.xRot = -pi * 2F / 5F;
                leftLeg.xRot = -pi * 2F / 5F;
                rightLeg.yRot = pi / 10F;
                leftLeg.yRot = -pi / 10F;
            }
            if (state.ri1 != 0) rightArm.xRot = rightArm.xRot * 0.5F - pi / 10F;
            rightArm.yRot = 0;
            leftArm.yRot = 0;
            float swing = state.rf1;
            if (swing > -9990F) {
                body.yRot = sin((float)Math.sqrt(swing) * pi * 2F) * 0.2F;
                rightArm.z = sin(body.yRot) * 5F;
                rightArm.x = -cos(body.yRot) * 5F;
                leftArm.z = -sin(body.yRot) * 5F;
                leftArm.x = cos(body.yRot) * 5F;
                rightArm.yRot += body.yRot;
                leftArm.yRot += body.yRot;
                leftArm.xRot += body.yRot;
                float f6 = 1F - swing;
                f6 *= f6;
                f6 *= f6;
                f6 = 1F - f6;
                float f7 = sin(f6 * pi);
                float f8 = sin(swing * pi) * -(head.xRot - 0.7F) * 0.75F;
                rightArm.xRot -= f7 * 1.2F + f8;
                rightArm.yRot += body.yRot * 2F;
                rightArm.zRot = sin(swing * pi) * -0.4F;
            }
            rightArm.zRot += cos(f2 * 0.09F) * 0.05F + 0.05F;
            leftArm.zRot -= cos(f2 * 0.09F) * 0.05F + 0.05F;
            rightArm.xRot += sin(f2 * 0.067F) * 0.05F;
            leftArm.xRot -= sin(f2 * 0.067F) * 0.05F;
            if (state.sitting) for (var part : new ModelPart[]{head, hat, body, rightArm, leftArm, rightLeg, leftLeg}) part.y += 10F;
        }
    }
}
