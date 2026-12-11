package port.orespawn;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/**
 * ModelWaterDragon of OreSpawn 1.7.10: the 24 boxes of the constructor (texture 128x128) and its render() animation,
 * line by line. Tail segments follow each other, the legs paddle while it moves, ears and fins sway, the head turns
 * with the look and drags snout, jaw, fin and ears along. state.activity is getAttacking(): 1 bites, 2 spits water.
 */
final class WaterDragonModel {
    private WaterDragonModel() {}

    private static void box(PartDefinition root, String name, int u, int v, float x, float y, float z, int w, int h, int d,
                            float px, float py, float pz, float rx, float ry, float rz) {
        root.addOrReplaceChild(name, CubeListBuilder.create().texOffs(u, v).addBox(x, y, z, w, h, d),
            PartPose.offsetAndRotation(px, py, pz, rx, ry, rz));
    }

    static ModelPart create() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        box(root, "Head", 79, 64, -4, -4, -8, 7, 8, 8, 0, 0, -3, 0, 0, 0);
        box(root, "neck1", 29, 70, -2, 0, -3, 5, 5, 5, -1, 4, -5, -0.1858931F, 0, 0);
        box(root, "body1", 0, 33, -5, -4, -6, 9, 9, 9, 0, 19, 2, 0, 0, 0);
        box(root, "Leg8", 23, 25, 0, -1, -1, 9, 2, 3, 3, 22, -2, 0, 0.5759587F, 0.1919862F);
        box(root, "Leg2", 80, 18, 0, -1, -1, 9, 2, 3, 2, 22, 13, 0, -0.5759587F, 0.1919862F);
        box(root, "Leg7", 23, 18, -9, -1, -1, 9, 2, 3, -4, 22, -1, 0, -0.5759587F, -0.1919862F);
        box(root, "Leg1", 80, 25, -9, -1, -2, 9, 2, 3, -3, 22, 14, 0, 0.5759587F, -0.1919862F);
        box(root, "neck2", 0, 11, -2, 0, -2, 5, 5, 5, -1, 9, -7, 0.1115358F, 0, 0);
        box(root, "neck3", 0, 22, -2, 0, -2, 5, 5, 5, -1, 14, -6, 0.4461433F, 0, 0);
        box(root, "neck4", 26, 12, -3, 0, -2, 5, 3, 3, 0, 18, -4, 1.226894F, 0, 0);
        box(root, "body2", 0, 52, -5, -5, 0, 7, 7, 9, 1, 21, 5, 0, 0, 0);
        box(root, "body3", 0, 69, -3, -3, 0, 5, 5, 7, 0, 20, 14, 0, 0, 0);
        box(root, "body4", 0, 89, -1, -1, 0, 3, 3, 5, -1, 19, 21, 0, 0, 0);
        box(root, "tail1", 0, 82, 0, 0, 0, 1, 2, 3, -1, 19, 25, 0, 0, 0);
        box(root, "tailmiddle", 55, 37, -1, -6, 0, 2, 11, 9, 0, 19, 28, 0, 0, 0);
        box(root, "tailtop", 82, 36, -1, -11, 0, 2, 11, 9, 0, 14, 28, -0.6320364F, 0, 0);
        box(root, "tailbottom", 56, 60, 0, 0, 0, 2, 11, 9, -1, 23, 28, 0.6320361F, 0, -0.0174533F);
        box(root, "nose", 54, 19, -3, -2, -5, 5, 5, 5, 0, -2, -11, 0, 0, 0);
        box(root, "headfin", 0, 99, 0, -5, 0, 0, 10, 9, 0, -4, -6, 0.1396263F, 0, 0);
        box(root, "rightear", 38, 32, 0, 0, 0, 0, 5, 5, -4, -2, -5, 0.0698132F, -0.418879F, 0);
        box(root, "leftear", 38, 32, 0, 0, 0, 0, 5, 5, 3, -2, -5, 0.0698132F, 0.418879F, 0);
        box(root, "neackfin", 42, 47, 0, -1, 0, 0, 5, 5, 0, 3, -3, -0.185895F, 0, 0);
        box(root, "Bodyfin", 21, 91, 0, -6, -3, 0, 10, 9, 0, 15, 2, -0.0698132F, 0, 0);
        box(root, "jaw", 76, 8, -2, 0, -5, 5, 1, 5, -1, 3, -10, 0, 0, 0);
        return LayerDefinition.create(mesh, 128, 128).bakeRoot();
    }

    static final class Pose extends CreaturePose {
        private final ModelPart Head, body3, body4, tail1, tailmiddle, tailtop, tailbottom, Leg8, Leg2, Leg7, Leg1,
            nose, headfin, rightear, leftear, neackfin, Bodyfin, jaw;

        /** The classic renderer builds the model with wingspeed 0.5 and draws it at scale 1.1. */
        Pose(ModelPart root) {
            super(root, 0.5F, 1.1F);
            Head = root.getChild("Head"); body3 = root.getChild("body3"); body4 = root.getChild("body4");
            tail1 = root.getChild("tail1"); tailmiddle = root.getChild("tailmiddle"); tailtop = root.getChild("tailtop");
            tailbottom = root.getChild("tailbottom"); Leg8 = root.getChild("Leg8"); Leg2 = root.getChild("Leg2");
            Leg7 = root.getChild("Leg7"); Leg1 = root.getChild("Leg1"); nose = root.getChild("nose");
            headfin = root.getChild("headfin"); rightear = root.getChild("rightear"); leftear = root.getChild("leftear");
            neackfin = root.getChild("neackfin"); Bodyfin = root.getChild("Bodyfin"); jaw = root.getChild("jaw");
        }

        @Override void animate(CreatureFrame state, float f, float f1, float f2, float f3, float f4) {
            float pi = (float)Math.PI, pi4 = 0.7853982F;
            float root13 = (float)Math.sqrt(13.0), root20 = (float)Math.sqrt(20.0);
            float ws = wingspeed;
            float newangle = f1 > 0.1F ? cos(f2 * 1.3F * ws) * pi * 0.2F * f1 : 0.0F;
            body3.yRot = cos(f2 * 1.3F * ws) * pi * 0.4F * f1;
            body4.z = body3.z + (float)Math.cos(body3.yRot) * 7.0F;
            body4.x = body3.x - 1.0F + (float)Math.sin(body3.yRot) * 7.0F;
            body4.yRot = cos(f2 * 1.3F * ws - pi4) * pi * 0.4F * f1;
            tail1.z = body4.z + (float)Math.cos(body4.yRot) * 5.0F;
            tail1.x = body4.x + (float)Math.sin(body4.yRot) * 5.0F;
            tail1.yRot = cos(f2 * 1.3F * ws - 2.0F * pi4) * pi * 0.4F * f1;
            tailmiddle.z = tail1.z + (float)Math.cos(tail1.yRot) * 3.0F;
            tailmiddle.x = tail1.x + (float)Math.sin(tail1.yRot) * 3.0F;
            tailmiddle.yRot = cos(f2 * 1.3F * ws - 3.0F * pi4) * pi * 0.4F * f1;
            tailtop.yRot = tailmiddle.yRot;
            tailtop.z = tailmiddle.z;
            tailtop.x = tailmiddle.x;
            tailbottom.yRot = tailmiddle.yRot;
            tailbottom.z = tailmiddle.z;
            tailbottom.x = tailmiddle.x;
            Leg8.yRot = 0.58F + newangle;
            Leg2.yRot = -0.58F + newangle;
            Leg7.yRot = -0.58F - newangle;
            Leg1.yRot = 0.58F - newangle;
            newangle = cos(f2 * 0.8F * ws) * pi * 0.1F;
            leftear.yRot = 0.62F + newangle;
            rightear.yRot = -0.62F - newangle;
            newangle = state.sitting ? 0.0F : cos(f2 * 0.7F * ws) * pi * 0.02F;
            Bodyfin.zRot = newangle;
            newangle = state.sitting ? 0.0F : cos(f2 * 0.6F * ws) * pi * 0.1F;
            neackfin.yRot = newangle;
            newangle = state.sitting ? 0.0F : cos(f2 * 0.5F * ws) * pi * 0.05F;
            headfin.yRot = newangle;
            if (state.activity == 1) {
                newangle = cos(f2 * 1.2F * ws) * pi * 0.25F;
                jaw.xRot = newangle;
            } else {
                jaw.xRot = state.activity == 2 ? 0.45F : -0.25F;
            }
            newangle = (float)Math.toRadians(f3) * 0.75F;
            Head.yRot = newangle;
            nose.yRot = newangle;
            nose.z = Head.z - (float)Math.cos(Head.yRot) * 8.0F;
            nose.x = Head.x - (float)Math.sin(Head.yRot) * 8.0F;
            jaw.yRot = newangle;
            jaw.z = Head.z - (float)Math.cos(Head.yRot) * 7.0F;
            jaw.x = Head.x - (float)Math.sin(Head.yRot) * 7.0F - 1.0F;
            headfin.yRot = newangle;
            headfin.z = Head.z - (float)Math.cos(Head.yRot) * 3.0F;
            headfin.x = Head.x - (float)Math.sin(Head.yRot) * 3.0F;
            leftear.yRot += newangle;
            leftear.z = Head.z - (float)Math.cos(Head.yRot - pi4) * root13;
            leftear.x = Head.x - (float)Math.sin(Head.yRot - pi4) * root13;
            rightear.yRot += newangle;
            rightear.z = Head.z - (float)Math.cos(Head.yRot + pi4) * root20;
            rightear.x = Head.x - (float)Math.sin(Head.yRot + pi4) * root20;
        }
    }
}
