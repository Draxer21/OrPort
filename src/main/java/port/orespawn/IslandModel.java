package port.orespawn;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** ModelIsland of OreSpawn 1.7.10 (texture 64x32): constructor boxes and render() animation, translated line by line. */
final class IslandModel {
    private IslandModel() {}
    static ModelPart create() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var p_Shape1 = root.addOrReplaceChild("Shape1", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -4.0F, -4.0F, 8F, 8F, 8F), PartPose.offsetAndRotation(0.0F, 16.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var p_Shape2 = root.addOrReplaceChild("Shape2", CubeListBuilder.create().texOffs(32, 0).addBox(-4.0F, -4.0F, -4.0F, 8F, 8F, 8F), PartPose.offsetAndRotation(0.0F, 16.0F, 0.0F, 0.7853982F, 0.7853982F, 0.7853982F));
        var p_Shape3 = root.addOrReplaceChild("Shape3", CubeListBuilder.create().texOffs(32, 16).addBox(-4.0F, -4.0F, -4.0F, 8F, 8F, 8F), PartPose.offsetAndRotation(0.0F, 16.0F, 0.0F, 0.7853982F, 0.7853982F, 0.7853982F));
        return LayerDefinition.create(mesh, 64, 32).bakeRoot();
    }

    static final class Pose extends CreaturePose {
        private final ModelPart Shape1, Shape2, Shape3;
        Pose(ModelPart root, float wingspeed, float scale) {
            super(root, wingspeed, scale);
            Shape1 = root.getChild("Shape1");
            Shape2 = root.getChild("Shape2");
            Shape3 = root.getChild("Shape3");
        }
        @Override void animate(CreatureFrame state, float f, float f1, float f2, float f3, float f4) {
            float f5 = 0.0625F;
            float newangle = 0.0f;
            Shape1.xRot = newangle = cos((float)(f2 * 0.05f * wingspeed)) * (float)Math.PI;
            Shape1.yRot = newangle = cos((float)(f2 * 0.051f * wingspeed)) * (float)Math.PI;
            Shape1.zRot = newangle = cos((float)(f2 * 0.052f * wingspeed)) * (float)Math.PI;
            Shape2.xRot = newangle = cos((float)(f2 * 0.053f * wingspeed)) * (float)Math.PI;
            Shape2.yRot = newangle = cos((float)(f2 * 0.054f * wingspeed)) * (float)Math.PI;
            Shape2.zRot = newangle = cos((float)(f2 * 0.055f * wingspeed)) * (float)Math.PI;
            Shape3.xRot = newangle = cos((float)(f2 * 0.056f * wingspeed)) * (float)Math.PI;
            Shape3.yRot = newangle = cos((float)(f2 * 0.057f * wingspeed)) * (float)Math.PI;
            Shape3.zRot = newangle = cos((float)(f2 * 0.058f * wingspeed)) * (float)Math.PI;
        }
    }
}
