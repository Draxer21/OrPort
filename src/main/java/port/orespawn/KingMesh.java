package port.orespawn;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

final class KingMesh {
   static ModelPart create() {
      MeshDefinition var0 = new MeshDefinition();
      PartDefinition var1 = var0.getRoot().addOrReplaceChild("king", CubeListBuilder.create(), PartPose.offset(0.0F, -7.5F, 0.0F));
      PartDefinition var2 = var1.addOrReplaceChild("leftLeg", CubeListBuilder.create(), PartPose.offset(40.0F, -91.0F, 2.0F));
      PartDefinition var3 = var1.addOrReplaceChild("rightLeg", CubeListBuilder.create(), PartPose.offset(-65.0F, -91.0F, 2.0F));
      PartDefinition var4 = var1.addOrReplaceChild("leftWing", CubeListBuilder.create(), PartPose.offset(40.0F, -121.0F, -50.0F));
      PartDefinition var5 = var1.addOrReplaceChild("rightWing", CubeListBuilder.create(), PartPose.offset(-40.0F, -121.0F, -50.0F));
      PartDefinition var6 = var1.addOrReplaceChild("tail", CubeListBuilder.create(), PartPose.offset(0.0F, -114.0F, 29.0F));
      PartDefinition var7 = var1.addOrReplaceChild("leftHead", CubeListBuilder.create(), PartPose.offset(59.0F, -114.0F, -195.0F));
      PartDefinition var8 = var1.addOrReplaceChild("centerHead", CubeListBuilder.create(), PartPose.offset(0.0F, -141.0F, -195.0F));
      PartDefinition var9 = var1.addOrReplaceChild("rightHead", CubeListBuilder.create(), PartPose.offset(-60.0F, -128.0F, -195.0F));
      PartDefinition var10 = var7.addOrReplaceChild("leftJaw", CubeListBuilder.create(), PartPose.offset(0.0F, 14.0F, -1.0F));
      PartDefinition var11 = var8.addOrReplaceChild("centerJaw", CubeListBuilder.create(), PartPose.offset(0.0F, 11.0F, -6.0F));
      PartDefinition var12 = var9.addOrReplaceChild("rightJaw", CubeListBuilder.create(), PartPose.offset(-2.0F, 13.0F, -5.0F));
      var2.addOrReplaceChild(
         "LCClaw1",
         CubeListBuilder.create().texOffs(0, 1450).addBox(-5.0F, -5.0F, -20.0F, 10.0F, 10.0F, 20.0F),
         PartPose.offsetAndRotation(12.0F, 89.0F, -9.0F, 0.3839724F, 0.0F, 0.0F)
      );
      var2.addOrReplaceChild(
         "LThigh",
         CubeListBuilder.create().texOffs(0, 1050).addBox(0.0F, -14.0F, -21.0F, 25.0F, 34.0F, 42.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, (float) (Math.PI / 4), 0.0F, 0.0F)
      );
      var2.addOrReplaceChild(
         "LUpperLeg",
         CubeListBuilder.create().texOffs(0, 1137).addBox(0.0F, 12.0F, -16.0F, 24.0F, 52.0F, 24.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, (float) (Math.PI / 4), 0.0F, 0.0F)
      );
      var6.addOrReplaceChild(
         "TailTip",
         CubeListBuilder.create().texOffs(500, 102).addBox(-51.0F, -3.0F, 0.0F, 100.0F, 6.0F, 36.0F),
         PartPose.offsetAndRotation(0.0F, 28.0F, 279.0F, 0.0F, 0.0F, 0.0F)
      );
      var6.addOrReplaceChild(
         "Tail1",
         CubeListBuilder.create().texOffs(500, 614).addBox(-32.0F, 0.0F, 0.0F, 64.0F, 52.0F, 58.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F)
      );
      var6.addOrReplaceChild(
         "Tail2",
         CubeListBuilder.create().texOffs(500, 520).addBox(-25.0F, -19.0F, -3.0F, 50.0F, 42.0F, 46.0F),
         PartPose.offsetAndRotation(0.0F, 24.0F, 50.0F, 0.0F, 0.0F, 0.0F)
      );
      var6.addOrReplaceChild(
         "Tail3",
         CubeListBuilder.create().texOffs(500, 432).addBox(-20.0F, -18.0F, 0.0F, 40.0F, 36.0F, 45.0F),
         PartPose.offsetAndRotation(0.0F, 26.0F, 88.0F, 0.0F, 0.0F, 0.0F)
      );
      var6.addOrReplaceChild(
         "Tail4",
         CubeListBuilder.create().texOffs(500, 355).addBox(-16.0F, -15.0F, 0.0F, 32.0F, 30.0F, 38.0F),
         PartPose.offsetAndRotation(0.0F, 27.0F, 127.0F, 0.0F, 0.0F, 0.0F)
      );
      var6.addOrReplaceChild(
         "Tail5",
         CubeListBuilder.create().texOffs(500, 286).addBox(-13.0F, -12.0F, 0.0F, 26.0F, 24.0F, 38.0F),
         PartPose.offsetAndRotation(0.0F, 27.0F, 160.0F, 0.0F, 0.0F, 0.0F)
      );
      var6.addOrReplaceChild(
         "Tail6",
         CubeListBuilder.create().texOffs(500, 218).addBox(-10.0F, -9.0F, 0.0F, 20.0F, 18.0F, 44.0F),
         PartPose.offsetAndRotation(0.0F, 27.0F, 193.0F, 0.0F, 0.0F, 0.0F)
      );
      var6.addOrReplaceChild(
         "Tail7",
         CubeListBuilder.create().texOffs(500, 150).addBox(-8.0F, -6.0F, -7.0F, 16.0F, 12.0F, 49.0F),
         PartPose.offsetAndRotation(0.0F, 27.0F, 239.0F, 0.0F, 0.0F, 0.0F)
      );
      var1.addOrReplaceChild(
         "Body1",
         CubeListBuilder.create().texOffs(500, 732).addBox(-40.0F, -32.0F, -36.0F, 80.0F, 64.0F, 72.0F),
         PartPose.offsetAndRotation(0.0F, -89.0F, 1.0F, 0.0F, 0.0F, 0.0F)
      );
      var1.addOrReplaceChild(
         "Chest",
         CubeListBuilder.create().texOffs(0, 73).addBox(-41.0F, -32.0F, -60.0F, 82.0F, 44.0F, 60.0F),
         PartPose.offsetAndRotation(0.0F, -91.0F, -22.0F, 0.0F, 0.0F, 0.0F)
      );
      var1.addOrReplaceChild(
         "NeckC1",
         CubeListBuilder.create().texOffs(700, 1100).addBox(-12.0F, -12.0F, -24.0F, 24.0F, 24.0F, 24.0F),
         PartPose.offsetAndRotation(0.0F, -113.0F, -76.0F, -0.1047198F, 0.0F, 0.0F)
      );
      var2.addOrReplaceChild(
         "LLowerLeg",
         CubeListBuilder.create().texOffs(0, 1220).addBox(-11.0F, 0.0F, -10.0F, 22.0F, 59.0F, 20.0F),
         PartPose.offsetAndRotation(12.0F, 39.0F, 34.0F, -0.6283185F, 0.0F, 0.0F)
      );
      var2.addOrReplaceChild(
         "LFoot",
         CubeListBuilder.create().texOffs(0, 1307).addBox(-18.0F, 59.0F, -10.0F, 36.0F, 12.0F, 20.0F),
         PartPose.offsetAndRotation(12.0F, 39.0F, 34.0F, -0.6283185F, 0.0F, 0.0F)
      );
      var2.addOrReplaceChild(
         "LLClaw1",
         CubeListBuilder.create().texOffs(0, 1400).addBox(-5.0F, -5.0F, -20.0F, 10.0F, 10.0F, 20.0F),
         PartPose.offsetAndRotation(27.0F, 89.0F, -9.0F, 0.3839724F, 0.0F, 0.0F)
      );
      var2.addOrReplaceChild(
         "LRClaw1",
         CubeListBuilder.create().texOffs(0, 1500).addBox(-5.0F, -5.0F, -20.0F, 10.0F, 10.0F, 20.0F),
         PartPose.offsetAndRotation(-3.0F, 89.0F, -9.0F, 0.3839724F, 0.0F, 0.0F)
      );
      var2.addOrReplaceChild(
         "LCClaw2",
         CubeListBuilder.create().texOffs(0, 1600).addBox(-2.0F, -7.0F, -46.0F, 4.0F, 7.0F, 28.0F),
         PartPose.offsetAndRotation(12.0F, 89.0F, -9.0F, 0.6457718F, 0.0F, 0.0F)
      );
      var2.addOrReplaceChild(
         "LLClaw2",
         CubeListBuilder.create().texOffs(0, 1550).addBox(-2.0F, -7.0F, -46.0F, 4.0F, 7.0F, 28.0F),
         PartPose.offsetAndRotation(27.0F, 89.0F, -9.0F, 0.6457718F, 0.0F, 0.0F)
      );
      var6.addOrReplaceChild(
         "TailSpike",
         CubeListBuilder.create().texOffs(500, 0).addBox(-2.0F, -1.0F, -7.0F, 4.0F, 4.0F, 53.0F),
         PartPose.offsetAndRotation(0.0F, 27.0F, 346.0F, 0.0F, 0.0F, 0.0F)
      );
      var2.addOrReplaceChild(
         "LRClaw2",
         CubeListBuilder.create().texOffs(0, 1650).addBox(-2.0F, -7.0F, -46.0F, 4.0F, 7.0F, 28.0F),
         PartPose.offsetAndRotation(-3.0F, 89.0F, -9.0F, 0.6457718F, 0.0F, 0.0F)
      );
      var2.addOrReplaceChild(
         "LClawRear",
         CubeListBuilder.create().texOffs(0, 1350).addBox(-2.0F, -3.0F, 0.0F, 4.0F, 9.0F, 28.0F),
         PartPose.offsetAndRotation(12.0F, 95.0F, 2.0F, -0.9250245F, 0.0F, 0.0F)
      );
      var1.addOrReplaceChild(
         "NeckL1",
         CubeListBuilder.create().texOffs(500, 1100).addBox(-12.0F, -12.0F, -24.0F, 24.0F, 24.0F, 24.0F),
         PartPose.offsetAndRotation(30.0F, -113.0F, -76.0F, -0.0523599F, -0.1047198F, 0.0F)
      );
      var1.addOrReplaceChild(
         "NeckR1",
         CubeListBuilder.create().texOffs(900, 1100).addBox(-12.0F, -12.0F, -24.0F, 24.0F, 24.0F, 24.0F),
         PartPose.offsetAndRotation(-30.0F, -113.0F, -76.0F, -0.0523599F, 0.1047198F, 0.0F)
      );
      var3.addOrReplaceChild(
         "RThigh",
         CubeListBuilder.create().texOffs(200, 1050).addBox(0.0F, -14.0F, -21.0F, 25.0F, 34.0F, 42.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, (float) (Math.PI / 4), 0.0F, 0.0F)
      );
      var3.addOrReplaceChild(
         "RUpperLeg",
         CubeListBuilder.create().texOffs(200, 1137).addBox(0.0F, 12.0F, -16.0F, 24.0F, 52.0F, 24.0F),
         PartPose.offsetAndRotation(1.0F, 0.0F, 0.0F, (float) (Math.PI / 4), 0.0F, 0.0F)
      );
      var3.addOrReplaceChild(
         "RLowerLeg",
         CubeListBuilder.create().texOffs(200, 1220).addBox(-4.0F, 0.0F, -10.0F, 22.0F, 59.0F, 20.0F),
         PartPose.offsetAndRotation(6.0F, 39.0F, 34.0F, -0.6283185F, 0.0F, 0.0F)
      );
      var3.addOrReplaceChild(
         "RFoot",
         CubeListBuilder.create().texOffs(200, 1307).addBox(-11.0F, 59.0F, -10.0F, 36.0F, 12.0F, 20.0F),
         PartPose.offsetAndRotation(6.0F, 39.0F, 34.0F, -0.6283185F, 0.0F, 0.0F)
      );
      var3.addOrReplaceChild(
         "RClawRear",
         CubeListBuilder.create().texOffs(200, 1350).addBox(-2.0F, -3.0F, 0.0F, 4.0F, 9.0F, 28.0F),
         PartPose.offsetAndRotation(13.0F, 95.0F, 2.0F, -0.9250245F, 0.0F, 0.0F)
      );
      var3.addOrReplaceChild(
         "RLClaw1",
         CubeListBuilder.create().texOffs(200, 1400).addBox(-5.0F, -5.0F, -20.0F, 10.0F, 10.0F, 20.0F),
         PartPose.offsetAndRotation(28.0F, 89.0F, -9.0F, 0.3839724F, 0.0F, 0.0F)
      );
      var3.addOrReplaceChild(
         "RCClaw1",
         CubeListBuilder.create().texOffs(200, 1450).addBox(-5.0F, -5.0F, -20.0F, 10.0F, 10.0F, 20.0F),
         PartPose.offsetAndRotation(13.0F, 89.0F, -9.0F, 0.3839724F, 0.0F, 0.0F)
      );
      var3.addOrReplaceChild(
         "RRClaw1",
         CubeListBuilder.create().texOffs(200, 1500).addBox(-5.0F, -5.0F, -20.0F, 10.0F, 10.0F, 20.0F),
         PartPose.offsetAndRotation(-2.0F, 89.0F, -9.0F, 0.3839724F, 0.0F, 0.0F)
      );
      var3.addOrReplaceChild(
         "RLClaw2",
         CubeListBuilder.create().texOffs(200, 1550).addBox(-2.0F, -7.0F, -46.0F, 4.0F, 7.0F, 28.0F),
         PartPose.offsetAndRotation(28.0F, 89.0F, -9.0F, 0.6457718F, 0.0F, 0.0F)
      );
      var3.addOrReplaceChild(
         "RCClaw2",
         CubeListBuilder.create().texOffs(200, 1600).addBox(-2.0F, -7.0F, -46.0F, 4.0F, 7.0F, 28.0F),
         PartPose.offsetAndRotation(13.0F, 89.0F, -9.0F, 0.6457718F, 0.0F, 0.0F)
      );
      var3.addOrReplaceChild(
         "RRClaw2",
         CubeListBuilder.create().texOffs(200, 1650).addBox(-2.0F, -7.0F, -46.0F, 4.0F, 7.0F, 28.0F),
         PartPose.offsetAndRotation(-2.0F, 89.0F, -9.0F, 0.6457718F, 0.0F, 0.0F)
      );
      var1.addOrReplaceChild(
         "NeckL2",
         CubeListBuilder.create().texOffs(500, 1154).addBox(-11.0F, -11.0F, -40.0F, 22.0F, 22.0F, 40.0F),
         PartPose.offsetAndRotation(32.0F, -114.0F, -95.0F, 0.0F, -0.1745329F, 0.0F)
      );
      var1.addOrReplaceChild(
         "NeckC2",
         CubeListBuilder.create().texOffs(700, 1154).addBox(-11.0F, -11.0F, -40.0F, 22.0F, 22.0F, 40.0F),
         PartPose.offsetAndRotation(0.0F, -115.0F, -95.0F, -0.1570796F, 0.0F, 0.0F)
      );
      var1.addOrReplaceChild(
         "NeckR2",
         CubeListBuilder.create().texOffs(900, 1154).addBox(-11.0F, -11.0F, -40.0F, 22.0F, 22.0F, 40.0F),
         PartPose.offsetAndRotation(-32.0F, -114.0F, -95.0F, -0.0523599F, 0.1745329F, 0.0F)
      );
      var1.addOrReplaceChild(
         "NeckL3",
         CubeListBuilder.create().texOffs(500, 1222).addBox(-10.0F, -10.0F, -40.0F, 20.0F, 20.0F, 40.0F),
         PartPose.offsetAndRotation(38.0F, -114.0F, -131.0F, 0.0698132F, (float) (-Math.PI / 12), 0.0F)
      );
      var1.addOrReplaceChild(
         "NeckC3",
         CubeListBuilder.create().texOffs(700, 1222).addBox(-10.0F, -10.0F, -40.0F, 20.0F, 20.0F, 40.0F),
         PartPose.offsetAndRotation(0.0F, -120.0F, -131.0F, -0.2094395F, 0.0F, 0.0F)
      );
      var1.addOrReplaceChild(
         "NeckR3",
         CubeListBuilder.create().texOffs(900, 1222).addBox(-10.0F, -10.0F, -40.0F, 20.0F, 20.0F, 40.0F),
         PartPose.offsetAndRotation(-37.0F, -116.0F, -128.0F, -0.0523599F, 0.3141593F, 0.0F)
      );
      var1.addOrReplaceChild(
         "NeckL4",
         CubeListBuilder.create().texOffs(500, 1300).addBox(-9.0F, -9.0F, -40.0F, 18.0F, 18.0F, 40.0F),
         PartPose.offsetAndRotation(46.0F, -112.0F, -163.0F, 0.1396263F, -0.3839724F, 0.0F)
      );
      var7.addOrReplaceChild(
         "LHead1",
         CubeListBuilder.create().texOffs(500, 1425).addBox(-13.0F, -13.0F, -30.0F, 26.0F, 26.0F, 30.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1396263F, -0.3839724F, 0.0F)
      );
      var7.addOrReplaceChild(
         "LHead2",
         CubeListBuilder.create().texOffs(500, 1550).addBox(-10.0F, -7.0F, -58.0F, 20.0F, 20.0F, 28.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1396263F, -0.3839724F, 0.0F)
      );
      var7.addOrReplaceChild(
         "LHead3",
         CubeListBuilder.create().texOffs(500, 1605).addBox(-8.0F, -3.0F, -83.0F, 16.0F, 16.0F, 26.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1396263F, -0.3839724F, 0.0F)
      );
      var10.addOrReplaceChild(
         "LJaw1",
         CubeListBuilder.create().texOffs(500, 1660).addBox(-14.0F, -2.0F, -14.0F, 28.0F, 7.0F, 16.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.2443461F, -0.3839724F, 0.0F)
      );
      var10.addOrReplaceChild(
         "LJaw2",
         CubeListBuilder.create().texOffs(500, 1700).addBox(-12.0F, -2.0F, -55.0F, 24.0F, 6.0F, 46.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.2443461F, -0.3839724F, 0.0F)
      );
      var10.addOrReplaceChild(
         "LJaw3",
         CubeListBuilder.create().texOffs(500, 1765).addBox(-10.0F, -2.0F, -77.0F, 20.0F, 6.0F, 22.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.2443461F, -0.3839724F, 0.0F)
      );
      var10.addOrReplaceChild(
         "LTooth1",
         CubeListBuilder.create().texOffs(10, 0).addBox(-10.0F, -10.0F, -77.0F, 2.0F, 8.0F, 2.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.2443461F, -0.3839724F, 0.0F)
      );
      var10.addOrReplaceChild(
         "LTooth2",
         CubeListBuilder.create().texOffs(20, 0).addBox(8.0F, -10.0F, -77.0F, 2.0F, 8.0F, 2.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.2443461F, -0.3839724F, 0.0F)
      );
      var10.addOrReplaceChild(
         "LTooth3",
         CubeListBuilder.create().texOffs(30, 0).addBox(-12.0F, -8.0F, -55.0F, 2.0F, 6.0F, 2.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.2443461F, -0.3839724F, 0.0F)
      );
      var10.addOrReplaceChild(
         "LTooth4",
         CubeListBuilder.create().texOffs(40, 0).addBox(10.0F, -8.0F, -55.0F, 2.0F, 6.0F, 2.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.2443461F, -0.3839724F, 0.0F)
      );
      var1.addOrReplaceChild(
         "NeckC4",
         CubeListBuilder.create().texOffs(700, 1300).addBox(-9.0F, -9.0F, -40.0F, 18.0F, 18.0F, 40.0F),
         PartPose.offsetAndRotation(0.0F, -126.0F, -162.0F, (float) (-Math.PI / 12), 0.0F, 0.0F)
      );
      var1.addOrReplaceChild(
         "NeckR4",
         CubeListBuilder.create().texOffs(900, 1300).addBox(-9.0F, -9.0F, -40.0F, 18.0F, 18.0F, 40.0F),
         PartPose.offsetAndRotation(-47.0F, -118.0F, -161.0F, -0.1047198F, 0.3665191F, 0.0F)
      );
      var8.addOrReplaceChild(
         "CHead1",
         CubeListBuilder.create().texOffs(700, 1425).addBox(-13.0F, -13.0F, -30.0F, 26.0F, 26.0F, 30.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.296706F, 0.0F, 0.0F)
      );
      var9.addOrReplaceChild(
         "RHead1",
         CubeListBuilder.create().texOffs(900, 1425).addBox(-13.0F, -13.0F, -30.0F, 26.0F, 26.0F, 30.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.122173F, 0.418879F, 0.0F)
      );
      var8.addOrReplaceChild(
         "CHead2",
         CubeListBuilder.create().texOffs(700, 1550).addBox(-10.0F, -7.0F, -58.0F, 20.0F, 20.0F, 28.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.296706F, 0.0F, 0.0F)
      );
      var9.addOrReplaceChild(
         "RHead2",
         CubeListBuilder.create().texOffs(900, 1550).addBox(-10.0F, -7.0F, -58.0F, 20.0F, 20.0F, 28.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.122173F, 0.418879F, 0.0F)
      );
      var8.addOrReplaceChild(
         "CHead3",
         CubeListBuilder.create().texOffs(700, 1605).addBox(-8.0F, -3.0F, -83.0F, 16.0F, 16.0F, 26.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.296706F, 0.0F, 0.0F)
      );
      var9.addOrReplaceChild(
         "RHead3",
         CubeListBuilder.create().texOffs(900, 1605).addBox(-8.0F, -3.0F, -83.0F, 16.0F, 16.0F, 26.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.122173F, 0.418879F, 0.0F)
      );
      var11.addOrReplaceChild(
         "CJaw1",
         CubeListBuilder.create().texOffs(700, 1660).addBox(-14.0F, -2.0F, -14.0F, 28.0F, 7.0F, 16.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.1047198F, 0.0F, 0.0F)
      );
      var11.addOrReplaceChild(
         "CJaw2",
         CubeListBuilder.create().texOffs(700, 1700).addBox(-12.0F, -2.0F, -55.0F, 24.0F, 6.0F, 46.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.1047198F, 0.0F, 0.0F)
      );
      var11.addOrReplaceChild(
         "CJaw3",
         CubeListBuilder.create().texOffs(700, 1765).addBox(-10.0F, -2.0F, -77.0F, 20.0F, 6.0F, 22.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.1047198F, 0.0F, 0.0F)
      );
      var12.addOrReplaceChild(
         "RJaw1",
         CubeListBuilder.create().texOffs(900, 1660).addBox(-14.0F, -2.0F, -14.0F, 28.0F, 7.0F, 16.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1570796F, 0.418879F, 0.0F)
      );
      var12.addOrReplaceChild(
         "RJaw2",
         CubeListBuilder.create().texOffs(900, 1700).addBox(-12.0F, -2.0F, -55.0F, 24.0F, 6.0F, 46.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1570796F, 0.418879F, 0.0F)
      );
      var12.addOrReplaceChild(
         "RJaw3",
         CubeListBuilder.create().texOffs(900, 1765).addBox(-10.0F, -2.0F, -77.0F, 20.0F, 6.0F, 22.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1570796F, 0.418879F, 0.0F)
      );
      var11.addOrReplaceChild(
         "CTooth3",
         CubeListBuilder.create().texOffs(70, 0).addBox(-12.0F, -8.0F, -55.0F, 2.0F, 6.0F, 2.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.1047198F, 0.0F, 0.0F)
      );
      var11.addOrReplaceChild(
         "CTooth4",
         CubeListBuilder.create().texOffs(80, 0).addBox(10.0F, -8.0F, -55.0F, 2.0F, 6.0F, 2.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.1047198F, 0.0F, 0.0F)
      );
      var11.addOrReplaceChild(
         "CTooth1",
         CubeListBuilder.create().texOffs(50, 0).addBox(-10.0F, -10.0F, -77.0F, 2.0F, 8.0F, 2.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.1047198F, 0.0F, 0.0F)
      );
      var11.addOrReplaceChild(
         "CTooth2",
         CubeListBuilder.create().texOffs(60, 0).addBox(8.0F, -10.0F, -77.0F, 2.0F, 8.0F, 2.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.1047198F, 0.0F, 0.0F)
      );
      var12.addOrReplaceChild(
         "RTooth3",
         CubeListBuilder.create().texOffs(110, 0).addBox(-12.0F, -8.0F, -55.0F, 2.0F, 6.0F, 2.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1570796F, 0.418879F, 0.0F)
      );
      var12.addOrReplaceChild(
         "RTooth4",
         CubeListBuilder.create().texOffs(120, 0).addBox(10.0F, -8.0F, -55.0F, 2.0F, 6.0F, 2.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1570796F, 0.418879F, 0.0F)
      );
      var12.addOrReplaceChild(
         "RTooth1",
         CubeListBuilder.create().texOffs(90, 0).addBox(-10.0F, -10.0F, -77.0F, 2.0F, 8.0F, 2.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1570796F, 0.418879F, 0.0F)
      );
      var12.addOrReplaceChild(
         "RTooth2",
         CubeListBuilder.create().texOffs(100, 0).addBox(8.0F, -10.0F, -77.0F, 2.0F, 8.0F, 2.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1570796F, 0.418879F, 0.0F)
      );
      var7.addOrReplaceChild(
         "LLEye",
         CubeListBuilder.create().texOffs(500, 1500).addBox(13.0F, -12.0F, -29.0F, 2.0F, 6.0F, 10.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1396263F, -0.3839724F, 0.0F)
      );
      var7.addOrReplaceChild(
         "LREye",
         CubeListBuilder.create().texOffs(533, 1500).addBox(-15.0F, -12.0F, -29.0F, 2.0F, 6.0F, 10.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1396263F, -0.3839724F, 0.0F)
      );
      var8.addOrReplaceChild(
         "CLEye",
         CubeListBuilder.create().texOffs(700, 1500).addBox(13.0F, -12.0F, -29.0F, 2.0F, 6.0F, 10.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.296706F, 0.0F, 0.0F)
      );
      var8.addOrReplaceChild(
         "CREye",
         CubeListBuilder.create().texOffs(733, 1500).addBox(-15.0F, -12.0F, -29.0F, 2.0F, 6.0F, 10.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.296706F, 0.0F, 0.0F)
      );
      var9.addOrReplaceChild(
         "RLEye",
         CubeListBuilder.create().texOffs(900, 1500).addBox(13.0F, -12.0F, -29.0F, 2.0F, 6.0F, 10.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.122173F, 0.418879F, 0.0F)
      );
      var9.addOrReplaceChild(
         "RREye",
         CubeListBuilder.create().texOffs(933, 1500).addBox(-15.0F, -12.0F, -29.0F, 2.0F, 5.0F, 10.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.122173F, 0.418879F, 0.0F)
      );
      var7.addOrReplaceChild(
         "LHeadMane",
         CubeListBuilder.create().texOffs(500, 1375).addBox(0.0F, -14.0F, 0.0F, 1.0F, 23.0F, 19.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, (float) (Math.PI / 6), -0.3839724F, 0.0F)
      );
      var8.addOrReplaceChild(
         "CHeadMane",
         CubeListBuilder.create().texOffs(700, 1375).addBox(0.0F, -14.0F, 0.0F, 1.0F, 23.0F, 19.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1047198F, 0.0F, 0.0F)
      );
      var9.addOrReplaceChild(
         "RHeadMane",
         CubeListBuilder.create().texOffs(900, 1375).addBox(0.0F, -14.0F, 0.0F, 1.0F, 23.0F, 19.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.3665191F, 0.418879F, 0.0F)
      );
      var7.addOrReplaceChild(
         "LLNoseSpike",
         CubeListBuilder.create().texOffs(0, 300).addBox(24.0F, -23.0F, -76.0F, 1.0F, 1.0F, 17.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.4014257F, -0.1570796F, 0.0F)
      );
      var7.addOrReplaceChild(
         "LRNoseSpike",
         CubeListBuilder.create().texOffs(0, 325).addBox(-26.0F, -24.0F, -75.0F, 1.0F, 1.0F, 17.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.418879F, -0.6283185F, 0.0F)
      );
      var8.addOrReplaceChild(
         "CLNoseSpike",
         CubeListBuilder.create().texOffs(0, 350).addBox(24.0F, -23.0F, -76.0F, 1.0F, 1.0F, 17.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.0523599F, 0.2443461F, 0.0F)
      );
      var8.addOrReplaceChild(
         "CRNoseSpike",
         CubeListBuilder.create().texOffs(0, 375).addBox(-26.0F, -24.0F, -75.0F, 1.0F, 1.0F, 17.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.0349066F, (float) (-Math.PI / 12), 0.0F)
      );
      var9.addOrReplaceChild(
         "RLNoseSpike",
         CubeListBuilder.create().texOffs(0, 400).addBox(24.0F, -23.0F, -76.0F, 1.0F, 1.0F, 17.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1396263F, 0.6457718F, 0.0F)
      );
      var9.addOrReplaceChild(
         "RRNoseSpike",
         CubeListBuilder.create().texOffs(0, 425).addBox(-26.0F, -24.0F, -75.0F, 1.0F, 1.0F, 17.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1570796F, 0.1745329F, 0.0F)
      );
      var1.addOrReplaceChild(
         "Back1",
         CubeListBuilder.create().texOffs(167, 186).addBox(0.0F, 0.0F, 0.0F, 30.0F, 15.0F, 49.0F),
         PartPose.offsetAndRotation(-45.0F, -127.0F, -58.0F, -0.0698132F, 0.0F, 0.0F)
      );
      var1.addOrReplaceChild(
         "Back2",
         CubeListBuilder.create().texOffs(0, 186).addBox(0.0F, 0.0F, 0.0F, 30.0F, 15.0F, 49.0F),
         PartPose.offsetAndRotation(15.0F, -127.0F, -58.0F, -0.0698132F, 0.0F, 0.0F)
      );
      var4.addOrReplaceChild(
         "Lwing1",
         CubeListBuilder.create().texOffs(250, 1000).addBox(0.0F, 0.0F, 0.0F, 87.0F, 5.0F, 5.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0349066F, 0.0F)
      );
      var4.addOrReplaceChild(
         "Lwing2",
         CubeListBuilder.create().texOffs(1220, 782).addBox(0.0F, 2.0F, 0.0F, 87.0F, 1.0F, 110.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 1.0F, 0.0F, 0.0349066F, 0.0F)
      );
      var4.addOrReplaceChild(
         "Lwing3",
         CubeListBuilder.create().texOffs(250, 975).addBox(0.0F, 0.0F, 0.0F, 188.0F, 5.0F, 5.0F),
         PartPose.offsetAndRotation(84.0F, 0.0F, -3.0F, 0.0F, 0.0F, 0.0F)
      );
      var4.addOrReplaceChild(
         "Lwing4",
         CubeListBuilder.create().texOffs(1341, 625).addBox(0.0F, 2.0F, 0.0F, 188.0F, 1.0F, 147.0F),
         PartPose.offsetAndRotation(84.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F)
      );
      var4.addOrReplaceChild(
         "Lwing5",
         CubeListBuilder.create().texOffs(245, 950).addBox(0.0F, 0.0F, 0.0F, 87.0F, 5.0F, 5.0F),
         PartPose.offsetAndRotation(269.0F, 0.0F, -3.0F, 0.0F, -0.0349066F, 0.0F)
      );
      var4.addOrReplaceChild(
         "Lwing6",
         CubeListBuilder.create().texOffs(1300, 1300).addBox(0.0F, 2.0F, 1.0F, 87.0F, 1.0F, 125.0F),
         PartPose.offsetAndRotation(269.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F)
      );
      var4.addOrReplaceChild(
         "Lwing7",
         CubeListBuilder.create().texOffs(250, 900).addBox(0.0F, 0.0F, 0.0F, 150.0F, 5.0F, 5.0F),
         PartPose.offsetAndRotation(84.0F, 0.0F, -3.0F, 0.0F, 0.0F, (float) (Math.PI / 12))
      );
      var4.addOrReplaceChild(
         "Lwing9",
         CubeListBuilder.create().texOffs(250, 925).addBox(0.0F, 0.0F, 0.0F, 175.0F, 5.0F, 5.0F),
         PartPose.offsetAndRotation(84.0F, 0.0F, -3.0F, 0.0F, 0.0F, (float) (-Math.PI / 12))
      );
      var4.addOrReplaceChild(
         "Lwing8",
         CubeListBuilder.create().texOffs(1300, 1156).addBox(0.0F, 2.0F, 0.0F, 150.0F, 1.0F, 120.0F),
         PartPose.offsetAndRotation(84.0F, 0.0F, 0.0F, 0.0F, 0.0F, (float) (Math.PI / 12))
      );
      var4.addOrReplaceChild(
         "Lwing10",
         CubeListBuilder.create().texOffs(1392, 326).addBox(0.0F, 2.0F, 0.0F, 176.0F, 1.0F, 136.0F),
         PartPose.offsetAndRotation(84.0F, 0.0F, 0.0F, 0.0F, 0.0F, (float) (-Math.PI / 12))
      );
      var5.addOrReplaceChild(
         "Rwing1",
         CubeListBuilder.create().texOffs(650, 1000).addBox(-87.0F, 0.0F, 0.0F, 87.0F, 5.0F, 5.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.0349066F, 0.0F)
      );
      var5.addOrReplaceChild(
         "Rwing2",
         CubeListBuilder.create().texOffs(1619, 782).addBox(-87.0F, 2.0F, 0.0F, 87.0F, 1.0F, 110.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 1.0F, 0.0F, -0.0349066F, 0.0F)
      );
      var5.addOrReplaceChild(
         "Rwing3",
         CubeListBuilder.create().texOffs(550, 950).addBox(-188.0F, 0.0F, 0.0F, 188.0F, 5.0F, 5.0F),
         PartPose.offsetAndRotation(-84.0F, 0.0F, -3.0F, 0.0F, 0.0F, 0.0F)
      );
      var5.addOrReplaceChild(
         "Rwing4",
         CubeListBuilder.create().texOffs(1341, 470).addBox(-188.0F, 2.0F, 0.0F, 188.0F, 1.0F, 147.0F),
         PartPose.offsetAndRotation(-84.0F, 0.0F, -3.0F, 0.0F, 0.0F, 0.0F)
      );
      var5.addOrReplaceChild(
         "Rwing5",
         CubeListBuilder.create().texOffs(750, 975).addBox(-87.0F, 0.0F, 0.0F, 87.0F, 5.0F, 5.0F),
         PartPose.offsetAndRotation(-269.0F, 0.0F, -3.0F, 0.0F, 0.0349066F, 0.0F)
      );
      var5.addOrReplaceChild(
         "Rwing6",
         CubeListBuilder.create().texOffs(1300, 1436).addBox(-87.0F, 2.0F, 1.0F, 87.0F, 1.0F, 125.0F),
         PartPose.offsetAndRotation(-269.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F)
      );
      var5.addOrReplaceChild(
         "Rwing7",
         CubeListBuilder.create().texOffs(650, 900).addBox(-150.0F, 0.0F, 0.0F, 150.0F, 5.0F, 5.0F),
         PartPose.offsetAndRotation(-84.0F, 0.0F, -3.0F, 0.0F, 0.0F, (float) (-Math.PI / 12))
      );
      var5.addOrReplaceChild(
         "Rwing8",
         CubeListBuilder.create().texOffs(1300, 1024).addBox(-150.0F, 2.0F, 0.0F, 150.0F, 1.0F, 120.0F),
         PartPose.offsetAndRotation(-84.0F, 0.0F, -3.0F, 0.0F, 0.0F, (float) (-Math.PI / 12))
      );
      var5.addOrReplaceChild(
         "Rwing9",
         CubeListBuilder.create().texOffs(621, 925).addBox(-175.0F, 0.0F, 0.0F, 175.0F, 5.0F, 5.0F),
         PartPose.offsetAndRotation(-84.0F, 0.0F, -3.0F, 0.0F, 0.0F, (float) (Math.PI / 12))
      );
      var5.addOrReplaceChild(
         "Rwing10",
         CubeListBuilder.create().texOffs(1391, 184).addBox(-176.0F, 2.0F, 0.0F, 176.0F, 1.0F, 136.0F),
         PartPose.offsetAndRotation(-84.0F, 0.0F, -3.0F, 0.0F, 0.0F, (float) (Math.PI / 12))
      );
      var6.addOrReplaceChild(
         "TailTip2",
         CubeListBuilder.create().texOffs(500, 63).addBox(-35.0F, -2.0F, 36.0F, 70.0F, 4.0F, 26.0F),
         PartPose.offsetAndRotation(0.0F, 28.0F, 279.0F, 0.0F, 0.0F, 0.0F)
      );
      var1.addOrReplaceChild(
         "Ridge1",
         CubeListBuilder.create().texOffs(850, 717).addBox(-1.0F, 0.0F, 0.0F, 3.0F, 10.0F, 24.0F),
         PartPose.offsetAndRotation(0.0F, -122.0F, -75.0F, 0.3665191F, 0.0F, 0.0F)
      );
      var1.addOrReplaceChild(
         "Ridge2",
         CubeListBuilder.create().texOffs(850, 676).addBox(-1.0F, 0.0F, 0.0F, 3.0F, 10.0F, 24.0F),
         PartPose.offsetAndRotation(0.0F, -122.0F, -50.0F, 0.3665191F, 0.0F, 0.0F)
      );
      var1.addOrReplaceChild(
         "Ridge3",
         CubeListBuilder.create().texOffs(800, 600).addBox(-1.0F, 0.0F, 0.0F, 3.0F, 20.0F, 49.0F),
         PartPose.offsetAndRotation(0.0F, -120.0F, -20.0F, 0.3665191F, 0.0F, 0.0F)
      );
      var6.addOrReplaceChild(
         "Ridge4",
         CubeListBuilder.create().texOffs(800, 550).addBox(-1.0F, 3.0F, 9.0F, 3.0F, 10.0F, 22.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.3665191F, 0.0F, 0.0F)
      );
      var6.addOrReplaceChild(
         "Ridge5",
         CubeListBuilder.create().texOffs(800, 500).addBox(-1.0F, 13.0F, 33.0F, 3.0F, 10.0F, 20.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.3665191F, 0.0F, 0.0F)
      );
      var6.addOrReplaceChild(
         "Ridge6",
         CubeListBuilder.create().texOffs(638, 165).addBox(-1.0F, 2.0F, 20.0F, 3.0F, 10.0F, 20.0F),
         PartPose.offsetAndRotation(0.0F, 27.0F, 239.0F, 0.3665191F, 0.0F, 0.0F)
      );
      return LayerDefinition.create(var0, 2048, 2048).bakeRoot();
   }
}
