package Block3.practicalWork2.bookWorkspace;
import Block3.practicalWork2.bookWorkspace.exception.*;

public class Main {

    public static void main(String[] args) {
        CoworkingSystem system = new CoworkingSystem();

        System.out.println("\n=== Добавление рабочих мест в систему===");

        //Создаем рабочие места
        Workspace workspace1 = new Workspace(101, TypeWorkSpace.Кабинет);
        Workspace workspace2 = new Workspace(203, TypeWorkSpace.Переговорная_Комната);
        Workspace workspace3 = new Workspace(205, TypeWorkSpace.VIP);

        //добавляем рабочее место 101
        try {
            system.addWorkspace(workspace1);
            System.out.println("Добавлено рабочее место: " + workspace1);
        } catch (WorkspaceAlreadyExistsException e) {
            System.out.println(e.getMessage());
        }

        //добавляем рабочее место 203
        try {
            system.addWorkspace(workspace2);
            System.out.println("Добавлено рабочее место: " + workspace2);
        } catch (WorkspaceAlreadyExistsException e) {
            System.out.println(e.getMessage());
        }

        //добавляем рабочее место 205
        try {
            system.addWorkspace(workspace3);
            System.out.println("Добавлено рабочее место: " + workspace3);
        } catch (WorkspaceAlreadyExistsException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\n=== Ошибка при добавлении рабочего места 205 2-й раз===");
        //добавляем рабочее место 205 еще раз - ошибка
        try {
            system.addWorkspace(workspace3);
        } catch (WorkspaceAlreadyExistsException e) {
            System.out.println(e.getMessage());
        }

        //выводим список доступных рабочих мест
        System.out.println("\n=== Список доступных рабочих мест ===");
        for (Workspace workspace : system.getAvailableWorkspaces()) {
            System.out.println(workspace);
        }

        System.out.println("\n=== Регистрация пользователей в системе===");

        //создаем пользователя 1
        User user1 = new User("Юля", "Маркова");

        //регистрируем пользователя 1 в системе
        try {
            system.registerUser(user1);
            System.out.println("Зарегистрирован новый пользователь: " + user1);
        } catch (UserAlreadyRegisteredException e) {
            System.out.println(e.getMessage());
        }

        //создаем пользователя 2
        User user2 = new User("Иван", "Данилов");

        //регистрируем пользователя 2 в системе
        try {
            system.registerUser(user2);
            System.out.println("Зарегистрирован новый пользователь: " + user2);
        } catch (UserAlreadyRegisteredException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\n=== Ошибка при регистрации пользователя Юля 2-й раз===");
        //регистрируем пользователя 1 еще раз в системе - ошибка
        try {
            system.registerUser(user1);
            System.out.println("Зарегистрирован новый пользователь: " + user1);
        } catch (UserAlreadyRegisteredException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\n=== Бронирование рабочих мест в системе===");

        //бронируем место 101
        try {
            system.bookWorkspace(user1, workspace1);
            System.out.println(user1 + " бронирует рабочее место " + workspace1);
        } catch (UserNotRegisteredException | WorkspaceNotAvailableException e) {
            System.out.println(e.getMessage());
        }

        //бронируем место 203
        try {
            system.bookWorkspace(user2, workspace2);
            System.out.println(user2 + " бронирует рабочее место " + workspace2);
        } catch (UserNotRegisteredException | WorkspaceNotAvailableException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\n=== Ошибка при бронировании места 203 2-й раз===");
        //бронируем место 203 еще раз - ошибка
        try {
            system.bookWorkspace(user2, workspace2);
            System.out.println(user2 + " бронирует рабочее место " + workspace2);
        } catch (UserNotRegisteredException | WorkspaceNotAvailableException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\n=== Ошибка при бронировании места 205 незарегистрированным пользователем===");
        //создаем пользователя 3 - без регистрации
        User user3 = new User("Валерий", "Петров");
        //бронируем место 205 - ошибка
        try {
            system.bookWorkspace(user3, workspace3);
            System.out.println(user3 + " бронирует рабочее место " + workspace3);
        } catch (UserNotRegisteredException | WorkspaceNotAvailableException e) {
            System.out.println(e.getMessage());
        }


        //выводим список доступных рабочих мест
        System.out.println("\n=== Список доступных рабочих мест ===");
        for (Workspace workspace : system.getAvailableWorkspaces()) {
            System.out.println(workspace);
        }

        System.out.println("\n=== Отмена бронирования рабочих мест в системе===");
        //отменяем место 101
        try {
            system.cancelBooking(user1, workspace1);
            System.out.println(user1 + " отменяет бронирование рабочего места " + workspace1);
        } catch (WorkspaceNotAvailableException e) {
            System.out.println(e.getMessage());
        }


        System.out.println("\n=== Удаление рабочего места в системе===");
        //удаляем место 205
        try {
            system.removeWorkspace(workspace3);
            System.out.println("Рабочее место " + workspace3 + " удалено");
        } catch (WorkspaceNotFoundException | WorkspaceNotAvailableException e) {
            System.out.println(e.getMessage());
        }

        //выводим список доступных рабочих мест
        System.out.println("\n=== Список доступных рабочих мест ===");
        for (Workspace workspace : system.getAvailableWorkspaces()) {
            System.out.println(workspace);
        }

        System.out.println("\n=== Ошибка при удалении места 205 2-й раз ===");
        //удаляем место 205 еще раз - ошибка
        try {
            system.removeWorkspace(workspace3);
            System.out.println("Рабочее место " + workspace3 + " удалено");
        } catch (WorkspaceNotFoundException | WorkspaceNotAvailableException e) {
            System.out.println(e.getMessage());
        }
    }
}
