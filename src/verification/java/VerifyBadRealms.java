import com.bookerthegeek.badrealms.ChatReportStatus;
import com.bookerthegeek.badrealms.SigningMode;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.jar.JarFile;

public final class VerifyBadRealms {
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }

    private static JsonObject read(JarFile jar, String name) throws IOException {
        var entry = jar.getJarEntry(name);
        check(entry != null, "Missing " + name);
        try (var reader = new InputStreamReader(jar.getInputStream(entry), StandardCharsets.UTF_8)) {
            return JsonParser.parseReader(reader).getAsJsonObject();
        }
    }

    public static void main(String[] args) throws IOException {
        for (boolean enforced : new boolean[]{false, true}) {
            check(SigningMode.ALWAYS.allowsSigning(enforced), "ALWAYS");
            check(!SigningMode.NEVER.allowsSigning(enforced), "NEVER");
            check(!SigningMode.PROMPT.allowsSigning(enforced), "PROMPT requires consent");
            check(SigningMode.ON_DEMAND.allowsSigning(enforced) == enforced, "ON_DEMAND");
        }
        for (String value : new String[]{"true", "false", "null", "1", "\"true\"", "[]", "{}"}) {
            ChatReportStatus.capture(JsonParser.parseString("{\"preventsChatReports\":" + value + "}"));
            check(ChatReportStatus.consume() == value.equals("true"), "Invalid claim handling for " + value);
            check(!ChatReportStatus.consume(), "Claim leaked between servers");
        }
        ChatReportStatus.capture(new JsonObject());
        check(!ChatReportStatus.consume(), "Missing claim");

        try (var jar = new JarFile(args[0])) {
            check(jar.getJarEntry("com/bookerthegeek/badrealms/BadRealms.class") != null, "Missing mod entry point");
            try (var stream = jar.getInputStream(jar.getJarEntry("META-INF/neoforge.mods.toml"))) {
                String metadata = new String(stream.readAllBytes(), StandardCharsets.UTF_8);
                for (String key : new String[]{"logoFile", "iconFile"}) {
                    check(metadata.lines().anyMatch(line -> line.trim().equals(key + "=\"logo.png\"")),
                            "Missing mod menu image declaration: " + key);
                }
            }
            var logo = jar.getJarEntry("logo.png");
            check(logo != null, "Missing mod menu logo");
            try (var stream = jar.getInputStream(logo)) {
                check(javax.imageio.ImageIO.read(stream) != null, "Invalid mod menu logo");
            }
            var config = read(jar, "badrealms.mixins.json");
            String prefix = config.get("package").getAsString().replace('.', '/') + "/";
            var client = config.getAsJsonArray("client");
            check(!client.isEmpty(), "No client mixins");
            for (var mixin : client) {
                String name = prefix + mixin.getAsString() + ".class";
                check(jar.getJarEntry(name) != null, "Missing " + name);
            }
            String lang = "assets/badrealms/lang/";
            var english = read(jar, lang + "en_us.json");
            for (var entry : jar.stream().filter(e -> e.getName().startsWith(lang) && e.getName().endsWith(".json")).toList()) {
                var translations = read(jar, entry.getName());
                for (var key : translations.keySet()) {
                    check(english.has(key), "Unknown key " + key);
                    String text = translations.get(key).getAsString();
                    check(!text.isBlank() && text.split("%s", -1).length == english.get(key).getAsString().split("%s", -1).length,
                            "Invalid translation " + entry.getName() + " " + key);
                }
            }
            System.out.println("Verified signing modes, status parsing, translations and " + client.size() + " packaged mixins.");
        }
    }
}
