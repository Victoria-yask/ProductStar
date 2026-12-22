package Block4.Lesson3.Adapter;

public class Main {

    public static void main(String[] args) {
        JapaneseSpeaker translator = new TranslatorAdapter(new EnglishTranslator());
        translator.speakJapanese("こんにちは、世界！");

    }

}
