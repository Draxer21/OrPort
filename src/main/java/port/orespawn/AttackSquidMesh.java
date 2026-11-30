package port.orespawn;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;

final class AttackSquidMesh {
    static ModelPart create() {
        var mesh = new MeshDefinition();
        var model = mesh.getRoot().addOrReplaceChild("model", CubeListBuilder.create(), PartPose.ZERO);
        model.addOrReplaceChild("tent1", CubeListBuilder.create().texOffs(0, 18).addBox(-1.0F, 0.0F, -1.0F, 2, 9, 2),
            PartPose.offsetAndRotation(5.0F, 15.0F, -1.0F, -0.9250245F, -1.745329F, 0.0F));
        model.addOrReplaceChild("tent2", CubeListBuilder.create().texOffs(0, 18).addBox(-8.0F, -1.0F, -1.0F, 8, 2, 2),
            PartPose.offsetAndRotation(-2.0F, 15.0F, -3.0F, -0.1745329F, -0.6632251F, -0.2443461F));
        model.addOrReplaceChild("tent3", CubeListBuilder.create().texOffs(0, 18).addBox(-1.0F, 0.0F, -1.0F, 2, 10, 2),
            PartPose.offsetAndRotation(1.0F, 15.0F, -4.0F, -1.134464F, 0.3316126F, 0.0F));
        model.addOrReplaceChild("tent4", CubeListBuilder.create().texOffs(0, 18).addBox(-1.0F, 0.0F, -1.0F, 2, 10, 2),
            PartPose.offsetAndRotation(-3.0F, 15.0F, -1.0F, 0.5585054F, -1.692969F, 0.0F));
        model.addOrReplaceChild("tent5", CubeListBuilder.create().texOffs(0, 18).addBox(-1.0F, 0.0F, -1.0F, 2, 10, 2),
            PartPose.offsetAndRotation(1.0F, 15.0F, 3.0F, 0.5410521F, 0.2268928F, 0.0F));
        model.addOrReplaceChild("tent6", CubeListBuilder.create().texOffs(0, 18).addBox(-1.0F, -1.0F, 0.0F, 2, 2, 8),
            PartPose.offsetAndRotation(-2.0F, 15.0F, 2.0F, -0.418879F, -0.6806784F, 0.0F));
        model.addOrReplaceChild("tent7", CubeListBuilder.create().texOffs(0, 18).addBox(0.0F, -1.0F, -1.0F, 8, 2, 2),
            PartPose.offsetAndRotation(3.0F, 15.0F, 1.0F, -0.1919862F, -0.6632251F, 0.418879F));
        model.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -10.0F, -4.0F, 8, 10, 8),
            PartPose.offsetAndRotation(1.0F, 16.0F, -1.0F, -0.1919862F, -0.6806784F, 0.0F));
        model.addOrReplaceChild("tent8", CubeListBuilder.create().texOffs(0, 18).addBox(-1.0F, -1.0F, -8.0F, 2, 2, 8),
            PartPose.offsetAndRotation(3.0F, 15.0F, -4.0F, 0.1919862F, -0.6806784F, 0.0F));
        return LayerDefinition.create(mesh, 64, 32).bakeRoot();
    }
}
