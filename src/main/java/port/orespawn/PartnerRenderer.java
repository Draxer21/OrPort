package port.orespawn;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.renderer.entity.ArmorModelSet;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.resources.Identifier;

/**
 * Girlfriend and Boyfriend as a vanilla humanoid (the classic ModelBiped is the same 64x32 biped), so the stock
 * layers draw what they hold in their hands and the armour they wear, like RenderGirlfriend/RenderBoyfriend did.
 * Sitting, or squatting in a dance, uses the riding pose, as the classic model did.
 */
final class PartnerRenderer extends HumanoidMobRenderer<ClassicPartners.Partner, PartnerRenderer.State, HumanoidModel<PartnerRenderer.State>> {
    static final class State extends HumanoidRenderState {
        int skin;
    }

    private final Identifier[] skins;

    PartnerRenderer(EntityRendererProvider.Context context, Identifier[] skins) {
        super(context, new HumanoidModel<>(LayerDefinition.create(HumanoidModel.createMesh(CubeDeformation.NONE, 0F), 64, 32).bakeRoot()), 0.45F);
        this.skins = skins;
        addLayer(new HumanoidArmorLayer<>(this, ArmorModelSet.bake(ModelLayers.ZOMBIE_ARMOR, context.getModelSet(), HumanoidModel::new),
            context.getEquipmentRenderer()));
    }

    @Override public State createRenderState() { return new State(); }

    @Override public void extractRenderState(ClassicPartners.Partner partner, State state, float partialTick) {
        super.extractRenderState(partner, state, partialTick);
        state.skin = partner.textureIndex();
        if (partner.isResting() || partner.danceSquat()) state.isPassenger = true;
    }

    @Override public Identifier getTextureLocation(State state) {
        return skins[Math.floorMod(state.skin, skins.length)];
    }
}
