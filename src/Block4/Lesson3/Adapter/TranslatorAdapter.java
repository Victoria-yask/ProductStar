package Block4.Lesson3.Adapter;

public class TranslatorAdapter implements JapaneseSpeaker {
    private final EnglishTranslator englishTranslator;

    public TranslatorAdapter(EnglishTranslator englishTranslator) {
        this.englishTranslator = englishTranslator;
    }

    @Override
    public void speakJapanese(String text) {
        if(text.isEmpty() || text == null){
            System.out.println("Вы ввели пустой текст");
        }
        String translatedText = englishTranslator.translate(text, "ja", "en");
        System.out.println(translatedText);
    }
}