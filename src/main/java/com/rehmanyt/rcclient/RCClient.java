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
    private static int leftClicks, rightClicks;
    private static long cpsWindowStart = System.currentTimeMillis();
    private static int crownIndex, capeIndex, petIndex;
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
            int y = 8;
            if (fpsEnabled) {
                context.drawTextWithShadow(client.textRenderer, Text.literal("FPS: " + client.getCurrentFps()), 8, y, 0xFFFF5555);
                y += 12;
            }
            if (cpsEnabled) {
                context.drawTextWithShadow(client.textRenderer, Text.literal("CPS: " + leftClicks + " | " + rightClicks), 8, y, 0xFFFFFFFF);
                y += 12;
            }
            if (coordsEnabled) {
                String pos = String.format(java.util.Locale.ROOT, "XYZ: %.1f / %.1f / %.1f",
                        client.player.getX(), client.player.getY(), client.player.getZ());
                context.drawTextWithShadow(client.textRenderer, Text.literal(pos), 8, y, 0xFFFFFFFF);
            }
        });
    }

    public static boolean isHudEnabled() { return hudEnabled; }
    public static void setHudEnabled(boolean value) { hudEnabled = value; }
    public static boolean isFpsEnabled() { return fpsEnabled; }
    public static void setFpsEnabled(boolean value) { fpsEnabled = value; }
    public static boolean isCpsEnabled() { return cpsEnabled; }
    public static void setCpsEnabled(boolean value) { cpsEnabled = value; }
    public static boolean isCoordsEnabled() { return coordsEnabled; }
    public static void setCoordsEnabled(boolean value) { coordsEnabled = value; }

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
