package com.bookerthegeek.badrealms.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.bookerthegeek.badrealms.BadRealmsConfig;
import com.bookerthegeek.badrealms.ServerPreferences;
import com.bookerthegeek.badrealms.SigningMode;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ConfirmScreen;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.SignedMessageChain;
import net.minecraft.network.protocol.game.ClientboundLoginPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPacketListener.class)
public abstract class ClientPacketListenerMixin {
    @Shadow private boolean serverEnforcesSecureChat;


    @Inject(method = "handleLogin(Lnet/minecraft/network/protocol/game/ClientboundLoginPacket;)V", at = @At("RETURN"))
    private void badrealms$promptForSigning(ClientboundLoginPacket packet, CallbackInfo ci) {
        ServerData server = Minecraft.getInstance().getCurrentServer();
        if (!BadRealmsConfig.ENABLE_MOD.get() || server == null || ServerPreferences.mode(server) != SigningMode.PROMPT || !this.serverEnforcesSecureChat) return;
        Minecraft.getInstance().setScreen(new ConfirmScreen(accepted -> {
            ServerPreferences.set(server, accepted ? SigningMode.ALWAYS : SigningMode.NEVER);
            Minecraft.getInstance().setScreen(null);
        }, Component.translatable("badrealms.signing.prompt.title"), Component.translatable("badrealms.signing.prompt.message", server.name), Component.translatable("badrealms.signing.prompt.allow"), Component.translatable("badrealms.signing.prompt.deny")));
    }

    @ModifyExpressionValue(
        method = {"sendChat(Ljava/lang/String;)V", "lambda$sendCommand$0"},
        at = @At(value = "FIELD", target = "Lnet/minecraft/client/multiplayer/ClientPacketListener;signedMessageEncoder:Lnet/minecraft/network/chat/SignedMessageChain$Encoder;"),
        require = 2
    )
    private SignedMessageChain.Encoder badrealms$chooseEncoder(SignedMessageChain.Encoder original) {
        if (!BadRealmsConfig.ENABLE_MOD.get()) return original;
        SigningMode mode = ServerPreferences.mode(Minecraft.getInstance().getCurrentServer());
        return mode.allowsSigning(serverEnforcesSecureChat) ? original : SignedMessageChain.Encoder.UNSIGNED;
    }
}
