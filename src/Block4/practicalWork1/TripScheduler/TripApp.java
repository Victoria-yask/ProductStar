package Block4.practicalWork1.TripScheduler;

import Block4.practicalWork1.TripScheduler.model.Trip;
import Block4.practicalWork1.TripScheduler.model.BasicTrip;
import Block4.practicalWork1.TripScheduler.model.Transfer;
import Block4.practicalWork1.TripScheduler.pattern.TripFactory;
import Block4.practicalWork1.TripScheduler.pattern.TripManager;

public class TripApp {

    public static void main(String[] args) {

        //создаем фабрику для типов поездок
        TripFactory factory = new TripFactory();

        //создаем базовую поездку через фабрику
        System.out.println("--- Factory ---");
        Trip businessTrip  = factory.createTrip("business");
        businessTrip.planTrip();

        // создаем поездку через паттерн Строитель (Builder)
        System.out.println("\n--- Builder ---");
        BasicTrip detailedTrip = new BasicTrip.Builder()
                    .participant("Иван")
                    .destination("Лос-Анджелес")
                    .duration(12)
                    .build();
        detailedTrip.planTrip();

        // добавляем трансфер
        System.out.println("\n--- Decorator ---");
        Trip tripWithTransfer = new Transfer(detailedTrip, true);
        tripWithTransfer.planTrip();

        // Singleton
        //создаем единственный экземпляр менеджера
        TripManager manager = TripManager.getInstance();
        //сохраняем поездку в менеджере
        manager.setCurrentTrip(tripWithTransfer);
    }

}

