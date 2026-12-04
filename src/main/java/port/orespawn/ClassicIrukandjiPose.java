package port.orespawn;
import net.minecraft.client.model.geom.ModelPart;

/** Generated from the classic ModelIrukandji (OreSpawn 1.7.10). */
final class ClassicIrukandjiPose extends CreaturePose {
    private final ModelPart body, t11, t12, t21, t22, t31, t32, t41, t42;
    ClassicIrukandjiPose(ModelPart root,float speed,float scale) {
        super(root,speed,scale);
        this.body=root.getChild("body");
        this.t11=root.getChild("t11");
        this.t12=root.getChild("t12");
        this.t21=root.getChild("t21");
        this.t22=root.getChild("t22");
        this.t31=root.getChild("t31");
        this.t32=root.getChild("t32");
        this.t41=root.getChild("t41");
        this.t42=root.getChild("t42");
    }
    @Override void animate(CreatureFrame state,float walk,float amplitude,float age,float yaw,float pitch) {
        int pc;
        float r10 = 0;
        float r11 = 0;
        float r12 = 0;
        float r13 = 0;
        float r9 = 0;
        pc = 0;
        while (true) switch (pc) {
            case 0:
                r9 = 0.0F;
                r9 = ((cos((age * 0.55F)) * 3.1415927F) * 0.15F);
                t11.xRot = r9;
                r10 = ((float)(Math.sin(((double)r9)) * 7.0D));
                r11 = ((float)(Math.cos(((double)r9)) * 7.0D));
                t12.z = (t11.z + r10);
                r9 = ((cos((age * 0.35F)) * 3.1415927F) * 0.1F);
                t11.zRot = r9;
                r12 = ((float)(Math.cos(((double)r9)) * ((double)r11)));
                r13 = ((float)(Math.sin(((double)r9)) * ((double)r11)));
                t12.x = (t11.x - r13);
                t12.y = (t11.y + r12);
                r9 = ((cos((age * 0.45F)) * 3.1415927F) * 0.15F);
                t12.xRot = r9;
                r9 = ((cos((age * 0.25F)) * 3.1415927F) * 0.1F);
                t12.zRot = r9;
                r9 = ((cos((age * 0.65F)) * 3.1415927F) * 0.15F);
                t21.xRot = r9;
                r10 = ((float)(Math.sin(((double)r9)) * 7.0D));
                r11 = ((float)(Math.cos(((double)r9)) * 7.0D));
                t22.z = (t21.z + r10);
                r9 = ((cos((age * 0.45F)) * 3.1415927F) * 0.1F);
                t21.zRot = r9;
                r12 = ((float)(Math.cos(((double)r9)) * ((double)r11)));
                r13 = ((float)(Math.sin(((double)r9)) * ((double)r11)));
                t22.x = (t21.x - r13);
                t22.y = (t21.y + r12);
                r9 = ((cos((age * 0.55F)) * 3.1415927F) * 0.15F);
                t22.xRot = r9;
                r9 = ((cos((age * 0.35F)) * 3.1415927F) * 0.1F);
                t22.zRot = r9;
                r9 = ((cos((age * 0.5F)) * 3.1415927F) * 0.15F);
                t31.xRot = r9;
                r10 = ((float)(Math.sin(((double)r9)) * 7.0D));
                r11 = ((float)(Math.cos(((double)r9)) * 7.0D));
                t32.z = (t31.z + r10);
                r9 = ((cos((age * 0.3F)) * 3.1415927F) * 0.1F);
                t31.zRot = r9;
                r12 = ((float)(Math.cos(((double)r9)) * ((double)r11)));
                r13 = ((float)(Math.sin(((double)r9)) * ((double)r11)));
                t32.x = (t31.x - r13);
                t32.y = (t31.y + r12);
                r9 = ((cos((age * 0.4F)) * 3.1415927F) * 0.15F);
                t32.xRot = r9;
                r9 = ((cos((age * 0.2F)) * 3.1415927F) * 0.1F);
                t32.zRot = r9;
                r9 = ((cos((age * 0.57F)) * 3.1415927F) * 0.15F);
                t41.xRot = r9;
                r10 = ((float)(Math.sin(((double)r9)) * 7.0D));
                r11 = ((float)(Math.cos(((double)r9)) * 7.0D));
                t42.z = (t41.z + r10);
                r9 = ((cos((age * 0.37F)) * 3.1415927F) * 0.1F);
                t41.zRot = r9;
                r12 = ((float)(Math.cos(((double)r9)) * ((double)r11)));
                r13 = ((float)(Math.sin(((double)r9)) * ((double)r11)));
                t42.x = (t41.x - r13);
                t42.y = (t41.y + r12);
                r9 = ((cos((age * 0.48F)) * 3.1415927F) * 0.15F);
                t42.xRot = r9;
                r9 = ((cos((age * 0.29F)) * 3.1415927F) * 0.1F);
                t42.zRot = r9;
                return;
            default: return;
        }
    }
}