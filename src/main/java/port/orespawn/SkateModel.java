package port.orespawn;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** ModelSkate of OreSpawn 1.7.10 (texture 64x32): constructor boxes and render() animation, translated line by line. */
final class SkateModel {
    private SkateModel() {}
    static ModelPart create() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var p_body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 13).addBox(-3.0F, 0.0F, -3.0F, 6F, 1F, 6F), PartPose.offsetAndRotation(0.0F, 22.0F, 0.0F, 0.0F, 0.7853982F, 0.0F));
        var p_tail1 = root.addOrReplaceChild("tail1", CubeListBuilder.create().texOffs(0, 0).addBox(-0.5F, 0.0F, 0.0F, 1F, 1F, 11F), PartPose.offsetAndRotation(0.0F, 22.0F, 3.0F, 0.0F, 0.0F, 0.0F));
        var p_Shape1 = root.addOrReplaceChild("Shape1", CubeListBuilder.create().texOffs(0, 21).addBox(-0.5F, 0.0F, 0.0F, 1F, 1F, 4F), PartPose.offsetAndRotation(0.0F, 22.0F, 5.0F, 0.7853982F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 64, 32).bakeRoot();
    }

    static final class Pose extends CreaturePose {
        private final ModelPart body, tail1, Shape1;
        Pose(ModelPart root, float wingspeed, float scale) {
            super(root, wingspeed, scale);
            body = root.getChild("body");
            tail1 = root.getChild("tail1");
            Shape1 = root.getChild("Shape1");
        }
        @Override void animate(CreatureFrame state, float f, float f1, float f2, float f3, float f4) {
            float f5 = 0.0625F;
            float newangle = 0.0f;
            newangle = (double)f1 > 0.1 ? cos((float)(f2 * 1.2f)) * (float)Math.PI * 0.15f * f1 : cos((float)(f2 * 0.4f)) * (float)Math.PI * 0.05f;
            Shape1.xRot = 0.785f + newangle;
        }
    }
}
