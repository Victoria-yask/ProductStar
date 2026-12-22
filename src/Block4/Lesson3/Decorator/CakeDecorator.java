package Block4.Lesson3.Decorator;

abstract class CakeDecorator implements Cake{

    protected Cake cake;

    public CakeDecorator(Cake cake) {
        this.cake = cake;
    }

    @Override
    public double getCost() {
        return cake.getCost();
    }

    @Override
    public String getDescription() {
        return cake.getDescription();
    }
}
