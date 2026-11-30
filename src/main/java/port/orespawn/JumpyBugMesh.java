package port.orespawn;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** Reconstructed from original OreSpawn ModelTrooperBug cuboids, UVs and pivots. */
final class JumpyBugMesh {
    static ModelPart create() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        root.addOrReplaceChild("legintersection", CubeListBuilder.create().texOffs(0,0)
            .addBox(-9.0000000F,-2.0000000F,-9.0000000F,18,4,18),
            PartPose.offsetAndRotation(0.0000000F,0.0000000F,0.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("legintersectionb", CubeListBuilder.create().texOffs(0,156)
            .addBox(-9.0000000F,-2.0000000F,-16.0000000F,18,4,18),
            PartPose.offsetAndRotation(0.0000000F,0.0000000F,7.0000000F,0.2230717F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("leg1start", CubeListBuilder.create().texOffs(55,0)
            .addBox(-3.0000000F,-2.5000000F,-4.0000000F,6,5,5),
            PartPose.offsetAndRotation(-7.0000000F,0.0000000F,-7.0000000F,0.0000000F,0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg1shoulder", CubeListBuilder.create().texOffs(77,0)
            .addBox(-2.5000000F,-4.5000000F,-6.0000000F,5,6,10),
            PartPose.offsetAndRotation(-10.0000000F,0.0000000F,-10.0000000F,-0.5576792F,0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg1shoulderpart2", CubeListBuilder.create().texOffs(70,18)
            .addBox(-1.5000000F,-2.5000000F,-11.0000000F,3,3,6),
            PartPose.offsetAndRotation(-10.0000000F,0.0000000F,-10.0000000F,-0.4089647F,0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg1part1", CubeListBuilder.create().texOffs(68,17)
            .addBox(-2.0000000F,-2.5000000F,-23.0000000F,4,3,26),
            PartPose.offsetAndRotation(-17.0000000F,-5.0000000F,-17.0000000F,1.1153580F,0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg1part1b", CubeListBuilder.create().texOffs(19,23)
            .addBox(-1.5000000F,0.5000000F,-23.0000000F,3,3,21),
            PartPose.offsetAndRotation(-17.0000000F,-5.0000000F,-17.0000000F,1.0781800F,0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg1elbow", CubeListBuilder.create().texOffs(68,28)
            .addBox(-1.5000000F,-5.5000000F,-22.0000000F,3,6,3),
            PartPose.offsetAndRotation(-17.0000000F,-5.0000000F,-17.0000000F,1.1153580F,0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg1part2", CubeListBuilder.create().texOffs(48,47)
            .addBox(-3.0000000F,-2.5000000F,-2.0000000F,6,4,34),
            PartPose.offsetAndRotation(-27.0000000F,12.0000000F,-27.0000000F,1.7845730F,0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg1part2b", CubeListBuilder.create().texOffs(3,53)
            .addBox(-2.5000000F,-2.5000000F,-2.0000000F,5,4,33),
            PartPose.offsetAndRotation(-27.0000000F,12.0000000F,-27.0000000F,1.7473950F,0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg1part2c", CubeListBuilder.create().texOffs(48,86)
            .addBox(-2.0000000F,-2.5000000F,-2.0000000F,4,4,32),
            PartPose.offsetAndRotation(-27.0000000F,12.0000000F,-27.0000000F,1.7102160F,0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg1part3", CubeListBuilder.create().texOffs(0,91)
            .addBox(-1.5000000F,-2.5000000F,-17.0000000F,3,4,18),
            PartPose.offsetAndRotation(-32.0000000F,-17.0000000F,-32.0000000F,1.1897160F,0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg1part3b", CubeListBuilder.create().texOffs(15,30)
            .addBox(-1.0000000F,-1.5000000F,-27.0000000F,2,3,10),
            PartPose.offsetAndRotation(-32.0000000F,-17.0000000F,-32.0000000F,1.1897160F,0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg1part3c", CubeListBuilder.create().texOffs(47,23)
            .addBox(-0.5000000F,-0.5000000F,-34.0000000F,1,2,7),
            PartPose.offsetAndRotation(-32.0000000F,-17.0000000F,-32.0000000F,1.1897160F,0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg1part3d", CubeListBuilder.create().texOffs(0,23)
            .addBox(-0.5000000F,0.5000000F,-44.0000000F,1,1,10),
            PartPose.offsetAndRotation(-32.0000000F,-17.0000000F,-32.0000000F,1.1897160F,0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg2start", CubeListBuilder.create().texOffs(55,0)
            .addBox(-3.0000000F,-2.5000000F,-4.0000000F,6,5,5),
            PartPose.offsetAndRotation(7.0000000F,0.0000000F,-7.0000000F,0.0000000F,-0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg2shoulder", CubeListBuilder.create().texOffs(77,0)
            .addBox(-2.5000000F,-4.5000000F,-6.0000000F,5,6,10),
            PartPose.offsetAndRotation(10.0000000F,0.0000000F,-10.0000000F,-0.5576792F,-0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg2shoulderpart2", CubeListBuilder.create().texOffs(70,18)
            .addBox(-1.5000000F,-2.5000000F,-11.0000000F,3,3,6),
            PartPose.offsetAndRotation(10.0000000F,0.0000000F,-10.0000000F,-0.4089647F,-0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg2part1", CubeListBuilder.create().texOffs(68,17)
            .addBox(-2.0000000F,-2.5000000F,-23.0000000F,4,3,26),
            PartPose.offsetAndRotation(17.0000000F,-5.0000000F,-17.0000000F,1.1153580F,-0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg2part1b", CubeListBuilder.create().texOffs(19,23)
            .addBox(-1.5000000F,0.5000000F,-23.0000000F,3,3,21),
            PartPose.offsetAndRotation(17.0000000F,-5.0000000F,-17.0000000F,1.0781800F,-0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg2elbow", CubeListBuilder.create().texOffs(68,28)
            .addBox(-1.5000000F,-5.5000000F,-22.0000000F,3,6,3),
            PartPose.offsetAndRotation(17.0000000F,-5.0000000F,-17.0000000F,1.1153580F,-0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg2part2", CubeListBuilder.create().texOffs(48,47)
            .addBox(-3.0000000F,-2.5000000F,-2.0000000F,6,4,34),
            PartPose.offsetAndRotation(27.0000000F,12.0000000F,-27.0000000F,1.7845730F,-0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg2part2b", CubeListBuilder.create().texOffs(3,53)
            .addBox(-2.5000000F,-2.5000000F,-2.0000000F,5,4,33),
            PartPose.offsetAndRotation(27.0000000F,12.0000000F,-27.0000000F,1.7473950F,-0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg2part2c", CubeListBuilder.create().texOffs(48,86)
            .addBox(-2.0000000F,-2.5000000F,-2.0000000F,4,4,32),
            PartPose.offsetAndRotation(27.0000000F,12.0000000F,-27.0000000F,1.7102160F,-0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg2part3", CubeListBuilder.create().texOffs(0,91)
            .addBox(-1.5000000F,-2.5000000F,-17.0000000F,3,4,18),
            PartPose.offsetAndRotation(32.0000000F,-17.0000000F,-32.0000000F,1.1897160F,-0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg2part3b", CubeListBuilder.create().texOffs(15,30)
            .addBox(-1.0000000F,-1.5000000F,-27.0000000F,2,3,10),
            PartPose.offsetAndRotation(32.0000000F,-17.0000000F,-32.0000000F,1.1897160F,-0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg2part3c", CubeListBuilder.create().texOffs(47,23)
            .addBox(-0.5000000F,-0.5000000F,-34.0000000F,1,2,7),
            PartPose.offsetAndRotation(32.0000000F,-17.0000000F,-32.0000000F,1.1897160F,-0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg2part3d", CubeListBuilder.create().texOffs(0,23)
            .addBox(-0.5000000F,0.5000000F,-44.0000000F,1,1,10),
            PartPose.offsetAndRotation(32.0000000F,-17.0000000F,-32.0000000F,1.1897160F,-0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg3start", CubeListBuilder.create().texOffs(55,0)
            .addBox(-3.0000000F,-2.5000000F,-1.0000000F,6,5,5),
            PartPose.offsetAndRotation(7.0000000F,0.0000000F,7.0000000F,0.0000000F,0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg3shoulder", CubeListBuilder.create().texOffs(114,0)
            .addBox(-2.5000000F,-4.5000000F,-4.0000000F,5,6,10),
            PartPose.offsetAndRotation(10.0000000F,0.0000000F,10.0000000F,0.5576851F,0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg3shoulderpart2", CubeListBuilder.create().texOffs(70,18)
            .addBox(-1.5000000F,-2.5000000F,5.0000000F,3,3,6),
            PartPose.offsetAndRotation(10.0000000F,0.0000000F,10.0000000F,0.4089656F,0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg3part1", CubeListBuilder.create().texOffs(68,17)
            .addBox(-2.0000000F,-2.5000000F,-3.0000000F,4,3,26),
            PartPose.offsetAndRotation(17.0000000F,-5.0000000F,17.0000000F,-1.1153530F,0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg3part1b", CubeListBuilder.create().texOffs(117,55)
            .addBox(-1.5000000F,0.5000000F,2.0000000F,3,3,21),
            PartPose.offsetAndRotation(17.0000000F,-5.0000000F,17.0000000F,-1.0781770F,0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg3elbow", CubeListBuilder.create().texOffs(68,28)
            .addBox(-1.5000000F,-5.5000000F,19.0000000F,3,6,3),
            PartPose.offsetAndRotation(17.0000000F,-5.0000000F,17.0000000F,-1.1153530F,0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg3part2", CubeListBuilder.create().texOffs(0,206)
            .addBox(-3.0000000F,-2.5000000F,-32.0000000F,6,4,34),
            PartPose.offsetAndRotation(27.0000000F,12.0000000F,27.0000000F,-1.7845820F,0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg3part2b", CubeListBuilder.create().texOffs(3,53)
            .addBox(-2.5000000F,-2.5000000F,-31.0000000F,5,4,33),
            PartPose.offsetAndRotation(27.0000000F,12.0000000F,27.0000000F,-1.7473890F,0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg3part2c", CubeListBuilder.create().texOffs(48,86)
            .addBox(-2.0000000F,-2.5000000F,-30.0000000F,4,4,32),
            PartPose.offsetAndRotation(27.0000000F,12.0000000F,27.0000000F,-1.7102130F,0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg3part3", CubeListBuilder.create().texOffs(0,178)
            .addBox(-1.5000000F,-2.5000000F,-1.0000000F,3,4,18),
            PartPose.offsetAndRotation(32.0000000F,-17.0000000F,32.0000000F,-1.1897210F,0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg3part3b", CubeListBuilder.create().texOffs(12,62)
            .addBox(-1.0000000F,-1.5000000F,17.0000000F,2,3,10),
            PartPose.offsetAndRotation(32.0000000F,-17.0000000F,32.0000000F,-1.1897210F,0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg3part3c", CubeListBuilder.create().texOffs(47,32)
            .addBox(-0.5000000F,-0.5000000F,27.0000000F,1,2,7),
            PartPose.offsetAndRotation(32.0000000F,-17.0000000F,32.0000000F,-1.1897210F,0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg3part3d", CubeListBuilder.create().texOffs(0,23)
            .addBox(-0.5000000F,0.5000000F,34.0000000F,1,1,10),
            PartPose.offsetAndRotation(32.0000000F,-17.0000000F,32.0000000F,-1.1897210F,0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg4start", CubeListBuilder.create().texOffs(55,0)
            .addBox(-3.0000000F,-2.5000000F,-1.0000000F,6,5,5),
            PartPose.offsetAndRotation(-7.0000000F,0.0000000F,7.0000000F,0.0000000F,-0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg4shoulder", CubeListBuilder.create().texOffs(114,0)
            .addBox(-2.5000000F,-4.5000000F,-4.0000000F,5,6,10),
            PartPose.offsetAndRotation(-10.0000000F,0.0000000F,10.0000000F,0.5576851F,-0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg4shoulderpart2", CubeListBuilder.create().texOffs(70,18)
            .addBox(-1.5000000F,-2.5000000F,5.0000000F,3,3,6),
            PartPose.offsetAndRotation(-10.0000000F,0.0000000F,10.0000000F,0.4089656F,-0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg4part1", CubeListBuilder.create().texOffs(68,17)
            .addBox(-2.0000000F,-2.5000000F,-3.0000000F,4,3,26),
            PartPose.offsetAndRotation(-17.0000000F,-5.0000000F,17.0000000F,-1.1153530F,-0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg4part1b", CubeListBuilder.create().texOffs(117,55)
            .addBox(-1.5000000F,0.5000000F,2.0000000F,3,3,21),
            PartPose.offsetAndRotation(-17.0000000F,-5.0000000F,17.0000000F,-1.0781770F,-0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg4elbow", CubeListBuilder.create().texOffs(68,28)
            .addBox(-1.5000000F,-5.5000000F,19.0000000F,3,6,3),
            PartPose.offsetAndRotation(-17.0000000F,-5.0000000F,17.0000000F,-1.1153530F,-0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg4part2", CubeListBuilder.create().texOffs(0,206)
            .addBox(-3.0000000F,-2.5000000F,-32.0000000F,6,4,34),
            PartPose.offsetAndRotation(-27.0000000F,12.0000000F,27.0000000F,-1.7845820F,-0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg4part2b", CubeListBuilder.create().texOffs(3,53)
            .addBox(-2.5000000F,-2.5000000F,-31.0000000F,5,4,33),
            PartPose.offsetAndRotation(-27.0000000F,12.0000000F,27.0000000F,-1.7473890F,-0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg4part2c", CubeListBuilder.create().texOffs(48,86)
            .addBox(-2.0000000F,-2.5000000F,-30.0000000F,4,4,32),
            PartPose.offsetAndRotation(-27.0000000F,12.0000000F,27.0000000F,-1.7102130F,-0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg4part3", CubeListBuilder.create().texOffs(0,178)
            .addBox(-1.5000000F,-2.5000000F,-1.0000000F,3,4,18),
            PartPose.offsetAndRotation(-32.0000000F,-17.0000000F,32.0000000F,-1.1897210F,-0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg4part3b", CubeListBuilder.create().texOffs(12,62)
            .addBox(-1.0000000F,-1.5000000F,17.0000000F,2,3,10),
            PartPose.offsetAndRotation(-32.0000000F,-17.0000000F,32.0000000F,-1.1897210F,-0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg4part3c", CubeListBuilder.create().texOffs(47,32)
            .addBox(-0.5000000F,-0.5000000F,27.0000000F,1,2,7),
            PartPose.offsetAndRotation(-32.0000000F,-17.0000000F,32.0000000F,-1.1897210F,-0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg4part3d", CubeListBuilder.create().texOffs(0,23)
            .addBox(-0.5000000F,0.5000000F,34.0000000F,1,1,10),
            PartPose.offsetAndRotation(-32.0000000F,-17.0000000F,32.0000000F,-1.1897210F,-0.7853982F,0.0000000F));
        root.addOrReplaceChild("jawbase", CubeListBuilder.create().texOffs(104,0)
            .addBox(-2.0000000F,-2.0000000F,-40.0000000F,4,3,40),
            PartPose.offsetAndRotation(0.0000000F,0.0000000F,-8.0000000F,0.2230717F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("jawbase2", CubeListBuilder.create().texOffs(133,44)
            .addBox(-6.0000000F,-2.0000000F,-8.0000000F,12,3,8),
            PartPose.offsetAndRotation(0.0000000F,0.0000000F,-8.0000000F,0.2230705F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("jawbase3", CubeListBuilder.create().texOffs(96,55)
            .addBox(-7.0000000F,-2.0000000F,-15.0000000F,14,3,7),
            PartPose.offsetAndRotation(0.0000000F,0.0000000F,-8.0000000F,0.2230705F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("jawbase4", CubeListBuilder.create().texOffs(96,47)
            .addBox(-6.0000000F,-2.0000000F,-19.0000000F,12,3,4),
            PartPose.offsetAndRotation(0.0000000F,0.0000000F,-8.0000000F,0.2230705F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("jawbase5", CubeListBuilder.create().texOffs(104,32)
            .addBox(-5.0000000F,-2.0000000F,-23.0000000F,10,3,4),
            PartPose.offsetAndRotation(0.0000000F,0.0000000F,-8.0000000F,0.2230705F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("jawbase6", CubeListBuilder.create().texOffs(104,25)
            .addBox(-4.0000000F,-2.0000000F,-26.0000000F,8,3,3),
            PartPose.offsetAndRotation(0.0000000F,0.0000000F,-8.0000000F,0.2230705F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("jawbase7", CubeListBuilder.create().texOffs(104,19)
            .addBox(-3.0000000F,-2.0000000F,-28.0000000F,6,3,2),
            PartPose.offsetAndRotation(0.0000000F,0.0000000F,-8.0000000F,0.2230705F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("jawbase8", CubeListBuilder.create().texOffs(104,150)
            .addBox(-2.0000000F,-2.0000000F,-40.0000000F,4,4,40),
            PartPose.offsetAndRotation(0.0000000F,0.0000000F,-8.0000000F,0.2146755F,0.1487144F,-0.7679449F));
        root.addOrReplaceChild("jawbase9", CubeListBuilder.create().texOffs(104,112)
            .addBox(-3.0000000F,-3.0000000F,-21.0000000F,6,6,29),
            PartPose.offsetAndRotation(0.0000000F,0.0000000F,-8.0000000F,0.1031397F,0.0743623F,-0.8377580F));
        root.addOrReplaceChild("jawleft", CubeListBuilder.create().texOffs(76,61)
            .addBox(-14.0000000F,-10.0000000F,-37.0000000F,1,11,1),
            PartPose.offsetAndRotation(0.0000000F,0.0000000F,-8.0000000F,0.2230717F,-0.3346075F,0.0000000F));
        root.addOrReplaceChild("jawright", CubeListBuilder.create().texOffs(71,61)
            .addBox(13.0000000F,-10.0000000F,-37.0000000F,1,11,1),
            PartPose.offsetAndRotation(0.0000000F,0.0000000F,-8.0000000F,0.2230717F,0.3346145F,0.0000000F));
        root.addOrReplaceChild("jawend", CubeListBuilder.create().texOffs(76,47)
            .addBox(-0.5000000F,-11.0000000F,-39.5000000F,1,12,1),
            PartPose.offsetAndRotation(0.0000000F,0.0000000F,-8.0000000F,0.2230717F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("headstart", CubeListBuilder.create().texOffs(92,87)
            .addBox(-6.5000000F,-2.0000000F,-7.0000000F,13,9,13),
            PartPose.offsetAndRotation(0.0000000F,-9.0000000F,2.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("headbase", CubeListBuilder.create().texOffs(206,0)
            .addBox(-8.0000000F,-2.0000000F,-6.0000000F,16,13,24),
            PartPose.offsetAndRotation(0.0000000F,-17.0000000F,-2.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("headbase2", CubeListBuilder.create().texOffs(300,136)
            .addBox(-8.5000000F,-2.0000000F,-6.0000000F,17,1,34),
            PartPose.offsetAndRotation(0.0000000F,-17.0000000F,-3.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("headbase3", CubeListBuilder.create().texOffs(300,129)
            .addBox(-9.0000000F,-2.0000000F,-6.0000000F,18,1,39),
            PartPose.offsetAndRotation(0.0000000F,-18.0000000F,-4.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("headbase4", CubeListBuilder.create().texOffs(300,121)
            .addBox(-9.5000000F,-2.0000000F,-6.0000000F,19,1,45),
            PartPose.offsetAndRotation(0.0000000F,-19.0000000F,-5.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("headbase5", CubeListBuilder.create().texOffs(300,117)
            .addBox(-10.0000000F,-2.0000000F,-6.0000000F,20,1,47),
            PartPose.offsetAndRotation(0.0000000F,-20.0000000F,-6.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("headbase6", CubeListBuilder.create().texOffs(300,112)
            .addBox(-11.0000000F,-2.0000000F,-6.0000000F,22,1,50),
            PartPose.offsetAndRotation(0.0000000F,-21.0000000F,-9.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("headbase7", CubeListBuilder.create().texOffs(0,123)
            .addBox(-8.0000000F,-7.0000000F,0.0000000F,16,8,24),
            PartPose.offsetAndRotation(0.0000000F,-8.0000000F,13.0000000F,0.5576792F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("headbase8", CubeListBuilder.create().texOffs(300,109)
            .addBox(-11.0000000F,-1.0000000F,-6.0000000F,22,1,51),
            PartPose.offsetAndRotation(0.0000000F,-23.0000000F,-9.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("headbase9", CubeListBuilder.create().texOffs(300,50)
            .addBox(-11.0000000F,-1.0000000F,-6.0000000F,22,1,51),
            PartPose.offsetAndRotation(0.0000000F,-24.0000000F,-9.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("headbase10", CubeListBuilder.create().texOffs(185,107)
            .addBox(-7.0000000F,-1.5000000F,-20.0000000F,14,1,42),
            PartPose.offsetAndRotation(0.0000000F,-24.0000000F,7.0000000F,0.0261799F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("headleftridge", CubeListBuilder.create().texOffs(180,153)
            .addBox(-12.0000000F,-1.0000000F,-1.0000000F,13,1,46),
            PartPose.offsetAndRotation(0.0000000F,-22.0000000F,-9.0000000F,0.0743572F,-0.2230717F,0.1487144F));
        root.addOrReplaceChild("headrightridge", CubeListBuilder.create().texOffs(300,174)
            .addBox(-1.0000000F,-1.0000000F,-1.0000000F,13,1,46),
            PartPose.offsetAndRotation(0.0000000F,-22.0000000F,-9.0000000F,0.0743572F,0.2230705F,-0.1487195F));
        root.addOrReplaceChild("antenna1", CubeListBuilder.create().texOffs(332,72)
            .addBox(-3.0000000F,-1.0000000F,-1.0000000F,5,2,2),
            PartPose.offsetAndRotation(-10.0000000F,-20.0000000F,19.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("antenna1part2", CubeListBuilder.create().texOffs(300,81)
            .addBox(-3.0000000F,-1.0000000F,1.0000000F,2,2,9),
            PartPose.offsetAndRotation(-10.0000000F,-20.0000000F,19.0000000F,0.0000000F,-0.7807508F,0.0000000F));
        root.addOrReplaceChild("antenna2", CubeListBuilder.create().texOffs(325,79)
            .addBox(-2.0000000F,-1.0000000F,-1.0000000F,5,2,2),
            PartPose.offsetAndRotation(10.0000000F,-20.0000000F,19.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("antenna2part2", CubeListBuilder.create().texOffs(300,81)
            .addBox(1.0000000F,-1.0000000F,1.0000000F,2,2,9),
            PartPose.offsetAndRotation(10.0000000F,-20.0000000F,19.0000000F,0.0000000F,0.7807556F,0.0000000F));
        root.addOrReplaceChild("eyebase1", CubeListBuilder.create().texOffs(300,121)
            .addBox(-2.5000000F,-2.5000000F,-1.5000000F,5,5,3),
            PartPose.offsetAndRotation(-6.0000000F,-14.0000000F,-8.0000000F,0.0000000F,0.7807556F,-0.3717900F));
        root.addOrReplaceChild("eye1", CubeListBuilder.create().texOffs(0,0)
            .addBox(-1.0000000F,-1.0000000F,-2.5000000F,2,2,2),
            PartPose.offsetAndRotation(-6.0000000F,-14.0000000F,-8.0000000F,0.0000000F,0.7807556F,-0.3717900F));
        root.addOrReplaceChild("eyebase2", CubeListBuilder.create().texOffs(300,121)
            .addBox(-2.5000000F,-2.5000000F,-1.5000000F,5,5,3),
            PartPose.offsetAndRotation(6.0000000F,-14.0000000F,-8.0000000F,0.0000000F,-0.7807508F,0.3717861F));
        root.addOrReplaceChild("eye2", CubeListBuilder.create().texOffs(0,0)
            .addBox(-1.0000000F,-1.0000000F,-2.5000000F,2,2,2),
            PartPose.offsetAndRotation(6.0000000F,-14.0000000F,-8.0000000F,0.0000000F,-0.7807508F,0.3717861F));
        root.addOrReplaceChild("arm1start", CubeListBuilder.create().texOffs(300,93)
            .addBox(-3.0000000F,-1.5000000F,-1.5000000F,4,3,3),
            PartPose.offsetAndRotation(-9.0000000F,-20.0000000F,-3.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("arm1part1", CubeListBuilder.create().texOffs(250,83)
            .addBox(-2.0000000F,-1.5000000F,-16.5000000F,3,3,18),
            PartPose.offsetAndRotation(-11.0000000F,-20.0000000F,-4.0000000F,0.0000000F,0.2777036F,0.0000000F));
        root.addOrReplaceChild("arm1part2", CubeListBuilder.create().texOffs(250,83)
            .addBox(-2.0000000F,-9.5000000F,-1.5000000F,3,11,3),
            PartPose.offsetAndRotation(-15.3000000F,-20.0000000F,-20.0000000F,-0.7807508F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("arm1part2b", CubeListBuilder.create().texOffs(250,69)
            .addBox(-2.0000000F,-15.5000000F,-3.5000000F,3,8,3),
            PartPose.offsetAndRotation(-15.3000000F,-20.0000000F,-20.0000000F,-1.0410010F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("arm1part2c", CubeListBuilder.create().texOffs(300,66)
            .addBox(-2.0000000F,-17.5000000F,8.5000000F,3,8,3),
            PartPose.offsetAndRotation(-15.3000000F,-20.0000000F,-19.0000000F,-0.0743572F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("arm1part3", CubeListBuilder.create().texOffs(278,60)
            .addBox(-1.0000000F,-19.5000000F,-1.0000000F,2,21,2),
            PartPose.offsetAndRotation(-15.8000000F,-36.0000000F,-8.0000000F,1.5615020F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("arm1part3b", CubeListBuilder.create().texOffs(279,84)
            .addBox(-0.5000000F,-10.5000000F,-1.0000000F,1,12,2),
            PartPose.offsetAndRotation(-15.8000000F,-36.0000000F,-8.0000000F,1.7102160F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("arm2start", CubeListBuilder.create().texOffs(300,105)
            .addBox(-1.0000000F,-1.5000000F,-1.5000000F,4,3,3),
            PartPose.offsetAndRotation(9.0000000F,-20.0000000F,-3.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("arm2part1", CubeListBuilder.create().texOffs(250,83)
            .addBox(-2.0000000F,-1.5000000F,-16.5000000F,3,3,18),
            PartPose.offsetAndRotation(11.0000000F,-20.0000000F,-4.0000000F,0.0000000F,-0.2776993F,0.0000000F));
        root.addOrReplaceChild("arm2part2", CubeListBuilder.create().texOffs(250,83)
            .addBox(-2.0000000F,-9.5000000F,-1.5000000F,3,11,3),
            PartPose.offsetAndRotation(15.3000000F,-20.0000000F,-20.0000000F,-0.7807508F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("arm2part2b", CubeListBuilder.create().texOffs(250,69)
            .addBox(-2.0000000F,-15.5000000F,-3.5000000F,3,8,3),
            PartPose.offsetAndRotation(15.3000000F,-20.0000000F,-20.0000000F,-1.0410010F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("arm2part2c", CubeListBuilder.create().texOffs(300,66)
            .addBox(-2.0000000F,-17.5000000F,8.5000000F,3,8,3),
            PartPose.offsetAndRotation(15.3000000F,-20.0000000F,-19.0000000F,-0.0743572F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("arm2part3", CubeListBuilder.create().texOffs(287,60)
            .addBox(-1.0000000F,-19.5000000F,-1.0000000F,2,21,2),
            PartPose.offsetAndRotation(14.8000000F,-36.0000000F,-8.0000000F,1.5615020F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("arm2part3b", CubeListBuilder.create().texOffs(279,84)
            .addBox(-0.5000000F,-10.5000000F,-1.0000000F,1,12,2),
            PartPose.offsetAndRotation(14.8000000F,-36.0000000F,-8.0000000F,1.7102160F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("innermouth", CubeListBuilder.create().texOffs(176,44)
            .addBox(-6.0000000F,-2.0000000F,-8.0000000F,12,3,8),
            PartPose.offsetAndRotation(0.0000000F,0.0000000F,-12.0000000F,-1.9332890F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("innermouth2", CubeListBuilder.create().texOffs(159,4)
            .addBox(-6.0000000F,-2.0000000F,-8.0000000F,12,3,8),
            PartPose.offsetAndRotation(0.0000000F,-24.0000000F,-12.0000000F,1.9332840F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("tooth1", CubeListBuilder.create().texOffs(0,6)
            .addBox(-5.0000000F,0.0000000F,-10.0000000F,2,1,2),
            PartPose.offsetAndRotation(1.0000000F,0.0000000F,-12.0000000F,-1.9332890F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("tooth2", CubeListBuilder.create().texOffs(0,6)
            .addBox(1.0000000F,0.0000000F,-10.0000000F,2,1,2),
            PartPose.offsetAndRotation(1.0000000F,0.0000000F,-12.0000000F,-1.9332890F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("tooth3", CubeListBuilder.create().texOffs(0,6)
            .addBox(1.0000000F,0.0000000F,-10.0000000F,2,1,2),
            PartPose.offsetAndRotation(-2.0000000F,0.0000000F,-12.0000000F,-1.9332890F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("tooth4", CubeListBuilder.create().texOffs(0,6)
            .addBox(-4.0000000F,-2.0000000F,-10.0000000F,2,1,2),
            PartPose.offsetAndRotation(0.0000000F,-24.0000000F,-12.0000000F,1.9332840F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("tooth5", CubeListBuilder.create().texOffs(0,6)
            .addBox(2.0000000F,-2.0000000F,-10.0000000F,2,1,2),
            PartPose.offsetAndRotation(0.0000000F,-24.0000000F,-12.0000000F,1.9332840F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("tooth6", CubeListBuilder.create().texOffs(0,6)
            .addBox(-1.0000000F,-2.0000000F,-10.0000000F,2,1,2),
            PartPose.offsetAndRotation(0.0000000F,-24.0000000F,-12.0000000F,1.9332840F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("mouthedge1", CubeListBuilder.create().texOffs(400,77)
            .addBox(-1.0000000F,-4.5000000F,-1.5000000F,3,9,14),
            PartPose.offsetAndRotation(9.0000000F,-12.0000000F,-6.0000000F,0.0000000F,-0.2230717F,0.0000000F));
        root.addOrReplaceChild("mouthedge2", CubeListBuilder.create().texOffs(400,52)
            .addBox(-2.0000000F,-4.5000000F,-1.5000000F,3,9,14),
            PartPose.offsetAndRotation(-9.0000000F,-12.0000000F,-6.0000000F,0.0000000F,0.2230717F,0.0000000F));
        root.addOrReplaceChild("mouthedge3", CubeListBuilder.create().texOffs(450,69)
            .addBox(-1.0000000F,-4.5000000F,-1.5000000F,3,9,14),
            PartPose.offsetAndRotation(8.0000000F,-6.0000000F,-7.0000000F,0.5576792F,-0.2230717F,0.0000000F));
        root.addOrReplaceChild("mouthedge4", CubeListBuilder.create().texOffs(450,93)
            .addBox(-2.0000000F,-4.5000000F,-1.5000000F,3,9,14),
            PartPose.offsetAndRotation(-8.0000000F,-6.0000000F,-7.0000000F,0.5576792F,0.2230705F,0.0000000F));
        root.addOrReplaceChild("arm3start", CubeListBuilder.create().texOffs(335,85)
            .addBox(-1.0000000F,-1.5000000F,-1.5000000F,4,3,3),
            PartPose.offsetAndRotation(10.0000000F,-9.0000000F,-3.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("arm3part1", CubeListBuilder.create().texOffs(264,108)
            .addBox(-1.0000000F,-1.5000000F,-9.5000000F,3,3,11),
            PartPose.offsetAndRotation(13.0000000F,-9.0000000F,-3.0000000F,-0.2602503F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("arm3part1b", CubeListBuilder.create().texOffs(317,67)
            .addBox(0.0000000F,-2.5000000F,-12.5000000F,3,5,4),
            PartPose.offsetAndRotation(13.0000000F,-9.0000000F,-3.0000000F,-0.2602503F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("arm3part1c", CubeListBuilder.create().texOffs(300,81)
            .addBox(-2.0000000F,-2.5000000F,-12.5100000F,3,5,0),
            PartPose.offsetAndRotation(13.0000000F,-9.0000000F,-3.0000000F,-0.2602503F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("arm4start", CubeListBuilder.create().texOffs(335,93)
            .addBox(-3.0000000F,-1.5000000F,-1.5000000F,4,3,3),
            PartPose.offsetAndRotation(-10.0000000F,-9.0000000F,-3.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("arm4part1", CubeListBuilder.create().texOffs(300,51)
            .addBox(-2.0000000F,-1.5000000F,-9.5000000F,3,3,11),
            PartPose.offsetAndRotation(-13.0000000F,-9.0000000F,-3.0000000F,-0.2602503F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("arm4part1b", CubeListBuilder.create().texOffs(322,106)
            .addBox(-3.0000000F,-2.5000000F,-12.5000000F,3,5,4),
            PartPose.offsetAndRotation(-13.0000000F,-9.0000000F,-3.0000000F,-0.2602503F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("arm4part1c", CubeListBuilder.create().texOffs(316,81)
            .addBox(-1.0000000F,-2.5000000F,-12.5100000F,3,5,0),
            PartPose.offsetAndRotation(-13.0000000F,-9.0000000F,-3.0000000F,-0.2602503F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("tongue", CubeListBuilder.create().texOffs(0,49)
            .addBox(-1.0000000F,-1.0000000F,-10.0000000F,2,2,11),
            PartPose.offsetAndRotation(0.0000000F,-12.0000000F,-8.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("tonguepart2", CubeListBuilder.create().texOffs(0,12)
            .addBox(-1.0000000F,-1.5000000F,-8.0000000F,2,3,1),
            PartPose.offsetAndRotation(0.0000000F,-12.0000000F,-8.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("upperjawridgeleft", CubeListBuilder.create().texOffs(350,27)
            .addBox(-3.0000000F,-4.0000000F,-2.0000000F,5,1,18),
            PartPose.offsetAndRotation(0.0000000F,-22.0000000F,-33.0000000F,0.2602503F,-0.3717861F,0.0000000F));
        root.addOrReplaceChild("upperjawridgeright", CubeListBuilder.create().texOffs(350,27)
            .addBox(-2.0000000F,-4.0000000F,-2.0000000F,5,1,18),
            PartPose.offsetAndRotation(0.0000000F,-22.0000000F,-33.0000000F,0.2602460F,0.3717900F,0.0000000F));
        root.addOrReplaceChild("upperjawbaseleft", CubeListBuilder.create().texOffs(235,44)
            .addBox(-5.0000000F,-3.0000000F,-16.0000000F,3,4,14),
            PartPose.offsetAndRotation(0.0000000F,-22.0000000F,-35.0000000F,0.0000000F,-0.2230717F,0.0000000F));
        root.addOrReplaceChild("upperjawbaseright", CubeListBuilder.create().texOffs(210,68)
            .addBox(2.0000000F,-3.0000000F,-16.0000000F,3,4,14),
            PartPose.offsetAndRotation(0.0000000F,-22.0000000F,-35.0000000F,0.0000000F,0.2230767F,0.0000000F));
        root.addOrReplaceChild("upperjawbase", CubeListBuilder.create().texOffs(146,76)
            .addBox(-5.0000000F,-3.0000000F,-29.0000000F,10,4,29),
            PartPose.offsetAndRotation(0.0000000F,-22.0000000F,-10.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("upperjawbase2", CubeListBuilder.create().texOffs(168,111)
            .addBox(-5.0000000F,-4.0000000F,-2.0000000F,10,5,18),
            PartPose.offsetAndRotation(0.0000000F,-22.0000000F,-33.0000000F,0.2602503F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("upperjawbase3", CubeListBuilder.create().texOffs(300,0)
            .addBox(-1.5000000F,-3.0100000F,-16.0000000F,3,3,14),
            PartPose.offsetAndRotation(0.0000000F,-22.0000000F,-35.0000000F,0.0000000F,0.0000051F,0.0000000F));
        root.addOrReplaceChild("upperjawbase4", CubeListBuilder.create().texOffs(45,161)
            .addBox(-2.0000000F,-2.0000000F,-29.0000000F,4,4,41),
            PartPose.offsetAndRotation(0.0000000F,-22.0000000F,-22.0000000F,0.0698132F,-0.0488692F,0.7807508F));
        root.addOrReplaceChild("upperjawend", CubeListBuilder.create().texOffs(160,57)
            .addBox(-0.5000000F,0.0000000F,-0.5000000F,1,10,1),
            PartPose.offsetAndRotation(0.0000000F,-20.0000000F,-50.0000000F,0.0000000F,0.0000051F,0.0000000F));
        root.addOrReplaceChild("upperjawleftend", CubeListBuilder.create().texOffs(171,58)
            .addBox(-0.5000000F,0.0000000F,-0.5000000F,1,9,1),
            PartPose.offsetAndRotation(-1.0000000F,-20.0000000F,-50.0000000F,-0.1115358F,-1.5243300F,0.0000000F));
        root.addOrReplaceChild("upperjawrightend", CubeListBuilder.create().texOffs(165,58)
            .addBox(-0.5000000F,0.0000000F,-0.5000000F,1,9,1),
            PartPose.offsetAndRotation(1.0000000F,-20.0000000F,-50.0000000F,-0.1115358F,1.5243300F,0.0000000F));
        return LayerDefinition.create(mesh,512,256).bakeRoot();
    }
}
