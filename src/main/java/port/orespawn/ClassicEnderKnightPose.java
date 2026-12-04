package port.orespawn;
import net.minecraft.client.model.geom.ModelPart;

/** Generated from the classic ModelEnderKnight (OreSpawn 1.7.10). */
final class ClassicEnderKnightPose extends CreaturePose {
    private final ModelPart rleg1, rleg3, pelvis, spine1, spine2, spine3, neck, rleg2, rhip, rib4, rib3, rib2, rib1, rfoot1, rfoot3, rcollar, lcollar, lleg3, lleg2, lhip, lleg1, rfoot4, rfoot2, cape2, cape1, lfoot1, lfoot3, lfoot2, lfoot4, head, lshoulder, rshoulder, rarm3, rarm2, rarm1, larm3, larm2, larm1, blade, handle;
    ClassicEnderKnightPose(ModelPart root,float speed,float scale) {
        super(root,speed,scale);
        this.rleg1=root.getChild("rleg1");
        this.rleg3=root.getChild("rleg3");
        this.pelvis=root.getChild("pelvis");
        this.spine1=root.getChild("spine1");
        this.spine2=root.getChild("spine2");
        this.spine3=root.getChild("spine3");
        this.neck=root.getChild("neck");
        this.rleg2=root.getChild("rleg2");
        this.rhip=root.getChild("rhip");
        this.rib4=root.getChild("rib4");
        this.rib3=root.getChild("rib3");
        this.rib2=root.getChild("rib2");
        this.rib1=root.getChild("rib1");
        this.rfoot1=root.getChild("rfoot1");
        this.rfoot3=root.getChild("rfoot3");
        this.rcollar=root.getChild("rcollar");
        this.lcollar=root.getChild("lcollar");
        this.lleg3=root.getChild("lleg3");
        this.lleg2=root.getChild("lleg2");
        this.lhip=root.getChild("lhip");
        this.lleg1=root.getChild("lleg1");
        this.rfoot4=root.getChild("rfoot4");
        this.rfoot2=root.getChild("rfoot2");
        this.cape2=root.getChild("cape2");
        this.cape1=root.getChild("cape1");
        this.lfoot1=root.getChild("lfoot1");
        this.lfoot3=root.getChild("lfoot3");
        this.lfoot2=root.getChild("lfoot2");
        this.lfoot4=root.getChild("lfoot4");
        this.head=root.getChild("head");
        this.lshoulder=root.getChild("lshoulder");
        this.rshoulder=root.getChild("rshoulder");
        this.rarm3=root.getChild("rarm3");
        this.rarm2=root.getChild("rarm2");
        this.rarm1=root.getChild("rarm1");
        this.larm3=root.getChild("larm3");
        this.larm2=root.getChild("larm2");
        this.larm1=root.getChild("larm1");
        this.blade=root.getChild("blade");
        this.handle=root.getChild("handle");
    }
    @Override void animate(CreatureFrame state,float walk,float amplitude,float age,float yaw,float pitch) {
        int pc;
        float r9 = 0;
        float rt447 = 0;
        float rt554 = 0;
        float rt724 = 0;
        float rt764 = 0;
        pc = 0;
        while (true) switch (pc) {
            case 0:
                r9 = 0.0F;
                if (((double)amplitude) <= 0.1D) { pc = 74; continue; }
            case 48:
                r9 = (((cos(((age * 1.3F) * this.wingspeed)) * 3.1415927F) * 0.25F) * amplitude);
                pc = 77; continue;
            case 74:
                r9 = 0.0F;
            case 77:
                lfoot1.xRot = r9;
                lfoot2.xRot = (0.6F + r9);
                lfoot3.xRot = r9;
                lfoot4.xRot = r9;
                lleg1.xRot = r9;
                lleg2.xRot = (-0.1F + r9);
                lleg3.xRot = (-0.1F + r9);
                rfoot1.xRot = (-r9);
                rfoot2.xRot = (0.6F - r9);
                rfoot3.xRot = (-r9);
                rfoot4.xRot = (-r9);
                rleg1.xRot = (-r9);
                rleg2.xRot = (-0.1F - r9);
                rleg3.xRot = (-0.1F - r9);
                cape2.zRot = (r9 / 4.0F);
                r9 = ((cos(((age * 0.7F) * this.wingspeed)) * 3.1415927F) * 0.02F);
                cape2.xRot = r9;
                head.yRot = (((float)Math.toRadians(((double)yaw))) * 0.45F);
                if (head.yRot <= 0.45F) { pc = 306; continue; }
            case 297:
                head.yRot = 0.45F;
            case 306:
                if (head.yRot >= -0.45F) { pc = 328; continue; }
            case 319:
                head.yRot = -0.45F;
            case 328:
                r9 = ((cos(((age * 2.7F) * this.wingspeed)) * 3.1415927F) * 0.3F);
                if (!(state.attacking)) { pc = 457; continue; }
            case 357:
                larm2.xRot = (-1.2F + r9);
                larm3.xRot = (-1.2F + r9);
                rarm2.xRot = (-1.2F + r9);
                rarm3.xRot = (-1.2F + r9);
                larm1.xRot = (-1.8F + r9);
                rarm1.xRot = (-1.8F + r9);
                rt447 = (0.5F + ((r9 * 3.0F) / 2.0F));
                handle.xRot = rt447;
                blade.xRot = rt447;
                pc = 561; continue;
            case 457:
                larm2.xRot = -0.5F;
                larm3.xRot = -0.5F;
                larm1.zRot = 0.0F;
                larm1.yRot = 1.0F;
                larm1.xRot = -1.0F;
                rarm2.xRot = -0.5F;
                rarm3.xRot = -0.5F;
                rarm1.zRot = 0.0F;
                rarm1.yRot = -1.0F;
                rarm1.xRot = -1.0F;
                rt554 = 0.35F;
                handle.xRot = rt554;
                blade.xRot = rt554;
            case 561:
                larm1.y = ((float)(((double)larm2.y) + (Math.cos(((double)larm2.xRot)) * 10.0D)));
                larm1.z = ((float)(((double)larm2.z) + (Math.sin(((double)larm2.xRot)) * 10.0D)));
                rarm1.y = ((float)(((double)rarm2.y) + (Math.cos(((double)rarm2.xRot)) * 10.0D)));
                rarm1.z = ((float)(((double)rarm2.z) + (Math.sin(((double)rarm2.xRot)) * 10.0D)));
                rt724 = (((float)(((double)rarm1.y) + (Math.cos(((double)rarm1.xRot)) * 7.0D))) + 1.0F);
                handle.y = rt724;
                blade.y = rt724;
                rt764 = ((float)(((double)rarm1.z) + (Math.sin(((double)rarm1.xRot)) * 7.0D)));
                handle.z = rt764;
                blade.z = rt764;
                return;
            default: return;
        }
    }
}