package port.orespawn;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

final class MobzillaMesh {
   static ModelPart create() {
      return LayerDefinition.create(mesh(), 1024, 1024).bakeRoot();
   }

   /** The classic mesh, also reused (with crystals added) by Space Mobzilla. */
   static MeshDefinition mesh() {
      MeshDefinition var0 = new MeshDefinition();
      PartDefinition var1 = var0.getRoot().addOrReplaceChild("mobzilla", CubeListBuilder.create(), PartPose.offset(0.0F, -12.0F, 0.0F));
      PartDefinition var2 = var1.addOrReplaceChild("leftLeg", CubeListBuilder.create(), PartPose.offset(40.0F, -91.0F, 2.0F));
      PartDefinition var3 = var1.addOrReplaceChild("rightLeg", CubeListBuilder.create(), PartPose.offset(-40.0F, -91.0F, 2.0F));
      PartDefinition var4 = var1.addOrReplaceChild("leftArm", CubeListBuilder.create(), PartPose.offset(36.0F, -130.0F, -42.0F));
      PartDefinition var5 = var1.addOrReplaceChild("rightArm", CubeListBuilder.create(), PartPose.offset(-36.0F, -130.0F, -42.0F));
      PartDefinition var6 = var1.addOrReplaceChild("tail", CubeListBuilder.create(), PartPose.offset(0.0F, -73.0F, 26.0F));
      PartDefinition var7 = var1.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offset(0.0F, -156.0F, -98.0F));
      var2.addOrReplaceChild(
         "LToe1",
         CubeListBuilder.create().texOffs(45, 1002).addBox(-5.0F, -2.0F, -40.0F, 10.0F, 10.0F, 6.0F),
         PartPose.offsetAndRotation(14.0F, 107.0F, 4.0F, 0.0F, (float) (Math.PI / 4), 0.0F)
      );
      var2.addOrReplaceChild(
         "LToe3",
         CubeListBuilder.create().texOffs(0, 955).addBox(-8.0F, -8.0F, -26.0F, 16.0F, 16.0F, 30.0F),
         PartPose.offsetAndRotation(14.0F, 107.0F, 4.0F, 0.0F, (float) (Math.PI / 4), 0.0F)
      );
      var2.addOrReplaceChild(
         "LToe2",
         CubeListBuilder.create().texOffs(0, 1002).addBox(-7.0F, -6.0F, -34.0F, 14.0F, 14.0F, 8.0F),
         PartPose.offsetAndRotation(14.0F, 107.0F, 4.0F, 0.0F, (float) (Math.PI / 4), 0.0F)
      );
      var2.addOrReplaceChild(
         "LToe9",
         CubeListBuilder.create().texOffs(0, 955).addBox(-8.0F, -8.0F, -26.0F, 16.0F, 16.0F, 30.0F),
         PartPose.offsetAndRotation(14.0F, 107.0F, 4.0F, 0.0F, (float) (-Math.PI / 4), 0.0F)
      );
      var2.addOrReplaceChild(
         "LToe8",
         CubeListBuilder.create().texOffs(0, 1002).addBox(-7.0F, -6.0F, -34.0F, 14.0F, 14.0F, 8.0F),
         PartPose.offsetAndRotation(14.0F, 107.0F, 4.0F, 0.0F, (float) (-Math.PI / 4), 0.0F)
      );
      var2.addOrReplaceChild(
         "LToe7",
         CubeListBuilder.create().texOffs(45, 1002).addBox(-5.0F, -2.0F, -40.0F, 10.0F, 10.0F, 6.0F),
         PartPose.offsetAndRotation(14.0F, 107.0F, 4.0F, 0.0F, (float) (-Math.PI / 4), 0.0F)
      );
      var2.addOrReplaceChild(
         "LToe6",
         CubeListBuilder.create().texOffs(92, 955).addBox(-8.0F, -8.0F, -26.0F, 16.0F, 16.0F, 36.0F),
         PartPose.offsetAndRotation(14.0F, 107.0F, 4.0F, 0.0F, 0.0F, 0.0F)
      );
      var2.addOrReplaceChild(
         "LToe5",
         CubeListBuilder.create().texOffs(0, 1002).addBox(-7.0F, -6.0F, -34.0F, 14.0F, 14.0F, 8.0F),
         PartPose.offsetAndRotation(14.0F, 107.0F, 4.0F, 0.0F, 0.0F, 0.0F)
      );
      var2.addOrReplaceChild(
         "LToe4",
         CubeListBuilder.create().texOffs(45, 1002).addBox(-5.0F, -2.0F, -40.0F, 10.0F, 10.0F, 6.0F),
         PartPose.offsetAndRotation(14.0F, 107.0F, 4.0F, 0.0F, 0.0F, 0.0F)
      );
      var3.addOrReplaceChild(
         "RToe9",
         CubeListBuilder.create().texOffs(0, 955).addBox(-8.0F, -8.0F, -26.0F, 16.0F, 16.0F, 30.0F),
         PartPose.offsetAndRotation(-14.0F, 107.0F, 4.0F, 0.0F, (float) (Math.PI / 4), 0.0F)
      );
      var3.addOrReplaceChild(
         "RToe6",
         CubeListBuilder.create().texOffs(92, 955).addBox(-8.0F, -8.0F, -26.0F, 16.0F, 16.0F, 36.0F),
         PartPose.offsetAndRotation(-14.0F, 107.0F, 4.0F, 0.0F, 0.0F, 0.0F)
      );
      var3.addOrReplaceChild(
         "RToe5",
         CubeListBuilder.create().texOffs(0, 1002).addBox(-7.0F, -6.0F, -34.0F, 14.0F, 14.0F, 8.0F),
         PartPose.offsetAndRotation(-14.0F, 107.0F, 4.0F, 0.0F, 0.0F, 0.0F)
      );
      var3.addOrReplaceChild(
         "RToe2",
         CubeListBuilder.create().texOffs(0, 1002).addBox(-7.0F, -6.0F, -34.0F, 14.0F, 14.0F, 8.0F),
         PartPose.offsetAndRotation(-14.0F, 107.0F, 4.0F, 0.0F, (float) (-Math.PI / 4), 0.0F)
      );
      var3.addOrReplaceChild(
         "RToe1",
         CubeListBuilder.create().texOffs(45, 1002).addBox(-5.0F, -2.0F, -40.0F, 10.0F, 10.0F, 6.0F),
         PartPose.offsetAndRotation(-14.0F, 107.0F, 4.0F, 0.0F, (float) (-Math.PI / 4), 0.0F)
      );
      var3.addOrReplaceChild(
         "RToe4",
         CubeListBuilder.create().texOffs(45, 1002).addBox(-5.0F, -2.0F, -40.0F, 10.0F, 10.0F, 6.0F),
         PartPose.offsetAndRotation(-14.0F, 107.0F, 4.0F, 0.0F, 0.0F, 0.0F)
      );
      var3.addOrReplaceChild(
         "RToe7",
         CubeListBuilder.create().texOffs(45, 1002).addBox(-5.0F, -2.0F, -40.0F, 10.0F, 10.0F, 6.0F),
         PartPose.offsetAndRotation(-14.0F, 107.0F, 4.0F, 0.0F, (float) (Math.PI / 4), 0.0F)
      );
      var3.addOrReplaceChild(
         "RToe8",
         CubeListBuilder.create().texOffs(0, 1002).addBox(-7.0F, -6.0F, -34.0F, 14.0F, 14.0F, 8.0F),
         PartPose.offsetAndRotation(-14.0F, 107.0F, 4.0F, 0.0F, (float) (Math.PI / 4), 0.0F)
      );
      var3.addOrReplaceChild(
         "RToe3",
         CubeListBuilder.create().texOffs(0, 955).addBox(-8.0F, -8.0F, -26.0F, 16.0F, 16.0F, 30.0F),
         PartPose.offsetAndRotation(-14.0F, 107.0F, 4.0F, 0.0F, (float) (-Math.PI / 4), 0.0F)
      );
      var2.addOrReplaceChild(
         "LThigh",
         CubeListBuilder.create().texOffs(192, 350).addBox(0.0F, -14.0F, -21.0F, 28.0F, 28.0F, 42.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.5585054F, 0.0F, 0.0F)
      );
      var2.addOrReplaceChild(
         "LLowerLeg",
         CubeListBuilder.create().texOffs(202, 556).addBox(-15.0F, -62.0F, -15.0F, 30.0F, 62.0F, 30.0F),
         PartPose.offsetAndRotation(14.0F, 105.0F, 4.0F, 0.1745329F, -0.1308997F, 0.0F)
      );
      var2.addOrReplaceChild(
         "LUpperLeg",
         CubeListBuilder.create().texOffs(152, 420).addBox(-16.0F, -52.0F, -16.0F, 32.0F, 52.0F, 32.0F),
         PartPose.offsetAndRotation(16.0F, 55.0F, -7.0F, -0.1745329F, (float) (-Math.PI / 8), -0.0872665F)
      );
      var6.addOrReplaceChild(
         "TailTip",
         CubeListBuilder.create().texOffs(0, 694).addBox(-6.0F, 0.0F, -5.0F, 12.0F, 21.0F, 10.0F),
         PartPose.offsetAndRotation(0.0F, 91.0F, 177.0F, 1.53589F, 0.0F, 0.0F)
      );
      var3.addOrReplaceChild(
         "RLegLower",
         CubeListBuilder.create().texOffs(200, 646).addBox(-15.0F, -62.0F, -15.0F, 30.0F, 62.0F, 30.0F),
         PartPose.offsetAndRotation(-14.0F, 107.0F, 4.0F, 0.1745329F, 0.1308997F, 0.0F)
      );
      var3.addOrReplaceChild(
         "RLegUpper",
         CubeListBuilder.create().texOffs(152, 420).addBox(-16.0F, -52.0F, -16.0F, 32.0F, 52.0F, 32.0F),
         PartPose.offsetAndRotation(-16.0F, 55.0F, -7.0F, -0.1745329F, (float) (Math.PI / 8), 0.0872665F)
      );
      var3.addOrReplaceChild(
         "RThigh",
         CubeListBuilder.create().texOffs(192, 350).addBox(-28.0F, -14.0F, -21.0F, 28.0F, 28.0F, 42.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.5585054F, 0.0F, 0.0F)
      );
      var7.addOrReplaceChild(
         "LowerJaw",
         CubeListBuilder.create().texOffs(272, 0).addBox(-13.0F, -5.0F, -50.0F, 26.0F, 11.0F, 50.0F),
         PartPose.offsetAndRotation(0.0F, 14.0F, -11.0F, (float) (Math.PI / 6), 0.0F, 0.0F)
      );
      var6.addOrReplaceChild(
         "TailBase",
         CubeListBuilder.create().texOffs(0, 240).addBox(-32.0F, 0.0F, -29.0F, 64.0F, 40.0F, 58.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, (float) (Math.PI / 4), 0.0F, 0.0F)
      );
      var6.addOrReplaceChild(
         "Tail2",
         CubeListBuilder.create().texOffs(0, 338).addBox(-25.0F, 0.0F, -23.0F, 50.0F, 36.0F, 46.0F),
         PartPose.offsetAndRotation(0.0F, 25.0F, 22.0F, (float) (Math.PI * 2.0 / 9.0), 0.0F, 0.0F)
      );
      var6.addOrReplaceChild(
         "Tail3",
         CubeListBuilder.create().texOffs(0, 420).addBox(-20.0F, 0.0F, -18.0F, 40.0F, 36.0F, 36.0F),
         PartPose.offsetAndRotation(0.0F, 49.0F, 40.0F, 0.8726646F, 0.0F, 0.0F)
      );
      var6.addOrReplaceChild(
         "Tail4",
         CubeListBuilder.create().texOffs(0, 492).addBox(-16.0F, 0.0F, -14.0F, 32.0F, 42.0F, 28.0F),
         PartPose.offsetAndRotation(0.0F, 70.0F, 61.0F, 1.134464F, 0.0F, 0.0F)
      );
      var6.addOrReplaceChild(
         "Tail5",
         CubeListBuilder.create().texOffs(0, 556).addBox(-13.0F, 0.0F, -11.0F, 26.0F, 42.0F, 22.0F),
         PartPose.offsetAndRotation(0.0F, 85.0F, 90.0F, 1.53589F, 0.0F, 0.0F)
      );
      var6.addOrReplaceChild(
         "Tail6",
         CubeListBuilder.create().texOffs(0, 614).addBox(-10.0F, 0.0F, -9.0F, 20.0F, 32.0F, 18.0F),
         PartPose.offsetAndRotation(0.0F, 87.0F, 128.0F, 1.53589F, 0.0F, 0.0F)
      );
      var6.addOrReplaceChild(
         "Tail7",
         CubeListBuilder.create().texOffs(0, 658).addBox(-8.0F, 0.0F, -7.0F, 16.0F, 22.0F, 14.0F),
         PartPose.offsetAndRotation(0.0F, 89.0F, 159.0F, 1.53589F, 0.0F, 0.0F)
      );
      var1.addOrReplaceChild(
         "BodyBottom",
         CubeListBuilder.create().texOffs(0, 104).addBox(-40.0F, 0.0F, -36.0F, 80.0F, 64.0F, 72.0F),
         PartPose.offsetAndRotation(0.0F, -112.0F, -20.0F, 0.8726646F, 0.0F, 0.0F)
      );
      var5.addOrReplaceChild(
         "RLowerArm",
         CubeListBuilder.create().texOffs(245, 240).addBox(-48.0F, -11.0F, -11.0F, 48.0F, 22.0F, 22.0F),
         PartPose.offsetAndRotation(-44.0F, 15.0F, -19.0F, 0.0F, (float) (-Math.PI / 4), (float) (-Math.PI / 12))
      );
      var1.addOrReplaceChild(
         "BodyCenter",
         CubeListBuilder.create().texOffs(0, 0).addBox(-36.0F, -32.0F, -32.0F, 72.0F, 40.0F, 64.0F),
         PartPose.offsetAndRotation(0.0F, -112.0F, -20.0F, 1.134464F, 0.0F, 0.0F)
      );
      var1.addOrReplaceChild(
         "Neck",
         CubeListBuilder.create().texOffs(0, 720).addBox(-23.0F, -23.0F, -32.0F, 46.0F, 46.0F, 32.0F),
         PartPose.offsetAndRotation(0.0F, -144.0F, -71.0F, -0.0698132F, 0.0F, 0.0F)
      );
      var7.addOrReplaceChild(
         "TopJaw",
         CubeListBuilder.create().texOffs(0, 892).addBox(-14.0F, -8.0F, -73.0F, 28.0F, 26.0F, 33.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0872665F, 0.0F, 0.0F)
      );
      var7.addOrReplaceChild(
         "Head",
         CubeListBuilder.create().texOffs(0, 808).addBox(-17.0F, -18.0F, -40.0F, 34.0F, 36.0F, 40.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0872665F, 0.0F, 0.0F)
      );
      var1.addOrReplaceChild(
         "BodyTop",
         CubeListBuilder.create().texOffs(0, 0).addBox(-36.0F, -32.0F, -32.0F, 72.0F, 40.0F, 64.0F),
         PartPose.offsetAndRotation(0.0F, -126.0F, -50.0F, 1.308997F, 0.0F, 0.0F)
      );
      var5.addOrReplaceChild(
         "RShoulder",
         CubeListBuilder.create().texOffs(304, 96).addBox(-16.0F, -32.0F, -32.0F, 16.0F, 42.0F, 46.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.308997F, 0.0F, 0.0F)
      );
      var5.addOrReplaceChild(
         "RThumbTip",
         CubeListBuilder.create().texOffs(422, 18).addBox(5.0F, 1.0F, -43.0F, 8.0F, 8.0F, 12.0F),
         PartPose.offsetAndRotation(-79.0F, 30.0F, -57.0F, 0.0F, 0.0F, 0.0F)
      );
      var5.addOrReplaceChild(
         "RUpperArm",
         CubeListBuilder.create().texOffs(304, 184).addBox(-54.0F, -13.0F, -13.0F, 54.0F, 26.0F, 26.0F),
         PartPose.offsetAndRotation(-2.0F, 0.0F, -10.0F, 0.0F, (float) (-Math.PI / 12), -0.3490659F)
      );
      var5.addOrReplaceChild(
         "RHand",
         CubeListBuilder.create().texOffs(245, 292).addBox(-13.0F, -13.0F, -13.0F, 26.0F, 26.0F, 26.0F),
         PartPose.offsetAndRotation(-79.0F, 30.0F, -57.0F, -1.071467F, 2.007129F, 0.1745329F)
      );
      var5.addOrReplaceChild(
         "RThumbBase",
         CubeListBuilder.create().texOffs(424, 57).addBox(2.0F, 1.0F, -32.0F, 8.0F, 8.0F, 20.0F),
         PartPose.offsetAndRotation(-79.0F, 30.0F, -57.0F, 0.0F, -0.1047198F, 0.0F)
      );
      var5.addOrReplaceChild(
         "R3rdFingerTip",
         CubeListBuilder.create().texOffs(422, 18).addBox(-10.0F, 0.0F, -41.0F, 8.0F, 8.0F, 12.0F),
         PartPose.offsetAndRotation(-79.0F, 30.0F, -57.0F, 0.0F, 0.6806784F, 0.0F)
      );
      var5.addOrReplaceChild(
         "R3rdFingerBase",
         CubeListBuilder.create().texOffs(424, 57).addBox(-11.0F, -3.0F, -30.0F, 8.0F, 8.0F, 20.0F),
         PartPose.offsetAndRotation(-79.0F, 30.0F, -57.0F, 0.122173F, 0.6457718F, 0.0F)
      );
      var5.addOrReplaceChild(
         "RIndexTip",
         CubeListBuilder.create().texOffs(422, 18).addBox(-4.0F, -12.0F, -43.0F, 8.0F, 8.0F, 12.0F),
         PartPose.offsetAndRotation(-79.0F, 30.0F, -57.0F, -0.2094395F, 0.1745329F, 0.0F)
      );
      var5.addOrReplaceChild(
         "RIndexBase",
         CubeListBuilder.create().texOffs(424, 57).addBox(-4.0F, -9.0F, -34.0F, 8.0F, 8.0F, 20.0F),
         PartPose.offsetAndRotation(-79.0F, 30.0F, -57.0F, -0.2792527F, 0.1570796F, 0.0F)
      );
      var4.addOrReplaceChild(
         "LShoulder",
         CubeListBuilder.create().texOffs(304, 96).addBox(0.0F, -32.0F, -32.0F, 16.0F, 42.0F, 46.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.308997F, 0.0F, 0.0F)
      );
      var4.addOrReplaceChild(
         "LUpperArm",
         CubeListBuilder.create().texOffs(304, 184).addBox(0.0F, -13.0F, -13.0F, 54.0F, 26.0F, 26.0F),
         PartPose.offsetAndRotation(2.0F, 0.0F, -10.0F, 0.0F, 0.296706F, 0.3490659F)
      );
      var4.addOrReplaceChild(
         "LLowerArm",
         CubeListBuilder.create().texOffs(245, 240).addBox(0.0F, -11.0F, -11.0F, 48.0F, 22.0F, 22.0F),
         PartPose.offsetAndRotation(44.0F, 15.0F, -19.0F, 0.0F, (float) (Math.PI / 4), (float) (Math.PI / 12))
      );
      var4.addOrReplaceChild(
         "LIndexBase",
         CubeListBuilder.create().texOffs(424, 57).addBox(-4.0F, -13.0F, -32.0F, 8.0F, 8.0F, 20.0F),
         PartPose.offsetAndRotation(79.0F, 30.0F, -57.0F, -0.1570796F, -0.1396263F, 0.0F)
      );
      var4.addOrReplaceChild(
         "LIndexTip",
         CubeListBuilder.create().texOffs(422, 18).addBox(-1.0F, -18.0F, -41.0F, 8.0F, 8.0F, 12.0F),
         PartPose.offsetAndRotation(79.0F, 30.0F, -57.0F, 0.0F, -0.0349066F, 0.0F)
      );
      var4.addOrReplaceChild(
         "LHand",
         CubeListBuilder.create().texOffs(245, 292).addBox(-13.0F, -13.0F, -13.0F, 26.0F, 26.0F, 26.0F),
         PartPose.offsetAndRotation(79.0F, 30.0F, -57.0F, 0.9599311F, 1.308997F, 0.1745329F)
      );
      var4.addOrReplaceChild(
         "LThumbBase",
         CubeListBuilder.create().texOffs(424, 57).addBox(-8.0F, -2.0F, -32.0F, 8.0F, 8.0F, 20.0F),
         PartPose.offsetAndRotation(79.0F, 30.0F, -56.0F, 0.1396263F, (float) (Math.PI / 12), 0.0F)
      );
      var4.addOrReplaceChild(
         "LThumbTip",
         CubeListBuilder.create().texOffs(422, 18).addBox(-12.0F, 2.0F, -40.0F, 8.0F, 8.0F, 12.0F),
         PartPose.offsetAndRotation(79.0F, 30.0F, -57.0F, 0.0F, 0.1396263F, 0.0F)
      );
      var4.addOrReplaceChild(
         "L3rdFingerTip",
         CubeListBuilder.create().texOffs(422, 18).addBox(9.0F, 2.0F, -42.0F, 8.0F, 8.0F, 12.0F),
         PartPose.offsetAndRotation(79.0F, 30.0F, -57.0F, 0.0349066F, -0.3316126F, 0.0F)
      );
      var4.addOrReplaceChild(
         "L3rdFingerBase",
         CubeListBuilder.create().texOffs(424, 57).addBox(4.0F, -5.0F, -33.0F, 8.0F, 8.0F, 20.0F),
         PartPose.offsetAndRotation(79.0F, 30.0F, -57.0F, (float) (Math.PI / 12), -0.4712389F, 0.0F)
      );
      var1.addOrReplaceChild(
         "Lspikes1",
         CubeListBuilder.create().texOffs(500, 0).addBox(0.0F, -10.0F, 0.0F, 0.0F, 10.0F, 11.0F),
         PartPose.offsetAndRotation(5.0F, -168.0F, -86.0F, -0.0872665F, 0.0F, -0.0174533F)
      );
      var1.addOrReplaceChild(
         "Rspikes1",
         CubeListBuilder.create().texOffs(500, 0).addBox(0.0F, -10.0F, 0.0F, 0.0F, 10.0F, 11.0F),
         PartPose.offsetAndRotation(-5.0F, -168.0F, -86.0F, -0.0872665F, 0.0F, -0.0174533F)
      );
      var1.addOrReplaceChild(
         "Lspike2",
         CubeListBuilder.create().texOffs(500, 30).addBox(0.0F, -25.0F, 0.0F, 0.0F, 25.0F, 21.0F),
         PartPose.offsetAndRotation(10.0F, -162.0F, -63.0F, (float) (-Math.PI / 12), 0.0F, -0.0174533F)
      );
      var1.addOrReplaceChild(
         "Rspike2",
         CubeListBuilder.create().texOffs(500, 30).addBox(0.0F, -25.0F, 0.0F, 0.0F, 25.0F, 21.0F),
         PartPose.offsetAndRotation(-10.0F, -162.0F, -63.0F, (float) (-Math.PI / 12), 0.0F, -0.0174533F)
      );
      var1.addOrReplaceChild(
         "Lspike3",
         CubeListBuilder.create().texOffs(500, 80).addBox(0.0F, -45.0F, 0.0F, 0.0F, 45.0F, 34.0F),
         PartPose.offsetAndRotation(14.0F, -153.0F, -32.0F, -0.4363323F, 0.0F, -0.0174533F)
      );
      var1.addOrReplaceChild(
         "Rspike3",
         CubeListBuilder.create().texOffs(500, 80).addBox(0.0F, -45.0F, 0.0F, 0.0F, 45.0F, 34.0F),
         PartPose.offsetAndRotation(-14.0F, -153.0F, -32.0F, -0.4363323F, 0.0F, -0.0174533F)
      );
      var1.addOrReplaceChild(
         "Lspike4",
         CubeListBuilder.create().texOffs(500, 165).addBox(0.0F, -50.0F, 0.0F, 0.0F, 50.0F, 36.0F),
         PartPose.offsetAndRotation(18.0F, -131.0F, 13.0F, -0.715585F, 0.0F, -0.0174533F)
      );
      var1.addOrReplaceChild(
         "Rspike4",
         CubeListBuilder.create().texOffs(500, 165).addBox(0.0F, -50.0F, 0.0F, 0.0F, 50.0F, 36.0F),
         PartPose.offsetAndRotation(-18.0F, -131.0F, 13.0F, -0.715585F, 0.0F, -0.0174533F)
      );
      var6.addOrReplaceChild(
         "Lspike5",
         CubeListBuilder.create().texOffs(500, 255).addBox(12.0F, -67.0F, 5.0F, 0.0F, 39.0F, 27.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, (float) (-Math.PI / 4), 0.0F, -0.0174533F)
      );
      var6.addOrReplaceChild(
         "Rspike5",
         CubeListBuilder.create().texOffs(500, 255).addBox(-12.0F, -67.0F, 5.0F, 0.0F, 39.0F, 27.0F),
         PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, (float) (-Math.PI / 4), 0.0F, -0.0174533F)
      );
      var6.addOrReplaceChild(
         "Spike6",
         CubeListBuilder.create().texOffs(500, 325).addBox(0.0F, -48.0F, 11.0F, 0.0F, 25.0F, 21.0F),
         PartPose.offsetAndRotation(0.0F, 25.0F, 22.0F, -0.8901179F, 0.0F, -0.0174533F)
      );
      var6.addOrReplaceChild(
         "Spikes7",
         CubeListBuilder.create().texOffs(500, 376).addBox(0.0F, -29.0F, 20.0F, 0.0F, 10.0F, 11.0F),
         PartPose.offsetAndRotation(0.0F, 49.0F, 40.0F, -0.7504916F, 0.0F, -0.0174533F)
      );
      return var0;
   }
}
