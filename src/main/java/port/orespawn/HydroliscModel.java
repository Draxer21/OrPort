package port.orespawn;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** ModelHydrolisc of OreSpawn 1.7.10 (texture 64x128): constructor boxes and render() animation, translated line by line. */
final class HydroliscModel {
    private HydroliscModel() {}
    static ModelPart create() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var p_tail2 = root.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(29, 3).addBox(-1.0F, 0.0F, -0.8F, 2F, 8F, 2F), PartPose.offsetAndRotation(1.0F, 20.0F, 13.53333F, 1.392442F, 0.0F, 0.0F));
        var p_tail3 = root.addOrReplaceChild("tail3", CubeListBuilder.create().texOffs(39, 0).addBox(-1.0F, -1.0F, -2.0F, 2F, 8F, 2F), PartPose.offsetAndRotation(1.0F, 20.0F, 21.0F, 1.72705F, 0.0F, 0.0F));
        var p_body2 = root.addOrReplaceChild("body2", CubeListBuilder.create().texOffs(0, 99).addBox(-2.0F, 14.0F, 0.0F, 6F, 4F, 10F), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.0523599F, 0.0F, 0.0F));
        var p_lb2 = root.addOrReplaceChild("lb2", CubeListBuilder.create().texOffs(45, 13).addBox(0.0F, 0.0F, 3.0F, 3F, 2F, 5F), PartPose.offsetAndRotation(5.0F, 15.0F, 0.0F, -0.4886922F, 0.0F, 0.0F));
        var p_lb1 = root.addOrReplaceChild("lb1", CubeListBuilder.create().texOffs(46, 22).addBox(-1.0F, 0.0F, 0.0F, 4F, 3F, 3F), PartPose.offsetAndRotation(5.0F, 15.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var p_spine3 = root.addOrReplaceChild("spine3", CubeListBuilder.create().texOffs(11, 31).addBox(-1.0F, -5.0F, 0.0F, 2F, 6F, 2F), PartPose.offsetAndRotation(1.0F, 14.0F, 6.0F, -1.117011F, 0.0F, 0.0F));
        var p_spine4 = root.addOrReplaceChild("spine4", CubeListBuilder.create().texOffs(0, 30).addBox(-1.0F, -10.5F, -1.0F, 2F, 6F, 2F), PartPose.offsetAndRotation(1.0F, 14.0F, 6.0F, -1.343904F, 0.0F, 0.0F));
        var p_rb1 = root.addOrReplaceChild("rb1", CubeListBuilder.create().texOffs(46, 22).addBox(-4.0F, 0.0F, 0.0F, 4F, 3F, 3F), PartPose.offsetAndRotation(-2.0F, 15.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var p_rb2 = root.addOrReplaceChild("rb2", CubeListBuilder.create().texOffs(45, 13).addBox(-4.0F, 0.0F, 2.0F, 3F, 2F, 5F), PartPose.offsetAndRotation(-2.0F, 15.0F, 0.0F, -0.4886922F, 0.0F, 0.0F));
        var p_spine1 = root.addOrReplaceChild("spine1", CubeListBuilder.create().texOffs(33, 19).addBox(-1.0F, -5.0F, 0.0F, 2F, 6F, 2F), PartPose.offsetAndRotation(1.0F, 14.0F, 0.0F, -0.8552113F, 0.0F, 0.0F));
        var p_spine2 = root.addOrReplaceChild("spine2", CubeListBuilder.create().texOffs(21, 19).addBox(-1.0F, -10.5F, -1.5F, 2F, 6F, 2F), PartPose.offsetAndRotation(1.0F, 14.0F, 0.0F, -1.169371F, 0.0F, 0.0F));
        var p_lb3 = root.addOrReplaceChild("lb3", CubeListBuilder.create().texOffs(0, 58).addBox(0.0F, -8.0F, -2.0F, 3F, 2F, 6F), PartPose.offsetAndRotation(5.0F, 15.0F, 0.0F, -2.347623F, 0.0F, 0.0F));
        var p_rb3 = root.addOrReplaceChild("rb3", CubeListBuilder.create().texOffs(0, 58).addBox(-4.0F, -8.0F, -2.0F, 3F, 2F, 6F), PartPose.offsetAndRotation(-2.0F, 15.0F, 0.0F, -2.347623F, 0.0F, 0.0F));
        var p_body1 = root.addOrReplaceChild("body1", CubeListBuilder.create().texOffs(0, 79).addBox(-2.0F, 16.0F, -7.0F, 4F, 2F, 5F), PartPose.offsetAndRotation(1.0F, -1.0F, 2.0F, 0.0F, 0.0F, 0.0F));
        var p_body0 = root.addOrReplaceChild("body0", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, 14.0F, -13.0F, 4F, 3F, 10F), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0523599F, 0.0F, 0.0F));
        var p_lf1 = root.addOrReplaceChild("lf1", CubeListBuilder.create().texOffs(45, 32).addBox(-1.0F, 0.0F, -2.0F, 4F, 3F, 3F), PartPose.offsetAndRotation(4.0F, 14.0F, -7.0F, 0.0F, 0.0F, 0.0F));
        var p_rf1 = root.addOrReplaceChild("rf1", CubeListBuilder.create().texOffs(45, 32).addBox(-3.0F, 0.0F, -2.0F, 4F, 3F, 3F), PartPose.offsetAndRotation(-2.0F, 14.0F, -7.0F, 0.0F, 0.0F, 0.0F));
        var p_rb6 = root.addOrReplaceChild("rb6", CubeListBuilder.create().texOffs(30, 39).addBox(-3.5F, 7.0F, 2.0F, 2F, 3F, 1F), PartPose.offsetAndRotation(-2.0F, 15.0F, 0.0F, 0.1745329F, 0.0F, 0.0F));
        var p_rb4 = root.addOrReplaceChild("rb4", CubeListBuilder.create().texOffs(20, 39).addBox(-2.0F, 3.0F, 6.0F, 1F, 4F, 1F), PartPose.offsetAndRotation(-2.0F, 15.0F, 0.0F, -0.6283185F, 0.0F, 0.0F));
        var p_rb5 = root.addOrReplaceChild("rb5", CubeListBuilder.create().texOffs(20, 39).addBox(-4.0F, 3.0F, 6.0F, 1F, 4F, 1F), PartPose.offsetAndRotation(-2.0F, 15.0F, 0.0F, -0.6283185F, 0.0F, 0.0F));
        var p_lb6 = root.addOrReplaceChild("lb6", CubeListBuilder.create().texOffs(30, 39).addBox(0.5F, 7.0F, 2.0F, 2F, 3F, 1F), PartPose.offsetAndRotation(5.0F, 15.0F, 0.0F, 0.1745329F, 0.0F, 0.0F));
        var p_lb5 = root.addOrReplaceChild("lb5", CubeListBuilder.create().texOffs(20, 39).addBox(2.0F, 3.0F, 6.0F, 1F, 4F, 1F), PartPose.offsetAndRotation(5.0F, 15.0F, 0.0F, -0.6283185F, 0.0F, 0.0F));
        var p_lb4 = root.addOrReplaceChild("lb4", CubeListBuilder.create().texOffs(20, 39).addBox(0.0F, 3.0F, 6.0F, 1F, 4F, 1F), PartPose.offsetAndRotation(5.0F, 15.0F, 0.0F, -0.6283185F, 0.0F, 0.0F));
        var p_head3 = root.addOrReplaceChild("head3", CubeListBuilder.create().texOffs(38, 50).addBox(0.0F, 0.0F, 0.0F, 4F, 2F, 8F), PartPose.offsetAndRotation(-1.0F, 15.0F, -13.0F, 0.5235988F, 0.0F, 0.0F));
        var p_feather3 = root.addOrReplaceChild("feather3", CubeListBuilder.create().texOffs(25, 117).addBox(0.0F, 0.0F, 1.0F, 1F, 2F, 9F), PartPose.offsetAndRotation(1.0F, 12.0F, -8.0F, 0.3490659F, 0.2617994F, 0.0F));
        var p_feather1 = root.addOrReplaceChild("feather1", CubeListBuilder.create().texOffs(34, 100).addBox(0.0F, 0.0F, 1.0F, 1F, 2F, 9F), PartPose.offsetAndRotation(0.0F, 12.0F, -8.0F, 0.3490659F, -0.2617994F, 0.0F));
        var p_feather2 = root.addOrReplaceChild("feather2", CubeListBuilder.create().texOffs(0, 116).addBox(0.0F, 0.0F, 0.0F, 1F, 2F, 10F), PartPose.offsetAndRotation(0.5F, 11.0F, -6.0F, 0.3490659F, 0.0F, 0.0F));
        var p_head1 = root.addOrReplaceChild("head1", CubeListBuilder.create().texOffs(38, 41).addBox(0.0F, 0.0F, 0.0F, 4F, 3F, 4F), PartPose.offsetAndRotation(-1.0F, 15.0F, -15.0F, 0.1396263F, 0.0F, 0.0F));
        var p_rf2 = root.addOrReplaceChild("rf2", CubeListBuilder.create().texOffs(19, 58).addBox(-3.0F, 0.0F, 0.0F, 3F, 3F, 6F), PartPose.offsetAndRotation(-2.0F, 14.0F, -7.0F, -0.4886922F, 0.0F, 0.0F));
        var p_rf3 = root.addOrReplaceChild("rf3", CubeListBuilder.create().texOffs(19, 47).addBox(-3.0F, -7.0F, 0.0F, 3F, 3F, 6F), PartPose.offsetAndRotation(-2.0F, 14.0F, -7.0F, -2.347623F, 0.0F, 0.0F));
        var p_rf4 = root.addOrReplaceChild("rf4", CubeListBuilder.create().texOffs(20, 39).addBox(0.0F, 6.0F, 4.0F, 1F, 4F, 1F), PartPose.offsetAndRotation(-3.0F, 14.0F, -7.0F, -0.6283185F, 0.0F, 0.0F));
        var p_rf5 = root.addOrReplaceChild("rf5", CubeListBuilder.create().texOffs(20, 39).addBox(-2.0F, 6.0F, 4.0F, 1F, 4F, 1F), PartPose.offsetAndRotation(-3.0F, 14.0F, -7.0F, -0.6283185F, 0.0F, 0.0F));
        var p_rf6 = root.addOrReplaceChild("rf6", CubeListBuilder.create().texOffs(30, 39).addBox(-2.5F, 6.0F, 0.0F, 2F, 5F, 1F), PartPose.offsetAndRotation(-2.0F, 14.0F, -7.0F, 0.1745329F, 0.0F, 0.0F));
        var p_lf2 = root.addOrReplaceChild("lf2", CubeListBuilder.create().texOffs(19, 58).addBox(0.0F, 0.0F, 0.0F, 3F, 3F, 6F), PartPose.offsetAndRotation(4.0F, 14.0F, -7.0F, -0.4886922F, 0.0F, 0.0F));
        var p_lf3 = root.addOrReplaceChild("lf3", CubeListBuilder.create().texOffs(19, 47).addBox(0.0F, -7.0F, 0.0F, 3F, 3F, 6F), PartPose.offsetAndRotation(4.0F, 14.0F, -7.0F, -2.347623F, 0.0F, 0.0F));
        var p_lf4 = root.addOrReplaceChild("lf4", CubeListBuilder.create().texOffs(20, 39).addBox(0.0F, 6.0F, 4.0F, 1F, 4F, 1F), PartPose.offsetAndRotation(4.0F, 14.0F, -7.0F, -0.6283185F, 0.0F, 0.0F));
        var p_lf5 = root.addOrReplaceChild("lf5", CubeListBuilder.create().texOffs(20, 39).addBox(2.0F, 6.0F, 4.0F, 1F, 4F, 1F), PartPose.offsetAndRotation(4.0F, 14.0F, -7.0F, -0.6283185F, 0.0F, 0.0F));
        var p_lf6 = root.addOrReplaceChild("lf6", CubeListBuilder.create().texOffs(30, 39).addBox(0.5F, 6.0F, -2.0F, 2F, 5F, 1F), PartPose.offsetAndRotation(4.0F, 14.0F, -5.0F, 0.1745329F, 0.0F, 0.0F));
        var p_head2 = root.addOrReplaceChild("head2", CubeListBuilder.create().texOffs(19, 80).addBox(-1.0F, 16.0F, -16.0F, 4F, 1F, 5F), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1047198F, 0.0F, 0.0F));
        var p_tail1 = root.addOrReplaceChild("tail1", CubeListBuilder.create().texOffs(9, 18).addBox(-1.0F, -1.0F, -3.0F, 2F, 8F, 2F), PartPose.offsetAndRotation(1.0F, 15.0F, 9.0F, 1.095163F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 64, 128).bakeRoot();
    }

    static final class Pose extends CreaturePose {
        private final ModelPart tail2, tail3, body2, lb2, lb1, spine3, spine4, rb1, rb2, spine1, spine2, lb3, rb3, body1, body0, lf1, rf1, rb6, rb4, rb5, lb6, lb5, lb4, head3, feather3, feather1, feather2, head1, rf2, rf3, rf4, rf5, rf6, lf2, lf3, lf4, lf5, lf6, head2, tail1;
        Pose(ModelPart root, float wingspeed, float scale) {
            super(root, wingspeed, scale);
            tail2 = root.getChild("tail2");
            tail3 = root.getChild("tail3");
            body2 = root.getChild("body2");
            lb2 = root.getChild("lb2");
            lb1 = root.getChild("lb1");
            spine3 = root.getChild("spine3");
            spine4 = root.getChild("spine4");
            rb1 = root.getChild("rb1");
            rb2 = root.getChild("rb2");
            spine1 = root.getChild("spine1");
            spine2 = root.getChild("spine2");
            lb3 = root.getChild("lb3");
            rb3 = root.getChild("rb3");
            body1 = root.getChild("body1");
            body0 = root.getChild("body0");
            lf1 = root.getChild("lf1");
            rf1 = root.getChild("rf1");
            rb6 = root.getChild("rb6");
            rb4 = root.getChild("rb4");
            rb5 = root.getChild("rb5");
            lb6 = root.getChild("lb6");
            lb5 = root.getChild("lb5");
            lb4 = root.getChild("lb4");
            head3 = root.getChild("head3");
            feather3 = root.getChild("feather3");
            feather1 = root.getChild("feather1");
            feather2 = root.getChild("feather2");
            head1 = root.getChild("head1");
            rf2 = root.getChild("rf2");
            rf3 = root.getChild("rf3");
            rf4 = root.getChild("rf4");
            rf5 = root.getChild("rf5");
            rf6 = root.getChild("rf6");
            lf2 = root.getChild("lf2");
            lf3 = root.getChild("lf3");
            lf4 = root.getChild("lf4");
            lf5 = root.getChild("lf5");
            lf6 = root.getChild("lf6");
            head2 = root.getChild("head2");
            tail1 = root.getChild("tail1");
        }
        @Override void animate(CreatureFrame state, float f, float f1, float f2, float f3, float f4) {
            float f5 = 0.0625F;
            float hf = 0.0f;
            float newangle = 0.0f;
            newangle = (double)f1 > 0.1 ? cos((float)(f2 * 1.3f * wingspeed)) * (float)Math.PI * 0.25f * f1 : 0.0f;
            lf1.xRot = newangle;
            lf2.xRot = newangle - 0.488f;
            lf3.xRot = newangle - 2.347f;
            lf4.xRot = newangle - 0.628f;
            lf5.xRot = newangle - 0.628f;
            lf6.xRot = newangle + 0.174f;
            rf1.xRot = -newangle;
            rf2.xRot = -newangle - 0.488f;
            rf3.xRot = -newangle - 2.347f;
            rf4.xRot = -newangle - 0.628f;
            rf5.xRot = -newangle - 0.628f;
            rf6.xRot = -newangle + 0.174f;
            lb1.xRot = -newangle;
            lb2.xRot = -newangle - 0.488f;
            lb3.xRot = -newangle - 2.347f;
            lb4.xRot = -newangle - 0.628f;
            lb5.xRot = -newangle - 0.628f;
            lb6.xRot = -newangle + 0.174f;
            rb1.xRot = newangle;
            rb2.xRot = newangle - 0.488f;
            rb3.xRot = newangle - 2.347f;
            rb4.xRot = newangle - 0.628f;
            rb5.xRot = newangle - 0.628f;
            rb6.xRot = newangle + 0.174f;
            newangle = cos((float)(f2 * 1.0f * wingspeed)) * (float)Math.PI * 0.15f;
            if (state.sitting) {
                newangle = 0.0f;
            }
            tail1.yRot = newangle * 0.25f;
            tail2.z = tail1.z + (float)Math.cos(tail1.yRot) * 5.0f;
            tail2.x = tail1.x + (float)Math.sin(tail1.yRot) * 5.0f;
            tail2.yRot = newangle * 0.5f;
            tail3.z = tail2.z + (float)Math.cos(tail2.yRot) * 8.0f;
            tail3.x = tail2.x + (float)Math.sin(tail2.yRot) * 8.0f;
            tail3.yRot = newangle * 0.75f;
            hf = state.healthFraction;
            feather2.yRot = newangle = cos((float)(f2 * 1.25f * wingspeed * hf)) * (float)Math.PI * 0.2f * hf;
            newangle = cos((float)(f2 * 0.75f * wingspeed * hf)) * (float)Math.PI * 0.2f * hf;
            feather1.yRot = newangle - 0.9f;
            feather3.yRot = -newangle + 0.9f;
        }
    }
}
