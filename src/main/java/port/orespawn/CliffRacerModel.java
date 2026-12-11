package port.orespawn;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** ModelCliffRacer of OreSpawn 1.7.10 (texture 64x64): constructor boxes and render() animation, translated line by line. */
final class CliffRacerModel {
    private CliffRacerModel() {}
    static ModelPart create() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var p_Body = root.addOrReplaceChild("Body", CubeListBuilder.create().texOffs(0, 52).addBox(0.0F, 0.0F, 0.0F, 3F, 1F, 10F), PartPose.offsetAndRotation(-1.0F, 15.0F, -4.0F, 0.0F, 0.0F, 0.0F));
        var p_Fins = root.addOrReplaceChild("Fins", CubeListBuilder.create().texOffs(0, 40).addBox(0.0F, -4.0F, 0.0F, 1F, 6F, 3F), PartPose.offsetAndRotation(0.0F, 15.0F, -1.0F, 0.0F, 0.0F, 0.0F));
        var p_LWing = root.addOrReplaceChild("LWing", CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, 0.0F, 0.0F, 7F, 1F, 6F), PartPose.offsetAndRotation(2.0F, 15.0F, -2.0F, 0.0F, 0.0F, 0.0F));
        var p_RWing = root.addOrReplaceChild("RWing", CubeListBuilder.create().texOffs(39, 0).addBox(-7.0F, 0.0F, 0.0F, 7F, 1F, 6F), PartPose.offsetAndRotation(-1.0F, 15.0F, -2.0F, 0.0F, 0.0F, 0.0F));
        var p_Tail = root.addOrReplaceChild("Tail", CubeListBuilder.create().texOffs(0, 16).addBox(0.0F, 0.0F, 0.0F, 1F, 1F, 9F), PartPose.offsetAndRotation(0.0F, 15.0F, 6.0F, 0.0F, 0.0F, 0.0F));
        var p_TailEnd = root.addOrReplaceChild("TailEnd", CubeListBuilder.create().texOffs(0, 10).addBox(0.0F, -1.0F, 9.0F, 2F, 2F, 2F), PartPose.offsetAndRotation(-0.5F, 15.0F, 6.0F, 0.0F, 0.0F, 0.0F));
        var p_Head = root.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(28, 21).addBox(0.0F, 0.0F, 0.0F, 2F, 2F, 2F), PartPose.offsetAndRotation(-0.5F, 14.0F, -6.0F, 0.0F, 0.0F, 0.0F));
        var p_Beak = root.addOrReplaceChild("Beak", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, 0.0F, 0.0F, 1F, 1F, 2F), PartPose.offsetAndRotation(0.0F, 14.5F, -8.0F, 0.0F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 64, 64).bakeRoot();
    }

    static final class Pose extends CreaturePose {
        private final ModelPart Body, Fins, LWing, RWing, Tail, TailEnd, Head, Beak;
        Pose(ModelPart root, float wingspeed, float scale) {
            super(root, wingspeed, scale);
            Body = root.getChild("Body");
            Fins = root.getChild("Fins");
            LWing = root.getChild("LWing");
            RWing = root.getChild("RWing");
            Tail = root.getChild("Tail");
            TailEnd = root.getChild("TailEnd");
            Head = root.getChild("Head");
            Beak = root.getChild("Beak");
        }
        @Override void animate(CreatureFrame state, float f, float f1, float f2, float f3, float f4) {
            float f5 = 0.0625F;
            float newangle = 0.0f;
            LWing.zRot = newangle = cos((float)(f2 * 1.3f * wingspeed)) * (float)Math.PI * 0.25f;
            RWing.zRot = -newangle;
        }
    }
}
