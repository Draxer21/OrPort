package port.orespawn;

import net.minecraft.client.model.geom.ModelPart;

/** Animates every wing segment and the three heads on the classical Teen/Adult meshes. */
final class PrinceGrowthPose extends CreaturePose {
    private final ModelPart[] leftWing, rightWing, heads, jaws;

    PrinceGrowthPose(ModelPart root, boolean adult) {
        super(root, adult ? 0.22f : 0.34f, 1f);
        int wings = adult ? 10 : 4;
        leftWing = new ModelPart[wings];
        rightWing = new ModelPart[wings];
        for (int i = 0; i < wings; i++) {
            leftWing[i] = root.getChild((adult ? "Lwing" : "wing") + (i + 1));
            rightWing[i] = root.getChild((adult ? "Rwing" : "rwing") + (i + 1));
        }
        heads = new ModelPart[3];
        jaws = new ModelPart[3];
        if (adult) {
            for (int i = 0; i < 3; i++) {
                String side = i == 0 ? "L" : i == 1 ? "C" : "R";
                heads[i] = root.getChild(side + "Head1");
                jaws[i] = root.getChild(side + "Jaw1");
            }
        } else {
            heads[0] = root.getChild("head7L");
            heads[1] = root.getChild("head7");
            heads[2] = root.getChild("head7R");
            jaws[0] = root.getChild("jaw5L");
            jaws[1] = root.getChild("jaw5");
            jaws[2] = root.getChild("jaw5R");
        }
    }

    @Override void animate(CreatureFrame state, float walk, float amplitude, float age, float yaw, float pitch) {
        float flap = sin(age * wingspeed) * 0.22f;
        for (int i = 0; i < leftWing.length; i++) {
            leftWing[i].zRot += flap;
            rightWing[i].zRot -= flap;
        }
        for (int i = 0; i < 3; i++) {
            heads[i].yRot += sin(age * 0.08f + i) * 0.08f;
            jaws[i].xRot += state.attacking ? 0.16f : 0;
        }
    }
}
