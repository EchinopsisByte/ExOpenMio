package me.mioclient;

/** Launch-time consent stays outside saved or imported client presets. */
public final class ExternalServices {
    private ExternalServices() {}

    public static final boolean PROFILES = Boolean.getBoolean("exopenmio.profiles");
    public static final boolean STATS = Boolean.getBoolean("exopenmio.stats");
    public static final boolean PRICES = Boolean.getBoolean("exopenmio.prices");
    public static final boolean PRESENCE = Boolean.getBoolean("exopenmio.presence");
    public static final boolean IMGUR = Boolean.getBoolean("exopenmio.imgur");
    public static final boolean LATENCY = Boolean.getBoolean("exopenmio.latency");

    static String webhook(String value) {
        if (value == null || !value.matches("https://discord\\.com/api/webhooks/[0-9]{15,22}/[A-Za-z0-9_-]{20,200}")) {
            return "";
        }
        return value;
    }
}
