package com.rehmanyt.rcclient;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class RCMenuScreen extends Screen {
    public RCMenuScreen() {
        super(Text.literal("RC Client"));
    }

    @Override
    protected void init() {
        int center = this.width / 2;
        int top = this.height / 4;

        this.addDrawableChild(ButtonWidget.builder(Text.literal("Max FPS"), button -> {
            RCClient.applyMaxFpsPreset();
            button.setMessage(Text.literal("Max FPS Applied"));
        }).dimensions(center - 100, top, 200, 20).build());

        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("HUD: " + (RCClient.isHudEnabled() ? "ON" : "OFF")), button -> {
            RCClient.setHudEnabled(!RCClient.isHudEnabled());
            button.setMessage(Text.literal("HUD: " + (RCClient.isHudEnabled() ? "ON" : "OFF")));
        }).dimensions(center - 100, top + 28, 200, 20).build());

        this.addDrawableChild(ButtonWidget.builder(Text.literal("Done"), button -> this.close())
                .dimensions(center - 100, top + 56, 200, 20).build());
    }

    @Override
    public void render(net.minecraft.client.gui.DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(this.textRenderer, this.title, this.width / 2, this.height / 4 - 24, 0xFFFFFF);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}