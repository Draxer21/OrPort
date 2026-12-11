package port.orespawn;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** ModelElevator of OreSpawn 1.7.10 (texture 64x64): a flat board with tapered ends, and RenderElevator's hit wobble. */
final class HoverboardModel {
    private HoverboardModel() {}
    static ModelPart create() {
        var mesh = new MeshDefinition();
        var board = mesh.getRoot().addOrReplaceChild("board", CubeListBuilder.create(), PartPose.offset(0, 24, 0));
        board.addOrReplaceChild("Shape1", CubeListBuilder.create().texOffs(0, 0).addBox(-4, 0, -8, 8, 1, 16), PartPose.ZERO);
        board.addOrReplaceChild("Shape2", CubeListBuilder.create().texOffs(0, 18).addBox(-3, 0, -9, 6, 1, 1), PartPose.ZERO);
        board.addOrReplaceChild("Shape3", CubeListBuilder.create().texOffs(0, 21).addBox(-1, 0, -10, 2, 1, 1), PartPose.ZERO);
        board.addOrReplaceChild("Shape4", CubeListBuilder.create().texOffs(17, 18).addBox(-3, 0, 8, 6, 1, 1), PartPose.ZERO);
        board.addOrReplaceChild("Shape5", CubeListBuilder.create().texOffs(17, 21).addBox(-1, 0, 9, 2, 1, 1), PartPose.ZERO);
        return LayerDefinition.create(mesh, 64, 64).bakeRoot();
    }

    static final class Pose extends CreaturePose {
        private final ModelPart board;
        Pose(ModelPart root, float wingspeed, float scale) { super(root, wingspeed, scale); board = root.getChild("board"); }
        /** rf1 = time since hit, rf2 = damage taken, ri1 = forward direction (set by the renderer). */
        @Override void animate(CreatureFrame state, float f, float f1, float f2, float f3, float f4) {
            board.xRot = state.rf1 > 0 ? (float)Math.toRadians(sin(state.rf1) * state.rf1 * state.rf2 / 10f * state.ri1) : 0;
        }
    }
}
