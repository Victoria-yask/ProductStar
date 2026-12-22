package Block4.Lesson3.Vehicle;

public class CarFactory implements VehicleFactory {
    @Override
    public Vehicle create() {
        return new Car();
    }
}
