package port.orespawn;
import net.minecraft.client.model.geom.ModelPart;

/** Generated from the classic ModelMolenoid (OreSpawn 1.7.10). */
final class ClassicMolenoidPose extends CreaturePose {
    private final ModelPart body, shoulders, head1, head2, head3, nosestar1, nosestar2, nosestar3, larm, lhand, lclaw1, lclaw2, lclaw3, lclaw4, nosestar4, nosestar5, nosestar6, butt, tail, lleg, lfoot, ltoe1, ltoe2, ltoe3, ltoe4, rarm, rhand, rclaw1, rclaw2, rclaw3, rclaw4, rleg, rfoot, rtoe1, rtoe2, rtoe3, rtoe4;
    ClassicMolenoidPose(ModelPart root,float speed,float scale) {
        super(root,speed,scale);
        this.body=root.getChild("body");
        this.shoulders=root.getChild("shoulders");
        this.head1=root.getChild("head1");
        this.head2=root.getChild("head2");
        this.head3=root.getChild("head3");
        this.nosestar1=root.getChild("nosestar1");
        this.nosestar2=root.getChild("nosestar2");
        this.nosestar3=root.getChild("nosestar3");
        this.larm=root.getChild("larm");
        this.lhand=root.getChild("lhand");
        this.lclaw1=root.getChild("lclaw1");
        this.lclaw2=root.getChild("lclaw2");
        this.lclaw3=root.getChild("lclaw3");
        this.lclaw4=root.getChild("lclaw4");
        this.nosestar4=root.getChild("nosestar4");
        this.nosestar5=root.getChild("nosestar5");
        this.nosestar6=root.getChild("nosestar6");
        this.butt=root.getChild("butt");
        this.tail=root.getChild("tail");
        this.lleg=root.getChild("lleg");
        this.lfoot=root.getChild("lfoot");
        this.ltoe1=root.getChild("ltoe1");
        this.ltoe2=root.getChild("ltoe2");
        this.ltoe3=root.getChild("ltoe3");
        this.ltoe4=root.getChild("ltoe4");
        this.rarm=root.getChild("rarm");
        this.rhand=root.getChild("rhand");
        this.rclaw1=root.getChild("rclaw1");
        this.rclaw2=root.getChild("rclaw2");
        this.rclaw3=root.getChild("rclaw3");
        this.rclaw4=root.getChild("rclaw4");
        this.rleg=root.getChild("rleg");
        this.rfoot=root.getChild("rfoot");
        this.rtoe1=root.getChild("rtoe1");
        this.rtoe2=root.getChild("rtoe2");
        this.rtoe3=root.getChild("rtoe3");
        this.rtoe4=root.getChild("rtoe4");
    }
    @Override void animate(CreatureFrame state,float walk,float amplitude,float age,float yaw,float pitch) {
        int pc;
        float r9 = 0;
        pc = 0;
        while (true) switch (pc) {
            case 0:
                r9 = 0.0F;
                if ((state.attacking ? 1 : 0) == 0) { pc = 71; continue; }
            case 47:
                r9 = ((cos(((age * 1.7F) * this.wingspeed)) * 3.1415927F) * 0.25F);
                pc = 107; continue;
            case 71:
                if (amplitude <= 0.1F) { pc = 104; continue; }
            case 78:
                r9 = (((cos(((age * 1.3F) * this.wingspeed)) * 3.1415927F) * 0.25F) * amplitude);
                pc = 107; continue;
            case 104:
                r9 = 0.0F;
            case 107:
                larm.yRot = (r9 + 0.628F);
                lhand.z = (larm.z - (((float)Math.sin(((double)larm.yRot))) * 15.0F));
                lhand.x = (larm.x + (((float)Math.cos(((double)larm.yRot))) * 15.0F));
                lhand.yRot = (r9 * 1.25F);
                lclaw1.z = (lhand.z - (((float)Math.sin(((double)lhand.yRot))) * 10.0F));
                lclaw1.x = (lhand.x + (((float)Math.cos(((double)lhand.yRot))) * 10.0F));
                lclaw1.yRot = ((r9 * 1.5F) - 0.174F);
                lclaw2.z = lclaw1.z;
                lclaw2.x = lclaw1.x;
                lclaw2.yRot = lclaw1.yRot;
                lclaw3.z = lclaw1.z;
                lclaw3.x = lclaw1.x;
                lclaw3.yRot = lclaw1.yRot;
                lclaw4.z = lclaw1.z;
                lclaw4.x = lclaw1.x;
                lclaw4.yRot = lclaw1.yRot;
                rarm.yRot = (r9 - 0.628F);
                rhand.z = (rarm.z + (((float)Math.sin(((double)rarm.yRot))) * 15.0F));
                rhand.x = (rarm.x - (((float)Math.cos(((double)rarm.yRot))) * 15.0F));
                rhand.yRot = (r9 * 1.25F);
                rclaw1.z = (rhand.z + (((float)Math.sin(((double)rhand.yRot))) * 10.0F));
                rclaw1.x = (rhand.x - (((float)Math.cos(((double)rhand.yRot))) * 10.0F));
                rclaw1.yRot = ((r9 * 1.5F) + 0.174F);
                rclaw2.z = rclaw1.z;
                rclaw2.x = rclaw1.x;
                rclaw2.yRot = rclaw1.yRot;
                rclaw3.z = rclaw1.z;
                rclaw3.x = rclaw1.x;
                rclaw3.yRot = rclaw1.yRot;
                rclaw4.z = rclaw1.z;
                rclaw4.x = rclaw1.x;
                rclaw4.yRot = rclaw1.yRot;
                if (amplitude <= 0.1F) { pc = 716; continue; }
            case 690:
                r9 = (((cos(((age * 1.3F) * this.wingspeed)) * 3.1415927F) * 0.25F) * amplitude);
                pc = 719; continue;
            case 716:
                r9 = 0.0F;
            case 719:
                lleg.yRot = ((-r9) + 0.628F);
                lfoot.z = (lleg.z - (((float)Math.sin(((double)lleg.yRot))) * 15.0F));
                lfoot.x = (lleg.x + (((float)Math.cos(((double)lleg.yRot))) * 15.0F));
                lfoot.yRot = ((-r9) * 1.25F);
                ltoe1.z = (lfoot.z - (((float)Math.sin(((double)lfoot.yRot))) * 10.0F));
                ltoe1.x = (lfoot.x + (((float)Math.cos(((double)lfoot.yRot))) * 10.0F));
                ltoe1.yRot = (((-r9) * 1.5F) - 0.261F);
                ltoe2.z = ltoe1.z;
                ltoe2.x = ltoe1.x;
                ltoe2.yRot = ltoe1.yRot;
                ltoe3.z = ltoe1.z;
                ltoe3.x = ltoe1.x;
                ltoe3.yRot = ltoe1.yRot;
                ltoe4.z = ltoe1.z;
                ltoe4.x = ltoe1.x;
                ltoe4.yRot = ltoe1.yRot;
                rleg.yRot = ((-r9) - 0.628F);
                rfoot.z = (rleg.z + (((float)Math.sin(((double)rleg.yRot))) * 15.0F));
                rfoot.x = (rleg.x - (((float)Math.cos(((double)rleg.yRot))) * 15.0F));
                rfoot.yRot = ((-r9) * 1.25F);
                rtoe1.z = (rfoot.z + (((float)Math.sin(((double)rfoot.yRot))) * 10.0F));
                rtoe1.x = (rfoot.x - (((float)Math.cos(((double)rfoot.yRot))) * 10.0F));
                rtoe1.yRot = (((-r9) * 1.5F) + 0.261F);
                rtoe2.z = rtoe1.z;
                rtoe2.x = rtoe1.x;
                rtoe2.yRot = rtoe1.yRot;
                rtoe3.z = rtoe1.z;
                rtoe3.x = rtoe1.x;
                rtoe3.yRot = rtoe1.yRot;
                rtoe4.z = rtoe1.z;
                rtoe4.x = rtoe1.x;
                rtoe4.yRot = rtoe1.yRot;
                r9 = (cos(((age * 0.1F) * this.wingspeed)) * 3.1415927F);
                nosestar1.zRot = r9;
                nosestar2.zRot = (r9 + 0.523F);
                nosestar3.zRot = (r9 + 1.047F);
                nosestar4.zRot = (r9 + 1.57F);
                nosestar5.zRot = (r9 - 1.047F);
                nosestar6.zRot = (r9 - 0.523F);
                return;
            default: return;
        }
    }
}