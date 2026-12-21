# Система ранжирования игроков в киберспортивной лиге

## Краткое описание структуры программы

### 1. Класс `Player` - сущность "Игрок".
**Поля:**
* `int id` - уникальный идентификатор игрока.
* `String name` - имя игрока.
* `int rating` - текущий рейтинг игрока.

**Методы:**
1. `boolean equals()` — сравнение по id.
2. `int hashCode()` — сравнение по id.
3. `toString` - возвращает строку вида имя `name` id: `id` рейтинг `rating`.

### 2. Класс `RankingSystem` (Бизнес-логика).
Управляет игроками и их рейтингами.

**Списки:**
*   `Map<Integer, Player> playerById` — хранит игроков (ключ — id, значение — игрок).
Быстрый поиск игрока по id.
*   `TreeMap<Integer, Set<Player>> playerRankings` — хранит рейтинги по убыванию 
(ключ — рейтинг, значение — TreeSet<Player> игроки с одинаковым рейтингом упорядочены по возрастанию id).
Получение игроков с наибольшим рейтингом и ранга игрока в общем ранжировании без дополнительной сортировки.

**Методы:**
1. `addPlayer()` - добавляет нового игрока в систему.
* Проверяет, есть ли игрок с таким ID(исключение `PlayerExistsException`), добавляет игрока 
в `Map<Integer, Player> playerById` (по id) и `TreeMap<Integer, Set<Player>> playerRankings` (по рейтингу).
2. `getTopPlayers()` - возвращает список из n игроков с наивысшим рейтингом.
Идет по playerRankings от высокого рейтинга к низкому, собирает n игроков
(исключение `InvalidTopSizeException`).
3. `updatePlayerRating()` - обновляет рейтинг игрока.
* Проверяет, есть ли игрок с таким ID (исключение `PlayerNotExistsException`), обновляет 
рейтинг игрока в `Map<Integer, Player> playerById` и `TreeMap<Integer, Set<Player>> playerRankings`.
4. `getPlayerRank()` - возвращает текущий ранг игрока (позицию в общем списке).
* Проверяет, есть ли игрок с таким ID (исключение `PlayerNotExistsException`), 
идет по playerRankings от высокого к низкому и считает позицию.

### 5. Исключения `Exception`.
* `PlayerExistsException` - игрок с таким id уже есть в системе.
* `PlayerNotExistsException` - игрока с таким id нет в системе.
* `InvalidTopSizeException` - запрошено кол-во больше, чем игроков в системе.

### 6. Класс `Writer` (проверка системы)
Добавляет тестовые данные и демонстрирует работу системы.