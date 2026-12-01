package com.axiom.knockbacktuner.client;

import com.axiom.knockbacktuner.KnockbackConfig;
import com.axiom.knockbacktuner.SetKnockbackPayload;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;

public class KnockbackTunerClient implements ClientModInitializer {
    private boolean previousGuiDown;
    private boolean previousToggleDown;
    private float lastSent = -1.0f;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(this::tick);
    }

    private void tick(MinecraftClient client) {
        if (client.player == null || client.getWindow() == null) {
            previousGuiDown = false;
            previousToggleDown = false;
            lastSent = -1.0f;
            return;
        }

        long window = client.getWindow().getHandle();
        boolean guiDown = GLFW.glfwGetKey(window, KnockbackConfig.guiKey) == GLFW.GLFW_PRESS;
        boolean toggleDown = GLFW.glfwGetKey(window, KnockbackConfig.toggleKey) == GLFW.GLFW_PRESS;

        if (client.currentScreen == null) {
            if (guiDown && !previousGuiDown) {
                client.setScreen(new KnockbackScreen(null));
            }
            if (toggleDown && !previousToggleDown) {
                KnockbackConfig.noKnockback = !KnockbackConfig.noKnockback;
                sendIfChanged();
            }
        }

        previousGuiDown = guiDown;
        previousToggleDown = toggleDown;
        sendIfChanged();
    }

    public static void sendCurrent() {
        if (MinecraftClient.getInstance().player != null
                && ClientPlayNetworking.canSend(SetKnockbackPayload.ID)) {
            float value = KnockbackConfig.getMultiplier();
            ClientPlayNetworking.send(new SetKnockbackPayload(value));
        }
    }

    private void sendIfChanged() {
        if (!ClientPlayNetworking.canSend(SetKnockbackPayload.ID)) return;
        float value = KnockbackConfig.getMultiplier();
        if (Math.abs(value - lastSent) > 0.0001f) {
            ClientPlayNetworking.send(new SetKnockbackPayload(value));
            lastSent = value;
        }
    }
}
