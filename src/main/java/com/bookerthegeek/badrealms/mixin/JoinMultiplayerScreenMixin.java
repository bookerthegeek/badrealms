package com.bookerthegeek.badrealms.mixin;

import com.bookerthegeek.badrealms.BadRealmsConfig;
import com.bookerthegeek.badrealms.ChatReportStatus;
import com.bookerthegeek.badrealms.extension.ServerDataExtension;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.AlertScreen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(JoinMultiplayerScreen.class)
public abstract class JoinMultiplayerScreenMixin {
    @Inject(method = "join(Lnet/minecraft/client/multiplayer/ServerData;)V", at = @At("HEAD"), cancellable = true)
    private void badrealms$demandAdvertisedSupport(ServerData data, CallbackInfo ci) {
        if (!BadRealmsConfig.ENABLE_MOD.get() || !BadRealmsConfig.DEMAND_ON_SERVER.get()) return;
        var status = ((ServerDataExtension)data).badrealms$status();
        if (status == ChatReportStatus.ADVERTISED) return;
        ci.cancel();
        Minecraft client = Minecraft.getInstance();
        client.setScreen(new AlertScreen(() -> client.setScreen((JoinMultiplayerScreen)(Object)this),
                Component.literal("Bad Realms"), Component.translatable(status == ChatReportStatus.UNKNOWN
                        ? "badrealms.server.pending" : "badrealms.server.demanded")));
    }
}
