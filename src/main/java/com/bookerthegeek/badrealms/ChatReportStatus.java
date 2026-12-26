package com.bookerthegeek.badrealms;

import com.google.gson.JsonElement;

public enum ChatReportStatus {
    UNKNOWN, ADVERTISED, UNADVERTISED;

    // Only the status packet decoder writes this value, immediately before constructing the packet.
    private static final ThreadLocal<Boolean> CLAIM = new ThreadLocal<>();

    public static void capture(JsonElement json) {
        JsonElement flag = json != null && json.isJsonObject() ? json.getAsJsonObject().get("preventsChatReports") : null;
        CLAIM.set(flag != null && flag.isJsonPrimitive() && flag.getAsJsonPrimitive().isBoolean() && flag.getAsBoolean());
    }

    public static boolean consume() {
        boolean value = Boolean.TRUE.equals(CLAIM.get());
        CLAIM.remove();
        return value;
    }

    public static void clear() {
        CLAIM.remove();
    }
}
