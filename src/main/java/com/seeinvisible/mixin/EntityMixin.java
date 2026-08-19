package com.seeinvisible.mixin;

import com.seeinvisible.config.ModConfig;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public abstract class EntityMixin {

    @Inject(method = "isInvisibleTo", at = @At("HEAD"), cancellable = true)
    private void seeinvisible_overrideIsInvisibleTo(PlayerEntity player, CallbackInfoReturnable<Boolean> cir) {
        if (ModConfig.isEnabled()) {
            cir.setReturnValue(false);
        }
    }
}
