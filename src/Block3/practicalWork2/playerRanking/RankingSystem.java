package Block3.practicalWork2.playerRanking;
import Block3.practicalWork2.playerRanking.exception.InvalidTopSizeException;
import Block3.practicalWork2.playerRanking.exception.PlayerExistsException;
import Block3.practicalWork2.playerRanking.exception.PlayerNotExistsException;

import java.util.*;

public class RankingSystem {

    // список игроков (ключ - id, значение - player)
    private Map<Integer, Player> playerById = new HashMap<>();
    //список рейтингов по убыванию (ключ - рейтинг, значение — множество игроков с этим рейтингом)
    private TreeMap<Integer, Set<Player>> playerRankings = new TreeMap<>(Collections.reverseOrder());

    //добавить нового игрока в систему
    public void addPlayer(Player player) {
        // проверить есть ли ID
        if (playerById.containsKey(player.getId())) {
            throw new PlayerExistsException("Игрок с id " + player.getId() + " уже есть в системе");
        }
        //добавить в список игроков
        playerById.put(player.getId(), player);

        //получить рейтинг
        int rating = player.getRating();

        // получить множество с этим рейтингом
        Set<Player> playersWithRating = playerRankings.get(rating);
        // Если рейтинг не найден, создать множество, добавить игрока
        if (playersWithRating == null) {
            playersWithRating = new TreeSet<>(Comparator.comparingInt(Player::getId));
            playerRankings.put(rating, playersWithRating);
        }
        //добавить игрока
        playersWithRating.add(player);
    }


    //вернуть список из n игроков с наивысшим рейтингом
    public List<Player> getTopPlayers(int n) {
        List<Player> topPlayers = new ArrayList<>();
        //пройти по playerRankings, в рейтинге по игрокам
        for (Set<Player> players : playerRankings.values()) {
            for (Player player : players) {
                topPlayers.add(player);
                if (topPlayers.size() == n) {
                    return topPlayers;
                }
            }
        }
        if (topPlayers.size() < n) {
            throw new InvalidTopSizeException("В системе всего " + topPlayers.size() +
                    " игроков, а запрошено " + n);
        }
        return topPlayers;
    }

    //обновить рейтинг игрока
    public void updatePlayerRating(int playerId, int newRating) {
        // проверить есть ли ID
        if (!playerById.containsKey(playerId)) {
            throw new PlayerNotExistsException("Игрок с id " + playerId + " не найден в системе");
        }

        // ищем игрока по id
        Player player = playerById.get(playerId);

        //сохранить старый рейтинг
        int oldRating = player.getRating();

        // Если рейтинг не меняется — ничего не делать
        if (oldRating == newRating) {
            return;
        }

        //изменить рейтинг у объекта игрока
        player.setRating(newRating);

        //удалить игрока из списка рейтингов
        // получить множество с этим рейтингом
        Set<Player> playersWithOldRating = playerRankings.get(oldRating);
        // Если рейтинг не пустой, удалить игрока
        if (playersWithOldRating != null) {
            playersWithOldRating.remove(player);
            // Если множество стало пустым — удаляем
            if (playersWithOldRating.isEmpty()) {
                playerRankings.remove(oldRating);
            }
        }

        //добавить игрока в новый рейтинг
        // получить множество с этим рейтингом
        Set<Player> playersWithNewRating = playerRankings.get(newRating);
        // Если рейтинг не найден, создать множество, добавить игрока
        if (playersWithNewRating == null) {
            playersWithNewRating = new TreeSet<>(Comparator.comparingInt(Player::getId));
            playerRankings.put(newRating, playersWithNewRating);
        }
        //добавить игрока
        playersWithNewRating.add(player);
    }


    //вернуть текущий ранг игрока (позицию в общем списке)
    public int getPlayerRank(int playerId) {
        // проверить есть ли ID
        if (!playerById.containsKey(playerId)) {
            throw new PlayerNotExistsException("Игрок с id " + playerId + " не найден в системе");
        }

        //ранг
        int rank = 1;

        //пройти по playerRankings, в рейтинге по игрокам
        for (Set<Player> players : playerRankings.values()) {
            for (Player player : players) {
                //найти игрока — вернуть ранг
                if (player.getId() == playerId) {
                    return rank;
                }
                rank++;
            }
        }
        return rank;
    }

}








