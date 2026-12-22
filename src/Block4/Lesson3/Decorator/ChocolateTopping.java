package Block4.Lesson3.Decorator;

public class ChocolateTopping extends CakeDecorator {

    public ChocolateTopping(Cake cake) {
        super(cake);
    }

    @Override
    public double getCost() {
        return super.getCost() + 100.0;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " с шоколадной глазурью";
    }
}
