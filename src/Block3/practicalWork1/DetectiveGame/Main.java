package Block3.practicalWork1.DetectiveGame;

import Block3.practicalWork1.RandomStoryGenerator.Person;

import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class Main {

    public static void main(String[] args) {

        //Запуск приложения
        startMenu();

    }

    public static void startMenu() {
        System.out.println("Добро пожаловать в Детективную игру!");
        // создаем генератор расследования
        Investigation generator = new Investigation();

        Scanner scanner = new Scanner(System.in);
        boolean isChoice = true;

        while (isChoice) {
            System.out.println("\nВыберите действие:");
            System.out.println("1 - Добавить улику");
            System.out.println("2 - Проверить наличие улики");
            System.out.println("3 - Удалить улику");
            System.out.println("4 - Сравнить с базой данных");
            System.out.println("5 - Показать все найденные улики");
            System.out.println("6 - Выход");

            int choice = scanner.nextInt();
            scanner.nextLine();

            //1 - Добавить улику
            if (choice == 1) {
                System.out.print("Введите название новой улики: ");

                //проверка - пустота, только русские буквы, дефис и пробелы
                String evidenceName = validateName(scanner.nextLine());
                if (evidenceName == null) continue;

                Evidence addedEvidence = generator.addEvidence(evidenceName);

                if (addedEvidence != null) {
                 System.out.println("Улика " + addedEvidence.getName() + " добавлена");
                } else {
                    System.out.println("Улика " + evidenceName + " уже есть!");
                }
            }

            //2- Проверить наличие улики
            else if (choice == 2) {
                System.out.print("Введите название улики для проверки: ");

                //проверка - пустота, только русские буквы, дефис и пробелы
                String evidenceName = validateName(scanner.nextLine());
                if (evidenceName == null) continue;

                if (generator.checkEvidence(evidenceName)) {
                    System.out.println("Улика " + evidenceName + " найдена"); }
                else {
                    System.out.println("Улика " + evidenceName + " не найдена!"); }
            }

            //3 - Удалить улику
            else if (choice == 3) {
                System.out.print("Введите название улики для удаления ");

                //проверка - пустота, только русские буквы, дефис и пробелы
                String evidenceName = validateName(scanner.nextLine());
                if (evidenceName == null) continue;

                if (generator.deleteEvidence(evidenceName)) {
                    System.out.println("Улика " + evidenceName + " удалена"); }
                else {
                    System.out.println("Улика " + evidenceName + " не найдена!"); }
            }

            //4 - Сравнить с базой данных
            else if (choice == 4) {
                System.out.println("Совпадения с базой данных: ");

                Set<String> matches = generator.compareWithDatabase();

                if (matches.isEmpty()) {
                    System.out.println("Совпадений нет");
                } else {
                    for (String name : matches)
                        System.out.println(name);
                    }
                }

            //5 - Показать все найденные улики
            else if (choice == 5) {
                System.out.println("Найденные улики: ");

                Set<String> evidences = generator.getEvidence();

                if (evidences.isEmpty()) {
                    System.out.println("Найденных улик нет");
                } else {
                    for (String name : evidences)
                        System.out.println(name);
                }
            }

            //6 - Выход
            else if (choice == 6) {
                System.out.println("Ждем вас снова в Детективной игре!");

                isChoice = false;

            } else {
                System.out.println("Ошибка! Выберите от 1 до 6");
            }

        }
    }

    //проверка - названия улики
    private static String validateName(String text) {
        // только русские буквы, пробелы и дефис
        final String regex = "^[а-яА-ЯёЁ\\s-]+$";

        if (text == null || text.isBlank()) {//null/пустая строка или пробелы, обрезка пробелов
            System.out.println("Ошибка: имя улики не может быть пустым!");
            return null;
        }
        if (!text.matches(regex)) {
            System.out.println("Ошибка: имя улики должно содержать только русские буквы!");
            return null;
        }
        return text.trim();
    }

}