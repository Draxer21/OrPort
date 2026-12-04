package port.orespawn;
import net.minecraft.client.model.geom.ModelPart;

/** Generated from the classic ModelRobot2 (OreSpawn 1.7.10). */
final class ClassicRobot2Pose extends CreaturePose {
    private final ModelPart rleg1, rleg2, Shape3, lleg2, lleg1, Shape6, Shape7, Shape8, rarm3, rarm2, rarm1, larm3, larm2, larm1, head;
    ClassicRobot2Pose(ModelPart root,float speed,float scale) {
        super(root,speed,scale);
        this.rleg1=root.getChild("rleg1");
        this.rleg2=root.getChild("rleg2");
        this.Shape3=root.getChild("Shape3");
        this.lleg2=root.getChild("lleg2");
        this.lleg1=root.getChild("lleg1");
        this.Shape6=root.getChild("Shape6");
        this.Shape7=root.getChild("Shape7");
        this.Shape8=root.getChild("Shape8");
        this.rarm3=root.getChild("rarm3");
        this.rarm2=root.getChild("rarm2");
        this.rarm1=root.getChild("rarm1");
        this.larm3=root.getChild("larm3");
        this.larm2=root.getChild("larm2");
        this.larm1=root.getChild("larm1");
        this.head=root.getChild("head");
    }
    @Override void animate(CreatureFrame state,float walk,float amplitude,float age,float yaw,float pitch) {
        int pc;
        float r10 = 0;
        float r11 = 0;
        pc = 0;
        while (true) switch (pc) {
            case 0:
                if (((double)amplitude) <= 0.1D) { pc = 74; continue; }
            case 48:
                r10 = (((cos(((age * 0.3F) * this.wingspeed)) * 3.1415927F) * 0.12F) * amplitude);
                pc = 77; continue;
            case 74:
                r10 = 0.0F;
            case 77:
                lleg1.xRot = r10;
                lleg2.xRot = r10;
                rleg1.xRot = (-r10);
                rleg2.xRot = (-r10);
                head.yRot = ((float)Math.toRadians(((double)yaw)));
                r10 = sin(((float)Math.toRadians(((double)((age * 20.0F) * this.wingspeed)))));
                r11 = sin(((float)Math.toRadians(((double)(((age * 20.0F) * this.wingspeed) + 1.5F)))));
                if (r11 <= 0.0F) { pc = 244; continue; }
            case 186:
                if (r10 >= 0.0F) { pc = 244; continue; }
            case 193:
                state.ri1 = 0;
                if ((state.attacking ? 1 : 0) != 0) { pc = 216; continue; }
            case 207:
                state.ri1 = 0;
                pc = 244; continue;
            case 216:
                if (state.ri1 != 0) { pc = 244; continue; }
            case 224:
                state.ri1 = state.random.nextInt(4);
                pc = 216; continue;
            case 244:
                r10 = ((float)Math.toRadians(((double)((age * 20.0F) * this.wingspeed))));
                if (state.ri1 == 1) { pc = 279; continue; }
            case 270:
                if (state.ri1 != 3) { pc = 309; continue; }
            case 279:
                rarm1.xRot = r10;
                rarm2.xRot = r10;
                rarm3.xRot = r10;
                pc = 333; continue;
            case 309:
                rarm1.xRot = 0.0F;
                rarm2.xRot = 0.0F;
                rarm3.xRot = 0.0F;
            case 333:
                if (state.ri1 == 2) { pc = 351; continue; }
            case 342:
                if (state.ri1 != 3) { pc = 381; continue; }
            case 351:
                larm1.xRot = r10;
                larm2.xRot = r10;
                larm3.xRot = r10;
                pc = 405; continue;
            case 381:
                larm1.xRot = 0.0F;
                larm2.xRot = 0.0F;
                larm3.xRot = 0.0F;
            case 405:
                return;
            default: return;
        }
    }
}