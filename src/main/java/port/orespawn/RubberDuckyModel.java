package port.orespawn;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** ModelRubberDucky of OreSpawn 1.7.10 (texture 64x64): constructor boxes and render() animation, translated line by line. */
final class RubberDuckyModel {
    private RubberDuckyModel() {}
    static ModelPart create() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var p_bottom = root.addOrReplaceChild("bottom", CubeListBuilder.create().texOffs(0, 56).addBox(-2.0F, 0.0F, -2.0F, 4F, 1F, 4F), PartPose.offsetAndRotation(0.0F, 23.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var p_body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 45).addBox(-3.0F, 0.0F, -3.0F, 6F, 2F, 8F), PartPose.offsetAndRotation(0.0F, 21.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var p_back = root.addOrReplaceChild("back", CubeListBuilder.create().texOffs(0, 33).addBox(-3.0F, 0.0F, -3.0F, 6F, 1F, 10F), PartPose.offsetAndRotation(0.0F, 20.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var p_neck = root.addOrReplaceChild("neck", CubeListBuilder.create().texOffs(17, 27).addBox(-1.0F, 0.0F, -1.0F, 2F, 1F, 2F), PartPose.offsetAndRotation(0.0F, 19.0F, -1.0F, 0.0F, 0.0F, 0.0F));
        var p_head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(13, 18).addBox(-2.0F, -4.0F, -2.0F, 4F, 4F, 4F), PartPose.offsetAndRotation(0.0F, 19.0F, -1.0F, 0.0F, 0.0F, 0.0F));
        var p_beak = root.addOrReplaceChild("beak", CubeListBuilder.create().texOffs(0, 21).addBox(-1.5F, -1.0F, -5.0F, 3F, 1F, 3F), PartPose.offsetAndRotation(0.0F, 19.0F, -1.0F, 0.0F, 0.0F, 0.0F));
        var p_Lwing = root.addOrReplaceChild("Lwing", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, -0.5F, 0.0F, 2F, 1F, 5F), PartPose.offsetAndRotation(3.0F, 21.0F, -2.0F, 0.0F, 0.0F, 0.0F));
        var p_Rwing = root.addOrReplaceChild("Rwing", CubeListBuilder.create().texOffs(17, 0).addBox(-2.0F, -0.5F, 0.0F, 2F, 1F, 5F), PartPose.offsetAndRotation(-3.0F, 21.0F, -2.0F, 0.0F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 64, 64).bakeRoot();
    }

    static final class Pose extends CreaturePose {
        private final ModelPart bottom, body, back, neck, head, beak, Lwing, Rwing;
        Pose(ModelPart root, float wingspeed, float scale) {
            super(root, wingspeed, scale);
            bottom = root.getChild("bottom");
            body = root.getChild("body");
            back = root.getChild("back");
            neck = root.getChild("neck");
            head = root.getChild("head");
            beak = root.getChild("beak");
            Lwing = root.getChild("Lwing");
            Rwing = root.getChild("Rwing");
        }
        @Override void animate(CreatureFrame state, float f, float f1, float f2, float f3, float f4) {
            float f5 = 0.0625F;
            float hf = 0.0f;
            float newangle = 0.0f;
            float nextangle = 0.0f;
            newangle = (double)f1 > 0.1 ? cos((float)(f2 * 2.3f * wingspeed)) * (float)Math.PI * 0.25f * f1 : 0.0f;
            beak.yRot = head.yRot = (float)Math.toRadians(f3) * 0.45f;
            beak.xRot = head.xRot = (float)Math.toRadians(f4) * 0.65f;
            newangle = cos((float)(f2 * 1.0f * wingspeed)) * (float)Math.PI * 0.15f;
            // the classic chose at the start of each flap whether to flap at all (1 in 3; evil ducks also 1 in 2)
            long cycle = (long)Math.floor((f2 * wingspeed + Math.PI / 2) / (Math.PI * 2));
            var pick = new java.util.Random(state.individual ^ (cycle * 341873128712L));
            boolean flap = pick.nextInt(3) == 1 || state.skin == 1 && pick.nextInt(2) == 1;
            if (!flap) newangle = 0.0f;
            if (state.sitting) {
                newangle = 0.0f;
            }
            newangle = Math.abs(newangle);
            Lwing.zRot = -newangle;
            Lwing.yRot = newangle / 2.0f;
            Rwing.zRot = newangle;
            Rwing.yRot = -newangle / 2.0f;
        }
    }
}
