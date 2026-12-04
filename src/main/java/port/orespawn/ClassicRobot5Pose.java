package port.orespawn;
import net.minecraft.client.model.geom.ModelPart;

/** Generated from the classic ModelRobot5 (OreSpawn 1.7.10). */
final class ClassicRobot5Pose extends CreaturePose {
    private final ModelPart lwheel1, lwheel2, rwheel1, rwheel2, axle, drivebox, stand, swivel, barrel1, barrel2, ammobox;
    ClassicRobot5Pose(ModelPart root,float speed,float scale) {
        super(root,speed,scale);
        this.lwheel1=root.getChild("lwheel1");
        this.lwheel2=root.getChild("lwheel2");
        this.rwheel1=root.getChild("rwheel1");
        this.rwheel2=root.getChild("rwheel2");
        this.axle=root.getChild("axle");
        this.drivebox=root.getChild("drivebox");
        this.stand=root.getChild("stand");
        this.swivel=root.getChild("swivel");
        this.barrel1=root.getChild("barrel1");
        this.barrel2=root.getChild("barrel2");
        this.ammobox=root.getChild("ammobox");
    }
    @Override void animate(CreatureFrame state,float walk,float amplitude,float age,float yaw,float pitch) {
        int pc;
        float r9 = 0;
        float rt142 = 0;
        float rt146 = 0;
        pc = 0;
        while (true) switch (pc) {
            case 0:
                r9 = 0.0F;
                if (((double)amplitude) <= 0.1D) { pc = 68; continue; }
            case 48:
                r9 = ((age * 0.15F) % 6.2831855F);
                r9 = Math.abs(r9);
                pc = 71; continue;
            case 68:
                r9 = 0.0F;
            case 71:
                lwheel1.xRot = r9;
                lwheel2.xRot = ((float)(((double)r9) + 0.7853981633974483D));
                rwheel1.xRot = r9;
                rwheel2.xRot = ((float)(((double)r9) + 0.7853981633974483D));
                rt142 = ((float)Math.toRadians((((double)yaw) / 2.0D)));
                ammobox.yRot = rt142;
                rt146 = rt142;
                barrel2.yRot = rt146;
                barrel1.yRot = rt146;
                return;
            default: return;
        }
    }
}