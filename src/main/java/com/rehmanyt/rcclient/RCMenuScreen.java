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
        int panelX = (this.width - 430) / 2;
        int panelY = (this.height - 300) / 2;
        int sideX = panelX + 12;
        int contentX = panelX + 150;
        int y = panelY + 62;

        String[] categories = {"HUD", "Performance", "Cosmetics", "Waypoints", "Accounts", "Multiplayer", "Video", "Integrations"};
        for (int i = 0; i < categories.length; i++) addCategory(sideX, panelY + 48 + i * 27, categories[i]);

        if (category.equals("HUD")) {
            addToggle(contentX, y, "HUD Master", RCClient.isHudEnabled(), () -> RCClient.setHudEnabled(!RCClient.isHudEnabled()));
            addToggle(contentX, y + 27, "FPS Counter", RCClient.isFpsEnabled(), () -> RCClient.setFpsEnabled(!RCClient.isFpsEnabled()));
            addToggle(contentX, y + 54, "CPS Counter", RCClient.isCpsEnabled(), () -> RCClient.setCpsEnabled(!RCClient.isCpsEnabled()));
            addToggle(contentX, y + 81, "Coordinates", RCClient.isCoordsEnabled(), () -> RCClient.setCoordsEnabled(!RCClient.isCoordsEnabled()));
            addToggle(contentX, y + 108, "Keystrokes HUD", RCClient.isKeystrokesEnabled(), () -> RCClient.setKeystrokesEnabled(!RCClient.isKeystrokesEnabled()));
        } else if (category.equals("Performance")) {
            this.addDrawableChild(ButtonWidget.builder(Text.literal("Apply Max FPS preset"), b -> {
                RCClient.applyMaxFpsPreset();
                b.setMessage(Text.literal("Preset applied!"));
            }).dimensions(contentX, y, 230, 24).build());
            this.addDrawableChild(ButtonWidget.builder(Text.literal("Open Video Settings"), b ->
                    MinecraftClient.getInstance().setScreen(new VideoOptionsScreen(this, MinecraftClient.getInstance(), MinecraftClient.getInstance().options)))
                    .dimensions(contentX, y + 32, 230, 24).build());
        } else if (category.equals("Cosmetics")) {
            addCosmeticButton(contentX, y, "Crown", RCClient.getCrownStyle(), RCClient::nextCrownStyle);
            addCosmeticButton(contentX, y + 32, "Cape", RCClient.getCapeStyle(), RCClient::nextCapeStyle);
            addCosmeticButton(contentX, y + 64, "Pet", RCClient.getPetStyle(), RCClient::nextPetStyle);
        } else if (category.equals("Waypoints")) {
            this.addDrawableChild(ButtonWidget.builder(Text.literal("Save Current Location"), b -> {
                RCClient.saveCurrentWaypoint(); clearAndInit();
            }).dimensions(contentX, y, 230, 24).build());
            addToggle(contentX, y + 32, "Show Waypoint", RCClient.isWaypointEnabled(), () -> RCClient.setWaypointEnabled(!RCClient.isWaypointEnabled()));
            this.addDrawableChild(ButtonWidget.builder(Text.literal("Clear Waypoint"), b -> {
                RCClient.clearWaypoint(); clearAndInit();
            }).dimensions(contentX, y + 64, 230, 24).build());
        } else if (category.equals("Accounts")) {
            addInfoButton(contentX, y, "Microsoft account switcher", false, "Authentication integration not added");
        } else if (category.equals("Multiplayer")) {
            addInfoButton(contentX, y, "Multiplayer", true, "Use Minecraft multiplayer screen");
            addInfoButton(contentX, y + 32, "Replay Mod", FabricLoader.getInstance().isModLoaded("replaymod"),
                    FabricLoader.getInstance().isModLoaded("replaymod") ? "Detected" : "Install Replay Mod separately");
        } else if (category.equals("Video")) {
            this.addDrawableChild(ButtonWidget.builder(Text.literal("Open Minecraft Video Settings"), b ->
                    MinecraftClient.getInstance().setScreen(new VideoOptionsScreen(this, MinecraftClient.getInstance(), MinecraftClient.getInstance().options)))
                    .dimensions(contentX, y, 230, 24).build());
            this.addDrawableChild(ButtonWidget.builder(Text.literal("Apply Max FPS preset"), b -> {
                RCClient.applyMaxFpsPreset();
                b.setMessage(Text.literal("Preset applied!"));
            }).dimensions(contentX, y + 32, 230, 24).build());
        } else {
            addInfoButton(contentX, y, "Sodium", FabricLoader.getInstance().isModLoaded("sodium"),
                    FabricLoader.getInstance().isModLoaded("sodium") ? "Detected" : "Install separately");
            addInfoButton(contentX, y + 29, "Sodium Extra", FabricLoader.getInstance().isModLoaded("sodium-extra"),
                    FabricLoader.getInstance().isModLoaded("sodium-extra") ? "Detected" : "Install separately");
        }

        this.addDrawableChild(ButtonWidget.builder(Text.literal("DONE"), b -> close())
                .dimensions(panelX + 322, panelY + 264, 90, 22).build());
    }

    private void addCategory(int x, int y, String name) {
        this.addDrawableChild(ButtonWidget.builder(Text.literal((category.equals(name) ? "> " : "") + name),
                b -> { category = name; clearAndInit(); })
                .dimensions(x, y, 126, 22).build());
    }

    private void addToggle(int x, int y, String name, boolean enabled, Runnable action) {
        this.addDrawableChild(ButtonWidget.builder(Text.literal(name + "   " + (enabled ? "ON" : "OFF")), b -> {
            action.run(); clearAndInit();
        }).dimensions(x, y, 230, 24).build());
    }

    private void addCosmeticButton(int x, int y, String name, String style, Runnable action) {
        this.addDrawableChild(ButtonWidget.builder(Text.literal(name + ": " + style + "  >"), b -> {
            action.run(); clearAndInit();
        }).dimensions(x, y, 230, 25).build());
    }

    private void addInfoButton(int x, int y, String name, boolean available, String detail) {
        this.addDrawableChild(ButtonWidget.builder(Text.literal(name + ": " + detail), b -> {})
                .dimensions(x, y, 230, 24).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context, mouseX, mouseY, delta);
        int x = (this.width - 430) / 2;
        int y = (this.height - 300) / 2;
        context.fill(x, y, x + 430, y + 300, 0xF0101016);
        context.fill(x, y, x + 430, y + 3, 0xFFFF2638);
        context.fill(x + 10, y + 40, x + 142, y + 258, 0xFF191920);
        context.fill(x + 148, y + 40, x + 420, y + 258, 0xFF191920);
        context.drawTextWithShadow(this.textRenderer, Text.literal("RC CLIENT"), x + 15, y + 14, 0xFFFF4655);
        context.drawTextWithShadow(this.textRenderer, Text.literal("LUNAR / FEATHER-STYLE CONTROL CENTER"), x + 116, y + 16, 0xFFAAAAAA);
        context.drawTextWithShadow(this.textRenderer, Text.literal(category.toUpperCase(java.util.Locale.ROOT)), x + 160, y + 48, 0xFFFFFFFF);
        if (category.equals("Cosmetics")) {
            context.drawTextWithShadow(this.textRenderer, Text.literal("3D crown, cape and pet styles."), x + 160, y + 158, 0xFFFFA0A8);
        } else if (category.equals("Accounts")) {
            context.drawTextWithShadow(this.textRenderer, Text.literal("Microsoft sign-in and token handling still need implementation."), x + 160, y + 112, 0xFFFFC45C);
        } else if (category.equals("Waypoints")) {
            String saved = RCClient.getSavedWaypoint().isEmpty() ? "No waypoint saved" : "Saved: " + RCClient.getSavedWaypoint();
            context.drawTextWithShadow(this.textRenderer, Text.literal(saved), x + 160, y + 148, 0xFFFFC45C);
        } else if (category.equals("Multiplayer")) {
            context.drawTextWithShadow(this.textRenderer, Text.literal("Replay Mod is detected when installed; it remains a separate mod."), x + 160, y + 112, 0xFFAAAAAA);
        }
        super.render(context, mouseX, mouseY, delta);
    }

    @Override public boolean shouldPause() { return false; }
}
