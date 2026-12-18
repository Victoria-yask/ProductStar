package Block3.Lesson10;

import java.util.Arrays;
import java.util.List;

public class Main {

    /**  Статический метод перегонки лошадей.
     * Используем PECS:
     *  - stable (источник): просто отдает данные -> используем getAllAnimals()
     *  - destination (приемник): принимает данные -> должен быть <? super T>
     */
    public static <T> void moveHorses(Stable<T> source, Stable<? super T> destination) {
        List<T> horsesToMove = source.getAllAnimals();
        destination.addAllAnimals(horsesToMove);
    }

        public static void main(String[] args) {

        System.out.println("--- Создание конюшен ---");
        Stable<Horse> mustangStable = new Stable<>();
        Stable<Horse> percheronStable = new Stable<>();
        Stable<Animal> bigFarmStable = new Stable<>();

        System.out.println("\n--- Добавление по отдельности ---");
        mustangStable.addAnimal(new Mustang());
        percheronStable.addAnimal(new Percheron());

        System.out.println("\n--- Добавление списком конкретных пород ---");
        List<Mustang> packOfMustangs = Arrays.asList(new Mustang(), new Mustang());
        mustangStable.addAllAnimals(packOfMustangs);

        System.out.println("\n--- Перемещение всех лошадей в общую конюшню (PECS) ---");
        moveHorses(mustangStable, bigFarmStable);
        moveHorses(percheronStable, bigFarmStable);

        System.out.println("В общей конюшне теперь животных: " + bigFarmStable.size());
        for (Animal a : bigFarmStable.getAllAnimals()) {
            System.out.println("- " + a.getName());
        }




    }
}

