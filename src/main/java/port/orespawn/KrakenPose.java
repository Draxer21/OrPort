package port.orespawn;
import net.minecraft.client.model.geom.ModelPart;
final class KrakenPose extends CreaturePose {
    private final ModelPart Lefteye;
    private final ModelPart Backbody;
    private final ModelPart Centerbody;
    private final ModelPart Head;
    private final ModelPart Sucktioncupleft;
    private final ModelPart Finright;
    private final ModelPart Tailbase1;
    private final ModelPart Tail2;
    private final ModelPart Tailtip;
    private final ModelPart Finleft;
    private final ModelPart Frontbody;
    private final ModelPart Mouth1;
    private final ModelPart Tent54;
    private final ModelPart Tent62;
    private final ModelPart Tent63;
    private final ModelPart Tent64;
    private final ModelPart Tent58;
    private final ModelPart Tent66;
    private final ModelPart Tent67;
    private final ModelPart Tent68;
    private final ModelPart Tent28;
    private final ModelPart Tent51;
    private final ModelPart Tent52;
    private final ModelPart Tent53;
    private final ModelPart Tent65;
    private final ModelPart Tent55;
    private final ModelPart Tent56;
    private final ModelPart Tent57;
    private final ModelPart Sucktioncupright;
    private final ModelPart Righteye;
    private final ModelPart Mouth2;
    private final ModelPart Mouth3;
    private final ModelPart Mouth4;
    private final ModelPart Mouth5;
    private final ModelPart Mouth6;
    private final ModelPart Mouth7;
    private final ModelPart Mouth8;
    private final ModelPart Tent61;
    private final ModelPart Tent38;
    private final ModelPart Tent22;
    private final ModelPart Tent23;
    private final ModelPart Tent24;
    private final ModelPart Tent25;
    private final ModelPart Tent26;
    private final ModelPart Tent27;
    private final ModelPart Tooth1;
    private final ModelPart Tent48;
    private final ModelPart Tent32;
    private final ModelPart Tent33;
    private final ModelPart Tent34;
    private final ModelPart Tent35;
    private final ModelPart Tent36;
    private final ModelPart Tent37;
    private final ModelPart Jet;
    private final ModelPart Tent41;
    private final ModelPart Tent42;
    private final ModelPart Tent43;
    private final ModelPart Tent44;
    private final ModelPart Tent45;
    private final ModelPart Tent46;
    private final ModelPart Tent47;
    private final ModelPart Tent21;
    private final ModelPart Tent11;
    private final ModelPart Tent12;
    private final ModelPart Tent13;
    private final ModelPart Tent14;
    private final ModelPart Tent15;
    private final ModelPart Tent16;
    private final ModelPart Tent31;
    private final ModelPart Tent18;
    private final ModelPart Tooth2;
    private final ModelPart Tooth3;
    private final ModelPart Tooth4;
    private final ModelPart Tooth5;
    private final ModelPart Tooth6;
    private final ModelPart Tooth7;
    private final ModelPart Tooth8;
    private final ModelPart Tooth9;
    private final ModelPart Tooth10;
    private final ModelPart Tooth11;
    private final ModelPart Tooth12;
    private final ModelPart Tooth13;
    private final ModelPart Tooth14;
    private final ModelPart Tooth15;
    private final ModelPart Tooth16;
    private final ModelPart Tooth17;
    private final ModelPart Tooth18;
    private final ModelPart Tooth19;
    private final ModelPart Tooth20;
    private final ModelPart Tooth21;
    private final ModelPart Tooth22;
    private final ModelPart Tooth23;
    private final ModelPart Tooth24;
    private final ModelPart Tooth25;
    private final ModelPart Tooth26;
    private final ModelPart Tooth27;
    private final ModelPart Tooth28;
    private final ModelPart Tooth29;
    private final ModelPart Tooth30;
    private final ModelPart Tooth31;
    private final ModelPart Tooth32;
    private final ModelPart Tooth33;
    private final ModelPart Tooth34;
    private final ModelPart Tooth35;
    private final ModelPart Tooth36;
    private final ModelPart Tooth37;
    private final ModelPart Tooth38;
    private final ModelPart Tooth39;
    private final ModelPart Tooth40;
    private final ModelPart Tooth41;
    private final ModelPart Tent17;
    KrakenPose(ModelPart root) {
        super(root, 1f, 1f);
        var model = root.getChild("model");
        Lefteye = model.getChild("Lefteye");
        Backbody = model.getChild("Backbody");
        Centerbody = model.getChild("Centerbody");
        Head = model.getChild("Head");
        Sucktioncupleft = model.getChild("Sucktioncupleft");
        Finright = model.getChild("Finright");
        Tailbase1 = model.getChild("Tailbase1");
        Tail2 = model.getChild("Tail2");
        Tailtip = model.getChild("Tailtip");
        Finleft = model.getChild("Finleft");
        Frontbody = model.getChild("Frontbody");
        Mouth1 = model.getChild("Mouth1");
        Tent54 = model.getChild("Tent54");
        Tent62 = model.getChild("Tent62");
        Tent63 = model.getChild("Tent63");
        Tent64 = model.getChild("Tent64");
        Tent58 = model.getChild("Tent58");
        Tent66 = model.getChild("Tent66");
        Tent67 = model.getChild("Tent67");
        Tent68 = model.getChild("Tent68");
        Tent28 = model.getChild("Tent28");
        Tent51 = model.getChild("Tent51");
        Tent52 = model.getChild("Tent52");
        Tent53 = model.getChild("Tent53");
        Tent65 = model.getChild("Tent65");
        Tent55 = model.getChild("Tent55");
        Tent56 = model.getChild("Tent56");
        Tent57 = model.getChild("Tent57");
        Sucktioncupright = model.getChild("Sucktioncupright");
        Righteye = model.getChild("Righteye");
        Mouth2 = model.getChild("Mouth2");
        Mouth3 = model.getChild("Mouth3");
        Mouth4 = model.getChild("Mouth4");
        Mouth5 = model.getChild("Mouth5");
        Mouth6 = model.getChild("Mouth6");
        Mouth7 = model.getChild("Mouth7");
        Mouth8 = model.getChild("Mouth8");
        Tent61 = model.getChild("Tent61");
        Tent38 = model.getChild("Tent38");
        Tent22 = model.getChild("Tent22");
        Tent23 = model.getChild("Tent23");
        Tent24 = model.getChild("Tent24");
        Tent25 = model.getChild("Tent25");
        Tent26 = model.getChild("Tent26");
        Tent27 = model.getChild("Tent27");
        Tooth1 = model.getChild("Tooth1");
        Tent48 = model.getChild("Tent48");
        Tent32 = model.getChild("Tent32");
        Tent33 = model.getChild("Tent33");
        Tent34 = model.getChild("Tent34");
        Tent35 = model.getChild("Tent35");
        Tent36 = model.getChild("Tent36");
        Tent37 = model.getChild("Tent37");
        Jet = model.getChild("Jet");
        Tent41 = model.getChild("Tent41");
        Tent42 = model.getChild("Tent42");
        Tent43 = model.getChild("Tent43");
        Tent44 = model.getChild("Tent44");
        Tent45 = model.getChild("Tent45");
        Tent46 = model.getChild("Tent46");
        Tent47 = model.getChild("Tent47");
        Tent21 = model.getChild("Tent21");
        Tent11 = model.getChild("Tent11");
        Tent12 = model.getChild("Tent12");
        Tent13 = model.getChild("Tent13");
        Tent14 = model.getChild("Tent14");
        Tent15 = model.getChild("Tent15");
        Tent16 = model.getChild("Tent16");
        Tent31 = model.getChild("Tent31");
        Tent18 = model.getChild("Tent18");
        Tooth2 = model.getChild("Tooth2");
        Tooth3 = model.getChild("Tooth3");
        Tooth4 = model.getChild("Tooth4");
        Tooth5 = model.getChild("Tooth5");
        Tooth6 = model.getChild("Tooth6");
        Tooth7 = model.getChild("Tooth7");
        Tooth8 = model.getChild("Tooth8");
        Tooth9 = model.getChild("Tooth9");
        Tooth10 = model.getChild("Tooth10");
        Tooth11 = model.getChild("Tooth11");
        Tooth12 = model.getChild("Tooth12");
        Tooth13 = model.getChild("Tooth13");
        Tooth14 = model.getChild("Tooth14");
        Tooth15 = model.getChild("Tooth15");
        Tooth16 = model.getChild("Tooth16");
        Tooth17 = model.getChild("Tooth17");
        Tooth18 = model.getChild("Tooth18");
        Tooth19 = model.getChild("Tooth19");
        Tooth20 = model.getChild("Tooth20");
        Tooth21 = model.getChild("Tooth21");
        Tooth22 = model.getChild("Tooth22");
        Tooth23 = model.getChild("Tooth23");
        Tooth24 = model.getChild("Tooth24");
        Tooth25 = model.getChild("Tooth25");
        Tooth26 = model.getChild("Tooth26");
        Tooth27 = model.getChild("Tooth27");
        Tooth28 = model.getChild("Tooth28");
        Tooth29 = model.getChild("Tooth29");
        Tooth30 = model.getChild("Tooth30");
        Tooth31 = model.getChild("Tooth31");
        Tooth32 = model.getChild("Tooth32");
        Tooth33 = model.getChild("Tooth33");
        Tooth34 = model.getChild("Tooth34");
        Tooth35 = model.getChild("Tooth35");
        Tooth36 = model.getChild("Tooth36");
        Tooth37 = model.getChild("Tooth37");
        Tooth38 = model.getChild("Tooth38");
        Tooth39 = model.getChild("Tooth39");
        Tooth40 = model.getChild("Tooth40");
        Tooth41 = model.getChild("Tooth41");
        Tent17 = model.getChild("Tent17");
    }
    @Override void animate(CreatureFrame state, float f, float f1, float f2, float f3, float f4) {
      float newangle = 0.0F;
      float nextangle = 0.0F;
      this.Finright.zRot = cos(f2 * 0.43F * this.wingspeed) * (float) Math.PI * 0.15F;
      this.Finleft.zRot = cos(f2 * 0.32F * this.wingspeed) * (float) Math.PI * 0.14F;
      float pi4 = 0.39269876F;
      this.animateTentacle(f2, 5, (state.attacking ? 1 : 0), this.Tent51, this.Tent52, this.Tent53, this.Tent54, this.Tent55, this.Tent56, this.Tent57, this.Tent58);
      this.animateTentacle(f2, 6, (state.attacking ? 1 : 0), this.Tent61, this.Tent62, this.Tent63, this.Tent64, this.Tent65, this.Tent66, this.Tent67, this.Tent68);
      this.Sucktioncupleft.y = this.Tent58.y
         + (float)Math.sin(this.Tent58.xRot) * 30.0F * (float)Math.cos(this.Tent58.yRot);
      this.Sucktioncupleft.z = this.Tent58.z
         - (float)Math.cos(this.Tent58.xRot) * 30.0F * (float)Math.cos(this.Tent58.yRot);
      this.Sucktioncupleft.x = this.Tent58.x
         - (float)Math.sin(this.Tent58.yRot) * 30.0F * (float)Math.cos(this.Tent58.xRot);
      this.Sucktioncupleft.xRot = this.Tent58.xRot;
      this.Sucktioncupleft.yRot = this.Tent58.yRot;
      this.Sucktioncupright.y = this.Tent68.y
         + (float)Math.sin(this.Tent68.xRot) * 30.0F * (float)Math.cos(this.Tent68.yRot);
      this.Sucktioncupright.z = this.Tent68.z
         - (float)Math.cos(this.Tent68.xRot) * 30.0F * (float)Math.cos(this.Tent68.yRot);
      this.Sucktioncupright.x = this.Tent68.x
         - (float)Math.sin(this.Tent68.yRot) * 30.0F * (float)Math.cos(this.Tent68.xRot);
      this.Sucktioncupright.xRot = this.Tent68.xRot;
      this.Sucktioncupright.yRot = this.Tent68.yRot;
      newangle = cos(f2 * 0.66F) * (float) Math.PI * 0.15F;
      nextangle = cos((f2 + 0.1F) * 0.66F) * (float) Math.PI * 0.15F;
      if (nextangle > 0.0F && newangle < 0.0F) {
         state.ri1 = 0;
         if ((state.attacking ? 1 : 0) == 0) {
            state.ri1 = state.random.nextInt(10);
            state.ri2 = state.random.nextInt(15);
         } else {
            state.ri1 = state.random.nextInt(4);
            state.ri2 = state.random.nextInt(3);
         }
      }
      if (state.ri1 != 1 && state.ri1 != 3) {
         newangle = 0.0F;
      } else {
         newangle = cos(f2 * 0.5F * this.wingspeed) * (float) Math.PI * 0.015F;
      }
      this.Mouth1.xRot = -0.38F + newangle;
      this.Mouth1.yRot = -0.38F + newangle;
      this.Mouth2.xRot = -0.38F + newangle;
      this.Mouth2.yRot = 0.38F - newangle;
      this.Mouth3.xRot = 0.38F - newangle;
      this.Mouth3.yRot = 0.38F - newangle;
      this.Mouth5.xRot = 0.38F - newangle;
      this.Mouth5.yRot = -0.38F + newangle;
      this.Mouth4.xRot = 0.38F - newangle;
      this.Mouth6.yRot = -0.38F + newangle;
      this.Mouth7.yRot = 0.38F - newangle;
      this.Mouth8.xRot = -0.38F + newangle;
      newangle *= 7.0F;
      this.Tooth2.xRot = -0.35F - newangle;
      this.Tooth3.xRot = -0.34F - newangle;
      this.Tooth4.xRot = -0.33F - newangle;
      this.Tooth5.xRot = -0.36F - newangle;
      this.Tooth6.xRot = -0.32F - newangle;
      this.Tooth11.yRot = 0.35F + newangle;
      this.Tooth12.yRot = 0.37F + newangle;
      this.Tooth13.yRot = 0.33F + newangle;
      this.Tooth14.yRot = 0.34F + newangle;
      this.Tooth15.yRot = 0.36F + newangle;
      this.Tooth16.yRot = 0.35F + newangle;
      this.Tooth17.yRot = 0.32F + newangle;
      this.Tooth22.xRot = 0.31F + newangle;
      this.Tooth23.xRot = 0.37F + newangle;
      this.Tooth24.xRot = 0.33F + newangle;
      this.Tooth25.xRot = 0.34F + newangle;
      this.Tooth26.xRot = 0.36F + newangle;
      this.Tooth27.xRot = 0.35F + newangle;
      this.Tooth31.yRot = -0.35F - newangle;
      this.Tooth32.yRot = -0.37F - newangle;
      this.Tooth33.yRot = -0.33F - newangle;
      this.Tooth34.yRot = -0.34F - newangle;
      this.Tooth35.yRot = -0.36F - newangle;
      this.Tooth36.yRot = -0.35F - newangle;
      this.Tooth37.yRot = -0.32F - newangle;
      this.Tooth7.xRot = -0.35F - newangle;
      this.Tooth7.yRot = 0.33F + newangle;
      this.Tooth8.xRot = -0.31F - newangle;
      this.Tooth8.yRot = 0.37F + newangle;
      this.Tooth9.xRot = -0.32F - newangle;
      this.Tooth9.yRot = 0.3F + newangle;
      this.Tooth10.xRot = -0.33F - newangle;
      this.Tooth10.yRot = 0.33F + newangle;
      this.Tooth18.xRot = 0.35F + newangle;
      this.Tooth18.yRot = 0.33F + newangle;
      this.Tooth19.xRot = 0.31F + newangle;
      this.Tooth19.yRot = 0.37F + newangle;
      this.Tooth20.xRot = 0.37F + newangle;
      this.Tooth20.yRot = 0.37F + newangle;
      this.Tooth21.xRot = 0.3F + newangle;
      this.Tooth21.yRot = 0.3F + newangle;
      this.Tooth28.xRot = 0.37F + newangle;
      this.Tooth28.yRot = -0.3F - newangle;
      this.Tooth29.xRot = 0.33F + newangle;
      this.Tooth29.yRot = -0.32F - newangle;
      this.Tooth30.xRot = 0.3F + newangle;
      this.Tooth30.yRot = -0.37F - newangle;
      this.Tooth31.xRot = 0.37F + newangle;
      this.Tooth31.yRot = -0.3F - newangle;
      this.Tooth38.xRot = -0.34F - newangle;
      this.Tooth38.yRot = -0.33F - newangle;
      this.Tooth39.xRot = -0.35F - newangle;
      this.Tooth39.yRot = -0.37F - newangle;
      this.Tooth40.xRot = -0.39F - newangle;
      this.Tooth40.yRot = -0.33F - newangle;
      this.Tooth41.xRot = -0.34F - newangle;
      this.Tooth41.yRot = -0.36F - newangle;
      this.Tooth1.xRot = -0.35F - newangle;
      this.Tooth1.yRot = -0.32F - newangle;
      this.animateTentacle(f2, 1, 0, this.Tent11, this.Tent12, this.Tent13, this.Tent14, this.Tent15, this.Tent16, this.Tent17, this.Tent18);
      this.animateTentacle(f2, 2, 0, this.Tent21, this.Tent22, this.Tent23, this.Tent24, this.Tent25, this.Tent26, this.Tent27, this.Tent28);
      this.animateTentacle(f2, 3, 0, this.Tent31, this.Tent32, this.Tent33, this.Tent34, this.Tent35, this.Tent36, this.Tent37, this.Tent38);
      this.animateTentacle(f2, 4, 0, this.Tent41, this.Tent42, this.Tent43, this.Tent44, this.Tent45, this.Tent46, this.Tent47, this.Tent48);
    }
    private void animateTentacle(
      float f2,
      int dir,
      int att,
      ModelPart p1,
      ModelPart p2,
      ModelPart p3,
      ModelPart p4,
      ModelPart p5,
      ModelPart p6,
      ModelPart p7,
      ModelPart p8
   ) {
      float pi4 = 0.314159F;
      int dist = 30;
      float differ = 0.1F;
      float xoff = 0.0F;
      float ydiffer = 0.1F;
      float yoff = 0.0F;
      float s = -1.0F;
      float amp = 0.1F;
      if (dir == 1) {
         differ = 0.101F;
      }
      if (dir == 2) {
         differ = 0.097F;
      }
      if (dir == 3) {
         differ = 0.093F;
      }
      if (dir == 4) {
         differ = 0.087F;
      }
      if (dir == 1) {
         ydiffer = 0.102F;
      }
      if (dir == 2) {
         ydiffer = 0.098F;
      }
      if (dir == 3) {
         ydiffer = 0.092F;
      }
      if (dir == 4) {
         ydiffer = 0.088F;
      }
      if (dir == 2) {
         xoff = 0.26F;
      }
      if (dir == 3) {
         xoff = 0.26F;
      }
      if (dir == 1) {
         yoff = 0.44F;
      }
      if (dir == 4) {
         yoff = -0.44F;
      }
      if (dir == 5) {
         differ = 0.2F;
      }
      if (dir == 6) {
         differ = 0.2F;
      }
      if (dir == 5) {
         xoff = -0.25F;
      }
      if (dir == 6) {
         xoff = -0.25F;
      }
      if (dir == 6) {
         s = 1.0F;
      }
      if (att != 0) {
         if (dir == 5) {
            differ = 0.5F;
            amp = 0.03F;
            xoff = 0.0F;
         }
         if (dir == 6) {
            differ = 0.5F;
            amp = 0.03F;
            xoff = 0.0F;
         }
      }
      p1.xRot = xoff + s * cos(f2 * differ * this.wingspeed) * (float) Math.PI * amp;
      p1.yRot = yoff - cos(f2 * ydiffer * this.wingspeed) * (float) Math.PI * amp;
      p2.y = p1.y + (float)Math.sin(p1.xRot) * dist * (float)Math.cos(p1.yRot);
      p2.z = p1.z - (float)Math.cos(p1.xRot) * dist * (float)Math.cos(p1.yRot);
      p2.x = p1.x - (float)Math.sin(p1.yRot) * dist * (float)Math.cos(p1.xRot);
      p2.xRot = xoff / 2.0F + s * cos(f2 * differ * this.wingspeed - pi4) * (float) Math.PI * amp;
      p2.yRot = yoff / 2.0F - cos(f2 * ydiffer * this.wingspeed - pi4) * (float) Math.PI * amp;
      p3.y = p2.y + (float)Math.sin(p2.xRot) * dist * (float)Math.cos(p2.yRot);
      p3.z = p2.z - (float)Math.cos(p2.xRot) * dist * (float)Math.cos(p2.yRot);
      p3.x = p2.x - (float)Math.sin(p2.yRot) * dist * (float)Math.cos(p2.xRot);
      p3.xRot = s * cos(f2 * differ * this.wingspeed - 2.0F * pi4) * (float) Math.PI * amp;
      p3.yRot = -cos(f2 * ydiffer * this.wingspeed - 2.0F * pi4) * (float) Math.PI * amp;
      p4.y = p3.y + (float)Math.sin(p3.xRot) * dist * (float)Math.cos(p3.yRot);
      p4.z = p3.z - (float)Math.cos(p3.xRot) * dist * (float)Math.cos(p3.yRot);
      p4.x = p3.x - (float)Math.sin(p3.yRot) * dist * (float)Math.cos(p3.xRot);
      p4.xRot = s * cos(f2 * differ * this.wingspeed - 3.0F * pi4) * (float) Math.PI * amp;
      p4.yRot = -cos(f2 * ydiffer * this.wingspeed - 3.0F * pi4) * (float) Math.PI * amp;
      p5.y = p4.y + (float)Math.sin(p4.xRot) * dist * (float)Math.cos(p4.yRot);
      p5.z = p4.z - (float)Math.cos(p4.xRot) * dist * (float)Math.cos(p4.yRot);
      p5.x = p4.x - (float)Math.sin(p4.yRot) * dist * (float)Math.cos(p4.xRot);
      p5.xRot = s * cos(f2 * differ * this.wingspeed - 4.0F * pi4) * (float) Math.PI * amp;
      p5.yRot = -cos(f2 * ydiffer * this.wingspeed - 4.0F * pi4) * (float) Math.PI * amp;
      p6.y = p5.y + (float)Math.sin(p5.xRot) * dist * (float)Math.cos(p5.yRot);
      p6.z = p5.z - (float)Math.cos(p5.xRot) * dist * (float)Math.cos(p5.yRot);
      p6.x = p5.x - (float)Math.sin(p5.yRot) * dist * (float)Math.cos(p5.xRot);
      p6.xRot = s * cos(f2 * differ * this.wingspeed - 5.0F * pi4) * (float) Math.PI * amp;
      p6.yRot = -cos(f2 * ydiffer * this.wingspeed - 5.0F * pi4) * (float) Math.PI * amp;
      p7.y = p6.y + (float)Math.sin(p6.xRot) * dist * (float)Math.cos(p6.yRot);
      p7.z = p6.z - (float)Math.cos(p6.xRot) * dist * (float)Math.cos(p6.yRot);
      p7.x = p6.x - (float)Math.sin(p6.yRot) * dist * (float)Math.cos(p6.xRot);
      p7.xRot = s * cos(f2 * differ * this.wingspeed - 6.0F * pi4) * (float) Math.PI * amp;
      p7.yRot = -cos(f2 * ydiffer * this.wingspeed - 6.0F * pi4) * (float) Math.PI * amp;
      p8.y = p7.y + (float)Math.sin(p7.xRot) * dist * (float)Math.cos(p7.yRot);
      p8.z = p7.z - (float)Math.cos(p7.xRot) * dist * (float)Math.cos(p7.yRot);
      p8.x = p7.x - (float)Math.sin(p7.yRot) * dist * (float)Math.cos(p7.xRot);
      p8.xRot = s * cos(f2 * differ * this.wingspeed - 7.0F * pi4) * (float) Math.PI * amp;
      p8.yRot = -cos(f2 * ydiffer * this.wingspeed - 7.0F * pi4) * (float) Math.PI * amp;
   }
}
