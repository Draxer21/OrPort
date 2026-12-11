package port.orespawn;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** ModelCloudShark of OreSpawn 1.7.10 (texture 64x64): constructor boxes and render() animation, translated line by line. */
final class CloudSharkModel {
    private CloudSharkModel() {}
    static ModelPart create() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var p_body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, 0.0F, 0.0F, 6F, 8F, 15F), PartPose.offsetAndRotation(-4.0F, 11.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var p_head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 51).addBox(-2.5F, 0.0F, -8.0F, 5F, 5F, 8F), PartPose.offsetAndRotation(-1.0F, 11.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var p_jaw = root.addOrReplaceChild("jaw", CubeListBuilder.create().texOffs(42, 0).addBox(-2.5F, 0.0F, -6.0F, 5F, 2F, 6F), PartPose.offsetAndRotation(-1.0F, 15.0F, 0.0F, 0.5056291F, 0.0F, 0.0F));
        var p_topfin = root.addOrReplaceChild("topfin", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, 0.0F, 0.0F, 1F, 3F, 6F), PartPose.offsetAndRotation(-1.5F, 11.0F, 5.0F, 0.935765F, 0.0F, 0.0F));
        var p_bbody = root.addOrReplaceChild("bbody", CubeListBuilder.create().texOffs(0, 9).addBox(-2.0F, 0.0F, 0.0F, 4F, 8F, 6F), PartPose.offsetAndRotation(-1.0F, 11.0F, 15.0F, 0.0F, 0.0F, 0.0F));
        var p_fins = root.addOrReplaceChild("fins", CubeListBuilder.create().texOffs(0, 24).addBox(0.0F, 0.0F, 0.0F, 0F, 10F, 10F), PartPose.offsetAndRotation(-1.0F, 16.0F, 16.0F, 0.9220296F, 0.0F, 0.0F));
        var p_leftfin = root.addOrReplaceChild("leftfin", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, 0.0F, 0.0F, 0F, 3F, 7F), PartPose.offsetAndRotation(2.0F, 16.0F, 6.0F, -0.6108652F, 1.134464F, -0.6108652F));
        var p_rightfin = root.addOrReplaceChild("rightfin", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, 0.0F, 0.0F, 0F, 3F, 7F), PartPose.offsetAndRotation(-4.0F, 16.0F, 6.0F, -0.6283185F, -1.134464F, 0.6108652F));
        return LayerDefinition.create(mesh, 64, 64).bakeRoot();
    }

    static final class Pose extends CreaturePose {
        private final ModelPart body, head, jaw, topfin, bbody, fins, leftfin, rightfin;
        Pose(ModelPart root, float wingspeed, float scale) {
            super(root, wingspeed, scale);
            body = root.getChild("body");
            head = root.getChild("head");
            jaw = root.getChild("jaw");
            topfin = root.getChild("topfin");
            bbody = root.getChild("bbody");
            fins = root.getChild("fins");
            leftfin = root.getChild("leftfin");
            rightfin = root.getChild("rightfin");
        }
        @Override void animate(CreatureFrame state, float f, float f1, float f2, float f3, float f4) {
            float f5 = 0.0625F;
            float newangle = 0.0f;
            newangle = cos((float)(f2 * 0.7f * wingspeed)) * (float)Math.PI * 0.15f;
            leftfin.yRot = 1.15f + newangle;
            newangle = cos((float)(f2 * 1.5f * wingspeed)) * (float)Math.PI * 0.15f;
            rightfin.yRot = -0.9f + newangle;
            fins.yRot = newangle = cos((float)(f2 * 1.5f * wingspeed)) * (float)Math.PI * 0.25f;
            newangle = cos((float)(f2 * 0.5f * wingspeed)) * (float)Math.PI * 0.1f;
            jaw.xRot = 0.5f + newangle;
        }
    }
}
