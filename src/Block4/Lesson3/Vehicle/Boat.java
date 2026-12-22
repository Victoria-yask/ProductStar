package Block4.Lesson3.Vehicle;

public class Boat implements Vehicle{
    private boolean sailboat;
    private boolean hasMotor;

    public Boat(final boolean sailboat, final boolean hasMotor) {
        this.sailboat = sailboat;
        this.hasMotor = hasMotor;
    }

    @Override
    public void start() {
        System.out.println("the boat is started");
    }

    @Override public void stop() {
        System.out.println("the boat is stopped");
    }
}
