package com.bookerthegeek.badrealms.mixin;

import com.bookerthegeek.badrealms.BadRealmsConfig;

import com.mojang.realmsclient.client.Request;
import com.mojang.realmsclient.exception.RealmsHttpException;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Request.class)
public abstract class RequestMixin {
    @Inject(method = "connect", at = @At("HEAD"))
    private void badrealms$blockConnect(CallbackInfoReturnable<Request<?>> cir) {
        if (!BadRealmsConfig.ENABLE_MOD.get()) return;
        throw new RealmsHttpException("Realms disabled by Bad Realms", null);
    }
}