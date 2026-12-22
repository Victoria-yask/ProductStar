package Block4.Lesson3.Vehicle;

public class MotorcycleFactory implements VehicleFactory {
    @Override
    public Vehicle create() {
        return new Motorcycle();
    }
}
