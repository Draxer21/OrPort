package port.orespawn;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** ModelChipmunk of OreSpawn 1.7.10 (texture 64x32): constructor boxes and render() animation, translated line by line. */
final class ChipmunkModel {
    private ChipmunkModel() {}
    static ModelPart create() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var p_Cheek2 = root.addOrReplaceChild("Cheek2", CubeListBuilder.create().texOffs(14, 0).addBox(0.5F, -1.5F, -3.5F, 2F, 2F, 2F), PartPose.offsetAndRotation(0.0F, 20.0F, -3.0F, 0.0F, 0.0F, 0.0F));
        var p_Leg1 = root.addOrReplaceChild("Leg1", CubeListBuilder.create().texOffs(22, 7).addBox(0.0F, 0.0F, 0.0F, 1F, 1F, 1F), PartPose.offsetAndRotation(-2.0F, 23.0F, -4.0F, 0.0F, 0.0F, 0.0F));
        var p_Leg2 = root.addOrReplaceChild("Leg2", CubeListBuilder.create().texOffs(22, 9).addBox(0.0F, 0.0F, 0.0F, 1F, 1F, 1F), PartPose.offsetAndRotation(1.0F, 23.0F, -4.0F, 0.0F, 0.0F, 0.0F));
        var p_Leg3 = root.addOrReplaceChild("Leg3", CubeListBuilder.create().texOffs(22, 11).addBox(0.0F, 0.0F, 0.0F, 1F, 1F, 1F), PartPose.offsetAndRotation(1.0F, 23.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var p_Leg4 = root.addOrReplaceChild("Leg4", CubeListBuilder.create().texOffs(22, 13).addBox(0.0F, 0.0F, 0.0F, 1F, 1F, 1F), PartPose.offsetAndRotation(-2.0F, 23.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var p_Tail2 = root.addOrReplaceChild("Tail2", CubeListBuilder.create().texOffs(28, 15).addBox(-0.5F, 1.0F, 2.5F, 3F, 3F, 4F), PartPose.offsetAndRotation(-1.0F, 20.0F, 1.0F, 0.7662421F, 0.0F, 0.0F));
        var p_Neck = root.addOrReplaceChild("Neck", CubeListBuilder.create().texOffs(26, 9).addBox(0.0F, 0.0F, 0.0F, 3F, 2F, 4F), PartPose.offsetAndRotation(-1.5F, 22.0F, -5.0F, 1.570796F, 0.0F, 0.0F));
        var p_Head = root.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, -3.0F, 0.0F, 4F, 4F, 3F), PartPose.offsetAndRotation(0.0F, 20.0F, -3.0F, 1.570796F, 0.0F, 0.0F));
        var p_MouthUnder = root.addOrReplaceChild("MouthUnder", CubeListBuilder.create().texOffs(20, 4).addBox(-1.0F, -1.9F, -3.8F, 2F, 2F, 1F), PartPose.offsetAndRotation(0.0F, 20.0F, -3.0F, 0.0F, 0.0F, 0.0F));
        var p_Cheek1 = root.addOrReplaceChild("Cheek1", CubeListBuilder.create().texOffs(22, 0).addBox(-2.5F, -1.5F, -3.5F, 2F, 2F, 2F), PartPose.offsetAndRotation(0.0F, 20.0F, -3.0F, 0.0F, 0.0F, 0.0F));
        var p_Ear2 = root.addOrReplaceChild("Ear2", CubeListBuilder.create().texOffs(18, 11).addBox(1.0F, 0.0F, 3.0F, 1F, 1F, 1F), PartPose.offsetAndRotation(0.0F, 20.0F, -3.0F, 1.570796F, 0.0F, 0.0F));
        var p_Nose = root.addOrReplaceChild("Nose", CubeListBuilder.create().texOffs(18, 7).addBox(-0.5F, -2.0F, -4.2F, 1F, 1F, 1F), PartPose.offsetAndRotation(0.0F, 20.0F, -3.0F, 0.0F, 0.0F, 0.0F));
        var p_Ear1 = root.addOrReplaceChild("Ear1", CubeListBuilder.create().texOffs(18, 9).addBox(-2.0F, 0.0F, 3.0F, 1F, 1F, 1F), PartPose.offsetAndRotation(0.0F, 20.0F, -3.0F, 1.570796F, 0.0F, 0.0F));
        var p_Body = root.addOrReplaceChild("Body", CubeListBuilder.create().texOffs(0, 7).addBox(0.0F, 0.0F, 0.0F, 4F, 3F, 5F), PartPose.offsetAndRotation(-2.0F, 20.0F, -4.0F, 0.0F, 0.0F, 0.0F));
        var p_BodyTail = root.addOrReplaceChild("BodyTail", CubeListBuilder.create().texOffs(0, 15).addBox(0.0F, 0.0F, 0.0F, 5F, 4F, 3F), PartPose.offsetAndRotation(-2.5F, 19.0F, -1.0F, 0.0F, 0.0F, 0.0F));
        var p_Tail1 = root.addOrReplaceChild("Tail1", CubeListBuilder.create().texOffs(16, 15).addBox(0.0F, 0.0F, 0.0F, 2F, 2F, 4F), PartPose.offsetAndRotation(-1.0F, 20.0F, 1.0F, 0.3064968F, 0.0F, 0.0F));
        var p_Hat1 = root.addOrReplaceChild("Hat1", CubeListBuilder.create().texOffs(40, 0).addBox(-2.5F, -4.0F, -4.0F, 5F, 1F, 5F), PartPose.offsetAndRotation(0.0F, 20.0F, -3.0F, 0.0F, 0.0F, 0.0F));
        var p_Hat2 = root.addOrReplaceChild("Hat2", CubeListBuilder.create().texOffs(40, 0).addBox(-2.0F, -6.0F, -3.0F, 4F, 2F, 4F), PartPose.offsetAndRotation(0.0F, 20.0F, -3.0F, 0.0F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 64, 32).bakeRoot();
    }

    static final class Pose extends CreaturePose {
        private final ModelPart Cheek2, Leg1, Leg2, Leg3, Leg4, Tail2, Neck, Head, MouthUnder, Cheek1, Ear2, Nose, Ear1, Body, BodyTail, Tail1, Hat1, Hat2;
        Pose(ModelPart root, float wingspeed, float scale) {
            super(root, wingspeed, scale);
            Cheek2 = root.getChild("Cheek2");
            Leg1 = root.getChild("Leg1");
            Leg2 = root.getChild("Leg2");
            Leg3 = root.getChild("Leg3");
            Leg4 = root.getChild("Leg4");
            Tail2 = root.getChild("Tail2");
            Neck = root.getChild("Neck");
            Head = root.getChild("Head");
            MouthUnder = root.getChild("MouthUnder");
            Cheek1 = root.getChild("Cheek1");
            Ear2 = root.getChild("Ear2");
            Nose = root.getChild("Nose");
            Ear1 = root.getChild("Ear1");
            Body = root.getChild("Body");
            BodyTail = root.getChild("BodyTail");
            Tail1 = root.getChild("Tail1");
            Hat1 = root.getChild("Hat1");
            Hat2 = root.getChild("Hat2");
        }
        @Override void animate(CreatureFrame state, float f, float f1, float f2, float f3, float f4) {
            float f5 = 0.0625F;
            Hat1.visible = false;
            Hat2.visible = false;
            float hf = 0.0f;
            float newangle = 0.0f;
            newangle = (double)f1 > 0.1 ? cos((float)(f2 * 2.3f * wingspeed)) * (float)Math.PI * 0.25f * f1 : 0.0f;
            Leg1.xRot = newangle;
            Leg3.xRot = newangle;
            Leg2.xRot = -newangle;
            Leg4.xRot = -newangle;
            Nose.yRot = Head.yRot = (float)Math.toRadians(f3) * 0.45f;
            Ear1.yRot = Head.yRot;
            Ear2.yRot = Head.yRot;
            MouthUnder.yRot = Head.yRot;
            Cheek1.yRot = Head.yRot;
            Cheek2.yRot = Head.yRot;
            Hat1.yRot = Head.yRot;
            Hat2.yRot = Head.yRot;
            if (!state.sitting) {
                Tail1.xRot = 0.306f + cos((float)(f2 * 0.25f)) * (float)Math.PI * 0.06f;
                newangle = cos((float)(f2 * 1.3f * wingspeed)) * (float)Math.PI * 0.25f * f1;
                Tail1.xRot += newangle;
                Tail2.xRot = 0.306f + Tail1.xRot;
            }
            if (state.ri1 != 0) {
                Hat1.visible = true;
                if (state.ri1 > 1) {
                    Hat2.visible = true;
                }
            }
        }
    }
}
