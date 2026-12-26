package com.bookerthegeek.badrealms.mixin;

import com.bookerthegeek.badrealms.BadRealmsConfig;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.social.PlayerEntry;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.jspecify.annotations.Nullable;

@Mixin(PlayerEntry.class)
public abstract class PlayerEntryMixin {
    @Shadow @Nullable private Button reportButton;
    @Inject(method = "<init>", at = @At("RETURN"))
    private void badrealms$hidePlayerReportButton(CallbackInfo ci) {
        if (BadRealmsConfig.ENABLE_MOD.get() && BadRealmsConfig.ALWAYS_HIDE_REPORT_BUTTON.get() && this.reportButton != null) this.reportButton.visible = false;
    }
}
