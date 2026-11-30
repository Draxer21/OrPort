package port.orespawn;

import net.minecraft.client.model.geom.ModelPart;

final class KingPose extends CreaturePose {
   private final ModelPart leftWing;
   private final ModelPart rightWing;
   private final ModelPart leftLeg;
   private final ModelPart rightLeg;
   private final ModelPart tail;
   private final ModelPart[] heads = new ModelPart[3];
   private final ModelPart[] jaws = new ModelPart[3];

   KingPose(ModelPart var1) {
      super(var1, 0.22F, 1.0F);
      ModelPart var2 = var1.getChild("king");
      this.leftWing = var2.getChild("leftWing");
      this.rightWing = var2.getChild("rightWing");
      this.leftLeg = var2.getChild("leftLeg");
      this.rightLeg = var2.getChild("rightLeg");
      this.tail = var2.getChild("tail");
      String[] var3 = new String[]{"left", "center", "right"};

      for (int var4 = 0; var4 < 3; var4++) {
         this.heads[var4] = var2.getChild(var3[var4] + "Head");
         this.jaws[var4] = this.heads[var4].getChild(var3[var4] + "Jaw");
      }
   }

   @Override
   void animate(CreatureFrame var1, float var2, float var3, float var4, float var5, float var6) {
      float var7 = sin(var4 * this.wingspeed) * 0.26F;
      this.leftWing.zRot += var7;
      this.rightWing.zRot -= var7;
      this.leftLeg.xRot = this.leftLeg.xRot + sin(var4 * 0.13F) * 0.08F;
      this.rightLeg.xRot = this.rightLeg.xRot - sin(var4 * 0.13F) * 0.08F;
      this.tail.yRot = this.tail.yRot + sin(var4 * 0.07F) * 0.13F;

      for (int var8 = 0; var8 < 3; var8++) {
         this.heads[var8].yRot = this.heads[var8].yRot + sin(var4 * 0.045F + var8) * 0.09F;
         this.jaws[var8].xRot = this.jaws[var8].xRot + (var1.attacking ? (1.0F + sin(var4 * 0.27F + var8 * 2)) * 0.17F : 0.0F);
      }
   }
}
