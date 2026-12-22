package Block4.Lesson3.Decorator;

public class Main {

    public static void main(String[] args) {
        Cake cake = new ChocolateTopping(new BasicCake());
        System.out.println("Описание: " + cake.getDescription());
        System.out.println("Цена: " + cake.getCost());

        Cake cake1 = new FruitTopping(new BasicCake());
        System.out.println("Описание: " + cake1.getDescription());
        System.out.println("Цена: " + cake1.getCost());

        Cake cake2 = new FruitTopping(new ChocolateTopping(new BasicCake()));
        System.out.println("Описание: " + cake2.getDescription());
        System.out.println("Цена: " + cake2.getCost());
    }
}
