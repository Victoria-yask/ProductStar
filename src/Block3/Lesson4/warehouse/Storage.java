package Block3.Lesson4.warehouse;

import Block3.Lesson4.warehouse.exceptions.ItemNotFoundException;

import java.util.List;
import java.util.Map;
import java.util.function.Predicate;

public interface Storage {

    //Добавление товара на склад
    void putItem(Wheel wheel);

    //Поиск товара по идентификатору
    Wheel getItem(String id) throws ItemNotFoundException;

    //существует ли товар на складе
    boolean containsItem(String id);

    //удалить товар
    Wheel removeItem(String id) throws ItemNotFoundException;

    //добавить список товаров на склад
    void putAllItems(List<Wheel> items);

    //поиск всех товаров
    Map<String, Wheel> getALLItems();

    //список с выбором
    List<Wheel> getAllItemsSorted(Predicate<Wheel> predicate);
}
