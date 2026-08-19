package com.seeinvisible.mixin;

import com.seeinvisible.config.ModConfig;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MinecraftClient.class)
public abstract class MinecraftClientMixin {

    @Inject(method = "hasOutline", at = @At("HEAD"), cancellable = true)
    private void seeinvisible_glowingInvisiblePlayers(Entity entity, CallbackInfoReturnable<Boolean> cir) {
        if (ModConfig.isEnabled() && entity instanceof PlayerEntity && entity.isInvisible()) {
            cir.setReturnValue(true);
        }
    }
}
