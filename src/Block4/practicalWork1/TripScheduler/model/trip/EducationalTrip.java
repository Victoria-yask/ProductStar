package Block4.practicalWork1.TripScheduler.model.trip;

import Block4.practicalWork1.TripScheduler.model.Trip;

public class EducationalTrip implements Trip {

    @Override
    public void planTrip() {
        System.out.println("Планирование образовательной поездки");
    }
}
