package port.orespawn;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** ModelBee of OreSpawn 1.7.10 (texture 256x256): constructor boxes and render() animation, translated line by line. */
final class BeeModel {
    private BeeModel() {}
    static ModelPart create() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var p_Sting = root.addOrReplaceChild("Sting", CubeListBuilder.create().texOffs(68, 0).addBox(-1.0F, 0.0F, -1.0F, 2F, 10F, 2F), PartPose.offsetAndRotation(0.0F, 16.0F, 1.0F, -0.7853982F, 0.0F, 0.0F));
        var p_Abdomnem1 = root.addOrReplaceChild("Abdomnem1", CubeListBuilder.create().texOffs(64, 12).addBox(-2.0F, 0.0F, 0.0F, 4F, 8F, 4F), PartPose.offsetAndRotation(0.0F, 9.0F, 2.0F, -0.5235988F, 0.0F, 0.0F));
        var p_Abdomnem2 = root.addOrReplaceChild("Abdomnem2", CubeListBuilder.create().texOffs(60, 24).addBox(-3.0F, 0.0F, 0.0F, 6F, 6F, 6F), PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var p_Abdomnem3 = root.addOrReplaceChild("Abdomnem3", CubeListBuilder.create().texOffs(56, 36).addBox(-4.0F, 0.0F, 0.0F, 8F, 7F, 8F), PartPose.offsetAndRotation(0.0F, 1.0F, -2.0F, 0.2617994F, 0.0F, 0.0F));
        var p_Abdomnem4 = root.addOrReplaceChild("Abdomnem4", CubeListBuilder.create().texOffs(53, 51).addBox(-5.0F, 0.0F, 0.0F, 10F, 12F, 10F), PartPose.offsetAndRotation(0.0F, -6.0F, -8.0F, 0.5934119F, 0.0F, 0.0F));
        var p_Abdomnem5 = root.addOrReplaceChild("Abdomnem5", CubeListBuilder.create().texOffs(48, 73).addBox(-6.0F, 0.0F, 0.0F, 12F, 12F, 12F), PartPose.offsetAndRotation(0.0F, -6.0F, -15.0F, 1.099557F, 0.0F, 0.0F));
        var p_MainBody = root.addOrReplaceChild("MainBody", CubeListBuilder.create().texOffs(48, 97).addBox(-6.0F, 0.0F, -6.0F, 12F, 14F, 12F), PartPose.offsetAndRotation(0.0F, -12.0F, -24.0F, 1.48353F, 0.0F, 0.0F));
        var p_Neck = root.addOrReplaceChild("Neck", CubeListBuilder.create().texOffs(55, 123).addBox(-4.0F, -4.0F, -8.0F, 8F, 8F, 8F), PartPose.offsetAndRotation(0.0F, -12.0F, -23.0F, 0.0F, 0.0F, 0.0F));
        var p_Head = root.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(51, 139).addBox(-5.0F, -5.0F, -10.0F, 10F, 10F, 10F), PartPose.offsetAndRotation(0.0F, -13.0F, -28.0F, 0.2617994F, 0.0F, 0.0F));
        var p_WingRight = root.addOrReplaceChild("WingRight", CubeListBuilder.create().texOffs(0, 91).addBox(0.0F, 0.0F, 0.0F, 0F, 8F, 24F), PartPose.offsetAndRotation(-4.0F, -14.0F, -15.0F, -0.7853982F, -0.5235988F, 2.617994F));
        var p_WingLeft = root.addOrReplaceChild("WingLeft", CubeListBuilder.create().texOffs(96, 91).addBox(0.0F, 0.0F, 0.0F, 0F, 8F, 24F), PartPose.offsetAndRotation(3.0F, -14.0F, -15.0F, -0.7853982F, 0.5235988F, -2.617994F));
        var p_RA1 = root.addOrReplaceChild("RA1", CubeListBuilder.create().texOffs(47, 152).addBox(0.0F, -6.0F, -1.0F, 1F, 6F, 1F), PartPose.offsetAndRotation(-3.0F, -17.0F, -31.0F, 0.2617994F, 0.5235988F, 0.0F));
        var p_LA1 = root.addOrReplaceChild("LA1", CubeListBuilder.create().texOffs(91, 152).addBox(0.0F, -6.0F, -1.0F, 1F, 6F, 1F), PartPose.offsetAndRotation(2.0F, -17.0F, -32.0F, 0.2617994F, -0.5235988F, 0.0F));
        var p_LA2 = root.addOrReplaceChild("LA2", CubeListBuilder.create().texOffs(91, 145).addBox(0.0F, -11.0F, 0.0F, 1F, 6F, 1F), PartPose.offsetAndRotation(2.0F, -17.0F, -32.0F, 0.4363323F, -0.6108652F, 0.0F));
        var p_RA2 = root.addOrReplaceChild("RA2", CubeListBuilder.create().texOffs(47, 145).addBox(0.0F, -11.0F, 0.0F, 1F, 6F, 1F), PartPose.offsetAndRotation(-3.0F, -17.0F, -31.0F, 0.4363323F, 0.6108652F, 0.0F));
        var p_RA3 = root.addOrReplaceChild("RA3", CubeListBuilder.create().texOffs(47, 138).addBox(0.0F, -16.0F, 2.0F, 1F, 6F, 1F), PartPose.offsetAndRotation(-3.0F, -17.0F, -31.0F, 0.6108652F, 0.6981317F, 0.0F));
        var p_LA3 = root.addOrReplaceChild("LA3", CubeListBuilder.create().texOffs(91, 138).addBox(0.0F, -16.0F, 2.0F, 1F, 6F, 1F), PartPose.offsetAndRotation(2.0F, -17.0F, -32.0F, 0.6108652F, -0.6981317F, 0.0F));
        var p_LeftPom = root.addOrReplaceChild("LeftPom", CubeListBuilder.create().texOffs(89, 134).addBox(4.0F, -16.0F, -6.0F, 2F, 2F, 2F), PartPose.offsetAndRotation(2.0F, -17.0F, -32.0F, 0.0F, 0.0F, 0.0F));
        var p_RightPom = root.addOrReplaceChild("RightPom", CubeListBuilder.create().texOffs(45, 134).addBox(-5.0F, -16.0F, -7.0F, 2F, 2F, 2F), PartPose.offsetAndRotation(-3.0F, -17.0F, -31.0F, 0.0F, 0.0F, 0.0F));
        var p_LeftPincerExtra = root.addOrReplaceChild("LeftPincerExtra", CubeListBuilder.create().texOffs(71, 166).addBox(-2.0F, 0.0F, -6.0F, 2F, 1F, 2F), PartPose.offsetAndRotation(2.0F, -8.0F, -36.0F, 0.1745329F, -0.1745329F, 0.0F));
        var p_LeftPincerMain = root.addOrReplaceChild("LeftPincerMain", CubeListBuilder.create().texOffs(71, 159).addBox(0.0F, 0.0F, -6.0F, 2F, 1F, 6F), PartPose.offsetAndRotation(2.0F, -8.0F, -36.0F, 0.1745329F, -0.1745329F, 0.0F));
        var p_RightPincerMain = root.addOrReplaceChild("RightPincerMain", CubeListBuilder.create().texOffs(55, 159).addBox(0.0F, 0.0F, -6.0F, 2F, 1F, 6F), PartPose.offsetAndRotation(-4.0F, -8.0F, -36.0F, 0.1745329F, 0.1745329F, 0.0F));
        var p_RightPincerExtra = root.addOrReplaceChild("RightPincerExtra", CubeListBuilder.create().texOffs(63, 166).addBox(2.0F, 0.0F, -6.0F, 2F, 1F, 2F), PartPose.offsetAndRotation(-4.0F, -8.0F, -36.0F, 0.1745329F, 0.1745329F, 0.0F));
        return LayerDefinition.create(mesh, 256, 256).bakeRoot();
    }

    static final class Pose extends CreaturePose {
        private final ModelPart Sting, Abdomnem1, Abdomnem2, Abdomnem3, Abdomnem4, Abdomnem5, MainBody, Neck, Head, WingRight, WingLeft, RA1, LA1, LA2, RA2, RA3, LA3, LeftPom, RightPom, LeftPincerExtra, LeftPincerMain, RightPincerMain, RightPincerExtra;
        Pose(ModelPart root, float wingspeed, float scale) {
            super(root, wingspeed, scale);
            Sting = root.getChild("Sting");
            Abdomnem1 = root.getChild("Abdomnem1");
            Abdomnem2 = root.getChild("Abdomnem2");
            Abdomnem3 = root.getChild("Abdomnem3");
            Abdomnem4 = root.getChild("Abdomnem4");
            Abdomnem5 = root.getChild("Abdomnem5");
            MainBody = root.getChild("MainBody");
            Neck = root.getChild("Neck");
            Head = root.getChild("Head");
            WingRight = root.getChild("WingRight");
            WingLeft = root.getChild("WingLeft");
            RA1 = root.getChild("RA1");
            LA1 = root.getChild("LA1");
            LA2 = root.getChild("LA2");
            RA2 = root.getChild("RA2");
            RA3 = root.getChild("RA3");
            LA3 = root.getChild("LA3");
            LeftPom = root.getChild("LeftPom");
            RightPom = root.getChild("RightPom");
            LeftPincerExtra = root.getChild("LeftPincerExtra");
            LeftPincerMain = root.getChild("LeftPincerMain");
            RightPincerMain = root.getChild("RightPincerMain");
            RightPincerExtra = root.getChild("RightPincerExtra");
        }
        @Override void animate(CreatureFrame state, float f, float f1, float f2, float f3, float f4) {
            float f5 = 0.0625F;
            float newangle = 0.0f;
            newangle = cos((float)(f2 * 1.1f * wingspeed)) * (float)Math.PI * 0.3f;
            WingLeft.zRot = -1.745f - newangle;
            WingRight.zRot = 1.754f + newangle;
            newangle = cos((float)(f2 * 0.3f * wingspeed)) * (float)Math.PI * 0.1f;
            LeftPincerMain.yRot = -0.274f + newangle;
            LeftPincerExtra.yRot = -0.274f + newangle;
            RightPincerMain.yRot = 0.274f - newangle;
            RightPincerExtra.yRot = 0.274f - newangle;
            newangle = cos((float)(f2 * 0.21f * wingspeed)) * (float)Math.PI * 0.06f;
            LA1.xRot = 0.261f + newangle;
            LA2.xRot = 0.436f + newangle;
            LA3.xRot = 0.611f + newangle;
            LeftPom.xRot = newangle;
            newangle = cos((float)(f2 * 0.27f * wingspeed)) * (float)Math.PI * 0.06f;
            RA1.xRot = 0.261f + newangle;
            RA2.xRot = 0.436f + newangle;
            RA3.xRot = 0.611f + newangle;
            RightPom.xRot = newangle;
            LA1.zRot = newangle = cos((float)(f2 * 0.31f * wingspeed)) * (float)Math.PI * 0.06f;
            LA2.zRot = newangle;
            LA3.zRot = newangle;
            LeftPom.zRot = newangle;
            RA1.zRot = newangle = cos((float)(f2 * 0.37f * wingspeed)) * (float)Math.PI * 0.06f;
            RA2.zRot = newangle;
            RA3.zRot = newangle;
            RightPom.zRot = newangle;
            newangle = state.activity == 0 ? cos((float)(f2 * 0.021f * wingspeed)) * (float)Math.PI * 0.023f : cos((float)(f2 * 0.11f * wingspeed)) * (float)Math.PI * 0.055f;
            Abdomnem5.xRot = 1.099f + newangle;
            Abdomnem4.xRot = Abdomnem5.xRot + newangle - 0.35f;
            Abdomnem4.y = (float)((double)Abdomnem5.y + Math.cos(Abdomnem5.xRot) * 10.0);
            Abdomnem4.z = (float)((double)Abdomnem5.z + Math.sin(Abdomnem5.xRot) * 10.0);
            Abdomnem3.xRot = Abdomnem4.xRot + newangle - 0.35f;
            Abdomnem3.y = (float)((double)Abdomnem4.y + Math.cos(Abdomnem4.xRot) * 10.0);
            Abdomnem3.z = (float)((double)Abdomnem4.z + Math.sin(Abdomnem4.xRot) * 10.0);
            Abdomnem2.xRot = Abdomnem3.xRot + newangle - 0.35f;
            Abdomnem2.y = (float)((double)Abdomnem3.y + Math.cos(Abdomnem3.xRot) * 6.0);
            Abdomnem2.z = (float)((double)Abdomnem3.z + Math.sin(Abdomnem3.xRot) * 6.0);
            Abdomnem1.xRot = Abdomnem2.xRot + newangle - 0.35f;
            Abdomnem1.y = (float)((double)Abdomnem2.y + Math.cos(Abdomnem2.xRot) * 5.0);
            Abdomnem1.z = (float)((double)Abdomnem2.z + Math.sin(Abdomnem2.xRot) * 5.0);
            Sting.xRot = Abdomnem1.xRot + newangle - 0.35f;
            Sting.y = (float)((double)Abdomnem1.y + Math.cos(Abdomnem1.xRot) * 7.0);
            Sting.z = 1.0f + (float)((double)Abdomnem1.z + Math.sin(Abdomnem1.xRot) * 7.0);
        }
    }
}
