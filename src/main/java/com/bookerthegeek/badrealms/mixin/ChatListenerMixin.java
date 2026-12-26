package com.bookerthegeek.badrealms.mixin;

import com.bookerthegeek.badrealms.BadRealmsConfig;
import net.minecraft.client.multiplayer.chat.ChatListener;
import net.minecraft.network.chat.Component;
import java.util.Locale;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChatListener.class)
public abstract class ChatListenerMixin {
    @Inject(method = "handleSystemMessage(Lnet/minecraft/network/chat/Component;Z)V", at = @At("HEAD"), cancellable = true)
    private void badrealms$hideSigningRequest(Component message, boolean remote, CallbackInfo ci) {
        if (!BadRealmsConfig.ENABLE_MOD.get() || !BadRealmsConfig.HIDE_SIGNING_REQUEST_MESSAGE.get() || !remote) return;
        String text = message.getString().toLowerCase(Locale.ROOT);
        if (text.contains("requires signed chat") || text.contains("requires secure chat") || text.contains("must sign your messages") || text.contains("sign your messages to chat")) ci.cancel();
    }
}
