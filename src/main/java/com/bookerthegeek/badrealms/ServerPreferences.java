package com.bookerthegeek.badrealms;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerData;

public final class ServerPreferences {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Type MAP_TYPE = new TypeToken<Map<String, String>>() {}.getType();
    private static final Map<String, SigningMode> MODES = new LinkedHashMap<>();
    private static boolean loaded;

    private ServerPreferences() {}

    public static synchronized SigningMode mode(ServerData server) {
        load();
        if (server == null || server.ip == null || server.ip.isBlank()) return BadRealmsConfig.DEFAULT_SIGNING_MODE.get();
        return MODES.getOrDefault(server.ip.trim().toLowerCase(java.util.Locale.ROOT), BadRealmsConfig.DEFAULT_SIGNING_MODE.get());
    }

    public static synchronized void set(ServerData server, SigningMode mode) {
        if (server == null || server.ip == null || server.ip.isBlank()) return;
        load();
        String key = server.ip.trim().toLowerCase(java.util.Locale.ROOT);
        MODES.put(key, mode);
        save();
    }

    public static synchronized java.util.List<String> addresses() {
        load();
        return java.util.List.copyOf(MODES.keySet());
    }

    public static synchronized boolean hasOverride(ServerData server) {
        load();
        return MODES.containsKey(server.ip.trim().toLowerCase(java.util.Locale.ROOT));
    }

    public static synchronized void cycle(ServerData server) {
        load();
        String key = server.ip.trim().toLowerCase(java.util.Locale.ROOT);
        SigningMode current = MODES.get(key);
        SigningMode[] modes = SigningMode.values();
        int next = current == null ? 0 : current.ordinal() + 1;
        if (next == modes.length) MODES.remove(key);
        else MODES.put(key, modes[next]);
        save();
    }

    private static Path path() {
        return Minecraft.getInstance().gameDirectory.toPath().resolve("config").resolve("badrealms-server-preferences.json");
    }

    private static void load() {
        if (loaded) return;
        loaded = true;
        Path path = path();
        if (!Files.isRegularFile(path)) return;
        try (var reader = Files.newBufferedReader(path)) {
            Map<String, String> values = GSON.fromJson(reader, MAP_TYPE);
            if (values != null) values.forEach((key, value) -> {
                try { MODES.put(key.toLowerCase(java.util.Locale.ROOT), SigningMode.valueOf(value)); }
                catch (IllegalArgumentException ignored) { }
            });
        } catch (IOException | RuntimeException exception) {
            System.err.println("Bad Realms could not read per-server preferences: " + exception.getMessage());
        }
    }

    private static void save() {
        Path path = path();
        try {
            Files.createDirectories(path.getParent());
            Map<String, String> values = new LinkedHashMap<>();
            MODES.forEach((key, value) -> values.put(key, value.name()));
            try (var writer = Files.newBufferedWriter(path)) { GSON.toJson(values, writer); }
        } catch (IOException exception) {
            System.err.println("Bad Realms could not save per-server preferences: " + exception.getMessage());
        }
    }
}
