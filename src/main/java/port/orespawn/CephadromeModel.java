package port.orespawn;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** ModelCephadrome of OreSpawn 1.7.10 (texture 512x256): constructor boxes and render() animation, translated line by line. */
final class CephadromeModel {
    private CephadromeModel() {}
    static ModelPart create() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var p_leftfoot = root.addOrReplaceChild("leftfoot", CubeListBuilder.create().texOffs(41, 194).addBox(-2.0F, 34.0F, -12.0F, 9F, 4F, 10F), PartPose.offsetAndRotation(7.0F, -14.0F, 17.0F, 0.0F, 0.0F, 0.0F));
        var p_butt = root.addOrReplaceChild("butt", CubeListBuilder.create().texOffs(367, 235).addBox(0.0F, 0.0F, -2.0F, 9F, 14F, 6F), PartPose.offsetAndRotation(-4.5F, -8.0F, 29.0F, -0.8726646F, 0.0F, 0.0F));
        var p_rightfoot = root.addOrReplaceChild("rightfoot", CubeListBuilder.create().texOffs(41, 170).addBox(-7.0F, 34.0F, -12.0F, 9F, 4F, 10F), PartPose.offsetAndRotation(-7.0F, -14.0F, 17.0F, 0.0F, 0.0F, 0.0F));
        var p_topfin1 = root.addOrReplaceChild("topfin1", CubeListBuilder.create().texOffs(64, 112).addBox(-3.0F, -2.0F, -30.0F, 6F, 3F, 30F), PartPose.offsetAndRotation(0.0F, -15.0F, -7.0F, -1.850049F, 0.0F, 0.0F));
        var p_topfin2 = root.addOrReplaceChild("topfin2", CubeListBuilder.create().texOffs(69, 81).addBox(-3.0F, -2.0F, -25.0F, 6F, 3F, 25F), PartPose.offsetAndRotation(0.0F, -15.0F, -2.0F, -2.076942F, 0.0F, 0.0F));
        var p_topfin3 = root.addOrReplaceChild("topfin3", CubeListBuilder.create().texOffs(-1, 140).addBox(-3.0F, -2.0F, -20.0F, 6F, 3F, 20F), PartPose.offsetAndRotation(0.0F, -16.0F, 3.0F, -2.426008F, 0.0F, 0.0F));
        var p_topfin4 = root.addOrReplaceChild("topfin4", CubeListBuilder.create().texOffs(148, 148).addBox(-3.0F, -2.0F, -10.0F, 6F, 3F, 10F), PartPose.offsetAndRotation(0.0F, -17.0F, 13.0F, -2.635447F, 0.0F, 0.0F));
        var p_leftshoulder = root.addOrReplaceChild("leftshoulder", CubeListBuilder.create().texOffs(144, 236).addBox(0.0F, 0.0F, 1.0F, 6F, 8F, 11F), PartPose.offsetAndRotation(6.0F, -16.0F, -14.0F, -0.1745329F, 0.0F, 0.0F));
        var p_lefwingfin1 = root.addOrReplaceChild("lefwingfin1", CubeListBuilder.create().texOffs(147, 96).addBox(0.0F, -2.0F, -2.0F, 70F, 5F, 3F), PartPose.offsetAndRotation(9.0F, -12.0F, -11.0F, -0.2617994F, -0.1745329F, 0.0F));
        var p_tailfin1 = root.addOrReplaceChild("tailfin1", CubeListBuilder.create().texOffs(168, 0).addBox(-6.0F, -1.0F, 0.0F, 12F, 3F, 30F), PartPose.offsetAndRotation(0.0F, -9.0F, 56.0F, 0.1396263F, 0.0F, 0.0F));
        var p_tailmembrane2 = root.addOrReplaceChild("tailmembrane2", CubeListBuilder.create().texOffs(201, 38).addBox(0.0F, -8.0F, 3.0F, 0F, 10F, 19F), PartPose.offsetAndRotation(0.0F, 0.0F, 56.0F, -0.296706F, 0.0F, 0.0F));
        var p_tailfin2 = root.addOrReplaceChild("tailfin2", CubeListBuilder.create().texOffs(186, 184).addBox(-4.0F, 0.0F, 0.0F, 8F, 2F, 27F), PartPose.offsetAndRotation(0.0F, -7.0F, 56.0F, -0.1919862F, 0.0F, 0.0F));
        var p_tailfin4 = root.addOrReplaceChild("tailfin4", CubeListBuilder.create().texOffs(186, 137).addBox(-4.0F, 1.0F, 1.0F, 8F, 3F, 22F), PartPose.offsetAndRotation(0.0F, -3.0F, 56.0F, -0.837758F, 0.0F, 0.0F));
        var p_tailfin3 = root.addOrReplaceChild("tailfin3", CubeListBuilder.create().texOffs(185, 216).addBox(-4.0F, 0.0F, 1.0F, 8F, 2F, 23F), PartPose.offsetAndRotation(0.0F, -5.0F, 57.0F, -0.5759587F, 0.0F, 0.0F));
        var p_tailmembrane1 = root.addOrReplaceChild("tailmembrane1", CubeListBuilder.create().texOffs(245, 38).addBox(0.0F, 0.0F, 4.0F, 0F, 11F, 21F), PartPose.offsetAndRotation(0.0F, -9.0F, 56.0F, 0.1396263F, 0.0F, 0.0F));
        var p_topmem1 = root.addOrReplaceChild("topmem1", CubeListBuilder.create().texOffs(25, 0).addBox(0.0F, -25.0F, 0.0F, 0F, 24F, 10F), PartPose.offsetAndRotation(0.0F, -15.0F, -6.0F, -0.2617994F, 0.0F, 0.0F));
        var p_topmem2 = root.addOrReplaceChild("topmem2", CubeListBuilder.create().texOffs(135, 0).addBox(1.0F, -22.0F, 0.0F, 0F, 20F, 10F), PartPose.offsetAndRotation(-1.0F, -15.0F, -2.0F, -0.5235988F, 0.0F, 0.0F));
        var p_topmem3 = root.addOrReplaceChild("topmem3", CubeListBuilder.create().texOffs(258, 0).addBox(0.0F, -18.0F, 0.0F, 0F, 18F, 8F), PartPose.offsetAndRotation(0.0F, -16.0F, 3.0F, -0.8901179F, 0.0F, 0.0F));
        var p_topmem4 = root.addOrReplaceChild("topmem4", CubeListBuilder.create().texOffs(282, 0).addBox(0.0F, -9.0F, 0.0F, 0F, 9F, 10F), PartPose.offsetAndRotation(0.0F, -17.0F, 13.0F, -1.117011F, 0.0F, 0.0F));
        var p_neck1 = root.addOrReplaceChild("neck1", CubeListBuilder.create().texOffs(404, 235).addBox(-6.0F, -5.0F, -10.0F, 10F, 9F, 10F), PartPose.offsetAndRotation(1.0F, -6.0F, -33.0F, 0.3665191F, 0.0F, 0.0F));
        var p_body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(28, 220).addBox(-6.0F, -11.0F, -10.0F, 12F, 15F, 19F), PartPose.offsetAndRotation(0.0F, -7.0F, 3.0F, 0.1745329F, 0.0F, 0.0F));
        var p_chest1 = root.addOrReplaceChild("chest1", CubeListBuilder.create().texOffs(98, 210).addBox(-3.0F, -4.0F, -2.0F, 10F, 11F, 5F), PartPose.offsetAndRotation(-2.0F, -6.0F, -13.0F, 1.029744F, 0.0F, 0.0F));
        var p_leftleg1 = root.addOrReplaceChild("leftleg1", CubeListBuilder.create().texOffs(135, 183).addBox(-1.0F, 0.0F, -4.0F, 7F, 18F, 10F), PartPose.offsetAndRotation(7.0F, -14.0F, 17.0F, -0.5759587F, 0.0F, 0.0F));
        var p_mouth = root.addOrReplaceChild("mouth", CubeListBuilder.create().texOffs(92, 150).addBox(-7.0F, 1.0F, 3.0F, 14F, 15F, 4F), PartPose.offsetAndRotation(0.0F, -6.0F, -43.0F, -0.8726646F, 0.0F, 0.0F));
        var p_neck2 = root.addOrReplaceChild("neck2", CubeListBuilder.create().texOffs(152, 110).addBox(-6.0F, -5.0F, -17.0F, 11F, 10F, 17F), PartPose.offsetAndRotation(0.5F, -10.0F, -19.0F, 0.2617994F, 0.0F, 0.0F));
        var p_head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(275, 219).addBox(-10.0F, -3.0F, -16.0F, 20F, 7F, 16F), PartPose.offsetAndRotation(0.0F, -6.0F, -43.0F, 0.5061455F, 0.0F, 0.0F));
        var p_hammerhead = root.addOrReplaceChild("hammerhead", CubeListBuilder.create().texOffs(258, 134).addBox(-18.0F, -2.0F, -15.0F, 36F, 6F, 14F), PartPose.offsetAndRotation(0.0F, -6.0F, -43.0F, 0.4537856F, 0.0F, 0.0F));
        var p_chest = root.addOrReplaceChild("chest", CubeListBuilder.create().texOffs(100, 15).addBox(-3.0F, -3.0F, 0.0F, 9F, 29F, 7F), PartPose.offsetAndRotation(-1.5F, 0.0F, -5.0F, 1.413717F, 0.0F, 0.0F));
        var p_neck3 = root.addOrReplaceChild("neck3", CubeListBuilder.create().texOffs(264, 173).addBox(-6.0F, -5.0F, -16.0F, 12F, 11F, 16F), PartPose.offsetAndRotation(0.0F, -11.0F, -6.0F, 0.0872665F, 0.0F, 0.0F));
        var p_tail1 = root.addOrReplaceChild("tail1", CubeListBuilder.create().texOffs(51, 5).addBox(-5.0F, -6.0F, 0.0F, 10F, 13F, 14F), PartPose.offsetAndRotation(0.0F, -10.0F, 22.0F, -0.1745329F, 0.0F, 0.0F));
        var p_rightleg1 = root.addOrReplaceChild("rightleg1", CubeListBuilder.create().texOffs(94, 175).addBox(-6.0F, 0.0F, -4.0F, 7F, 18F, 10F), PartPose.offsetAndRotation(-7.0F, -14.0F, 17.0F, -0.5759587F, 0.0F, 0.0F));
        var p_leftleg2 = root.addOrReplaceChild("leftleg2", CubeListBuilder.create().texOffs(28, 112).addBox(-1.0F, 6.0F, -17.0F, 7F, 12F, 7F), PartPose.offsetAndRotation(7.0F, -14.0F, 17.0F, 0.9773844F, 0.0F, 0.0F));
        var p_rightleg2 = root.addOrReplaceChild("rightleg2", CubeListBuilder.create().texOffs(32, 90).addBox(-6.0F, 6.0F, -17.0F, 7F, 12F, 7F), PartPose.offsetAndRotation(-7.0F, -14.0F, 17.0F, 0.9773844F, 0.0F, 0.0F));
        var p_body2 = root.addOrReplaceChild("body2", CubeListBuilder.create().texOffs(400, 179).addBox(0.0F, 3.0F, 3.0F, 12F, 16F, 16F), PartPose.offsetAndRotation(-6.0F, -23.0F, 6.0F, -0.1919862F, 0.0F, 0.0F));
        var p_leftleg3 = root.addOrReplaceChild("leftleg3", CubeListBuilder.create().texOffs(351, 192).addBox(-1.0F, 17.0F, 10.0F, 7F, 17F, 6F), PartPose.offsetAndRotation(7.0F, -14.0F, 17.0F, -0.5235988F, 0.0F, 0.0F));
        var p_rightleg3 = root.addOrReplaceChild("rightleg3", CubeListBuilder.create().texOffs(323, 192).addBox(-6.0F, 17.0F, 10.0F, 7F, 17F, 6F), PartPose.offsetAndRotation(-7.0F, -14.0F, 17.0F, -0.5235988F, 0.0F, 0.0F));
        var p_tail2 = root.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(51, 55).addBox(-6.0F, -6.0F, 0.0F, 9F, 12F, 14F), PartPose.offsetAndRotation(1.5F, -7.0F, 35.0F, -0.1396263F, 0.0F, 0.0F));
        var p_tail3 = root.addOrReplaceChild("tail3", CubeListBuilder.create().texOffs(105, 52).addBox(-5.0F, -6.0F, 0.0F, 8F, 11F, 14F), PartPose.offsetAndRotation(1.0F, -5.0F, 48.0F, -0.1396263F, 0.0F, 0.0F));
        var p_tailmembrane3 = root.addOrReplaceChild("tailmembrane3", CubeListBuilder.create().texOffs(155, 38).addBox(0.0F, -10.0F, 0.0F, 0F, 10F, 18F), PartPose.offsetAndRotation(0.0F, 2.0F, 56.0F, -0.837758F, 0.0F, 0.0F));
        var p_leftwingfin2 = root.addOrReplaceChild("leftwingfin2", CubeListBuilder.create().texOffs(160, 83).addBox(0.0F, -2.0F, 0.0F, 64F, 4F, 2F), PartPose.offsetAndRotation(9.0F, -12.0F, -11.0F, -0.2617994F, -0.4363323F, 0.0F));
        var p_leftwingfin3 = root.addOrReplaceChild("leftwingfin3", CubeListBuilder.create().texOffs(209, 106).addBox(0.0F, -2.0F, 0.0F, 48F, 4F, 2F), PartPose.offsetAndRotation(9.0F, -11.0F, -10.0F, -0.2617994F, -0.7853982F, 0.0F));
        var p_leftwingfin4 = root.addOrReplaceChild("leftwingfin4", CubeListBuilder.create().texOffs(233, 120).addBox(0.0F, 0.0F, 0.0F, 37F, 4F, 2F), PartPose.offsetAndRotation(9.0F, -13.0F, -6.0F, -0.2617994F, -1.186824F, 0.0F));
        var p_leftwingmembrane = root.addOrReplaceChild("leftwingmembrane", CubeListBuilder.create().texOffs(300, 27).addBox(3.0F, 0.0F, 0.0F, 64F, 0F, 34F), PartPose.offsetAndRotation(9.0F, -13.0F, -10.0F, -0.0872665F, -0.1745329F, 0.0F));
        var p_rightshoulder = root.addOrReplaceChild("rightshoulder", CubeListBuilder.create().texOffs(0, 193).addBox(0.0F, 0.0F, 0.0F, 6F, 8F, 11F), PartPose.offsetAndRotation(-12.0F, -16.0F, -13.0F, -0.1745329F, 0.0F, 0.0F));
        var p_rightwingfin1 = root.addOrReplaceChild("rightwingfin1", CubeListBuilder.create().texOffs(344, 109).addBox(-69.0F, -2.0F, 0.0F, 69F, 5F, 3F), PartPose.offsetAndRotation(-10.0F, -12.0F, -13.0F, -0.2617994F, 0.1745329F, 0.0F));
        var p_rightwingfin2 = root.addOrReplaceChild("rightwingfin2", CubeListBuilder.create().texOffs(349, 119).addBox(-63.0F, -2.0F, 0.0F, 64F, 4F, 2F), PartPose.offsetAndRotation(-9.0F, -12.0F, -11.0F, -0.2617994F, 0.4363323F, 0.0F));
        var p_rightwingfin3 = root.addOrReplaceChild("rightwingfin3", CubeListBuilder.create().texOffs(368, 128).addBox(-49.0F, 0.0F, 0.0F, 48F, 4F, 2F), PartPose.offsetAndRotation(-9.0F, -13.0F, -9.0F, -0.2617994F, 0.7679449F, 0.0F));
        var p_rightwingfin4 = root.addOrReplaceChild("rightwingfin4", CubeListBuilder.create().texOffs(379, 137).addBox(-35.0F, 0.0F, 0.0F, 37F, 4F, 2F), PartPose.offsetAndRotation(-9.0F, -13.0F, -6.0F, -0.2617994F, 1.186824F, 0.0F));
        var p_rightwingmembrane = root.addOrReplaceChild("rightwingmembrane", CubeListBuilder.create().texOffs(300, 67).addBox(-67.0F, -1.0F, 0.0F, 64F, 0F, 34F), PartPose.offsetAndRotation(-9.0F, -12.0F, -12.0F, -0.0872665F, 0.1745329F, 0.0F));
        var p_hammerhead2 = root.addOrReplaceChild("hammerhead2", CubeListBuilder.create().texOffs(258, 157).addBox(-25.0F, 0.0F, -14.0F, 50F, 4F, 7F), PartPose.offsetAndRotation(0.0F, -7.0F, -43.0F, 0.4537856F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 512, 256).bakeRoot();
    }

    static final class Pose extends CreaturePose {
        private final ModelPart leftfoot, butt, rightfoot, topfin1, topfin2, topfin3, topfin4, leftshoulder, lefwingfin1, tailfin1, tailmembrane2, tailfin2, tailfin4, tailfin3, tailmembrane1, topmem1, topmem2, topmem3, topmem4, neck1, body, chest1, leftleg1, mouth, neck2, head, hammerhead, chest, neck3, tail1, rightleg1, leftleg2, rightleg2, body2, leftleg3, rightleg3, tail2, tail3, tailmembrane3, leftwingfin2, leftwingfin3, leftwingfin4, leftwingmembrane, rightshoulder, rightwingfin1, rightwingfin2, rightwingfin3, rightwingfin4, rightwingmembrane, hammerhead2;
        Pose(ModelPart root, float wingspeed, float scale) {
            super(root, wingspeed, scale);
            leftfoot = root.getChild("leftfoot");
            butt = root.getChild("butt");
            rightfoot = root.getChild("rightfoot");
            topfin1 = root.getChild("topfin1");
            topfin2 = root.getChild("topfin2");
            topfin3 = root.getChild("topfin3");
            topfin4 = root.getChild("topfin4");
            leftshoulder = root.getChild("leftshoulder");
            lefwingfin1 = root.getChild("lefwingfin1");
            tailfin1 = root.getChild("tailfin1");
            tailmembrane2 = root.getChild("tailmembrane2");
            tailfin2 = root.getChild("tailfin2");
            tailfin4 = root.getChild("tailfin4");
            tailfin3 = root.getChild("tailfin3");
            tailmembrane1 = root.getChild("tailmembrane1");
            topmem1 = root.getChild("topmem1");
            topmem2 = root.getChild("topmem2");
            topmem3 = root.getChild("topmem3");
            topmem4 = root.getChild("topmem4");
            neck1 = root.getChild("neck1");
            body = root.getChild("body");
            chest1 = root.getChild("chest1");
            leftleg1 = root.getChild("leftleg1");
            mouth = root.getChild("mouth");
            neck2 = root.getChild("neck2");
            head = root.getChild("head");
            hammerhead = root.getChild("hammerhead");
            chest = root.getChild("chest");
            neck3 = root.getChild("neck3");
            tail1 = root.getChild("tail1");
            rightleg1 = root.getChild("rightleg1");
            leftleg2 = root.getChild("leftleg2");
            rightleg2 = root.getChild("rightleg2");
            body2 = root.getChild("body2");
            leftleg3 = root.getChild("leftleg3");
            rightleg3 = root.getChild("rightleg3");
            tail2 = root.getChild("tail2");
            tail3 = root.getChild("tail3");
            tailmembrane3 = root.getChild("tailmembrane3");
            leftwingfin2 = root.getChild("leftwingfin2");
            leftwingfin3 = root.getChild("leftwingfin3");
            leftwingfin4 = root.getChild("leftwingfin4");
            leftwingmembrane = root.getChild("leftwingmembrane");
            rightshoulder = root.getChild("rightshoulder");
            rightwingfin1 = root.getChild("rightwingfin1");
            rightwingfin2 = root.getChild("rightwingfin2");
            rightwingfin3 = root.getChild("rightwingfin3");
            rightwingfin4 = root.getChild("rightwingfin4");
            rightwingmembrane = root.getChild("rightwingmembrane");
            hammerhead2 = root.getChild("hammerhead2");
        }
        @Override void animate(CreatureFrame state, float f, float f1, float f2, float f3, float f4) {
            float f5 = 0.0625F;
            float newangle = 0.0f;
            float lspeed = 0.0f;
            float pi4 = 0.7853982f;
            float tailspeed = 0.76f;
            float tailamp = 0.1f;
            if ((double)f1 > 0.001) {
                lspeed = state.lspeed * state.lspeed;
                lspeed = (float)Math.sqrt(lspeed);
                newangle = cos((float)(f2 * 0.75f * wingspeed)) * (float)Math.PI * lspeed * 0.4f;
                if ((double)newangle > 0.5) {
                    newangle = 0.75f;
                }
                if ((double)newangle < -0.5) {
                    newangle = -0.75f;
                }
            } else {
                newangle = 0.0f;
            }
            if (state.activity != 0) {
                newangle = 1.0f;
                rightleg1.xRot = -0.58f + newangle;
                rightleg2.xRot = 0.98f + newangle;
                rightleg3.xRot = -0.52f + newangle;
                rightfoot.xRot = newangle;
                leftleg1.xRot = -0.58f + newangle;
                leftleg2.xRot = 0.98f + newangle;
                leftleg3.xRot = -0.52f + newangle;
                leftfoot.xRot = newangle;
            } else {
                rightleg1.xRot = -0.58f + newangle;
                rightleg2.xRot = 0.98f + newangle;
                rightleg3.xRot = -0.52f + newangle;
                rightfoot.xRot = newangle;
                leftleg1.xRot = -0.58f - newangle;
                leftleg2.xRot = 0.98f - newangle;
                leftleg3.xRot = -0.52f - newangle;
                leftfoot.xRot = -newangle;
            }
            newangle = state.activity != 0 ? cos((float)(f2 * 0.55f * wingspeed)) * (float)Math.PI * 0.28f : ((state.attacking ? 1 : 0) == 0 ? -0.85f + cos((float)(f2 * 0.2f * wingspeed)) * (float)Math.PI * 0.028f : -0.65f + cos((float)(f2 * 0.9f * wingspeed)) * (float)Math.PI * 0.068f);
            lefwingfin1.zRot = newangle;
            leftwingfin2.zRot = newangle;
            leftwingfin3.zRot = newangle;
            leftwingfin4.zRot = newangle;
            leftwingmembrane.zRot = newangle;
            rightwingfin1.zRot = -newangle;
            rightwingfin2.zRot = -newangle;
            rightwingfin3.zRot = -newangle;
            rightwingfin4.zRot = -newangle;
            rightwingmembrane.zRot = -newangle;
            newangle = cos((float)(f2 * 0.15f * wingspeed)) * (float)Math.PI * 0.05f;
            topfin1.xRot = -1.85f - Math.abs(newangle);
            topmem1.xRot = -0.26f - Math.abs(newangle);
            topfin2.xRot = -2.07f - Math.abs(newangle / 2.0f);
            topmem2.xRot = -0.52f - Math.abs(newangle / 2.0f);
            topfin3.xRot = -2.42f - Math.abs(newangle / 4.0f);
            topmem3.xRot = -0.89f - Math.abs(newangle / 4.0f);
            topfin4.xRot = -2.63f - Math.abs(newangle / 8.0f);
            topmem4.xRot = -1.11f - Math.abs(newangle / 8.0f);
            if (state.activity == 0 && (state.attacking ? 1 : 0) == 0) {
                tailspeed = 0.22f;
                tailamp = 0.03f;
            }
            tail1.yRot = cos((float)(f2 * tailspeed * wingspeed)) * (float)Math.PI * 0.04f;
            tail2.z = tail1.z + (float)Math.cos(tail1.yRot) * 13.0f;
            tail2.x = tail1.x + 1.5f + (float)Math.sin(tail1.yRot) * 13.0f;
            tail2.yRot = cos((float)(f2 * tailspeed * wingspeed - pi4)) * (float)Math.PI * tailamp;
            tail3.z = tail2.z + (float)Math.cos(tail2.yRot) * 13.0f;
            tail3.x = tail2.x - 0.5f + (float)Math.sin(tail2.yRot) * 13.0f;
            tail3.yRot = cos((float)(f2 * tailspeed * wingspeed - 2.0f * pi4)) * (float)Math.PI * tailamp;
            tailfin1.z = tail3.z + (float)Math.cos(tail3.yRot) * 10.0f;
            tailfin1.x = tail3.x - 1.0f + (float)Math.sin(tail3.yRot) * 10.0f;
            tailfin1.yRot = cos((float)(f2 * tailspeed * wingspeed - 3.0f * pi4)) * (float)Math.PI * tailamp;
            tailfin2.z = tailfin1.z;
            tailfin2.x = tailfin1.x;
            tailfin2.yRot = tailfin1.yRot;
            tailfin3.z = tailfin1.z;
            tailfin3.x = tailfin1.x;
            tailfin3.yRot = tailfin1.yRot;
            tailfin4.z = tailfin1.z;
            tailfin4.x = tailfin1.x;
            tailfin4.yRot = tailfin1.yRot;
            tailmembrane1.z = tailfin1.z;
            tailmembrane1.x = tailfin1.x;
            tailmembrane1.yRot = tailfin1.yRot;
            tailmembrane2.z = tailfin1.z;
            tailmembrane2.x = tailfin1.x;
            tailmembrane2.yRot = tailfin1.yRot;
            tailmembrane3.z = tailfin1.z;
            tailmembrane3.x = tailfin1.x;
            tailmembrane3.yRot = tailfin1.yRot;
            if (state.activity == 1) {
                f3 = state.yawDelta * 10.0f;
                f3 = -f3;
                state.rf1 += (f3 - state.rf1) / 50.0f;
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
            neck3.yRot = (float)Math.toRadians(f3) * 0.125f;
            neck2.z = neck3.z - (float)Math.cos(neck3.yRot) * 14.0f;
            neck2.x = neck3.x + 0.5f - (float)Math.sin(neck3.yRot) * 14.0f;
            neck2.yRot = (float)Math.toRadians(f3) * 0.25f;
            neck1.z = neck2.z - (float)Math.cos(neck2.yRot) * 14.0f;
            neck1.x = neck2.x + 0.5f - (float)Math.sin(neck2.yRot) * 14.0f;
            neck1.yRot = (float)Math.toRadians(f3) * 0.5f;
            head.z = neck1.z - (float)Math.cos(neck1.yRot) * 8.0f;
            head.x = neck1.x - (float)Math.sin(neck1.yRot) * 8.0f;
            head.yRot = (float)Math.toRadians(f3) * 0.75f;
            hammerhead.z = head.z;
            hammerhead.x = head.x;
            hammerhead.yRot = head.yRot;
            hammerhead2.z = head.z;
            hammerhead2.x = head.x;
            hammerhead2.yRot = head.yRot;
            mouth.z = head.z;
            mouth.x = head.x;
            mouth.yRot = head.yRot;
            newangle = cos((float)(f2 * 0.5f * wingspeed)) * (float)Math.PI * 0.14f;
            mouth.xRot = (state.attacking ? 1 : 0) != 0 ? -0.61f + newangle : -0.87f;
        }
    }
}
