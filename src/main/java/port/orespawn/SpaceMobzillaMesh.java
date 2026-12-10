package port.orespawn;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** Space Mobzilla: the classic Mobzilla mesh with crystal clusters on the shoulders and knees (they move with the limbs). */
final class SpaceMobzillaMesh {
   /** Unused 160x96 corner of the 1024x1024 sheet, painted as crystal. */
   private static final int CRYSTAL_U = 544, CRYSTAL_V = 0;

   static ModelPart create() {
      MeshDefinition mesh = MobzillaMesh.mesh();
      PartDefinition body = mesh.getRoot().getChild("mobzilla");
      PartDefinition leftArm = body.getChild("leftArm"), rightArm = body.getChild("rightArm");
      PartDefinition leftLeg = body.getChild("leftLeg"), rightLeg = body.getChild("rightLeg");
      crystal(leftArm, "LShoulder1", -3F, -24F, -3F, 6F, 24F, 6F, 9F, -16F, -18F, 0.15F, 0F, 0.45F);
      crystal(rightArm, "RShoulder1", -3F, -24F, -3F, 6F, 24F, 6F, -9F, -16F, -18F, 0.15F, 0F, -0.45F);
      crystal(leftArm, "LShoulder2", -2F, -17F, -2F, 5F, 17F, 5F, 12F, -12F, -6F, -0.35F, 0F, 0.6F);
      crystal(rightArm, "RShoulder2", -3F, -17F, -2F, 5F, 17F, 5F, -12F, -12F, -6F, -0.35F, 0F, -0.6F);
      crystal(leftArm, "LShoulder3", -2F, -13F, -2F, 4F, 13F, 4F, 6F, -17F, -30F, 0.55F, 0F, 0.3F);
      crystal(rightArm, "RShoulder3", -2F, -13F, -2F, 4F, 13F, 4F, -6F, -17F, -30F, 0.55F, 0F, -0.3F);
      crystal(leftArm, "LShoulder4", -2F, -10F, -2F, 4F, 10F, 4F, 14F, -8F, -20F, 0.1F, 0F, 1.0F);
      crystal(rightArm, "RShoulder4", -2F, -10F, -2F, 4F, 10F, 4F, -14F, -8F, -20F, 0.1F, 0F, -1.0F);
      crystal(leftLeg, "LKnee1", -4F, -21F, -4F, 8F, 21F, 8F, 15F, 46F, -24F, 1.0F, 0F, 0.15F);
      crystal(rightLeg, "RKnee1", -4F, -21F, -4F, 8F, 21F, 8F, -15F, 46F, -24F, 1.0F, 0F, -0.15F);
      crystal(leftLeg, "LKnee2", -3F, -14F, -3F, 6F, 14F, 6F, 22F, 49F, -21F, 0.8F, 0F, 0.7F);
      crystal(rightLeg, "RKnee2", -3F, -14F, -3F, 6F, 14F, 6F, -22F, 49F, -21F, 0.8F, 0F, -0.7F);
      crystal(leftLeg, "LKnee3", -3F, -12F, -3F, 6F, 12F, 6F, 9F, 50F, -22F, 0.85F, 0F, -0.35F);
      crystal(rightLeg, "RKnee3", -3F, -12F, -3F, 6F, 12F, 6F, -9F, 50F, -22F, 0.85F, 0F, 0.35F);
      return LayerDefinition.create(mesh, 1024, 1024).bakeRoot();
   }

   private static void crystal(PartDefinition limb, String name, float x, float y, float z, float w, float h, float d,
                               float px, float py, float pz, float rx, float ry, float rz) {
      limb.addOrReplaceChild(name, CubeListBuilder.create().texOffs(CRYSTAL_U, CRYSTAL_V).addBox(x, y, z, w, h, d),
         PartPose.offsetAndRotation(px, py, pz, rx, ry, rz));
   }
}
