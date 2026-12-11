package port.orespawn;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** ModelWhale of OreSpawn 1.7.10 (texture 256x256): constructor boxes and render() animation, translated line by line. */
final class WhaleModel {
    private WhaleModel() {}
    static ModelPart create() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var p_belly = root.addOrReplaceChild("belly", CubeListBuilder.create().texOffs(0, 92).addBox(-6.0F, 0.0F, 0.0F, 12F, 2F, 32F), PartPose.offsetAndRotation(0.0F, 22.0F, 6.0F, 0.0F, 0.0F, 0.0F));
        var p_body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 188).addBox(-10.0F, 0.0F, 0.0F, 20F, 12F, 52F), PartPose.offsetAndRotation(0.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var p_back = root.addOrReplaceChild("back", CubeListBuilder.create().texOffs(0, 45).addBox(-4.0F, 0.0F, 0.0F, 8F, 2F, 40F), PartPose.offsetAndRotation(0.0F, 8.0F, 3.0F, 0.0F, 0.0F, 0.0F));
        var p_tail1 = root.addOrReplaceChild("tail1", CubeListBuilder.create().texOffs(186, 0).addBox(-6.0F, 0.0F, 0.0F, 12F, 7F, 14F), PartPose.offsetAndRotation(0.0F, 11.0F, 52.0F, 0.0F, 0.0F, 0.0F));
        var p_tail2 = root.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(186, 24).addBox(-4.0F, 0.0F, 0.0F, 8F, 5F, 10F), PartPose.offsetAndRotation(0.0F, 12.0F, 66.0F, 0.0F, 0.0F, 0.0F));
        var p_tailfin1 = root.addOrReplaceChild("tailfin1", CubeListBuilder.create().texOffs(186, 43).addBox(0.0F, 0.0F, 0.0F, 17F, 2F, 11F), PartPose.offsetAndRotation(2.0F, 13.0F, 74.0F, 0.0872665F, -0.0872665F, 0.0F));
        var p_tailfin2 = root.addOrReplaceChild("tailfin2", CubeListBuilder.create().texOffs(186, 59).addBox(-17.0F, 0.0F, 0.0F, 17F, 2F, 11F), PartPose.offsetAndRotation(-2.0F, 13.0F, 74.0F, 0.0872665F, 0.0872665F, 0.0F));
        var p_backfin = root.addOrReplaceChild("backfin", CubeListBuilder.create().texOffs(0, 15).addBox(-0.5F, 0.0F, 0.0F, 1F, 4F, 8F), PartPose.offsetAndRotation(0.0F, 8.0F, 11.0F, 0.3665191F, 0.0F, 0.0F));
        var p_head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 155).addBox(-8.0F, 0.0F, -16.0F, 16F, 8F, 22F), PartPose.offsetAndRotation(0.0F, 11.0F, -6.0F, 0.0F, 0.0F, 0.0F));
        var p_jaw = root.addOrReplaceChild("jaw", CubeListBuilder.create().texOffs(0, 130).addBox(-7.0F, -1.0F, -20.0F, 14F, 2F, 20F), PartPose.offsetAndRotation(0.0F, 20.0F, 0.0F, 0.0698132F, 0.0F, 0.0F));
        var p_lfin1 = root.addOrReplaceChild("lfin1", CubeListBuilder.create().texOffs(96, 0).addBox(0.0F, -1.0F, -3.0F, 4F, 3F, 6F), PartPose.offsetAndRotation(10.0F, 18.0F, 8.0F, 0.0F, -0.0872665F, 0.0F));
        var p_lfin2 = root.addOrReplaceChild("lfin2", CubeListBuilder.create().texOffs(120, 0).addBox(2.0F, -0.5F, -3.0F, 22F, 2F, 8F), PartPose.offsetAndRotation(10.0F, 18.0F, 8.0F, 0.0F, -0.0872665F, 0.0F));
        var p_rfin1 = root.addOrReplaceChild("rfin1", CubeListBuilder.create().texOffs(96, 12).addBox(-4.0F, -1.0F, -3.0F, 4F, 3F, 6F), PartPose.offsetAndRotation(-10.0F, 18.0F, 8.0F, 0.0F, 0.0872665F, 0.0F));
        var p_rfin2 = root.addOrReplaceChild("rfin2", CubeListBuilder.create().texOffs(120, 13).addBox(-24.0F, -0.5F, -3.0F, 22F, 2F, 8F), PartPose.offsetAndRotation(-10.0F, 18.0F, 8.0F, 0.0F, 0.0872665F, 0.0F));
        return LayerDefinition.create(mesh, 256, 256).bakeRoot();
    }

    static final class Pose extends CreaturePose {
        private final ModelPart belly, body, back, tail1, tail2, tailfin1, tailfin2, backfin, head, jaw, lfin1, lfin2, rfin1, rfin2;
        Pose(ModelPart root, float wingspeed, float scale) {
            super(root, wingspeed, scale);
            belly = root.getChild("belly");
            body = root.getChild("body");
            back = root.getChild("back");
            tail1 = root.getChild("tail1");
            tail2 = root.getChild("tail2");
            tailfin1 = root.getChild("tailfin1");
            tailfin2 = root.getChild("tailfin2");
            backfin = root.getChild("backfin");
            head = root.getChild("head");
            jaw = root.getChild("jaw");
            lfin1 = root.getChild("lfin1");
            lfin2 = root.getChild("lfin2");
            rfin1 = root.getChild("rfin1");
            rfin2 = root.getChild("rfin2");
        }
        @Override void animate(CreatureFrame state, float f, float f1, float f2, float f3, float f4) {
            float f5 = 0.0625F;
            float newangle = cos((float)(f2 * 0.55f)) * (float)Math.PI * 0.15f;
            newangle = (double)f1 > 0.1 ? cos((float)(f2 * 0.3f)) * (float)Math.PI * 0.2f * f1 : cos((float)(f2 * 0.08f)) * (float)Math.PI * 0.05f;
            lfin2.zRot = 0.436f + newangle;
            lfin1.zRot = lfin2.zRot / 2.0f;
            rfin2.zRot = -0.436f - newangle;
            rfin1.zRot = rfin2.zRot / 2.0f;
            newangle = cos((float)(f2 * 0.03f)) * (float)Math.PI * 0.02f;
            jaw.xRot = 0.087f + newangle;
            newangle = (double)f1 > 0.1 ? cos((float)(f2 * 0.4f)) * (float)Math.PI * 0.16f * f1 : cos((float)(f2 * 0.05f)) * (float)Math.PI * 0.03f;
            tail1.xRot = newangle * 0.5f;
            tail2.xRot = newangle * 1.25f;
            tailfin1.xRot = tailfin2.xRot = newangle * 2.25f;
            tail2.z = tail1.z + (float)Math.cos(tail1.xRot) * 14.0f;
            tail2.y = tail1.y - (float)Math.sin(tail1.xRot) * 14.0f;
            tailfin1.z = tailfin2.z = tail2.z + (float)Math.cos(tail2.xRot) * 8.0f;
            tailfin1.y = tailfin2.y = tail2.y - (float)Math.sin(tail2.xRot) * 8.0f;
        }
    }
}
