package port.orespawn;

import net.minecraft.client.model.geom.ModelPart;

final class MobzillaPose extends CreaturePose {
   private final ModelPart leftLeg;
   private final ModelPart rightLeg;
   private final ModelPart leftArm;
   private final ModelPart rightArm;
   private final ModelPart tail;
   private final ModelPart head;
   private final ModelPart jaw;

   MobzillaPose(ModelPart var1) {
      super(var1, 0.18F, 1.0F);
      ModelPart var2 = var1.getChild("mobzilla");
      this.leftLeg = var2.getChild("leftLeg");
      this.rightLeg = var2.getChild("rightLeg");
      this.leftArm = var2.getChild("leftArm");
      this.rightArm = var2.getChild("rightArm");
      this.tail = var2.getChild("tail");
      this.head = var2.getChild("head");
      this.jaw = this.head.getChild("LowerJaw");
   }

   @Override
   void animate(CreatureFrame var1, float var2, float var3, float var4, float var5, float var6) {
      float var7 = cos(var2 * this.wingspeed) * Math.min(1.0F, var3) * 0.38F;
      this.leftLeg.xRot += var7;
      this.rightLeg.xRot -= var7;
      this.leftArm.xRot -= var7 * 0.6F;
      this.rightArm.xRot += var7 * 0.6F;
      this.tail.yRot = this.tail.yRot + sin(var4 * 0.08F) * 0.12F;
      this.head.xRot = this.head.xRot + Math.max(-0.2F, Math.min(0.2F, var6 * 0.0174533F));
      this.jaw.xRot = this.jaw.xRot + (var1.attacking ? (1.0F + sin(var4 * 0.34F)) * 0.13F : 0.0F);
   }
}
