package port.orespawn;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;

final class KrakenMesh {
    static ModelPart create() {
        var mesh = new MeshDefinition();
        var model = mesh.getRoot().addOrReplaceChild("model", CubeListBuilder.create(), PartPose.offsetAndRotation(0, 0, 0, (float)Math.PI / 2, 0, 0));
        model.addOrReplaceChild("Lefteye", CubeListBuilder.create().texOffs(56, 458).addBox(0.0F, -8.0F, -12.0F, 4, 16, 24),
            PartPose.offsetAndRotation(20.0F, -24.0F, -90.0F, 0.0F, 0.0F, 0.0F));
        model.addOrReplaceChild("Backbody", CubeListBuilder.create().texOffs(320, 272).addBox(-24.0F, -24.0F, 0.0F, 48, 48, 48),
            PartPose.offsetAndRotation(0.0F, -24.0F, 28.0F, 0.0F, 0.0F, 0.0F));
        model.addOrReplaceChild("Centerbody", CubeListBuilder.create().texOffs(320, 176).addBox(-24.0F, -24.0F, -24.0F, 48, 48, 48),
            PartPose.offsetAndRotation(0.0F, -24.0F, 4.0F, 0.0F, 0.0F, 0.0F));
        model.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(336, 0).addBox(-20.0F, -20.0F, -40.0F, 40, 40, 40),
            PartPose.offsetAndRotation(0.0F, -24.0F, -68.0F, 0.0F, 0.0F, 0.0F));
        model.addOrReplaceChild("Sucktioncupleft", CubeListBuilder.create().texOffs(80, 84).addBox(-8.0F, -4.0F, -32.0F, 16, 8, 32),
            PartPose.offsetAndRotation(32.0F, -26.0F, -336.0F, 0.3490659F, (float) (Math.PI / 12), 0.0F));
        model.addOrReplaceChild("Finright", CubeListBuilder.create().texOffs(0, 329).addBox(-40.0F, -8.0F, -32.0F, 40, 12, 104),
            PartPose.offsetAndRotation(-12.0F, -21.0F, 83.0F, 0.0F, 0.0F, 0.0F));
        model.addOrReplaceChild("Tailbase1", CubeListBuilder.create().texOffs(368, 368).addBox(-20.0F, -20.0F, 0.0F, 40, 40, 32),
            PartPose.offsetAndRotation(0.0F, -24.0F, 75.0F, 0.0F, 0.0F, 0.0F));
        model.addOrReplaceChild("Tail2", CubeListBuilder.create().texOffs(384, 440).addBox(-16.0F, -16.0F, 0.0F, 32, 32, 32),
            PartPose.offsetAndRotation(0.0F, -24.0F, 107.0F, 0.0F, 0.0F, 0.0F));
        model.addOrReplaceChild("Tailtip", CubeListBuilder.create().texOffs(272, 457).addBox(-12.0F, -12.0F, 0.0F, 24, 24, 32),
            PartPose.offsetAndRotation(0.0F, -24.0F, 139.0F, 0.0F, 0.0F, 0.0F));
        model.addOrReplaceChild("Finleft", CubeListBuilder.create().texOffs(0, 201).addBox(0.0F, -8.0F, -32.0F, 40, 12, 104),
            PartPose.offsetAndRotation(12.0F, -21.0F, 83.0F, 0.0F, 0.0F, 0.0F));
        model.addOrReplaceChild("Frontbody", CubeListBuilder.create().texOffs(320, 80).addBox(-20.0F, -20.0F, -47.0F, 48, 48, 48),
            PartPose.offsetAndRotation(-4.0F, -28.0F, -21.0F, 0.0F, 0.0F, 0.0F));
        model.addOrReplaceChild("Mouth1", CubeListBuilder.create().texOffs(232, 160).addBox(-2.0F, -8.0F, -24.0F, 4, 16, 24),
            PartPose.offsetAndRotation(11.0F, -28.0F, -104.0F, -0.3839724F, -0.3839724F, (float) (-Math.PI / 4)));
        model.addOrReplaceChild("Tent54", CubeListBuilder.create().texOffs(80, 161).addBox(-4.0F, -4.0F, -32.0F, 8, 8, 32),
            PartPose.offsetAndRotation(37.0F, -51.0F, -191.0F, 0.0872665F, -0.0872665F, 0.0F));
        model.addOrReplaceChild("Tent62", CubeListBuilder.create().texOffs(80, 161).addBox(-4.0F, -4.0F, -32.0F, 8, 8, 32),
            PartPose.offsetAndRotation(-21.0F, -46.0F, -133.0F, (float) (-Math.PI / 12), 0.3490659F, 0.0F));
        model.addOrReplaceChild("Tent63", CubeListBuilder.create().texOffs(80, 161).addBox(-4.0F, -4.0F, -32.0F, 8, 8, 32),
            PartPose.offsetAndRotation(-31.0F, -54.0F, -159.5333F, -0.0872665F, 0.1745329F, 0.0F));
        model.addOrReplaceChild("Tent64", CubeListBuilder.create().texOffs(80, 161).addBox(-4.0F, -4.0F, -32.0F, 8, 8, 32),
            PartPose.offsetAndRotation(-36.0F, -57.0F, -188.0F, 0.0872665F, -0.0872665F, 0.0F));
        model.addOrReplaceChild("Tent58", CubeListBuilder.create().texOffs(80, 124).addBox(-2.0F, -2.0F, -32.0F, 4, 4, 32),
            PartPose.offsetAndRotation(40.0F, -36.0F, -308.0F, 0.3490659F, (float) (Math.PI / 12), 0.0F));
        model.addOrReplaceChild("Tent66", CubeListBuilder.create().texOffs(80, 124).addBox(-2.0F, -2.0F, -32.0F, 4, 4, 32),
            PartPose.offsetAndRotation(-31.0F, -51.0F, -250.0F, 0.0872665F, -0.0872665F, 0.0F));
        model.addOrReplaceChild("Tent67", CubeListBuilder.create().texOffs(80, 124).addBox(-2.0F, -2.0F, -32.0F, 4, 4, 32),
            PartPose.offsetAndRotation(-28.0F, -48.0F, -281.0F, (float) (Math.PI / 12), -0.1745329F, 0.0F));
        model.addOrReplaceChild("Tent68", CubeListBuilder.create().texOffs(80, 124).addBox(-2.0F, -2.0F, -32.0F, 4, 4, 32),
            PartPose.offsetAndRotation(-23.0F, -40.0F, -309.0F, 0.3490659F, (float) (-Math.PI / 12), 0.0F));
        model.addOrReplaceChild("Tent28", CubeListBuilder.create().texOffs(0, 57).addBox(-1.0F, -1.0F, -32.0F, 1, 1, 32),
            PartPose.offsetAndRotation(-17.0F, 50.0F, -307.0F, 0.0872665F, -0.1745329F, 0.0F));
        model.addOrReplaceChild("Tent51", CubeListBuilder.create().texOffs(80, 161).addBox(-4.0F, -4.0F, -32.0F, 8, 8, 32),
            PartPose.offsetAndRotation(14.0F, -38.0F, -105.0F, (float) (-Math.PI / 12), (float) (-Math.PI / 12), 0.0F));
        model.addOrReplaceChild("Tent52", CubeListBuilder.create().texOffs(80, 161).addBox(-4.0F, -4.0F, -32.0F, 8, 8, 32),
            PartPose.offsetAndRotation(22.0F, -46.0F, -134.0F, (float) (-Math.PI / 12), -0.3490659F, -0.0523599F));
        model.addOrReplaceChild("Tent53", CubeListBuilder.create().texOffs(80, 161).addBox(-4.0F, -4.0F, -32.0F, 8, 8, 32),
            PartPose.offsetAndRotation(32.0F, -54.0F, -161.0F, 0.0872665F, -0.1745329F, 0.0F));
        model.addOrReplaceChild("Tent65", CubeListBuilder.create().texOffs(80, 124).addBox(-2.0F, -2.0F, -32.0F, 4, 4, 32),
            PartPose.offsetAndRotation(-34.0F, -54.0F, -219.0F, 0.0872665F, -0.0872665F, 0.0F));
        model.addOrReplaceChild("Tent55", CubeListBuilder.create().texOffs(80, 124).addBox(-2.0F, -2.0F, -32.0F, 4, 4, 32),
            PartPose.offsetAndRotation(40.0F, -49.0F, -219.0F, 0.0872665F, -0.0872665F, 0.0F));
        model.addOrReplaceChild("Tent56", CubeListBuilder.create().texOffs(80, 124).addBox(-2.0F, -2.0F, -32.0F, 4, 4, 32),
            PartPose.offsetAndRotation(42.0F, -46.0F, -249.0F, 0.0872665F, -0.0872665F, 0.0F));
        model.addOrReplaceChild("Tent57", CubeListBuilder.create().texOffs(80, 124).addBox(-2.0F, -2.0F, -32.0F, 4, 4, 32),
            PartPose.offsetAndRotation(45.0F, -44.0F, -279.0F, (float) (Math.PI / 12), 0.1745329F, 0.0F));
        model.addOrReplaceChild("Sucktioncupright", CubeListBuilder.create().texOffs(80, 84).addBox(-8.0F, -4.0F, -32.0F, 16, 8, 32),
            PartPose.offsetAndRotation(-14.0F, -30.0F, -336.0F, 0.3490659F, (float) (-Math.PI / 12), 0.0F));
        model.addOrReplaceChild("Righteye", CubeListBuilder.create().texOffs(0, 458).addBox(-4.0F, -8.0F, -12.0F, 4, 16, 24),
            PartPose.offsetAndRotation(-20.0F, -24.0F, -90.0F, 0.0F, 0.0F, 0.0F));
        model.addOrReplaceChild("Mouth2", CubeListBuilder.create().texOffs(232, 92).addBox(-2.0F, -8.0F, -24.0F, 4, 16, 24),
            PartPose.offsetAndRotation(-12.0F, -28.0F, -104.0F, -0.3839724F, 0.3839724F, (float) (Math.PI / 4)));
        model.addOrReplaceChild("Mouth3", CubeListBuilder.create().texOffs(232, 12).addBox(-2.0F, -8.0F, -24.0F, 4, 16, 24),
            PartPose.offsetAndRotation(-10.0F, -12.0F, -104.0F, 0.3839724F, 0.3839724F, -0.8004762F));
        model.addOrReplaceChild("Mouth4", CubeListBuilder.create().texOffs(288, 427).addBox(-8.0F, -2.0F, -24.0F, 16, 4, 24),
            PartPose.offsetAndRotation(0.0F, -9.0F, -104.0F, 0.3839724F, 0.0F, 0.0F));
        model.addOrReplaceChild("Mouth5", CubeListBuilder.create().texOffs(288, 387).addBox(-2.0F, -8.0F, -24.0F, 4, 16, 24),
            PartPose.offsetAndRotation(11.0F, -12.0F, -104.0F, 0.3839724F, -0.3839724F, (float) (Math.PI / 4)));
        model.addOrReplaceChild("Mouth6", CubeListBuilder.create().texOffs(175, 160).addBox(-2.0F, -8.0F, -24.0F, 4, 16, 24),
            PartPose.offsetAndRotation(10.0F, -21.0F, -104.0F, 0.0F, -0.3839724F, 0.0F));
        model.addOrReplaceChild("Mouth7", CubeListBuilder.create().texOffs(232, 52).addBox(-2.0F, -8.0F, -24.0F, 4, 16, 24),
            PartPose.offsetAndRotation(-10.0F, -21.0F, -104.0F, 0.0F, 0.3839724F, 0.0F));
        model.addOrReplaceChild("Mouth8", CubeListBuilder.create().texOffs(232, 132).addBox(-8.0F, -2.0F, -24.0F, 16, 4, 24),
            PartPose.offsetAndRotation(0.0F, -31.0F, -104.0F, -0.3839724F, 0.0F, 0.0F));
        model.addOrReplaceChild("Tent61", CubeListBuilder.create().texOffs(80, 161).addBox(-4.0F, -4.0F, -32.0F, 8, 8, 32),
            PartPose.offsetAndRotation(-14.0F, -38.0F, -105.0F, (float) (-Math.PI / 12), (float) (Math.PI / 12), 0.0F));
        model.addOrReplaceChild("Tent38", CubeListBuilder.create().texOffs(0, 57).addBox(0.0F, 0.0F, -32.0F, 1, 1, 32),
            PartPose.offsetAndRotation(57.0F, 39.0F, -307.0F, 0.0F, 0.0F, 0.0F));
        model.addOrReplaceChild("Tent22", CubeListBuilder.create().texOffs(0, 162).addBox(-4.0F, -4.0F, -32.0F, 7, 7, 32),
            PartPose.offsetAndRotation(-21.0F, 0.0F, -133.0F, (float) (Math.PI / 12), 0.1745329F, 0.0F));
        model.addOrReplaceChild("Tent23", CubeListBuilder.create().texOffs(0, 162).addBox(-4.0F, -4.0F, -32.0F, 7, 7, 32),
            PartPose.offsetAndRotation(-26.0F, 8.0F, -161.0F, 0.3490659F, 0.0F, 0.0F));
        model.addOrReplaceChild("Tent24", CubeListBuilder.create().texOffs(0, 125).addBox(-3.0F, -3.0F, -32.0F, 5, 5, 32),
            PartPose.offsetAndRotation(-26.0F, 19.0F, -191.0F, 0.3490659F, 0.0F, 0.0F));
        model.addOrReplaceChild("Tent25", CubeListBuilder.create().texOffs(0, 125).addBox(-3.0F, -3.0F, -32.0F, 5, 5, 32),
            PartPose.offsetAndRotation(-26.0F, 29.0F, -219.0F, (float) (Math.PI / 12), -0.0872665F, 0.0F));
        model.addOrReplaceChild("Tent26", CubeListBuilder.create().texOffs(0, 90).addBox(-2.0F, -2.0F, -32.0F, 3, 3, 32),
            PartPose.offsetAndRotation(-24.0F, 37.0F, -248.0F, (float) (Math.PI / 12), -0.0872665F, 0.0F));
        model.addOrReplaceChild("Tent27", CubeListBuilder.create().texOffs(0, 90).addBox(-2.0F, -2.0F, -32.0F, 3, 3, 32),
            PartPose.offsetAndRotation(-22.0F, 45.0F, -277.0F, 0.1745329F, -0.1745329F, 0.0F));
        model.addOrReplaceChild("Tooth1", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, 0.0F, -8.0F, 1, 1, 8),
            PartPose.offsetAndRotation(-7.0F, -7.0F, -119.0F, -0.1745329F, -0.3490659F, 0.0F));
        model.addOrReplaceChild("Tent48", CubeListBuilder.create().texOffs(0, 57).addBox(0.0F, 0.0F, -32.0F, 1, 1, 32),
            PartPose.offsetAndRotation(82.0F, -5.0F, -302.0F, 0.0872665F, (float) (Math.PI / 12), 0.0F));
        model.addOrReplaceChild("Tent32", CubeListBuilder.create().texOffs(0, 162).addBox(-4.0F, -4.0F, -32.0F, 7, 7, 32),
            PartPose.offsetAndRotation(24.0F, 0.0F, -134.0F, (float) (Math.PI / 12), -0.3490659F, 0.0F));
        model.addOrReplaceChild("Tent33", CubeListBuilder.create().texOffs(0, 161).addBox(-4.0F, -4.0F, -32.0F, 7, 7, 32),
            PartPose.offsetAndRotation(34.0F, 8.0F, -162.0F, 0.3490659F, (float) (-Math.PI / 12), 0.0F));
        model.addOrReplaceChild("Tent34", CubeListBuilder.create().texOffs(0, 125).addBox(-2.0F, -2.0F, -32.0F, 5, 5, 32),
            PartPose.offsetAndRotation(41.0F, 18.0F, -190.0F, (float) (Math.PI / 12), (float) (-Math.PI / 12), 0.0F));
        model.addOrReplaceChild("Tent35", CubeListBuilder.create().texOffs(0, 125).addBox(-2.0F, -2.0F, -32.0F, 5, 5, 32),
            PartPose.offsetAndRotation(49.0F, 26.0F, -218.0F, 0.1745329F, -0.1745329F, 0.0F));
        model.addOrReplaceChild("Tent36", CubeListBuilder.create().texOffs(0, 90).addBox(-1.0F, -1.0F, -32.0F, 3, 3, 32),
            PartPose.offsetAndRotation(54.0F, 31.0F, -247.0F, 0.1745329F, -0.0872665F, 0.0F));
        model.addOrReplaceChild("Tent37", CubeListBuilder.create().texOffs(0, 90).addBox(-1.0F, -1.0F, -32.0F, 3, 3, 32),
            PartPose.offsetAndRotation(57.0F, 36.0F, -276.0F, 0.0872665F, 0.0F, 0.0F));
        model.addOrReplaceChild("Jet", CubeListBuilder.create().texOffs(80, 42).addBox(-5.0F, -5.0F, -32.0F, 10, 10, 32),
            PartPose.offsetAndRotation(0.0F, -7.0F, -64.0F, 0.3490659F, 0.0F, 0.0F));
        model.addOrReplaceChild("Tent41", CubeListBuilder.create().texOffs(0, 162).addBox(-4.0F, -4.0F, -32.0F, 7, 7, 32),
            PartPose.offsetAndRotation(16.0F, -23.0F, -105.0F, 0.0872665F, -0.4363323F, 0.0F));
        model.addOrReplaceChild("Tent42", CubeListBuilder.create().texOffs(0, 162).addBox(-4.0F, -4.0F, -32.0F, 7, 7, 32),
            PartPose.offsetAndRotation(28.0F, -21.0F, -132.0F, 0.0872665F, (float) (-Math.PI / 6), 0.0F));
        model.addOrReplaceChild("Tent43", CubeListBuilder.create().texOffs(0, 162).addBox(-4.0F, -4.0F, -32.0F, 7, 7, 32),
            PartPose.offsetAndRotation(43.0F, -18.0F, -159.0F, 0.0872665F, -0.6108652F, 0.0F));
        model.addOrReplaceChild("Tent44", CubeListBuilder.create().texOffs(0, 125).addBox(-2.0F, -2.0F, -32.0F, 5, 5, 32),
            PartPose.offsetAndRotation(60.0F, -16.0F, -185.0F, 0.0872665F, -0.4363323F, 0.0F));
        model.addOrReplaceChild("Tent45", CubeListBuilder.create().texOffs(0, 125).addBox(-2.0F, -2.0F, -32.0F, 5, 5, 32),
            PartPose.offsetAndRotation(73.0F, -13.0F, -213.0F, 0.0872665F, (float) (-Math.PI / 12), 0.0F));
        model.addOrReplaceChild("Tent46", CubeListBuilder.create().texOffs(0, 90).addBox(-1.0F, -1.0F, -32.0F, 3, 3, 32),
            PartPose.offsetAndRotation(81.0F, -10.0F, -242.0F, 0.0872665F, -0.0872665F, 0.0F));
        model.addOrReplaceChild("Tent47", CubeListBuilder.create().texOffs(0, 90).addBox(-1.0F, -1.0F, -32.0F, 3, 3, 32),
            PartPose.offsetAndRotation(84.0F, -7.0F, -272.0F, 0.0872665F, 0.0872665F, 0.0F));
        model.addOrReplaceChild("Tent21", CubeListBuilder.create().texOffs(0, 162).addBox(-4.0F, -4.0F, -32.0F, 7, 7, 32),
            PartPose.offsetAndRotation(-14.0F, -8.0F, -105.0F, (float) (Math.PI / 12), (float) (Math.PI / 12), 0.0F));
        model.addOrReplaceChild("Tent11", CubeListBuilder.create().texOffs(0, 162).addBox(-4.0F, -4.0F, -32.0F, 7, 7, 32),
            PartPose.offsetAndRotation(-14.0F, -23.0F, -105.0F, 0.0872665F, 0.4363323F, 0.0F));
        model.addOrReplaceChild("Tent12", CubeListBuilder.create().texOffs(0, 162).addBox(-4.0F, -4.0F, -32.0F, 7, 7, 32),
            PartPose.offsetAndRotation(-26.0F, -20.0F, -132.0F, 0.0872665F, 0.3490659F, 0.0F));
        model.addOrReplaceChild("Tent13", CubeListBuilder.create().texOffs(0, 162).addBox(-4.0F, -4.0F, -32.0F, 7, 7, 32),
            PartPose.offsetAndRotation(-36.0F, -17.0F, -160.0F, 0.0872665F, (float) (Math.PI / 12), 0.0F));
        model.addOrReplaceChild("Tent14", CubeListBuilder.create().texOffs(0, 125).addBox(-2.0F, -2.0F, -32.0F, 5, 5, 32),
            PartPose.offsetAndRotation(-44.0F, -15.0F, -188.0F, 0.0872665F, 0.4363323F, 0.0F));
        model.addOrReplaceChild("Tent15", CubeListBuilder.create().texOffs(0, 125).addBox(-2.0F, -2.0F, -32.0F, 5, 5, 32),
            PartPose.offsetAndRotation(-57.0F, -12.0F, -217.0F, 0.0872665F, (float) (Math.PI / 12), 0.0F));
        model.addOrReplaceChild("Tent16", CubeListBuilder.create().texOffs(0, 90).addBox(-1.0F, -1.0F, -32.0F, 3, 3, 32),
            PartPose.offsetAndRotation(-65.0F, -9.0F, -246.0F, 0.0872665F, 0.0872665F, 0.0F));
        model.addOrReplaceChild("Tent31", CubeListBuilder.create().texOffs(0, 162).addBox(-4.0F, -4.0F, -32.0F, 7, 7, 32),
            PartPose.offsetAndRotation(16.0F, -8.0F, -105.0F, (float) (Math.PI / 12), (float) (-Math.PI / 12), 0.0F));
        model.addOrReplaceChild("Tent18", CubeListBuilder.create().texOffs(0, 57).addBox(-1.0F, -1.0F, -32.0F, 1, 1, 32),
            PartPose.offsetAndRotation(-62.0F, -3.0F, -307.0F, 0.0872665F, -0.1745329F, 0.0F));
        model.addOrReplaceChild("Tooth2", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, 0.0F, -8.0F, 1, 1, 8),
            PartPose.offsetAndRotation(-3.0F, -6.0F, -117.0F, -0.3490659F, 0.0F, 0.0F));
        model.addOrReplaceChild("Tooth3", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, 0.0F, -8.0F, 1, 1, 8),
            PartPose.offsetAndRotation(-1.0F, -6.0F, -117.0F, -0.3490659F, 0.0F, 0.0F));
        model.addOrReplaceChild("Tooth4", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, 0.0F, -8.0F, 1, 1, 8),
            PartPose.offsetAndRotation(1.0F, -6.0F, -117.0F, -0.3490659F, 0.0F, 0.0F));
        model.addOrReplaceChild("Tooth5", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, 0.0F, -8.0F, 1, 1, 8),
            PartPose.offsetAndRotation(3.0F, -6.0F, -117.0F, -0.3490659F, 0.0F, 0.0F));
        model.addOrReplaceChild("Tooth6", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, 0.0F, -8.0F, 1, 1, 8),
            PartPose.offsetAndRotation(5.0F, -6.0F, -117.0F, -0.3490659F, 0.0F, 0.0F));
        model.addOrReplaceChild("Tooth7", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, 0.0F, -8.0F, 1, 1, 8),
            PartPose.offsetAndRotation(9.0F, -7.0F, -118.0F, -0.3490659F, 0.1745329F, 0.0F));
        model.addOrReplaceChild("Tooth8", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, 0.0F, -8.0F, 1, 1, 8),
            PartPose.offsetAndRotation(10.0F, -9.0F, -119.0F, -0.3490659F, 0.1745329F, 0.0F));
        model.addOrReplaceChild("Tooth9", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, 0.0F, -8.0F, 1, 1, 8),
            PartPose.offsetAndRotation(12.0F, -10.0F, -118.0F, -0.3490659F, 0.1745329F, 0.0F));
        model.addOrReplaceChild("Tooth10", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, 0.0F, -8.0F, 1, 1, 8),
            PartPose.offsetAndRotation(14.0F, -11.0F, -118.0F, -0.3490659F, 0.1745329F, 0.0F));
        model.addOrReplaceChild("Tooth11", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, 0.0F, -8.0F, 1, 1, 8),
            PartPose.offsetAndRotation(15.0F, -16.0F, -120.0F, 0.0F, 0.3490659F, 0.0F));
        model.addOrReplaceChild("Tooth12", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, 0.0F, -8.0F, 1, 1, 8),
            PartPose.offsetAndRotation(15.0F, -18.0F, -120.0F, 0.0F, 0.3490659F, 0.0F));
        model.addOrReplaceChild("Tooth13", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, 0.0F, -8.0F, 1, 1, 8),
            PartPose.offsetAndRotation(15.0F, -20.0F, -120.0F, 0.0F, 0.3490659F, 0.0F));
        model.addOrReplaceChild("Tooth14", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, 0.0F, -8.0F, 1, 1, 8),
            PartPose.offsetAndRotation(15.0F, -22.0F, -120.0F, 0.0F, 0.3490659F, 0.0F));
        model.addOrReplaceChild("Tooth15", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, 0.0F, -8.0F, 1, 1, 8),
            PartPose.offsetAndRotation(15.0F, -24.0F, -120.0F, 0.0F, 0.3490659F, 0.0F));
        model.addOrReplaceChild("Tooth16", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, 0.0F, -8.0F, 1, 1, 8),
            PartPose.offsetAndRotation(15.0F, -26.0F, -120.0F, 0.0F, 0.3490659F, 0.0F));
        model.addOrReplaceChild("Tooth17", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, 0.0F, -8.0F, 1, 1, 8),
            PartPose.offsetAndRotation(15.0F, -28.0F, -120.0F, 0.0F, 0.3490659F, 0.0F));
        model.addOrReplaceChild("Tooth18", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, 0.0F, -8.0F, 1, 1, 8),
            PartPose.offsetAndRotation(13.0F, -31.0F, -122.0F, 0.1745329F, 0.3490659F, 0.0F));
        model.addOrReplaceChild("Tooth19", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, 0.0F, -8.0F, 1, 1, 8),
            PartPose.offsetAndRotation(11.0F, -33.0F, -122.0F, 0.1745329F, 0.3490659F, 0.0F));
        model.addOrReplaceChild("Tooth20", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, 0.0F, -8.0F, 1, 1, 8),
            PartPose.offsetAndRotation(9.0F, -35.0F, -122.0F, 0.1745329F, 0.3490659F, 0.0F));
        model.addOrReplaceChild("Tooth21", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, 0.0F, -8.0F, 1, 1, 8),
            PartPose.offsetAndRotation(9.0F, -35.0F, -122.0F, 0.1745329F, 0.3490659F, 0.0F));
        model.addOrReplaceChild("Tooth22", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, 0.0F, -8.0F, 1, 1, 8),
            PartPose.offsetAndRotation(5.0F, -37.0F, -122.0F, 0.3490659F, 0.0F, 0.0F));
        model.addOrReplaceChild("Tooth23", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, 0.0F, -8.0F, 1, 1, 8),
            PartPose.offsetAndRotation(3.0F, -37.0F, -122.0F, 0.3490659F, 0.0F, 0.0F));
        model.addOrReplaceChild("Tooth24", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, 0.0F, -8.0F, 1, 1, 8),
            PartPose.offsetAndRotation(1.0F, -37.0F, -122.0F, 0.3490659F, 0.0F, 0.0F));
        model.addOrReplaceChild("Tooth25", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, 0.0F, -8.0F, 1, 1, 8),
            PartPose.offsetAndRotation(-1.0F, -37.0F, -122.0F, 0.3490659F, 0.0F, 0.0F));
        model.addOrReplaceChild("Tooth26", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, 0.0F, -8.0F, 1, 1, 8),
            PartPose.offsetAndRotation(-3.0F, -37.0F, -122.0F, 0.3490659F, 0.0F, 0.0F));
        model.addOrReplaceChild("Tooth27", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, 0.0F, -8.0F, 1, 1, 8),
            PartPose.offsetAndRotation(-5.0F, -37.0F, -122.0F, 0.3490659F, 0.0F, 0.0F));
        model.addOrReplaceChild("Tooth28", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, 0.0F, -8.0F, 1, 1, 8),
            PartPose.offsetAndRotation(-8.0F, -36.0F, -122.0F, 0.3490659F, -0.1745329F, 0.0F));
        model.addOrReplaceChild("Tooth29", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, 0.0F, -8.0F, 1, 1, 8),
            PartPose.offsetAndRotation(-11.0F, -34.0F, -122.0F, 0.3490659F, -0.1745329F, 0.0F));
        model.addOrReplaceChild("Tooth30", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, 0.0F, -8.0F, 1, 1, 8),
            PartPose.offsetAndRotation(-13.0F, -32.0F, -122.0F, 0.3490659F, -0.1745329F, 0.0F));
        model.addOrReplaceChild("Tooth31", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, 0.0F, -8.0F, 1, 1, 8),
            PartPose.offsetAndRotation(-14.0F, -30.0F, -122.0F, 0.3490659F, -0.1745329F, 0.0F));
        model.addOrReplaceChild("Tooth32", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, 0.0F, -8.0F, 1, 1, 8),
            PartPose.offsetAndRotation(-16.0F, -26.0F, -122.0F, 0.0F, -0.3490659F, 0.0F));
        model.addOrReplaceChild("Tooth33", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, 0.0F, -8.0F, 1, 1, 8),
            PartPose.offsetAndRotation(-16.0F, -24.0F, -122.0F, 0.0F, -0.3490659F, 0.0F));
        model.addOrReplaceChild("Tooth34", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, 0.0F, -8.0F, 1, 1, 8),
            PartPose.offsetAndRotation(-16.0F, -22.0F, -122.0F, 0.0F, -0.3490659F, 0.0F));
        model.addOrReplaceChild("Tooth35", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, 0.0F, -8.0F, 1, 1, 8),
            PartPose.offsetAndRotation(-16.0F, -20.0F, -122.0F, 0.0F, -0.3490659F, 0.0F));
        model.addOrReplaceChild("Tooth36", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, 0.0F, -8.0F, 1, 1, 8),
            PartPose.offsetAndRotation(-16.0F, -18.0F, -122.0F, 0.0F, -0.3490659F, 0.0F));
        model.addOrReplaceChild("Tooth37", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, 0.0F, -8.0F, 1, 1, 8),
            PartPose.offsetAndRotation(-16.0F, -16.0F, -122.0F, 0.0F, -0.3490659F, 0.0F));
        model.addOrReplaceChild("Tooth38", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, 0.0F, -8.0F, 1, 1, 8),
            PartPose.offsetAndRotation(-15.0F, -12.0F, -120.0F, -0.1745329F, -0.3490659F, 0.0F));
        model.addOrReplaceChild("Tooth39", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, 0.0F, -8.0F, 1, 1, 8),
            PartPose.offsetAndRotation(-13.0F, -10.0F, -120.0F, -0.1745329F, -0.3490659F, 0.0F));
        model.addOrReplaceChild("Tooth40", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, 0.0F, -8.0F, 1, 1, 8),
            PartPose.offsetAndRotation(-11.0F, -8.0F, -120.0F, -0.1745329F, -0.3490659F, 0.0F));
        model.addOrReplaceChild("Tooth41", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, 0.0F, -8.0F, 1, 1, 8),
            PartPose.offsetAndRotation(-9.0F, -7.0F, -119.0F, -0.1745329F, -0.3490659F, 0.0F));
        model.addOrReplaceChild("Tent17", CubeListBuilder.create().texOffs(0, 90).addBox(-1.0F, -1.0F, -32.0F, 3, 3, 32),
            PartPose.offsetAndRotation(-68.0F, -6.0F, -277.0F, 0.0872665F, -0.1745329F, 0.0F));
        return LayerDefinition.create(mesh, 512, 512).bakeRoot();
    }
}
