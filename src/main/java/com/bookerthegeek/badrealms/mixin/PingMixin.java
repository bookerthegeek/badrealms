package com.bookerthegeek.badrealms.mixin;

import com.bookerthegeek.badrealms.BadRealmsConfig;

import com.mojang.realmsclient.dto.RegionPingResult;
import com.mojang.realmsclient.client.Ping;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import java.util.List;

@Mixin(Ping.class)
public abstract class PingMixin {
    @Inject(method = "ping([Lcom/mojang/realmsclient/client/Ping$Region;)Ljava/util/List;", at = @At("HEAD"), cancellable = true)
    private static void badrealms(CallbackInfoReturnable<List<RegionPingResult>> cir) {
        if (BadRealmsConfig.ENABLE_MOD.get()) cir.setReturnValue(List.of());
    }
}