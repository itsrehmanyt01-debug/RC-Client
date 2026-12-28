package com.rehmanyt.rcclient;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class RCMenuScreen extends Screen {
    private String category = "HUD";

    public RCMenuScreen() { super(Text.literal("RC Client")); }

    @Override
    protected void init() {
        int panelX = (this.width - 360) / 2;
        int panelY = (this.height - 230) / 2;
        int sideX = panelX + 14;
        int contentX = panelX + 145;
        int y = panelY + 58;

        this.addDrawableChild(ButtonWidget.builder(Text.literal("HUD"), b -> { category = "HUD"; clearAndInit(); })
                .dimensions(sideX, panelY + 55, 112, 22).build());
        this.addDrawableChild(ButtonWidget.builder(Text.literal("Performance"), b -> { category = "Performance"; clearAndInit(); })
                .dimensions(sideX, panelY + 83, 112, 22).build());
        this.addDrawableChild(ButtonWidget.builder(Text.literal("World"), b -> { category = "World"; clearAndInit(); })
                .dimensions(sideX, panelY + 111, 112, 22).build());

        if (category.equals("HUD")) {
            addToggle(contentX, y, "HUD Master", RCClient.isHudEnabled(), () -> RCClient.setHudEnabled(!RCClient.isHudEnabled()));
            addToggle(contentX, y + 30, "FPS Counter", RCClient.isFpsEnabled(), () -> RCClient.setFpsEnabled(!RCClient.isFpsEnabled()));
            addToggle(contentX, y + 60, "CPS Counter", RCClient.isCpsEnabled(), () -> RCClient.setCpsEnabled(!RCClient.isCpsEnabled()));
            addToggle(contentX, y + 90, "Coordinates", RCClient.isCoordsEnabled(), () -> RCClient.setCoordsEnabled(!RCClient.isCoordsEnabled()));
        } else if (category.equals("Performance")) {
            this.addDrawableChild(ButtonWidget.builder(Text.literal("Apply Max FPS preset"), b -> {
                RCClient.applyMaxFpsPreset();
                b.setMessage(Text.literal("Preset applied!"));
            }).dimensions(contentX, y, 190, 24).build());
        } else {
            this.addDrawableChild(ButtonWidget.builder(Text.literal("Coming in next update"), b -> {})
                    .dimensions(contentX, y, 190, 24).build());
        }

        this.addDrawableChild(ButtonWidget.builder(Text.literal("DONE"), b -> close())
                .dimensions(panelX + 245, panelY + 192, 90, 22).build());
    }

    private void addToggle(int x, int y, String name, boolean enabled, Runnable action) {
        this.addDrawableChild(ButtonWidget.builder(Text.literal(name + "   " + (enabled ? "ON" : "OFF")), b -> {
            action.run();
            clearAndInit();
        }).dimensions(x, y, 190, 24).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context, mouseX, mouseY, delta);
        int x = (this.width - 360) / 2;
        int y = (this.height - 230) / 2;
        context.fill(x, y, x + 360, y + 230, 0xF0101016);
        context.fill(x, y, x + 360, y + 3, 0xFFFF3344);
        context.fill(x + 12, y + 42, x + 132, y + 174, 0xFF191920);
        context.fill(x + 140, y + 42, x + 348, y + 174, 0xFF191920);
        context.drawTextWithShadow(this.textRenderer, Text.literal("RC CLIENT"), x + 16, y + 15, 0xFFFF4655);
        context.drawTextWithShadow(this.textRenderer, Text.literal("LUNAR / FEATHER STYLE"), x + 115, y + 17, 0xFFAAAAAA);
        context.drawTextWithShadow(this.textRenderer, Text.literal(category.toUpperCase(java.util.Locale.ROOT)), x + 150, y + 49, 0xFFFFFFFF);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override public boolean shouldPause() { return false; }
}
