package com.rehmanyt.rcclient;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityFeatureRendererRegistrationCallback;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class RCClient implements ClientModInitializer {
    private static boolean menuKeyWasDown, leftWasDown, rightWasDown;
    private static boolean hudEnabled = true, fpsEnabled = true, cpsEnabled = true, coordsEnabled;
    private static boolean keystrokesEnabled = true, waypointEnabled;
    private static boolean pingEnabled = true, memoryEnabled = true, directionEnabled = true;
    private static String savedWaypoint = "";
    private static int leftClicks, rightClicks;
    private static long cpsWindowStart = System.currentTimeMillis();
    private static int crownIndex = 1, capeIndex = 2, petIndex = 1;
    private static final String[] CROWNS = {"None", "Royal", "Flame", "Shadow"};
    private static final String[] CAPES = {"None", "Crimson", "Animated Red", "Galaxy"};
    private static final String[] PETS = {"None", "Mini Dragon", "Fox", "Bee"};

    @Override
    public void onInitializeClient() {
        LivingEntityFeatureRendererRegistrationCallback.EVENT.register((entityType, entityRenderer, helper, context) -> {
            if (entityRenderer instanceof PlayerEntityRenderer playerRenderer) {
                @SuppressWarnings("unchecked")
                FeatureRendererContext<PlayerEntityRenderState, PlayerEntityModel> featureContext =
                        (FeatureRendererContext<PlayerEntityRenderState, PlayerEntityModel>) (Object) playerRenderer;
                helper.register(new RCCosmeticFeatureRenderer(featureContext));
            }
        });
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.getWindow() == null) return;
            long window = client.getWindow().getHandle();
            boolean menuDown = GLFW.glfwGetKey(window, GLFW.GLFW_KEY_RIGHT_SHIFT) == GLFW.GLFW_PRESS;
            if (menuDown && !menuKeyWasDown) client.setScreen(new RCMenuScreen());
            menuKeyWasDown = menuDown;
            boolean leftDown = GLFW.glfwGetMouseButton(window, GLFW.GLFW_MOUSE_BUTTON_LEFT) == GLFW.GLFW_PRESS;
            boolean rightDown = GLFW.glfwGetMouseButton(window, GLFW.GLFW_MOUSE_BUTTON_RIGHT) == GLFW.GLFW_PRESS;
            if (leftDown && !leftWasDown) leftClicks++;
            if (rightDown && !rightWasDown) rightClicks++;
            leftWasDown = leftDown;
            rightWasDown = rightDown;
            long now = System.currentTimeMillis();
            if (now - cpsWindowStart >= 1000) {
                leftClicks = 0; rightClicks = 0; cpsWindowStart = now;
            }
        });

        HudRenderCallback.EVENT.register((DrawContext context, net.minecraft.client.render.RenderTickCounter tickCounter) -> {
            MinecraftClient client = MinecraftClient.getInstance();
            if (!hudEnabled || client.options.hudHidden || client.player == null) return;
            int x = 10, y = 10;
            int panelWidth = 202;
            int rowHeight = 19;
            int rows = (fpsEnabled ? 1 : 0) + (cpsEnabled ? 1 : 0) + (pingEnabled ? 1 : 0)
                    + (memoryEnabled ? 1 : 0) + (coordsEnabled ? 1 : 0) + (directionEnabled ? 1 : 0);
            if (rows > 0) {
                context.fill(x - 4, y - 4, x + panelWidth, y + rows * rowHeight + 4, 0xB8000000);
                context.fill(x - 4, y - 4, x + panelWidth, y - 2, 0xFFFF2638);
                int line = 0;
                if (fpsEnabled) drawHudLine(context, client, "FPS", Integer.toString(client.getCurrentFps()), y + line++ * rowHeight);
                if (cpsEnabled) drawHudLine(context, client, "CPS", leftClicks + " | " + rightClicks, y + line++ * rowHeight);
                if (pingEnabled) {
                    int ping = -1;
                    if (client.getNetworkHandler() != null && client.player != null) {
                        var entry = client.getNetworkHandler().getPlayerListEntry(client.player.getUuid());
                        if (entry != null) ping = entry.getLatency();
                    }
                    drawHudLine(context, client, "PING", ping < 0 ? "—" : ping + " ms", y + line++ * rowHeight);
                }
                if (memoryEnabled) {
                    Runtime rt = Runtime.getRuntime();
                    long used = (rt.totalMemory() - rt.freeMemory()) / 1048576L;
                    long max = rt.maxMemory() / 1048576L;
                    drawHudLine(context, client, "MEM", used + " / " + max + " MB", y + line++ * rowHeight);
                }
                if (coordsEnabled) {
                    String pos = String.format(java.util.Locale.ROOT, "%.1f  %.1f  %.1f",
                            client.player.getX(), client.player.getY(), client.player.getZ());
                    drawHudLine(context, client, "XYZ", pos, y + line++ * rowHeight);
                }
                if (directionEnabled) {
                    float yaw = client.player.getYaw();
                    String facing;
                    if (yaw >= -45 && yaw < 45) facing = "SOUTH";
                    else if (yaw >= 45 && yaw < 135) facing = "WEST";
                    else if (yaw >= -135 && yaw < -45) facing = "EAST";
                    else facing = "NORTH";
                    drawHudLine(context, client, "FACING", facing, y + line * rowHeight);
                }
            }
            if (waypointEnabled && !savedWaypoint.isEmpty()) {
                context.drawTextWithShadow(client.textRenderer, Text.literal("WAYPOINT  " + savedWaypoint),
                        10, 10 + rows * rowHeight + 10, 0xFFFFC45C);
            }
            if (keystrokesEnabled) renderKeystrokes(context, client);
        });
    }

    private static void drawHudLine(DrawContext context, MinecraftClient client, String label, String value, int y) {
        context.fill(6, y, 208, y + 17, 0x6614141A);
        context.fill(6, y, 8, y + 17, 0xFFFF2638);
        context.drawTextWithShadow(client.textRenderer, Text.literal(label), 13, y + 4, 0xFFFF5867);
        int valueWidth = client.textRenderer.getWidth(value);
        context.drawTextWithShadow(client.textRenderer, Text.literal(value), 200 - valueWidth, y + 4, 0xFFFFFFFF);
    }

    private static void renderKeystrokes(DrawContext context, MinecraftClient client) {
        int x = 10, y = client.getWindow().getScaledHeight() - 88;
        context.fill(x - 4, y - 4, x + 82, y + 82, 0x99000000);
        context.fill(x - 4, y - 4, x + 82, y - 2, 0xFFFF2638);
        drawKey(context, client, "W", x + 28, y, client.options.forwardKey.isPressed());
        drawKey(context, client, "A", x, y + 26, client.options.leftKey.isPressed());
        drawKey(context, client, "S", x + 28, y + 26, client.options.backKey.isPressed());
        drawKey(context, client, "D", x + 56, y + 26, client.options.rightKey.isPressed());
        drawKey(context, client, "SPACE", x, y + 54, client.options.jumpKey.isPressed(), 82);
    }

    private static void drawKey(DrawContext context, MinecraftClient client, String label, int x, int y, boolean pressed) {
        drawKey(context, client, label, x, y, pressed, 24);
    }
    private static void drawKey(DrawContext context, MinecraftClient client, String label, int x, int y, boolean pressed, int width) {
        int color = pressed ? 0xFFFF2638 : 0xCC17171D;
        context.fill(x, y, x + width, y + 22, color);
        context.fill(x, y, x + width, y + 2, pressed ? 0xFFFF8792 : 0xFF55555F);
        int textWidth = client.textRenderer.getWidth(label);
        context.drawTextWithShadow(client.textRenderer, Text.literal(label), x + (width - textWidth) / 2, y + 7, 0xFFFFFFFF);
    }

    public static boolean isHudEnabled() { return hudEnabled; }
    public static void setHudEnabled(boolean value) { hudEnabled = value; }
    public static boolean isFpsEnabled() { return fpsEnabled; }
    public static void setFpsEnabled(boolean value) { fpsEnabled = value; }
    public static boolean isCpsEnabled() { return cpsEnabled; }
    public static void setCpsEnabled(boolean value) { cpsEnabled = value; }
    public static boolean isCoordsEnabled() { return coordsEnabled; }
    public static void setCoordsEnabled(boolean value) { coordsEnabled = value; }
    public static boolean isKeystrokesEnabled() { return keystrokesEnabled; }
    public static void setKeystrokesEnabled(boolean value) { keystrokesEnabled = value; }
    public static boolean isPingEnabled() { return pingEnabled; }
    public static void setPingEnabled(boolean value) { pingEnabled = value; }
    public static boolean isMemoryEnabled() { return memoryEnabled; }
    public static void setMemoryEnabled(boolean value) { memoryEnabled = value; }
    public static boolean isDirectionEnabled() { return directionEnabled; }
    public static void setDirectionEnabled(boolean value) { directionEnabled = value; }
    public static boolean isWaypointEnabled() { return waypointEnabled; }
    public static void setWaypointEnabled(boolean value) { waypointEnabled = value; }
    public static String getSavedWaypoint() { return savedWaypoint; }
    public static void saveCurrentWaypoint() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player != null) {
            savedWaypoint = String.format(java.util.Locale.ROOT, "%.1f, %.1f, %.1f",
                    client.player.getX(), client.player.getY(), client.player.getZ());
            waypointEnabled = true;
        }
    }
    public static void clearWaypoint() { savedWaypoint = ""; waypointEnabled = false; }
    public static String getCrownStyle() { return CROWNS[crownIndex]; }
    public static String getCapeStyle() { return CAPES[capeIndex]; }
    public static String getPetStyle() { return PETS[petIndex]; }
    public static void nextCrownStyle() { crownIndex = (crownIndex + 1) % CROWNS.length; }
    public static void nextCapeStyle() { capeIndex = (capeIndex + 1) % CAPES.length; }
    public static void nextPetStyle() { petIndex = (petIndex + 1) % PETS.length; }

    public static void applyMaxFpsPreset() {
        MinecraftClient client = MinecraftClient.getInstance();
        try {
            Object options = client.options;
            setOption(options, "getMaxFps", 260);
            setOption(options, "getViewDistance", 6);
            setOption(options, "getSimulationDistance", 5);
            setOption(options, "getEntityDistanceScaling", 0.5);
            setOption(options, "getBiomeBlendRadius", 0);
        } catch (Exception ignored) { }
    }
    private static void setOption(Object options, String getter, Object value) throws Exception {
        Object option = options.getClass().getMethod(getter).invoke(options);
        for (java.lang.reflect.Method method : option.getClass().getMethods()) {
            if (method.getName().equals("setValue") && method.getParameterCount() == 1) {
                method.invoke(option, value); return;
            }
        }
    }
}
