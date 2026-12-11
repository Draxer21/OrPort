package port.orespawn;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/**
 * ModelRotator of OreSpawn 1.7.10 (texture 64x32). The classic drew each of its three bars eight times, turned by 45
 * degrees about Z, to make three rings, then spun the rings about X, Y and Z (two degrees per frame). Here every copy is
 * its own part under a ring group, and the group carries the spin.
 */
final class RotatorModel {
    private RotatorModel() {}
    static ModelPart create() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var ring1 = root.addOrReplaceChild("ring1", CubeListBuilder.create(), PartPose.ZERO);
        var ring2 = root.addOrReplaceChild("ring2", CubeListBuilder.create(), PartPose.ZERO);
        var ring3 = root.addOrReplaceChild("ring3", CubeListBuilder.create(), PartPose.ZERO);
        for (int i = 0; i < 8; i++) {
            float angle = i * 0.7853982f;
            ring1.addOrReplaceChild("bar" + i, CubeListBuilder.create().texOffs(0, 12).addBox(-2.0F, 3.9F, 0.0F, 4F, 1F, 1F), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, angle));
            ring2.addOrReplaceChild("bar" + i, CubeListBuilder.create().texOffs(0, 7).addBox(-4.0F, 7.6F, 0.0F, 8F, 2F, 2F), PartPose.offsetAndRotation(0.0F, 0.0F, -0.5F, 0.0F, 0.0F, angle));
            ring3.addOrReplaceChild("bar" + i, CubeListBuilder.create().texOffs(0, 0).addBox(-7.0F, 13.7F, 0.0F, 14F, 3F, 3F), PartPose.offsetAndRotation(0.0F, 0.0F, -1.0F, 0.0F, 0.0F, angle));
        }
        return LayerDefinition.create(mesh, 64, 32).bakeRoot();
    }

    static final class Pose extends CreaturePose {
        private final ModelPart ring1, ring2, ring3;
        Pose(ModelPart root, float wingspeed, float scale) {
            super(root, wingspeed, scale);
            ring1 = root.getChild("ring1");
            ring2 = root.getChild("ring2");
            ring3 = root.getChild("ring3");
        }
        @Override void animate(CreatureFrame state, float f, float f1, float f2, float f3, float f4) {
            // two degrees a frame at the classic's frame rate: about six degrees a tick
            float spin = (float)Math.toRadians((f2 * 6.0f) % 360.0f);
            ring1.xRot = spin;
            ring2.yRot = spin;
            ring3.zRot = spin;
        }
    }
}
