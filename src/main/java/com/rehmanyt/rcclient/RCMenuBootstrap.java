package com.rehmanyt.rcclient;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.gui.screen.TitleScreen;

/** Opens the RC menu only after vanilla has completed its normal loading flow. */
public final class RCMenuBootstrap implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.currentScreen instanceof TitleScreen) {
                client.setScreen(new RCMainMenuScreen());
            }
        });
    }
}
