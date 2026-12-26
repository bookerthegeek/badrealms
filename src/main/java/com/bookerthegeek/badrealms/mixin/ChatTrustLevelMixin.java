package com.bookerthegeek.badrealms.mixin;

import com.bookerthegeek.badrealms.BadRealmsConfig;
import net.minecraft.client.multiplayer.chat.ChatTrustLevel;
import net.minecraft.client.multiplayer.chat.GuiMessageTag;
import net.minecraft.network.chat.PlayerChatMessage;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ChatTrustLevel.class)
public abstract class ChatTrustLevelMixin {
    @Inject(method = "createTag(Lnet/minecraft/network/chat/PlayerChatMessage;)Lnet/minecraft/client/multiplayer/chat/GuiMessageTag;", at = @At("HEAD"), cancellable = true)
    private void badrealms$hideChatIndicators(PlayerChatMessage message, CallbackInfoReturnable<GuiMessageTag> cir) {
        if (!BadRealmsConfig.ENABLE_MOD.get()) return;
        ChatTrustLevel level = (ChatTrustLevel)(Object)this;
        if ((level == ChatTrustLevel.NOT_SECURE && BadRealmsConfig.HIDE_INSECURE_MESSAGE_INDICATORS.get())
                || (level == ChatTrustLevel.MODIFIED && BadRealmsConfig.HIDE_MODIFIED_MESSAGE_INDICATORS.get())) cir.setReturnValue(null);
    }
}
