package Block4.Lesson3.Decorator;

public class BasicCake implements Cake{

    @Override
    public double getCost() {
        return 500.0;
    }

    @Override
    public String getDescription() {
        return "Торт";
    }
}
