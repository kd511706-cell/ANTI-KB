package com.axiom.knockbacktuner;

public final class KnockbackConfig {
    private KnockbackConfig() {}

    public static volatile boolean noKnockback = false;
    public static volatile float downAdjust = 1.0f;
    public static final int toggleKey = 75; // GLFW_KEY_K
    public static final int guiKey = 334;   // GLFW_KEY_KP_ADD

    public static float getMultiplier() {
        return noKnockback ? 0.0f : Math.max(0.0f, Math.min(1.0f, downAdjust));
    }
}
