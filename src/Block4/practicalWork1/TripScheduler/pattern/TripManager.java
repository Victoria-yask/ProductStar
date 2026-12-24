package Block4.practicalWork1.TripScheduler.pattern;
import Block4.practicalWork1.TripScheduler.model.Trip;
import java.util.ArrayList;
import java.util.List;

public class TripManager implements TripSubject{

    //Singleton (Одиночка)
    //хранить единственный экземпляр класса
    private static TripManager instance;

    //запретить создавать объекты через new
    private TripManager() {
    }

    //метод создает объект один раз и сохраняет
    public static TripManager getInstance() {
        if (instance == null) {
            instance = new TripManager();
        }
        return instance;
    }

    //Observer (Наблюдатель)
    //список подписчиков
    private List<TripObserver> observers = new ArrayList<>();
    //состояние объекта
    private Trip currentTrip;

    public Trip getCurrentTrip() { return currentTrip; }

    @Override
    public void addObserver(TripObserver observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(TripObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (TripObserver observer : observers) {
            observer.update(currentTrip);
        }
    }

    public void setCurrentTrip(Trip trip) {
        this.currentTrip = trip;
        notifyObservers();
    }
}
