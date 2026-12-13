package me.mioclient;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

/* compiled from: 0.java */
/* loaded from: mio-yarn.jar:me/mioclient/DiscordNotifsHelperSearchHelper4.class */
public final class DiscordNotifsHelperSearchHelper4 implements SearchHelper_4 {
    public static HttpResponse<String> getHttpResponse2959(HttpRequest request) {
        if (!ExternalServices.PROFILES) throw new IllegalStateException("Profile lookups disabled");
        try (HttpClient client = HttpClient.newHttpClient()) {
            return client.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(e);
        } catch (java.io.IOException e) {
            throw new java.io.UncheckedIOException(e);
        }
    }

    public static HttpRequest.Builder getBuilder2963(String url) {
        return HttpRequest.newBuilder(URI.create(url)).timeout(java.time.Duration.ofSeconds(10)).GET();
    }
}
