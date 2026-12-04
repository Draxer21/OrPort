package port.orespawn;
import net.minecraft.client.model.geom.ModelPart;

/** Generated from the classic ModelEnderReaper (OreSpawn 1.7.10). */
final class ClassicEnderReaperPose extends CreaturePose {
    private final ModelPart rwing1, lwing1, Shape3, Shape4, Shape5, Shape6, Shape7, Shape8, Shape9, Shape10, Shape11, Shape12, Shape13, Shape14, Shape15, Shape16, Shape17, Shape18, Shape19, Shape20, Shape21, Shape22, Shape23, Shape24, Shape25, Shape26, Shape27, Shape28, Shape29, Shape30, Shape31, Shape32, Shape33, Shape34, Shape35, Shape36, Shape37, Shape38, Shape39, Shape40, Shape41, Shape42, Shape43, Shape44, Shape45, Shape46, Shape47, Shape48, Shape49, rarm2, rarm3, relbow, rarm1, Shape54, larm3, larm2, lelbow, larm1, scythe1, scythe2, scythe3, head, lwing3, lwing2, rwing3, rwing2;
    ClassicEnderReaperPose(ModelPart root,float speed,float scale) {
        super(root,speed,scale);
        this.rwing1=root.getChild("rwing1");
        this.lwing1=root.getChild("lwing1");
        this.Shape3=root.getChild("Shape3");
        this.Shape4=root.getChild("Shape4");
        this.Shape5=root.getChild("Shape5");
        this.Shape6=root.getChild("Shape6");
        this.Shape7=root.getChild("Shape7");
        this.Shape8=root.getChild("Shape8");
        this.Shape9=root.getChild("Shape9");
        this.Shape10=root.getChild("Shape10");
        this.Shape11=root.getChild("Shape11");
        this.Shape12=root.getChild("Shape12");
        this.Shape13=root.getChild("Shape13");
        this.Shape14=root.getChild("Shape14");
        this.Shape15=root.getChild("Shape15");
        this.Shape16=root.getChild("Shape16");
        this.Shape17=root.getChild("Shape17");
        this.Shape18=root.getChild("Shape18");
        this.Shape19=root.getChild("Shape19");
        this.Shape20=root.getChild("Shape20");
        this.Shape21=root.getChild("Shape21");
        this.Shape22=root.getChild("Shape22");
        this.Shape23=root.getChild("Shape23");
        this.Shape24=root.getChild("Shape24");
        this.Shape25=root.getChild("Shape25");
        this.Shape26=root.getChild("Shape26");
        this.Shape27=root.getChild("Shape27");
        this.Shape28=root.getChild("Shape28");
        this.Shape29=root.getChild("Shape29");
        this.Shape30=root.getChild("Shape30");
        this.Shape31=root.getChild("Shape31");
        this.Shape32=root.getChild("Shape32");
        this.Shape33=root.getChild("Shape33");
        this.Shape34=root.getChild("Shape34");
        this.Shape35=root.getChild("Shape35");
        this.Shape36=root.getChild("Shape36");
        this.Shape37=root.getChild("Shape37");
        this.Shape38=root.getChild("Shape38");
        this.Shape39=root.getChild("Shape39");
        this.Shape40=root.getChild("Shape40");
        this.Shape41=root.getChild("Shape41");
        this.Shape42=root.getChild("Shape42");
        this.Shape43=root.getChild("Shape43");
        this.Shape44=root.getChild("Shape44");
        this.Shape45=root.getChild("Shape45");
        this.Shape46=root.getChild("Shape46");
        this.Shape47=root.getChild("Shape47");
        this.Shape48=root.getChild("Shape48");
        this.Shape49=root.getChild("Shape49");
        this.rarm2=root.getChild("rarm2");
        this.rarm3=root.getChild("rarm3");
        this.relbow=root.getChild("relbow");
        this.rarm1=root.getChild("rarm1");
        this.Shape54=root.getChild("Shape54");
        this.larm3=root.getChild("larm3");
        this.larm2=root.getChild("larm2");
        this.lelbow=root.getChild("lelbow");
        this.larm1=root.getChild("larm1");
        this.scythe1=root.getChild("scythe1");
        this.scythe2=root.getChild("scythe2");
        this.scythe3=root.getChild("scythe3");
        this.head=root.getChild("head");
        this.lwing3=root.getChild("lwing3");
        this.lwing2=root.getChild("lwing2");
        this.rwing3=root.getChild("rwing3");
        this.rwing2=root.getChild("rwing2");
    }
    @Override void animate(CreatureFrame state,float walk,float amplitude,float age,float yaw,float pitch) {
        int pc;
        float r9 = 0;
        float rt103 = 0;
        float rt158 = 0;
        float rt162 = 0;
        float rt275 = 0;
        float rt279 = 0;
        float rt303 = 0;
        float rt307 = 0;
        float rt99 = 0;
        pc = 0;
        while (true) switch (pc) {
            case 0:
                r9 = 0.0F;
                if (((double)amplitude) <= 0.1D) { pc = 77; continue; }
            case 48:
                r9 = (((cos(((age * 1.3F) * this.wingspeed)) * 3.1415927F) * 0.25F) * amplitude);
                pc = 80; continue;
            case 77:
                r9 = 0.0F;
            case 80:
                rt99 = (1.0F - Math.abs(r9));
                scythe1.zRot = rt99;
                rt103 = rt99;
                scythe2.zRot = rt103;
                scythe3.zRot = rt103;
                if (!(state.attacking)) { pc = 216; continue; }
            case 118:
                r9 = ((cos(((age * 1.9F) * this.wingspeed)) * 3.1415927F) * 0.25F);
                rt158 = (1.0F + r9);
                scythe1.zRot = rt158;
                rt162 = rt158;
                scythe2.zRot = rt162;
                scythe3.zRot = rt162;
                larm1.xRot = -0.436F;
                larm1.yRot = -0.488F;
                r9 = ((cos(((age * 2.7F) * this.wingspeed)) * 3.1415927F) * 0.3F);
                pc = 258; continue;
            case 216:
                larm1.xRot = -2.436F;
                larm1.yRot = 1.0F;
                r9 = ((cos(((age * 0.7F) * this.wingspeed)) * 3.1415927F) * 0.06F);
            case 258:
                rt275 = (0.785F + r9);
                lwing3.yRot = rt275;
                rt279 = rt275;
                lwing2.yRot = rt279;
                lwing1.yRot = rt279;
                rt303 = (-0.785F - r9);
                rwing3.yRot = rt303;
                rt307 = rt303;
                rwing2.yRot = rt307;
                rwing1.yRot = rt307;
                head.yRot = (((float)Math.toRadians(((double)yaw))) * 0.45F);
                if (head.yRot <= 0.45F) { pc = 356; continue; }
            case 346:
                head.yRot = 0.45F;
            case 356:
                if (head.yRot >= -0.45F) { pc = 380; continue; }
            case 370:
                head.yRot = -0.45F;
            case 380:
                return;
            default: return;
        }
    }
}