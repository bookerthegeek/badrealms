package com.bookerthegeek.badrealms.mixin;
import com.bookerthegeek.badrealms.extension.ChatReportStatusPacketExtension;

import com.bookerthegeek.badrealms.ChatReportStatus;
import io.netty.buffer.ByteBuf;
import com.google.gson.JsonElement;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.status.ClientboundStatusResponsePacket;
import net.minecraft.network.protocol.status.ServerStatus;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientboundStatusResponsePacket.class)
public abstract class ClientboundStatusResponsePacketMixin implements ChatReportStatusPacketExtension {
    @Shadow @Final @Mutable
    public static StreamCodec<FriendlyByteBuf, ClientboundStatusResponsePacket> STREAM_CODEC;

    @Unique
    private boolean badrealms$preventsChatReports;

    @Override
    public boolean badrealms$preventsChatReports() {
        return this.badrealms$preventsChatReports;
    }

    @Inject(method = "<init>(Lnet/minecraft/network/protocol/status/ServerStatus;)V", at = @At("RETURN"))
    private void badrealms$storeChatReportStatus(ServerStatus status, CallbackInfo ci) {
        this.badrealms$preventsChatReports = ChatReportStatus.consume();
    }

    @ModifyExpressionValue(method = "<clinit>", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/network/codec/ByteBufCodecs;lenientJson(I)Lnet/minecraft/network/codec/StreamCodec;"))
    private static StreamCodec<ByteBuf, JsonElement> badrealms$captureClaim(StreamCodec<ByteBuf, JsonElement> original) {
        return StreamCodec.of(original::encode, input -> {
            JsonElement json = original.decode(input);
            ChatReportStatus.capture(json);
            return json;
        });
    }

    @Inject(method = "<clinit>", at = @At("RETURN"))
    private static void badrealms$wrapPacketCodec(CallbackInfo ci) {
        StreamCodec<FriendlyByteBuf, ClientboundStatusResponsePacket> original = STREAM_CODEC;
        STREAM_CODEC = StreamCodec.of(original::encode, input -> {
            ChatReportStatus.clear();
            try {
                return original.decode(input);
            } finally {
                ChatReportStatus.clear();
            }
        });
    }
}
