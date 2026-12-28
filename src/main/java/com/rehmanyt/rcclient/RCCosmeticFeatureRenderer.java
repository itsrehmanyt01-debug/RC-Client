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
    private static final Identifier RED_GOLD = Identifier.ofVanilla("textures/block/redstone_block.png");
    private static final Identifier AMETHYST = Identifier.ofVanilla("textures/block/amethyst_block.png");
    private static final Identifier NETHERITE = Identifier.ofVanilla("textures/block/netherite_block.png");
    private static final Identifier RED = Identifier.ofVanilla("textures/block/red_wool.png");
    private static final Identifier PURPLE = Identifier.ofVanilla("textures/block/purple_wool.png");
    private static final Identifier ORANGE = Identifier.ofVanilla("textures/block/orange_wool.png");
    private static final Identifier WHITE = Identifier.ofVanilla("textures/block/white_wool.png");
    private static final Identifier YELLOW = Identifier.ofVanilla("textures/block/yellow_wool.png");

    private final ModelPart royalCrown;
    private final ModelPart flameCrown;
    private final ModelPart shadowCrown;
    private final ModelPart cape;
    private final ModelPart dragon;
    private final ModelPart dragonWings;
    private final ModelPart fox;
    private final ModelPart bee;
    private final ModelPart beeWings;

    public RCCosmeticFeatureRenderer(FeatureRendererContext<PlayerEntityRenderState, PlayerEntityModel> context) {
        super(context);
        royalCrown = part(ModelPartBuilder.create()
                .uv(0, 0).cuboid(-4.5F, -10.0F, -4.5F, 9.0F, 2.0F, 9.0F)
                .uv(0, 12).cuboid(-3.5F, -13.0F, -3.5F, 2.0F, 3.0F, 2.0F)
                .uv(0, 12).cuboid(-1.0F, -14.0F, -1.0F, 2.0F, 4.0F, 2.0F)
                .uv(0, 12).cuboid(1.5F, -13.0F, 1.5F, 2.0F, 3.0F, 2.0F));
        flameCrown = part(ModelPartBuilder.create()
                .uv(0, 0).cuboid(-4.5F, -10.0F, -4.5F, 9.0F, 2.0F, 9.0F)
                .uv(0, 12).cuboid(-3.5F, -14.0F, -3.5F, 2.0F, 4.0F, 2.0F)
                .uv(0, 12).cuboid(-1.0F, -15.0F, -1.0F, 2.0F, 5.0F, 2.0F)
                .uv(0, 12).cuboid(1.5F, -14.0F, 1.5F, 2.0F, 4.0F, 2.0F)
                .uv(0, 12).cuboid(-3.5F, -13.0F, 1.5F, 2.0F, 3.0F, 2.0F));
        shadowCrown = part(ModelPartBuilder.create()
                .uv(0, 0).cuboid(-4.5F, -10.0F, -4.5F, 9.0F, 2.0F, 9.0F)
                .uv(0, 12).cuboid(-3.5F, -13.0F, -3.5F, 2.0F, 3.0F, 2.0F)
                .uv(0, 12).cuboid(-1.0F, -14.0F, -1.0F, 2.0F, 4.0F, 2.0F)
                .uv(0, 12).cuboid(1.5F, -13.0F, 1.5F, 2.0F, 3.0F, 2.0F)
                .uv(0, 12).cuboid(-3.5F, -13.0F, 1.5F, 2.0F, 3.0F, 2.0F));
        cape = part(ModelPartBuilder.create()
                .uv(0, 0).cuboid(-5.0F, -1.0F, 2.2F, 10.0F, 16.0F, 1.0F)
                .uv(0, 18).cuboid(-4.0F, 0.0F, 2.0F, 8.0F, 13.0F, 0.5F));
        dragon = part(ModelPartBuilder.create()
                .uv(0, 0).cuboid(-2.0F, -5.0F, -2.0F, 4.0F, 4.0F, 4.0F)
                .uv(0, 8).cuboid(-1.5F, -8.0F, -1.5F, 3.0F, 3.0F, 3.0F)
                .uv(0, 16).cuboid(-1.0F, -9.5F, -1.0F, 1.0F, 2.0F, 1.0F)
                .uv(0, 16).cuboid(1.0F, -9.5F, -1.0F, 1.0F, 2.0F, 1.0F)
                .uv(0, 20).cuboid(-2.5F, -2.0F, 1.0F, 1.0F, 3.0F, 1.0F)
                .uv(0, 20).cuboid(1.5F, -2.0F, 1.0F, 1.0F, 3.0F, 1.0F));
        dragonWings = part(ModelPartBuilder.create()
                .uv(0, 0).cuboid(-7.0F, -5.0F, 0.0F, 5.0F, 1.0F, 4.0F)
                .uv(0, 0).cuboid(2.0F, -5.0F, 0.0F, 5.0F, 1.0F, 4.0F));
        fox = part(ModelPartBuilder.create()
                .uv(0, 0).cuboid(-2.0F, -5.0F, -2.0F, 4.0F, 4.0F, 4.0F)
                .uv(0, 8).cuboid(-1.5F, -8.0F, -2.5F, 3.0F, 3.0F, 3.0F)
                .uv(0, 16).cuboid(-1.5F, -11.0F, -2.5F, 1.0F, 3.0F, 1.0F)
                .uv(0, 16).cuboid(0.5F, -11.0F, -2.5F, 1.0F, 3.0F, 1.0F)
                .uv(0, 22).cuboid(-1.0F, -2.0F, 2.0F, 2.0F, 2.0F, 5.0F));
        bee = part(ModelPartBuilder.create()
                .uv(0, 0).cuboid(-2.0F, -5.0F, -2.0F, 4.0F, 4.0F, 4.0F)
                .uv(0, 8).cuboid(-1.5F, -8.0F, -1.5F, 3.0F, 3.0F, 3.0F)
                .uv(0, 16).cuboid(-1.0F, -9.5F, -1.0F, 1.0F, 2.0F, 1.0F)
                .uv(0, 16).cuboid(1.0F, -9.5F, -1.0F, 1.0F, 2.0F, 1.0F));
        beeWings = part(ModelPartBuilder.create()
                .uv(0, 0).cuboid(-5.0F, -8.0F, 0.0F, 3.0F, 1.0F, 3.0F)
                .uv(0, 0).cuboid(2.0F, -8.0F, 0.0F, 3.0F, 1.0F, 3.0F));
    }

    private static ModelPart part(ModelPartBuilder builder) {
        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();
        root.addChild("cosmetic", builder, ModelTransform.NONE);
        return TexturedModelData.of(data, 64, 64).createModel().getChild("cosmetic");
    }

    private static void draw(ModelPart model, MatrixStack matrices, VertexConsumerProvider consumers,
                             int light, Identifier texture) {
        model.render(matrices, consumers.getBuffer(RenderLayer.getEntityCutoutNoCull(texture)), light,
                net.minecraft.client.render.OverlayTexture.DEFAULT_UV);
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumerProvider consumers, int light,
                       PlayerEntityRenderState state, float limbAngle, float limbDistance) {
        if (state.invisible || state.spectator) return;
        float age = state.age;

        String crown = RCClient.getCrownStyle();
        if (!"None".equals(crown)) {
            matrices.push();
            getContextModel().head.rotate(matrices);
            if (crown.contains("Flame")) draw(flameCrown, matrices, consumers, light, RED_GOLD);
            else if (crown.contains("Shadow")) draw(shadowCrown, matrices, consumers, light, NETHERITE);
            else draw(royalCrown, matrices, consumers, light, GOLD);
            matrices.pop();
        }

        String capeStyle = RCClient.getCapeStyle();
        if (!"None".equals(capeStyle)) {
            matrices.push();
            getContextModel().body.rotate(matrices);
            float swing = (float) Math.sin(age * 0.12F) * (capeStyle.contains("Animated") ? 13.0F : 2.0F);
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(6.0F + swing));
            draw(cape, matrices, consumers, light, capeStyle.contains("Galaxy") ? PURPLE : RED);
            matrices.pop();
        }

        String pet = RCClient.getPetStyle();
        if (!"None".equals(pet)) {
            matrices.push();
            getContextModel().body.rotate(matrices);
            matrices.translate(0.0, (Math.sin(age * 0.12F) * 0.045F), 0.0);
            matrices.translate(0.0, -0.20, 0.0);
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees((float) Math.sin(age * 0.055F) * 10.0F));
            if (pet.contains("Dragon")) {
                draw(dragon, matrices, consumers, light, AMETHYST);
                matrices.push();
                matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees((float) Math.sin(age * 0.45F) * 28.0F));
                draw(dragonWings, matrices, consumers, light, PURPLE);
                matrices.pop();
            } else if (pet.contains("Bee")) {
                draw(bee, matrices, consumers, light, YELLOW);
                matrices.push();
                matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees((float) Math.sin(age * 0.8F) * 35.0F));
                draw(beeWings, matrices, consumers, light, WHITE);
                matrices.pop();
            } else {
                draw(fox, matrices, consumers, light, ORANGE);
            }
            matrices.pop();
        }
    }
}
