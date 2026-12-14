package Block3.Lesson8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class HomeWork {
    public static void main(String[] args) {
        List<String> colors = Arrays.asList("Red", "Green", "Blue", "Red", "Brown");
        System.out.println(colors);

        List<String> uniqueWords = removeDuplicates(colors);
        System.out.println("Список без дубликатов: " + uniqueWords);

        List<Integer> numbers = Arrays.asList(1, 2, 3, 2, 4, 1, 5, 3, 6);
        System.out.println(numbers);
        List<Integer> uniqueNumbers = removeDuplicates(numbers);
        System.out.println("Список без дубликатов: " + uniqueNumbers);

    }
    //удаление дубликатов
    //<T> - любой тип
    //List<T> гарантирует безопасность типов:
    // метод вернёт список ровно того же типа элементов, который ему передали на вход.
    public static <T> List<T> removeDuplicates(List<T> list) {

        return list.stream()
                .distinct()
                .collect(Collectors.toList());
    }

}
