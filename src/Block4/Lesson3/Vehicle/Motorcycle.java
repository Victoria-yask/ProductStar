package Block4.Lesson3.Vehicle;

public class Motorcycle implements Vehicle {

    @Override
    public void start() {
        System.out.println("the motorcycle is started");
    }

    @Override public void stop() {
        System.out.println("the motorcycle is stopped");
    }
}
