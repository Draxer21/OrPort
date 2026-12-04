package port.orespawn;
import net.minecraft.client.model.geom.ModelPart;

/** Generated from the classic ModelCreepingHorror (OreSpawn 1.7.10). */
final class ClassicCreepingHorrorPose extends CreaturePose {
    private final ModelPart body, leg1, leg1part2, leg2, leg2part2, leg3, leg3part2, leg4, leg4part2, tailseg1, tailseg2, tailseg3, pincer1, pincer1part2, pincer2, pincer2part2, spike1, spike2, spike3, spike4, spike5, insides1, insides2, insides3, insides4, insides5;
    ClassicCreepingHorrorPose(ModelPart root,float speed,float scale) {
        super(root,speed,scale);
        this.body=root.getChild("body");
        this.leg1=root.getChild("leg1");
        this.leg1part2=root.getChild("leg1part2");
        this.leg2=root.getChild("leg2");
        this.leg2part2=root.getChild("leg2part2");
        this.leg3=root.getChild("leg3");
        this.leg3part2=root.getChild("leg3part2");
        this.leg4=root.getChild("leg4");
        this.leg4part2=root.getChild("leg4part2");
        this.tailseg1=root.getChild("tailseg1");
        this.tailseg2=root.getChild("tailseg2");
        this.tailseg3=root.getChild("tailseg3");
        this.pincer1=root.getChild("pincer1");
        this.pincer1part2=root.getChild("pincer1part2");
        this.pincer2=root.getChild("pincer2");
        this.pincer2part2=root.getChild("pincer2part2");
        this.spike1=root.getChild("spike1");
        this.spike2=root.getChild("spike2");
        this.spike3=root.getChild("spike3");
        this.spike4=root.getChild("spike4");
        this.spike5=root.getChild("spike5");
        this.insides1=root.getChild("insides1");
        this.insides2=root.getChild("insides2");
        this.insides3=root.getChild("insides3");
        this.insides4=root.getChild("insides4");
        this.insides5=root.getChild("insides5");
    }
    @Override void animate(CreatureFrame state,float walk,float amplitude,float age,float yaw,float pitch) {
        int pc;
        float r8 = 0;
        pc = 0;
        while (true) switch (pc) {
            case 0:
                r8 = (((cos((age * 1.25F)) * 3.1415927F) * 0.35F) * amplitude);
                leg1.yRot = (0.576F + r8);
                leg1part2.yRot = leg1.yRot;
                leg2.yRot = (-0.576F - r8);
                leg2part2.yRot = leg2.yRot;
                leg3.yRot = (-0.576F - r8);
                leg3part2.yRot = leg3.yRot;
                leg4.yRot = (0.576F + r8);
                leg4part2.yRot = leg4.yRot;
                r8 = ((cos((age * 0.48F)) * 3.1415927F) * 0.15F);
                pincer1.yRot = r8;
                pincer1part2.yRot = r8;
                pincer2.yRot = (-r8);
                pincer2part2.yRot = (-r8);
                r8 = ((cos((age * 0.11F)) * 3.1415927F) * 0.25F);
                r8 = Math.abs(r8);
                tailseg1.xRot = (-0.55F + r8);
                tailseg3.xRot = (-0.22F + r8);
                tailseg2.xRot = r8;
                r8 = ((cos((age * 0.81F)) * 3.1415927F) * 0.08F);
                spike1.xRot = (0.7F + r8);
                r8 = ((cos((age * 0.87F)) * 3.1415927F) * 0.08F);
                spike2.xRot = (0.7F + r8);
                r8 = ((cos((age * 0.99F)) * 3.1415927F) * 0.08F);
                spike3.xRot = (0.7F + r8);
                r8 = ((cos((age * 0.103F)) * 3.1415927F) * 0.08F);
                spike4.xRot = (0.7F + r8);
                r8 = ((cos((age * 0.107F)) * 3.1415927F) * 0.08F);
                spike5.xRot = (0.7F + r8);
                r8 = ((cos((age * 1.11F)) * 3.1415927F) * 0.08F);
                spike1.yRot = r8;
                r8 = ((cos((age * 1.17F)) * 3.1415927F) * 0.08F);
                spike2.yRot = r8;
                r8 = ((cos((age * 1.25F)) * 3.1415927F) * 0.08F);
                spike3.yRot = r8;
                r8 = ((cos((age * 1.28F)) * 3.1415927F) * 0.08F);
                spike4.yRot = r8;
                r8 = ((cos((age * 1.31F)) * 3.1415927F) * 0.08F);
                spike5.yRot = r8;
                r8 = ((cos((age * 1.41F)) * 3.1415927F) * 0.08F);
                spike1.zRot = r8;
                r8 = ((cos((age * 1.47F)) * 3.1415927F) * 0.08F);
                spike2.zRot = r8;
                r8 = ((cos((age * 1.55F)) * 3.1415927F) * 0.08F);
                spike3.zRot = r8;
                r8 = ((cos((age * 1.58F)) * 3.1415927F) * 0.08F);
                spike4.zRot = r8;
                r8 = ((cos((age * 1.61F)) * 3.1415927F) * 0.08F);
                spike5.zRot = r8;
                return;
            default: return;
        }
    }
}