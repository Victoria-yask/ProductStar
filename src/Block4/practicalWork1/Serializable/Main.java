package Block4.practicalWork1.Serializable;
import Block4.practicalWork1.TripScheduler.model.BasicTrip;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Подготовка данных через Builder
        BasicTrip trip1 = new BasicTrip.Builder()
                .destination("Париж")
                .duration(7)
                .participant("Иван")
                .build();

        BasicTrip trip2 = new BasicTrip.Builder()
                .destination("Токио")
                .duration(10)
                .participant("Мария")
                .build();

        List<BasicTrip> trips = new ArrayList<>();
        trips.add(trip1);
        trips.add(trip2);

        // Путь к файлу
        String jsonFile = "file/Block4.practicalWork1/trips.json";
        String binaryFile = "file/Block4.practicalWork1/trips.ser";

        // Сохранение в бинарный формат
        System.out.println("\n--- Бинарная запись ---");
        BinarySerializer.saveToBinary(trips, binaryFile);

        //чтение из бинарного формата
        System.out.println("\n--- Бинарное чтение ---");
        List<BasicTrip> fromBinary = BinarySerializer.loadFromBinary(binaryFile);
        fromBinary.forEach(System.out::println);

        // Сохранение в JSON
        System.out.println("\n--- JSON запись в файл  ---");
        Serializer.saveToJson(trips, jsonFile);

        // Чтение из JSON
        System.out.println("\n--- JSON чтение из файла ---");
        List<BasicTrip> loadedTrips = Serializer.loadFromJson(jsonFile);
        loadedTrips.forEach(System.out::println);

        // JSON-строка
        System.out.println("\n--- JSON строка ---");
        String json = Serializer.toJsonString(trips);
        System.out.println(json);

        System.out.println("\n--- Чтение из JSON-строки ---");
        List<BasicTrip> fromJsonString = Serializer.fromJsonString(json);
        fromJsonString.forEach(System.out::println);

    }
}

