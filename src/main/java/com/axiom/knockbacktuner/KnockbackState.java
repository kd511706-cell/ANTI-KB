package com.axiom.knockbacktuner;

import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public final class KnockbackState {
    private static final ConcurrentMap<UUID, Float> MULTIPLIERS = new ConcurrentHashMap<>();

    private KnockbackState() {}

    public static void set(UUID playerId, float multiplier) {
        MULTIPLIERS.put(playerId, Math.max(0.0f, Math.min(1.0f, multiplier)));
    }

    public static float get(UUID playerId) {
        return MULTIPLIERS.getOrDefault(playerId, 1.0f);
    }

    public static void clear(UUID playerId) {
        MULTIPLIERS.remove(playerId);
    }
}
