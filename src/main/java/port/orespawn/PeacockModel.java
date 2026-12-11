package port.orespawn;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** ModelPeacock of OreSpawn 1.7.10 (texture 128x128): constructor boxes and render() animation, translated line by line. */
final class PeacockModel {
    private PeacockModel() {}
    static ModelPart create() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var p_lleg = root.addOrReplaceChild("lleg", CubeListBuilder.create().texOffs(0, 20).addBox(0.0F, 0.0F, 0.0F, 1F, 7F, 1F), PartPose.offsetAndRotation(1.0F, 17.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var p_rleg = root.addOrReplaceChild("rleg", CubeListBuilder.create().texOffs(5, 20).addBox(0.0F, 0.0F, 0.0F, 1F, 7F, 1F), PartPose.offsetAndRotation(-1.0F, 17.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var p_body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(88, 0).addBox(-2.0F, -2.0F, -5.0F, 5F, 4F, 11F), PartPose.offsetAndRotation(0.0F, 15.0F, 1.0F, -0.1396263F, 0.0F, 0.0F));
        var p_neck = root.addOrReplaceChild("neck", CubeListBuilder.create().texOffs(70, 0).addBox(-0.5F, -1.0F, -6.0F, 2F, 2F, 6F), PartPose.offsetAndRotation(0.0F, 14.0F, -3.0F, -0.5585054F, 0.0F, 0.0F));
        var p_head1 = root.addOrReplaceChild("head1", CubeListBuilder.create().texOffs(56, 0).addBox(-0.5F, -2.0F, -2.0F, 2F, 2F, 4F), PartPose.offsetAndRotation(0.0F, 12.0F, -8.0F, 0.0F, 0.0F, 0.0F));
        var p_head2 = root.addOrReplaceChild("head2", CubeListBuilder.create().texOffs(48, 0).addBox(0.0F, -1.0F, -4.0F, 1F, 1F, 2F), PartPose.offsetAndRotation(0.0F, 12.0F, -8.0F, 0.0F, 0.0F, 0.0F));
        var p_hf1 = root.addOrReplaceChild("hf1", CubeListBuilder.create().texOffs(8, 0).addBox(0.5F, -9.0F, -1.5F, 0F, 7F, 3F), PartPose.offsetAndRotation(0.0F, 12.0F, -8.0F, 0.4014257F, 0.0F, 0.0F));
        var p_hf2 = root.addOrReplaceChild("hf2", CubeListBuilder.create().texOffs(8, 0).addBox(0.5F, -9.0F, -1.5F, 0F, 7F, 3F), PartPose.offsetAndRotation(0.0F, 12.0F, -8.0F, -0.1745329F, 0.0F, 0.0F));
        var p_hf3 = root.addOrReplaceChild("hf3", CubeListBuilder.create().texOffs(8, 0).addBox(0.5F, -9.0F, -1.5F, 0F, 7F, 3F), PartPose.offsetAndRotation(0.0F, 12.0F, -8.0F, -0.6981317F, 0.0F, 0.0F));
        var p_tailf1 = root.addOrReplaceChild("tailf1", CubeListBuilder.create().texOffs(0, 50).addBox(-4.0F, 0.0F, 0.0F, 8F, 0F, 30F), PartPose.offsetAndRotation(0.5F, 14.0F, 7.0F, 0.0F, 0.0F, 0.0F));
        var p_tailf2 = root.addOrReplaceChild("tailf2", CubeListBuilder.create().texOffs(0, 50).addBox(-4.0F, 0.0F, 0.0F, 8F, 0F, 30F), PartPose.offsetAndRotation(0.5F, 14.0F, 7.0F, 0.0F, 0.0F, 0.0F));
        var p_tailf3 = root.addOrReplaceChild("tailf3", CubeListBuilder.create().texOffs(0, 50).addBox(-4.0F, 0.0F, 0.0F, 8F, 0F, 30F), PartPose.offsetAndRotation(0.5F, 14.0F, 7.0F, 0.0F, 0.0F, 0.0F));
        var p_tailf4 = root.addOrReplaceChild("tailf4", CubeListBuilder.create().texOffs(0, 50).addBox(-4.0F, 0.0F, 0.0F, 8F, 0F, 30F), PartPose.offsetAndRotation(0.5F, 14.0F, 7.0F, 0.0F, 0.0F, 0.0F));
        var p_tailf5 = root.addOrReplaceChild("tailf5", CubeListBuilder.create().texOffs(0, 50).addBox(-4.0F, 0.0F, 0.0F, 8F, 0F, 30F), PartPose.offsetAndRotation(0.5F, 14.0F, 7.0F, 0.0F, 0.0F, 0.0F));
        var p_tailf6 = root.addOrReplaceChild("tailf6", CubeListBuilder.create().texOffs(0, 50).addBox(-4.0F, 0.0F, 0.0F, 8F, 0F, 30F), PartPose.offsetAndRotation(0.5F, 14.0F, 7.0F, 0.0F, 0.0F, 0.0F));
        var p_tailf7 = root.addOrReplaceChild("tailf7", CubeListBuilder.create().texOffs(0, 50).addBox(-4.0F, 0.0F, 0.0F, 8F, 0F, 30F), PartPose.offsetAndRotation(0.514F, 14.0F, 7.0F, 0.0F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 128, 128).bakeRoot();
    }

    static final class Pose extends CreaturePose {
        private final ModelPart lleg, rleg, body, neck, head1, head2, hf1, hf2, hf3, tailf1, tailf2, tailf3, tailf4, tailf5, tailf6, tailf7;
        Pose(ModelPart root, float wingspeed, float scale) {
            super(root, wingspeed, scale);
            lleg = root.getChild("lleg");
            rleg = root.getChild("rleg");
            body = root.getChild("body");
            neck = root.getChild("neck");
            head1 = root.getChild("head1");
            head2 = root.getChild("head2");
            hf1 = root.getChild("hf1");
            hf2 = root.getChild("hf2");
            hf3 = root.getChild("hf3");
            tailf1 = root.getChild("tailf1");
            tailf2 = root.getChild("tailf2");
            tailf3 = root.getChild("tailf3");
            tailf4 = root.getChild("tailf4");
            tailf5 = root.getChild("tailf5");
            tailf6 = root.getChild("tailf6");
            tailf7 = root.getChild("tailf7");
        }
        @Override void animate(CreatureFrame state, float f, float f1, float f2, float f3, float f4) {
            float f5 = 0.0625F;
            float newangle = 0.0f;
            newangle = (double)f1 > 0.1 ? cos((float)(f2 * 1.3f * wingspeed)) * (float)Math.PI * 0.15f * f1 : 0.0f;
            lleg.xRot = newangle;
            rleg.xRot = -newangle;
            if (state.activity > 0) {
                hf1.xRot = 0.401f;
                hf2.xRot = -0.174f;
                hf3.xRot = -0.698f;
                tailf1.xRot = 1.047f;
                tailf2.xRot = 1.047f;
                tailf3.xRot = 1.047f;
                tailf4.xRot = 1.047f;
                tailf5.xRot = 1.047f;
                tailf6.xRot = 1.047f;
                tailf7.xRot = 1.047f;
                tailf1.zRot = -0.4f;
                tailf2.zRot = -0.8f;
                tailf3.zRot = -1.2f;
                tailf4.zRot = 0.4f;
                tailf5.zRot = 0.8f;
                tailf6.zRot = 1.2f;
            } else {
                hf1.xRot = -1.06f;
                hf2.xRot = -1.06f;
                hf3.xRot = -1.06f;
                tailf1.xRot = 0.0f;
                tailf2.xRot = 0.0f;
                tailf3.xRot = 0.0f;
                tailf4.xRot = 0.0f;
                tailf5.xRot = 0.0f;
                tailf6.xRot = 0.0f;
                tailf7.xRot = 0.0f;
                tailf1.zRot = 0.0f;
                tailf2.zRot = 0.0f;
                tailf3.zRot = 0.0f;
                tailf4.zRot = 0.0f;
                tailf5.zRot = 0.0f;
                tailf6.zRot = 0.0f;
            }
        }
    }
}
