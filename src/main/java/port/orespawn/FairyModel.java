package port.orespawn;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** ModelFairy of OreSpawn 1.7.10 (texture 64x64): constructor boxes and render() animation, translated line by line. */
final class FairyModel {
    private FairyModel() {}
    static ModelPart create() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var p_head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-2.5F, -5.0F, -2.5F, 5F, 5F, 5F), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var p_chest = root.addOrReplaceChild("chest", CubeListBuilder.create().texOffs(31, 5).addBox(-3.5F, 0.0F, -1.0F, 7F, 4F, 3F), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var p_waist = root.addOrReplaceChild("waist", CubeListBuilder.create().texOffs(33, 13).addBox(-2.5F, 4.0F, -1.0F, 5F, 3F, 3F), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var p_hips = root.addOrReplaceChild("hips", CubeListBuilder.create().texOffs(31, 20).addBox(-3.0F, 7.0F, -1.0F, 6F, 4F, 4F), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var p_lleg1 = root.addOrReplaceChild("lleg1", CubeListBuilder.create().texOffs(53, 8).addBox(0.0F, 0.0F, 0.0F, 2F, 7F, 2F), PartPose.offsetAndRotation(1.0F, 10.0F, 0.0F, -0.7853982F, 0.0F, 0.0F));
        var p_lleg2 = root.addOrReplaceChild("lleg2", CubeListBuilder.create().texOffs(53, 18).addBox(0.0F, 0.0F, 0.0F, 2F, 8F, 2F), PartPose.offsetAndRotation(1.0F, 15.0F, -5.0F, 0.7679449F, 0.0F, 0.0F));
        var p_rleg = root.addOrReplaceChild("rleg", CubeListBuilder.create().texOffs(51, 30).addBox(-3.0F, 0.0F, 0.0F, 2F, 13F, 2F), PartPose.offsetAndRotation(0.0F, 11.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var p_b1 = root.addOrReplaceChild("b1", CubeListBuilder.create().texOffs(42, 1).addBox(1.0F, 1.0F, -2.0F, 2F, 2F, 1F), PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var p_b2 = root.addOrReplaceChild("b2", CubeListBuilder.create().texOffs(32, 1).addBox(-3.0F, 2.0F, -2.0F, 2F, 2F, 1F), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var p_larm = root.addOrReplaceChild("larm", CubeListBuilder.create().texOffs(7, 14).addBox(0.0F, 0.0F, 0.0F, 1F, 10F, 1F), PartPose.offsetAndRotation(3.0F, 0.0F, 0.0F, -0.0174533F, 0.0F, -0.122173F));
        var p_rarm = root.addOrReplaceChild("rarm", CubeListBuilder.create().texOffs(2, 14).addBox(-1.0F, 0.0F, 0.0F, 1F, 10F, 1F), PartPose.offsetAndRotation(-3.0F, 0.0F, 0.0F, -0.0174533F, 0.0F, 0.122173F));
        var p_lwing2 = root.addOrReplaceChild("lwing2", CubeListBuilder.create().texOffs(0, 47).addBox(0.0F, -9.0F, 0.0F, 26F, 16F, 0F), PartPose.offsetAndRotation(2.0F, 0.0F, 2.0F, 0.0F, -0.5934119F, 0.0F));
        var p_lwing1 = root.addOrReplaceChild("lwing1", CubeListBuilder.create().texOffs(0, 30).addBox(0.0F, -7.0F, 0.0F, 24F, 16F, 0F), PartPose.offsetAndRotation(2.0F, 3.0F, 2.0F, 0.0F, -0.8203047F, 0.0F));
        var p_rwing2 = root.addOrReplaceChild("rwing2", CubeListBuilder.create().texOffs(0, 30).addBox(0.0F, -7.0F, 0.0F, 24F, 16F, 0F), PartPose.offsetAndRotation(-2.0F, 3.0F, 2.0F, 0.0F, -2.356194F, 0.0F));
        var p_rwing1 = root.addOrReplaceChild("rwing1", CubeListBuilder.create().texOffs(0, 47).addBox(0.0F, -9.0F, 0.0F, 26F, 16F, 0F), PartPose.offsetAndRotation(-2.0F, 0.0F, 2.0F, 0.0F, -2.548181F, 0.0F));
        return LayerDefinition.create(mesh, 64, 64).bakeRoot();
    }

    static final class Pose extends CreaturePose {
        private final ModelPart head, chest, waist, hips, lleg1, lleg2, rleg, b1, b2, larm, rarm, lwing2, lwing1, rwing2, rwing1;
        Pose(ModelPart root, float wingspeed, float scale) {
            super(root, wingspeed, scale);
            head = root.getChild("head");
            chest = root.getChild("chest");
            waist = root.getChild("waist");
            hips = root.getChild("hips");
            lleg1 = root.getChild("lleg1");
            lleg2 = root.getChild("lleg2");
            rleg = root.getChild("rleg");
            b1 = root.getChild("b1");
            b2 = root.getChild("b2");
            larm = root.getChild("larm");
            rarm = root.getChild("rarm");
            lwing2 = root.getChild("lwing2");
            lwing1 = root.getChild("lwing1");
            rwing2 = root.getChild("rwing2");
            rwing1 = root.getChild("rwing1");
        }
        @Override void animate(CreatureFrame state, float f, float f1, float f2, float f3, float f4) {
            float f5 = 0.0625F;
            lwing1.yRot = -0.6f + cos((float)(f2 * wingspeed)) * (float)Math.PI * 0.35f;
            rwing1.yRot = -2.55f - cos((float)(f2 * wingspeed)) * (float)Math.PI * 0.35f;
            lwing2.yRot = -0.6f + cos((float)(f2 * wingspeed * 0.85f)) * (float)Math.PI * 0.25f;
            rwing2.yRot = -2.55f - cos((float)(f2 * wingspeed * 0.85f)) * (float)Math.PI * 0.25f;
            head.yRot = (float)Math.toRadians(f3) * 0.45f;
            if (head.yRot > 0.45f) {
                head.yRot = 0.45f;
            }
            if (head.yRot < -0.45f) {
                head.yRot = -0.45f;
            }
            head.xRot = (float)Math.toRadians(f4);
            larm.xRot = -0.2f + cos((float)(f2 * wingspeed * 0.15f)) * (float)Math.PI * 0.05f;
            rarm.xRot = -0.2f + cos((float)(f2 * wingspeed * 0.12f)) * (float)Math.PI * 0.05f;
            larm.zRot = -0.15f + cos((float)(f2 * wingspeed * 0.1f)) * (float)Math.PI * 0.03f;
            rarm.zRot = 0.15f + cos((float)(f2 * wingspeed * 0.11f)) * (float)Math.PI * 0.03f;
        }
    }
}
