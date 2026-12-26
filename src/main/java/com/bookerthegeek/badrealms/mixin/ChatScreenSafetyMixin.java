package com.bookerthegeek.badrealms.mixin;
import com.bookerthegeek.badrealms.extension.ServerDataExtension;

import com.bookerthegeek.badrealms.BadRealmsConfig;
import com.bookerthegeek.badrealms.ServerPreferences;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChatScreen.class)
public abstract class ChatScreenSafetyMixin {
    @Inject(method = "extractRenderState(Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIF)V", at = @At("RETURN"))
    private void badrealms$showServerSafety(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
        if (!BadRealmsConfig.ENABLE_MOD.get() || !BadRealmsConfig.SHOW_SERVER_SAFETY.get()) return;
        ServerData server = Minecraft.getInstance().getCurrentServer();
        if (server == null) return;
        var status = ((ServerDataExtension)server).badrealms$status();
        Component label = Component.translatable("badrealms.server." + status.name(), ServerPreferences.mode(server).name());
        graphics.text(Minecraft.getInstance().font, label, 4, 4, 0xFFFFFFFF);
    }
}
