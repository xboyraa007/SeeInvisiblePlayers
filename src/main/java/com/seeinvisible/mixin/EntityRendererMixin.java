package com.seeinvisible.mixin;

import com.seeinvisible.config.ModConfig;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityRenderer.class)
public abstract class EntityRendererMixin<T extends Entity> {

    @Inject(method = "hasLabel(Lnet/minecraft/entity/Entity;D)Z", at = @At("HEAD"), cancellable = true)
    private void seeinvisible_forcePlayerNametag(T entity, double squaredDistanceToCamera, CallbackInfoReturnable<Boolean> cir) {
        if (ModConfig.isEnabled() && entity instanceof PlayerEntity) {
            if (entity.isInvisible() && MinecraftClient.isHudEnabled()) {
                cir.setReturnValue(true);
            }
        }
    }
}
