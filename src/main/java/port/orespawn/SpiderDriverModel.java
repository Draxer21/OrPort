package port.orespawn;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** ModelSpider of Minecraft 1.7.10 (texture 64x32), drawn by RenderSpiderDriver with the spider driver texture. */
final class SpiderDriverModel {
    private SpiderDriverModel() {}
    static ModelPart create() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(32, 4).addBox(-4F, -4F, -8F, 8F, 8F, 8F), PartPose.offset(0F, 15F, -3F));
        root.addOrReplaceChild("neck", CubeListBuilder.create().texOffs(0, 0).addBox(-3F, -3F, -3F, 6F, 6F, 6F), PartPose.offset(0F, 15F, 0F));
        root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 12).addBox(-5F, -4F, -6F, 10F, 8F, 12F), PartPose.offset(0F, 15F, 9F));
        float[] z = {2F, 2F, 1F, 1F, 0F, 0F, -1F, -1F};
        for (int i = 0; i < 8; i++) {
            boolean right = i % 2 == 0;
            root.addOrReplaceChild("leg" + i, CubeListBuilder.create().texOffs(18, 0).addBox(right ? -15F : -1F, -1F, -1F, 16F, 2F, 2F), PartPose.offset(right ? -4F : 4F, 15F, z[i]));
        }
        return LayerDefinition.create(mesh, 64, 32).bakeRoot();
    }

    static final class Pose extends CreaturePose {
        private final ModelPart head;
        private final ModelPart[] leg = new ModelPart[8];
        Pose(ModelPart root) {
            super(root, 1f, 1f);
            head = root.getChild("head");
            for (int i = 0; i < 8; i++) leg[i] = root.getChild("leg" + i);
        }
        @Override void animate(CreatureFrame state, float f, float f1, float f2, float f3, float f4) {
            float pi = (float)Math.PI, f6 = pi / 4F, f8 = pi / 8F;
            head.yRot = f3 / (180F / pi);
            head.xRot = f4 / (180F / pi);
            float[] zr = {-f6, f6, -f6 * 0.74F, f6 * 0.74F, -f6 * 0.74F, f6 * 0.74F, -f6, f6};
            float[] yr = {f8 * 2F, -f8 * 2F, f8, -f8, -f8, f8, -f8 * 2F, f8 * 2F};
            float[] phase = {0F, pi, pi / 2F, pi * 3F / 2F};
            for (int p = 0; p < 4; p++) {
                float swingY = -(cos(f * 0.6662F * 2F + phase[p]) * 0.4F) * f1;
                float swingZ = Math.abs(sin(f * 0.6662F + phase[p]) * 0.4F) * f1;
                leg[p * 2].yRot = yr[p * 2] + swingY;
                leg[p * 2 + 1].yRot = yr[p * 2 + 1] - swingY;
                leg[p * 2].zRot = zr[p * 2] + swingZ;
                leg[p * 2 + 1].zRot = zr[p * 2 + 1] - swingZ;
            }
        }
    }
}
