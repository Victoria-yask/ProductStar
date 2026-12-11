package Block3.practicalWork2.bookWorkspace;

import Block3.practicalWork2.bookWorkspace.exception.*;

import java.util.*;

public class CoworkingSystem implements CoworkingSystemService {

    private TreeSet<User> users = new TreeSet<>();//список пользователей
    private TreeSet<Workspace> allWorkSpaces = new TreeSet<>(); //Список всех рабочих мест
    private TreeMap<User, TreeSet<Workspace>> bookingAccounting = new TreeMap<>();//Карта учета бронирований

    //добавить новое рабочее место в систему
    @Override
    public Workspace addWorkspace(Workspace workspace) {
        if (allWorkSpaces.contains(workspace)) {
            throw new WorkspaceAlreadyExistsException( "Рабочее место № "
                    + workspace.getNumber() + " уже существует");
        } allWorkSpaces.add(workspace);
        return workspace;
    }

    //зарегистрировать нового пользователя в системе
    @Override
    public User registerUser(User user) {
        if (users.contains(user)) {
            throw new UserAlreadyRegisteredException("Пользователь " +
                    user.getName() + " " + user.getSurname() + " уже зарегистрирован!");
        } users.add(user);
        return user;
    }

    //забронировать рабочее место для пользователя
    //(помечает его как занятое и добавляет в список бронирований)
    @Override
    public void bookWorkspace(User user, Workspace workspace) {

        // проверить регистрацию пользователя
        if (!users.contains(user)) {
            throw new UserNotRegisteredException("Пользователь " +
                    user.getName() + " " + user.getSurname() +  " не зарегистрирован в системе!");
        }
        // проверить доступность места
        if (!workspace.isAvailable()) {
            throw new WorkspaceNotAvailableException( "Рабочее место № "
                    + workspace.getNumber() + " уже забронировано");
        }

        // выполнить бронирование
        workspace.markAsBooked(); // помечаем место занятым
        user.bookWorkspace(workspace); //добавляем в список забронированных мест

        // добавить в карту учета бронирований
        TreeSet<Workspace> userBookings = bookingAccounting.get(user);
        if (userBookings == null) {
            userBookings = new TreeSet<>();
            bookingAccounting.put(user, userBookings);
        } userBookings.add(workspace);
    }

    //список доступных рабочих мест
    @Override
    public List<Workspace> getAvailableWorkspaces() {
        return allWorkSpaces.stream()
                .filter(Workspace::isAvailable)
                .toList();
    }

    //отменить бронирование рабочего места
    // (помечает его как доступное и удаляет из списка бронирований пользователя).
    @Override
    public void cancelBooking(User user, Workspace workspace) {
        //получить список броней пользователя из карты учёта
        TreeSet<Workspace> userBookings = bookingAccounting.get(user);
        if (userBookings == null || !userBookings.contains(workspace)) {
            throw new WorkspaceNotAvailableException("Рабочее место №"
                    + workspace.getNumber() + " не забронировано пользователем " + user);
        }

        workspace.markAsAvailable(); // пометить место доступным
        user.cancelBooking(workspace); //удалить из списка забронированных мест

        userBookings.remove(workspace);

        // если больше нет броней — удалить запись из карты
        if (userBookings.isEmpty()) {
            bookingAccounting.remove(user);
        }
    }

    //удалить рабочее место
    @Override
    public void removeWorkspace(Workspace workspace) {
        if (!allWorkSpaces.contains(workspace)) {
            throw new WorkspaceNotFoundException(
                    "Рабочее место №" + workspace.getNumber() + " не найдено в системе");
        }
        if (!workspace.isAvailable()) {
            throw new WorkspaceNotAvailableException("Нельзя удалить рабочее место №"
                    + workspace.getNumber() + ": занято. Сначала отмените бронирование.");
        }
        allWorkSpaces.remove(workspace);
    }
}

