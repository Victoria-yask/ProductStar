package Block4.practicalWork1.TripScheduler.pattern;
import Block4.practicalWork1.TripScheduler.model.trip.BusinessTrip;
import Block4.practicalWork1.TripScheduler.model.trip.EducationalTrip;
import Block4.practicalWork1.TripScheduler.model.trip.TouristTrip;
import Block4.practicalWork1.TripScheduler.model.Trip;

public class TripFactory {

    public Trip createTrip(String type){
        switch (type) {
            case "business": return new BusinessTrip();
            case "tourist": return new TouristTrip();
            case "educational": return new EducationalTrip();
            default: throw new IllegalArgumentException("Тип поездки не определен");
        }
    }

}
