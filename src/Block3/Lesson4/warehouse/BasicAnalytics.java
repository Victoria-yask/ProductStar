package Block3.Lesson4.warehouse;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class BasicAnalytics implements Analytics {

    private final Storage storage;

    public BasicAnalytics(Storage storage) {
        this.storage = storage;
    }

    //Собирает все уникальные категории товаров в HashSet
    @Override
    public Set<String> getCategories() {
        //return storage.getALLItems().values().stream().map(Wheel::category).collect(Collectors.toSet());

        Set<String> categories = new HashSet<>();
        for (Wheel wheel : storage.getALLItems().values()){
            categories.add(wheel.category());
        }
        return categories;
    }

    //строит карту: для каждой пары (категория, место) суммирует количество всех товаров этой пары.
    @Override
    public Map<CategoryAndPlace, Integer> getAggregationByCategoryAndPlace() {
        Map<CategoryAndPlace, Integer> aggregations = new HashMap<>();
        Map<String, Wheel> storedItems = storage.getALLItems();
        for (Wheel wheel : storedItems.values()) {
            CategoryAndPlace categoryAndPlace = new CategoryAndPlace(wheel.category(), wheel.place());
            Integer aggregation = aggregations.getOrDefault(categoryAndPlace, 0);
            aggregation += wheel.quantity();
            aggregations.put(categoryAndPlace, aggregation);
        }
        return aggregations;
    }

    //Снова обходит все товары и суммирует только те, что совпадают по категории и месту.
    //По результату совпадает с методом выше, но каждый вызов заново пересчитывает сумму.
    @Override
    public Integer getAggregationByCategoryAndPlace(CategoryAndPlace categoryAndPlace) {
        Integer quantity = 0;
        Map<String, Wheel> storedItems = storage.getALLItems();
        for (Wheel wheel : storedItems.values()) {
            if (wheel.category().equals(categoryAndPlace.category()) && wheel.place().equals(categoryAndPlace.place())) {
                quantity +=wheel.quantity();
            }
        }
        return quantity;
    }

    //Суммирует поле quantity у всех товаров.
    @Override
    public Integer getTotalCount() {
        return storage.getALLItems().values().stream().map(Wheel::quantity).mapToInt(Integer::intValue).sum();
    }
}
