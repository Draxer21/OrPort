package port.orespawn;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** ModelOstrich of OreSpawn 1.7.10 (texture 256x128): constructor boxes and render() animation, translated line by line. */
final class OstrichModel {
    private OstrichModel() {}
    static ModelPart create() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var p_Body1 = root.addOrReplaceChild("Body1", CubeListBuilder.create().texOffs(0, 28).addBox(-4.0F, 0.0F, 0.0F, 8F, 9F, 8F), PartPose.offsetAndRotation(0.0F, 0.0F, -6.0F, -0.2230717F, 0.0F, 0.0F));
        var p_body2 = root.addOrReplaceChild("body2", CubeListBuilder.create().texOffs(25, 111).addBox(-4.0F, 0.0F, 0.0F, 8F, 8F, 8F), PartPose.offsetAndRotation(0.0F, 2.0F, -1.0F, 0.0F, 0.0F, 0.0F));
        var p_LLeg1 = root.addOrReplaceChild("LLeg1", CubeListBuilder.create().texOffs(25, 70).addBox(-1.0F, 3.0F, -5.0F, 2F, 7F, 3F), PartPose.offsetAndRotation(3.0F, 8.0F, 1.0F, 0.4833219F, 0.0F, 0.0F));
        var p_Rleg1 = root.addOrReplaceChild("Rleg1", CubeListBuilder.create().texOffs(25, 70).addBox(-2.0F, 3.0F, -5.0F, 2F, 7F, 3F), PartPose.offsetAndRotation(-2.0F, 8.0F, 1.0F, 0.4833219F, 0.0F, 0.0F));
        var p_LLeg2 = root.addOrReplaceChild("LLeg2", CubeListBuilder.create().texOffs(29, 59).addBox(-1.0F, 7.0F, 4.0F, 2F, 7F, 3F), PartPose.offsetAndRotation(3.0F, 8.0F, 1.0F, -0.4370552F, 0.0F, 0.0F));
        var p_Lfoot1 = root.addOrReplaceChild("Lfoot1", CubeListBuilder.create().texOffs(29, 50).addBox(-1.0F, 14.0F, -5.0F, 2F, 2F, 6F), PartPose.offsetAndRotation(3.0F, 8.0F, 1.0F, 0.0F, 0.0F, 0.0F));
        var p_RLeg2 = root.addOrReplaceChild("RLeg2", CubeListBuilder.create().texOffs(29, 59).addBox(-2.0F, 7.0F, 4.0F, 2F, 7F, 3F), PartPose.offsetAndRotation(-2.0F, 8.0F, 1.0F, -0.4370552F, 0.0F, 0.0F));
        var p_Lfoot2 = root.addOrReplaceChild("Lfoot2", CubeListBuilder.create().texOffs(0, 9).addBox(-1.0F, 15.0F, -4.0F, 2F, 1F, 5F), PartPose.offsetAndRotation(3.0F, 8.0F, 1.0F, 0.0F, 0.2602503F, 0.0F));
        var p_Lfoot3 = root.addOrReplaceChild("Lfoot3", CubeListBuilder.create().texOffs(0, 9).addBox(-1.0F, 15.0F, -4.0F, 2F, 1F, 5F), PartPose.offsetAndRotation(3.0F, 8.0F, 1.0F, 0.0F, -0.260246F, 0.0F));
        var p_LClaw1 = root.addOrReplaceChild("LClaw1", CubeListBuilder.create().texOffs(16, 10).addBox(0.0F, 14.0F, -7.0F, 0F, 2F, 3F), PartPose.offsetAndRotation(3.0F, 8.0F, 1.0F, 0.0F, 0.0F, 0.0F));
        var p_LClaw2 = root.addOrReplaceChild("LClaw2", CubeListBuilder.create().texOffs(19, 16).addBox(-0.5F, 15.0F, -5.0F, 0F, 1F, 3F), PartPose.offsetAndRotation(3.0F, 8.0F, 1.0F, 0.0F, 0.260246F, 0.0F));
        var p_LClaw3 = root.addOrReplaceChild("LClaw3", CubeListBuilder.create().texOffs(19, 16).addBox(0.5F, 15.0F, -5.0F, 0F, 1F, 3F), PartPose.offsetAndRotation(3.0F, 8.0F, 1.0F, 0.0F, -0.260246F, 0.0F));
        var p_Lfoot4 = root.addOrReplaceChild("Lfoot4", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, 14.0F, -1.0F, 2F, 2F, 4F), PartPose.offsetAndRotation(3.0F, 8.0F, 1.0F, 0.0F, 0.0F, 0.0F));
        var p_LClaw4 = root.addOrReplaceChild("LClaw4", CubeListBuilder.create().texOffs(16, 10).addBox(0.0F, 14.0F, 2.0F, 0F, 2F, 3F), PartPose.offsetAndRotation(3.0F, 8.0F, 1.0F, 0.0F, 0.0F, 0.0F));
        var p_Rfoot1 = root.addOrReplaceChild("Rfoot1", CubeListBuilder.create().texOffs(29, 50).addBox(-2.0F, 14.0F, -5.0F, 2F, 2F, 6F), PartPose.offsetAndRotation(-2.0F, 8.0F, 1.0F, 0.0F, 0.0F, 0.0F));
        var p_Rfoot2 = root.addOrReplaceChild("Rfoot2", CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, 14.0F, -1.0F, 2F, 2F, 4F), PartPose.offsetAndRotation(-2.0F, 8.0F, 1.0F, 0.0F, 0.0F, 0.0F));
        var p_Rclaw1 = root.addOrReplaceChild("Rclaw1", CubeListBuilder.create().texOffs(16, 10).addBox(-1.0F, 14.0F, -7.0F, 0F, 2F, 3F), PartPose.offsetAndRotation(-2.0F, 8.0F, 1.0F, 0.0F, 0.0F, 0.0F));
        var p_Rfoot3 = root.addOrReplaceChild("Rfoot3", CubeListBuilder.create().texOffs(0, 9).addBox(-2.0F, 15.0F, -4.0F, 2F, 1F, 5F), PartPose.offsetAndRotation(-2.0F, 8.0F, 1.0F, 0.0F, -0.260246F, 0.0F));
        var p_Rclaw3 = root.addOrReplaceChild("Rclaw3", CubeListBuilder.create().texOffs(19, 16).addBox(-0.5F, 15.0F, -5.0F, 0F, 1F, 3F), PartPose.offsetAndRotation(-2.0F, 8.0F, 1.0F, 0.0F, -0.260246F, 0.0F));
        var p_Rfoot4 = root.addOrReplaceChild("Rfoot4", CubeListBuilder.create().texOffs(0, 9).addBox(-2.0F, 15.0F, -4.0F, 2F, 1F, 5F), PartPose.offsetAndRotation(-2.0F, 8.0F, 1.0F, 0.0F, 0.2602503F, 0.0F));
        var p_Rclaw2 = root.addOrReplaceChild("Rclaw2", CubeListBuilder.create().texOffs(19, 16).addBox(-1.5F, 15.0F, -5.0F, 0F, 1F, 3F), PartPose.offsetAndRotation(-2.0F, 8.0F, 1.0F, 0.0F, 0.260246F, 0.0F));
        var p_Rclaw4 = root.addOrReplaceChild("Rclaw4", CubeListBuilder.create().texOffs(16, 10).addBox(-1.0F, 14.0F, 2.0F, 0F, 2F, 3F), PartPose.offsetAndRotation(-2.0F, 8.0F, 1.0F, 0.0F, 0.0F, 0.0F));
        var p_Body3 = root.addOrReplaceChild("Body3", CubeListBuilder.create().texOffs(17, 96).addBox(-3.0F, 0.0F, 0.0F, 6F, 7F, 3F), PartPose.offsetAndRotation(0.0F, 2.0F, 6.0F, 0.0F, 0.0F, 0.0F));
        var p_Tail1 = root.addOrReplaceChild("Tail1", CubeListBuilder.create().texOffs(33, 81).addBox(-2.0F, 0.0F, 0.0F, 4F, 0F, 14F), PartPose.offsetAndRotation(0.0F, 3.0F, 9.0F, -0.5948578F, 0.0F, 0.0F));
        var p_Tail2 = root.addOrReplaceChild("Tail2", CubeListBuilder.create().texOffs(36, 97).addBox(-1.0F, 0.0F, 0.0F, 3F, 0F, 13F), PartPose.offsetAndRotation(0.0F, 3.0F, 8.0F, -0.5948578F, 0.3346075F, 0.0F));
        var p_Tail3 = root.addOrReplaceChild("Tail3", CubeListBuilder.create().texOffs(36, 97).addBox(-2.0F, 0.0F, 0.0F, 3F, 0F, 13F), PartPose.offsetAndRotation(0.0F, 3.0F, 8.0F, -0.5948578F, -0.3346145F, 0.0F));
        var p_Body4 = root.addOrReplaceChild("Body4", CubeListBuilder.create().texOffs(17, 89).addBox(-2.0F, 0.0F, 0.0F, 4F, 3F, 3F), PartPose.offsetAndRotation(0.0F, 6.0F, 7.0F, 1.003822F, 0.0F, 0.0F));
        var p_head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(74, 48).addBox(-1.0F, -24.0F, -7.0F, 2F, 2F, 4F), PartPose.offsetAndRotation(0.0F, 5.0F, -7.0F, 0.0F, 0.0F, 0.0F));
        var p_leftleg = root.addOrReplaceChild("leftleg", CubeListBuilder.create().texOffs(0, 16).addBox(-2.0F, 0.0F, -2.0F, 4F, 6F, 5F), PartPose.offsetAndRotation(3.0F, 8.0F, 1.0F, -0.2974289F, 0.0F, 0.0F));
        var p_Neck1 = root.addOrReplaceChild("Neck1", CubeListBuilder.create().texOffs(79, 84).addBox(-1.5F, -21.0F, -2.0F, 3F, 21F, 3F), PartPose.offsetAndRotation(0.0F, 5.0F, -7.0F, 0.0F, -0.0349066F, 0.0F));
        var p_Head1 = root.addOrReplaceChild("Head1", CubeListBuilder.create().texOffs(0, 70).addBox(-2.0F, -25.0F, -3.0F, 4F, 4F, 4F), PartPose.offsetAndRotation(0.0F, 5.0F, -7.0F, 0.0F, 0.0F, 0.0F));
        var p_mouth1 = root.addOrReplaceChild("mouth1", CubeListBuilder.create().texOffs(74, 64).addBox(-1.0F, -22.0F, -6.0F, 2F, 1F, 3F), PartPose.offsetAndRotation(0.0F, 5.0F, -7.0F, 0.0F, 0.0F, 0.0F));
        var p_neck2 = root.addOrReplaceChild("neck2", CubeListBuilder.create().texOffs(0, 99).addBox(-1.0F, -2.0F, -2.0F, 2F, 4F, 3F), PartPose.offsetAndRotation(0.0F, 5.0F, -6.9F, 0.0F, 0.0F, 0.0F));
        var p_rightleg = root.addOrReplaceChild("rightleg", CubeListBuilder.create().texOffs(0, 16).addBox(-3.0F, 0.0F, -2.0F, 4F, 6F, 5F), PartPose.offsetAndRotation(-2.0F, 8.0F, 1.0F, -0.2974216F, 0.0F, 0.0F));
        var p_Lwing = root.addOrReplaceChild("Lwing", CubeListBuilder.create().texOffs(0, 107).addBox(0.0F, 0.0F, 0.0F, 1F, 7F, 11F), PartPose.offsetAndRotation(4.0F, 1.0F, -5.0F, 0.0F, 0.0F, 0.0F));
        var p_Rwing = root.addOrReplaceChild("Rwing", CubeListBuilder.create().texOffs(0, 107).addBox(0.0F, 0.0F, 0.0F, 1F, 7F, 11F), PartPose.offsetAndRotation(-5.0F, 1.0F, -5.0F, 0.0F, 0.0F, 0.0F));
        var p_Hat1 = root.addOrReplaceChild("Hat1", CubeListBuilder.create().texOffs(40, 0).addBox(-2.5F, -26.0F, -4.0F, 5F, 1F, 5F), PartPose.offsetAndRotation(0.0F, 5.0F, -7.0F, 0.0F, 0.0F, 0.0F));
        var p_Hat2 = root.addOrReplaceChild("Hat2", CubeListBuilder.create().texOffs(40, 0).addBox(-2.0F, -28.0F, -3.0F, 4F, 2F, 4F), PartPose.offsetAndRotation(0.0F, 5.0F, -7.0F, 0.0F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 256, 128).bakeRoot();
    }

    static final class Pose extends CreaturePose {
        private final ModelPart Body1, body2, LLeg1, Rleg1, LLeg2, Lfoot1, RLeg2, Lfoot2, Lfoot3, LClaw1, LClaw2, LClaw3, Lfoot4, LClaw4, Rfoot1, Rfoot2, Rclaw1, Rfoot3, Rclaw3, Rfoot4, Rclaw2, Rclaw4, Body3, Tail1, Tail2, Tail3, Body4, head, leftleg, Neck1, Head1, mouth1, neck2, rightleg, Lwing, Rwing, Hat1, Hat2;
        Pose(ModelPart root, float wingspeed, float scale) {
            super(root, wingspeed, scale);
            Body1 = root.getChild("Body1");
            body2 = root.getChild("body2");
            LLeg1 = root.getChild("LLeg1");
            Rleg1 = root.getChild("Rleg1");
            LLeg2 = root.getChild("LLeg2");
            Lfoot1 = root.getChild("Lfoot1");
            RLeg2 = root.getChild("RLeg2");
            Lfoot2 = root.getChild("Lfoot2");
            Lfoot3 = root.getChild("Lfoot3");
            LClaw1 = root.getChild("LClaw1");
            LClaw2 = root.getChild("LClaw2");
            LClaw3 = root.getChild("LClaw3");
            Lfoot4 = root.getChild("Lfoot4");
            LClaw4 = root.getChild("LClaw4");
            Rfoot1 = root.getChild("Rfoot1");
            Rfoot2 = root.getChild("Rfoot2");
            Rclaw1 = root.getChild("Rclaw1");
            Rfoot3 = root.getChild("Rfoot3");
            Rclaw3 = root.getChild("Rclaw3");
            Rfoot4 = root.getChild("Rfoot4");
            Rclaw2 = root.getChild("Rclaw2");
            Rclaw4 = root.getChild("Rclaw4");
            Body3 = root.getChild("Body3");
            Tail1 = root.getChild("Tail1");
            Tail2 = root.getChild("Tail2");
            Tail3 = root.getChild("Tail3");
            Body4 = root.getChild("Body4");
            head = root.getChild("head");
            leftleg = root.getChild("leftleg");
            Neck1 = root.getChild("Neck1");
            Head1 = root.getChild("Head1");
            mouth1 = root.getChild("mouth1");
            neck2 = root.getChild("neck2");
            rightleg = root.getChild("rightleg");
            Lwing = root.getChild("Lwing");
            Rwing = root.getChild("Rwing");
            Hat1 = root.getChild("Hat1");
            Hat2 = root.getChild("Hat2");
        }
        @Override void animate(CreatureFrame state, float f, float f1, float f2, float f3, float f4) {
            float f5 = 0.0625F;
            Hat1.visible = false;
            Hat2.visible = false;
            float hf = 0.0f;
            float newangle = 0.0f;
            float nextangle = 0.0f;
            float lspeed = 0.0f;
            lspeed = state.lspeed * state.lspeed;
            lspeed = (float)Math.sqrt(lspeed);
            newangle = cos((float)(f2 * 1.25f * wingspeed)) * (float)Math.PI * lspeed * 0.4f;
            if ((double)newangle > 0.5) {
                newangle = 0.75f;
            }
            if ((double)newangle < -0.5) {
                newangle = -0.75f;
            }
            leftleg.xRot = -0.297f + newangle;
            LLeg1.xRot = 0.483f + newangle;
            LLeg2.xRot = -0.437f + newangle;
            Lfoot1.xRot = newangle;
            Lfoot2.xRot = newangle;
            Lfoot3.xRot = newangle;
            Lfoot4.xRot = newangle;
            LClaw1.xRot = newangle;
            LClaw2.xRot = newangle;
            LClaw3.xRot = newangle;
            LClaw4.xRot = newangle;
            rightleg.xRot = -0.297f - newangle;
            Rleg1.xRot = 0.483f - newangle;
            RLeg2.xRot = -0.437f - newangle;
            Rfoot1.xRot = -newangle;
            Rfoot2.xRot = -newangle;
            Rfoot3.xRot = -newangle;
            Rfoot4.xRot = -newangle;
            Rclaw1.xRot = -newangle;
            Rclaw2.xRot = -newangle;
            Rclaw3.xRot = -newangle;
            Rclaw4.xRot = -newangle;
            Tail2.xRot = Tail1.xRot = -0.594f + cos((float)(f2 * 0.05f)) * (float)Math.PI * 0.06f;
            Tail3.xRot = Tail1.xRot;
            Tail3.yRot = -0.334f + cos((float)(f2 * 0.061f)) * (float)Math.PI * 0.08f;
            Tail2.yRot = 0.334f - cos((float)(f2 * 0.072f)) * (float)Math.PI * 0.08f;
            if (state.ridden) {
                f3 = state.yawDelta * 20.0f;
                f3 = -f3;
                state.rf1 += (f3 - state.rf1) / 60.0f;
                if (state.rf1 > 50.0f) {
                    state.rf1 = 50.0f;
                }
                if (state.rf1 < -50.0f) {
                    state.rf1 = -50.0f;
                }
                f3 = state.rf1;
            } else {
                f3 /= 2.0f;
            }
            if (state.sitting && 0 == 0) {
                f3 = 0.0f;
                head.xRot = Head1.xRot = 3.1415f;
                mouth1.xRot = Head1.xRot;
                Neck1.xRot = Head1.xRot;
                Hat1.xRot = Head1.xRot;
                Hat2.xRot = Head1.xRot;
            } else {
                head.xRot = Head1.xRot = 0.0f;
                mouth1.xRot = Head1.xRot;
                Neck1.xRot = Head1.xRot;
                Hat1.xRot = Head1.xRot;
                Hat2.xRot = Head1.xRot;
            }
            head.yRot = Head1.yRot = (float)Math.toRadians(f3) * 0.65f;
            mouth1.yRot = Head1.yRot;
            Hat1.yRot = Head1.yRot;
            Hat2.yRot = Head1.yRot;
            newangle = cos((float)(f2 * 1.0f * wingspeed)) * (float)Math.PI * 0.15f;
            nextangle = cos((float)((f2 + 0.3f) * 1.0f * wingspeed)) * (float)Math.PI * 0.15f;
            if (nextangle > 0.0f && newangle < 0.0f) {
                state.ri1 = 0;
                if (state.random.nextInt(3) == 1) {
                    state.ri1 = 1;
                }
            }
            if (state.ri1 == 0) {
                newangle = 0.0f;
            }
            newangle = Math.abs(newangle);
            Lwing.zRot = -newangle;
            Lwing.yRot = newangle / 2.0f;
            Rwing.zRot = newangle;
            Rwing.yRot = -newangle / 2.0f;
            if (0 != 0) {
                Hat1.visible = true;
                if (0 > 1) {
                    Hat2.visible = true;
                }
            }
        }
    }
}
