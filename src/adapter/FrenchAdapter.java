package adapter;

import speakers.FrenchSpeaker;
import util.DummyTranslationEngine;

public class FrenchAdapter implements Translator {
    private final FrenchSpeaker frenchSpeaker;

    public FrenchAdapter(FrenchSpeaker frenchSpeaker) {
        this.frenchSpeaker = frenchSpeaker;
    }

    @Override
    public String translate(String text) {
        String translated = DummyTranslationEngine.englishToFrench(text);
        frenchSpeaker.parlerFrancais(translated);
        return translated;
    }
}
