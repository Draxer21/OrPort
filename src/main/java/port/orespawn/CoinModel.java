package port.orespawn;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** ModelCoin of OreSpawn 1.7.10 (texture 512x512): constructor boxes and render() animation, translated line by line. */
final class CoinModel {
    private CoinModel() {}
    static ModelPart create() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var p_Shape1 = root.addOrReplaceChild("Shape1", CubeListBuilder.create().texOffs(0, 0).addBox(-128.0F, -128.0F, 0.0F, 256F, 256F, 1F), PartPose.offsetAndRotation(0.0F, -109.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 512, 512).bakeRoot();
    }

    static final class Pose extends CreaturePose {
        private final ModelPart Shape1;
        Pose(ModelPart root, float wingspeed, float scale) {
            super(root, wingspeed, scale);
            Shape1 = root.getChild("Shape1");
        }
        @Override void animate(CreatureFrame state, float f, float f1, float f2, float f3, float f4) {
            float f5 = 0.0625F;
            float newangle = 0.0f;
            Shape1.yRot = newangle = cos((float)(f2 * 0.05f * wingspeed)) * (float)Math.PI;
        }
    }
}
