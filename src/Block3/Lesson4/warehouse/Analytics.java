package Block3.Lesson4.warehouse;
import java.util.Map;
import java.util.Set;

public interface Analytics {

    //возвращает уникальные названия всех категорий
    Set<String> getCategories();

    //Возвращает отчёт: для каждой пары (категория, место хранения) — количество товаров
    //Ключ — CategoryAndPlace, значение — общее количество по этой паре.
    Map<CategoryAndPlace, Integer> getAggregationByCategoryAndPlace();

    //кэширование
    //получения количества по конкретной паре категория+место
    Integer getAggregationByCategoryAndPlace(CategoryAndPlace categoryAndPlace);


    //возвращает общее количество всех товаров на складе
    Integer getTotalCount();

}
