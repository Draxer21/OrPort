package port.orespawn;
import net.minecraft.client.model.geom.ModelPart;

/** Generated from the classic ModelRobot1 (OreSpawn 1.7.10). */
final class ClassicRobot1Pose extends CreaturePose {
    private final ModelPart Shape1, Shape2, Shape2a, Shape3, Shape4, Shape5, Shape6, Shape7, Shape8, Shape9, Shape10, Shape11, Shape12, Shape13, Shape14, Shape15, Shape15a, Shape16, Shape17, Shape18, rfoot, lfoot, key2, key1, key3, key4, key5;
    ClassicRobot1Pose(ModelPart root,float speed,float scale) {
        super(root,speed,scale);
        this.Shape1=root.getChild("Shape1");
        this.Shape2=root.getChild("Shape2");
        this.Shape2a=root.getChild("Shape2a");
        this.Shape3=root.getChild("Shape3");
        this.Shape4=root.getChild("Shape4");
        this.Shape5=root.getChild("Shape5");
        this.Shape6=root.getChild("Shape6");
        this.Shape7=root.getChild("Shape7");
        this.Shape8=root.getChild("Shape8");
        this.Shape9=root.getChild("Shape9");
        this.Shape10=root.getChild("Shape10");
        this.Shape11=root.getChild("Shape11");
        this.Shape12=root.getChild("Shape12");
        this.Shape13=root.getChild("Shape13");
        this.Shape14=root.getChild("Shape14");
        this.Shape15=root.getChild("Shape15");
        this.Shape15a=root.getChild("Shape15a");
        this.Shape16=root.getChild("Shape16");
        this.Shape17=root.getChild("Shape17");
        this.Shape18=root.getChild("Shape18");
        this.rfoot=root.getChild("rfoot");
        this.lfoot=root.getChild("lfoot");
        this.key2=root.getChild("key2");
        this.key1=root.getChild("key1");
        this.key3=root.getChild("key3");
        this.key4=root.getChild("key4");
        this.key5=root.getChild("key5");
    }
    @Override void animate(CreatureFrame state,float walk,float amplitude,float age,float yaw,float pitch) {
        int pc;
        float r9 = 0;
        pc = 0;
        while (true) switch (pc) {
            case 0:
                if (((double)amplitude) <= 0.1D) { pc = 71; continue; }
            case 45:
                r9 = (((cos(((age * 1.5F) * this.wingspeed)) * 3.1415927F) * 0.75F) * amplitude);
                pc = 74; continue;
            case 71:
                r9 = 0.0F;
            case 74:
                lfoot.xRot = r9;
                rfoot.xRot = (-r9);
                r9 = ((float)Math.toRadians(((double)((age * 0.75F) * this.wingspeed))));
                key1.zRot = r9;
                key2.zRot = r9;
                key3.zRot = r9;
                key4.zRot = r9;
                key5.zRot = r9;
                return;
            default: return;
        }
    }
}