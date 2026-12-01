package Block3.practicalWork1.InventoryAdventurer;

import java.util.LinkedHashMap;
import java.util.Map;

public class Inventory {

    //список инвентаря
    private Map<String, Integer> inventories = new LinkedHashMap<>();

    //добавить инвентарь
    public boolean addInventory(String name, int countInventory) {
        String key = name.trim().toLowerCase();
        inventories.put(key, countInventory);
        return true;
    }

    //проверить на дубль
    public boolean duplicateKey(String name) {
        return inventories.containsKey(name.trim().toLowerCase());
    }

    // увеличить/уменьшить количество
    // положительное число - увеличить
    //отрицательное число - уменьшить
    public void adjustCount(String name, int delta) {
        String key = name.trim().toLowerCase();
        if (inventories.containsKey(key)) {
            int newCount = inventories.get(key) + delta;
            if (newCount <= 0) {
                inventories.remove(key);
            } else {
                inventories.put(key, newCount);
            }
        }
    }

    // получить текущее количество
    public int getCount(String name) {
        return inventories.getOrDefault(name.trim().toLowerCase(), 0);
    }

    //изменить количества инвентаря
    public boolean changeCountInventory(String name, int newCount) {
        String key = name.trim().toLowerCase();
        if (!inventories.containsKey(key)) {
            return false;
        }
        if (newCount <= 0) {
            inventories.remove(key);
        } else {
            inventories.put(key, newCount);
            }
        return true;
    }

    //удалить инвентарь
    public boolean deleteInventory(String name) {
        String key = name.trim().toLowerCase();
        if (inventories.containsKey(key)) {
            inventories.remove(key);
            return true;
        } else {
            return false;
        }
    }

    //Найти инвентарь по названию
    public Integer findName(String name) {
        return inventories.get(name.trim().toLowerCase());
    }

    //Показать весь инвентарь
    public void showAll() {
        if (inventories.isEmpty()) {
            System.out.println("Инвентарь пуст.");
            return;
        }
        System.out.println("Текущий инвентарь:");
        for (Map.Entry<String, Integer> entry : inventories.entrySet()) {
            String displayName = getDisplayName(entry.getKey());
            System.out.printf("%s — %d%n", displayName, entry.getValue());
        }
    }

    // Вывод пользователю
    // форматирование - первая буква заглавная, остальные — нижний регистр
    public String getDisplayName(String name) {
        if (name.isEmpty()) return "";
         return Character.toUpperCase(name.charAt(0)) + name.substring(1); }
}