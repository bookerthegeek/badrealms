package com.bookerthegeek.badrealms.mixin;

import com.bookerthegeek.badrealms.BadRealmsScreen;
import net.minecraft.client.Options;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.options.ChatOptionsScreen;
import net.minecraft.client.gui.screens.options.OptionsSubScreen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChatOptionsScreen.class)
public abstract class ChatOptionsScreenMixin extends OptionsSubScreen {
    protected ChatOptionsScreenMixin(Screen parent, Options options, Component title) {
        super(parent, options, title);
    }

    @Inject(method = "addOptions", at = @At("HEAD"))
    private void badrealms$addMenu(CallbackInfo ci) {
        // Keep this accessible when disabled so players can turn the mod back on.
        list.addSmall(Button.builder(Component.translatable("badrealms.menu"),
                button -> minecraft.setScreen(new BadRealmsScreen(this, options))).width(310).build(), null);
    }
}
