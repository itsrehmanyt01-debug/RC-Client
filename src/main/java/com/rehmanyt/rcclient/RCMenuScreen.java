package com.rehmanyt.rcclient;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.option.VideoOptionsScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class RCMenuScreen extends Screen {
    private String category = "HUD";

    public RCMenuScreen() { super(Text.literal("RC Client")); }

    @Override
    protected void init() {
        int panelX = (this.width - 390) / 2;
        int panelY = (this.height - 250) / 2;
        int sideX = panelX + 12;
        int contentX = panelX + 132;
        int y = panelY + 58;

        addCategory(sideX, panelY + 50, "HUD");
        addCategory(sideX, panelY + 77, "Performance");
        addCategory(sideX, panelY + 104, "Cosmetics");
        addCategory(sideX, panelY + 131, "Video");
        addCategory(sideX, panelY + 158, "Integrations");

        if (category.equals("HUD")) {
            addToggle(contentX, y, "HUD Master", RCClient.isHudEnabled(), () -> RCClient.setHudEnabled(!RCClient.isHudEnabled()));
            addToggle(contentX, y + 29, "FPS Counter", RCClient.isFpsEnabled(), () -> RCClient.setFpsEnabled(!RCClient.isFpsEnabled()));
            addToggle(contentX, y + 58, "CPS Counter", RCClient.isCpsEnabled(), () -> RCClient.setCpsEnabled(!RCClient.isCpsEnabled()));
            addToggle(contentX, y + 87, "Coordinates", RCClient.isCoordsEnabled(), () -> RCClient.setCoordsEnabled(!RCClient.isCoordsEnabled()));
        } else if (category.equals("Performance")) {
            this.addDrawableChild(ButtonWidget.builder(Text.literal("Apply Max FPS preset"), b -> {
                RCClient.applyMaxFpsPreset();
                b.setMessage(Text.literal("Preset applied!"));
            }).dimensions(contentX, y, 220, 24).build());
            this.addDrawableChild(ButtonWidget.builder(Text.literal("Open Video Settings"), b ->
                    MinecraftClient.getInstance().setScreen(new VideoOptionsScreen(this, MinecraftClient.getInstance(), MinecraftClient.getInstance().options)))
                    .dimensions(contentX, y + 32, 220, 24).build());
        } else if (category.equals("Cosmetics")) {
            addCosmeticButton(contentX, y, "Crown", RCClient.getCrownStyle(), RCClient::nextCrownStyle);
            addCosmeticButton(contentX, y + 32, "Cape", RCClient.getCapeStyle(), RCClient::nextCapeStyle);
            addCosmeticButton(contentX, y + 64, "Pet", RCClient.getPetStyle(), RCClient::nextPetStyle);
        } else if (category.equals("Video")) {
            this.addDrawableChild(ButtonWidget.builder(Text.literal("Open Minecraft Video Settings"), b ->
                    MinecraftClient.getInstance().setScreen(new VideoOptionsScreen(this, MinecraftClient.getInstance(), MinecraftClient.getInstance().options)))
                    .dimensions(contentX, y, 220, 24).build());
            this.addDrawableChild(ButtonWidget.builder(Text.literal("Apply Max FPS preset"), b -> {
                RCClient.applyMaxFpsPreset();
                b.setMessage(Text.literal("Preset applied!"));
            }).dimensions(contentX, y + 32, 220, 24).build());
        } else {
            addInfoButton(contentX, y, "Sodium", FabricLoader.getInstance().isModLoaded("sodium"));
            addInfoButton(contentX, y + 29, "Sodium Extra", FabricLoader.getInstance().isModLoaded("sodium-extra"));
            addInfoButton(contentX, y + 58, "Replay Mod", FabricLoader.getInstance().isModLoaded("replaymod"));
        }

        this.addDrawableChild(ButtonWidget.builder(Text.literal("DONE"), b -> close())
                .dimensions(panelX + 278, panelY + 214, 90, 22).build());
    }

    private void addCategory(int x, int y, String name) {
        this.addDrawableChild(ButtonWidget.builder(Text.literal((category.equals(name) ? "> " : "") + name),
                b -> { category = name; clearAndInit(); })
                .dimensions(x, y, 108, 22).build());
    }

    private void addToggle(int x, int y, String name, boolean enabled, Runnable action) {
        this.addDrawableChild(ButtonWidget.builder(Text.literal(name + "   " + (enabled ? "ON" : "OFF")), b -> {
            action.run();
            clearAndInit();
        }).dimensions(x, y, 220, 24).build());
    }

    private void addCosmeticButton(int x, int y, String name, String style, Runnable action) {
        this.addDrawableChild(ButtonWidget.builder(Text.literal(name + ": " + style + "  >"), b -> {
            action.run();
            clearAndInit();
        }).dimensions(x, y, 220, 25).build());
    }

    private void addInfoButton(int x, int y, String name, boolean loaded) {
        this.addDrawableChild(ButtonWidget.builder(Text.literal(name + ": " + (loaded ? "Detected" : "Not installed")), b -> {})
                .dimensions(x, y, 220, 24).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context, mouseX, mouseY, delta);
        int x = (this.width - 390) / 2;
        int y = (this.height - 250) / 2;
        context.fill(x, y, x + 390, y + 250, 0xF0101016);
        context.fill(x, y, x + 390, y + 3, 0xFFFF2638);
        context.fill(x + 10, y + 40, x + 122, y + 192, 0xFF191920);
        context.fill(x + 128, y + 40, x + 380, y + 192, 0xFF191920);
        context.drawTextWithShadow(this.textRenderer, Text.literal("RC CLIENT"), x + 15, y + 14, 0xFFFF4655);
        context.drawTextWithShadow(this.textRenderer, Text.literal("CLIENT CONTROL CENTER"), x + 116, y + 16, 0xFFAAAAAA);
        context.drawTextWithShadow(this.textRenderer, Text.literal(category.toUpperCase(java.util.Locale.ROOT)), x + 139, y + 47, 0xFFFFFFFF);
        if (category.equals("Cosmetics")) {
            context.drawTextWithShadow(this.textRenderer, Text.literal("Selections are saved in this session; 3D rendering is coming next."),
                    x + 139, y + 158, 0xFFFFA0A8);
        } else if (category.equals("Integrations")) {
            context.drawTextWithShadow(this.textRenderer, Text.literal("Detected mods can be used for deeper integration."),
                    x + 139, y + 158, 0xFFAAAAAA);
        }
        super.render(context, mouseX, mouseY, delta);
    }

    @Override public boolean shouldPause() { return false; }
}
