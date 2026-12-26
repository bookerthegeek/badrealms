package com.bookerthegeek.badrealms.mixin;

import com.bookerthegeek.badrealms.ChatReportStatus;
import com.bookerthegeek.badrealms.extension.ServerDataExtension;
import net.minecraft.client.multiplayer.ServerData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerData.class)
public abstract class ServerDataMixin implements ServerDataExtension {
    @Shadow public String ip;
    @Shadow public abstract ServerData.State state();
    @Unique private volatile ChatReportStatus badrealms$status = ChatReportStatus.UNKNOWN;
    @Unique private String badrealms$pingAddress;

    @Inject(method = "setState", at = @At("HEAD"))
    private void badrealms$resetStatus(ServerData.State state, CallbackInfo ci) {
        if (state == ServerData.State.PINGING || state == ServerData.State.INITIAL) {
            badrealms$status = ChatReportStatus.UNKNOWN;
            badrealms$pingAddress = ip;
        }
    }

    @Override
    public ChatReportStatus badrealms$status() {
        return state() == ServerData.State.SUCCESSFUL && ip.equals(badrealms$pingAddress)
                ? badrealms$status : ChatReportStatus.UNKNOWN;
    }

    @Override
    public void badrealms$setPreventsChatReports(boolean value) {
        badrealms$status = value ? ChatReportStatus.ADVERTISED : ChatReportStatus.UNADVERTISED;
    }
}
