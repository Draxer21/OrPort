package port.orespawn;
import net.minecraft.client.model.geom.ModelPart;

/** Generated from the classic ModelLeafMonster (OreSpawn 1.7.10). */
final class ClassicLeafMonsterPose extends CreaturePose {
    private final ModelPart body, larm, rarm, lleg, rleg;
    ClassicLeafMonsterPose(ModelPart root,float speed,float scale) {
        super(root,speed,scale);
        this.body=root.getChild("body");
        this.larm=root.getChild("larm");
        this.rarm=root.getChild("rarm");
        this.lleg=root.getChild("lleg");
        this.rleg=root.getChild("rleg");
    }
    @Override void animate(CreatureFrame state,float walk,float amplitude,float age,float yaw,float pitch) {
        int pc;
        float r8 = 0;
        pc = 0;
        while (true) switch (pc) {
            case 0:
                if ((state.attacking ? 1 : 0) != 0) { pc = 122; continue; }
            case 44:
                body.y = 16.0F;
                rarm.y = 8.0F;
                larm.y = 8.0F;
                rarm.yRot = 0.0F;
                larm.yRot = 0.0F;
                rarm.xRot = 0.0F;
                larm.xRot = 0.0F;
                lleg.xRot = 0.0F;
                rleg.xRot = 0.0F;
                pc = 267; continue;
            case 122:
                body.y = 0.0F;
                rarm.y = -8.0F;
                larm.y = -8.0F;
                if (((double)amplitude) <= 0.1D) { pc = 178; continue; }
            case 157:
                r8 = (((cos((age * 0.95F)) * 3.1415927F) * 0.25F) * amplitude);
                pc = 181; continue;
            case 178:
                r8 = 0.0F;
            case 181:
                lleg.xRot = r8;
                rleg.xRot = (-r8);
                r8 = ((cos((age * 0.7F)) * 3.1415927F) * 0.55F);
                rarm.yRot = (-Math.abs(r8));
                larm.yRot = Math.abs(r8);
                rarm.xRot = (-Math.abs(r8));
                larm.xRot = (-Math.abs(r8));
            case 267:
                return;
            default: return;
        }
    }
}