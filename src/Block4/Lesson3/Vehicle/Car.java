package Block4.Lesson3.Vehicle;

public class Car implements Vehicle{
    @Override
    public void start() {
        System.out.println("the car is started");
    }
    @Override
    public void stop() {
        System.out.println("the car is stopped");
    }
}
