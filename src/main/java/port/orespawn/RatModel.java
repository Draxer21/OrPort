package port.orespawn;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** ModelRat of OreSpawn 1.7.10 (texture 64x64): constructor boxes and render() animation, translated line by line. */
final class RatModel {
    private RatModel() {}
    static ModelPart create() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var p_body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(27, 0).addBox(-2.0F, -1.0F, 0.0F, 5F, 3F, 10F), PartPose.offsetAndRotation(0.0F, 20.0F, -3.0F, 0.0F, 0.0F, 0.0F));
        var p_tail1 = root.addOrReplaceChild("tail1", CubeListBuilder.create().texOffs(0, 30).addBox(-0.5F, -1.0F, 0.0F, 2F, 2F, 9F), PartPose.offsetAndRotation(0.0F, 21.0F, 7.0F, 0.0F, 0.0F, 0.0F));
        var p_tail2 = root.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(0, 43).addBox(0.0F, 0.0F, 0.0F, 1F, 1F, 12F), PartPose.offsetAndRotation(0.0F, 21.0F, 16.0F, 0.0F, 0.0F, 0.0F));
        var p_lfleg = root.addOrReplaceChild("lfleg", CubeListBuilder.create().texOffs(0, 14).addBox(0.0F, 0.0F, 0.0F, 1F, 2F, 1F), PartPose.offsetAndRotation(2.0F, 22.0F, -2.0F, 0.0F, 0.0F, 0.0F));
        var p_rfleg = root.addOrReplaceChild("rfleg", CubeListBuilder.create().texOffs(10, 14).addBox(0.0F, 0.0F, 0.0F, 1F, 2F, 1F), PartPose.offsetAndRotation(-2.0F, 22.0F, -2.0F, 0.0F, 0.0F, 0.0F));
        var p_lrleg = root.addOrReplaceChild("lrleg", CubeListBuilder.create().texOffs(0, 18).addBox(0.0F, 0.0F, 0.0F, 2F, 4F, 2F), PartPose.offsetAndRotation(2.0F, 20.0F, 4.0F, 0.0F, 0.0F, 0.0F));
        var p_rrleg = root.addOrReplaceChild("rrleg", CubeListBuilder.create().texOffs(9, 18).addBox(0.0F, 0.0F, 0.0F, 2F, 4F, 2F), PartPose.offsetAndRotation(-3.0F, 20.0F, 4.0F, 0.0F, 0.0F, 0.0F));
        var p_body2 = root.addOrReplaceChild("body2", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, 0.0F, 0.0F, 1F, 1F, 6F), PartPose.offsetAndRotation(0.0F, 18.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var p_head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(27, 17).addBox(-1.0F, -2.0F, -3.0F, 3F, 2F, 4F), PartPose.offsetAndRotation(0.0F, 22.0F, -4.0F, 0.0F, 0.0F, 0.0F));
        var p_nose = root.addOrReplaceChild("nose", CubeListBuilder.create().texOffs(27, 25).addBox(0.0F, -1.0F, -5.0F, 1F, 1F, 2F), PartPose.offsetAndRotation(0.0F, 22.0F, -4.0F, 0.0F, 0.0F, 0.0F));
        var p_lear = root.addOrReplaceChild("lear", CubeListBuilder.create().texOffs(0, 9).addBox(0.0F, 0.0F, 0.0F, 1F, 1F, 1F), PartPose.offsetAndRotation(1.5F, 19.5F, -4.0F, 0.0F, 0.0F, 0.0F));
        var p_rear = root.addOrReplaceChild("rear", CubeListBuilder.create().texOffs(5, 9).addBox(0.0F, 0.0F, 0.0F, 1F, 1F, 1F), PartPose.offsetAndRotation(-1.5F, 19.5F, -4.0F, 0.0F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 64, 64).bakeRoot();
    }

    static final class Pose extends CreaturePose {
        private final ModelPart body, tail1, tail2, lfleg, rfleg, lrleg, rrleg, body2, head, nose, lear, rear;
        Pose(ModelPart root, float wingspeed, float scale) {
            super(root, wingspeed, scale);
            body = root.getChild("body");
            tail1 = root.getChild("tail1");
            tail2 = root.getChild("tail2");
            lfleg = root.getChild("lfleg");
            rfleg = root.getChild("rfleg");
            lrleg = root.getChild("lrleg");
            rrleg = root.getChild("rrleg");
            body2 = root.getChild("body2");
            head = root.getChild("head");
            nose = root.getChild("nose");
            lear = root.getChild("lear");
            rear = root.getChild("rear");
        }
        @Override void animate(CreatureFrame state, float f, float f1, float f2, float f3, float f4) {
            float f5 = 0.0625F;
            float newangle = 0.0f;
            newangle = (double)f1 > 0.1 ? cos((float)(f2 * 1.7f * wingspeed)) * (float)Math.PI * 0.25f * f1 : 0.0f;
            rfleg.xRot = newangle;
            lfleg.xRot = -newangle;
            rrleg.xRot = -newangle;
            lrleg.xRot = newangle;
            newangle = state.activity != 0 ? cos((float)(f2 * 1.5f * wingspeed)) * (float)Math.PI * 0.25f : cos((float)(f2 * 0.4f * wingspeed)) * (float)Math.PI * 0.05f;
            tail1.yRot = newangle * 0.5f;
            tail2.yRot = newangle * 1.25f;
            tail2.z = tail1.z + (float)Math.cos(tail1.yRot) * 9.0f;
            tail2.x = tail1.x + (float)Math.sin(tail1.yRot) * 9.0f;
        }
    }
}
