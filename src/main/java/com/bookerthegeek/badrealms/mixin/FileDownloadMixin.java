package com.bookerthegeek.badrealms.mixin;

import com.bookerthegeek.badrealms.BadRealmsConfig;

import com.mojang.realmsclient.client.FileDownload;
import com.mojang.realmsclient.dto.WorldDownload;
import com.mojang.realmsclient.gui.screens.RealmsDownloadLatestWorldScreen;
import net.minecraft.world.level.storage.LevelStorageSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import java.util.OptionalLong;

@Mixin(FileDownload.class)
public abstract class FileDownloadMixin {
    @Shadow private volatile boolean error;

    @Inject(method = "download", at = @At("HEAD"), cancellable = true)
    private void badrealms(WorldDownload worldDownload, String worldName, RealmsDownloadLatestWorldScreen.DownloadStatus downloadStatus, LevelStorageSource levelStorageSource, CallbackInfo ci) {
        if (!BadRealmsConfig.ENABLE_MOD.get()) return;
        this.error = true;
        ci.cancel();
    }

    @Inject(method = "contentLength", at = @At("HEAD"), cancellable = true)
    private static void badrealms(String downloadLink, CallbackInfoReturnable<OptionalLong> cir) {
        if (BadRealmsConfig.ENABLE_MOD.get()) cir.setReturnValue(OptionalLong.empty());
    }
}