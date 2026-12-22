package Block4.Lesson3.Vehicle;

public class SailboatFactory implements VehicleFactory {

    @Override public Vehicle create() {
        final Vehicle boat = new Boat(true, true);
        return boat;
    }
}
