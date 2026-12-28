package com.rehmanyt.rcclient.mixin;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.SplashOverlay;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SplashOverlay.class)
public abstract class SplashOverlayMixin {
    @Shadow private float progress;

    private static final Identifier RCCLIENT_LOGO =
            Identifier.of("rcclient", "textures/gui/rc_logo.png");

    @Inject(method = "render", at = @At("TAIL"))
    private void rcclient$renderLoadingScreen(DrawContext context, int mouseX, int mouseY,
                                               float delta, CallbackInfo ci) {
        int width = context.getScaledWindowWidth();
        int height = context.getScaledWindowHeight();
        int centerX = width / 2;
        int centerY = height / 2;

        context.fill(0, 0, width, height, 0xFF080306);
        context.fill(0, 0, width, 3, 0xFFFF202B);
        context.fill(0, height - 3, width, height, 0xFFFF202B);

        int logoSize = Math.min(112, Math.max(64, width / 3));
        context.drawTexture(RenderLayer::getGuiTextured, RCCLIENT_LOGO,
                centerX - logoSize / 2, centerY - logoSize / 2 - 34,
                0.0F, 0.0F, logoSize, logoSize, 256, 256);

        context.drawCenteredTextWithShadow(
                net.minecraft.client.MinecraftClient.getInstance().textRenderer,
                Text.literal("RC CLIENT"), centerX, centerY + 38, 0xFFFF303B);
        context.drawCenteredTextWithShadow(
                net.minecraft.client.MinecraftClient.getInstance().textRenderer,
                Text.literal("LOADING..."), centerX, centerY + 56, 0xFFE8DDE0);

        int barWidth = Math.min(220, width - 40);
        int barX = centerX - barWidth / 2;
        int barY = centerY + 78;
        context.fill(barX, barY, barX + barWidth, barY + 7, 0xFF45151D);
        int filled = (int) (barWidth * Math.max(0.0F, Math.min(1.0F, progress)));
        if (filled > 0) {
            context.fill(barX, barY, barX + filled, barY + 7, 0xFFFF2638);
        }
        context.drawCenteredTextWithShadow(
                net.minecraft.client.MinecraftClient.getInstance().textRenderer,
                Text.literal((int) (Math.max(0.0F, Math.min(1.0F, progress)) * 100) + "%"),
                centerX, barY + 13, 0xFFFFA0A8);
    }
}