package port.orespawn;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** ModelTshirt of OreSpawn 1.7.10 (texture 512x256): constructor boxes and render() animation, translated line by line. */
final class TshirtModel {
    private TshirtModel() {}
    static ModelPart create() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var p_Shape1 = root.addOrReplaceChild("Shape1", CubeListBuilder.create().texOffs(0, 0).addBox(-128.0F, -64.0F, 0.0F, 256F, 64F, 1F), PartPose.offsetAndRotation(0.0F, -128.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var p_Shape2 = root.addOrReplaceChild("Shape2", CubeListBuilder.create().texOffs(0, 64).addBox(-64.0F, 0.0F, 0.0F, 128F, 128F, 1F), PartPose.offsetAndRotation(0.0F, -128.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 512, 256).bakeRoot();
    }

    static final class Pose extends CreaturePose {
        private final ModelPart Shape1, Shape2;
        Pose(ModelPart root, float wingspeed, float scale) {
            super(root, wingspeed, scale);
            Shape1 = root.getChild("Shape1");
            Shape2 = root.getChild("Shape2");
        }
        @Override void animate(CreatureFrame state, float f, float f1, float f2, float f3, float f4) {
            float f5 = 0.0625F;
            float newangle = 0.0f;
            Shape1.yRot = newangle = cos((float)(f2 * 0.05f * wingspeed)) * (float)Math.PI;
            Shape2.yRot = newangle;
        }
    }
}
