package port.orespawn;
import net.minecraft.client.model.geom.ModelPart;

/** Generated from the classic ModelSeaViper (OreSpawn 1.7.10). */
final class ClassicSeaViperPose extends CreaturePose {
    private final ModelPart TailTip, Neck, tBase, t2, t3, t4, t5, t6, t7, t8, t9, t10, t12, t11, t13, t14, t15, t16, t17, t18, t19, t20, t21, MouthBottom, ToungBase, MiddleTounge, EyeRight, EyeLeft, MouthTop, Head, FangRight, FangLeft, ForkRight, ForkLeft;
    ClassicSeaViperPose(ModelPart root,float speed,float scale) {
        super(root,speed,scale);
        this.TailTip=root.getChild("TailTip");
        this.Neck=root.getChild("Neck");
        this.tBase=root.getChild("tBase");
        this.t2=root.getChild("t2");
        this.t3=root.getChild("t3");
        this.t4=root.getChild("t4");
        this.t5=root.getChild("t5");
        this.t6=root.getChild("t6");
        this.t7=root.getChild("t7");
        this.t8=root.getChild("t8");
        this.t9=root.getChild("t9");
        this.t10=root.getChild("t10");
        this.t12=root.getChild("t12");
        this.t11=root.getChild("t11");
        this.t13=root.getChild("t13");
        this.t14=root.getChild("t14");
        this.t15=root.getChild("t15");
        this.t16=root.getChild("t16");
        this.t17=root.getChild("t17");
        this.t18=root.getChild("t18");
        this.t19=root.getChild("t19");
        this.t20=root.getChild("t20");
        this.t21=root.getChild("t21");
        this.MouthBottom=root.getChild("MouthBottom");
        this.ToungBase=root.getChild("ToungBase");
        this.MiddleTounge=root.getChild("MiddleTounge");
        this.EyeRight=root.getChild("EyeRight");
        this.EyeLeft=root.getChild("EyeLeft");
        this.MouthTop=root.getChild("MouthTop");
        this.Head=root.getChild("Head");
        this.FangRight=root.getChild("FangRight");
        this.FangLeft=root.getChild("FangLeft");
        this.ForkRight=root.getChild("ForkRight");
        this.ForkLeft=root.getChild("ForkLeft");
    }
    private void doseg(CreatureFrame state, ModelPart q0, ModelPart q1, float q2, float q3, float q4) {
        int pc;
        float hdos6 = 0;
        float hdos7 = 0;
        float hdos8 = 0;
        pc = 0;
        while (true) switch (pc) {
            case 0:
                hdos6 = 0.7853982F;
                hdos7 = 0.0F;
                q1.z = ((float)(((double)q0.z) + (((double)((float)Math.cos(((double)q0.yRot)))) * (9.0D * Math.abs(Math.cos(((double)q0.xRot)))))));
                q1.x = ((float)(((double)q0.x) + (((double)(((float)Math.sin(((double)q0.yRot))) * 9.0F)) * Math.abs(Math.cos(((double)q0.xRot))))));
                hdos7 = (((cos((((q4 * 1.3F) * this.wingspeed) - (hdos6 * q2))) * 3.1415927F) * 0.2F) * q3);
                hdos8 = cos((-(hdos6 * q2)));
                q1.yRot = ((hdos7 + hdos8) - (hdos8 * q3));
                return;
            default: return;
        }
    }
    @Override void animate(CreatureFrame state,float walk,float amplitude,float age,float yaw,float pitch) {
        int pc;
        float r9 = 0;
        float rt594 = 0;
        float rt598 = 0;
        float rt602 = 0;
        float rt764 = 0;
        float rt768 = 0;
        float rt772 = 0;
        float rt810 = 0;
        float rt814 = 0;
        float rt818 = 0;
        float rt835 = 0;
        pc = 0;
        while (true) switch (pc) {
            case 0:
                r9 = 0.0F;
                if (amplitude >= 0.0F) { pc = 47; continue; }
            case 45:
                amplitude = 0.0F;
            case 47:
                r9 = (((cos(((age * 1.3F) * this.wingspeed)) * 3.1415927F) * 0.1F) * amplitude);
                tBase.yRot = r9;
                doseg(state, tBase, t2, 2.0F, amplitude, age);
                doseg(state, t2, t3, 2.0F, amplitude, age);
                doseg(state, t3, t4, 3.0F, amplitude, age);
                doseg(state, t4, t5, 4.0F, amplitude, age);
                doseg(state, t5, t6, 5.0F, amplitude, age);
                doseg(state, t6, t7, 6.0F, amplitude, age);
                doseg(state, t7, t8, 7.0F, amplitude, age);
                doseg(state, t8, t9, 8.0F, amplitude, age);
                doseg(state, t9, t10, 9.0F, amplitude, age);
                doseg(state, t10, t11, 10.0F, amplitude, age);
                doseg(state, t11, t12, 11.0F, amplitude, age);
                doseg(state, t12, t13, 12.0F, amplitude, age);
                doseg(state, t13, t14, 13.0F, amplitude, age);
                doseg(state, t14, t15, 14.0F, amplitude, age);
                doseg(state, t15, t16, 15.0F, amplitude, age);
                doseg(state, t16, t17, 16.0F, amplitude, age);
                doseg(state, t17, t18, 17.0F, amplitude, age);
                doseg(state, t18, t19, 18.0F, amplitude, age);
                doseg(state, t19, t20, 19.0F, amplitude, age);
                doseg(state, t20, t21, 20.0F, amplitude, age);
                doseg(state, t21, TailTip, 21.0F, amplitude, age);
                if ((state.attacking ? 1 : 0) == 0) { pc = 612; continue; }
            case 442:
                r9 = ((cos(((age * 1.7F) * this.wingspeed)) * 3.1415927F) * 0.17F);
                MouthBottom.xRot = (0.65F + r9);
                r9 = ((cos(((age * 4.7F) * this.wingspeed)) * 3.1415927F) * 0.07F);
                ToungBase.xRot = (0.261F + r9);
                MiddleTounge.xRot = (0.174F + r9);
                ForkLeft.xRot = (0.087F + r9);
                ForkRight.xRot = (0.087F + r9);
                r9 = ((cos(((age * 1.5F) * this.wingspeed)) * 3.1415927F) * 0.05F);
                rt594 = r9;
                ForkRight.z = ForkRight.getInitialPose().z() + 16F * rt594;
                rt598 = rt594;
                ForkLeft.z = ForkLeft.getInitialPose().z() + 16F * rt598;
                rt602 = rt598;
                MiddleTounge.z = MiddleTounge.getInitialPose().z() + 16F * rt602;
                ToungBase.z = ToungBase.getInitialPose().z() + 16F * rt602;
                pc = 779; continue;
            case 612:
                r9 = ((cos(((age * 0.2F) * this.wingspeed)) * 3.1415927F) * 0.02F);
                MouthBottom.xRot = (0.45F + r9);
                r9 = ((cos(((age * 1.7F) * this.wingspeed)) * 3.1415927F) * 0.03F);
                ToungBase.xRot = (0.261F + r9);
                MiddleTounge.xRot = (0.174F + r9);
                ForkLeft.xRot = (0.087F + r9);
                ForkRight.xRot = (0.087F + r9);
                r9 = ((cos(((age * 0.5F) * this.wingspeed)) * 3.1415927F) * 0.05F);
                rt764 = r9;
                ForkRight.z = ForkRight.getInitialPose().z() + 16F * rt764;
                rt768 = rt764;
                ForkLeft.z = ForkLeft.getInitialPose().z() + 16F * rt768;
                rt772 = rt768;
                MiddleTounge.z = MiddleTounge.getInitialPose().z() + 16F * rt772;
                ToungBase.z = ToungBase.getInitialPose().z() + 16F * rt772;
            case 779:
                r9 = (((float)Math.toRadians(((double)yaw))) * 0.5F);
                rt810 = r9;
                EyeRight.yRot = rt810;
                rt814 = rt810;
                EyeLeft.yRot = rt814;
                rt818 = rt814;
                MouthTop.yRot = rt818;
                Head.yRot = rt818;
                rt835 = r9;
                FangRight.yRot = rt835;
                FangLeft.yRot = rt835;
                MouthBottom.yRot = r9;
                MouthBottom.z = (Head.z - (((float)Math.cos(((double)Head.yRot))) * 2.0F));
                MouthBottom.x = (Head.x - (((float)Math.sin(((double)Head.yRot))) * 2.0F));
                ToungBase.yRot = r9;
                MiddleTounge.yRot = r9;
                ForkLeft.yRot = (r9 - 0.436F);
                ForkRight.yRot = (r9 + 0.436F);
                return;
            default: return;
        }
    }
}