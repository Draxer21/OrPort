package port.orespawn;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;

/** Original ModelVortex is one 128×64 translucent plane on a 256×128 texture. */
final class VortexMesh {
    static ModelPart create() {
        var mesh = new MeshDefinition();
        mesh.getRoot().addOrReplaceChild("eyes",
            CubeListBuilder.create().texOffs(0, 0).addBox(-64, -64, 0, 128, 64, 0),
            PartPose.offset(0, 22, 0));
        return LayerDefinition.create(mesh, 256, 128).bakeRoot();
    }
}
