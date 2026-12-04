package port.orespawn;
import net.minecraft.client.model.geom.ModelPart;

/** Generated from the classic ModelSeaMonster (OreSpawn 1.7.10). */
final class ClassicSeaMonsterPose extends CreaturePose {
    private final ModelPart TailTip, TailBase, Tail2, Tail3, BodyBack, Neck6, BodyFront, NeckBase, Neck2, Neck3, Neck4, Neck5, BottomJaw, FinBackRight, FinBackLeft, FinFrontLeft, FinFrontRight, Tail4, Tail5, Tail6, TopJaw, RightEye, LeftEye;
    ClassicSeaMonsterPose(ModelPart root,float speed,float scale) {
        super(root,speed,scale);
        this.TailTip=root.getChild("TailTip");
        this.TailBase=root.getChild("TailBase");
        this.Tail2=root.getChild("Tail2");
        this.Tail3=root.getChild("Tail3");
        this.BodyBack=root.getChild("BodyBack");
        this.Neck6=root.getChild("Neck6");
        this.BodyFront=root.getChild("BodyFront");
        this.NeckBase=root.getChild("NeckBase");
        this.Neck2=root.getChild("Neck2");
        this.Neck3=root.getChild("Neck3");
        this.Neck4=root.getChild("Neck4");
        this.Neck5=root.getChild("Neck5");
        this.BottomJaw=root.getChild("BottomJaw");
        this.FinBackRight=root.getChild("FinBackRight");
        this.FinBackLeft=root.getChild("FinBackLeft");
        this.FinFrontLeft=root.getChild("FinFrontLeft");
        this.FinFrontRight=root.getChild("FinFrontRight");
        this.Tail4=root.getChild("Tail4");
        this.Tail5=root.getChild("Tail5");
        this.Tail6=root.getChild("Tail6");
        this.TopJaw=root.getChild("TopJaw");
        this.RightEye=root.getChild("RightEye");
        this.LeftEye=root.getChild("LeftEye");
    }
    @Override void animate(CreatureFrame state,float walk,float amplitude,float age,float yaw,float pitch) {
        int pc;
        float r10 = 0;
        float r9 = 0;
        float rt1214 = 0;
        float rt1218 = 0;
        float rt1222 = 0;
        float rt1268 = 0;
        float rt1272 = 0;
        float rt1276 = 0;
        float rt1313 = 0;
        float rt1317 = 0;
        float rt1321 = 0;
        pc = 0;
        while (true) switch (pc) {
            case 0:
                r9 = 0.0F;
                r10 = 0.7853982F;
                if (((double)amplitude) > 0.1D) { pc = 60; continue; }
            case 52:
                if ((state.attacking ? 1 : 0) == 0) { pc = 86; continue; }
            case 60:
                r9 = (((cos(((age * 1.3F) * this.wingspeed)) * 3.1415927F) * 0.2F) * amplitude);
                pc = 89; continue;
            case 86:
                r9 = 0.0F;
            case 89:
                TailBase.yRot = (r9 / 7.0F);
                Tail2.z = (TailBase.z + (((float)Math.cos(((double)TailBase.yRot))) * 10.0F));
                Tail2.x = (TailBase.x + (((float)Math.sin(((double)TailBase.yRot))) * 10.0F));
                Tail2.yRot = (r9 / 6.0F);
                Tail3.z = (Tail2.z + (((float)Math.cos(((double)Tail2.yRot))) * 7.0F));
                Tail3.x = (Tail2.x + (((float)Math.sin(((double)Tail2.yRot))) * 7.0F));
                Tail3.yRot = (r9 / 5.0F);
                Tail4.z = (Tail3.z + (((float)Math.cos(((double)Tail3.yRot))) * 5.0F));
                Tail4.x = (Tail3.x + (((float)Math.sin(((double)Tail3.yRot))) * 5.0F));
                Tail4.yRot = (r9 / 4.0F);
                Tail5.z = (Tail4.z + (((float)Math.cos(((double)Tail4.yRot))) * 5.0F));
                Tail5.x = (Tail4.x + (((float)Math.sin(((double)Tail4.yRot))) * 5.0F));
                Tail5.yRot = (r9 / 3.0F);
                Tail6.z = (Tail5.z + (((float)Math.cos(((double)Tail5.yRot))) * 5.0F));
                Tail6.x = (Tail5.x + (((float)Math.sin(((double)Tail5.yRot))) * 5.0F));
                Tail6.yRot = (r9 / 2.0F);
                TailTip.z = (Tail6.z + (((float)Math.cos(((double)Tail6.yRot))) * 5.0F));
                TailTip.x = (Tail6.x + (((float)Math.sin(((double)Tail6.yRot))) * 5.0F));
                TailTip.yRot = r9;
                if (((double)amplitude) > 0.1D) { pc = 546; continue; }
            case 538:
                if ((state.attacking ? 1 : 0) == 0) { pc = 572; continue; }
            case 546:
                r9 = (((cos(((age * 1.2F) * this.wingspeed)) * 3.1415927F) * 0.2F) * amplitude);
                pc = 593; continue;
            case 572:
                r9 = ((cos(((age * 1.2F) * this.wingspeed)) * 3.1415927F) * 0.02F);
            case 593:
                FinFrontLeft.xRot = (r9 - 0.523F);
                FinFrontLeft.yRot = (r9 + 0.698F);
                FinBackLeft.xRot = ((-r9) - 0.523F);
                FinBackLeft.yRot = ((-r9) + 0.698F);
                FinFrontRight.xRot = (r9 - 0.523F);
                FinFrontRight.yRot = (r9 - 0.698F);
                FinBackRight.xRot = ((-r9) - 0.523F);
                FinBackRight.yRot = ((-r9) - 0.698F);
                if (((double)amplitude) > 0.1D) { pc = 710; continue; }
            case 702:
                if ((state.attacking ? 1 : 0) == 0) { pc = 741; continue; }
            case 710:
                r9 = ((0.455F * amplitude) + (((cos(((age * 0.9F) * this.wingspeed)) * 3.1415927F) * 0.25F) * amplitude));
                pc = 762; continue;
            case 741:
                r9 = ((cos(((age * 0.3F) * this.wingspeed)) * 3.1415927F) * 0.02F);
            case 762:
                NeckBase.xRot = (0.455F + (r9 / 5.0F));
                Neck2.z = (NeckBase.z - (((float)Math.sin(((double)NeckBase.xRot))) * 9.0F));
                Neck2.y = (NeckBase.y - (((float)Math.cos(((double)NeckBase.xRot))) * 9.0F));
                Neck2.xRot = (NeckBase.xRot + (r9 / 4.0F));
                Neck3.z = (Neck2.z - (((float)Math.sin(((double)Neck2.xRot))) * 9.0F));
                Neck3.y = (Neck2.y - (((float)Math.cos(((double)Neck2.xRot))) * 9.0F));
                Neck3.xRot = (Neck2.xRot + (r9 / 3.0F));
                Neck4.z = (Neck3.z - (((float)Math.sin(((double)Neck3.xRot))) * 9.0F));
                Neck4.y = (Neck3.y - (((float)Math.cos(((double)Neck3.xRot))) * 9.0F));
                Neck4.xRot = (Neck3.xRot + (r9 / 2.0F));
                Neck5.z = (Neck4.z - (((float)Math.sin(((double)Neck4.xRot))) * 9.0F));
                Neck5.y = (Neck4.y - (((float)Math.cos(((double)Neck4.xRot))) * 9.0F));
                Neck5.xRot = (Neck4.xRot - (r9 / 2.0F));
                Neck6.z = (Neck5.z - (((float)Math.sin(((double)Neck5.xRot))) * 5.0F));
                Neck6.y = (Neck5.y - (((float)Math.cos(((double)Neck5.xRot))) * 5.0F));
                Neck6.xRot = (Neck5.xRot - (r9 / 3.0F));
                rt1214 = (Neck6.z - (((float)Math.sin(((double)Neck6.xRot))) * 5.0F));
                TopJaw.z = rt1214;
                rt1218 = rt1214;
                RightEye.z = rt1218;
                rt1222 = rt1218;
                LeftEye.z = rt1222;
                BottomJaw.z = rt1222;
                rt1268 = (Neck6.y - (((float)Math.cos(((double)Neck6.xRot))) * 5.0F));
                TopJaw.y = rt1268;
                rt1272 = rt1268;
                RightEye.y = rt1272;
                rt1276 = rt1272;
                LeftEye.y = rt1276;
                BottomJaw.y = rt1276;
                r9 = (((float)Math.toRadians(((double)yaw))) * 0.5F);
                rt1313 = r9;
                TopJaw.yRot = rt1313;
                rt1317 = rt1313;
                RightEye.yRot = rt1317;
                rt1321 = rt1317;
                LeftEye.yRot = rt1321;
                BottomJaw.yRot = rt1321;
                if ((state.attacking ? 1 : 0) == 0) { pc = 1372; continue; }
            case 1336:
                r9 = ((cos(((age * 1.7F) * this.wingspeed)) * 3.1415927F) * 0.17F);
                BottomJaw.xRot = (0.45F + r9);
                pc = 1405; continue;
            case 1372:
                r9 = ((cos(((age * 0.2F) * this.wingspeed)) * 3.1415927F) * 0.05F);
                BottomJaw.xRot = (0.17F + r9);
            case 1405:
                return;
            default: return;
        }
    }
}