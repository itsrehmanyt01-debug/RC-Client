package com.rehmanyt.rcclient;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class RCClient implements ClientModInitializer {
    private static boolean menuKeyWasDown;
    private static boolean leftWasDown;
    private static boolean rightWasDown;
    private static boolean hudEnabled = true;
    private static int leftClicks;
    private static int rightClicks;
    private static long cpsWindowStart = System.currentTimeMillis();

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.getWindow() == null) return;
            long window = client.getWindow().getHandle();

            boolean menuDown = GLFW.glfwGetKey(window, GLFW.GLFW_KEY_RIGHT_SHIFT) == GLFW.GLFW_PRESS;
            if (menuDown && !menuKeyWasDown) {
                client.setScreen(new RCMenuScreen());
            }
            menuKeyWasDown = menuDown;

            boolean leftDown = GLFW.glfwGetMouseButton(window, GLFW.GLFW_MOUSE_BUTTON_LEFT) == GLFW.GLFW_PRESS;
            boolean rightDown = GLFW.glfwGetMouseButton(window, GLFW.GLFW_MOUSE_BUTTON_RIGHT) == GLFW.GLFW_PRESS;
            if (leftDown && !leftWasDown) leftClicks++;
            if (rightDown && !rightWasDown) rightClicks++;
            leftWasDown = leftDown;
            rightWasDown = rightDown;

            long now = System.currentTimeMillis();
            if (now - cpsWindowStart >= 1000) {
                leftClicks = 0;
                rightClicks = 0;
                cpsWindowStart = now;
            }
        });

        HudRenderCallback.EVENT.register((DrawContext context, net.minecraft.client.render.RenderTickCounter tickCounter) -> {
            MinecraftClient client = MinecraftClient.getInstance();
            if (!hudEnabled || client.options.hudHidden || client.player == null) return;
            context.drawTextWithShadow(client.textRenderer,
                    Text.literal("RC Client  |  FPS: " + client.getCurrentFps()
                            + "  |  CPS: " + leftClicks + "/" + rightClicks),
                    8, 8, 0x55FF55);
        });
    }

    public static void setHudEnabled(boolean enabled) {
        hudEnabled = enabled;
    }

    public static boolean isHudEnabled() {
        return hudEnabled;
    }

    public static void applyMaxFpsPreset() {
        MinecraftClient client = MinecraftClient.getInstance();
        try {
            Object options = client.options;
            setOption(options, "getMaxFps", 260);
            setOption(options, "getViewDistance", 6);
            setOption(options, "getSimulationDistance", 5);
            setOption(options, "getEntityDistanceScaling", 0.5);
            setOption(options, "getBiomeBlendRadius", 0);
        } catch (Exception ignored) {
        }
    }

    private static void setOption(Object options, String getter, Object value) throws Exception {
        Object option = options.getClass().getMethod(getter).invoke(options);
        for (java.lang.reflect.Method method : option.getClass().getMethods()) {
            if (method.getName().equals("setValue") && method.getParameterCount() == 1) {
                method.invoke(option, value);
                return;
            }
        }
    }
}