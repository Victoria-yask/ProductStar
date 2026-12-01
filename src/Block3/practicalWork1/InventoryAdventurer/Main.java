package Block3.practicalWork1.InventoryAdventurer;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Inventory generator = new Inventory();
        //запуск приложения
        startMenu(generator);
    }

    //метод запуска пункта меню
    public static void startMenu(Inventory generator) {
        System.out.println("Добро пожаловать в Инвентарь приключенца!");

        Scanner scanner = new Scanner(System.in);
        boolean isChoice = true;

        while (isChoice) {
            System.out.println("\nВыберите действие:");
            System.out.println("1 - Добавить новый предмет");
            System.out.println("2 - Изменить количество предметов");
            System.out.println("3 - Удалить предмет");
            System.out.println("4 - Найти предмет по названию");
            System.out.println("5 - Показать весь инвентарь");
            System.out.println("6 - Выход");

            int choice = scanner.nextInt();
            scanner.nextLine();

            //1 - Добавить новый предмет
            if (choice == 1) {

                System.out.print("Введите название предмета: ");

                //проверка имени предмета
                String name = validateName(scanner.nextLine());
                if (name == null) continue;

                //проверка на существующий предмет и изменение количества
                if (generator.duplicateKey(name)) {
                    System.out.println("Инвентарь " + generator.getDisplayName(name) + " уже есть ");
                    System.out.println("Изменить количество? (да/нет)");
                    String action = scanner.nextLine().trim().toLowerCase();

                    if (action.equals("да")) {
                        System.out.print("На сколько изменить количество " +
                                "(положительное число - увеличивает/отрицательное - уменьшает): ");
                       //проверка количества
                        Integer delta = validateCount(scanner.nextLine(), true, false);

                        if (delta == null) continue;
                        generator.adjustCount(name, delta);
                        Integer remaining = generator.findName(name);
                        if (remaining == null) {
                            System.out.println("Предмет " + generator.getDisplayName(name) + " удалён (количество стало 0).");
                        } else {
                            System.out.println("Количество изменено. Теперь: " + remaining);
                        }

                    } else if (action.equals("нет")) {
                    } else {
                            System.out.println("Введите да или нет");
                    }
                    } else {

                System.out.print("Введите количество: ");

                //проверка количества
                Integer count = validateCount(scanner.nextLine(), false, false);
                if (count == null) continue;

                generator.addInventory(name, count);
                System.out.println("Предмет: " + generator.getDisplayName(name) + " успешно добавлен");
                }
            }

            //2 - Изменить количество предметов
            else if (choice == 2) {

                System.out.print("Введите название предмета: ");

                //проверка названия предмета
                String name = validateName(scanner.nextLine());
                if (name == null) continue;

                    System.out.print("Введите новое количество: ");

                    //проверка количества
                    Integer newCount = validateCount(scanner.nextLine(), false, true);
                    if (newCount == null) continue;


                if (generator.changeCountInventory(name, newCount)) {
                    if (newCount == 0) {
                        System.out.println("Количество предмета " + generator.getDisplayName(name)
                                + " стало 0 — предмет удалён из инвентаря.");
                    } else {
                        System.out.println("Количество предмета " + generator.getDisplayName(name)
                                + " изменено на " + newCount);
                    }
                } else {
                    System.out.println("Предмет " + generator.getDisplayName(name) + " не найден");
                }
            }


            //3 - Удалить предмет
            else if (choice == 3) {

                System.out.print("Введите название предмета для удаления: ");

                //проверка названия предмета
                String name = validateName(scanner.nextLine());
                if (name == null) continue;

                if (generator.deleteInventory(name)) {
                    System.out.println("Предмет " + generator.getDisplayName(name) + " успешно удален");
                } else {
                    System.out.println("Предмет " + generator.getDisplayName(name) + " не найден");
                }
            }

            //4 - Найти предмет по названию
            else if (choice == 4) {

                System.out.print("Введите название предмета для поиска: ");

                //проверка названия предмета
                String name = validateName(scanner.nextLine());
                if (name == null) continue;

                Integer count = generator.findName(name);
                if (count != null) {
                    System.out.println("Количество \"" + generator.getDisplayName(name) + "\": " + count);
                } else {
                    System.out.println("Предмет \"" + generator.getDisplayName(name) + "\" не найден"); }
            }

            // 5 - Показать весь инвентарь
            else if (choice == 5) {
                generator.showAll();
            }


            //6 - Выход
            else if (choice == 6) {
                System.out.println("Ждем вас снова в игре Инвентарь приключенца!");

                isChoice = false;

            } else {
                System.out.println("Ошибка! Выберите от 1 до 6");
            }
        }
    }

//проверка имени предмета
private static String validateName(String text) {
    if (text == null || text.isBlank()) {//null/пустая строка или пробелы, обрезка пробелов
        System.out.println("Ошибка: название не может быть пустым!");
        return null;
    }
    if (!text.matches("^[а-яА-ЯёЁ\\s]+$")) {
        System.out.println("Ошибка: название должно содержать только русские буквы!");
        return null;
    }
    return text.trim();
}

//проверка количества
// allowNegative - разрешены ли отрицательные числа
// allowZero - разрешен ли ноль
private static Integer validateCount(String text, boolean allowNegative, boolean allowZero) {
    if (text == null || text.isBlank()) {//null/пустая строка или пробелы, обрезка пробелов
        System.out.println("Ошибка: количество не может быть пустым!");
        return null;
    }

    int value;
    try {
        value = Integer.parseInt(text.trim());
    } catch (NumberFormatException e) {
        System.out.println("Ошибка: количество должно быть целым числом!");
        return null;
    }

    if (value < 0 && !allowNegative) {
        System.out.println("Ошибка: количество не может быть отрицательным!");
        return null;
    }
    if (value == 0 && !allowZero) {
        System.out.println("Ошибка: количество не может быть ноль!");
        return null;
    }
    return value;
}


}



