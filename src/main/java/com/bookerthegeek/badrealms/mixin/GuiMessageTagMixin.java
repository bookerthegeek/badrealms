package com.bookerthegeek.badrealms.mixin;

import com.bookerthegeek.badrealms.BadRealmsConfig;
import net.minecraft.client.multiplayer.chat.GuiMessageTag;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GuiMessageTag.class)
public abstract class GuiMessageTagMixin {
    @Inject(method = "system()Lnet/minecraft/client/multiplayer/chat/GuiMessageTag;", at = @At("HEAD"), cancellable = true)
    private static void badrealms$hideSystemIndicator(CallbackInfoReturnable<GuiMessageTag> cir) {
        if (BadRealmsConfig.ENABLE_MOD.get() && BadRealmsConfig.HIDE_SYSTEM_MESSAGE_INDICATORS.get()) cir.setReturnValue(null);
    }

    @Inject(method = "systemSinglePlayer()Lnet/minecraft/client/multiplayer/chat/GuiMessageTag;", at = @At("HEAD"), cancellable = true)
    private static void badrealms$hideSinglePlayerSystemIndicator(CallbackInfoReturnable<GuiMessageTag> cir) {
        if (BadRealmsConfig.ENABLE_MOD.get() && BadRealmsConfig.HIDE_SYSTEM_MESSAGE_INDICATORS.get()) cir.setReturnValue(null);
    }
}
