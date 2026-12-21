# Система управления бронированием рабочих мест в коворкинге

## Краткое описание структуры программы

### 1. Класс `Workspace` - сущность "Рабочее место".
**Поля:**
* `int number` - номер рабочего места.
* `TypeWorkSpace typeWorkSpace` - тип рабочего места (перечисление типа в классе `enum TypeWorkSpace`)
* `boolean isAvailable` - статус доступности (`true` — свободно, `false` — занято). 
По умолчанию - true.

**Методы:**
1. `markAsBooked()` - помечает рабочее место как занятое (isAvailable = false).
2. `markAsAvailable()` - помечает рабочее место как доступное (isAvailable = true).
3. `compareTo()` - реализует `Comparable<Workspace>`. 
Возвращает результат сравнения по `number` двух объектов. 
Используется в TreeSet<Workspace>: места хранятся отсортированными по номеру.
4. `toString` - возвращает строку вида № `number`, тип: `typeWorkSpace`.

### 2. Перечисление `TypeWorkSpace` - тип рабочего место.
Перечисляет допустимые типы рабочего места.

### 3. Класс `User` - сущность "Пользователь".
**Поля:**
* `String name` - имя пользователя.
* `String surname` - фамилия пользователя.
* `UUID id` - уникальный идентификатор пользователя, генерируется в конструкторе через UUID.randomUUID().

**Списки:**
*   `TreeSet<Workspace> bookedWorkSpace` — хранит забронированные рабочие места,
без дубликатов и автоматически сортирует по номеру (Workspace.compareTo).

**Методы:**
1. `compareTo()` - реализует `Comparable<User>`.
Возвращает результат сравнения `surname` в алфавитном порядке. 
Если фамилии совпадают, сортировка по имени.
2. `toString` - возвращает строку вида `name` `surname`.
3. `bookWorkspace()` - добавляет рабочее место в список `TreeSet<Workspace> bookedWorkSpace`. 
4. `cancelBooking()` - удаляет рабочее место из списка `TreeSet<Workspace> bookedWorkSpace`.

### 4. Интерфейс `CoworkingSystemService` - контракт управления коворкингом.
Описывает абстрактные методы управления системой бронирования.

**Методы:**
*   `addWorkspace()` - добавляет новое рабочее место в систему.
*   `removeWorkspace()` - удаляет рабочее место из системы.
*   `registerUser()` - регистрирует нового пользователя в системе.
*   `bookWorkspace()` - бронирует рабочее место для пользователя.
*   `cancelBooking()` - отменяет бронирование рабочего места
*   `getAvailableWorkspaces()` - возвращает список доступных рабочих мест.


### 4. Класс `CoworkingSystem` (Бизнес-логика).
Управляет системой бронирования рабочих мест в коворкинге.

**Списки:**
*   `TreeSet<User> users` — хранит пользователей, без дубликатов,
и автоматически сортирует по фамилии, затем по имени (User.compareTo).
*   `TreeSet<Workspace> allWorkSpaces` — хранит все рабочие места, без дубликатов,
автоматически сортирует по номеру (Workspace.compareTo)
*   `TreeMap<User, TreeSet<Workspace>> bookingAccounting` — хранит бронирования 
(ключ — пользователь, значение — TreeSet его забронированных мест (без дубликатов по номеру, отсортированы).
Быстрый доступ по пользователю и хранит ключи упорядоченными по фамилии (User.compareTo).
    
**Методы:**
1. `addWorkspace()` - добавляет новое рабочее место в систему 
(исключение `WorkspaceAlreadyExistsException`).
2. `registerUser()` - регистрирует нового пользователя в системе 
(исключение `UserAlreadyRegisteredException`).
3. `bookWorkspace()` - бронирует рабочее место для пользователя.
* Проверяет регистарцию пользователя (исключение `UserNotRegisteredException`), 
доступность рабочего места (исключение `WorkspaceNotAvailableException`), затем
помечаем рабочее место занятым, добавляет рабочее место в `TreeSet<Workspace> bookedWorkSpace`.
и `TreeMap<User, TreeSet<Workspace>> bookingAccounting` 
(при необходимости создаёт для пользователя новую запись).
4. `getAvailableWorkspaces()` - возвращает список доступных рабочих мест.
5. `cancelBooking()` - отменяет бронирование рабочего места.
Проверяет, что у пользователя есть такая бронь (исключение `WorkspaceNotAvailableException`),
помечает место доступным, удаляет из User.bookedWorkSpace и bookingAccounting,
если броней не осталось — удаляет запись пользователя из карты;
6. `removeWorkspace()` - удяляет рабочее место из системы 
(исключения `WorkspaceNotFoundException` и `WorkspaceNotAvailableException`).

### 5. Исключения `Exception`.
* `WorkspaceAlreadyExistsException` - рабочее место есть в системе.
* `WorkspaceNotFoundException` - рабочего места нет в системе.
* `WorkspaceNotAvailableException` - рабочее место забронировано.
* `UserAlreadyRegisteredException` - пользователь уже есть в системе.
* `UserNotRegisteredException` - пользователя нет в системе.

### 6. Класс `Writer` (проверка системы)
Добавляет тестовые данные и демонстрирует работу системы.