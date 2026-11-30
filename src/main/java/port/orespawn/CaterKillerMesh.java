package port.orespawn;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** All 31 cuboids and UV locations from OreSpawn 1.7.10 ModelCaterKiller. */
final class CaterKillerMesh {
    static ModelPart create() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        root.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(0,50)
            .addBox(-8.0000000F,-8.0000000F,-8.0000000F,16,16,8),
            PartPose.offsetAndRotation(0.0000000F,-8.0000000F,-12.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("falsehead", CubeListBuilder.create().texOffs(0,100)
            .addBox(-10.0000000F,-27.0000000F,-11.0000000F,20,20,10),
            PartPose.offsetAndRotation(0.0000000F,-8.0000000F,-12.0000000F,-0.1570796F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("seg1", CubeListBuilder.create().texOffs(0,200)
            .addBox(-14.0000000F,-31.0000000F,0.0000000F,28,32,14),
            PartPose.offsetAndRotation(0.0000000F,-8.0000000F,-12.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("ltusk1", CubeListBuilder.create().texOffs(0,140)
            .addBox(-1.0000000F,-1.0000000F,-1.0000000F,33,3,3),
            PartPose.offsetAndRotation(9.0000000F,-25.0000000F,-19.0000000F,0.0000000F,0.5585054F,0.0000000F));
        root.addOrReplaceChild("ltusk2", CubeListBuilder.create().texOffs(0,160)
            .addBox(0.0000000F,0.0000000F,0.0000000F,20,1,1),
            PartPose.offsetAndRotation(36.0000000F,-25.0000000F,-36.0000000F,0.0000000F,0.8028515F,0.0000000F));
        root.addOrReplaceChild("rtusk1", CubeListBuilder.create().texOffs(0,150)
            .addBox(-33.0000000F,0.0000000F,0.0000000F,33,3,3),
            PartPose.offsetAndRotation(-8.0000000F,-25.0000000F,-17.0000000F,0.0000000F,-0.5585054F,0.0000000F));
        root.addOrReplaceChild("rtusk2", CubeListBuilder.create().texOffs(0,170)
            .addBox(-20.0000000F,0.0000000F,0.0000000F,20,1,1),
            PartPose.offsetAndRotation(-36.0000000F,-24.0000000F,-34.0000000F,0.0000000F,-0.8028515F,0.0000000F));
        root.addOrReplaceChild("ljaw", CubeListBuilder.create().texOffs(100,50)
            .addBox(0.0000000F,0.0000000F,0.0000000F,1,7,4),
            PartPose.offsetAndRotation(4.0000000F,-1.0000000F,-18.0000000F,0.0000000F,0.0000000F,0.1396263F));
        root.addOrReplaceChild("rjaw", CubeListBuilder.create().texOffs(125,50)
            .addBox(0.0000000F,0.0000000F,0.0000000F,1,7,4),
            PartPose.offsetAndRotation(-5.0000000F,-1.0000000F,-18.0000000F,0.0000000F,0.0000000F,-0.1396263F));
        root.addOrReplaceChild("seg1lspike", CubeListBuilder.create().texOffs(0,260)
            .addBox(-1.0000000F,-1.0000000F,-1.0000000F,33,2,2),
            PartPose.offsetAndRotation(14.0000000F,-32.0000000F,-6.0000000F,0.0000000F,0.3316126F,-0.1221730F));
        root.addOrReplaceChild("seg1rspike", CubeListBuilder.create().texOffs(0,270)
            .addBox(-33.0000000F,-1.0000000F,-1.0000000F,33,2,2),
            PartPose.offsetAndRotation(-13.0000000F,-32.0000000F,-6.0000000F,0.0000000F,-0.3316126F,0.1221730F));
        root.addOrReplaceChild("seg1ltopspike", CubeListBuilder.create().texOffs(125,260)
            .addBox(-2.0000000F,-8.0000000F,-2.0000000F,4,9,4),
            PartPose.offsetAndRotation(8.0000000F,-39.0000000F,-6.0000000F,0.0000000F,0.0000000F,0.1396263F));
        root.addOrReplaceChild("seg1rtopspike", CubeListBuilder.create().texOffs(150,260)
            .addBox(-2.0000000F,-8.0000000F,-2.0000000F,4,9,4),
            PartPose.offsetAndRotation(-10.0000000F,-39.0000000F,-6.0000000F,0.0000000F,0.0000000F,-0.1396263F));
        root.addOrReplaceChild("seg1lleg", CubeListBuilder.create().texOffs(125,200)
            .addBox(-1.0000000F,0.0000000F,-1.0000000F,2,16,2),
            PartPose.offsetAndRotation(8.0000000F,-8.0000000F,-5.0000000F,0.0000000F,0.0000000F,0.1570796F));
        root.addOrReplaceChild("seg1rleg", CubeListBuilder.create().texOffs(150,200)
            .addBox(0.0000000F,0.0000000F,0.0000000F,2,16,2),
            PartPose.offsetAndRotation(-9.0000000F,-8.0000000F,-5.0000000F,0.0000000F,0.0000000F,-0.1570796F));
        root.addOrReplaceChild("seg2", CubeListBuilder.create().texOffs(0,300)
            .addBox(-20.0000000F,-17.0000000F,-9.0000000F,40,34,18),
            PartPose.offsetAndRotation(0.0000000F,-2.0000000F,32.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("seg2lfoot", CubeListBuilder.create().texOffs(125,300)
            .addBox(-5.0000000F,0.0000000F,-5.0000000F,10,10,10),
            PartPose.offsetAndRotation(13.0000000F,14.0000000F,32.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("seg2rfoot", CubeListBuilder.create().texOffs(175,300)
            .addBox(-5.0000000F,0.0000000F,-5.0000000F,10,10,10),
            PartPose.offsetAndRotation(-13.0000000F,14.0000000F,32.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("seg2ltopspike", CubeListBuilder.create().texOffs(100,360)
            .addBox(-2.0000000F,-9.0000000F,-2.0000000F,4,9,4),
            PartPose.offsetAndRotation(14.0000000F,-18.0000000F,32.0000000F,0.0000000F,0.0000000F,0.1396263F));
        root.addOrReplaceChild("seg2rtopspike", CubeListBuilder.create().texOffs(125,360)
            .addBox(-2.0000000F,-9.0000000F,-2.0000000F,4,9,4),
            PartPose.offsetAndRotation(-14.0000000F,-18.0000000F,32.0000000F,0.0000000F,0.0000000F,-0.1396263F));
        root.addOrReplaceChild("seg2lspike", CubeListBuilder.create().texOffs(0,360)
            .addBox(0.0000000F,-1.0000000F,-1.0000000F,20,2,2),
            PartPose.offsetAndRotation(18.0000000F,-9.0000000F,32.0000000F,0.0000000F,0.0000000F,-0.0698132F));
        root.addOrReplaceChild("seg2rspike", CubeListBuilder.create().texOffs(0,370)
            .addBox(-20.0000000F,-1.0000000F,-1.0000000F,20,2,2),
            PartPose.offsetAndRotation(-18.0000000F,-9.0000000F,32.0000000F,0.0000000F,0.0000000F,0.0698132F));
        root.addOrReplaceChild("seg3", CubeListBuilder.create().texOffs(0,400)
            .addBox(-15.0000000F,-14.0000000F,-7.0000000F,30,28,14),
            PartPose.offsetAndRotation(0.0000000F,3.0000000F,48.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("seg3lfoot", CubeListBuilder.create().texOffs(100,400)
            .addBox(-4.0000000F,0.0000000F,-6.0000000F,8,8,12),
            PartPose.offsetAndRotation(10.0000000F,16.0000000F,48.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("seg3rfoot", CubeListBuilder.create().texOffs(150,400)
            .addBox(-4.0000000F,0.0000000F,-6.0000000F,8,8,12),
            PartPose.offsetAndRotation(-10.0000000F,16.0000000F,48.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("seg3lspike", CubeListBuilder.create().texOffs(0,450)
            .addBox(0.0000000F,-1.0000000F,-1.0000000F,14,2,2),
            PartPose.offsetAndRotation(14.0000000F,-4.0000000F,48.0000000F,0.0000000F,0.0000000F,-0.0698132F));
        root.addOrReplaceChild("seg3rspike", CubeListBuilder.create().texOffs(0,460)
            .addBox(-14.0000000F,-1.0000000F,-1.0000000F,14,2,2),
            PartPose.offsetAndRotation(-14.0000000F,-4.0000000F,48.0000000F,0.0000000F,0.0000000F,0.0698132F));
        root.addOrReplaceChild("seg3ltopspike", CubeListBuilder.create().texOffs(100,450)
            .addBox(-2.0000000F,-13.0000000F,-2.0000000F,3,13,3),
            PartPose.offsetAndRotation(10.0000000F,-10.0000000F,48.0000000F,0.0000000F,0.0000000F,0.1396263F));
        root.addOrReplaceChild("seg3rtopspike", CubeListBuilder.create().texOffs(120,450)
            .addBox(-2.0000000F,-13.0000000F,-2.0000000F,3,13,3),
            PartPose.offsetAndRotation(-10.0000000F,-10.0000000F,48.0000000F,0.0000000F,0.0000000F,-0.1396263F));
        root.addOrReplaceChild("seg3lbackspike", CubeListBuilder.create().texOffs(50,450)
            .addBox(-2.0000000F,-20.0000000F,-2.0000000F,4,20,4),
            PartPose.offsetAndRotation(13.0000000F,-8.0000000F,54.0000000F,-0.9773844F,0.2792527F,0.1396263F));
        root.addOrReplaceChild("seg3rbackspike", CubeListBuilder.create().texOffs(75,450)
            .addBox(-2.0000000F,-20.0000000F,-2.0000000F,4,20,4),
            PartPose.offsetAndRotation(-13.0000000F,-8.0000000F,54.0000000F,-0.9773844F,-0.3490659F,0.1396263F));
        return LayerDefinition.create(mesh,256,512).bakeRoot();
    }
}
