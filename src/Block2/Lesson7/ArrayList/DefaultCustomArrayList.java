package Block2.Lesson7.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class DefaultCustomArrayList<E> implements CustomArrayList<E> {
    private Object[] data;
    private int size;//кол-во добавленных элементов

    public DefaultCustomArrayList() {
        data = new Object[2];
    }

    //добавить
    @Override
    public boolean add(E element) {
        if (size == data.length) {
            Object[] copy = new Object[data.length * 2];
            for (int i = 0; i < data.length; i++) {
                copy[i] = data[i];
            }
            data = copy;
        }
        data[size++] = element;
        return true;
    }

    //удалить
    @Override
    public boolean remove(E element) {
        for (int i = 0; i < size; i++) {
            if (data[i].equals(element)) {
            // Сдвигаем все элементы, стоящие справа от найденного, на одну позицию влево
            for (int j = i; j < size - 1; j++) {
                data[j] = data[j + 1];
            }
            // Очищаем дублирующуюся последнюю ячейку
            data[--size] = null;
            return true;
            }
        }
        return false;
    }


    //получить элемент по индексу
    public E get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        return (E) data[index];
    }

    //получить размер
    @Override
    public int size() {
        return size;
    }

    //проверить наличие элементов
    @Override
    public boolean isEmpty() {
        return size == 0;//кол-во эл сравнивает с 0, если равно то true
    }

    //очистить список
    @Override
    public void clear() {
        for (int i = 0; i < size; i++) {
            data[i] = null;
        }
        size = 0;
    }

    //проверить есть ли элемент
    @Override
    public boolean contains(E element) {
        for (int i = 0; i < size; i++) {
            if (data[i].equals(element)) {
                return true;
            }
        }
        return false;
    }

    //Iterator
    @Override
    public Iterator<E> iterator() {
        return new Itr();
    }

    // Приватный внутренний класс итератора
    private class Itr implements Iterator<E> {
        private int cursor = 0;// Хранит индекс следующего элемента, который нужно вернуть.
        @Override public boolean hasNext() { //Проверяет, не вышли ли мы за пределы количества элементов (size).
        return cursor < size;
        }
        @SuppressWarnings("unchecked")
        @Override
        public E next() { //Возвращает текущий элемент и сдвигает курсор вперед.
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            return (E) data[cursor++];
        }
    }

    @Override
    public String toString() {
        return Arrays.toString(data);
    }

}
