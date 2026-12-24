package Block4.practicalWork1.Serializable;

import Block4.practicalWork1.TripScheduler.model.BasicTrip;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Serializer {

    private static final ObjectMapper mapper = new ObjectMapper();

    // вывод JSON - структурным
    static {
        mapper.enable(SerializationFeature.INDENT_OUTPUT);
    }

/**
 * Сохраняет коллекцию поездок в файл формата JSON
 * @param trips Список объектов BasicTrip
 * @param filePath Путь к файлу
 */
public static void saveToJson(List<BasicTrip> trips, String filePath) {
    File file = new File(filePath);
    try {
        mapper.writeValue(file, trips);
        System.out.println("Объекты успешно записаны в JSON файл: " + file.getAbsolutePath());
    } catch (
            IOException e) {
        System.err.println("Ошибка при записи JSON файла: " + e.getMessage());
    }
}

/**
 * Загружает коллекцию поездок из JSON файла
 * @param filePath Путь к файлу
 * @return список поездок или пустой список при ошибке
 */
public static List<BasicTrip> loadFromJson(String filePath) {
    try {
        // читаем файл как массив объектов
        BasicTrip[] tripsArray = mapper.readValue(new File(filePath), BasicTrip[].class);
        // преобразуем массив в List
        return Arrays.asList(tripsArray);
    }
    catch (IOException e) {
        System.err.println("Ошибка при чтении JSON файла: " + e.getMessage());
        return Collections.emptyList();
    }
}

    /**
     * Преобразует список поездок в JSON-строку
     */
    public static String toJsonString(List<BasicTrip> trips) {
        try {
            return mapper.writeValueAsString(trips);
        } catch (IOException e) {
            throw new RuntimeException("Ошибка преобразования в JSON-строку", e);
        }
    }

    /**
     * Восстанавливает список поездок из JSON-строки
     */
    public static List<BasicTrip> fromJsonString(String json) {
        try {
            BasicTrip[] array = mapper.readValue(json, BasicTrip[].class);
            return new ArrayList<>(Arrays.asList(array));
        } catch (IOException e) {
            throw new RuntimeException("Ошибка чтения JSON-строки", e);
        }
    }

}


