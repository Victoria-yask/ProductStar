package Block2.Lesson7.ArrayList;
import java.util.Iterator;

public interface CustomArrayList<E> extends Iterable<E> {

    //Добавляет элемент в конец списка
    boolean add(E element);

    //Удаляет первый встреченный элемент из списка.
    // Возвращает true, если элемент был успешно удален.
    boolean remove(E element);

    //Возвращает элемент по указанному индексу.
   E get(int index);

   //Возвращает количество элементов в списке.
   int size();

   //Возвращает true, если список пуст.
   boolean isEmpty();

   //Очищает список.
   void clear();

   //Проверяет, содержится ли элемент в списке.
   boolean contains(E element);

   Iterator<E> iterator();

}
