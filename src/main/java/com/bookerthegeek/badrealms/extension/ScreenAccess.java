package com.bookerthegeek.badrealms.extension;

import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.narration.NarratableEntry;

public interface ScreenAccess {
    <T extends GuiEventListener & Renderable & NarratableEntry> T badrealms$addRenderableWidget(T widget);
    void badrealms$removeWidget(GuiEventListener widget);
}