package port.orespawn;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** ModelFrog of OreSpawn 1.7.10 (texture 64x64): constructor boxes and render() animation, translated line by line. */
final class FrogModel {
    private FrogModel() {}
    static ModelPart create() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var p_body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(41, 0).addBox(-4.0F, -10.0F, 0.0F, 8F, 11F, 2F), PartPose.offsetAndRotation(0.0F, 24.0F, 2.0F, 0.7330383F, 0.0F, 0.0F));
        var p_jaw = root.addOrReplaceChild("jaw", CubeListBuilder.create().texOffs(42, 15).addBox(-4.0F, -8.0F, 0.0F, 8F, 8F, 1F), PartPose.offsetAndRotation(0.0F, 24.0F, 2.0F, 1.22173F, 0.0F, 0.0F));
        var p_lfleg = root.addOrReplaceChild("lfleg", CubeListBuilder.create().texOffs(14, 0).addBox(0.0F, 0.0F, 0.0F, 1F, 5F, 1F), PartPose.offsetAndRotation(3.0F, 20.0F, 0.0F, -0.5235988F, 0.0F, -0.4712389F));
        var p_rfleg = root.addOrReplaceChild("rfleg", CubeListBuilder.create().texOffs(20, 0).addBox(-1.0F, 0.0F, 0.0F, 1F, 5F, 1F), PartPose.offsetAndRotation(-3.0F, 20.0F, 0.0F, -0.5235988F, 0.0F, 0.4712389F));
        var p_lleg1 = root.addOrReplaceChild("lleg1", CubeListBuilder.create().texOffs(10, 8).addBox(0.0F, -9.0F, -1.0F, 1F, 9F, 2F), PartPose.offsetAndRotation(3.0F, 24.0F, 3.0F, 0.0F, 0.0F, 0.2268928F));
        var p_rleg1 = root.addOrReplaceChild("rleg1", CubeListBuilder.create().texOffs(18, 8).addBox(-1.0F, -9.0F, -1.0F, 1F, 9F, 2F), PartPose.offsetAndRotation(-3.0F, 24.0F, 3.0F, 0.0F, 0.0F, -0.2268928F));
        var p_lleg2 = root.addOrReplaceChild("lleg2", CubeListBuilder.create().texOffs(11, 20).addBox(0.0F, 0.0F, 0.0F, 1F, 10F, 1F), PartPose.offsetAndRotation(5.0F, 15.0F, 3.0F, 0.0F, 0.0F, -0.3839724F));
        var p_rleg2 = root.addOrReplaceChild("rleg2", CubeListBuilder.create().texOffs(19, 20).addBox(-1.0F, 0.0F, 0.0F, 1F, 10F, 1F), PartPose.offsetAndRotation(-5.0F, 15.0F, 3.0F, 0.0F, 0.0F, 0.3839724F));
        var p_leye = root.addOrReplaceChild("leye", CubeListBuilder.create().texOffs(0, 8).addBox(0.0F, 0.0F, 0.0F, 1F, 2F, 1F), PartPose.offsetAndRotation(2.0F, 17.0F, -2.0F, 0.7330383F, 0.0F, 0.0F));
        var p_reye = root.addOrReplaceChild("reye", CubeListBuilder.create().texOffs(0, 4).addBox(0.0F, 0.0F, 0.0F, 1F, 2F, 1F), PartPose.offsetAndRotation(-3.0F, 17.0F, -2.0F, 0.7330383F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 64, 64).bakeRoot();
    }

    static final class Pose extends CreaturePose {
        private final ModelPart body, jaw, lfleg, rfleg, lleg1, rleg1, lleg2, rleg2, leye, reye;
        Pose(ModelPart root, float wingspeed, float scale) {
            super(root, wingspeed, scale);
            body = root.getChild("body");
            jaw = root.getChild("jaw");
            lfleg = root.getChild("lfleg");
            rfleg = root.getChild("rfleg");
            lleg1 = root.getChild("lleg1");
            rleg1 = root.getChild("rleg1");
            lleg2 = root.getChild("lleg2");
            rleg2 = root.getChild("rleg2");
            leye = root.getChild("leye");
            reye = root.getChild("reye");
        }
        @Override void animate(CreatureFrame state, float f, float f1, float f2, float f3, float f4) {
            float f5 = 0.0625F;
            float newangle = 0.0f;
            newangle = (double)f1 > 0.1 ? cos((float)(f2 * wingspeed * 1.4f)) * (float)Math.PI * 0.55f * f1 : 0.0f;
            lfleg.yRot = newangle;
            rfleg.yRot = -newangle;
            lleg2.yRot = -newangle / 2.0f;
            rleg2.yRot = newangle / 2.0f;
            newangle = state.activity != 0 ? cos((float)(f2 * 0.85f * wingspeed)) * (float)Math.PI * 0.15f : 0.0f;
            jaw.xRot = newangle + 1.22f;
            if (state.motionY > (double)0.1f || state.motionY < (double)-0.1f) {
                lleg1.zRot = 2.44f;
                rleg1.zRot = -2.44f;
            } else {
                lleg1.zRot = 0.227f;
                rleg1.zRot = -0.227f;
            }
            lleg2.y = lleg1.y - (float)Math.cos(lleg1.zRot) * 9.0f;
            lleg2.x = lleg1.x + (float)Math.sin(lleg1.zRot) * 9.0f;
            rleg2.y = rleg1.y - (float)Math.cos(rleg1.zRot) * 9.0f;
            rleg2.x = rleg1.x + (float)Math.sin(rleg1.zRot) * 9.0f;
        }
    }
}
