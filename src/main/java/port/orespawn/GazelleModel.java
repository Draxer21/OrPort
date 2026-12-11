package port.orespawn;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** ModelGazelle of OreSpawn 1.7.10 (texture 64x64): constructor boxes and render() animation, translated line by line. */
final class GazelleModel {
    private GazelleModel() {}
    static ModelPart create() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var p_Chest = root.addOrReplaceChild("Chest", CubeListBuilder.create().texOffs(12, 57).addBox(0.0F, 0.0F, 0.0F, 5F, 2F, 3F), PartPose.offsetAndRotation(-2.5F, 8.0F, -6.0F, 2.342252F, 0.0F, 0.0F));
        var p_lfleg1 = root.addOrReplaceChild("lfleg1", CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, 0.0F, 0.0F, 2F, 6F, 3F), PartPose.offsetAndRotation(2.0F, 6.0F, -6.0F, 0.2974289F, 0.0F, 0.0F));
        var p_lrleg2 = root.addOrReplaceChild("lrleg2", CubeListBuilder.create().texOffs(16, 49).addBox(0.0F, 5.0F, -1.0F, 2F, 2F, 6F), PartPose.offsetAndRotation(2.0F, 4.0F, 3.0F, 0.1858931F, 0.0F, 0.0F));
        var p_lrleg1 = root.addOrReplaceChild("lrleg1", CubeListBuilder.create().texOffs(23, 31).addBox(0.0F, 0.0F, 0.0F, 2F, 6F, 3F), PartPose.offsetAndRotation(2.0F, 4.0F, 3.0F, 0.0F, 0.0F, 0.0F));
        var p_rfleg3 = root.addOrReplaceChild("rfleg3", CubeListBuilder.create().texOffs(40, 49).addBox(0.0F, 10.0F, 6.0F, 2F, 6F, 2F), PartPose.offsetAndRotation(-4.0F, 5.966667F, -6.0F, -0.4089647F, 0.0F, 0.0F));
        var p_rrleg2 = root.addOrReplaceChild("rrleg2", CubeListBuilder.create().texOffs(16, 49).addBox(0.0F, 5.0F, -1.0F, 2F, 2F, 6F), PartPose.offsetAndRotation(-4.0F, 4.0F, 3.0F, 0.1858931F, 0.0F, 0.0F));
        var p_rrleg3 = root.addOrReplaceChild("rrleg3", CubeListBuilder.create().texOffs(32, 11).addBox(0.0F, 4.0F, 5.0F, 2F, 12F, 2F), PartPose.offsetAndRotation(-4.0F, 3.966667F, 3.0F, -0.0743572F, 0.0F, 0.0F));
        var p_rfleg2 = root.addOrReplaceChild("rfleg2", CubeListBuilder.create().texOffs(24, 11).addBox(0.0F, 2.0F, 2.0F, 2F, 12F, 2F), PartPose.offsetAndRotation(-4.0F, 5.966667F, -6.0F, -0.0743572F, 0.0F, 0.0F));
        var p_lrleg4 = root.addOrReplaceChild("lrleg4", CubeListBuilder.create().texOffs(32, 49).addBox(0.0F, 11.0F, 9.5F, 2F, 6F, 2F), PartPose.offsetAndRotation(2.0F, 4.0F, 3.0F, -0.4089647F, 0.0F, 0.0F));
        var p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(0, 49).addBox(0.0F, 0.0F, 0.0F, 4F, 4F, 4F), PartPose.offsetAndRotation(-2.0F, 0.0F, 4.0F, 0.9666439F, 0.0F, 0.0F));
        var p_lear = root.addOrReplaceChild("lear", CubeListBuilder.create().texOffs(18, 0).addBox(-5.0F, -3.0F, 2.0F, 3F, 2F, 1F), PartPose.offsetAndRotation(0.0F, -9.0F, -6.0F, -0.1047198F, 1.570796F, 0.0F));
        var p_rrleg1 = root.addOrReplaceChild("rrleg1", CubeListBuilder.create().texOffs(23, 31).addBox(0.0F, 0.0F, 0.0F, 2F, 6F, 3F), PartPose.offsetAndRotation(-4.0F, 4.0F, 3.0F, 0.0F, 0.0F, 0.0F));
        var p_rfleg1 = root.addOrReplaceChild("rfleg1", CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, 0.0F, 0.0F, 2F, 6F, 3F), PartPose.offsetAndRotation(-4.0F, 6.0F, -6.0F, 0.2974289F, 0.0F, 0.0F));
        var p_lrleg3 = root.addOrReplaceChild("lrleg3", CubeListBuilder.create().texOffs(32, 11).addBox(0.0F, 4.0F, 5.0F, 2F, 12F, 2F), PartPose.offsetAndRotation(2.0F, 3.966667F, 3.0F, -0.0743572F, 0.0F, 0.0F));
        var p_lfleg2 = root.addOrReplaceChild("lfleg2", CubeListBuilder.create().texOffs(24, 11).addBox(0.0F, 2.0F, 2.0F, 2F, 12F, 2F), PartPose.offsetAndRotation(2.0F, 5.966667F, -6.0F, -0.0743572F, 0.0F, 0.0F));
        var p_rrleg5 = root.addOrReplaceChild("rrleg5", CubeListBuilder.create().texOffs(0, 58).addBox(-0.5F, 17.0F, 2.0F, 3F, 3F, 3F), PartPose.offsetAndRotation(-4.0F, 4.0F, 3.0F, 0.0F, 0.0F, 0.0F));
        var p_rrleg4 = root.addOrReplaceChild("rrleg4", CubeListBuilder.create().texOffs(32, 49).addBox(0.0F, 11.0F, 9.5F, 2F, 6F, 2F), PartPose.offsetAndRotation(-4.0F, 3.966667F, 3.0F, -0.4089647F, 0.0F, 0.0F));
        var p_lfleg3 = root.addOrReplaceChild("lfleg3", CubeListBuilder.create().texOffs(40, 49).addBox(0.0F, 10.0F, 6.0F, 2F, 6F, 2F), PartPose.offsetAndRotation(2.0F, 5.966667F, -6.0F, -0.4089647F, 0.0F, 0.0F));
        var p_rfleg4 = root.addOrReplaceChild("rfleg4", CubeListBuilder.create().texOffs(0, 58).addBox(-0.5F, 15.0F, -1.0F, 3F, 3F, 3F), PartPose.offsetAndRotation(-4.0F, 6.0F, -6.0F, 0.0F, 0.0F, 0.0F));
        var p_lfleg4 = root.addOrReplaceChild("lfleg4", CubeListBuilder.create().texOffs(0, 58).addBox(-0.5F, 15.0F, -1.0F, 3F, 3F, 3F), PartPose.offsetAndRotation(2.0F, 6.0F, -6.0F, 0.0F, 0.0F, 0.0F));
        var p_lrleg5 = root.addOrReplaceChild("lrleg5", CubeListBuilder.create().texOffs(0, 58).addBox(-0.5F, 17.0F, 2.0F, 3F, 3F, 3F), PartPose.offsetAndRotation(2.0F, 4.0F, 3.0F, 0.0F, 0.0F, 0.0F));
        var p_Body = root.addOrReplaceChild("Body", CubeListBuilder.create().texOffs(0, 12).addBox(0.0F, 0.0F, 0.0F, 6F, 6F, 13F), PartPose.offsetAndRotation(-3.0F, 2.0F, -7.0F, 0.2230717F, 0.0F, 0.0F));
        var p_neck = root.addOrReplaceChild("neck", CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, 0.0F, 0.0F, 5F, 5F, 13F), PartPose.offsetAndRotation(-2.5F, 6.0F, -8.0F, 1.524323F, 0.0F, 0.0F));
        var p_la3 = root.addOrReplaceChild("la3", CubeListBuilder.create().texOffs(4, 12).addBox(0.5F, -12.5F, 3.0F, 1F, 5F, 1F), PartPose.offsetAndRotation(0.0F, -9.0F, -6.0F, -0.3346075F, 0.0F, 0.0F));
        var p_throatfluff = root.addOrReplaceChild("throatfluff", CubeListBuilder.create().texOffs(36, 41).addBox(0.0F, -2.0F, 0.0F, 4F, 3F, 5F), PartPose.offsetAndRotation(-2.0F, 0.0F, -8.0F, 1.07818F, 0.0F, 0.0F));
        var p_rear = root.addOrReplaceChild("rear", CubeListBuilder.create().texOffs(18, 0).addBox(-5.0F, -3.0F, -3.0F, 3F, 2F, 1F), PartPose.offsetAndRotation(0.0F, -9.0F, -6.0F, 0.1047198F, 1.570796F, 0.0F));
        var p_head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-3.0F, -3.0F, -3.0F, 6F, 6F, 6F), PartPose.offsetAndRotation(0.0F, -9.0F, -6.0F, 0.0F, 0.0F, 0.0F));
        var p_ra1 = root.addOrReplaceChild("ra1", CubeListBuilder.create().texOffs(0, 12).addBox(-1.5F, -5.0F, 0.0F, 1F, 4F, 1F), PartPose.offsetAndRotation(0.0F, -9.0F, -6.0F, -0.3717861F, 0.0F, 0.0F));
        var p_la1 = root.addOrReplaceChild("la1", CubeListBuilder.create().texOffs(0, 12).addBox(0.5F, -5.0F, 0.0F, 1F, 4F, 1F), PartPose.offsetAndRotation(0.0F, -9.0F, -6.0F, -0.3717861F, 0.0F, 0.0F));
        var p_la2 = root.addOrReplaceChild("la2", CubeListBuilder.create().texOffs(0, 17).addBox(0.5F, -8.5F, -3.0F, 1F, 5F, 1F), PartPose.offsetAndRotation(0.0F, -9.0F, -6.0F, -1.041001F, 0.0F, 0.0F));
        var p_ra2 = root.addOrReplaceChild("ra2", CubeListBuilder.create().texOffs(0, 17).addBox(-1.5F, -8.5F, -3.0F, 1F, 5F, 1F), PartPose.offsetAndRotation(0.0F, -9.0F, -6.0F, -1.041001F, 0.0F, 0.0F));
        var p_ra3 = root.addOrReplaceChild("ra3", CubeListBuilder.create().texOffs(4, 12).addBox(-1.5F, -12.5F, 3.0F, 1F, 5F, 1F), PartPose.offsetAndRotation(0.0F, -9.0F, -6.0F, -0.3346075F, 0.0F, 0.0F));
        var p_nose = root.addOrReplaceChild("nose", CubeListBuilder.create().texOffs(24, 0).addBox(-2.5F, 0.0F, -7.0F, 5F, 3F, 5F), PartPose.offsetAndRotation(0.0F, -9.0F, -6.0F, 0.0F, 0.0F, 0.0F));
        var p_mouth = root.addOrReplaceChild("mouth", CubeListBuilder.create().texOffs(28, 57).addBox(-2.0F, 2.0F, -6.0F, 4F, 2F, 5F), PartPose.offsetAndRotation(0.0F, -9.0F, -6.0F, 0.0F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 64, 64).bakeRoot();
    }

    static final class Pose extends CreaturePose {
        private final ModelPart Chest, lfleg1, lrleg2, lrleg1, rfleg3, rrleg2, rrleg3, rfleg2, lrleg4, tail, lear, rrleg1, rfleg1, lrleg3, lfleg2, rrleg5, rrleg4, lfleg3, rfleg4, lfleg4, lrleg5, Body, neck, la3, throatfluff, rear, head, ra1, la1, la2, ra2, ra3, nose, mouth;
        Pose(ModelPart root, float wingspeed, float scale) {
            super(root, wingspeed, scale);
            Chest = root.getChild("Chest");
            lfleg1 = root.getChild("lfleg1");
            lrleg2 = root.getChild("lrleg2");
            lrleg1 = root.getChild("lrleg1");
            rfleg3 = root.getChild("rfleg3");
            rrleg2 = root.getChild("rrleg2");
            rrleg3 = root.getChild("rrleg3");
            rfleg2 = root.getChild("rfleg2");
            lrleg4 = root.getChild("lrleg4");
            tail = root.getChild("tail");
            lear = root.getChild("lear");
            rrleg1 = root.getChild("rrleg1");
            rfleg1 = root.getChild("rfleg1");
            lrleg3 = root.getChild("lrleg3");
            lfleg2 = root.getChild("lfleg2");
            rrleg5 = root.getChild("rrleg5");
            rrleg4 = root.getChild("rrleg4");
            lfleg3 = root.getChild("lfleg3");
            rfleg4 = root.getChild("rfleg4");
            lfleg4 = root.getChild("lfleg4");
            lrleg5 = root.getChild("lrleg5");
            Body = root.getChild("Body");
            neck = root.getChild("neck");
            la3 = root.getChild("la3");
            throatfluff = root.getChild("throatfluff");
            rear = root.getChild("rear");
            head = root.getChild("head");
            ra1 = root.getChild("ra1");
            la1 = root.getChild("la1");
            la2 = root.getChild("la2");
            ra2 = root.getChild("ra2");
            ra3 = root.getChild("ra3");
            nose = root.getChild("nose");
            mouth = root.getChild("mouth");
        }
        @Override void animate(CreatureFrame state, float f, float f1, float f2, float f3, float f4) {
            float f5 = 0.0625F;
            float hf = 0.0f;
            float newangle = 0.0f;
            newangle = (double)f1 > 0.1 ? cos((float)(f2 * 1.1f * wingspeed)) * (float)Math.PI * 0.12f * f1 : 0.0f;
            lfleg1.xRot = 0.297f + newangle;
            lfleg2.xRot = -0.074f + newangle;
            lfleg3.xRot = -0.409f + newangle;
            lfleg4.xRot = newangle;
            rfleg1.xRot = 0.297f - newangle;
            rfleg2.xRot = -0.074f - newangle;
            rfleg3.xRot = -0.409f - newangle;
            rfleg4.xRot = -newangle;
            lrleg1.xRot = -newangle;
            lrleg2.xRot = 0.185f - newangle;
            lrleg3.xRot = -0.074f - newangle;
            lrleg4.xRot = -0.409f - newangle;
            lrleg5.xRot = -newangle;
            rrleg1.xRot = newangle;
            rrleg2.xRot = 0.185f + newangle;
            rrleg3.xRot = -0.074f + newangle;
            rrleg4.xRot = -0.409f + newangle;
            rrleg5.xRot = newangle;
            newangle = cos((float)(f2 * 0.5f)) * (float)Math.PI * 0.02f;
            nose.yRot = head.yRot = (float)Math.toRadians(f3) * 0.45f;
            mouth.yRot = head.yRot;
            lear.yRot = 1.57f + head.yRot + newangle;
            rear.yRot = 1.57f + head.yRot + newangle;
            la1.yRot = head.yRot;
            la2.yRot = head.yRot;
            la3.yRot = head.yRot;
            ra1.yRot = head.yRot;
            ra2.yRot = head.yRot;
            ra3.yRot = head.yRot;
            if (!state.sitting) {
                tail.xRot = 1.0f + cos((float)(f2 * 0.1f)) * (float)Math.PI * 0.06f;
            }
        }
    }
}
