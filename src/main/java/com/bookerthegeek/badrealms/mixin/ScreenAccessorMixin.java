package com.bookerthegeek.badrealms.mixin;

import com.bookerthegeek.badrealms.extension.ScreenAccess;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.narration.NarratableEntry;
import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(Screen.class)
public abstract class ScreenAccessorMixin implements ScreenAccess {
    @Override @Invoker("addRenderableWidget")
    public abstract <T extends GuiEventListener & Renderable & NarratableEntry> T badrealms$addRenderableWidget(T widget);

    @Override @Invoker("removeWidget")
    public abstract void badrealms$removeWidget(GuiEventListener widget);
}