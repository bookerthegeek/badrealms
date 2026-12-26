package com.bookerthegeek.badrealms.mixin;

import com.bookerthegeek.badrealms.BadRealmsConfig;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Minecraft.class)
public abstract class MinecraftTelemetryMixin {
    @Inject(method = "allowsTelemetry()Z", at = @At("HEAD"), cancellable = true)
    private void badrealms$disableTelemetry(CallbackInfoReturnable<Boolean> cir) {
        if (BadRealmsConfig.ENABLE_MOD.get() && BadRealmsConfig.DISABLE_TELEMETRY.get()) cir.setReturnValue(false);
    }
}
