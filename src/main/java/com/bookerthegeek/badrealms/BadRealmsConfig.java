package com.bookerthegeek.badrealms;

import net.neoforged.neoforge.common.ModConfigSpec;

public final class BadRealmsConfig {
    public static final ModConfigSpec SPEC;

    public static final ModConfigSpec.EnumValue<SigningMode> DEFAULT_SIGNING_MODE;
    public static final ModConfigSpec.BooleanValue DEMAND_ON_SERVER;
    public static final ModConfigSpec.BooleanValue HIDE_SIGNING_REQUEST_MESSAGE;

    public static final ModConfigSpec.BooleanValue SHOW_SERVER_SAFETY;
    public static final ModConfigSpec.BooleanValue HIDE_WARNING_TOAST;

    public static final ModConfigSpec.BooleanValue HIDE_INSECURE_MESSAGE_INDICATORS;
    public static final ModConfigSpec.BooleanValue HIDE_MODIFIED_MESSAGE_INDICATORS;
    public static final ModConfigSpec.BooleanValue HIDE_SYSTEM_MESSAGE_INDICATORS;

    public static final ModConfigSpec.BooleanValue ALWAYS_HIDE_REPORT_BUTTON;

    public static final ModConfigSpec.BooleanValue DISABLE_TELEMETRY;
    public static final ModConfigSpec.BooleanValue REMOVE_TELEMETRY_BUTTON;

    public static final ModConfigSpec.BooleanValue ENABLE_MOD;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();

        builder.push("chatSigning");
        DEFAULT_SIGNING_MODE = builder
                .comment("Configuration options are documented below. Controls when outgoing chat messages are signed. Default: NEVER. Accepted values: ALWAYS (always sign), NEVER (never sign), PROMPT (stay unsigned unless you accept a prompt on a server requiring signing), ON_DEMAND (automatically sign when a server requires signing).")
                .translation("badrealms.configuration.defaultSigningMode")
                .defineEnum("defaultSigningMode", SigningMode.NEVER);
        DEMAND_ON_SERVER = builder
                .comment("Prevents joining servers that do not advertise No Chat Reports support. Default: false. Accepted values: true, false.")
                .translation("badrealms.configuration.demandOnServer")
                .define("demandOnServer", false);
        HIDE_SIGNING_REQUEST_MESSAGE = builder
                .comment("Hides chat-signing request messages. Default: false. Accepted values: true, false.")
                .translation("badrealms.configuration.hideSigningRequestMessage")
                .define("hideSigningRequestMessage", false);
        builder.pop();

        builder.push("serverSafety");
        SHOW_SERVER_SAFETY = builder
                .comment("Displays server safety status in the chat screen. Default: true. Accepted values: true, false.")
                .translation("badrealms.configuration.showServerSafety")
                .define("showServerSafety", true);
        HIDE_WARNING_TOAST = builder
                .comment("Hides the warning toast when joining servers that allow unsigned messages. Default: true. Accepted values: true, false.")
                .translation("badrealms.configuration.hideWarningToast")
                .define("hideWarningToast", true);
        builder.pop();

        builder.push("chatIndicators");
        HIDE_INSECURE_MESSAGE_INDICATORS = builder
                .comment("Hides indicators on insecure chat messages. Default: true. Accepted values: true, false.")
                .translation("badrealms.configuration.hideInsecureMessageIndicators")
                .define("hideInsecureMessageIndicators", true);
        HIDE_MODIFIED_MESSAGE_INDICATORS = builder
                .comment("Hides indicators on modified chat messages. Default: true. Accepted values: true, false.")
                .translation("badrealms.configuration.hideModifiedMessageIndicators")
                .define("hideModifiedMessageIndicators", true);
        HIDE_SYSTEM_MESSAGE_INDICATORS = builder
                .comment("Hides indicators on system messages. Default: true. Accepted values: true, false.")
                .translation("badrealms.configuration.hideSystemMessageIndicators")
                .define("hideSystemMessageIndicators", true);
        builder.pop();

        builder.push("reporting");
        ALWAYS_HIDE_REPORT_BUTTON = builder
                .comment("Always hides the player-report button in Social Interactions. Default: false. Accepted values: true, false.")
                .translation("badrealms.configuration.alwaysHideReportButton")
                .define("alwaysHideReportButton", false);
        builder.pop();

        builder.push("telemetry");
        DISABLE_TELEMETRY = builder
                .comment("Disables Minecraft telemetry. Default: true. Accepted values: true, false.")
                .translation("badrealms.configuration.disableTelemetry")
                .define("disableTelemetry", true);
        REMOVE_TELEMETRY_BUTTON = builder
                .comment("Removes the telemetry button from Options when telemetry is disabled. Default: true. Accepted values: true, false.")
                .translation("badrealms.configuration.removeTelemetryButton")
                .define("removeTelemetryButton", true);
        builder.pop();

        builder.push("general");
        ENABLE_MOD = builder
                .comment("Enables or disables Bad Realms features. Default: true. Accepted values: true, false.")
                .translation("badrealms.configuration.enableMod")
                .define("enableMod", true);
        builder.pop();

        SPEC = builder.build();
    }

    private BadRealmsConfig() {
    }
}
