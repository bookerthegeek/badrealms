package com.bookerthegeek.badrealms.mixin;

import com.bookerthegeek.badrealms.BadRealmsConfig;

import com.mojang.realmsclient.client.FileUpload;
import com.mojang.realmsclient.gui.screens.UploadResult;
import java.util.concurrent.CompletableFuture;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FileUpload.class)
public abstract class FileUploadMixin {
    @Inject(method = "startUpload", at = @At("HEAD"), cancellable = true)
    private void badrealms$blockUpload(CallbackInfoReturnable<CompletableFuture<UploadResult>> cir) {
        if (BadRealmsConfig.ENABLE_MOD.get()) cir.setReturnValue(CompletableFuture.completedFuture(new UploadResult(403, "Realms disabled by Bad Realms")));
    }
}