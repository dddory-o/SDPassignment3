package adapter;

import speakers.SpanishSpeaker;
import util.DummyTranslationEngine;

public class SpanishAdapter implements Translator {
    private final SpanishSpeaker spanishSpeaker;

    public SpanishAdapter(SpanishSpeaker spanishSpeaker) {
        this.spanishSpeaker = spanishSpeaker;
    }

    @Override
    public String translate(String text) {
        String translated = DummyTranslationEngine.englishToSpanish(text);
        spanishSpeaker.hablarEspanol(translated);
        return translated;
    }
}
