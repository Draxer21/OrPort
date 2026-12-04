package port.orespawn;
import net.minecraft.client.model.geom.ModelPart;

/** Generated from the classic ModelRobot4 (OreSpawn 1.7.10). */
final class ClassicRobot4Pose extends CreaturePose {
    private final ModelPart leftfootfront, leftfootbase, leftfootback, leftfoottip, leftshin, leftcalf, leftkneegaurd, leftthigh, rightfootfront, rightfoottip, rightfootbase, rightfootback, rightshin, rightcalf, rightkneegaurd, rightthigh, hips, stomach, chest, neck, head, righttopspinebase, lefttopspinebase, righttopspinetip, lefttopspinetip, middlerightspinebase, middleleftspinebase, middleleftspinetip, middlerightspinetip, torso, rightsholder, leftsholder, rightsholdergaurd, sheildbase, sheildtip, rightupperarm, rightlowerarm, sheildend, leftupperarm, sholdergaurdtip, cannonbase, cannonend, leftcannonpiece, topcannonpiece, rightcannonpiece, bottomcannonpiece, glowycannonbit1, glowycannonbit2, glowycannonbit3, glowycannonbit4, glowycannonbit5, cannonammo, lowerrightspinebase, lowerleftspinebase, lowerrightspinetip, lowerleftspinetip;
    ClassicRobot4Pose(ModelPart root,float speed,float scale) {
        super(root,speed,scale);
        this.leftfootfront=root.getChild("leftfootfront");
        this.leftfootbase=root.getChild("leftfootbase");
        this.leftfootback=root.getChild("leftfootback");
        this.leftfoottip=root.getChild("leftfoottip");
        this.leftshin=root.getChild("leftshin");
        this.leftcalf=root.getChild("leftcalf");
        this.leftkneegaurd=root.getChild("leftkneegaurd");
        this.leftthigh=root.getChild("leftthigh");
        this.rightfootfront=root.getChild("rightfootfront");
        this.rightfoottip=root.getChild("rightfoottip");
        this.rightfootbase=root.getChild("rightfootbase");
        this.rightfootback=root.getChild("rightfootback");
        this.rightshin=root.getChild("rightshin");
        this.rightcalf=root.getChild("rightcalf");
        this.rightkneegaurd=root.getChild("rightkneegaurd");
        this.rightthigh=root.getChild("rightthigh");
        this.hips=root.getChild("hips");
        this.stomach=root.getChild("stomach");
        this.chest=root.getChild("chest");
        this.neck=root.getChild("neck");
        this.head=root.getChild("head");
        this.righttopspinebase=root.getChild("righttopspinebase");
        this.lefttopspinebase=root.getChild("lefttopspinebase");
        this.righttopspinetip=root.getChild("righttopspinetip");
        this.lefttopspinetip=root.getChild("lefttopspinetip");
        this.middlerightspinebase=root.getChild("middlerightspinebase");
        this.middleleftspinebase=root.getChild("middleleftspinebase");
        this.middleleftspinetip=root.getChild("middleleftspinetip");
        this.middlerightspinetip=root.getChild("middlerightspinetip");
        this.torso=root.getChild("torso");
        this.rightsholder=root.getChild("rightsholder");
        this.leftsholder=root.getChild("leftsholder");
        this.rightsholdergaurd=root.getChild("rightsholdergaurd");
        this.sheildbase=root.getChild("sheildbase");
        this.sheildtip=root.getChild("sheildtip");
        this.rightupperarm=root.getChild("rightupperarm");
        this.rightlowerarm=root.getChild("rightlowerarm");
        this.sheildend=root.getChild("sheildend");
        this.leftupperarm=root.getChild("leftupperarm");
        this.sholdergaurdtip=root.getChild("sholdergaurdtip");
        this.cannonbase=root.getChild("cannonbase");
        this.cannonend=root.getChild("cannonend");
        this.leftcannonpiece=root.getChild("leftcannonpiece");
        this.topcannonpiece=root.getChild("topcannonpiece");
        this.rightcannonpiece=root.getChild("rightcannonpiece");
        this.bottomcannonpiece=root.getChild("bottomcannonpiece");
        this.glowycannonbit1=root.getChild("glowycannonbit1");
        this.glowycannonbit2=root.getChild("glowycannonbit2");
        this.glowycannonbit3=root.getChild("glowycannonbit3");
        this.glowycannonbit4=root.getChild("glowycannonbit4");
        this.glowycannonbit5=root.getChild("glowycannonbit5");
        this.cannonammo=root.getChild("cannonammo");
        this.lowerrightspinebase=root.getChild("lowerrightspinebase");
        this.lowerleftspinebase=root.getChild("lowerleftspinebase");
        this.lowerrightspinetip=root.getChild("lowerrightspinetip");
        this.lowerleftspinetip=root.getChild("lowerleftspinetip");
    }
    @Override void animate(CreatureFrame state,float walk,float amplitude,float age,float yaw,float pitch) {
        int pc;
        float r10 = 0;
        float r11 = 0;
        double r12 = 0;
        double r14 = 0;
        float r9 = 0;
        pc = 0;
        while (true) switch (pc) {
            case 0:
                r9 = 0.0F;
                r10 = 0.0F;
                if (((double)amplitude) <= 0.1D) { pc = 79; continue; }
            case 51:
                r9 = (((cos(((age * 0.5F) * this.wingspeed)) * 3.1415927F) * 0.15F) * amplitude);
                pc = 82; continue;
            case 79:
                r9 = 0.0F;
            case 82:
                leftfootfront.xRot = r9;
                leftfootbase.xRot = r9;
                leftfootback.xRot = r9;
                leftfoottip.xRot = r9;
                leftshin.xRot = r9;
                leftcalf.xRot = (r9 + 0.175F);
                leftkneegaurd.xRot = (r9 + 0.63F);
                leftthigh.xRot = (r9 - 0.175F);
                rightfootfront.xRot = (-r9);
                rightfoottip.xRot = (-r9);
                rightfootbase.xRot = (-r9);
                rightfootback.xRot = (-r9);
                rightshin.xRot = (-r9);
                rightcalf.xRot = ((-r9) + 0.175F);
                rightkneegaurd.xRot = ((-r9) + 0.63F);
                rightthigh.xRot = ((-r9) - 0.175F);
                head.yRot = ((float)Math.toRadians((((double)yaw) / 1.5D)));
                r11 = 0.7853982F;
                if ((state.attacking ? 1 : 0) == 0) { pc = 334; continue; }
            case 289:
                r9 = (cos(((((float)Math.toRadians(((double)(age % 360.0F)))) * this.wingspeed) * 6.0F)) * r11);
                r9 = Math.abs(r9);
                r9 = (r9 + 0.75F);
                pc = 337; continue;
            case 334:
                r9 = 0.0F;
            case 337:
                if (((double)r9) <= (((double)r11) / 3.0D)) { pc = 360; continue; }
            case 351:
                pc = 366; continue;
            case 360:
            case 366:
                rightsholder.xRot = (-r9);
                rightsholdergaurd.xRot = ((-r9) - 0.21F);
                sheildbase.xRot = ((-r9) + 1.047F);
                sheildtip.xRot = ((-r9) + 1.047F);
                rightupperarm.xRot = ((-r9) - 0.21F);
                rightlowerarm.xRot = ((-r9) + 1.047F);
                sheildend.xRot = ((-r9) + 1.04F);
                sholdergaurdtip.xRot = ((-r9) - 0.21F);
                if ((state.attacking ? 1 : 0) == 0) { pc = 490; continue; }
            case 482:
                r9 = 0.85F;
                pc = 493; continue;
            case 490:
                r9 = 0.0F;
            case 493:
                leftsholder.xRot = (-r9);
                leftupperarm.xRot = ((-r9) - 0.21F);
                cannonbase.xRot = ((-r9) - 0.7F);
                cannonend.xRot = ((-r9) - 0.7F);
                leftcannonpiece.xRot = ((-r9) - 0.7F);
                topcannonpiece.xRot = ((-r9) - 0.7F);
                rightcannonpiece.xRot = ((-r9) - 0.7F);
                bottomcannonpiece.xRot = ((-r9) - 0.7F);
                glowycannonbit1.xRot = ((-r9) + 0.17F);
                glowycannonbit2.xRot = ((-r9) + 0.17F);
                glowycannonbit3.xRot = ((-r9) + 0.08F);
                glowycannonbit4.xRot = ((-r9) + 0.08F);
                glowycannonbit5.xRot = (-r9);
                cannonammo.xRot = ((-r9) - 0.7F);
                r12 = ((double)((float)(((double)leftsholder.y) + (Math.cos(((double)leftupperarm.xRot)) * 14.0D))));
                r14 = ((double)((float)(((double)leftsholder.z) + (Math.sin(((double)leftupperarm.xRot)) * 14.0D))));
                cannonbase.y = ((float)r12);
                cannonbase.z = ((float)r14);
                cannonend.y = ((float)r12);
                cannonend.z = ((float)r14);
                leftcannonpiece.y = ((float)r12);
                leftcannonpiece.z = ((float)r14);
                topcannonpiece.y = ((float)r12);
                topcannonpiece.z = ((float)r14);
                rightcannonpiece.y = ((float)r12);
                rightcannonpiece.z = ((float)r14);
                bottomcannonpiece.y = ((float)r12);
                bottomcannonpiece.z = ((float)r14);
                glowycannonbit1.y = ((float)r12);
                glowycannonbit1.z = ((float)r14);
                glowycannonbit2.y = ((float)r12);
                glowycannonbit2.z = ((float)r14);
                glowycannonbit3.y = ((float)r12);
                glowycannonbit3.z = ((float)r14);
                glowycannonbit4.y = ((float)r12);
                glowycannonbit4.z = ((float)r14);
                glowycannonbit5.y = ((float)r12);
                glowycannonbit5.z = ((float)r14);
                cannonammo.y = ((float)r12);
                cannonammo.z = ((float)r14);
                return;
            default: return;
        }
    }
}