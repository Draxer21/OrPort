package port.orespawn;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** ModelBandP of OreSpawn 1.7.10 (texture 64x128): constructor boxes and render() animation, translated line by line. */
final class BandPModel {
    private BandPModel() {}
    static ModelPart create() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var p_belly = root.addOrReplaceChild("belly", CubeListBuilder.create().texOffs(0, 61).addBox(-8.0F, -5.0F, -7.0F, 16F, 10F, 16F), PartPose.offsetAndRotation(0.0F, 12.0F, 0.0F, 0.0698132F, 0.0F, 0.0F));
        var p_chest = root.addOrReplaceChild("chest", CubeListBuilder.create().texOffs(0, 42).addBox(-5.0F, -3.0F, -5.0F, 10F, 6F, 10F), PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, 0.0F, 0.0F, 0.0F));
        var p_head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 11).addBox(-3.0F, -5.0F, -3.0F, 6F, 6F, 6F), PartPose.offsetAndRotation(0.0F, 1.0F, 3.0F, 0.0F, 0.0F, 0.0F));
        var p_lleg = root.addOrReplaceChild("lleg", CubeListBuilder.create().texOffs(25, 90).addBox(-2.0F, 0.0F, -3.0F, 6F, 8F, 6F), PartPose.offsetAndRotation(2.0F, 16.0F, 2.0F, 0.0F, 0.0F, 0.0F));
        var p_rleg = root.addOrReplaceChild("rleg", CubeListBuilder.create().texOffs(0, 90).addBox(-4.0F, 0.0F, -3.0F, 6F, 8F, 6F), PartPose.offsetAndRotation(-2.0F, 16.0F, 2.0F, 0.0F, 0.0F, 0.0F));
        var p_larm = root.addOrReplaceChild("larm", CubeListBuilder.create().texOffs(0, 25).addBox(-1.0F, -1.0F, -2.0F, 4F, 10F, 4F), PartPose.offsetAndRotation(6.0F, 4.0F, 3.0F, 0.0F, 0.0F, -0.4886922F));
        var p_rarm = root.addOrReplaceChild("rarm", CubeListBuilder.create().texOffs(18, 25).addBox(-3.0F, -1.0F, -2.0F, 4F, 10F, 4F), PartPose.offsetAndRotation(-6.0F, 4.0F, 3.0F, 0.0F, 0.0F, 0.4886922F));
        return LayerDefinition.create(mesh, 64, 128).bakeRoot();
    }

    static final class Pose extends CreaturePose {
        private final ModelPart belly, chest, head, lleg, rleg, larm, rarm;
        Pose(ModelPart root, float wingspeed, float scale) {
            super(root, wingspeed, scale);
            belly = root.getChild("belly");
            chest = root.getChild("chest");
            head = root.getChild("head");
            lleg = root.getChild("lleg");
            rleg = root.getChild("rleg");
            larm = root.getChild("larm");
            rarm = root.getChild("rarm");
        }
        @Override void animate(CreatureFrame state, float f, float f1, float f2, float f3, float f4) {
            float f5 = 0.0625F;
            float newangle = 0.0f;
            float newangle2 = 0.0f;
            float newangle3 = 0.0f;
            if ((double)f1 > 0.1) {
                newangle = cos((float)(f2 * 1.3f * wingspeed)) * (float)Math.PI * 0.25f * f1;
                newangle2 = cos((float)(f2 * 2.6f * wingspeed)) * (float)Math.PI * 0.025f * f1;
                newangle3 = newangle;
            } else {
                newangle = 0.0f;
                newangle2 = cos((float)(f2 * 0.6f * wingspeed)) * (float)Math.PI * 0.005f;
                newangle3 = cos((float)(f2 * 0.3f * wingspeed)) * (float)Math.PI * 0.02f;
            }
            lleg.xRot = newangle;
            rleg.xRot = -newangle;
            belly.xRot = 0.07f + newangle2;
            larm.xRot = -newangle3;
            rarm.xRot = newangle3;
            belly.yRot = -newangle / 2.0f;
            head.yRot = (float)Math.toRadians(f3);
            head.xRot = (float)Math.toRadians(f4);
        }
    }
}
