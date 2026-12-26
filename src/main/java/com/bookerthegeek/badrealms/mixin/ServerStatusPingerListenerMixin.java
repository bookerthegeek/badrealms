package com.bookerthegeek.badrealms.mixin;
import com.bookerthegeek.badrealms.extension.ChatReportStatusPacketExtension;
import com.bookerthegeek.badrealms.extension.ServerDataExtension;

import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.network.protocol.status.ClientboundStatusResponsePacket;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "net.minecraft.client.multiplayer.ServerStatusPinger$1")
public abstract class ServerStatusPingerListenerMixin {
    @Shadow(remap = false) @Final
    private ServerData val$data;

    @Inject(method = "handleStatusResponse(Lnet/minecraft/network/protocol/status/ClientboundStatusResponsePacket;)V", at = @At("HEAD"))
    private void badrealms$readAdvertisedFlag(ClientboundStatusResponsePacket packet, CallbackInfo ci) {
        boolean prevents = ((ChatReportStatusPacketExtension) (Object) packet).badrealms$preventsChatReports();
        ((ServerDataExtension) this.val$data).badrealms$setPreventsChatReports(prevents);
    }
}
