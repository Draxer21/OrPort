package port.orespawn;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** ModelCricket of OreSpawn 1.7.10 (texture 64x64): constructor boxes and render() animation, translated line by line. */
final class CricketModel {
    private CricketModel() {}
    static ModelPart create() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var p_body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 25).addBox(-1.0F, -1.0F, -3.0F, 3F, 3F, 6F), PartPose.offsetAndRotation(0.0F, 21.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var p_head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 17).addBox(-1.0F, -2.0F, -1.0F, 3F, 4F, 3F), PartPose.offsetAndRotation(0.0F, 21.0F, -5.0F, -0.1745329F, 0.0F, 0.0F));
        var p_abdomen = root.addOrReplaceChild("abdomen", CubeListBuilder.create().texOffs(0, 36).addBox(-0.5F, -1.0F, 3.0F, 2F, 2F, 3F), PartPose.offsetAndRotation(0.0F, 21.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var p_lfleg = root.addOrReplaceChild("lfleg", CubeListBuilder.create().texOffs(25, 0).addBox(2.0F, 0.0F, 0.0F, 5F, 1F, 1F), PartPose.offsetAndRotation(0.0F, 21.0F, -2.0F, 0.0F, 0.4712389F, 0.418879F));
        var p_lrleg = root.addOrReplaceChild("lrleg", CubeListBuilder.create().texOffs(23, 4).addBox(1.0F, 0.0F, -2.0F, 6F, 1F, 1F), PartPose.offsetAndRotation(0.0F, 21.0F, 0.0F, 0.0F, -0.296706F, 0.418879F));
        var p_rfleg = root.addOrReplaceChild("rfleg", CubeListBuilder.create().texOffs(25, 8).addBox(-7.0F, 0.0F, 0.0F, 5F, 1F, 1F), PartPose.offsetAndRotation(1.0F, 21.0F, -2.0F, 0.0F, -0.5410521F, -0.4363323F));
        var p_rrleg = root.addOrReplaceChild("rrleg", CubeListBuilder.create().texOffs(25, 12).addBox(-7.0F, -1.0F, 0.0F, 5F, 1F, 1F), PartPose.offsetAndRotation(1.0F, 22.0F, -2.0F, 0.0F, 0.3839724F, -0.418879F));
        var p_lleg1 = root.addOrReplaceChild("lleg1", CubeListBuilder.create().texOffs(40, 0).addBox(-1.0F, -1.0F, 0.0F, 1F, 2F, 8F), PartPose.offsetAndRotation(2.0F, 22.0F, 0.0F, 0.5585054F, 0.4363323F, 0.0F));
        var p_rleg1 = root.addOrReplaceChild("rleg1", CubeListBuilder.create().texOffs(40, 11).addBox(0.0F, -1.0F, 0.0F, 1F, 2F, 8F), PartPose.offsetAndRotation(-1.0F, 22.0F, 0.0F, 0.5585054F, -0.4363323F, 0.0F));
        var p_lleg2 = root.addOrReplaceChild("lleg2", CubeListBuilder.create().texOffs(21, 23).addBox(-0.5F, -6.5F, 4.5F, 1F, 1F, 8F), PartPose.offsetAndRotation(2.0F, 22.0F, 0.0F, -0.3665191F, 0.3490659F, 0.0F));
        var p_rleg2 = root.addOrReplaceChild("rleg2", CubeListBuilder.create().texOffs(21, 34).addBox(-0.5F, -6.5F, 4.0F, 1F, 1F, 8F), PartPose.offsetAndRotation(-1.0F, 22.0F, 0.0F, -0.3665191F, -0.3490659F, 0.0F));
        return LayerDefinition.create(mesh, 64, 64).bakeRoot();
    }

    static final class Pose extends CreaturePose {
        private final ModelPart body, head, abdomen, lfleg, lrleg, rfleg, rrleg, lleg1, rleg1, lleg2, rleg2;
        Pose(ModelPart root, float wingspeed, float scale) {
            super(root, wingspeed, scale);
            body = root.getChild("body");
            head = root.getChild("head");
            abdomen = root.getChild("abdomen");
            lfleg = root.getChild("lfleg");
            lrleg = root.getChild("lrleg");
            rfleg = root.getChild("rfleg");
            rrleg = root.getChild("rrleg");
            lleg1 = root.getChild("lleg1");
            rleg1 = root.getChild("rleg1");
            lleg2 = root.getChild("lleg2");
            rleg2 = root.getChild("rleg2");
        }
        @Override void animate(CreatureFrame state, float f, float f1, float f2, float f3, float f4) {
            float f5 = 0.0625F;
            float newangle = 0.0f;
            newangle = (double)f1 > 0.1 ? cos((float)(f2 * wingspeed)) * (float)Math.PI * 0.25f * f1 : 0.0f;
            lfleg.yRot = 0.47f + newangle;
            rfleg.yRot = -0.54f + newangle;
            lrleg.yRot = -0.296f - newangle;
            rrleg.yRot = 0.384f - newangle;
            if (state.activity != 0) {
                newangle = cos((float)(f2 * 3.0f * wingspeed)) * (float)Math.PI * 0.25f;
                lleg1.yRot = -0.035f;
                lleg2.yRot = -0.105f;
                rleg1.yRot = 0.035f;
                rleg2.yRot = 0.105f;
            } else {
                newangle = 0.0f;
                lleg1.yRot = 0.436f;
                lleg2.yRot = 0.349f;
                rleg1.yRot = -0.436f;
                rleg2.yRot = -0.349f;
            }
            lleg1.xRot = newangle + 0.558f;
            lleg2.xRot = newangle - 0.366f;
            rleg1.xRot = -newangle + 0.558f;
            rleg2.xRot = -newangle - 0.366f;
        }
    }
}
