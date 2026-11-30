package port.orespawn;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** Cuboids and UV coordinates carried over from OreSpawn 1.7.10 ModelThePrincess. */
final class PrincessMesh {
    static ModelPart create() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(59,34).addBox(-7.0F,-3.0F,-3.0F,13F,8F,8F), PartPose.offsetAndRotation(0.5F,15.0F,1.0F,0.0F,0.0F,0.0F));
        root.addOrReplaceChild("neck1", CubeListBuilder.create().texOffs(20,45).addBox(-1.5F,-2.0F,-1.0F,3F,1F,4F), PartPose.offsetAndRotation(0.0F,15.0F,-5.0F,0.0F,0.0F,0.0F));
        root.addOrReplaceChild("neck", CubeListBuilder.create().texOffs(20,31).addBox(-1.5F,-8.0F,-1.0F,3F,8F,3F), PartPose.offsetAndRotation(0.0F,14.0F,-6.0F,0.0F,0.0F,0.0F));
        root.addOrReplaceChild("neckbase", CubeListBuilder.create().texOffs(0,76).addBox(-4.5F,-4.0F,0.0F,9F,6F,3F), PartPose.offsetAndRotation(0.0F,17.0F,5.0F,0.0F,0.0F,0.0F));
        root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(20,20).addBox(-2.0F,-3.0F,-3.5F,4F,4F,5F), PartPose.offsetAndRotation(0.0F,7.0F,-6.0F,0.0F,0.0F,0.0F));
        root.addOrReplaceChild("Rleg1", CubeListBuilder.create().texOffs(0,58).addBox(-1.5F,0.0F,-2.0F,3F,8F,4F), PartPose.offsetAndRotation(6.0F,16.0F,1.0F,0.0F,0.0F,0.0F));
        root.addOrReplaceChild("Lleg1", CubeListBuilder.create().texOffs(15,58).addBox(-1.5F,0.0F,-2.0F,3F,8F,4F), PartPose.offsetAndRotation(-6.0F,16.0F,1.0F,0.0F,0.0F,0.0F));
        root.addOrReplaceChild("snout", CubeListBuilder.create().texOffs(20,11).addBox(-1.5F,-2.0F,-8.5F,3F,3F,5F), PartPose.offsetAndRotation(0.0F,7.0F,-6.0F,0.0F,0.0F,0.0F));
        root.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(0,86).addBox(-3.0F,-2.5F,0.0F,6F,4F,7F), PartPose.offsetAndRotation(0.0F,16.0F,7.0F,-0.3839724F,0.0F,0.0F));
        root.addOrReplaceChild("tail3", CubeListBuilder.create().texOffs(0,98).addBox(-2.0F,-2.0F,0.0F,4F,3F,6F), PartPose.offsetAndRotation(0.0F,18.2F,13.0F,-0.2094395F,0.0F,0.0F));
        root.addOrReplaceChild("tail4", CubeListBuilder.create().texOffs(0,108).addBox(-1.5F,-1.5F,0.0F,3F,2F,5F), PartPose.offsetAndRotation(0.0F,19.5F,18.0F,-0.0698132F,0.0F,0.0F));
        root.addOrReplaceChild("Lwing", CubeListBuilder.create().texOffs(59,0).addBox(-22.0F,0.0F,-3.0F,22F,0F,10F), PartPose.offsetAndRotation(-6.0F,12.6F,0.0F,0.0F,0.0F,0.4014257F));
        root.addOrReplaceChild("Rwing", CubeListBuilder.create().texOffs(59,66).addBox(0.0F,0.0F,-3.0F,22F,0F,10F), PartPose.offsetAndRotation(6.0F,12.6F,0.0F,0.0F,0.0F,-0.4014257F));
        root.addOrReplaceChild("Tail5", CubeListBuilder.create().texOffs(0,116).addBox(-3.0F,0.0F,0.0F,6F,2F,4F), PartPose.offsetAndRotation(0.0F,18.0F,22.0F,0.0F,0.0F,0.0F));
        root.addOrReplaceChild("Tail6", CubeListBuilder.create().texOffs(0,123).addBox(-1.0F,0.0F,0.0F,2F,2F,2F), PartPose.offsetAndRotation(0.0F,18.0F,26.0F,0.0F,0.0F,0.0F));
        root.addOrReplaceChild("Lneck1", CubeListBuilder.create().texOffs(0,45).addBox(-1.5F,-2.0F,-1.0F,3F,1F,4F), PartPose.offsetAndRotation(4.5F,15.0F,-5.0F,0.0F,0.0F,0.0F));
        root.addOrReplaceChild("Lneck", CubeListBuilder.create().texOffs(0,30).addBox(-1.5F,-8.0F,-1.0F,3F,8F,3F), PartPose.offsetAndRotation(4.5F,14.0F,-6.0F,0.0F,0.0F,0.0F));
        root.addOrReplaceChild("Lhead", CubeListBuilder.create().texOffs(0,20).addBox(-2.0F,-3.0F,-3.5F,4F,4F,5F), PartPose.offsetAndRotation(4.5F,7.0F,-6.0F,-0.0174533F,0.0F,0.0F));
        root.addOrReplaceChild("Lsnout", CubeListBuilder.create().texOffs(0,11).addBox(-1.5F,-2.0F,-8.5F,3F,3F,5F), PartPose.offsetAndRotation(4.5F,7.0F,-6.0F,0.0F,0.0F,0.0F));
        root.addOrReplaceChild("Rneck1", CubeListBuilder.create().texOffs(40,45).addBox(-1.5F,-2.0F,-1.0F,3F,1F,4F), PartPose.offsetAndRotation(-4.5F,15.0F,-5.0F,0.0F,0.0F,0.0F));
        root.addOrReplaceChild("Rneck", CubeListBuilder.create().texOffs(40,31).addBox(-1.5F,-8.0F,-1.0F,3F,8F,3F), PartPose.offsetAndRotation(-4.5F,14.0F,-6.0F,0.0F,0.0F,0.0F));
        root.addOrReplaceChild("Rhead", CubeListBuilder.create().texOffs(40,20).addBox(-2.0F,-3.0F,-3.5F,4F,4F,5F), PartPose.offsetAndRotation(-4.5F,7.0F,-6.0F,0.0F,0.0F,0.0F));
        root.addOrReplaceChild("Rsnout", CubeListBuilder.create().texOffs(40,11).addBox(-1.5F,-2.0F,-8.5F,3F,3F,5F), PartPose.offsetAndRotation(-4.5F,7.0F,-6.0F,0.0F,0.0F,0.0F));
        root.addOrReplaceChild("headfin", CubeListBuilder.create().texOffs(20,0).addBox(-0.5F,-3.0F,1.0F,1F,4F,3F), PartPose.offsetAndRotation(0.0F,7.0F,-6.0F,-0.122173F,0.0F,0.0F));
        root.addOrReplaceChild("Lheadfin", CubeListBuilder.create().texOffs(0,0).addBox(-0.5F,-3.0F,1.0F,1F,4F,3F), PartPose.offsetAndRotation(4.5F,7.0F,-6.0F,-0.122173F,0.0F,0.0F));
        root.addOrReplaceChild("Rheadfin", CubeListBuilder.create().texOffs(40,0).addBox(-0.5F,-3.0F,1.0F,1F,4F,3F), PartPose.offsetAndRotation(-4.5F,7.0F,-6.0F,-0.122173F,0.0F,0.0F));
        root.addOrReplaceChild("Backfin", CubeListBuilder.create().texOffs(35,57).addBox(-0.5F,0.0F,0.0F,1F,3F,5F), PartPose.offsetAndRotation(0.0F,12.0F,-1.0F,0.5061455F,0.0F,0.0F));
        root.addOrReplaceChild("Rwing2", CubeListBuilder.create().texOffs(59,77).addBox(0.0F,0.0F,-3.0F,12F,0F,10F), PartPose.offsetAndRotation(6.0F,12.6F,0.0F,0.0F,0.0F,(float) (-Math.PI * 2.0 / 9.0)));
        root.addOrReplaceChild("Rwing3", CubeListBuilder.create().texOffs(59,88).addBox(0.0F,0.0F,-3.0F,10F,0F,10F), PartPose.offsetAndRotation(6.0F,12.6F,0.0F,0.0F,0.0F,-0.0698132F));
        root.addOrReplaceChild("Lwing2", CubeListBuilder.create().texOffs(59,11).addBox(-12.0F,0.0F,-3.0F,12F,0F,10F), PartPose.offsetAndRotation(-6.0F,12.6F,0.0F,0.0F,0.0F,(float) (Math.PI * 2.0 / 9.0)));
        root.addOrReplaceChild("Lwing3", CubeListBuilder.create().texOffs(59,22).addBox(-10.0F,0.0F,-3.0F,10F,0F,10F), PartPose.offsetAndRotation(-6.0F,12.6F,0.0F,0.0F,0.0F,0.0698132F));
        root.addOrReplaceChild("Ljaw", CubeListBuilder.create().texOffs(30,70).addBox(-1.5F,1.0F,-5.0F,3F,1F,5F), PartPose.offsetAndRotation(4.5F,7.0F,-7.0F,0.2443461F,0.0F,0.0F));
        root.addOrReplaceChild("jaw", CubeListBuilder.create().texOffs(30,80).addBox(-1.5F,1.0F,-5.0F,3F,1F,5F), PartPose.offsetAndRotation(0.0F,7.0F,-7.0F,0.2443461F,0.0F,0.0F));
        root.addOrReplaceChild("Rjaw", CubeListBuilder.create().texOffs(30,90).addBox(-1.5F,1.0F,-5.0F,3F,1F,5F), PartPose.offsetAndRotation(-4.5F,7.0F,-7.0F,0.2443461F,0.0F,0.0F));
        root.addOrReplaceChild("Lpower", CubeListBuilder.create().texOffs(30,100).addBox(-2.0F,-2.0F,-2.0F,4F,4F,4F), PartPose.offsetAndRotation(4.5F,17.0F,-5.0F,0.0F,0.0F,0.0F));
        root.addOrReplaceChild("Cpower", CubeListBuilder.create().texOffs(50,100).addBox(-2.0F,-2.0F,-2.0F,4F,4F,4F), PartPose.offsetAndRotation(0.0F,17.0F,-5.0F,0.0F,0.0F,0.0F));
        root.addOrReplaceChild("Rpower", CubeListBuilder.create().texOffs(70,100).addBox(-2.0F,-2.0F,-2.0F,4F,4F,4F), PartPose.offsetAndRotation(-4.5F,17.0F,-5.0F,0.0F,0.0F,0.0F));
        return LayerDefinition.create(mesh,128,128).bakeRoot();
    }
}
