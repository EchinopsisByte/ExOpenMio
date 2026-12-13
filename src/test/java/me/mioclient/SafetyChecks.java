package me.mioclient;

import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.HexFormat;

/** Runs without starting Fabric, acquiring credentials or making network requests. */
public final class SafetyChecks {
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }

    private static void verify(String file, String sha256) throws Exception {
        byte[] data = Files.readAllBytes(Path.of(file));
        check(HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(data)).equals(sha256), file);
    }

    public static void main(String[] args) throws Exception {
        check(!ExternalServices.PROFILES && !ExternalServices.STATS && !ExternalServices.PRICES
                && !ExternalServices.IMGUR && !ExternalServices.LATENCY && !ExternalServices.PRESENCE,
                "External integrations must default to off");
        String example = "https://discord.com/api/webhooks/123456789012345678/abcdefghijklmnopqrstuvwxyz";
        check(ExternalServices.webhook(example).equals(example), "Valid webhook rejected");
        check(ExternalServices.webhook(null).isEmpty(), "Missing webhook");
        for (String invalid : new String[] {"", "https://discord.com", example + "?x=1", example + "/extra",
                example.replace("https:", "http:"), example.replace(".com", ".com.invalid"),
                example.replace(".com", ".com@invalid")}) {
            check(ExternalServices.webhook(invalid).isEmpty(), "Unsafe webhook accepted");
        }
        verify("gradle/wrapper/gradle-wrapper.jar", "cb0da6751c2b753a16ac168bb354870ebb1e162e9083f116729cec9c781156b8");
        verify("src/main/resources/strings.bin", "b9f4446550fde42883c55fecd22bbc9ba105ab15ddec2b3c0abd87e2d8328e61");
        verify("src/main/resources/mio/-8381037589029380890.bin", "591132e683c609205133efed08724c7e18faff501cf86a627f18affa05d258f4");
        check(!Files.exists(Path.of("libs/mio-loader.jar")), "Legacy loader present");
        try (var files = Files.walk(Path.of("src/main/java"))) {
            for (Path file : files.filter(p -> p.toString().endsWith(".java")).toList()) {
                String source = Files.readString(file);
                for (String marker : new String[] {"auth.mioclient.me", ".authtoken", "api.country.is",
                        "killstreaks.zip", "webhook.json", "https://mioclient.me/"}) {
                    check(!source.contains(marker), "Legacy reference in " + file + " to " + marker);
                }
            }
        }
        System.out.println("Offline safety checks passed");
    }
}
