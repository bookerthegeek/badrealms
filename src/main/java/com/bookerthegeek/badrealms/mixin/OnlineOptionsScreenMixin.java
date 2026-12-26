package com.bookerthegeek.badrealms.mixin;

import com.bookerthegeek.badrealms.BadRealmsConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.Options;
import net.minecraft.client.gui.screens.options.OnlineOptionsScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Arrays;

@Mixin(OnlineOptionsScreen.class)
public abstract class OnlineOptionsScreenMixin {
    @Inject(
            method = "options(Lnet/minecraft/client/Options;Lnet/minecraft/client/Minecraft;)[Lnet/minecraft/client/OptionInstance;",
            at = @At("RETURN"),
            cancellable = true
    )
    private void badrealms$disableAndHideRealmsNotifications(Options options, Minecraft minecraft, CallbackInfoReturnable<OptionInstance<?>[]> cir) {
        if (!BadRealmsConfig.ENABLE_MOD.get()) return;

        OptionInstance<Boolean> realmsNotifications = options.realmsNotifications();
        realmsNotifications.set(false);
        cir.setReturnValue(Arrays.stream(cir.getReturnValue())
                .filter(option -> option != realmsNotifications)
                .toArray(OptionInstance<?>[]::new));
    }
}
