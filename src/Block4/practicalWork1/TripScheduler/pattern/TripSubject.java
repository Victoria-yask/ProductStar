package Block4.practicalWork1.TripScheduler.pattern;

public interface TripSubject {
    void addObserver(TripObserver observer);
    void removeObserver(TripObserver observer);
    void notifyObservers();
}
