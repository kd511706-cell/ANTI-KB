package com.axiom.knockbacktuner;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.server.network.ServerPlayerEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class KnockbackTuner implements ModInitializer {
    public static final String MOD_ID = "knockbacktuner";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        PayloadTypeRegistry.playC2S().register(SetKnockbackPayload.ID, SetKnockbackPayload.CODEC);

        ServerPlayNetworking.registerGlobalReceiver(SetKnockbackPayload.ID, (payload, context) -> {
            float value = Math.max(0.0f, Math.min(1.0f, payload.multiplier()));
            context.server().execute(() -> {
                ServerPlayerEntity player = context.player();
                KnockbackState.set(player.getUuid(), value);
            });
        });

        LOGGER.info("Knockback Tuner server component initialized.");
    }
}
