package me.mioclient;

import com.google.gson.JsonObject;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

/* compiled from: 0.java */
/* loaded from: mio-yarn.jar:me/mioclient/DiscordNotifsHelper.class */
public class DiscordNotifsHelper implements SearchHelper_4 {
    private final String endpoint = ExternalServices.webhook(System.getenv("EXOPENMIO_DISCORD_WEBHOOK"));

    public boolean configured() {
        return !endpoint.isEmpty();
    }

    public void do1201(String str) {
        if (!configured()) return;
        executorService.submit(() -> {
            try (HttpClient client = HttpClient.newHttpClient()) {
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("content", str);
                JsonObject mentions = new JsonObject();
                mentions.add("parse", new com.google.gson.JsonArray());
                jsonObject.add("allowed_mentions", mentions);
                var request = HttpRequest.newBuilder(java.net.URI.create(endpoint))
                        .timeout(java.time.Duration.ofSeconds(10))
                        .header("Content-Type", "application/json")
                        .POST(HttpRequest.BodyPublishers.ofString(SearchHelper_4.gson.toJson(jsonObject)))
                        .build();
                client.send(request, HttpResponse.BodyHandlers.discarding());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } catch (java.io.IOException ignored) {
                // Network exception messages can contain the webhook URL.
            }
        });
    }
}
