package port.orespawn;
import net.minecraft.client.model.geom.ModelPart;

/** Generated from the classic ModelGiantRobot (OreSpawn 1.7.10). */
final class ClassicGiantRobotPose extends CreaturePose {
    private final ModelPart Hip, Thigh, Shin, Foot1, Foot2, Foot3, Thigh2, Thigh3, Back1, Back2, Back3, Shoulders, Neck, Head, Arm1, Arm2, Arm3, Knuckles;
    private float hipy = -60.0F;
    ClassicGiantRobotPose(ModelPart root,float speed,float scale) {
        super(root,speed,scale);
        this.Hip=root.getChild("Hip");
        this.Thigh=root.getChild("Thigh");
        this.Shin=root.getChild("Shin");
        this.Foot1=root.getChild("Foot1");
        this.Foot2=root.getChild("Foot2");
        this.Foot3=root.getChild("Foot3");
        this.Thigh2=root.getChild("Thigh2");
        this.Thigh3=root.getChild("Thigh3");
        this.Back1=root.getChild("Back1");
        this.Back2=root.getChild("Back2");
        this.Back3=root.getChild("Back3");
        this.Shoulders=root.getChild("Shoulders");
        this.Neck=root.getChild("Neck");
        this.Head=root.getChild("Head");
        this.Arm1=root.getChild("Arm1");
        this.Arm2=root.getChild("Arm2");
        this.Arm3=root.getChild("Arm3");
        this.Knuckles=root.getChild("Knuckles");
    }
    @Override void animate(CreatureFrame state,float walk,float amplitude,float age,float yaw,float pitch) {}
}