package port.orespawn;
import net.minecraft.client.model.geom.ModelPart;

/** Generated from the classic ModelHammerhead (OreSpawn 1.7.10). */
final class ClassicHammerheadPose extends CreaturePose {
    private final ModelPart chest, abdomen, neck, head, snout, neck_armour, horn_base, horn_1, horn_2, horn_R, horn_L, back_armour1, back_armour_2, back_armour_3, back_armour_3R, back_armour_4, back_armour_4R, tail, leg_1R, leg_1, leg_2, leg_2R, leg_3R, leg_3, leg_1Rb, leg_1b, leg_2b, leg_2Rb, leg_3Rb, leg_3b, fan1, Lfan2, Rfan2, Lfan3, Rfan3, Lear, Rear;
    ClassicHammerheadPose(ModelPart root,float speed,float scale) {
        super(root,speed,scale);
        this.chest=root.getChild("chest");
        this.abdomen=root.getChild("abdomen");
        this.neck=root.getChild("neck");
        this.head=root.getChild("head");
        this.snout=root.getChild("snout");
        this.neck_armour=root.getChild("neck_armour");
        this.horn_base=root.getChild("horn_base");
        this.horn_1=root.getChild("horn_1");
        this.horn_2=root.getChild("horn_2");
        this.horn_R=root.getChild("horn_R");
        this.horn_L=root.getChild("horn_L");
        this.back_armour1=root.getChild("back_armour1");
        this.back_armour_2=root.getChild("back_armour_2");
        this.back_armour_3=root.getChild("back_armour_3");
        this.back_armour_3R=root.getChild("back_armour_3R");
        this.back_armour_4=root.getChild("back_armour_4");
        this.back_armour_4R=root.getChild("back_armour_4R");
        this.tail=root.getChild("tail");
        this.leg_1R=root.getChild("leg_1R");
        this.leg_1=root.getChild("leg_1");
        this.leg_2=root.getChild("leg_2");
        this.leg_2R=root.getChild("leg_2R");
        this.leg_3R=root.getChild("leg_3R");
        this.leg_3=root.getChild("leg_3");
        this.leg_1Rb=root.getChild("leg_1Rb");
        this.leg_1b=root.getChild("leg_1b");
        this.leg_2b=root.getChild("leg_2b");
        this.leg_2Rb=root.getChild("leg_2Rb");
        this.leg_3Rb=root.getChild("leg_3Rb");
        this.leg_3b=root.getChild("leg_3b");
        this.fan1=root.getChild("fan1");
        this.Lfan2=root.getChild("Lfan2");
        this.Rfan2=root.getChild("Rfan2");
        this.Lfan3=root.getChild("Lfan3");
        this.Rfan3=root.getChild("Rfan3");
        this.Lear=root.getChild("Lear");
        this.Rear=root.getChild("Rear");
    }
    @Override void animate(CreatureFrame state,float walk,float amplitude,float age,float yaw,float pitch) {
        int pc;
        float r10 = 0;
        float r9 = 0;
        pc = 0;
        while (true) switch (pc) {
            case 0:
                r9 = 0.0F;
                r10 = 0.0F;
                if (((double)amplitude) <= 0.1D) { pc = 110; continue; }
            case 51:
                r9 = (((cos(((age * 1.3F) * this.wingspeed)) * 3.1415927F) * 0.1F) * amplitude);
                r10 = (((cos(((float)(((double)((age * 1.3F) * this.wingspeed)) + 0.7853981633974483D))) * 3.1415927F) * 0.1F) * amplitude);
                pc = 113; continue;
            case 110:
                r9 = 0.0F;
            case 113:
                leg_1.xRot = (-0.087F + r9);
                leg_1b.xRot = r9;
                leg_1R.xRot = (-0.087F - r9);
                leg_1Rb.xRot = (-r9);
                leg_2.xRot = (-0.052F + r10);
                leg_2b.xRot = r10;
                leg_2R.xRot = (-0.052F - r10);
                leg_2Rb.xRot = (-r10);
                leg_3.xRot = (-0.349F - r9);
                leg_3b.xRot = (-r9);
                leg_3R.xRot = (-0.349F + r9);
                leg_3Rb.xRot = r9;
                neck.yRot = (((float)Math.toRadians(((double)yaw))) * 0.25F);
                neck_armour.yRot = neck.yRot;
                horn_base.yRot = neck.yRot;
                horn_1.yRot = neck.yRot;
                horn_2.yRot = neck.yRot;
                horn_L.yRot = neck.yRot;
                horn_R.yRot = neck.yRot;
                head.yRot = neck.yRot;
                snout.yRot = neck.yRot;
                fan1.yRot = neck.yRot;
                Lfan2.yRot = (neck.yRot - 0.122F);
                Lfan3.yRot = (neck.yRot - 0.226F);
                Rfan2.yRot = (neck.yRot + 0.122F);
                Rfan3.yRot = (neck.yRot + 0.226F);
                Lear.yRot = (neck.yRot + 0.227F);
                Rear.yRot = (neck.yRot - 0.227F);
                r9 = ((cos(((age * 0.3F) * this.wingspeed)) * 3.1415927F) * 0.03F);
                back_armour_4.yRot = (0.349F + r9);
                back_armour_4R.yRot = (-0.349F - r9);
                if ((state.attacking ? 1 : 0) == 0) { pc = 584; continue; }
            case 558:
                r9 = ((cos(((age * 1.3F) * this.wingspeed)) * 3.1415927F) * 0.13F);
                pc = 587; continue;
            case 584:
                r9 = 0.0F;
            case 587:
                neck.xRot = (r9 + 0.157F);
                neck_armour.xRot = (r9 + 0.157F);
                horn_base.xRot = (r9 + 0.087F);
                horn_1.xRot = (r9 + 0.192F);
                horn_2.xRot = (r9 + 0.192F);
                horn_L.xRot = (r9 + 0.192F);
                horn_R.xRot = (r9 + 0.192F);
                head.xRot = (r9 + 0.209F);
                snout.xRot = (r9 + 0.611F);
                fan1.xRot = (r9 - 0.139F);
                Lfan2.xRot = (r9 - 0.209F);
                Lfan3.xRot = (r9 - 0.331F);
                Rfan2.xRot = (r9 - 0.209F);
                Rfan3.xRot = (r9 - 0.331F);
                Lear.xRot = (r9 + 0.366F);
                Rear.xRot = (r9 + 0.366F);
                return;
            default: return;
        }
    }
}