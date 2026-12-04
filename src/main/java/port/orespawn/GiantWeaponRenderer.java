package port.orespawn;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.special.NoDataSpecialModelRenderer;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Unit;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterSpecialModelRendererEvent;
import org.joml.Vector3fc;

/**
 * 3D in-hand models of the giant weapons, generated from the 1.7.10 ModelBertha / ModelSlice / ModelHammy /
 * ModelBattleAxe / ModelQueenBattleAxe / ModelChainsaw. The classic IItemRenderer drew them with render(1.0F)
 * and glScalef(scale), i.e. one model pixel = scale blocks; the same size is kept here (pixel x scale x 16).
 * Inventory, ground and item frames keep the flat icon (select on display_context in the item JSON).
 */
@EventBusSubscriber(modid = "orespawn", value = Dist.CLIENT)
public final class GiantWeaponRenderer implements NoDataSpecialModelRenderer {
    /** mesh, texture, classic scale, model-pixel Y of the hand, true when the model points along -Z (chainsaw). */
    record Spec(Supplier<ModelPart> mesh, String texture, float scale, float grip, boolean alongZ) {}

    static final Map<String, Spec> SPECS = Map.of(
        "bertha", new Spec(ClassicMeshes::WeaponBertha, "bertha", 0.25f, 0, false),
        "slice", new Spec(ClassicMeshes::WeaponSlice, "slice", 0.3f, 0, false),
        "royal", new Spec(ClassicMeshes::WeaponSlice, "royal", 0.35f, 0, false),
        "hammy", new Spec(ClassicMeshes::WeaponHammy, "hammy", 0.15f, 18, false),
        "battle_axe", new Spec(ClassicMeshes::WeaponBattleAxe, "battle_axe", 0.35f, 8, false),
        "queen_battle_axe", new Spec(ClassicMeshes::WeaponQueenBattleAxe, "queen_battle_axe", 0.35f, 8, false),
        "chainsaw", new Spec(ClassicMeshes::WeaponChainsaw, "chainsaw", 0.25f, 6, true));

    static final class WeaponModel extends Model<Unit> {
        WeaponModel(ModelPart root) { super(root, RenderTypes::entityCutout); }
    }

    private final WeaponModel model;
    private final Spec spec;
    private final Identifier texture;

    GiantWeaponRenderer(Spec spec) {
        this.spec = spec;
        this.model = new WeaponModel(spec.mesh().get());
        this.texture = Identifier.fromNamespaceAndPath("orespawn", "textures/entity/weapon/" + spec.texture() + ".png");
    }

    @Override public void submit(PoseStack pose, SubmitNodeCollector collector, int light, int overlay, boolean glint, int outline) {
        pose.pushPose();
        // Hand point of a vanilla handheld sword sprite, blade diagonally up and away like the sprite.
        pose.translate(0.2f, 0.2f, 0.5f);
        pose.mulPose(Axis.ZP.rotationDegrees(-45));
        float k = spec.scale() * 16;
        pose.scale(k, -k, -k);
        pose.translate(0, -spec.grip() / 16f, 0);
        if (spec.alongZ()) pose.mulPose(Axis.XP.rotationDegrees(-90));
        collector.order(0).submitModel(model, Unit.INSTANCE, pose, texture, light, overlay, outline, null);
        if (glint) collector.order(1).submitModel(model, Unit.INSTANCE, pose, RenderTypes.entityGlint(), light, overlay, outline, null);
        pose.popPose();
    }

    @Override public void getExtents(Consumer<Vector3fc> output) {
        model.root().getExtentsForGui(new PoseStack(), output);
    }

    public record Unbaked(String weapon) implements NoDataSpecialModelRenderer.Unbaked {
        public static final MapCodec<Unbaked> MAP_CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
            Codec.STRING.fieldOf("weapon").forGetter(Unbaked::weapon)).apply(i, Unbaked::new));
        @Override public MapCodec<Unbaked> type() { return MAP_CODEC; }
        @Override public GiantWeaponRenderer bake(SpecialModelRenderer.BakingContext context) {
            return new GiantWeaponRenderer(SPECS.getOrDefault(weapon, SPECS.get("bertha")));
        }
    }

    @SubscribeEvent public static void register(RegisterSpecialModelRendererEvent event) {
        event.register(Identifier.fromNamespaceAndPath("orespawn", "giant_weapon"), Unbaked.MAP_CODEC);
    }
}
