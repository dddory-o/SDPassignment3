package util;

public class DummyTranslationEngine {
    public static String englishToFrench(String text) {
        if (text.equalsIgnoreCase("hello")) return "bonjour";
        if (text.equalsIgnoreCase("goodbye")) return "au revoir";
        return "[french translation unavailable]";
    }

    public static String englishToSpanish(String text) {
        if (text.equalsIgnoreCase("hello")) return "hola";
        if (text.equalsIgnoreCase("goodbye")) return "adiós";
        return "[spanish translation unavailable]";
    }
}
