package Block4.Lesson2;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;

public class CarJson {

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.setHp(250);
        Car miura = new Car("Miura", 1966, engine);

        File file = new File("file/Block4.Lesson2/car.json");

        ObjectMapper mapper = new ObjectMapper();

        try {
            // --- СЕРИАЛИЗАЦИЯ: Java объект -> JSON файл ---
            // Второй аргумент (Boolean.TRUE) включает "красивый вывод" (Pretty Print)
            mapper.writeValue(file, miura);
            System.out.println("Объект успешно записан в JSON!");
            // --- ДЕСЕРИАЛИЗАЦИЯ: JSON файл -> Java объект ---
            // Читаем файл и сразу преобразуем его в объект класса Car
             Car savedMiura = mapper.readValue(file, Car.class);
            // Проверяем результат System.out.println("Прочитано из файла:");
            System.out.println(savedMiura.getName()); System.out.println(savedMiura.getEngine().getHp());
        } catch (IOException e) {
            // Обязательно обрабатываем ошибку ввода-вывода
            System.err.println("Ошибка при работе с файлом: " + e.getMessage());
        }
    }
}



