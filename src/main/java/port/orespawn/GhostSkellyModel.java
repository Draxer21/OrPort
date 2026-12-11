package port.orespawn;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** ModelGhostSkelly of OreSpawn 1.7.10 (texture 128x64): constructor boxes and render() animation, translated line by line. */
final class GhostSkellyModel {
    private GhostSkellyModel() {}
    static ModelPart create() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var p_body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, 0.0F, 0.0F, 1F, 21F, 1F), PartPose.offsetAndRotation(0.0F, -1.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var p_shirt = root.addOrReplaceChild("shirt", CubeListBuilder.create().texOffs(42, 43).addBox(-2.0F, 0.0F, -2.0F, 5F, 12F, 5F), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var p_head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(40, 29).addBox(-3.0F, 0.0F, -3.0F, 7F, 5F, 7F), PartPose.offsetAndRotation(0.0F, -6.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var p_stem = root.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(49, 23).addBox(0.0F, 0.0F, 0.0F, 1F, 2F, 1F), PartPose.offsetAndRotation(0.0F, -8.0F, 0.0F, 0.1745329F, 0.0F, 0.1745329F));
        var p_rarm = root.addOrReplaceChild("rarm", CubeListBuilder.create().texOffs(26, 0).addBox(-14.0F, 0.0F, 0.0F, 15F, 1F, 1F), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var p_larm = root.addOrReplaceChild("larm", CubeListBuilder.create().texOffs(63, 0).addBox(0.0F, 0.0F, 0.0F, 15F, 1F, 1F), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var p_rsleeve = root.addOrReplaceChild("rsleeve", CubeListBuilder.create().texOffs(31, 7).addBox(-11.0F, 0.0F, -1.0F, 9F, 8F, 3F), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var p_lsleeve = root.addOrReplaceChild("lsleeve", CubeListBuilder.create().texOffs(71, 7).addBox(3.0F, 0.0F, -1.0F, 9F, 8F, 3F), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var p_lchains = root.addOrReplaceChild("lchains", CubeListBuilder.create().texOffs(98, 0).addBox(11.0F, -1.0F, 0.0F, 3F, 16F, 1F), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var p_rchains = root.addOrReplaceChild("rchains", CubeListBuilder.create().texOffs(12, 0).addBox(-13.0F, -1.0F, 0.0F, 3F, 10F, 1F), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 128, 64).bakeRoot();
    }

    static final class Pose extends CreaturePose {
        private final ModelPart body, shirt, head, stem, rarm, larm, rsleeve, lsleeve, lchains, rchains;
        Pose(ModelPart root, float wingspeed, float scale) {
            super(root, wingspeed, scale, true);
            body = root.getChild("body");
            shirt = root.getChild("shirt");
            head = root.getChild("head");
            stem = root.getChild("stem");
            rarm = root.getChild("rarm");
            larm = root.getChild("larm");
            rsleeve = root.getChild("rsleeve");
            lsleeve = root.getChild("lsleeve");
            lchains = root.getChild("lchains");
            rchains = root.getChild("rchains");
        }
        @Override void animate(CreatureFrame state, float f, float f1, float f2, float f3, float f4) {
            float f5 = 0.0625F;
            lsleeve.zRot = lchains.zRot = cos((float)(f2 * 0.2f)) * (float)Math.PI * 0.05f;
            larm.zRot = lchains.zRot;
            rsleeve.zRot = rchains.zRot = cos((float)(f2 * 0.22f)) * (float)Math.PI * 0.05f;
            rarm.zRot = rchains.zRot;
            lsleeve.yRot = lchains.yRot = cos((float)(f2 * 0.24f)) * (float)Math.PI * 0.05f;
            larm.yRot = lchains.yRot;
            rsleeve.yRot = rchains.yRot = cos((float)(f2 * 0.26f)) * (float)Math.PI * 0.05f;
            rarm.yRot = rchains.yRot;
            // the classic spun the pumpkin head round for one turn of the cycle in three, chosen as each cycle began
            float newangle = cos((float)(f2 * 0.05f)) * (float)Math.PI * 2.0f;
            long cycle = (long)Math.floor(f2 * 0.05f / ((float)Math.PI * 2));
            if (new java.util.Random(state.individual ^ (cycle * 341873128712L)).nextInt(3) != 1) newangle = 0.0f;
            head.yRot = newangle;
        }
    }
}
