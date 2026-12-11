package port.orespawn;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** ModelAntRobot of OreSpawn 1.7.10 (texture 128x256): constructor boxes and render() animation, translated line by line. */
final class AntRobotModel {
    private AntRobotModel() {}
    static ModelPart create() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        for (int i = 0; i < 6; i++) root.addOrReplaceChild("Leg1" + i, CubeListBuilder.create().texOffs(19, 40).addBox(-1.5F, -1.5F, 0.0F, 3F, 3F, 50F), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.7853982F, 0.0F, 0.0F));
        for (int i = 0; i < 6; i++) root.addOrReplaceChild("Leg2" + i, CubeListBuilder.create().texOffs(19, 41).addBox(-1.0F, -1.0F, 0.0F, 2F, 2F, 50F), PartPose.offsetAndRotation(0.0F, -35.0F, 35.0F, 0.0F, 0.0F, 0.0F));
        for (int i = 0; i < 6; i++) root.addOrReplaceChild("Leg3" + i, CubeListBuilder.create().texOffs(20, 42).addBox(-0.5F, -0.5F, 0.0F, 1F, 1F, 50F), PartPose.offsetAndRotation(0.0F, -35.0F, 85.0F, -0.7853982F, 0.0F, 0.0F));
        for (int i = 0; i < 6; i++) root.addOrReplaceChild("Foot1" + i, CubeListBuilder.create().texOffs(28, 0).addBox(-2.5F, -0.5F, 50.0F, 5F, 1F, 2F), PartPose.offsetAndRotation(0.0F, -35.0F, 85.0F, -0.7853982F, 0.0F, 0.0F));
        for (int i = 0; i < 6; i++) root.addOrReplaceChild("Foot2" + i, CubeListBuilder.create().texOffs(30, 4).addBox(1.5F, -0.5F, 52.0F, 1F, 1F, 3F), PartPose.offsetAndRotation(0.0F, -35.0F, 85.0F, -0.7853982F, 0.0F, 0.0F));
        for (int i = 0; i < 6; i++) root.addOrReplaceChild("Foot3" + i, CubeListBuilder.create().texOffs(44, 0).addBox(-0.5F, -0.5F, 52.0F, 1F, 1F, 5F), PartPose.offsetAndRotation(0.0F, -35.0F, 85.0F, -0.7853982F, 0.0F, 0.0F));
        for (int i = 0; i < 6; i++) root.addOrReplaceChild("Foot4" + i, CubeListBuilder.create().texOffs(30, 9).addBox(-2.5F, -0.5F, 52.0F, 1F, 1F, 3F), PartPose.offsetAndRotation(0.0F, -35.0F, 85.0F, -0.7853982F, 0.0F, 0.0F));
        for (int i = 0; i < 6; i++) root.addOrReplaceChild("Foot5" + i, CubeListBuilder.create().texOffs(40, 8).addBox(-0.5F, -2.5F, 50.0F, 1F, 5F, 2F), PartPose.offsetAndRotation(0.0F, -35.0F, 85.0F, -0.7853982F, 0.0F, 0.0F));
        for (int i = 0; i < 6; i++) root.addOrReplaceChild("Foot6" + i, CubeListBuilder.create().texOffs(48, 9).addBox(-0.5F, -2.5F, 52.0F, 1F, 1F, 2F), PartPose.offsetAndRotation(0.0F, -35.0F, 85.0F, -0.7853982F, 0.0F, 0.0F));
        for (int i = 0; i < 6; i++) root.addOrReplaceChild("Foot7" + i, CubeListBuilder.create().texOffs(48, 14).addBox(-0.5F, 1.5F, 52.0F, 1F, 1F, 2F), PartPose.offsetAndRotation(0.0F, -35.0F, 85.0F, -0.7853982F, 0.0F, 0.0F));
        var p_Body = root.addOrReplaceChild("Body", CubeListBuilder.create().texOffs(0, 151).addBox(-11.0F, 0.0F, -16.0F, 22F, 14F, 32F), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var p_Abdomen = root.addOrReplaceChild("Abdomen", CubeListBuilder.create().texOffs(0, 199).addBox(-15.0F, -10.0F, 16.0F, 30F, 22F, 34F), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var p_Head = root.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(0, 120).addBox(-7.0F, 4.0F, -34.0F, 14F, 11F, 18F), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var p_Jet1 = root.addOrReplaceChild("Jet1", CubeListBuilder.create().texOffs(78, 0).addBox(0.0F, 0.0F, 0.0F, 6F, 6F, 18F), PartPose.offsetAndRotation(8.0F, -12.0F, 35.0F, 0.0F, 0.0F, 0.0F));
        var p_Jet2 = root.addOrReplaceChild("Jet2", CubeListBuilder.create().texOffs(78, 0).addBox(0.0F, 0.0F, 0.0F, 6F, 6F, 18F), PartPose.offsetAndRotation(-14.0F, -12.0F, 35.0F, 0.0F, 0.0F, 0.0F));
        var p_Hip1 = root.addOrReplaceChild("Hip1", CubeListBuilder.create().texOffs(0, 96).addBox(0.0F, 0.0F, 0.0F, 6F, 6F, 6F), PartPose.offsetAndRotation(11.0F, 9.0F, -3.0F, 0.0F, 0.0F, 0.0F));
        var p_Hip2 = root.addOrReplaceChild("Hip2", CubeListBuilder.create().texOffs(0, 96).addBox(0.0F, 0.0F, 0.0F, 6F, 6F, 6F), PartPose.offsetAndRotation(-17.0F, 9.0F, -3.0F, 0.0F, 0.0F, 0.0F));
        var p_LJaw1 = root.addOrReplaceChild("LJaw1", CubeListBuilder.create().texOffs(0, 33).addBox(-2.0F, 0.0F, -2.0F, 17F, 1F, 4F), PartPose.offsetAndRotation(5.0F, 13.0F, -33.0F, 0.0F, 0.8901179F, 0.0F));
        var p_RJaw1 = root.addOrReplaceChild("RJaw1", CubeListBuilder.create().texOffs(0, 33).addBox(-2.0F, 0.0F, -2.0F, 17F, 1F, 4F), PartPose.offsetAndRotation(-5.0F, 13.0F, -33.0F, 0.0F, 2.216568F, 0.0F));
        var p_LJaw2 = root.addOrReplaceChild("LJaw2", CubeListBuilder.create().texOffs(0, 27).addBox(12.0F, 0.0F, 5.0F, 17F, 1F, 3F), PartPose.offsetAndRotation(5.0F, 13.0F, -33.0F, 0.0F, 1.37881F, 0.0F));
        var p_RJaw2 = root.addOrReplaceChild("RJaw2", CubeListBuilder.create().texOffs(0, 27).addBox(12.0F, 0.0F, -8.0F, 17F, 1F, 3F), PartPose.offsetAndRotation(-5.0F, 13.0F, -33.0F, 0.0F, 1.745329F, 0.0F));
        var p_LAntenna = root.addOrReplaceChild("LAntenna", CubeListBuilder.create().texOffs(70, 0).addBox(-0.5F, -12.0F, -0.5F, 1F, 12F, 1F), PartPose.offsetAndRotation(0.0F, 4.0F, -32.0F, 0.0F, 0.0F, 0.5410521F));
        var p_RAntenna = root.addOrReplaceChild("RAntenna", CubeListBuilder.create().texOffs(70, 0).addBox(-0.5F, -12.0F, -0.5F, 1F, 12F, 1F), PartPose.offsetAndRotation(0.0F, 4.0F, -32.0F, 0.0F, 0.0F, -0.5410521F));
        var p_Hip3 = root.addOrReplaceChild("Hip3", CubeListBuilder.create().texOffs(0, 96).addBox(0.0F, 0.0F, 0.0F, 6F, 6F, 6F), PartPose.offsetAndRotation(-17.0F, 9.0F, 10.0F, 0.0F, 0.0F, 0.0F));
        var p_Hip4 = root.addOrReplaceChild("Hip4", CubeListBuilder.create().texOffs(0, 96).addBox(0.0F, 0.0F, 0.0F, 6F, 6F, 6F), PartPose.offsetAndRotation(11.0F, 9.0F, 10.0F, 0.0F, 0.0F, 0.0F));
        var p_Hip5 = root.addOrReplaceChild("Hip5", CubeListBuilder.create().texOffs(0, 96).addBox(0.0F, 0.0F, 0.0F, 6F, 6F, 6F), PartPose.offsetAndRotation(11.0F, 9.0F, -16.0F, 0.0F, 0.0F, 0.0F));
        var p_Hip6 = root.addOrReplaceChild("Hip6", CubeListBuilder.create().texOffs(0, 96).addBox(0.0F, 0.0F, 0.0F, 6F, 6F, 6F), PartPose.offsetAndRotation(-17.0F, 9.0F, -16.0F, 0.0F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 128, 256).bakeRoot();
    }

    static final class Pose extends CreaturePose {
        private final ModelPart Body, Abdomen, Head, Jet1, Jet2, Hip1, Hip2, LJaw1, RJaw1, LJaw2, RJaw2, LAntenna, RAntenna, Hip3, Hip4, Hip5, Hip6;
        private final ModelPart[] Foot1 = new ModelPart[6], Foot2 = new ModelPart[6], Foot3 = new ModelPart[6], Foot4 = new ModelPart[6], Foot5 = new ModelPart[6], Foot6 = new ModelPart[6], Foot7 = new ModelPart[6], Leg1 = new ModelPart[6], Leg2 = new ModelPart[6], Leg3 = new ModelPart[6];
        Pose(ModelPart root, float wingspeed, float scale) {
            super(root, wingspeed, scale);
            for (int i = 0; i < 6; i++) Leg1[i] = root.getChild("Leg1" + i);
            for (int i = 0; i < 6; i++) Leg2[i] = root.getChild("Leg2" + i);
            for (int i = 0; i < 6; i++) Leg3[i] = root.getChild("Leg3" + i);
            for (int i = 0; i < 6; i++) Foot1[i] = root.getChild("Foot1" + i);
            for (int i = 0; i < 6; i++) Foot2[i] = root.getChild("Foot2" + i);
            for (int i = 0; i < 6; i++) Foot3[i] = root.getChild("Foot3" + i);
            for (int i = 0; i < 6; i++) Foot4[i] = root.getChild("Foot4" + i);
            for (int i = 0; i < 6; i++) Foot5[i] = root.getChild("Foot5" + i);
            for (int i = 0; i < 6; i++) Foot6[i] = root.getChild("Foot6" + i);
            for (int i = 0; i < 6; i++) Foot7[i] = root.getChild("Foot7" + i);
            Body = root.getChild("Body");
            Abdomen = root.getChild("Abdomen");
            Head = root.getChild("Head");
            Jet1 = root.getChild("Jet1");
            Jet2 = root.getChild("Jet2");
            Hip1 = root.getChild("Hip1");
            Hip2 = root.getChild("Hip2");
            LJaw1 = root.getChild("LJaw1");
            RJaw1 = root.getChild("RJaw1");
            LJaw2 = root.getChild("LJaw2");
            RJaw2 = root.getChild("RJaw2");
            LAntenna = root.getChild("LAntenna");
            RAntenna = root.getChild("RAntenna");
            Hip3 = root.getChild("Hip3");
            Hip4 = root.getChild("Hip4");
            Hip5 = root.getChild("Hip5");
            Hip6 = root.getChild("Hip6");
        }
        @Override void animate(CreatureFrame state, float f, float f1, float f2, float f3, float f4) {
            float f5 = 0.0625F;
            var r = state.legs;
            if (r == null) return;
            for (int i = 0; i < 6; ++i) {
                Leg2[i].yRot = Leg3[i].yRot = r.ydisplayangle[i];
                Leg1[i].yRot = Leg3[i].yRot;
                Foot1[i].yRot = r.ydisplayangle[i];
                Foot2[i].yRot = r.ydisplayangle[i];
                Foot3[i].yRot = r.ydisplayangle[i];
                Foot4[i].yRot = r.ydisplayangle[i];
                Foot5[i].yRot = r.ydisplayangle[i];
                Foot6[i].yRot = r.ydisplayangle[i];
                Foot7[i].yRot = r.ydisplayangle[i];
                Leg1[i].xRot = (float)r.p1[i] + r.uddisplayangle[i];
                Leg2[i].xRot = (float)r.p2[i] + r.uddisplayangle[i];
                Foot1[i].xRot = Leg3[i].xRot = (float)r.p3[i] + r.uddisplayangle[i];
                Foot2[i].xRot = Leg3[i].xRot;
                Foot3[i].xRot = Leg3[i].xRot;
                Foot4[i].xRot = Leg3[i].xRot;
                Foot5[i].xRot = Leg3[i].xRot;
                Foot6[i].xRot = Leg3[i].xRot;
                Foot7[i].xRot = Leg3[i].xRot;
                Leg1[i].x = -((float)Math.cos(r.ymid[i])) * r.legoff[i] * 16.0f;
                Leg1[i].z = (float)Math.sin(r.ymid[i]) * r.legoff[i] * 16.0f;
                Leg1[i].y = r.yoff[i] * -16.0f;
                Leg2[i].y = Leg1[i].y - (float)Math.sin(Leg1[i].xRot) * 49.0f;
                Leg2[i].z = Leg1[i].z + (float)Math.cos(Leg1[i].xRot) * (float)Math.cos(Leg1[i].yRot) * 49.0f;
                Leg2[i].x = Leg1[i].x + (float)Math.cos(Leg1[i].xRot) * (float)Math.sin(Leg1[i].yRot) * 49.0f;
                Leg3[i].y = Leg2[i].y - (float)Math.sin(Leg2[i].xRot) * 49.0f;
                Leg3[i].z = Leg2[i].z + (float)Math.cos(Leg2[i].xRot) * (float)Math.cos(Leg2[i].yRot) * 49.0f;
                Foot1[i].x = Leg3[i].x = Leg2[i].x + (float)Math.cos(Leg2[i].xRot) * (float)Math.sin(Leg2[i].yRot) * 49.0f;
                Foot1[i].y = Leg3[i].y;
                Foot1[i].z = Leg3[i].z;
                Foot2[i].x = Leg3[i].x;
                Foot2[i].y = Leg3[i].y;
                Foot2[i].z = Leg3[i].z;
                Foot3[i].x = Leg3[i].x;
                Foot3[i].y = Leg3[i].y;
                Foot3[i].z = Leg3[i].z;
                Foot4[i].x = Leg3[i].x;
                Foot4[i].y = Leg3[i].y;
                Foot4[i].z = Leg3[i].z;
                Foot5[i].x = Leg3[i].x;
                Foot5[i].y = Leg3[i].y;
                Foot5[i].z = Leg3[i].z;
                Foot6[i].x = Leg3[i].x;
                Foot6[i].y = Leg3[i].y;
                Foot6[i].z = Leg3[i].z;
                Foot7[i].x = Leg3[i].x;
                Foot7[i].y = Leg3[i].y;
                Foot7[i].z = Leg3[i].z;
            }
            if (!state.attacking) {
                LJaw1.yRot = 0.89f;
                LJaw2.yRot = 1.378f;
                RJaw1.yRot = 2.216f;
                RJaw2.yRot = 1.745f;
                LAntenna.xRot = cos((float)((float)state.ageInTicks * 0.35f)) * (float)Math.PI * 0.05f;
                LAntenna.zRot = 0.54f + cos((float)((float)state.ageInTicks * 0.25f)) * (float)Math.PI * 0.05f;
                RAntenna.xRot = cos((float)((float)state.ageInTicks * 0.3f)) * (float)Math.PI * 0.05f;
                RAntenna.zRot = -0.54f + cos((float)((float)state.ageInTicks * 0.45f)) * (float)Math.PI * 0.05f;
            } else {
                float newangle = cos((float)((float)state.ageInTicks * 0.25f)) * (float)Math.PI * 0.22f;
                LJaw1.yRot = newangle + 0.89f;
                LJaw2.yRot = newangle + 1.378f;
                RJaw1.yRot = -newangle + 2.216f;
                RJaw2.yRot = 1.745f - newangle;
                LAntenna.xRot = cos((float)((float)state.ageInTicks * 0.45f)) * (float)Math.PI * 0.1f;
                LAntenna.zRot = 0.54f + cos((float)((float)state.ageInTicks * 0.35f)) * (float)Math.PI * 0.1f;
                RAntenna.xRot = cos((float)((float)state.ageInTicks * 0.4f)) * (float)Math.PI * 0.1f;
                RAntenna.zRot = -0.54f + cos((float)((float)state.ageInTicks * 0.55f)) * (float)Math.PI * 0.1f;
            }
        }
    }
}
