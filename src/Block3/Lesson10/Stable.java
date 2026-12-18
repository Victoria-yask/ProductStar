package Block3.Lesson10;

import java.util.ArrayList;
import java.util.List;

public class Stable<T> {

    private final List<T> animals = new ArrayList<>();

    // Добавляет одно животное и возвращает его же
    public T addAnimal(T animal) {
        animals.add(animal);
        return animal;
    }

    //Возвращает неизменяемый список, чтобы нельзя было удалить через него
    public List<T> getAllAnimals () {
        return animals;
    }

    // Принимает любой список наследников типа T (Producer Extends)
    public void addAllAnimals(List<? extends T> newAnimals) {
        animals.addAll(newAnimals);
    }

    public int size(){
        return animals.size();
    }




}
