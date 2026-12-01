package com.axiom.knockbacktuner;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

public record SetKnockbackPayload(float multiplier) implements CustomPayload {
    public static final Id<SetKnockbackPayload> ID =
            new Id<>(Identifier.of("knockbacktuner", "set_multiplier"));

    public static final PacketCodec<RegistryByteBuf, SetKnockbackPayload> CODEC =
            PacketCodec.tuple(PacketCodecs.FLOAT, SetKnockbackPayload::multiplier, SetKnockbackPayload::new);

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}
