package port.orespawn;
import net.minecraft.client.model.geom.ModelPart;

/** Generated from the classic ModelTerribleTerror (OreSpawn 1.7.10). */
final class ClassicTerribleTerrorPose extends CreaturePose {
    private final ModelPart Horn1, Horn2, Snout, Head, Jaw, Neck, Body, Wing1, Wing2, Tail1, Tail2, Tail3, Tail4, FL11, FL12, FL21, FL22, BL21, BL22, BL11, BL12;
    ClassicTerribleTerrorPose(ModelPart root,float speed,float scale) {
        super(root,speed,scale);
        this.Horn1=root.getChild("Horn1");
        this.Horn2=root.getChild("Horn2");
        this.Snout=root.getChild("Snout");
        this.Head=root.getChild("Head");
        this.Jaw=root.getChild("Jaw");
        this.Neck=root.getChild("Neck");
        this.Body=root.getChild("Body");
        this.Wing1=root.getChild("Wing1");
        this.Wing2=root.getChild("Wing2");
        this.Tail1=root.getChild("Tail1");
        this.Tail2=root.getChild("Tail2");
        this.Tail3=root.getChild("Tail3");
        this.Tail4=root.getChild("Tail4");
        this.FL11=root.getChild("FL11");
        this.FL12=root.getChild("FL12");
        this.FL21=root.getChild("FL21");
        this.FL22=root.getChild("FL22");
        this.BL21=root.getChild("BL21");
        this.BL22=root.getChild("BL22");
        this.BL11=root.getChild("BL11");
        this.BL12=root.getChild("BL12");
    }
    @Override void animate(CreatureFrame state,float walk,float amplitude,float age,float yaw,float pitch) {
        int pc;
        float r8 = 0;
        float r9 = 0;
        float rt483 = 0;
        float rt523 = 0;
        float rt561 = 0;
        float rt599 = 0;
        pc = 0;
        while (true) switch (pc) {
            case 0:
                r8 = 0.0F;
                r8 = ((cos(((age * 1.3F) * this.wingspeed)) * 3.1415927F) * 0.25F);
                Wing1.zRot = (-2.0F + r8);
                Wing2.zRot = (2.0F - r8);
                r8 = ((cos(((age * 0.3F) * this.wingspeed)) * 3.1415927F) * 0.1F);
                Jaw.xRot = Math.abs(r8);
                r8 = ((cos((age * 1.25F)) * 3.1415927F) * 0.35F);
                FL21.xRot = (0.349F + r8);
                FL22.xRot = (-0.296F + r8);
                BL21.xRot = (-0.349F - r8);
                BL22.xRot = (0.174F - r8);
                FL11.xRot = (0.349F - r8);
                FL12.xRot = (-0.296F - r8);
                BL11.xRot = (-0.349F + r8);
                BL12.xRot = (0.174F + r8);
                r8 = ((cos(((age * 0.71F) * this.wingspeed)) * 3.1415927F) * 0.1F);
                Tail1.xRot = r8;
                r8 = ((cos(((age * 0.77F) * this.wingspeed)) * 3.1415927F) * 0.1F);
                Tail1.yRot = r8;
                r9 = 6.0F;
                r9 = ((float)(((double)r9) * Math.cos(((double)Tail1.xRot))));
                Tail2.y = ((float)(((double)Tail1.y) - (Math.sin(((double)Tail1.xRot)) * ((double)r9))));
                Tail2.x = ((float)(((double)Tail1.x) + (Math.sin(((double)Tail1.yRot)) * ((double)r9))));
                r8 = ((cos(((age * 0.81F) * this.wingspeed)) * 3.1415927F) * 0.15F);
                Tail2.xRot = r8;
                r8 = ((cos(((age * 0.87F) * this.wingspeed)) * 3.1415927F) * 0.15F);
                Tail2.yRot = r8;
                r9 = 6.0F;
                r9 = ((float)(((double)r9) * Math.cos(((double)Tail2.xRot))));
                rt483 = ((float)(((double)Tail2.y) - (Math.sin(((double)Tail2.xRot)) * ((double)r9))));
                Tail4.y = rt483;
                Tail3.y = rt483;
                rt523 = ((float)(((double)Tail2.x) + (Math.sin(((double)Tail2.yRot)) * ((double)r9))));
                Tail4.x = rt523;
                Tail3.x = rt523;
                r8 = ((cos(((age * 0.91F) * this.wingspeed)) * 3.1415927F) * 0.2F);
                rt561 = r8;
                Tail4.xRot = rt561;
                Tail3.xRot = rt561;
                r8 = ((cos(((age * 0.97F) * this.wingspeed)) * 3.1415927F) * 0.2F);
                rt599 = r8;
                Tail4.yRot = rt599;
                Tail3.yRot = rt599;
                return;
            default: return;
        }
    }
}