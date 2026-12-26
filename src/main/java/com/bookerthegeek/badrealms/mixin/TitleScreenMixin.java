package com.bookerthegeek.badrealms.mixin;

import com.bookerthegeek.badrealms.BadRealmsConfig;

import net.minecraft.client.gui.screens.TitleScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(TitleScreen.class)
public abstract class TitleScreenMixin {
    @Inject(method = "realmsNotificationsEnabled", at = @At("HEAD"), cancellable = true)
    private void badrealms$disableNotifications(CallbackInfoReturnable<Boolean> cir) {
        if (BadRealmsConfig.ENABLE_MOD.get()) cir.setReturnValue(false);
    }
}