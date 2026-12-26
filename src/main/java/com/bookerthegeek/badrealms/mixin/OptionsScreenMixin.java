package com.bookerthegeek.badrealms.mixin;

import com.bookerthegeek.badrealms.BadRealmsConfig;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.options.OptionsScreen;
import net.minecraft.network.chat.contents.TranslatableContents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(OptionsScreen.class)
public abstract class OptionsScreenMixin {
@Inject(method = "init()V", at = @At("RETURN"))
    private void badrealms$removeTelemetryButton(CallbackInfo ci) {
        if (!BadRealmsConfig.ENABLE_MOD.get() || !BadRealmsConfig.DISABLE_TELEMETRY.get() || !BadRealmsConfig.REMOVE_TELEMETRY_BUTTON.get()) return;
        OptionsScreen screen = (OptionsScreen)(Object)this;
        for (GuiEventListener child : java.util.List.copyOf(screen.children())) {
            if (child instanceof Button button && button.getMessage().getContents() instanceof TranslatableContents contents && contents.getKey().equals("options.telemetry")) {
                ((com.bookerthegeek.badrealms.extension.ScreenAccess)(Object)this).badrealms$removeWidget(child);
            }
        }
    }
}
