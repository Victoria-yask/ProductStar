package Block3.Lesson6;
import java.util.*;

// Класс расписания
public class Schedule {
    // Хранит сами события в отсортированном виде
    private final TreeSet<Event> scheduleSet = new TreeSet<>();
    // Для метода заметающей прямой: ключ - время, значение - баланс (+1 начало, -1 конец)
    private final TreeMap<Integer, Integer> scheduleMap = new TreeMap<>();

    // Добавление события и обновление счетчиков времени
    void addEvent(int start, int end, String name) {
        Event event = new Event();
        event.start = start;
        event.end = end;
        event.title = name;
        scheduleSet.add(event);

        // Балансировка: +1 на старте события, -1 на финише
        //хранит баланс: сколько событий стартует в каждую единицу времени
        //scheduleMap.getOrDefault(start, 0) — получает текущее значение счётчика
        // для ключа start, прибав +1 и записывает
        scheduleMap.put(start, scheduleMap.getOrDefault(start, 0) + 1);
        //уменьшает счётчик активных событий в момент времени, когда какое-то событие заканчивается.
        //scheduleMap.getOrDefault(end, 0) — получает текущее значение счётчика для ключа end.
        //если нет события - 0, если есть - -1, и записывает
        scheduleMap.put(end, scheduleMap.getOrDefault(end, 0) - 1);
    }

    // Проверка на пересечения методом заметающей прямой
    boolean hasOverlaps() {
        int cnt = 0;//счетчик
        for (Integer key : scheduleMap.keySet()) {
            cnt += scheduleMap.get(key);//если + 1 увел, -1 - уменьш
            if (cnt > 1) { // Если в один момент времени активно больше одного события
                return true;
            }
        }
        return false;
    }

    // Получение следующих 3 событий после указанного времени
    List<Event> getNext3(int time) {
        Event dummy = new Event();
        dummy.start = time; // Создаем фиктивное событие для поиска границы

        // Получаем подмножество элементов >= time
        // true - события, начинающиеся ровно в time, тоже войдут.
        NavigableSet<Event> tailSet = scheduleSet.tailSet(dummy, true);

        List<Event> result = new ArrayList<>(3);
        Iterator<Event> it = tailSet.iterator();
        while (it.hasNext() && result.size() < 3) {
            result.add(it.next());
        }
        return result;
    }

    public static void main(String[] args) {
        Schedule schedule = new Schedule();
        schedule.addEvent(9, 10, "Daily meeting");
        schedule.addEvent(11, 12, "1:1 with Ivan");
        schedule.addEvent(15, 16, "Sync - Big Bet project");
        schedule.addEvent(17, 20, "Java community meeting");
        schedule.addEvent(19, 21, "Private appointment");

        System.out.println("Есть ли пересечения? " + schedule.hasOverlaps()); // true (события пересекаются в 19-20)
        System.out.println("Следующие 3 события после 9:");
        schedule.getNext3(9).forEach(System.out::println);
    }
}

// Класс события, реализует Comparable для сортировки в TreeSet
class Event implements Comparable<Event> {
    int start;
    int end;
    String title;

    //правило сортировки
    @Override
    public int compareTo(Event o) {
        //сравнивает текущий объект (this) с другим объектом типа Event,
        // переданным как параметр o
        //Возвращаемое значение int определяет порядок:
        // отрицательное — текущий меньше, положительное — больше, ноль — равны.
        if (this.start == o.start) {//сравниваются времена начала двух событий
            //Если время начала одинаковое, сравниваем время окончания.
            // Метод Integer.compare(a, b) возвращает:
            //отрицательное число, если a < b;
            //ноль, если a == b;
            //положительное, если a > b.
            return Integer.compare(this.end, o.end);
        } else {//Если времена начала не равны
            //Сравниваем только времена начала событий и
            // возвращаем результат этого сравнения.
            return Integer.compare(this.start, o.start);
        }
    }

    @Override
    public String toString() {
        return "[" + start + " - " + end + "]: " + title;
    }
}