package com.rehmanyt.rcclient;

import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;

public final class RCCosmeticFeatureRenderer extends FeatureRenderer<PlayerEntityRenderState, PlayerEntityModel> {
    private static final Identifier GOLD = Identifier.ofVanilla("textures/block/gold_block.png");
    private static final Identifier RED = Identifier.ofVanilla("textures/block/red_wool.png");
    private static final Identifier PURPLE = Identifier.ofVanilla("textures/block/purple_wool.png");
    private static final Identifier AMETHYST = Identifier.ofVanilla("textures/block/amethyst_block.png");

    private final ModelPart crown;
    private final ModelPart cape;
    private final ModelPart pet;

    public RCCosmeticFeatureRenderer(FeatureRendererContext<PlayerEntityRenderState, PlayerEntityModel> context) {
        super(context);
        this.crown = createPart(
                ModelPartBuilder.create()
                        .uv(0, 0).cuboid(-4.5F, -10.0F, -4.5F, 9.0F, 2.0F, 9.0F)
                        .uv(0, 12).cuboid(-3.5F, -13.0F, -3.5F, 2.0F, 3.0F, 2.0F)
                        .uv(0, 12).cuboid(-1.0F, -14.0F, -1.0F, 2.0F, 4.0F, 2.0F)
                        .uv(0, 12).cuboid(1.5F, -13.0F, 1.5F, 2.0F, 3.0F, 2.0F));
        this.cape = createPart(ModelPartBuilder.create()
                .uv(0, 0).cuboid(-5.0F, -1.0F, 2.2F, 10.0F, 16.0F, 1.0F));
        this.pet = createPart(ModelPartBuilder.create()
                .uv(0, 0).cuboid(5.0F, -7.0F, -2.0F, 4.0F, 4.0F, 4.0F)
                .uv(0, 10).cuboid(5.5F, -10.0F, -1.5F, 3.0F, 3.0F, 3.0F)
                .uv(0, 18).cuboid(6.0F, -11.5F, -1.0F, 1.0F, 2.0F, 1.0F)
                .uv(0, 18).cuboid(7.0F, -11.5F, 0.0F, 1.0F, 2.0F, 1.0F)
                .uv(0, 22).cuboid(5.5F, -3.0F, -1.5F, 1.0F, 3.0F, 1.0F)
                .uv(0, 22).cuboid(8.0F, -3.0F, -1.5F, 1.0F, 3.0F, 1.0F));
    }

    private static ModelPart createPart(ModelPartBuilder builder) {
        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();
        root.addChild("cosmetic", builder, ModelTransform.NONE);
        return TexturedModelData.of(data, 64, 64).createModel().getChild("cosmetic");
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumerProvider consumers, int light,
                       PlayerEntityRenderState state, float limbAngle, float limbDistance) {
        if (state.invisible || state.spectator) return;

        String crownStyle = RCClient.getCrownStyle();
        if (!"None".equals(crownStyle)) {
            matrices.push();
            getContextModel().head.rotate(matrices);
            crown.render(matrices, consumers.getBuffer(RenderLayer.getEntityCutoutNoCull(GOLD)), light,
                    net.minecraft.client.render.OverlayTexture.DEFAULT_UV);
            matrices.pop();
        }

        String capeStyle = RCClient.getCapeStyle();
        if (!"None".equals(capeStyle)) {
            matrices.push();
            getContextModel().body.rotate(matrices);
            matrices.translate(0.0, 0.0, 0.0);
            cape.render(matrices, consumers.getBuffer(RenderLayer.getEntityCutoutNoCull(
                    capeStyle.contains("Galaxy") ? PURPLE : RED)), light,
                    net.minecraft.client.render.OverlayTexture.DEFAULT_UV);
            matrices.pop();
        }

        String petStyle = RCClient.getPetStyle();
        if (!"None".equals(petStyle)) {
            matrices.push();
            getContextModel().body.rotate(matrices);
            matrices.translate(0.0, (Math.sin(state.age * 0.12F) * 0.04F), 0.0);
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees((float) Math.sin(state.age * 0.06F) * 8.0F));
            pet.render(matrices, consumers.getBuffer(RenderLayer.getEntityCutoutNoCull(
                    petStyle.contains("Dragon") ? AMETHYST : petStyle.contains("Bee") ? GOLD : RED)), light,
                    net.minecraft.client.render.OverlayTexture.DEFAULT_UV);
            matrices.pop();
        }
    }
}
