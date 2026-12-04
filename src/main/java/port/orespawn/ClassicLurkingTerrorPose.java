package port.orespawn;
import net.minecraft.client.model.geom.ModelPart;

/** Generated from the classic ModelLurkingTerror (OreSpawn 1.7.10). */
final class ClassicLurkingTerrorPose extends CreaturePose {
    private final ModelPart body, leg1, leg1part2, leg1part3, leg2, leg2part2, leg2part3, leg3, leg3part2, leg3part3, leg4, leg4part2, leg4part3, leg5, leg5part2, leg6, leg6part2, thorax, abdomen, head, jaw1, jaw1part2, jaw1tooth1, jaw1tooth2, jaw1tooth3, jaw1tooth4, jaw1tooth5, jaw1tooth6, jaw2, jaw2part2, jaw2tooth1, jaw2tooth2, jaw2tooth3, jaw2tooth4, jaw2tooth5, jaw2tooth6, jaw3, jaw3part2, jaw3tooth1, jaw3tooth2, jaw3tooth3, jaw3tooth4, jaw3tooth5, jaw3tooth6, jaw4, jaw4part2, jaw4tooth1, jaw4tooth2, jaw4tooth3, jaw4tooth4, jaw4tooth5, jaw4tooth6, tonguepart1, tonguepart2, tonguepart3, wing_1, wing_2, wing_3, wing_4;
    ClassicLurkingTerrorPose(ModelPart root,float speed,float scale) {
        super(root,speed,scale);
        this.body=root.getChild("body");
        this.leg1=root.getChild("leg1");
        this.leg1part2=root.getChild("leg1part2");
        this.leg1part3=root.getChild("leg1part3");
        this.leg2=root.getChild("leg2");
        this.leg2part2=root.getChild("leg2part2");
        this.leg2part3=root.getChild("leg2part3");
        this.leg3=root.getChild("leg3");
        this.leg3part2=root.getChild("leg3part2");
        this.leg3part3=root.getChild("leg3part3");
        this.leg4=root.getChild("leg4");
        this.leg4part2=root.getChild("leg4part2");
        this.leg4part3=root.getChild("leg4part3");
        this.leg5=root.getChild("leg5");
        this.leg5part2=root.getChild("leg5part2");
        this.leg6=root.getChild("leg6");
        this.leg6part2=root.getChild("leg6part2");
        this.thorax=root.getChild("thorax");
        this.abdomen=root.getChild("abdomen");
        this.head=root.getChild("head");
        this.jaw1=root.getChild("jaw1");
        this.jaw1part2=root.getChild("jaw1part2");
        this.jaw1tooth1=root.getChild("jaw1tooth1");
        this.jaw1tooth2=root.getChild("jaw1tooth2");
        this.jaw1tooth3=root.getChild("jaw1tooth3");
        this.jaw1tooth4=root.getChild("jaw1tooth4");
        this.jaw1tooth5=root.getChild("jaw1tooth5");
        this.jaw1tooth6=root.getChild("jaw1tooth6");
        this.jaw2=root.getChild("jaw2");
        this.jaw2part2=root.getChild("jaw2part2");
        this.jaw2tooth1=root.getChild("jaw2tooth1");
        this.jaw2tooth2=root.getChild("jaw2tooth2");
        this.jaw2tooth3=root.getChild("jaw2tooth3");
        this.jaw2tooth4=root.getChild("jaw2tooth4");
        this.jaw2tooth5=root.getChild("jaw2tooth5");
        this.jaw2tooth6=root.getChild("jaw2tooth6");
        this.jaw3=root.getChild("jaw3");
        this.jaw3part2=root.getChild("jaw3part2");
        this.jaw3tooth1=root.getChild("jaw3tooth1");
        this.jaw3tooth2=root.getChild("jaw3tooth2");
        this.jaw3tooth3=root.getChild("jaw3tooth3");
        this.jaw3tooth4=root.getChild("jaw3tooth4");
        this.jaw3tooth5=root.getChild("jaw3tooth5");
        this.jaw3tooth6=root.getChild("jaw3tooth6");
        this.jaw4=root.getChild("jaw4");
        this.jaw4part2=root.getChild("jaw4part2");
        this.jaw4tooth1=root.getChild("jaw4tooth1");
        this.jaw4tooth2=root.getChild("jaw4tooth2");
        this.jaw4tooth3=root.getChild("jaw4tooth3");
        this.jaw4tooth4=root.getChild("jaw4tooth4");
        this.jaw4tooth5=root.getChild("jaw4tooth5");
        this.jaw4tooth6=root.getChild("jaw4tooth6");
        this.tonguepart1=root.getChild("tonguepart1");
        this.tonguepart2=root.getChild("tonguepart2");
        this.tonguepart3=root.getChild("tonguepart3");
        this.wing_1=root.getChild("wing_1");
        this.wing_2=root.getChild("wing_2");
        this.wing_3=root.getChild("wing_3");
        this.wing_4=root.getChild("wing_4");
    }
    @Override void animate(CreatureFrame state,float walk,float amplitude,float age,float yaw,float pitch) {
        int pc;
        float r10 = 0;
        float r11 = 0;
        float r9 = 0;
        float rt1001 = 0;
        float rt1005 = 0;
        float rt1044 = 0;
        float rt1048 = 0;
        float rt1069 = 0;
        float rt1073 = 0;
        float rt1093 = 0;
        float rt1097 = 0;
        float rt1117 = 0;
        float rt1121 = 0;
        float rt1141 = 0;
        float rt1145 = 0;
        float rt1167 = 0;
        float rt1189 = 0;
        float rt412 = 0;
        float rt482 = 0;
        float rt552 = 0;
        float rt623 = 0;
        float rt693 = 0;
        float rt750 = 0;
        float rt832 = 0;
        float rt836 = 0;
        float rt857 = 0;
        float rt861 = 0;
        float rt903 = 0;
        float rt907 = 0;
        float rt929 = 0;
        float rt933 = 0;
        float rt975 = 0;
        float rt979 = 0;
        pc = 0;
        while (true) switch (pc) {
            case 0:
                r9 = 0.0F;
                r10 = 0.7F;
                r11 = 0.9F;
                r9 = (((age * r10) * this.wingspeed) % 6.2831855F);
                r9 = Math.abs(r9);
                if (r9 >= state.rf1) { pc = 266; continue; }
            case 93:
                state.ri1 = 0;
                if (state.random.nextInt(3) != 1) { pc = 126; continue; }
            case 115:
                state.ri1 = (state.ri1 | 1);
            case 126:
                if (state.random.nextInt(3) != 1) { pc = 153; continue; }
            case 142:
                state.ri1 = (state.ri1 | 2);
            case 153:
                if (state.random.nextInt(4) != 1) { pc = 180; continue; }
            case 169:
                state.ri1 = (state.ri1 | 4);
            case 180:
                if (state.random.nextInt(4) != 1) { pc = 208; continue; }
            case 196:
                state.ri1 = (state.ri1 | 8);
            case 208:
                if (state.random.nextInt(6) != 1) { pc = 237; continue; }
            case 225:
                state.ri1 = (state.ri1 | 16);
            case 237:
                if (state.random.nextInt(6) != 1) { pc = 266; continue; }
            case 254:
                state.ri1 = (state.ri1 | 32);
            case 266:
                state.rf1 = r9;
                r9 = (((age * r11) * this.wingspeed) % 6.2831855F);
                r9 = Math.abs(r9);
                if (r9 >= state.rf2) { pc = 355; continue; }
            case 307:
                state.ri2 = 0;
                if (state.random.nextInt(20) != 1) { pc = 341; continue; }
            case 330:
                state.ri2 = (state.ri2 | 1);
            case 341:
                if ((state.attacking ? 1 : 0) == 0) { pc = 355; continue; }
            case 349:
                state.ri2 = 1;
            case 355:
                state.rf2 = r9;
                r9 = 0.0F;
                if ((state.ri1 & 1) == 0) { pc = 398; continue; }
            case 375:
                r9 = ((sin(((age * r10) * this.wingspeed)) * 3.1415927F) * 0.25F);
            case 398:
                rt412 = (0.191F + r9);
                leg2part2.zRot = rt412;
                leg2.zRot = rt412;
                leg2part3.zRot = (0.675F + r9);
                r9 = 0.0F;
                if ((state.ri1 & 2) == 0) { pc = 468; continue; }
            case 445:
                r9 = ((sin(((age * r10) * this.wingspeed)) * 3.1415927F) * 0.25F);
            case 468:
                rt482 = (-0.191F + r9);
                leg1part2.zRot = rt482;
                leg1.zRot = rt482;
                leg1part3.zRot = (-0.675F + r9);
                r9 = 0.0F;
                if ((state.ri1 & 4) == 0) { pc = 538; continue; }
            case 515:
                r9 = ((sin(((age * r10) * this.wingspeed)) * 3.1415927F) * 0.15F);
            case 538:
                rt552 = (0.191F + r9);
                leg4part2.zRot = rt552;
                leg4.zRot = rt552;
                leg4part3.zRot = (0.675F + r9);
                r9 = 0.0F;
                if ((state.ri1 & 8) == 0) { pc = 609; continue; }
            case 586:
                r9 = ((sin(((age * r10) * this.wingspeed)) * 3.1415927F) * 0.15F);
            case 609:
                rt623 = (-0.191F + r9);
                leg3part2.zRot = rt623;
                leg3.zRot = rt623;
                leg3part3.zRot = (-0.675F + r9);
                r9 = 0.0F;
                if ((state.ri1 & 16) == 0) { pc = 679; continue; }
            case 657:
                r9 = ((sin(((age * r10) * this.wingspeed)) * 3.1415927F) * 0.1F);
            case 679:
                rt693 = (-0.34F + r9);
                leg6part2.zRot = rt693;
                leg6.zRot = rt693;
                r9 = 0.0F;
                if ((state.ri1 & 32) == 0) { pc = 736; continue; }
            case 714:
                r9 = ((sin(((age * r10) * this.wingspeed)) * 3.1415927F) * 0.1F);
            case 736:
                rt750 = (0.34F + r9);
                leg5part2.zRot = rt750;
                leg5.zRot = rt750;
                r9 = 0.0F;
                if ((state.ri2 & 1) == 0) { pc = 800; continue; }
            case 770:
                r9 = ((sin(((age * r11) * this.wingspeed)) * 3.1415927F) * 0.35F);
                r9 = Math.abs(r9);
            case 800:
                jaw1.yRot = r9;
                jaw1part2.yRot = r9;
                rt832 = r9;
                jaw1tooth5.yRot = rt832;
                rt836 = rt832;
                jaw1tooth3.yRot = rt836;
                jaw1tooth1.yRot = rt836;
                rt857 = r9;
                jaw1tooth6.yRot = rt857;
                rt861 = rt857;
                jaw1tooth4.yRot = rt861;
                jaw1tooth2.yRot = rt861;
                jaw2.yRot = (-r9);
                jaw2part2.yRot = (-r9);
                rt903 = (-r9);
                jaw2tooth5.yRot = rt903;
                rt907 = rt903;
                jaw2tooth3.yRot = rt907;
                jaw2tooth1.yRot = rt907;
                rt929 = (-r9);
                jaw2tooth6.yRot = rt929;
                rt933 = rt929;
                jaw2tooth4.yRot = rt933;
                jaw2tooth2.yRot = rt933;
                jaw3.xRot = (-r9);
                jaw3part2.xRot = (-r9);
                rt975 = (-r9);
                jaw3tooth5.xRot = rt975;
                rt979 = rt975;
                jaw3tooth3.xRot = rt979;
                jaw3tooth1.xRot = rt979;
                rt1001 = (-r9);
                jaw3tooth6.xRot = rt1001;
                rt1005 = rt1001;
                jaw3tooth4.xRot = rt1005;
                jaw3tooth2.xRot = rt1005;
                jaw4.xRot = r9;
                jaw4part2.xRot = r9;
                rt1044 = r9;
                jaw4tooth5.xRot = rt1044;
                rt1048 = rt1044;
                jaw4tooth3.xRot = rt1048;
                jaw4tooth1.xRot = rt1048;
                rt1069 = r9;
                jaw4tooth6.xRot = rt1069;
                rt1073 = rt1069;
                jaw4tooth4.xRot = rt1073;
                jaw4tooth2.xRot = rt1073;
                rt1093 = 0.0F;
                tonguepart3.xRot = rt1093;
                rt1097 = rt1093;
                tonguepart2.xRot = rt1097;
                tonguepart1.xRot = rt1097;
                rt1117 = 0.0F;
                tonguepart3.yRot = rt1117;
                rt1121 = rt1117;
                tonguepart2.yRot = rt1121;
                tonguepart1.yRot = rt1121;
                rt1141 = 0.0F;
                tonguepart3.zRot = rt1141;
                rt1145 = rt1141;
                tonguepart2.zRot = rt1145;
                tonguepart1.zRot = rt1145;
                rt1167 = tonguepart2.x;
                tonguepart3.x = rt1167;
                tonguepart1.x = rt1167;
                rt1189 = tonguepart2.y;
                tonguepart3.y = rt1189;
                tonguepart1.y = rt1189;
                tonguepart1.z = (tonguepart2.z - (r9 * 5.0F));
                tonguepart3.z = (tonguepart2.z - (r9 * 10.0F));
                r9 = ((sin(((age * 0.1F) * this.wingspeed)) * 3.1415927F) * 0.06F);
                thorax.xRot = r9;
                abdomen.y = ((float)(((double)thorax.y) - (Math.sin(((double)r9)) * 14.0D)));
                r9 = ((cos(((age * 1.4F) * this.wingspeed)) * 3.1415927F) * 0.2F);
                wing_1.xRot = (0.455F + r9);
                wing_2.xRot = (0.455F + r9);
                wing_3.xRot = (0.455F - r9);
                wing_4.xRot = (0.455F - r9);
                return;
            default: return;
        }
    }
}