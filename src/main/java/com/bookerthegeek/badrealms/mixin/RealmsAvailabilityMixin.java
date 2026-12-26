package com.bookerthegeek.badrealms.mixin;

import com.bookerthegeek.badrealms.BadRealmsConfig;
import com.mojang.realmsclient.RealmsAvailability;
import java.util.concurrent.CompletableFuture;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(RealmsAvailability.class)
public abstract class RealmsAvailabilityMixin {
    @Inject(method = "get()Ljava/util/concurrent/CompletableFuture;", at = @At("HEAD"), cancellable = true)
    private static void badrealms$disableAvailability(CallbackInfoReturnable<CompletableFuture<RealmsAvailability.Result>> cir) {
        if (BadRealmsConfig.ENABLE_MOD.get()) cir.setReturnValue(CompletableFuture.completedFuture(new RealmsAvailability.Result(RealmsAvailability.Type.AUTHENTICATION_ERROR)));
    }
}
