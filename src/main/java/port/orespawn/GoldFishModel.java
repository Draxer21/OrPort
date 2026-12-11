package port.orespawn;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** ModelGoldFish of OreSpawn 1.7.10 (texture 64x64): constructor boxes and render() animation, translated line by line. */
final class GoldFishModel {
    private GoldFishModel() {}
    static ModelPart create() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var p_Body = root.addOrReplaceChild("Body", CubeListBuilder.create().texOffs(0, 15).addBox(-2.0F, -2.0F, 0.0F, 4F, 4F, 10F), PartPose.offsetAndRotation(0.0F, 14.0F, -5.0F, 0.0F, 0.0F, 0.0F));
        var p_Head = root.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(0, 30).addBox(-1.5F, -2.0F, -3.0F, 3F, 4F, 3F), PartPose.offsetAndRotation(0.0F, 14.0F, -5.0F, 0.0F, 0.0F, 0.0F));
        var p_Dorsalfin = root.addOrReplaceChild("Dorsalfin", CubeListBuilder.create().texOffs(29, 0).addBox(0.0F, -6.0F, 0.0F, 0F, 4F, 10F), PartPose.offsetAndRotation(0.0F, 14.0F, -5.0F, 0.0F, 0.0F, 0.0F));
        var p_Mouth = root.addOrReplaceChild("Mouth", CubeListBuilder.create().texOffs(0, 38).addBox(-1.5F, 0.6F, -3.5F, 3F, 3F, 3F), PartPose.offsetAndRotation(0.0F, 14.0F, -5.0F, -0.7853982F, 0.0F, 0.0F));
        var p_Jaw = root.addOrReplaceChild("Jaw", CubeListBuilder.create().texOffs(13, 30).addBox(-1.0F, 0.0F, -3.0F, 3F, 1F, 3F), PartPose.offsetAndRotation(-0.5F, 15.6F, -7.4F, -0.2284419F, 0.0F, 0.0F));
        var p_Pectoralfin1 = root.addOrReplaceChild("Pectoralfin1", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, -1.5F, 0.0F, 0F, 3F, 5F), PartPose.offsetAndRotation(-2.0F, 14.0F, -3.0F, -0.2974289F, -0.3346075F, 0.0F));
        var p_Pectoralfin2 = root.addOrReplaceChild("Pectoralfin2", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, -1.5F, 0.0F, 0F, 3F, 5F), PartPose.offsetAndRotation(2.0F, 14.0F, -3.0F, -0.2974216F, 0.3346145F, 0.0F));
        var p_Pectoralfin3 = root.addOrReplaceChild("Pectoralfin3", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, -1.5F, 0.0F, 0F, 3F, 5F), PartPose.offsetAndRotation(-2.0F, 14.0F, 1.0F, -0.2974289F, -0.3346075F, 0.0F));
        var p_Pectoralfin4 = root.addOrReplaceChild("Pectoralfin4", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, -1.5F, 0.0F, 0F, 3F, 5F), PartPose.offsetAndRotation(2.0F, 14.0F, 1.0F, -0.2974289F, 0.3346145F, 0.0F));
        var p_Bottomfin = root.addOrReplaceChild("Bottomfin", CubeListBuilder.create().texOffs(20, 8).addBox(0.0F, 2.0F, 6.0F, 0F, 3F, 4F), PartPose.offsetAndRotation(0.0F, 14.0F, -5.0F, 0.0F, 0.0F, 0.0F));
        var p_Tail1 = root.addOrReplaceChild("Tail1", CubeListBuilder.create().texOffs(29, 15).addBox(-1.5F, -2.0F, 0.0F, 3F, 4F, 6F), PartPose.offsetAndRotation(0.0F, 14.0F, 5.0F, 0.0F, 0.0F, 0.0F));
        var p_Tail2 = root.addOrReplaceChild("Tail2", CubeListBuilder.create().texOffs(0, 8).addBox(-1.0F, -1.5F, 6.0F, 2F, 3F, 4F), PartPose.offsetAndRotation(0.0F, 14.0F, 5.0F, 0.0F, 0.0F, 0.0F));
        var p_Caudalfin1 = root.addOrReplaceChild("Caudalfin1", CubeListBuilder.create().texOffs(13, 35).addBox(-0.5F, 5.5F, 6.0F, 1F, 3F, 4F), PartPose.offsetAndRotation(0.0F, 14.0F, 5.0F, 0.8179294F, 0.0F, 0.0F));
        var p_Caudalfin2 = root.addOrReplaceChild("Caudalfin2", CubeListBuilder.create().texOffs(15, 35).addBox(-0.5F, 5.5F, 6.0F, 1F, 4F, 3F), PartPose.offsetAndRotation(0.0F, 14.0F, 5.0F, 0.8179294F, 0.0F, 0.0F));
        var p_Bottomfin1 = root.addOrReplaceChild("Bottomfin1", CubeListBuilder.create().texOffs(20, 0).addBox(-1.0F, 2.0F, 1.0F, 0F, 5F, 2F), PartPose.offsetAndRotation(0.0F, 14.0F, -5.0F, 0.2974289F, 0.0F, 0.3346145F));
        var p_Bottomfin2 = root.addOrReplaceChild("Bottomfin2", CubeListBuilder.create().texOffs(20, 0).addBox(1.0F, 2.0F, 1.0F, 0F, 5F, 2F), PartPose.offsetAndRotation(0.0F, 14.0F, -5.0F, 0.2974289F, 0.0F, -0.3346075F));
        return LayerDefinition.create(mesh, 64, 64).bakeRoot();
    }

    static final class Pose extends CreaturePose {
        private final ModelPart Body, Head, Dorsalfin, Mouth, Jaw, Pectoralfin1, Pectoralfin2, Pectoralfin3, Pectoralfin4, Bottomfin, Tail1, Tail2, Caudalfin1, Caudalfin2, Bottomfin1, Bottomfin2;
        Pose(ModelPart root, float wingspeed, float scale) {
            super(root, wingspeed, scale);
            Body = root.getChild("Body");
            Head = root.getChild("Head");
            Dorsalfin = root.getChild("Dorsalfin");
            Mouth = root.getChild("Mouth");
            Jaw = root.getChild("Jaw");
            Pectoralfin1 = root.getChild("Pectoralfin1");
            Pectoralfin2 = root.getChild("Pectoralfin2");
            Pectoralfin3 = root.getChild("Pectoralfin3");
            Pectoralfin4 = root.getChild("Pectoralfin4");
            Bottomfin = root.getChild("Bottomfin");
            Tail1 = root.getChild("Tail1");
            Tail2 = root.getChild("Tail2");
            Caudalfin1 = root.getChild("Caudalfin1");
            Caudalfin2 = root.getChild("Caudalfin2");
            Bottomfin1 = root.getChild("Bottomfin1");
            Bottomfin2 = root.getChild("Bottomfin2");
        }
        @Override void animate(CreatureFrame state, float f, float f1, float f2, float f3, float f4) {
            float f5 = 0.0625F;
            float newangle = 0.0f;
            newangle = cos((float)(f2 * 1.3f * wingspeed)) * (float)Math.PI * 0.15f;
            Pectoralfin1.yRot = 0.4f + newangle;
            newangle = cos((float)(f2 * 1.2f * wingspeed)) * (float)Math.PI * 0.15f;
            Pectoralfin2.yRot = -0.4f + newangle;
            newangle = cos((float)(f2 * 1.1f * wingspeed)) * (float)Math.PI * 0.15f;
            Pectoralfin3.yRot = 0.4f + newangle;
            newangle = cos((float)(f2 * 1.0f * wingspeed)) * (float)Math.PI * 0.15f;
            Pectoralfin4.yRot = -0.4f + newangle;
            Bottomfin1.yRot = newangle = cos((float)(f2 * 1.7f * wingspeed)) * (float)Math.PI * 0.25f;
            Bottomfin2.yRot = -newangle;
            newangle = cos((float)(f2 * 0.7f * wingspeed)) * (float)Math.PI * 0.1f;
            Jaw.xRot = -0.25f + newangle;
        }
    }
}
