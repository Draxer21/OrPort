package port.orespawn;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** ModelGhost of OreSpawn 1.7.10 (texture 64x64): constructor boxes and render() animation, translated line by line. */
final class GhostModel {
    private GhostModel() {}
    static ModelPart create() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var p_HeadAndBody = root.addOrReplaceChild("HeadAndBody", CubeListBuilder.create().texOffs(0, 0).addBox(-3.0F, 0.0F, -3.0F, 6F, 21F, 6F), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var p_LArm = root.addOrReplaceChild("LArm", CubeListBuilder.create().texOffs(34, 0).addBox(-1.0F, -1.0F, -1.0F, 2F, 11F, 2F), PartPose.offsetAndRotation(3.0F, 6.0F, 0.0F, 0.0F, 0.0F, -0.3316126F));
        var p_RArm = root.addOrReplaceChild("RArm", CubeListBuilder.create().texOffs(25, 0).addBox(-1.0F, -1.0F, -1.0F, 2F, 11F, 2F), PartPose.offsetAndRotation(-3.0F, 6.0F, 0.0F, 0.0F, 0.0F, 0.3316126F));
        return LayerDefinition.create(mesh, 64, 64).bakeRoot();
    }

    static final class Pose extends CreaturePose {
        private final ModelPart HeadAndBody, LArm, RArm;
        Pose(ModelPart root, float wingspeed, float scale) {
            super(root, wingspeed, scale, true);
            HeadAndBody = root.getChild("HeadAndBody");
            LArm = root.getChild("LArm");
            RArm = root.getChild("RArm");
        }
        @Override void animate(CreatureFrame state, float f, float f1, float f2, float f3, float f4) {
            float f5 = 0.0625F;
            LArm.zRot = -0.33f + cos((float)(f2 * 0.3f)) * (float)Math.PI * 0.05f;
            RArm.zRot = 0.33f + cos((float)(f2 * 0.32f)) * (float)Math.PI * 0.05f;
            LArm.xRot = -0.33f + cos((float)(f2 * 0.34f)) * (float)Math.PI * 0.05f;
            RArm.xRot = 0.33f + cos((float)(f2 * 0.36f)) * (float)Math.PI * 0.05f;
        }
    }
}
