package com.bookerthegeek.badrealms.mixin;

import com.bookerthegeek.badrealms.BadRealmsConfig;

import net.minecraft.client.gui.screens.TitleScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(TitleScreen.class)
public abstract class TitleScreenLayoutMixin {
    @Inject(method = "createNormalMenuOptions", at = @At("RETURN"), cancellable = true)
    private void badrealms$removeOnlineButtonSpacing(int topPos, int spacing, CallbackInfoReturnable<Integer> cir) {
        if (BadRealmsConfig.ENABLE_MOD.get()) cir.setReturnValue(cir.getReturnValue() - spacing);
    }
}