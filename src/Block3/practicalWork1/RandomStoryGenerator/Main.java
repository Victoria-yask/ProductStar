package Block3.practicalWork1.RandomStoryGenerator;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // создаем генератор историй
        Story generator = new Story();

        //добавляем стартовые данные
        //добавляем персонаж
        generator.addPerson("Том");
        generator.addPerson("Джерри");
        generator.addPerson("Спайк");
        //добавляем действие
        generator.addAction("спит");
        generator.addAction("прыгает");
        generator.addAction("кушает");
        //добавляем место
        generator.addPlace("на кухне");
        generator.addPlace("на столе");
        generator.addPlace("в огороде");


        //Запуск приложения
        startMenu(generator);

    }

    //метод запуска пункта меню
    public static void startMenu(Story generator) {
        System.out.println("Добро пожаловать в Генератор случайных историй!");

        System.out.println("У нас есть персонажи (" + generator.getPersons().size() + " шт.), " +
                "действия (" + generator.getActions().size() + " шт.), " +
                "места (" + generator.getPlaces().size() + " шт.).");

        Scanner scanner = new Scanner(System.in);
        boolean isChoice = true;

        while (isChoice) {
            System.out.println("\nВыберите пункт:");
            System.out.println("1 - Добавить персонажа");
            System.out.println("2 - Добавить действие");
            System.out.println("3 - Добавить место");
            System.out.println("4 - Сгенерировать историю");
            System.out.println("5 - Посмотреть все истории");
            System.out.println("6 - Выход");

            int choice = scanner.nextInt();
            scanner.nextLine();

            //1 - Добавить персонажа
            if (choice == 1) {
                System.out.print("Введите имя персонажа: ");

                //проверка - имени персонажа
                String personName = validatePerson(scanner.nextLine());
                if (personName == null) continue;

                Person addedPerson = generator.addPerson(personName);

                if (addedPerson != null) {
                    System.out.println("Добавлен персонаж: " + addedPerson.getName());
                } else {
                    System.out.println("Персонаж " + personName + " уже есть!");
                }

            }

            //2 - Добавить действие
            else if (choice == 2) {
                System.out.print("Введите действие для персонажа: ");

                //валидация - пустота, только русские буквы
                String actionName = validateWord(scanner.nextLine());
                if (actionName == null) continue;

                Action addedAction = generator.addAction(actionName);

                if (addedAction != null) {
                    System.out.println("Добавлено действие: " + addedAction.getName());
                } else {
                    System.out.println("Действие " + actionName + " уже есть!");
                }

            }

            //3 - Добавить место
            else if (choice == 3) {
                System.out.print("Введите место: ");

                //валидация - путота, только русские буквы
                String placeName = validateWord(scanner.nextLine());
                if (placeName == null) continue;

                Place addedPlace = generator.addPlace(placeName);

                if (addedPlace != null) {
                    System.out.println("Добавлено место: " + addedPlace.getName());
                } else {
                    System.out.println("Место " + placeName + " уже есть!");
                }

            }

            //4 - Сгенерировать историю
            else if (choice == 4) {
                System.out.println("Сгенерированная история: " + generator.generateStory());
            }

            //5 - Посмотреть все истории
            else if (choice == 5) {
                List<String> allStories = generator.getStories();
                System.out.println("Истории: ");
                for (int i = 0; i < allStories.size(); i++) {
                    System.out.println((i + 1) + ") " + allStories.get(i));
                }
            }

            //6 - Выход
            else if (choice == 6) {
                System.out.println("Ждем вас снова в Генераторе случайных историй!");

                isChoice = false;

            } else {
                System.out.println("Ошибка! Выберите от 1 до 6");
            }

        }
    }

    // проверка названия - пустоты, русские буквы
    //boolean isPerson - выбор рег выражения
    private static boolean isValid(String value, boolean isPerson) {

        final String REGEX_PERSON = "^[а-яА-ЯёЁ\\s-]+$";//только русские буквы и дефис
        final String REGEX_WORD   = "^[а-яА-Я\\s]+$";//только русские буквы

        String regex = isPerson ? REGEX_PERSON : REGEX_WORD;

        if (value.isBlank()) {
            System.out.println("Ошибка: название не может быть пустым!");
            return false;
        }

        if (!value.matches(regex)) {
            System.out.println("Ошибка: название должно содержать только русские буквы!");
            return false;
        }

        return true;
    }

    //проверка - имени персонажа
    private static String validatePerson(String text) {
        if (text == null || text.isBlank()) { //null/пустая строка или пробелы, обрезка пробелов
            System.out.println("Ошибка: название не может быть пустым!"); return null; }
        if (!text.matches("^[а-яА-ЯёЁ\\s-]+$")) { //только русские буквы и дефис
            System.out.println("Ошибка: название должно содержать только русские буквы!"); return null; }
        return text.trim();
    }

    //проверка - имени действия и места
    private static String validateWord(String text) {
        if (text == null || text.isBlank()) { //null/пустая строка или пробелы, обрезка пробелов
            System.out.println("Ошибка: название не может быть пустым!"); return null; }
        if (!text.matches("^[а-яА-Я\\s]+$")) { //только русские буквы
            System.out.println("Ошибка: название должно содержать только русские буквы!"); return null; }
        return text.trim();
    }

}

