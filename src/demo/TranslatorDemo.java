package demo;

import adapter.FrenchAdapter;
import adapter.SpanishAdapter;
import adapter.Translator;
import speakers.EnglishSpeaker;
import speakers.FrenchSpeaker;
import speakers.SpanishSpeaker;

import java.util.Scanner;

public class TranslatorDemo {
    public static void runDemo() {
        Scanner scanner = new Scanner(System.in);
        EnglishSpeaker englishSpeaker = new EnglishSpeaker();

        Translator frenchTranslator = new FrenchAdapter(new FrenchSpeaker());
        Translator spanishTranslator = new SpanishAdapter(new SpanishSpeaker());

        System.out.println("Enter a word to translate (hello/goodbye):");
        String input = scanner.nextLine();

        System.out.println("\n--- English ---");
        englishSpeaker.speakEnglish(input);

        System.out.println("\n--- French ---");
        frenchTranslator.translate(input);

        System.out.println("\n--- Spanish ---");
        spanishTranslator.translate(input);

        scanner.close();
    }
}
