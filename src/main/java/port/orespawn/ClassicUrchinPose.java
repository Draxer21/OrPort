package port.orespawn;
import net.minecraft.client.model.geom.ModelPart;

/** Generated from the classic ModelUrchin (OreSpawn 1.7.10). */
final class ClassicUrchinPose extends CreaturePose {
    private final ModelPart if1, if2, if3, if4, of1, of2, of3, of4, center, tis1, tis2, tis3, tis4, tos1, tos2, tos3, tos4;
    ClassicUrchinPose(ModelPart root,float speed,float scale) {
        super(root,speed,scale);
        this.if1=root.getChild("if1");
        this.if2=root.getChild("if2");
        this.if3=root.getChild("if3");
        this.if4=root.getChild("if4");
        this.of1=root.getChild("of1");
        this.of2=root.getChild("of2");
        this.of3=root.getChild("of3");
        this.of4=root.getChild("of4");
        this.center=root.getChild("center");
        this.tis1=root.getChild("tis1");
        this.tis2=root.getChild("tis2");
        this.tis3=root.getChild("tis3");
        this.tis4=root.getChild("tis4");
        this.tos1=root.getChild("tos1");
        this.tos2=root.getChild("tos2");
        this.tos3=root.getChild("tos3");
        this.tos4=root.getChild("tos4");
    }
    @Override void animate(CreatureFrame state,float walk,float amplitude,float age,float yaw,float pitch) {
        int pc;
        float r10 = 0;
        float r11 = 0;
        float r12 = 0;
        float r13 = 0;
        float r14 = 0;
        float r15 = 0;
        float r16 = 0;
        float r17 = 0;
        float r9 = 0;
        pc = 0;
        while (true) switch (pc) {
            case 0:
                if (((double)amplitude) <= 0.1D) { pc = 163; continue; }
            case 45:
                r9 = (((cos(((age * 0.7F) * this.wingspeed)) * 3.1415927F) * 0.15F) * amplitude);
                r10 = (((cos(((age * 1.7F) * this.wingspeed)) * 3.1415927F) * 0.15F) * amplitude);
                r11 = (((cos(((age * 1.65F) * this.wingspeed)) * 3.1415927F) * 0.15F) * amplitude);
                r12 = (((cos(((age * 1.75F) * this.wingspeed)) * 3.1415927F) * 0.15F) * amplitude);
                r13 = (((cos(((age * 1.8F) * this.wingspeed)) * 3.1415927F) * 0.15F) * amplitude);
                pc = 178; continue;
            case 163:
                r9 = 0.0F;
                r10 = 0.0F;
                r11 = 0.0F;
                r12 = 0.0F;
                r13 = 0.0F;
            case 178:
                if1.xRot = (0.261F + r10);
                if2.xRot = (-0.261F - r11);
                if3.xRot = r12;
                if4.xRot = (-r13);
                of1.zRot = (-0.523F + r9);
                of2.zRot = (0.523F - r9);
                of3.xRot = (-0.523F + r9);
                of4.xRot = (0.523F - r9);
                if ((state.attacking ? 1 : 0) == 0) { pc = 461; continue; }
            case 277:
                r9 = ((float)(((double)(age * 0.2F)) % 6.283185307179586D));
                r10 = ((cos(((age * 0.7F) * this.wingspeed)) * 3.1415927F) * 0.06F);
                r11 = ((cos(((age * 0.65F) * this.wingspeed)) * 3.1415927F) * 0.06F);
                r12 = ((cos(((age * 0.75F) * this.wingspeed)) * 3.1415927F) * 0.06F);
                r13 = ((cos(((age * 0.8F) * this.wingspeed)) * 3.1415927F) * 0.06F);
                r14 = ((cos(((age * 0.55F) * this.wingspeed)) * 3.1415927F) * 0.06F);
                r15 = ((cos(((age * 0.45F) * this.wingspeed)) * 3.1415927F) * 0.06F);
                r16 = ((cos(((age * 0.35F) * this.wingspeed)) * 3.1415927F) * 0.06F);
                r17 = ((cos(((age * 0.4F) * this.wingspeed)) * 3.1415927F) * 0.06F);
                pc = 642; continue;
            case 461:
                r9 = ((float)(((double)(age * 0.02F)) % 6.283185307179586D));
                r10 = ((cos(((age * 0.07F) * this.wingspeed)) * 3.1415927F) * 0.02F);
                r11 = ((cos(((age * 0.065F) * this.wingspeed)) * 3.1415927F) * 0.02F);
                r12 = ((cos(((age * 0.075F) * this.wingspeed)) * 3.1415927F) * 0.02F);
                r13 = ((cos(((age * 0.08F) * this.wingspeed)) * 3.1415927F) * 0.02F);
                r14 = ((cos(((age * 0.055F) * this.wingspeed)) * 3.1415927F) * 0.02F);
                r15 = ((cos(((age * 0.045F) * this.wingspeed)) * 3.1415927F) * 0.02F);
                r16 = ((cos(((age * 0.035F) * this.wingspeed)) * 3.1415927F) * 0.02F);
                r17 = ((cos(((age * 0.04F) * this.wingspeed)) * 3.1415927F) * 0.02F);
            case 642:
                center.yRot = r9;
                tis1.xRot = (0.261F + r10);
                tis2.xRot = (-0.261F + r11);
                tis3.xRot = r12;
                tis4.xRot = r13;
                tis1.zRot = r14;
                tis2.zRot = r15;
                tis3.zRot = (0.261F + r16);
                tis4.zRot = (-0.261F + r17);
                tos1.xRot = (-0.532F + r10);
                tos2.xRot = r16;
                tos3.xRot = r12;
                tos4.xRot = (0.532F + r14);
                tos1.zRot = r13;
                tos2.zRot = (-0.523F + r15);
                tos3.zRot = (0.523F + r11);
                tos4.zRot = r17;
                return;
            default: return;
        }
    }
}