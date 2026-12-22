package Block4.Lesson3.Decorator;

public class FruitTopping extends CakeDecorator{
    public FruitTopping(Cake cake) {
        super(cake);
    }

    @Override
    public double getCost() {
        return super.getCost() + 200.0;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " с фруктами";
    }
}
