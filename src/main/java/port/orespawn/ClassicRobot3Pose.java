package port.orespawn;
import net.minecraft.client.model.geom.ModelPart;

/** Generated from the classic ModelRobot3 (OreSpawn 1.7.10). */
final class ClassicRobot3Pose extends CreaturePose {
    private final ModelPart rleg1, lleg1, rleg2, lleg2, hips, waist1, waist2, body3, lazer, body2, body1, body4, waist3, larm3, rarm3, larm2, rarm2, larm1, rarm1;
    ClassicRobot3Pose(ModelPart root,float speed,float scale) {
        super(root,speed,scale);
        this.rleg1=root.getChild("rleg1");
        this.lleg1=root.getChild("lleg1");
        this.rleg2=root.getChild("rleg2");
        this.lleg2=root.getChild("lleg2");
        this.hips=root.getChild("hips");
        this.waist1=root.getChild("waist1");
        this.waist2=root.getChild("waist2");
        this.body3=root.getChild("body3");
        this.lazer=root.getChild("lazer");
        this.body2=root.getChild("body2");
        this.body1=root.getChild("body1");
        this.body4=root.getChild("body4");
        this.waist3=root.getChild("waist3");
        this.larm3=root.getChild("larm3");
        this.rarm3=root.getChild("rarm3");
        this.larm2=root.getChild("larm2");
        this.rarm2=root.getChild("rarm2");
        this.larm1=root.getChild("larm1");
        this.rarm1=root.getChild("rarm1");
    }
    @Override void animate(CreatureFrame state,float walk,float amplitude,float age,float yaw,float pitch) {
        int pc;
        float r10 = 0;
        float r11 = 0;
        pc = 0;
        while (true) switch (pc) {
            case 0:
                r10 = 0.0F;
                r11 = 0.0F;
                if (((double)amplitude) <= 0.1D) { pc = 80; continue; }
            case 54:
                r10 = (((cos(((age * 0.55F) * this.wingspeed)) * 3.1415927F) * 0.12F) * amplitude);
                pc = 83; continue;
            case 80:
                r10 = 0.0F;
            case 83:
                lleg1.xRot = r10;
                lleg2.xRot = r10;
                rleg1.xRot = (-r10);
                rleg2.xRot = (-r10);
                lazer.yRot = ((float)Math.toRadians((((double)yaw) / 2.0D)));
                r10 = ((cos(((age * 1.0F) * this.wingspeed)) * 3.1415927F) * 0.15F);
                r11 = ((cos((((age + 0.3F) * 1.0F) * this.wingspeed)) * 3.1415927F) * 0.15F);
                if (r11 <= 0.0F) { pc = 223; continue; }
            case 196:
                if (r10 >= 0.0F) { pc = 223; continue; }
            case 203:
                state.ri1 = 0;
                if ((state.attacking ? 1 : 0) == 0) { pc = 223; continue; }
            case 217:
                state.ri1 = 1;
            case 223:
                if (state.ri1 != 0) { pc = 234; continue; }
            case 231:
                r10 = 0.0F;
            case 234:
                rarm1.xRot = (r10 - 1.0F);
                rarm2.xRot = (r10 + 1.0F);
                rarm3.xRot = (r10 + 1.0F);
                larm1.xRot = (r10 - 1.0F);
                larm2.xRot = (r10 + 1.0F);
                larm3.xRot = (r10 + 1.0F);
                return;
            default: return;
        }
    }
}