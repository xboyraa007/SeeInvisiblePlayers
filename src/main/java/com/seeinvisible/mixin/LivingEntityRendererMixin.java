package com.seeinvisible.mixin;

import com.seeinvisible.config.ModConfig;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntityRenderer.class)
public abstract class LivingEntityRendererMixin<T extends LivingEntity> {

    @Inject(method = "hasLabel(Lnet/minecraft/entity/LivingEntity;D)Z", at = @At("HEAD"), cancellable = true)
    private void seeinvisible_forceHasLabel(T livingEntity, double squaredDistanceToCamera, CallbackInfoReturnable<Boolean> cir) {
        if (ModConfig.isEnabled() && livingEntity instanceof PlayerEntity) {
            if (livingEntity.isInvisible() && MinecraftClient.isHudEnabled()) {
                cir.setReturnValue(true);
            }
        }
    }
}
