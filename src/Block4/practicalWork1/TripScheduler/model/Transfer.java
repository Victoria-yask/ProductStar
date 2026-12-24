package Block4.practicalWork1.TripScheduler.model;
import Block4.practicalWork1.TripScheduler.pattern.TripDecorator;

public class Transfer extends TripDecorator {

    private boolean isIncluded;

    public Transfer(Trip trip, boolean isIncluded) {
        super(trip);
        this.isIncluded = isIncluded;
    }

    @Override
    public void planTrip() {
        super.planTrip();
        if (isIncluded) {
            System.out.println("Дополнительно: Трансфер включен.");
        } else { System.out.println("Дополнительно: Трансфер не включен.");
        }
    }

}

