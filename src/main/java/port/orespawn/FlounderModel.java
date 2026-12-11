package port.orespawn;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** ModelFlounder of OreSpawn 1.7.10 (texture 64x32): constructor boxes and render() animation, translated line by line. */
final class FlounderModel {
    private FlounderModel() {}
    static ModelPart create() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var p_body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 16).addBox(-4.0F, 0.0F, -5.0F, 8F, 1F, 12F), PartPose.offsetAndRotation(0.0F, 22.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var p_head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 5).addBox(-2.0F, 0.0F, 0.0F, 4F, 1F, 2F), PartPose.offsetAndRotation(0.0F, 22.0F, -7.0F, 0.0F, 0.0F, 0.0F));
        var p_tail1 = root.addOrReplaceChild("tail1", CubeListBuilder.create().texOffs(30, 0).addBox(-2.0F, 0.0F, 0.0F, 4F, 1F, 2F), PartPose.offsetAndRotation(0.0F, 22.0F, 7.0F, 0.0F, 0.0F, 0.0F));
        var p_tail2 = root.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(30, 4).addBox(-3.0F, 0.0F, 2.0F, 6F, 1F, 3F), PartPose.offsetAndRotation(0.0F, 22.0F, 7.0F, 0.0F, 0.0F, 0.0F));
        var p_rfin = root.addOrReplaceChild("rfin", CubeListBuilder.create().texOffs(12, 0).addBox(-3.0F, 0.0F, 0.0F, 3F, 1F, 2F), PartPose.offsetAndRotation(-4.0F, 22.0F, -2.0F, 0.0F, 0.0F, 0.0F));
        var p_lfin = root.addOrReplaceChild("lfin", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, 0.0F, 0.0F, 3F, 1F, 2F), PartPose.offsetAndRotation(4.0F, 22.0F, -2.0F, 0.0F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 64, 32).bakeRoot();
    }

    static final class Pose extends CreaturePose {
        private final ModelPart body, head, tail1, tail2, rfin, lfin;
        Pose(ModelPart root, float wingspeed, float scale) {
            super(root, wingspeed, scale);
            body = root.getChild("body");
            head = root.getChild("head");
            tail1 = root.getChild("tail1");
            tail2 = root.getChild("tail2");
            rfin = root.getChild("rfin");
            lfin = root.getChild("lfin");
        }
        @Override void animate(CreatureFrame state, float f, float f1, float f2, float f3, float f4) {
            float f5 = 0.0625F;
            float newangle2;
            float newangle;
            if ((double)f1 > 0.1) {
                newangle = cos((float)(f2 * 1.3f)) * (float)Math.PI * 0.25f * f1;
                newangle2 = cos((float)(f2 * 1.7f)) * (float)Math.PI * 0.25f * f1;
            } else {
                newangle = 0.0f;
                newangle2 = 0.0f;
            }
            lfin.zRot = newangle;
            rfin.zRot = newangle2;
            newangle = (double)f1 > 0.1 ? cos((float)(f2 * 1.2f)) * (float)Math.PI * 0.25f * f1 : cos((float)(f2 * 0.7f)) * (float)Math.PI * 0.05f;
            tail1.xRot = tail2.xRot = newangle;
        }
    }
}
