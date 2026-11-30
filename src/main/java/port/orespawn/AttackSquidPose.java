package port.orespawn;
import net.minecraft.client.model.geom.ModelPart;
final class AttackSquidPose extends CreaturePose {
    private final ModelPart tent1;
    private final ModelPart tent2;
    private final ModelPart tent3;
    private final ModelPart tent4;
    private final ModelPart tent5;
    private final ModelPart tent6;
    private final ModelPart tent7;
    private final ModelPart body;
    private final ModelPart tent8;
    AttackSquidPose(ModelPart root) {
        super(root, 1f, 1f);
        var model = root.getChild("model");
        tent1 = model.getChild("tent1");
        tent2 = model.getChild("tent2");
        tent3 = model.getChild("tent3");
        tent4 = model.getChild("tent4");
        tent5 = model.getChild("tent5");
        tent6 = model.getChild("tent6");
        tent7 = model.getChild("tent7");
        body = model.getChild("body");
        tent8 = model.getChild("tent8");
    }
    @Override void animate(CreatureFrame state, float f, float f1, float f2, float f3, float f4) {
      float newangleA = 0.0F;
      float newangleB = 0.0F;
      float newangle8 = 0.0F;
      float newangle1 = 0.0F;
      float newangle2 = 0.0F;
      float newangle3 = 0.0F;
      float newangle4 = 0.0F;
      float newangle5 = 0.0F;
      float newangle6 = 0.0F;
      float newangle7 = 0.0F;
      float pi4 = (float) (Math.PI / 4);
      if (f1 > 0.1) {
         newangleA = cos(f2 * 0.25F * this.wingspeed) * (float) Math.PI * 0.04F * f1;
         newangleB = cos(f2 * 0.39F * this.wingspeed) * (float) Math.PI * 0.04F * f1;
         newangle1 = cos(f2 * 1.2F * this.wingspeed) * (float) Math.PI * 0.4F * f1;
         newangle2 = cos(f2 * 1.1F * this.wingspeed) * (float) Math.PI * 0.4F * f1;
         newangle3 = cos(f2 * 1.0F * this.wingspeed) * (float) Math.PI * 0.4F * f1;
         newangle4 = cos(f2 * 1.9F * this.wingspeed) * (float) Math.PI * 0.4F * f1;
         newangle5 = cos(f2 * 1.8F * this.wingspeed) * (float) Math.PI * 0.4F * f1;
         newangle6 = cos(f2 * 1.7F * this.wingspeed) * (float) Math.PI * 0.4F * f1;
         newangle7 = cos(f2 * 1.6F * this.wingspeed) * (float) Math.PI * 0.4F * f1;
         newangle8 = cos(f2 * 1.5F * this.wingspeed) * (float) Math.PI * 0.4F * f1;
      } else {
         newangleA = cos(f2 * 0.25F * this.wingspeed) * (float) Math.PI * 0.01F;
         newangleB = cos(f2 * 0.39F * this.wingspeed) * (float) Math.PI * 0.01F;
         newangle1 = cos(f2 * 1.2F * this.wingspeed) * (float) Math.PI * 0.1F;
         newangle2 = cos(f2 * 1.1F * this.wingspeed) * (float) Math.PI * 0.1F;
         newangle3 = cos(f2 * 1.0F * this.wingspeed) * (float) Math.PI * 0.1F;
         newangle4 = cos(f2 * 1.9F * this.wingspeed) * (float) Math.PI * 0.1F;
         newangle5 = cos(f2 * 1.8F * this.wingspeed) * (float) Math.PI * 0.1F;
         newangle6 = cos(f2 * 1.7F * this.wingspeed) * (float) Math.PI * 0.1F;
         newangle7 = cos(f2 * 1.6F * this.wingspeed) * (float) Math.PI * 0.1F;
         newangle8 = cos(f2 * 1.5F * this.wingspeed) * (float) Math.PI * 0.1F;
      }
      this.tent1.xRot = newangle1 - 1.03F;
      this.tent7.zRot = newangle2 + 0.37F;
      this.tent5.xRot = newangle3 + 0.6F;
      this.tent6.xRot = newangle4 - 0.48F;
      this.tent4.xRot = newangle5 + 0.63F;
      this.tent2.zRot = newangle6 - 0.26F;
      this.tent3.xRot = newangle7 - 1.03F;
      this.tent8.xRot = newangle8 + 0.43F;
      this.body.xRot = newangleA;
      this.body.zRot = newangleB;
      newangleA = (float)Math.toRadians(f3) * 0.75F;
      this.body.yRot = newangleA;
    }
}
