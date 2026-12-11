package port.orespawn;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** ModelEasterBunny of OreSpawn 1.7.10 (texture 64x128): constructor boxes and render() animation, translated line by line. */
final class EasterBunnyModel {
    private EasterBunnyModel() {}
    static ModelPart create() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var p_body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 44).addBox(-3.0F, 0.0F, -3.0F, 6F, 6F, 7F), PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(0, 58).addBox(-2.0F, 0.0F, -2.0F, 4F, 4F, 4F), PartPose.offsetAndRotation(0.0F, 19.0F, 6.0F, 0.0F, 0.0F, 0.0F));
        var p_lfoot = root.addOrReplaceChild("lfoot", CubeListBuilder.create().texOffs(0, 30).addBox(-1.0F, 2.0F, -5.0F, 3F, 1F, 7F), PartPose.offsetAndRotation(3.0F, 21.0F, 1.0F, 0.0F, 0.0F, 0.0F));
        var p_lleg = root.addOrReplaceChild("lleg", CubeListBuilder.create().texOffs(0, 20).addBox(0.0F, -2.0F, -2.0F, 1F, 4F, 5F), PartPose.offsetAndRotation(3.0F, 21.0F, 1.0F, 0.0F, 0.0F, 0.0F));
        var p_upperbody = root.addOrReplaceChild("upperbody", CubeListBuilder.create().texOffs(42, 27).addBox(-2.0F, 0.0F, -2.0F, 4F, 1F, 5F), PartPose.offsetAndRotation(0.0F, 16.0F, -1.0F, 0.0F, 0.0F, 0.0F));
        var p_head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(40, 17).addBox(-2.5F, 0.0F, -2.0F, 5F, 4F, 5F), PartPose.offsetAndRotation(0.0F, 12.0F, -2.0F, 0.0F, 0.0F, 0.0F));
        var p_nose = root.addOrReplaceChild("nose", CubeListBuilder.create().texOffs(44, 9).addBox(-1.0F, -1.0F, 0.0F, 2F, 2F, 1F), PartPose.offsetAndRotation(0.0F, 15.0F, -5.0F, 0.0F, 0.0F, 0.0F));
        var p_lear = root.addOrReplaceChild("lear", CubeListBuilder.create().texOffs(54, 0).addBox(0.0F, -10.0F, -1.0F, 1F, 10F, 3F), PartPose.offsetAndRotation(2.0F, 13.0F, -1.0F, -0.2268928F, 0.0F, 0.0F));
        var p_lpaw = root.addOrReplaceChild("lpaw", CubeListBuilder.create().texOffs(6, 7).addBox(0.0F, 0.0F, 0.0F, 1F, 3F, 1F), PartPose.offsetAndRotation(0.5F, 19.0F, -4.0F, 0.0F, 0.0F, 0.0F));
        var p_rleg = root.addOrReplaceChild("rleg", CubeListBuilder.create().texOffs(21, 20).addBox(0.0F, -2.0F, -2.0F, 1F, 4F, 5F), PartPose.offsetAndRotation(-4.0F, 21.0F, 1.0F, 0.0F, 0.0F, 0.0F));
        var p_rfoot = root.addOrReplaceChild("rfoot", CubeListBuilder.create().texOffs(21, 30).addBox(-1.0F, 2.0F, -5.0F, 3F, 1F, 7F), PartPose.offsetAndRotation(-4.0F, 21.0F, 1.0F, 0.0F, 0.0F, 0.0F));
        var p_rear = root.addOrReplaceChild("rear", CubeListBuilder.create().texOffs(32, 0).addBox(0.0F, -10.0F, -1.0F, 1F, 10F, 3F), PartPose.offsetAndRotation(-3.0F, 13.0F, -1.0F, -0.418879F, 0.0F, 0.0F));
        var p_rpaw = root.addOrReplaceChild("rpaw", CubeListBuilder.create().texOffs(0, 7).addBox(0.0F, 0.0F, 0.0F, 1F, 3F, 1F), PartPose.offsetAndRotation(-1.5F, 19.0F, -4.0F, 0.0F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 64, 128).bakeRoot();
    }

    static final class Pose extends CreaturePose {
        private final ModelPart body, tail, lfoot, lleg, upperbody, head, nose, lear, lpaw, rleg, rfoot, rear, rpaw;
        Pose(ModelPart root, float wingspeed, float scale) {
            super(root, wingspeed, scale);
            body = root.getChild("body");
            tail = root.getChild("tail");
            lfoot = root.getChild("lfoot");
            lleg = root.getChild("lleg");
            upperbody = root.getChild("upperbody");
            head = root.getChild("head");
            nose = root.getChild("nose");
            lear = root.getChild("lear");
            lpaw = root.getChild("lpaw");
            rleg = root.getChild("rleg");
            rfoot = root.getChild("rfoot");
            rear = root.getChild("rear");
            rpaw = root.getChild("rpaw");
        }
        @Override void animate(CreatureFrame state, float f, float f1, float f2, float f3, float f4) {
            float f5 = 0.0625F;
            float newangle = 0.0f;
            float newangle2 = 0.0f;
            if ((double)f1 > 0.1) {
                newangle = cos((float)(f2 * 2.6f * wingspeed)) * (float)Math.PI * 0.15f * f1;
                newangle2 = cos((float)(f2 * 1.3f * wingspeed)) * (float)Math.PI * 0.1f * f1;
            } else {
                newangle = 0.0f;
                newangle2 = cos((float)(f2 * 1.3f * wingspeed)) * (float)Math.PI * 0.01f;
            }
            lleg.xRot = lfoot.xRot = newangle;
            rleg.xRot = rfoot.xRot = -newangle;
            lear.xRot = -0.226f + newangle2;
            rear.xRot = -0.418f - newangle2;
        }
    }
}
