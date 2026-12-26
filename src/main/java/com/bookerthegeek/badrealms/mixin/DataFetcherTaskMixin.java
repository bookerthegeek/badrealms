package com.bookerthegeek.badrealms.mixin;

import com.bookerthegeek.badrealms.BadRealmsConfig;

import com.mojang.realmsclient.gui.task.DataFetcher;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(DataFetcher.Task.class)
public abstract class DataFetcherTaskMixin {
    @Inject(method = "updateIfNeeded", at = @At("HEAD"), cancellable = true)
    private void badrealms$stopPolling(long currentTime, CallbackInfo ci) {
        if (BadRealmsConfig.ENABLE_MOD.get()) ci.cancel();
    }
}
