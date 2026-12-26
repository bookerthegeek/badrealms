package com.bookerthegeek.badrealms;

import java.util.ArrayList;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.client.event.ScreenEvent;
import net.neoforged.neoforge.common.NeoForge;

@Mod(value = BadRealms.MOD_ID, dist = Dist.CLIENT)
public final class BadRealms {
    public static final String MOD_ID = "badrealms";

    public BadRealms(ModContainer container) {
        container.registerConfig(ModConfig.Type.CLIENT, BadRealmsConfig.SPEC, "badrealms.toml");
        container.registerExtensionPoint(IConfigScreenFactory.class,
                (mod, parent) -> new BadRealmsScreen(parent, Minecraft.getInstance().options));
        NeoForge.EVENT_BUS.addListener(BadRealms::onScreenOpening);
        NeoForge.EVENT_BUS.addListener(BadRealms::onScreenInit);
    }

    private static void onScreenOpening(ScreenEvent.Opening event) {
        if (!BadRealmsConfig.ENABLE_MOD.get()) return;
        if (event.getNewScreen() != null && event.getNewScreen().getClass().getName().startsWith("com.mojang.realmsclient.")) {
            event.setCanceled(true);
        }
    }

    private static void onScreenInit(ScreenEvent.Init.Post event) {
        if (!BadRealmsConfig.ENABLE_MOD.get()) return;
        if (!(event.getScreen() instanceof TitleScreen)) return;
        for (var listener : new ArrayList<>(event.getListenersList())) {
            if (listener instanceof AbstractWidget widget && widget.getMessage().getContents() instanceof TranslatableContents contents && contents.getKey().equals("menu.online")) {
                event.removeListener(listener);
            }
        }
    }
}
