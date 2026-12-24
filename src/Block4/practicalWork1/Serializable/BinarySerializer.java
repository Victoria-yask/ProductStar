package Block4.practicalWork1.Serializable;

import Block4.practicalWork1.TripScheduler.model.BasicTrip;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BinarySerializer {
    /**
     * Сохраняет коллекцию поездок в бинарный файл (.ser)
     * @param trips Список объектов BasicTrip
     * @param filePath Путь к файлу
     */
    public static void saveToBinary(List<BasicTrip> trips, String filePath) {
        File file = new File(filePath);

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
            oos.writeObject(new ArrayList<>(trips));
            System.out.println("Бинарный файл сохранён: " + file.getAbsolutePath());
        } catch (IOException e) {
            System.err.println("Ошибка бинарной сериализации: " + e.getMessage());
        }
    }

    /**
     * Загружает коллекцию поездок из бинарного файла (.ser)
     * @param filePath Путь к файлу
     * @return список поездок или пустой список при ошибке
     */
    public static List<BasicTrip> loadFromBinary(String filePath) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))) {
            return (List<BasicTrip>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Ошибка бинарной десериализации: " + e.getMessage());
            return Collections.emptyList();
        }
    }


}


