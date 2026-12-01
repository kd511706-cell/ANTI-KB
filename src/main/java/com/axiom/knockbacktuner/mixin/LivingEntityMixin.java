package com.axiom.knockbacktuner.mixin;

import com.axiom.knockbacktuner.KnockbackState;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {
    @ModifyVariable(
            method = "takeKnockback(DDD)V",
            at = @At("HEAD"),
            argsOnly = true,
            ordinal = 0
    )
    private double knockbacktuner$scaleStrength(double strength) {
        Object self = this;
        if (self instanceof PlayerEntity player && !player.getWorld().isClient) {
            return strength * KnockbackState.get(player.getUuid());
        }
        return strength;
    }
}
