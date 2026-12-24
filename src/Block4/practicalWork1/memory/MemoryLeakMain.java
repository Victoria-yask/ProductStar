package Block4.practicalWork1.memory;

import Block4.practicalWork1.TripScheduler.model.BasicTrip;
import Block4.practicalWork1.TripScheduler.model.Trip;
import Block4.practicalWork1.TripScheduler.pattern.TripFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
public class MemoryLeakMain {

    public static void main(String[] args) throws InterruptedException {
        //утечка памяти
        System.out.println("--- memoryLeak ---");
        memoryLeak();
    }

    // список объектов
    private static final List<Trip> leakyTripList = new ArrayList<>();

    // массивы для генерации случайных данных
    private static final String[] CITIES = {"Москва", "Лос-Анджелес", "Париж", "Токио", "Дубай"};
    private static final String[] NAMES = {"Иван", "Мария", "Петр", "Анна", "Алексей", "Елена"};

    //метод для получения случайного города
    private static String getRandomCity(Random random) {
        return CITIES[random.nextInt(CITIES.length)];
    }

    //метод для получения случайного имени
    private static String getRandomName(Random random) {
        return NAMES[random.nextInt(NAMES.length)];
    }

    //память
    private static double usedMemoryMb() {
        Runtime runtime = Runtime.getRuntime();
        return (runtime.totalMemory() - runtime.freeMemory()) / (1024.0 * 1024.0);
    }

    private static void printMemory(String label) {
        System.out.printf("%s: %.2f MB%n", label, usedMemoryMb());
    }

    //метод утечки памяти
    public static void memoryLeak() throws InterruptedException {
        TripFactory factory = new TripFactory();
        Random random = new Random();
        String[] types = {"business", "tourist", "educational"};

        // память до начала работы
        System.gc();
        Thread.sleep(100);
        printMemory("Память до создания объектов");

        try {
            for (int i = 0; i < 1_000_000; i++) {
                Trip baseTrip = factory.createTrip(types[random.nextInt(types.length)]);

                leakyTripList.add(baseTrip);

                BasicTrip trip = new BasicTrip.Builder()
                        .destination(getRandomCity(random))
                        .duration(random.nextInt(30) + 1)
                        .participant(getRandomName(random))
                        .build();

                leakyTripList.add(trip);
            }
            printMemory("Память после создания объектов");
        } catch (OutOfMemoryError e) {
            System.err.println("OutOfMemoryError");
        }

        // попытка устранить утечку
        leakyTripList.clear();
        System.gc();
        Thread.sleep(100);
        printMemory("Память после GC и очистки ");

    }

}
