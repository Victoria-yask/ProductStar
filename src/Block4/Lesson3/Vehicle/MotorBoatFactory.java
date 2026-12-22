package Block4.Lesson3.Vehicle;

public class MotorBoatFactory implements VehicleFactory {

    @Override public Vehicle create() {
        final Vehicle boat = new Boat(false, true);
        return boat;
    }
}
