package Block4.practicalWork1.TripScheduler.pattern;
import Block4.practicalWork1.TripScheduler.model.Trip;

public class TripDecorator implements Trip {

    protected Trip trip;

    public TripDecorator(Trip trip) {
        this.trip = trip;
    }

    @Override
    public void planTrip() {
        trip.planTrip();
    }
}
