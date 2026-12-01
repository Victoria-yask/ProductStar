package Block3.practicalWork1.RandomStoryGenerator;

public class NameFormat {

    // форматирование - первая буква заглавная, остальные — нижний регистр
    public static String upperCaseFirstLetter(String text) {
        return Character.toUpperCase(text.charAt(0))
                + text.substring(1).toLowerCase();
    }

    // форматирование - все буквы нижний регистр + checkNullBlank
    public static String lowerCaseAllWord(String text) {
        return text.toLowerCase();
    }

}
