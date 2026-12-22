package Block4.Lesson3.Adapter;

public class EnglishTranslator {
    private String text;
    private String sourceLang;//язык исходного текста
    private String targetLang;// язык, на который необходимо перевести

    public String translate(String text, String sourceLang, String targetLang){
        return "[" + targetLang + "] Перевод: " + text;
    };

}
