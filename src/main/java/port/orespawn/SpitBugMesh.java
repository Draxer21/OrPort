package port.orespawn;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** Reconstructed from original OreSpawn ModelSpitBug cuboids, UVs and pivots. */
final class SpitBugMesh {
    static ModelPart create() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        root.addOrReplaceChild("legintersection", CubeListBuilder.create().texOffs(0,0)
            .addBox(-6.0000000F,-2.0000000F,-7.0000000F,12,6,14),
            PartPose.offsetAndRotation(0.0000000F,3.0000000F,1.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("legintersectionpart2", CubeListBuilder.create().texOffs(0,21)
            .addBox(-8.0000000F,-2.0000000F,0.0000000F,8,6,8),
            PartPose.offsetAndRotation(0.0000000F,3.0000000F,2.0000000F,0.0000000F,0.7853982F,0.0000000F));
        root.addOrReplaceChild("legintersectionpart3", CubeListBuilder.create().texOffs(282,18)
            .addBox(-7.0000000F,3.0000000F,-6.0000000F,14,2,12),
            PartPose.offsetAndRotation(0.0000000F,3.0000000F,1.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("leg1start", CubeListBuilder.create().texOffs(53,0)
            .addBox(-3.0000000F,-3.0000000F,-3.0000000F,6,6,4),
            PartPose.offsetAndRotation(4.0000000F,3.0000000F,-4.0000000F,0.0000000F,-0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg1startpart2", CubeListBuilder.create().texOffs(53,19)
            .addBox(-2.5000000F,-2.0000000F,-3.0000000F,5,5,4),
            PartPose.offsetAndRotation(6.0000000F,3.0000000F,-6.0000000F,0.3717861F,-0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg1startpart3", CubeListBuilder.create().texOffs(53,29)
            .addBox(-2.0000000F,-2.0000000F,-4.0000000F,4,4,2),
            PartPose.offsetAndRotation(6.0000000F,3.0000000F,-6.0000000F,0.6692150F,-0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg1", CubeListBuilder.create().texOffs(45,36)
            .addBox(-1.5000000F,-3.0000000F,-13.0000000F,3,3,10),
            PartPose.offsetAndRotation(6.0000000F,3.0000000F,-6.0000000F,1.0410010F,-0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg1part2", CubeListBuilder.create().texOffs(33,50)
            .addBox(-2.0000000F,-1.5000000F,-13.0000000F,4,3,15),
            PartPose.offsetAndRotation(12.0000000F,13.0000000F,-12.0000000F,-1.1525370F,-0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg1part2b", CubeListBuilder.create().texOffs(33,50)
            .addBox(-2.0000000F,0.5000000F,1.0000000F,4,1,3),
            PartPose.offsetAndRotation(12.0000000F,13.0000000F,-12.0000000F,-0.7435722F,-0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg1part2c", CubeListBuilder.create().texOffs(33,50)
            .addBox(-2.0000000F,-7.5000000F,-13.0000000F,4,1,3),
            PartPose.offsetAndRotation(12.0000000F,13.0000000F,-12.0000000F,-0.6320451F,-0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg1part2d", CubeListBuilder.create().texOffs(2,50)
            .addBox(-1.5000000F,-1.5000000F,-10.0000000F,3,3,12),
            PartPose.offsetAndRotation(12.0000000F,13.0000000F,-12.0000000F,-1.0410010F,-0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg1part3", CubeListBuilder.create().texOffs(51,69)
            .addBox(-1.5000000F,-1.5000000F,-7.0000000F,3,3,7),
            PartPose.offsetAndRotation(16.0000000F,3.0000000F,-16.0000000F,0.6692150F,-0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg1part3b", CubeListBuilder.create().texOffs(55,80)
            .addBox(-2.0000000F,-2.0000000F,-2.0000000F,4,16,4),
            PartPose.offsetAndRotation(20.0000000F,8.0000000F,-20.0000000F,-0.4833219F,-0.7853982F,-0.0349066F));
        root.addOrReplaceChild("leg1part3c", CubeListBuilder.create().texOffs(42,80)
            .addBox(-2.0000000F,14.0000000F,0.0000000F,4,3,2),
            PartPose.offsetAndRotation(20.0000000F,8.0000000F,-20.0000000F,-0.4833219F,-0.7853982F,-0.0349066F));
        root.addOrReplaceChild("leg2start", CubeListBuilder.create().texOffs(52,0)
            .addBox(-3.0000000F,-3.0000000F,-3.0000000F,6,6,4),
            PartPose.offsetAndRotation(-4.0000000F,3.0000000F,-4.0000000F,0.0000000F,0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg2startpart2", CubeListBuilder.create().texOffs(53,19)
            .addBox(-2.5000000F,-2.0000000F,-3.0000000F,5,5,4),
            PartPose.offsetAndRotation(-6.0000000F,3.0000000F,-6.0000000F,0.3717861F,0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg2startpart3", CubeListBuilder.create().texOffs(53,29)
            .addBox(-2.0000000F,-2.0000000F,-4.0000000F,4,4,2),
            PartPose.offsetAndRotation(-6.0000000F,3.0000000F,-6.0000000F,0.6692150F,0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg2", CubeListBuilder.create().texOffs(45,36)
            .addBox(-1.5000000F,-3.0000000F,-13.0000000F,3,3,10),
            PartPose.offsetAndRotation(-6.0000000F,3.0000000F,-6.0000000F,1.0410010F,0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg2part2", CubeListBuilder.create().texOffs(72,50)
            .addBox(-2.0000000F,-1.5000000F,-13.0000000F,4,3,15),
            PartPose.offsetAndRotation(-12.0000000F,13.0000000F,-12.0000000F,-1.1525370F,0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg2part2b", CubeListBuilder.create().texOffs(33,50)
            .addBox(-2.0000000F,0.5000000F,1.0000000F,4,1,3),
            PartPose.offsetAndRotation(-12.0000000F,13.0000000F,-12.0000000F,-0.7435722F,0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg2part2c", CubeListBuilder.create().texOffs(33,50)
            .addBox(-2.0000000F,-7.5000000F,-13.0000000F,4,1,3),
            PartPose.offsetAndRotation(-12.0000000F,13.0000000F,-12.0000000F,-0.6320451F,0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg2part2d", CubeListBuilder.create().texOffs(2,50)
            .addBox(-1.5000000F,-1.5000000F,-10.0000000F,3,3,12),
            PartPose.offsetAndRotation(-12.0000000F,13.0000000F,-12.0000000F,-1.0410010F,0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg2part3", CubeListBuilder.create().texOffs(51,69)
            .addBox(-1.5000000F,-1.5000000F,-7.0000000F,3,3,7),
            PartPose.offsetAndRotation(-16.0000000F,3.0000000F,-16.0000000F,0.6692150F,0.7853982F,0.0000000F));
        root.addOrReplaceChild("leg2part3b", CubeListBuilder.create().texOffs(55,80)
            .addBox(-2.0000000F,-2.0000000F,-2.0000000F,4,16,4),
            PartPose.offsetAndRotation(-20.0000000F,8.0000000F,-20.0000000F,-0.4833219F,0.7853982F,-0.0349066F));
        root.addOrReplaceChild("leg2part3c", CubeListBuilder.create().texOffs(42,80)
            .addBox(-2.0000000F,14.0000000F,0.0000000F,4,3,2),
            PartPose.offsetAndRotation(-20.0000000F,8.0000000F,-20.0000000F,-0.4833219F,0.7853982F,-0.0349066F));
        root.addOrReplaceChild("leg3start", CubeListBuilder.create().texOffs(52,0)
            .addBox(-3.0000000F,-3.0000000F,-3.0000000F,6,6,4),
            PartPose.offsetAndRotation(4.0000000F,3.0000000F,6.0000000F,0.0000000F,-2.3561940F,0.0000000F));
        root.addOrReplaceChild("leg3startpart2", CubeListBuilder.create().texOffs(72,19)
            .addBox(-2.5000000F,-2.0000000F,-3.0000000F,5,5,4),
            PartPose.offsetAndRotation(6.0000000F,3.0000000F,8.0000000F,0.3717861F,-2.3561940F,0.0000000F));
        root.addOrReplaceChild("leg3startpart3", CubeListBuilder.create().texOffs(72,29)
            .addBox(-2.0000000F,-2.0000000F,-4.0000000F,4,4,2),
            PartPose.offsetAndRotation(6.0000000F,3.0000000F,8.0000000F,0.6692150F,-2.3561940F,0.0000000F));
        root.addOrReplaceChild("leg3", CubeListBuilder.create().texOffs(72,36)
            .addBox(-1.5000000F,-3.0000000F,-13.0000000F,3,3,10),
            PartPose.offsetAndRotation(6.0000000F,3.0000000F,8.0000000F,1.0410010F,-2.3561940F,0.0000000F));
        root.addOrReplaceChild("leg3part2", CubeListBuilder.create().texOffs(33,50)
            .addBox(-2.0000000F,-1.5000000F,-13.0000000F,4,3,15),
            PartPose.offsetAndRotation(12.0000000F,13.0000000F,14.0000000F,-1.1525370F,-2.3561940F,0.0000000F));
        root.addOrReplaceChild("leg3part2b", CubeListBuilder.create().texOffs(33,50)
            .addBox(-2.0000000F,0.5000000F,1.0000000F,4,1,3),
            PartPose.offsetAndRotation(12.0000000F,13.0000000F,14.0000000F,-0.7435722F,-2.3561940F,0.0000000F));
        root.addOrReplaceChild("leg3part2c", CubeListBuilder.create().texOffs(33,50)
            .addBox(-2.0000000F,-7.5000000F,-13.0000000F,4,1,3),
            PartPose.offsetAndRotation(12.0000000F,13.0000000F,14.0000000F,-0.6320451F,-2.3561940F,0.0000000F));
        root.addOrReplaceChild("leg3part2d", CubeListBuilder.create().texOffs(111,50)
            .addBox(-1.5000000F,-1.5000000F,-10.0000000F,3,3,12),
            PartPose.offsetAndRotation(12.0000000F,13.0000000F,14.0000000F,-1.0410010F,-2.3561940F,0.0000000F));
        root.addOrReplaceChild("leg3part3", CubeListBuilder.create().texOffs(72,69)
            .addBox(-1.5000000F,-1.5000000F,-7.0000000F,3,3,7),
            PartPose.offsetAndRotation(16.0000000F,3.0000000F,18.0000000F,0.6692150F,-2.3561940F,0.0000000F));
        root.addOrReplaceChild("leg3part3b", CubeListBuilder.create().texOffs(72,80)
            .addBox(-2.0000000F,-2.0000000F,-2.0000000F,4,16,4),
            PartPose.offsetAndRotation(20.0000000F,8.0000000F,22.0000000F,-0.4833219F,-2.3561940F,-0.0349066F));
        root.addOrReplaceChild("leg3part3c", CubeListBuilder.create().texOffs(89,80)
            .addBox(-2.0000000F,14.0000000F,0.0000000F,4,3,2),
            PartPose.offsetAndRotation(20.0000000F,8.0000000F,22.0000000F,-0.4833219F,-2.3561940F,-0.0349066F));
        root.addOrReplaceChild("leg4start", CubeListBuilder.create().texOffs(52,0)
            .addBox(-3.0000000F,-3.0000000F,-3.0000000F,6,6,4),
            PartPose.offsetAndRotation(-4.0000000F,3.0000000F,6.0000000F,0.0000000F,2.3561940F,0.0000000F));
        root.addOrReplaceChild("leg4startpart2", CubeListBuilder.create().texOffs(72,19)
            .addBox(-2.5000000F,-2.0000000F,-3.0000000F,5,5,4),
            PartPose.offsetAndRotation(-6.0000000F,3.0000000F,8.0000000F,0.3717861F,2.3561940F,0.0000000F));
        root.addOrReplaceChild("leg4startpart3", CubeListBuilder.create().texOffs(72,29)
            .addBox(-2.0000000F,-2.0000000F,-4.0000000F,4,4,2),
            PartPose.offsetAndRotation(-6.0000000F,3.0000000F,8.0000000F,0.6692150F,2.3561940F,0.0000000F));
        root.addOrReplaceChild("leg4", CubeListBuilder.create().texOffs(72,36)
            .addBox(-1.5000000F,-3.0000000F,-13.0000000F,3,3,10),
            PartPose.offsetAndRotation(-6.0000000F,3.0000000F,8.0000000F,1.0410010F,2.3561940F,0.0000000F));
        root.addOrReplaceChild("leg4part2", CubeListBuilder.create().texOffs(72,50)
            .addBox(-2.0000000F,-1.5000000F,-13.0000000F,4,3,15),
            PartPose.offsetAndRotation(-12.0000000F,13.0000000F,14.0000000F,-1.1525370F,2.3561940F,0.0000000F));
        root.addOrReplaceChild("leg4part2b", CubeListBuilder.create().texOffs(33,50)
            .addBox(-2.0000000F,0.5000000F,1.0000000F,4,1,3),
            PartPose.offsetAndRotation(-12.0000000F,13.0000000F,14.0000000F,-0.7435722F,2.3631760F,0.0000000F));
        root.addOrReplaceChild("leg4part2c", CubeListBuilder.create().texOffs(33,50)
            .addBox(-2.0000000F,-7.5000000F,-13.0000000F,4,1,3),
            PartPose.offsetAndRotation(-12.0000000F,13.0000000F,14.0000000F,-0.6320451F,2.3561940F,0.0000000F));
        root.addOrReplaceChild("leg4part2d", CubeListBuilder.create().texOffs(111,50)
            .addBox(-1.5000000F,-1.5000000F,-10.0000000F,3,3,12),
            PartPose.offsetAndRotation(-12.0000000F,13.0000000F,14.0000000F,-1.0410010F,2.3561940F,0.0000000F));
        root.addOrReplaceChild("leg4part3", CubeListBuilder.create().texOffs(72,69)
            .addBox(-1.5000000F,-1.5000000F,-7.0000000F,3,3,7),
            PartPose.offsetAndRotation(-16.0000000F,3.0000000F,18.0000000F,0.6692150F,2.3561940F,0.0000000F));
        root.addOrReplaceChild("leg4part3b", CubeListBuilder.create().texOffs(72,80)
            .addBox(-2.0000000F,-2.0000000F,-2.0000000F,4,16,4),
            PartPose.offsetAndRotation(-20.0000000F,8.0000000F,22.0000000F,-0.4833219F,2.3561940F,-0.0349066F));
        root.addOrReplaceChild("leg4part3c", CubeListBuilder.create().texOffs(42,80)
            .addBox(-2.0000000F,14.0000000F,0.0000000F,4,3,2),
            PartPose.offsetAndRotation(-20.0000000F,8.0000000F,22.0000000F,-0.4833219F,2.3561940F,-0.0349066F));
        root.addOrReplaceChild("bodybase", CubeListBuilder.create().texOffs(98,0)
            .addBox(-5.0000000F,-20.0000000F,-6.5000000F,10,20,13),
            PartPose.offsetAndRotation(0.0000000F,1.0000000F,1.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("bodybasepart2", CubeListBuilder.create().texOffs(146,0)
            .addBox(-6.0000000F,-20.0000000F,-7.5000000F,12,12,21),
            PartPose.offsetAndRotation(0.0000000F,1.0000000F,1.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("bodybasepart3", CubeListBuilder.create().texOffs(213,0)
            .addBox(-6.5000000F,-20.0000000F,-7.5000000F,13,12,21),
            PartPose.offsetAndRotation(0.0000000F,1.0000000F,1.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("bodybasepart4", CubeListBuilder.create().texOffs(132,34)
            .addBox(-5.0000000F,-18.0000000F,-16.5000000F,10,8,9),
            PartPose.offsetAndRotation(0.0000000F,1.0000000F,1.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("bodybasepart5", CubeListBuilder.create().texOffs(172,36)
            .addBox(-5.0000000F,-19.0000000F,13.5000000F,10,10,5),
            PartPose.offsetAndRotation(0.0000000F,1.0000000F,1.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("bodybasepart6", CubeListBuilder.create().texOffs(142,53)
            .addBox(-4.5000000F,-18.0000000F,18.5000000F,9,4,3),
            PartPose.offsetAndRotation(0.0000000F,1.0000000F,1.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("bodybasepart7", CubeListBuilder.create().texOffs(167,53)
            .addBox(-2.5000000F,-26.0000000F,-10.5000000F,5,2,9),
            PartPose.offsetAndRotation(0.0000000F,1.0000000F,1.0000000F,-1.2640730F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("bodybasepart8", CubeListBuilder.create().texOffs(111,68)
            .addBox(-6.0000000F,-13.0000000F,-18.5000000F,12,10,11),
            PartPose.offsetAndRotation(0.0000000F,1.0000000F,1.0000000F,-0.4089647F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("bodybasepart9", CubeListBuilder.create().texOffs(157,66)
            .addBox(-7.5000000F,-14.0000000F,-11.5000000F,15,16,7),
            PartPose.offsetAndRotation(0.0000000F,1.0000000F,1.0000000F,-1.4127870F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("bodybasepart10", CubeListBuilder.create().texOffs(204,35)
            .addBox(-7.5000000F,-22.0000000F,-9.5000000F,15,5,22),
            PartPose.offsetAndRotation(0.0000000F,1.0000000F,1.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("bodybasepart11", CubeListBuilder.create().texOffs(204,63)
            .addBox(-6.5000000F,-21.0000000F,-14.5000000F,13,4,5),
            PartPose.offsetAndRotation(0.0000000F,1.0000000F,1.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("bodybasepart12", CubeListBuilder.create().texOffs(282,0)
            .addBox(-5.0000000F,-3.0000000F,2.5000000F,10,4,12),
            PartPose.offsetAndRotation(0.0000000F,1.0000000F,1.0000000F,0.4833219F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("bodybasepart13", CubeListBuilder.create().texOffs(327,0)
            .addBox(4.0000000F,1.0000000F,-3.5000000F,4,2,10),
            PartPose.offsetAndRotation(0.0000000F,1.0000000F,1.0000000F,0.1858931F,0.0000000F,-1.0038220F));
        root.addOrReplaceChild("bodybasepart14", CubeListBuilder.create().texOffs(327,0)
            .addBox(-8.0000000F,1.0000000F,-3.5000000F,4,2,10),
            PartPose.offsetAndRotation(0.0000000F,1.0000000F,1.0000000F,0.1858950F,0.0000000F,1.0038260F));
        root.addOrReplaceChild("bodybasepart15", CubeListBuilder.create().texOffs(144,91)
            .addBox(-2.5000000F,-25.0000000F,1.5000000F,5,3,7),
            PartPose.offsetAndRotation(0.0000000F,1.0000000F,1.0000000F,-0.7504916F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("upperjawbase", CubeListBuilder.create().texOffs(0,37)
            .addBox(-3.5000000F,-2.0000000F,-6.0000000F,7,5,6),
            PartPose.offsetAndRotation(0.0000000F,-13.0000000F,-15.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("upperjawbasepart1", CubeListBuilder.create().texOffs(35,28)
            .addBox(-4.5000000F,-1.0000000F,-7.0000000F,3,3,2),
            PartPose.offsetAndRotation(0.0000000F,-13.0000000F,-15.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("upperjawbasepart2", CubeListBuilder.create().texOffs(35,28)
            .addBox(1.5000000F,-1.0000000F,-7.0000000F,3,3,2),
            PartPose.offsetAndRotation(0.0000000F,-13.0000000F,-15.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("upperjawbasepart3", CubeListBuilder.create().texOffs(27,37)
            .addBox(-1.0000000F,-1.0000000F,-7.0000000F,2,3,2),
            PartPose.offsetAndRotation(0.0000000F,-13.0000000F,-15.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("tooth1", CubeListBuilder.create().texOffs(116,34)
            .addBox(-1.5000000F,-2.0000000F,-14.0000000F,2,2,7),
            PartPose.offsetAndRotation(0.0000000F,-13.0000000F,-15.0000000F,0.2602503F,0.3717861F,0.0000000F));
        root.addOrReplaceChild("tooth2", CubeListBuilder.create().texOffs(116,34)
            .addBox(-0.5000000F,-2.0000000F,-14.0000000F,2,2,7),
            PartPose.offsetAndRotation(0.0000000F,-13.0000000F,-15.0000000F,0.2602503F,-0.3717861F,0.0000000F));
        root.addOrReplaceChild("tooth3", CubeListBuilder.create().texOffs(116,34)
            .addBox(-1.0000000F,-2.0000000F,-14.0000000F,2,2,7),
            PartPose.offsetAndRotation(0.0000000F,-13.0000000F,-15.0000000F,0.2602503F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("tooth4", CubeListBuilder.create().texOffs(90,111)
            .addBox(-5.5000000F,1.5000000F,-23.5000000F,3,2,5),
            PartPose.offsetAndRotation(0.0000000F,0.0000000F,-6.0000000F,-0.2230717F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("tooth5", CubeListBuilder.create().texOffs(90,111)
            .addBox(2.5000000F,1.5000000F,-23.5000000F,3,2,5),
            PartPose.offsetAndRotation(0.0000000F,0.0000000F,-6.0000000F,-0.2230717F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("lowerjawbase", CubeListBuilder.create().texOffs(90,91)
            .addBox(-5.0000000F,-1.0000000F,-15.5000000F,10,2,16),
            PartPose.offsetAndRotation(0.0000000F,0.0000000F,-6.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("lowerjawbasepart1", CubeListBuilder.create().texOffs(0,69)
            .addBox(-5.0000000F,-3.0000000F,-15.5000000F,1,2,16),
            PartPose.offsetAndRotation(0.0000000F,0.0000000F,-6.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("lowerjawbasepart2", CubeListBuilder.create().texOffs(0,69)
            .addBox(4.0000000F,-3.0000000F,-15.5000000F,1,2,16),
            PartPose.offsetAndRotation(0.0000000F,0.0000000F,-6.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("lowerjawbasepart3", CubeListBuilder.create().texOffs(0,88)
            .addBox(-4.0000000F,-2.0000000F,-15.5000000F,1,1,16),
            PartPose.offsetAndRotation(0.0000000F,0.0000000F,-6.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("lowerjawbasepart4", CubeListBuilder.create().texOffs(0,88)
            .addBox(3.0000000F,-2.0000000F,-15.5000000F,1,1,16),
            PartPose.offsetAndRotation(0.0000000F,0.0000000F,-6.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("lowerjawbasepart5", CubeListBuilder.create().texOffs(35,134)
            .addBox(5.0000000F,-5.0000000F,-16.5000000F,2,4,20),
            PartPose.offsetAndRotation(0.0000000F,0.0000000F,-6.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("lowerjawbasepart6", CubeListBuilder.create().texOffs(35,109)
            .addBox(-7.0000000F,-5.0000000F,-16.5000000F,2,4,20),
            PartPose.offsetAndRotation(0.0000000F,0.0000000F,-6.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("lowerjawbasepart7", CubeListBuilder.create().texOffs(73,101)
            .addBox(-6.0000000F,-3.0000000F,-19.5000000F,4,3,4),
            PartPose.offsetAndRotation(0.0000000F,0.0000000F,-6.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("lowerjawbasepart8", CubeListBuilder.create().texOffs(73,101)
            .addBox(2.0000000F,-3.0000000F,-19.5000000F,4,3,4),
            PartPose.offsetAndRotation(0.0000000F,0.0000000F,-6.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("lowerjawbasepart9", CubeListBuilder.create().texOffs(95,72)
            .addBox(-2.0000000F,-2.0000000F,-18.5000000F,4,2,3),
            PartPose.offsetAndRotation(0.0000000F,0.0000000F,-6.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("lowerjawbasepart10", CubeListBuilder.create().texOffs(0,106)
            .addBox(-8.0000000F,-3.0000000F,-12.5000000F,1,2,16),
            PartPose.offsetAndRotation(0.0000000F,0.0000000F,-6.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("lowerjawbasepart11", CubeListBuilder.create().texOffs(0,106)
            .addBox(7.0000000F,-3.0000000F,-12.5000000F,1,2,16),
            PartPose.offsetAndRotation(0.0000000F,0.0000000F,-6.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("arm1start", CubeListBuilder.create().texOffs(0,50)
            .addBox(-0.5000000F,-1.0000000F,-1.0000000F,3,2,2),
            PartPose.offsetAndRotation(5.0000000F,-11.0000000F,-14.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("arm1", CubeListBuilder.create().texOffs(9,125)
            .addBox(-0.5000000F,-1.0000000F,-1.0000000F,2,5,2),
            PartPose.offsetAndRotation(7.0000000F,-11.0000000F,-14.0000000F,-0.8922867F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("arm1part2", CubeListBuilder.create().texOffs(9,133)
            .addBox(-0.5000000F,-1.0000000F,-1.0000000F,2,5,2),
            PartPose.offsetAndRotation(7.0000000F,-9.0000000F,-16.5000000F,0.7435722F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("arm1end", CubeListBuilder.create().texOffs(9,141)
            .addBox(1.0000000F,3.0000000F,1.0000000F,1,1,2),
            PartPose.offsetAndRotation(6.0000000F,-9.0000000F,-16.5000000F,0.7435722F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("arm2start", CubeListBuilder.create().texOffs(0,50)
            .addBox(-2.5000000F,-1.0000000F,-1.0000000F,3,2,2),
            PartPose.offsetAndRotation(-5.0000000F,-11.0000000F,-14.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("arm2", CubeListBuilder.create().texOffs(0,125)
            .addBox(-1.5000000F,-1.0000000F,-1.0000000F,2,5,2),
            PartPose.offsetAndRotation(-7.0000000F,-11.0000000F,-14.0000000F,-0.8922867F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("arm2part2", CubeListBuilder.create().texOffs(0,133)
            .addBox(-1.5000000F,-1.0000000F,-1.0000000F,2,5,2),
            PartPose.offsetAndRotation(-7.0000000F,-9.0000000F,-16.5000000F,0.7435722F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("arm2end", CubeListBuilder.create().texOffs(0,141)
            .addBox(-1.0000000F,3.0000000F,1.0000000F,1,1,2),
            PartPose.offsetAndRotation(-7.0000000F,-9.0000000F,-16.5000000F,0.7435722F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("eye1", CubeListBuilder.create().texOffs(36,37)
            .addBox(-0.5000000F,-1.0000000F,-1.0000000F,1,2,2),
            PartPose.offsetAndRotation(6.5000000F,-10.0000000F,-11.0000000F,0.0000000F,0.0000000F,0.0000000F));
        root.addOrReplaceChild("eye2", CubeListBuilder.create().texOffs(36,37)
            .addBox(-0.5000000F,-1.0000000F,-1.0000000F,1,2,2),
            PartPose.offsetAndRotation(-6.5000000F,-10.0000000F,-11.0000000F,0.0000000F,0.0000000F,0.0000000F));
        return LayerDefinition.create(mesh,512,256).bakeRoot();
    }
}
