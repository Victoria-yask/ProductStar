package Block4.practicalWork1.memory;

import Block4.practicalWork1.TripScheduler.model.Trip;
import Block4.practicalWork1.TripScheduler.pattern.TripFactory;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class WeakReferenceMain {

    public static void main(String[] args) throws InterruptedException {
        System.out.println("\n--- weakReference ---");
        weakReference();
    }

    //память
    private static double usedMemoryMb() {
        Runtime runtime = Runtime.getRuntime();
        return (runtime.totalMemory() - runtime.freeMemory()) / (1024.0 * 1024.0);
    }

    private static void printMemory(String label) {
        System.out.printf("%s: %.2f MB%n", label, usedMemoryMb());
    }

    public static void weakReference() throws InterruptedException {
        List<WeakReference<Trip>> weakTripList = new ArrayList<>();
        Random random = new Random();

        TripFactory factory = new TripFactory();
        String[] types = {"business", "tourist", "educational"};

        // память до начала работы
        System.gc();
        Thread.sleep(100);
        printMemory("Память до создания объектов");

        //создание объектов и оборачивание в WeakReference
        for (int i = 0; i < 1_000_000; i++) {
            Trip trip = factory.createTrip(types[random.nextInt(types.length)]);
            weakTripList.add(new WeakReference<>(trip));
        }

        // память после создания объектов
        printMemory("Память после создания объектов");

        // память после очистки
        System.gc();
        Thread.sleep(100);
        printMemory("Память после GC");

        weakTripList.clear();
        System.gc();
        Thread.sleep(100);
        printMemory("Память после очистки weakTripList");
    }

}
