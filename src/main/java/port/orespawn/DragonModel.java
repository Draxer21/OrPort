package port.orespawn;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** ModelDragon of OreSpawn 1.7.10 (texture 256x128): constructor boxes and render() animation, translated line by line. */
final class DragonModel {
    private DragonModel() {}
    static ModelPart create() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var p_horn1 = root.addOrReplaceChild("horn1", CubeListBuilder.create().texOffs(0, 39).addBox(2.0F, -4.0F, 1.0F, 2F, 2F, 6F), PartPose.offsetAndRotation(0.0F, 6.0F, -23.0F, 0.4089647F, 0.2602503F, 0.0F));
        var p_horn2 = root.addOrReplaceChild("horn2", CubeListBuilder.create().texOffs(0, 39).addBox(-4.0F, -4.0F, 1.0F, 2F, 2F, 6F), PartPose.offsetAndRotation(0.0F, 6.0F, -23.0F, 0.4089647F, -0.2602503F, 0.0F));
        var p_tail6 = root.addOrReplaceChild("tail6", CubeListBuilder.create().texOffs(0, 49).addBox(-1.0F, 0.0F, -2.0F, 2F, 6F, 4F), PartPose.offsetAndRotation(0.0F, 7.0F, 43.0F, 1.570796F, 0.0F, 0.0F));
        var p_wing15 = root.addOrReplaceChild("wing15", CubeListBuilder.create().texOffs(0, 62).addBox(1.0F, -1.0F, 1.0F, 12F, 1F, 8F), PartPose.offsetAndRotation(4.0F, 3.0F, -5.0F, -0.0743572F, -0.4089594F, 0.0F));
        var p_spike1 = root.addOrReplaceChild("spike1", CubeListBuilder.create().texOffs(0, 73).addBox(-1.0F, -3.0F, -5.0F, 2F, 2F, 4F), PartPose.offsetAndRotation(0.0F, 6.0F, -17.0F, 0.0F, 0.0F, 0.0F));
        var p_spike2 = root.addOrReplaceChild("spike2", CubeListBuilder.create().texOffs(0, 73).addBox(-1.0F, -3.0F, -5.0F, 2F, 2F, 4F), PartPose.offsetAndRotation(0.0F, 6.0F, -11.0F, 0.0F, 0.0F, 0.0F));
        var p_spike3 = root.addOrReplaceChild("spike3", CubeListBuilder.create().texOffs(0, 73).addBox(-1.0F, -4.0F, 1.0F, 2F, 2F, 4F), PartPose.offsetAndRotation(0.0F, 7.0F, 25.0F, 0.0F, 0.0F, 0.0F));
        var p_spike4 = root.addOrReplaceChild("spike4", CubeListBuilder.create().texOffs(0, 73).addBox(-1.0F, -2.0F, 0.0F, 2F, 2F, 4F), PartPose.offsetAndRotation(0.0F, 3.0F, -7.0F, 0.0F, 0.0F, 0.0F));
        var p_wing14 = root.addOrReplaceChild("wing14", CubeListBuilder.create().texOffs(0, 62).addBox(-13.0F, -1.0F, 0.0F, 12F, 1F, 8F), PartPose.offsetAndRotation(-4.0F, 3.0F, -5.0F, -0.0698132F, 0.4089656F, 0.0F));
        var p_spike5 = root.addOrReplaceChild("spike5", CubeListBuilder.create().texOffs(0, 73).addBox(-1.0F, -2.0F, 0.0F, 2F, 2F, 4F), PartPose.offsetAndRotation(0.0F, 3.0F, -1.0F, 0.0F, 0.0F, 0.0F));
        var p_spike6 = root.addOrReplaceChild("spike6", CubeListBuilder.create().texOffs(0, 73).addBox(-1.0F, -2.0F, 0.0F, 2F, 2F, 4F), PartPose.offsetAndRotation(0.0F, 3.0F, 5.0F, 0.0F, 0.0F, 0.0F));
        var p_spike7 = root.addOrReplaceChild("spike7", CubeListBuilder.create().texOffs(0, 73).addBox(-1.0F, -4.0F, 1.0F, 2F, 2F, 4F), PartPose.offsetAndRotation(0.0F, 7.0F, 13.0F, 0.0F, 0.0F, 0.0F));
        var p_spike8 = root.addOrReplaceChild("spike8", CubeListBuilder.create().texOffs(0, 73).addBox(-1.0F, -2.0F, 1.0F, 2F, 2F, 4F), PartPose.offsetAndRotation(0.0F, 5.0F, 19.0F, 0.0F, 0.0F, 0.0F));
        var p_spike9 = root.addOrReplaceChild("spike9", CubeListBuilder.create().texOffs(0, 73).addBox(-1.0F, -4.0F, 1.0F, 2F, 2F, 4F), PartPose.offsetAndRotation(0.0F, 7.0F, 31.0F, 0.0F, 0.0F, 0.0F));
        var p_spike10 = root.addOrReplaceChild("spike10", CubeListBuilder.create().texOffs(0, 73).addBox(-1.0F, -4.0F, 2.0F, 2F, 2F, 4F), PartPose.offsetAndRotation(0.0F, 7.0F, 36.0F, 0.0F, 0.0F, 0.0F));
        var p_head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 81).addBox(-4.0F, -4.0F, -8.0F, 8F, 8F, 8F), PartPose.offsetAndRotation(0.0F, 6.0F, -23.0F, 0.0F, 0.0F, 0.0F));
        var p_body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(1, 99).addBox(-6.0F, -10.0F, -7.0F, 12F, 18F, 10F), PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, 1.570796F, 0.0F, 0.0F));
        var p_leg1 = root.addOrReplaceChild("leg1", CubeListBuilder.create().texOffs(47, 112).addBox(-4.0F, -1.0F, -2.0F, 4F, 9F, 5F), PartPose.offsetAndRotation(-4.0F, 11.0F, 8.0F, -0.6320364F, 0.0F, 0.0F));
        var p_leg2 = root.addOrReplaceChild("leg2", CubeListBuilder.create().texOffs(47, 112).addBox(1.0F, -1.0F, -2.0F, 4F, 9F, 5F), PartPose.offsetAndRotation(3.0F, 11.0F, 8.0F, -0.6320364F, 0.0F, 0.0F));
        var p_leg3 = root.addOrReplaceChild("leg3", CubeListBuilder.create().texOffs(18, 47).addBox(-3.0F, -2.0F, -2.0F, 4F, 9F, 4F), PartPose.offsetAndRotation(-4.0F, 11.0F, -5.0F, 0.5576792F, 0.0F, 0.0F));
        var p_leg4 = root.addOrReplaceChild("leg4", CubeListBuilder.create().texOffs(18, 47).addBox(0.0F, -2.0F, -2.0F, 4F, 9F, 4F), PartPose.offsetAndRotation(3.0F, 11.0F, -5.0F, 0.5576792F, 0.0F, 0.0F));
        var p_body2 = root.addOrReplaceChild("body2", CubeListBuilder.create().texOffs(68, 94).addBox(-5.0F, 0.0F, 0.0F, 10F, 22F, 10F), PartPose.offsetAndRotation(0.0F, 12.0F, -10.0F, 1.570796F, 0.0F, 0.0F));
        var p_neck1 = root.addOrReplaceChild("neck1", CubeListBuilder.create().texOffs(43, 85).addBox(-3.0F, -3.0F, 0.0F, 6F, 6F, 6F), PartPose.offsetAndRotation(0.0F, 7.0F, 25.0F, 0.0F, 0.0F, 0.0F));
        var p_body3 = root.addOrReplaceChild("body3", CubeListBuilder.create().texOffs(70, 59).addBox(-4.0F, 0.0F, 0.0F, 8F, 24F, 8F), PartPose.offsetAndRotation(0.0F, 11.0F, -11.0F, 1.570796F, 0.0F, 0.0F));
        var p_neck2 = root.addOrReplaceChild("neck2", CubeListBuilder.create().texOffs(43, 85).addBox(-3.0F, -2.0F, -6.0F, 6F, 6F, 6F), PartPose.offsetAndRotation(0.0F, 6.0F, -11.0F, 0.0F, 0.0F, 0.0F));
        var p_neck3 = root.addOrReplaceChild("neck3", CubeListBuilder.create().texOffs(43, 85).addBox(-3.0F, -2.0F, -6.0F, 6F, 6F, 6F), PartPose.offsetAndRotation(0.0F, 6.0F, -17.0F, 0.0F, 0.0F, 0.0F));
        var p_leg5 = root.addOrReplaceChild("leg5", CubeListBuilder.create().texOffs(47, 99).addBox(0.0F, 3.0F, 3.0F, 4F, 8F, 4F), PartPose.offsetAndRotation(3.0F, 11.0F, -5.0F, -0.5576792F, 0.0F, 0.0F));
        var p_leg6 = root.addOrReplaceChild("leg6", CubeListBuilder.create().texOffs(47, 99).addBox(-3.0F, 3.0F, 3.0F, 4F, 8F, 4F), PartPose.offsetAndRotation(-4.0F, 11.0F, -5.0F, -0.5576792F, 0.0F, 0.0F));
        var p_leg7 = root.addOrReplaceChild("leg7", CubeListBuilder.create().texOffs(38, 73).addBox(1.0F, 2.0F, -8.0F, 4F, 5F, 4F), PartPose.offsetAndRotation(3.0F, 11.0F, 8.0F, 0.8922867F, 0.0F, 0.0F));
        var p_leg9 = root.addOrReplaceChild("leg9", CubeListBuilder.create().texOffs(38, 73).addBox(-4.0F, 2.0F, -8.0F, 4F, 5F, 4F), PartPose.offsetAndRotation(-4.0F, 11.0F, 8.0F, 0.8922867F, 0.0F, 0.0F));
        var p_foot1 = root.addOrReplaceChild("foot1", CubeListBuilder.create().texOffs(43, 63).addBox(-3.0F, 11.0F, -5.0F, 4F, 2F, 6F), PartPose.offsetAndRotation(-4.0F, 11.0F, -5.0F, 0.0F, 0.0F, 0.0F));
        var p_foot2 = root.addOrReplaceChild("foot2", CubeListBuilder.create().texOffs(43, 63).addBox(0.0F, 11.0F, -5.0F, 4F, 2F, 6F), PartPose.offsetAndRotation(3.0F, 11.0F, -5.0F, 0.0F, 0.0F, 0.0F));
        var p_leg10 = root.addOrReplaceChild("leg10", CubeListBuilder.create().texOffs(39, 52).addBox(1.0F, 6.0F, 2.0F, 4F, 5F, 4F), PartPose.offsetAndRotation(3.0F, 11.0F, 8.0F, -0.5576792F, 0.0F, 0.0F));
        var p_leg11 = root.addOrReplaceChild("leg11", CubeListBuilder.create().texOffs(39, 52).addBox(-4.0F, 6.0F, 2.0F, 4F, 5F, 4F), PartPose.offsetAndRotation(-4.0F, 11.0F, 8.0F, -0.5576792F, 0.0F, 0.0F));
        var p_foot3 = root.addOrReplaceChild("foot3", CubeListBuilder.create().texOffs(43, 63).addBox(1.0F, 11.0F, -7.0F, 4F, 2F, 6F), PartPose.offsetAndRotation(3.0F, 11.0F, 8.0F, 0.0F, 0.0F, 0.0F));
        var p_foot4 = root.addOrReplaceChild("foot4", CubeListBuilder.create().texOffs(43, 63).addBox(-4.0F, 11.0F, -7.0F, 4F, 2F, 6F), PartPose.offsetAndRotation(-4.0F, 11.0F, 8.0F, 0.0F, 0.0F, 0.0F));
        var p_tail1 = root.addOrReplaceChild("tail1", CubeListBuilder.create().texOffs(43, 85).addBox(-3.0F, -3.0F, 0.0F, 6F, 6F, 6F), PartPose.offsetAndRotation(0.0F, 7.0F, 13.0F, 0.0F, 0.0F, 0.0F));
        var p_tail2 = root.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(43, 85).addBox(-3.0F, -3.0F, 0.0F, 6F, 6F, 6F), PartPose.offsetAndRotation(0.0F, 7.0F, 19.0F, 0.0F, 0.0F, 0.0F));
        var p_tail3 = root.addOrReplaceChild("tail3", CubeListBuilder.create().texOffs(56, 45).addBox(-3.0F, -3.0F, 0.0F, 4F, 6F, 6F), PartPose.offsetAndRotation(1.0F, 7.0F, 31.0F, 0.0F, 0.0F, 0.0F));
        var p_mouth1 = root.addOrReplaceChild("mouth1", CubeListBuilder.create().texOffs(90, 22).addBox(-3.0F, -1.0F, -15.0F, 6F, 3F, 8F), PartPose.offsetAndRotation(0.0F, 6.0F, -23.0F, 0.0F, 0.0F, 0.0F));
        var p_mouth2 = root.addOrReplaceChild("mouth2", CubeListBuilder.create().texOffs(90, 6).addBox(-2.0F, 1.0F, -5.0F, 4F, 2F, 8F), PartPose.offsetAndRotation(0.0F, 7.0F, -32.0F, 0.0698132F, 0.0F, 0.0F));
        var p_tail5 = root.addOrReplaceChild("tail5", CubeListBuilder.create().texOffs(87, 36).addBox(0.0F, 0.0F, -5.0F, 0F, 11F, 10F), PartPose.offsetAndRotation(0.0F, 7.0F, 49.0F, 1.570796F, 0.0F, 0.0F));
        var p_wing1 = root.addOrReplaceChild("wing1", CubeListBuilder.create().texOffs(26, 40).addBox(0.0F, -1.0F, -1.0F, 11F, 2F, 2F), PartPose.offsetAndRotation(4.0F, 3.0F, -5.0F, 0.0F, -0.4833219F, 0.0F));
        var p_wing2 = root.addOrReplaceChild("wing2", CubeListBuilder.create().texOffs(110, 88).addBox(-1.0F, -1.0F, 0.0F, 2F, 2F, 36F), PartPose.offsetAndRotation(19.0F, 3.0F, -23.0F, 0.0F, 1.041001F, 0.0F));
        var p_wing3 = root.addOrReplaceChild("wing3", CubeListBuilder.create().texOffs(109, 60).addBox(-1.0F, -1.0F, -24.0F, 2F, 2F, 24F), PartPose.offsetAndRotation(12.0F, 3.0F, -1.0F, -0.0090881F, -0.3497888F, 0.0F));
        var p_wing4 = root.addOrReplaceChild("wing4", CubeListBuilder.create().texOffs(26, 40).addBox(-11.0F, -1.0F, -1.0F, 11F, 2F, 2F), PartPose.offsetAndRotation(-4.0F, 3.0F, -5.0F, 0.0F, 0.4833166F, 0.0F));
        var p_wing5 = root.addOrReplaceChild("wing5", CubeListBuilder.create().texOffs(109, 60).addBox(-1.0F, -1.0F, -24.0F, 2F, 2F, 24F), PartPose.offsetAndRotation(-12.0F, 3.0F, -1.0F, -0.0090932F, 0.3323281F, 0.0F));
        var p_wing6 = root.addOrReplaceChild("wing6", CubeListBuilder.create().texOffs(110, 88).addBox(-1.0F, -1.0F, 0.0F, 2F, 2F, 36F), PartPose.offsetAndRotation(-20.0F, 3.0F, -23.0F, 0.0F, -1.041002F, 0.0F));
        var p_wing7 = root.addOrReplaceChild("wing7", CubeListBuilder.create().texOffs(124, 21).addBox(-8.0F, 0.0F, 1.0F, 8F, 1F, 36F), PartPose.offsetAndRotation(19.0F, 2.0F, -23.0F, 0.0F, 1.041001F, 0.0F));
        var p_wing8 = root.addOrReplaceChild("wing8", CubeListBuilder.create().texOffs(122, 10).addBox(-11.0F, -1.0F, 0.0F, 28F, 1F, 8F), PartPose.offsetAndRotation(12.0F, 3.0F, -1.0F, 0.002272F, 1.264073F, -0.0174533F));
        var p_wing9 = root.addOrReplaceChild("wing9", CubeListBuilder.create().texOffs(0, 10).addBox(-25.0F, -1.0F, 7.0F, 18F, 1F, 26F), PartPose.offsetAndRotation(19.0F, 3.0F, -23.0F, 0.002272F, 1.264073F, 0.0F));
        var p_wing10 = root.addOrReplaceChild("wing10", CubeListBuilder.create().texOffs(122, 10).addBox(-23.0F, -1.0F, 0.0F, 33F, 1F, 8F), PartPose.offsetAndRotation(-12.0F, 3.0F, -1.0F, -0.0022689F, -1.226894F, 0.0F));
        var p_wing11 = root.addOrReplaceChild("wing11", CubeListBuilder.create().texOffs(124, 21).addBox(0.0F, -1.0F, 1.0F, 8F, 1F, 36F), PartPose.offsetAndRotation(-20.0F, 3.0F, -23.0F, 0.0F, -1.041002F, 0.0F));
        var p_wing12 = root.addOrReplaceChild("wing12", CubeListBuilder.create().texOffs(0, 10).addBox(7.0F, -1.0F, 7.0F, 18F, 1F, 26F), PartPose.offsetAndRotation(-20.0F, 3.0F, -23.0F, 0.002272F, -1.264072F, 0.0F));
        var p_tail4 = root.addOrReplaceChild("tail4", CubeListBuilder.create().texOffs(56, 45).addBox(-3.0F, -3.0F, 0.0F, 4F, 6F, 6F), PartPose.offsetAndRotation(1.0F, 7.0F, 37.0F, 0.0F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 256, 128).bakeRoot();
    }

    static final class Pose extends CreaturePose {
        private final ModelPart horn1, horn2, tail6, wing15, spike1, spike2, spike3, spike4, wing14, spike5, spike6, spike7, spike8, spike9, spike10, head, body, leg1, leg2, leg3, leg4, body2, neck1, body3, neck2, neck3, leg5, leg6, leg7, leg9, foot1, foot2, leg10, leg11, foot3, foot4, tail1, tail2, tail3, mouth1, mouth2, tail5, wing1, wing2, wing3, wing4, wing5, wing6, wing7, wing8, wing9, wing10, wing11, wing12, tail4;
        Pose(ModelPart root, float wingspeed, float scale) {
            super(root, wingspeed, scale);
            horn1 = root.getChild("horn1");
            horn2 = root.getChild("horn2");
            tail6 = root.getChild("tail6");
            wing15 = root.getChild("wing15");
            spike1 = root.getChild("spike1");
            spike2 = root.getChild("spike2");
            spike3 = root.getChild("spike3");
            spike4 = root.getChild("spike4");
            wing14 = root.getChild("wing14");
            spike5 = root.getChild("spike5");
            spike6 = root.getChild("spike6");
            spike7 = root.getChild("spike7");
            spike8 = root.getChild("spike8");
            spike9 = root.getChild("spike9");
            spike10 = root.getChild("spike10");
            head = root.getChild("head");
            body = root.getChild("body");
            leg1 = root.getChild("leg1");
            leg2 = root.getChild("leg2");
            leg3 = root.getChild("leg3");
            leg4 = root.getChild("leg4");
            body2 = root.getChild("body2");
            neck1 = root.getChild("neck1");
            body3 = root.getChild("body3");
            neck2 = root.getChild("neck2");
            neck3 = root.getChild("neck3");
            leg5 = root.getChild("leg5");
            leg6 = root.getChild("leg6");
            leg7 = root.getChild("leg7");
            leg9 = root.getChild("leg9");
            foot1 = root.getChild("foot1");
            foot2 = root.getChild("foot2");
            leg10 = root.getChild("leg10");
            leg11 = root.getChild("leg11");
            foot3 = root.getChild("foot3");
            foot4 = root.getChild("foot4");
            tail1 = root.getChild("tail1");
            tail2 = root.getChild("tail2");
            tail3 = root.getChild("tail3");
            mouth1 = root.getChild("mouth1");
            mouth2 = root.getChild("mouth2");
            tail5 = root.getChild("tail5");
            wing1 = root.getChild("wing1");
            wing2 = root.getChild("wing2");
            wing3 = root.getChild("wing3");
            wing4 = root.getChild("wing4");
            wing5 = root.getChild("wing5");
            wing6 = root.getChild("wing6");
            wing7 = root.getChild("wing7");
            wing8 = root.getChild("wing8");
            wing9 = root.getChild("wing9");
            wing10 = root.getChild("wing10");
            wing11 = root.getChild("wing11");
            wing12 = root.getChild("wing12");
            tail4 = root.getChild("tail4");
        }
        @Override void animate(CreatureFrame state, float f, float f1, float f2, float f3, float f4) {
            float f5 = 0.0625F;
            float newangle = 0.0f;
            float lspeed = 0.0f;
            float tailspeed = 0.76f;
            float tailamp = 0.45f;
            if ((double)f1 > 0.001) {
                lspeed = state.lspeed * state.lspeed;
                lspeed = (float)Math.sqrt(lspeed);
                newangle = cos((float)(f2 * 1.25f * wingspeed)) * (float)Math.PI * lspeed * 0.6f;
            } else {
                newangle = 0.0f;
            }
            if (state.activity != 0) {
                newangle = 1.0f;
                leg4.xRot = 0.557f - newangle;
                leg5.xRot = -0.557f - newangle;
                foot2.xRot = -newangle;
                leg3.xRot = 0.557f - newangle;
                leg6.xRot = -0.557f - newangle;
                foot1.xRot = -newangle;
                leg2.xRot = -0.632f + newangle;
                leg7.xRot = 0.89f + newangle;
                leg10.xRot = -0.557f + newangle;
                foot3.xRot = newangle;
                leg1.xRot = -0.632f + newangle;
                leg9.xRot = 0.89f + newangle;
                leg11.xRot = -0.557f + newangle;
                foot4.xRot = newangle;
            } else {
                leg4.xRot = 0.557f + newangle;
                leg5.xRot = -0.557f + newangle;
                foot2.xRot = newangle;
                leg3.xRot = 0.557f - newangle;
                leg6.xRot = -0.557f - newangle;
                foot1.xRot = -newangle;
                leg2.xRot = -0.632f - newangle;
                leg7.xRot = 0.89f - newangle;
                leg10.xRot = -0.557f - newangle;
                foot3.xRot = -newangle;
                leg1.xRot = -0.632f + newangle;
                leg9.xRot = 0.89f + newangle;
                leg11.xRot = -0.557f + newangle;
                foot4.xRot = newangle;
            }
            newangle = (state.attacking ? 1 : 0) != 0 ? (state.activity != 0 ? cos((float)(f2 * 0.75f * wingspeed)) * (float)Math.PI * 0.28f : -0.45f + cos((float)(f2 * 0.85f * wingspeed)) * (float)Math.PI * 0.2f) : (state.activity != 0 ? cos((float)(f2 * 0.75f * wingspeed)) * (float)Math.PI * 0.28f : -0.85f + cos((float)(f2 * 0.2f * wingspeed)) * (float)Math.PI * 0.028f);
            wing1.zRot = newangle;
            wing15.zRot = newangle;
            wing3.zRot = newangle * 4.0f / 3.0f;
            wing3.y = wing1.y + (float)Math.sin(wing1.zRot) * 7.0f;
            wing3.x = wing1.x + (float)Math.cos(wing1.zRot) * 7.0f;
            wing8.zRot = newangle * 4.0f / 3.0f;
            wing8.y = wing3.y;
            wing8.x = wing3.x;
            wing2.zRot = newangle * 3.0f / 2.0f;
            wing2.y = wing3.y + (float)Math.sin(wing3.zRot) * 6.0f;
            wing2.x = wing3.x + (float)Math.cos(wing3.zRot) * 6.0f;
            wing7.zRot = newangle * 3.0f / 2.0f;
            wing7.y = wing2.y;
            wing7.x = wing2.x;
            wing9.zRot = newangle * 3.0f / 2.0f;
            wing9.y = wing2.y;
            wing9.x = wing2.x;
            wing4.zRot = -newangle;
            wing14.zRot = -newangle;
            wing5.zRot = -newangle * 4.0f / 3.0f;
            wing5.y = wing4.y - (float)Math.sin(wing4.zRot) * 7.0f;
            wing5.x = wing4.x - (float)Math.cos(wing4.zRot) * 7.0f;
            wing10.zRot = -newangle * 4.0f / 3.0f;
            wing10.y = wing5.y;
            wing10.x = wing5.x;
            wing6.zRot = -newangle * 3.0f / 2.0f;
            wing6.y = wing5.y - (float)Math.sin(wing5.zRot) * 6.0f;
            wing6.x = wing5.x - (float)Math.cos(wing5.zRot) * 6.0f;
            wing11.zRot = -newangle * 3.0f / 2.0f;
            wing11.y = wing6.y;
            wing11.x = wing6.x;
            wing12.zRot = -newangle * 3.0f / 2.0f;
            wing12.y = wing6.y;
            wing12.x = wing6.x;
            if ((state.attacking ? 1 : 0) != 0) {
                tailspeed = 0.96f;
                tailamp = 0.75f;
            }
            if (state.activity == 0 && (state.attacking ? 1 : 0) == 0) {
                tailspeed = 0.22f;
                tailamp = 0.22f;
            }
            if (state.sitting) {
                tailspeed = 0.0f;
                tailamp = 0.0f;
            }
            tail1.yRot = cos((float)(f2 * tailspeed * wingspeed)) * (float)Math.PI * 0.04f;
            spike10.z = tail1.z;
            spike10.x = tail1.x;
            spike10.yRot = tail1.yRot;
            tail2.z = tail1.z + (float)Math.cos(tail1.yRot) * 6.0f;
            tail2.x = tail1.x + (float)Math.sin(tail1.yRot) * 6.0f;
            tail2.yRot = cos((float)(f2 * tailspeed * wingspeed)) * (float)Math.PI * tailamp * 0.125f;
            spike7.z = tail2.z;
            spike7.x = tail2.x;
            spike7.yRot = tail2.yRot;
            neck1.z = tail2.z + (float)Math.cos(tail2.yRot) * 6.0f;
            neck1.x = tail2.x + (float)Math.sin(tail2.yRot) * 6.0f;
            neck1.yRot = cos((float)(f2 * tailspeed * wingspeed)) * (float)Math.PI * tailamp * 0.25f;
            spike8.z = neck1.z;
            spike8.x = neck1.x;
            spike8.yRot = neck1.yRot;
            tail3.z = neck1.z + (float)Math.cos(neck1.yRot) * 6.0f;
            tail3.x = neck1.x + 1.0f + (float)Math.sin(neck1.yRot) * 6.0f;
            tail3.yRot = cos((float)(f2 * tailspeed * wingspeed)) * (float)Math.PI * tailamp * 0.375f;
            spike3.z = tail3.z;
            spike3.x = tail3.x - 1.0f;
            spike3.yRot = tail3.yRot;
            tail4.z = tail3.z + (float)Math.cos(tail3.yRot) * 6.0f;
            tail4.x = tail3.x + (float)Math.sin(tail3.yRot) * 6.0f;
            tail4.yRot = cos((float)(f2 * tailspeed * wingspeed)) * (float)Math.PI * tailamp * 0.5f;
            spike9.z = tail4.z;
            spike9.x = tail4.x - 1.0f;
            spike9.yRot = tail4.yRot;
            tail6.z = tail4.z + (float)Math.cos(tail4.yRot) * 6.0f;
            tail6.x = tail4.x - 1.0f + (float)Math.sin(tail4.yRot) * 6.0f;
            tail6.yRot = cos((float)(f2 * tailspeed * wingspeed)) * (float)Math.PI * tailamp * 0.625f;
            tail5.z = tail6.z + (float)Math.cos(tail6.yRot) * 6.0f;
            tail5.x = tail6.x - 0.5f + (float)Math.sin(tail6.yRot) * 6.0f;
            tail5.yRot = cos((float)(f2 * tailspeed * wingspeed)) * (float)Math.PI * tailamp * 0.75f;
            if (state.activity == 1) {
                f3 = state.yawDelta * 8.0f;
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
            spike2.yRot = neck2.yRot = (float)Math.toRadians(f3) * 0.25f;
            neck3.z = neck2.z - (float)Math.cos(neck2.yRot) * 6.0f;
            neck3.x = neck2.x - (float)Math.sin(neck2.yRot) * 6.0f;
            neck3.yRot = (float)Math.toRadians(f3) * 0.5f;
            spike1.z = neck3.z;
            spike1.x = neck3.x;
            spike1.yRot = neck3.yRot;
            head.z = neck3.z - (float)Math.cos(neck3.yRot) * 6.0f;
            head.x = neck3.x - (float)Math.sin(neck3.yRot) * 6.0f;
            head.yRot = (float)Math.toRadians(f3) * 0.75f;
            mouth1.z = head.z;
            mouth1.x = head.x;
            mouth1.yRot = head.yRot;
            horn1.z = head.z;
            horn1.x = head.x;
            horn1.yRot = head.yRot + 0.26f;
            horn2.z = head.z;
            horn2.x = head.x;
            horn2.yRot = head.yRot - 0.26f;
            mouth2.z = head.z - (float)Math.cos(head.yRot) * 9.0f;
            mouth2.x = head.x - (float)Math.sin(head.yRot) * 9.0f;
            mouth2.yRot = head.yRot;
            newangle = cos((float)(f2 * 1.5f * wingspeed)) * (float)Math.PI * 0.14f;
            mouth2.xRot = (state.attacking ? 1 : 0) != 0 ? 0.4f + newangle : 0.07f;
        }
    }
}
