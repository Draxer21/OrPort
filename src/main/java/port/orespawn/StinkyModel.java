package port.orespawn;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** ModelStinky of OreSpawn 1.7.10 (texture 128x64): constructor boxes and render() animation, translated line by line. */
final class StinkyModel {
    private StinkyModel() {}
    static ModelPart create() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var p_body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 12).addBox(-4.5F, -3.0F, -5.0F, 8F, 8F, 10F), PartPose.offsetAndRotation(0.5F, 15.0F, 1.0F, 0.0F, 0.0F, 0.0F));
        var p_neck1 = root.addOrReplaceChild("neck1", CubeListBuilder.create().texOffs(0, 31).addBox(-2.0F, -3.0F, -2.0F, 4F, 5F, 5F), PartPose.offsetAndRotation(0.0F, 16.0F, -5.0F, 0.715585F, 0.0F, 0.0F));
        var p_neck = root.addOrReplaceChild("neck", CubeListBuilder.create().texOffs(0, 42).addBox(-2.0F, -8.0F, -3.0F, 4F, 8F, 4F), PartPose.offsetAndRotation(0.0F, 15.0F, -5.5F, 0.0F, 0.0F, 0.0F));
        var p_neckbase = root.addOrReplaceChild("neckbase", CubeListBuilder.create().texOffs(0, 55).addBox(-3.0F, -4.0F, 0.0F, 6F, 6F, 3F), PartPose.offsetAndRotation(0.0F, 17.0F, 5.0F, 0.0F, 0.0F, 0.0F));
        var p_head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-2.5F, -10.0F, -3.5F, 5F, 5F, 5F), PartPose.offsetAndRotation(0.0F, 15.0F, -5.5F, 0.0F, 0.0F, 0.0F));
        var p_Rleg1 = root.addOrReplaceChild("Rleg1", CubeListBuilder.create().texOffs(19, 53).addBox(-1.5F, 0.0F, -1.0F, 3F, 8F, 3F), PartPose.offsetAndRotation(2.0F, 16.0F, 5.5F, 0.0F, 0.0F, 0.0F));
        var p_Lleg1 = root.addOrReplaceChild("Lleg1", CubeListBuilder.create().texOffs(19, 53).addBox(-1.5F, 0.0F, -0.5F, 3F, 8F, 3F), PartPose.offsetAndRotation(-2.0F, 16.0F, 5.0F, 0.0F, 0.0F, 0.0F));
        var p_Lhorn1 = root.addOrReplaceChild("Lhorn1", CubeListBuilder.create().texOffs(19, 47).addBox(-3.0F, -10.5F, -1.0F, 2F, 2F, 3F), PartPose.offsetAndRotation(0.0F, 15.0F, -5.5F, 0.0F, 0.0F, 0.0F));
        var p_Rhorn1 = root.addOrReplaceChild("Rhorn1", CubeListBuilder.create().texOffs(19, 47).addBox(1.0F, -10.5F, -1.0F, 2F, 2F, 3F), PartPose.offsetAndRotation(0.0F, 15.0F, -5.5F, 0.0F, 0.0F, 0.0F));
        var p_snout = root.addOrReplaceChild("snout", CubeListBuilder.create().texOffs(32, 57).addBox(-1.5F, -8.0F, -6.5F, 3F, 3F, 4F), PartPose.offsetAndRotation(0.0F, 15.0F, -5.5F, 0.0F, 0.0F, 0.0F));
        var p_Lhorn2 = root.addOrReplaceChild("Lhorn2", CubeListBuilder.create().texOffs(19, 42).addBox(-2.5F, -10.0F, 1.0F, 1F, 1F, 3F), PartPose.offsetAndRotation(0.0F, 15.0F, -5.5F, 0.0F, 0.0F, 0.0F));
        var p_Rhorn2 = root.addOrReplaceChild("Rhorn2", CubeListBuilder.create().texOffs(19, 42).addBox(1.5F, -10.0F, 1.0F, 1F, 1F, 3F), PartPose.offsetAndRotation(0.0F, 15.0F, -5.5F, 0.0F, 0.0F, 0.0F));
        var p_tail1 = root.addOrReplaceChild("tail1", CubeListBuilder.create().texOffs(47, 55).addBox(-3.0F, -3.0F, -3.0F, 6F, 6F, 3F), PartPose.offsetAndRotation(0.0F, 16.5F, -2.0F, 0.0F, 0.0F, 0.0F));
        var p_Rleg2 = root.addOrReplaceChild("Rleg2", CubeListBuilder.create().texOffs(19, 53).addBox(-1.5F, 0.0F, -1.5F, 3F, 8F, 3F), PartPose.offsetAndRotation(2.0F, 16.0F, -3.0F, 0.0F, 0.0F, 0.0F));
        var p_Lleg2 = root.addOrReplaceChild("Lleg2", CubeListBuilder.create().texOffs(19, 53).addBox(-1.5F, 0.0F, -1.5F, 3F, 8F, 3F), PartPose.offsetAndRotation(-2.0F, 16.0F, -3.0F, 0.0F, 0.0F, 0.0F));
        var p_tail2 = root.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(19, 31).addBox(-2.5F, -2.5F, 0.0F, 5F, 5F, 5F), PartPose.offsetAndRotation(0.0F, 16.0F, 7.0F, -0.3839724F, 0.0F, 0.0F));
        var p_tail3 = root.addOrReplaceChild("tail3", CubeListBuilder.create().texOffs(32, 46).addBox(-2.0F, -2.0F, 0.0F, 4F, 4F, 4F), PartPose.offsetAndRotation(0.0F, 17.2F, 11.0F, -0.2094395F, 0.0F, 0.0F));
        var p_tail4 = root.addOrReplaceChild("tail4", CubeListBuilder.create().texOffs(37, 13).addBox(-1.5F, -1.5F, 0.0F, 3F, 3F, 5F), PartPose.offsetAndRotation(0.0F, 17.5F, 14.0F, -0.0698132F, 0.0F, 0.0F));
        var p_Lwing = root.addOrReplaceChild("Lwing", CubeListBuilder.create().texOffs(59, 0).addBox(-18.0F, 0.0F, -5.0F, 18F, 0F, 10F), PartPose.offsetAndRotation(-2.0F, 12.6F, 0.0F, 0.0F, 0.0F, 0.4014257F));
        var p_Rwing = root.addOrReplaceChild("Rwing", CubeListBuilder.create().texOffs(59, 11).addBox(0.0F, 0.0F, -5.0F, 18F, 0F, 10F), PartPose.offsetAndRotation(2.0F, 12.6F, 0.0F, 0.0F, 0.0F, -0.4014257F));
        return LayerDefinition.create(mesh, 128, 64).bakeRoot();
    }

    static final class Pose extends CreaturePose {
        private final ModelPart body, neck1, neck, neckbase, head, Rleg1, Lleg1, Lhorn1, Rhorn1, snout, Lhorn2, Rhorn2, tail1, Rleg2, Lleg2, tail2, tail3, tail4, Lwing, Rwing;
        Pose(ModelPart root, float wingspeed, float scale) {
            super(root, wingspeed, scale);
            body = root.getChild("body");
            neck1 = root.getChild("neck1");
            neck = root.getChild("neck");
            neckbase = root.getChild("neckbase");
            head = root.getChild("head");
            Rleg1 = root.getChild("Rleg1");
            Lleg1 = root.getChild("Lleg1");
            Lhorn1 = root.getChild("Lhorn1");
            Rhorn1 = root.getChild("Rhorn1");
            snout = root.getChild("snout");
            Lhorn2 = root.getChild("Lhorn2");
            Rhorn2 = root.getChild("Rhorn2");
            tail1 = root.getChild("tail1");
            Rleg2 = root.getChild("Rleg2");
            Lleg2 = root.getChild("Lleg2");
            tail2 = root.getChild("tail2");
            tail3 = root.getChild("tail3");
            tail4 = root.getChild("tail4");
            Lwing = root.getChild("Lwing");
            Rwing = root.getChild("Rwing");
        }
        @Override void animate(CreatureFrame state, float f, float f1, float f2, float f3, float f4) {
            float f5 = 0.0625F;
            float hf = 0.0f;
            float newangle = 0.0f;
            int current_activity = state.activity;
            newangle = (double)f1 > 0.1 ? cos((float)(f2 * 2.3f * wingspeed)) * (float)Math.PI * 0.4f * f1 : 0.0f;
            Rwing.zRot = newangle - 0.4f;
            Lwing.zRot = -newangle + 0.4f;
            newangle = (double)f1 > 0.1 ? cos((float)(f2 * 2.0f * wingspeed)) * (float)Math.PI * 0.25f * f1 : 0.0f;
            if (current_activity != 2) {
                Rleg1.xRot = newangle;
                Lleg1.xRot = -newangle;
                Rleg2.xRot = -newangle;
                Lleg2.xRot = newangle;
            } else {
                Rleg2.xRot = newangle = -1.0f;
                Lleg2.xRot = newangle;
                Rleg1.xRot = newangle = 1.0f;
                Lleg1.xRot = newangle;
            }
            newangle = cos((float)(f2 * 1.0f * wingspeed)) * (float)Math.PI * 0.2f;
            if (state.sitting) {
                newangle = 0.0f;
            }
            tail2.yRot = newangle;
            tail3.z = tail2.z + (float)Math.cos(tail2.yRot) * 4.0f;
            tail3.x = tail2.x + (float)Math.sin(tail2.yRot) * 4.0f - 0.5f;
            tail3.yRot = newangle * 1.6f;
            tail4.z = tail3.z + (float)Math.cos(tail3.yRot) * 3.0f;
            tail4.x = tail3.x + (float)Math.sin(tail3.yRot) * 3.0f - 0.5f;
            tail4.yRot = newangle * 2.6f;
            head.yRot = (float)Math.toRadians(f3);
            snout.yRot = (float)Math.toRadians(f3);
            neck.yRot = (float)Math.toRadians(f3) / 2.0f;
            Rhorn1.yRot = (float)Math.toRadians(f3);
            Rhorn2.yRot = (float)Math.toRadians(f3);
            Lhorn1.yRot = (float)Math.toRadians(f3);
            Lhorn2.yRot = (float)Math.toRadians(f3);
            head.xRot = (float)Math.toRadians(f4) / 3.0f;
            snout.xRot = (float)Math.toRadians(f4) / 3.0f;
            neck.xRot = (float)Math.toRadians(f4) / 3.0f;
            Rhorn1.xRot = (float)Math.toRadians(f4) / 3.0f;
            Rhorn2.xRot = (float)Math.toRadians(f4) / 3.0f;
            Lhorn1.xRot = (float)Math.toRadians(f4) / 3.0f;
            Lhorn2.xRot = (float)Math.toRadians(f4) / 3.0f;
        }
    }
}
