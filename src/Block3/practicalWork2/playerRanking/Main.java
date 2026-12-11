package Block3.practicalWork2.playerRanking;
import Block3.practicalWork2.playerRanking.exception.InvalidTopSizeException;
import Block3.practicalWork2.playerRanking.exception.PlayerExistsException;
import Block3.practicalWork2.playerRanking.exception.PlayerNotExistsException;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        RankingSystem rankingSystem = new RankingSystem();

        System.out.println("\n=== Добавление игрока в систему ===");
        //создаем игроков
        Player player1 = new Player(1, "Иван", 100);
        Player player2 = new Player(2, "Валерий", 200);
        Player player3 = new Player(3, "Евгений", 150);

        //добавляем игрока 1
        try {
            rankingSystem.addPlayer(player1);
            System.out.println("Добавлен игрок: " + player1);
        } catch (PlayerExistsException e) {
            System.out.println(e.getMessage());
        }

        //добавляем игрока 2
        try {
            rankingSystem.addPlayer(player2);
            System.out.println("Добавлен игрок: " + player2);
        } catch (PlayerExistsException e) {
            System.out.println(e.getMessage());
        }

        //добавляем игрока 3
        try {
            rankingSystem.addPlayer(player3);
            System.out.println("Добавлен игрок: " + player3);
        } catch (PlayerExistsException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\n=== Ошибка при добавлении игрока с id 3 2-й раз ===");
        //добавляем игрока 3 еще раз - ошибка
        try {
            rankingSystem.addPlayer(player3);
            System.out.println("Добавлен игрок: " + player3);
        } catch (PlayerExistsException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\n=== Топ 3 игрока ===");
        try {
            List<Player> topPlayers = rankingSystem.getTopPlayers(3);
            // Выводим с нумерацией
            for (int i = 0; i < topPlayers.size(); i++) {
                Player p = topPlayers.get(i);
                System.out.println((i + 1) + ". " + p.getName() + " - " + p.getRating());
            }
        } catch ( InvalidTopSizeException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\n=== Ошибка при запросе кол-ва игроков, превышающем общее кол-во  ===");
        System.out.println("=== Топ 4 игрока ===");
        try {
            List<Player> topPlayers = rankingSystem.getTopPlayers(4);
            // Выводим с нумерацией
            for (int i = 0; i < topPlayers.size(); i++) {
                Player p = topPlayers.get(i);
                System.out.println((i + 1) + ". " + p.getName() + " - " + p.getRating());
            }
        } catch ( InvalidTopSizeException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\n=== Обновление рейтинга игрока ===");
        try {
            rankingSystem.updatePlayerRating(1, 250);
            System.out.println("Обновлен рейтинг игрока " +  player1.getName() + ": " +  player1.getRating());
        } catch (PlayerNotExistsException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\n=== Ошибка при обновлени рейтинга у несуществующего игрока ===");
        //обновляем рейтинг у несуществующего игрока
        try {
            rankingSystem.updatePlayerRating(4, 250);
            System.out.println("Обновлен рейтинг игрока ");
        } catch (PlayerNotExistsException e) {
            System.out.println(e.getMessage());
        }


        System.out.println("\n=== Топ 3 игрока ===");
        try {
            List<Player> topPlayers = rankingSystem.getTopPlayers(3);
            // Выводим с нумерацией
            for (int i = 0; i < topPlayers.size(); i++) {
                Player p = topPlayers.get(i);
                System.out.println((i + 1) + ". " + p.getName() + " - " + p.getRating());
            }
        } catch ( InvalidTopSizeException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\n=== Ранг игрока ===");
        try {
            int rank = rankingSystem.getPlayerRank(3);
            System.out.println("Текущий ранг " +  player3.getName() + ": " + rank);
        } catch (PlayerNotExistsException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\n=== Ошибка пр получении ранга у несуществующего игрока ===");
        try {
            int rank = rankingSystem.getPlayerRank(4);
            System.out.println("Текущий ранг " + rank);
        } catch (PlayerNotExistsException e) {
            System.out.println(e.getMessage());
        }

    }
}
