package com.bookerthegeek.badrealms;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.Options;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.CycleButton;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.layouts.FrameLayout;
import net.minecraft.client.gui.layouts.GridLayout;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.options.OptionsSubScreen;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.ServerList;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.CommonComponents;
import net.neoforged.neoforge.common.ModConfigSpec;

import static com.bookerthegeek.badrealms.BadRealmsConfig.*;

public final class BadRealmsScreen extends Screen {
    private final Screen parent;
    private final Options options;

    public BadRealmsScreen(Screen parent, Options options) {
        super(Component.translatable("badrealms.menu"));
        this.parent = parent;
        this.options = options;
    }

    private static CycleButton<Boolean> toggle(String key, ModConfigSpec.BooleanValue setting) {
        return CycleButton.onOffBuilder(setting.get())
                .withTooltip(value -> Tooltip.create(Component.translatable("badrealms.help." + key)))
                .create(Component.translatable("badrealms.configuration." + key), (button, value) -> {
                    setting.set(value);
                    setting.save();
                });
    }

    @Override
    protected void init() {
        GridLayout grid = new GridLayout().columnSpacing(10).rowSpacing(5);
        grid.addChild(new StringWidget(title, font), 0, 0, 1, 2,
                cell -> cell.alignHorizontallyCenter().paddingBottom(8));

        grid.addChild(toggle("enableMod", ENABLE_MOD), 1, 0);
        grid.addChild(CycleButton.<SigningMode>builder(mode -> Component.literal(mode.name()), DEFAULT_SIGNING_MODE.get())
                .withValues(SigningMode.values())
                .withTooltip(mode -> Tooltip.create(Component.translatable("badrealms.help." + mode.name())))
                .create(Component.translatable("badrealms.configuration.defaultSigningMode"), (button, value) -> {
                    DEFAULT_SIGNING_MODE.set(value);
                    DEFAULT_SIGNING_MODE.save();
                }), 1, 1);
        grid.addChild(toggle("demandOnServer", DEMAND_ON_SERVER), 2, 0);
        grid.addChild(toggle("hideSigningRequestMessage", HIDE_SIGNING_REQUEST_MESSAGE), 2, 1);
        grid.addChild(toggle("showServerSafety", SHOW_SERVER_SAFETY), 3, 0);
        grid.addChild(toggle("hideWarningToast", HIDE_WARNING_TOAST), 3, 1);
        grid.addChild(toggle("hideInsecureMessageIndicators", HIDE_INSECURE_MESSAGE_INDICATORS), 4, 0);
        grid.addChild(toggle("hideModifiedMessageIndicators", HIDE_MODIFIED_MESSAGE_INDICATORS), 4, 1);
        grid.addChild(toggle("hideSystemMessageIndicators", HIDE_SYSTEM_MESSAGE_INDICATORS), 5, 0);
        grid.addChild(toggle("alwaysHideReportButton", ALWAYS_HIDE_REPORT_BUTTON), 5, 1);
        grid.addChild(toggle("disableTelemetry", DISABLE_TELEMETRY), 6, 0);
        grid.addChild(toggle("removeTelemetryButton", REMOVE_TELEMETRY_BUTTON), 6, 1);

        grid.addChild(Button.builder(Component.translatable("badrealms.servers"),
                button -> minecraft.setScreen(new Servers(this, options))).width(150).build(), 7, 0, cell -> cell.paddingTop(10));
        grid.addChild(Button.builder(CommonComponents.GUI_DONE, button -> onClose()).width(150).build(),
                7, 1, cell -> cell.paddingTop(10));
        grid.arrangeElements();
        FrameLayout.centerInRectangle(grid, 0, 0, width, height);
        grid.visitWidgets(this::addRenderableWidget);
    }

    @Override
    public void onClose() {
        minecraft.setScreen(parent);
    }

    private static final class Servers extends OptionsSubScreen {
        Servers(Screen parent, Options options) {
            super(parent, options, Component.translatable("badrealms.servers.title"));
        }

        private static void add(Map<String, ServerData> servers, ServerData server) {
            if (server != null && server.ip != null && !server.ip.isBlank()) {
                servers.putIfAbsent(server.ip.trim().toLowerCase(Locale.ROOT), server);
            }
        }

        @Override
        protected void addOptions() {
            Map<String, ServerData> servers = new LinkedHashMap<>();
            add(servers, minecraft.getCurrentServer());
            ServerList saved = new ServerList(minecraft);
            saved.load();
            for (int i = 0; i < saved.size(); i++) add(servers, saved.get(i));
            for (String address : ServerPreferences.addresses()) {
                servers.putIfAbsent(address, new ServerData(address, address, ServerData.Type.OTHER));
            }
            if (servers.isEmpty()) list.addHeader(Component.translatable("badrealms.servers.empty"));
            for (var entry : servers.entrySet()) {
                String address = entry.getKey();
                var server = entry.getValue();
                Button button = Button.builder(serverLabel(server), clicked -> {
                    ServerPreferences.cycle(server);
                    clicked.setMessage(serverLabel(server));
                }).width(310).tooltip(Tooltip.create(Component.literal(address))).build();
                list.addSmall(button, null);
            }
        }

        private static Component serverLabel(ServerData server) {
            Component mode = ServerPreferences.hasOverride(server)
                    ? Component.literal(ServerPreferences.mode(server).name())
                    : Component.translatable("badrealms.inherit", DEFAULT_SIGNING_MODE.get().name());
            return Component.literal(server.name + " - ").append(Component.translatable("badrealms.multiplayer.signing", mode));
        }
    }
}
