
package simester1.practice14.homework;

import java.util.HashMap;
import java.util.TreeMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Collections;

class LeaderboardRegistry {
    private final Map<String, Integer> playerScores = new HashMap<>();

    private final NavigableMap<Integer, String> rankedPlayers =
            new TreeMap<>(Collections.reverseOrder());

    public void registerOrUpdatePlayer(String nickname, int newScore) {
        if (nickname == null || nickname.isEmpty()) {
            return;
        }

        if (playerScores.containsKey(nickname)) {
            int oldScore = playerScores.get(nickname);
            rankedPlayers.remove(oldScore);
        }

        playerScores.put(nickname, newScore);
        rankedPlayers.put(newScore, nickname);
    }

    public int getScore(String nickname) {
        return playerScores.getOrDefault(nickname, -1);
    }

    public void printTopPlayers(int limit) {
        int count = 0;

        for (Map.Entry<Integer, String> entry : rankedPlayers.entrySet()) {
            if (count >= limit) {
                break;
            }

            count++;

            System.out.println(count + ". " + entry.getValue()
                    + " - " + entry.getKey());
        }
    }

    public Map<Integer, String> getPlayersInScoreRange(int maxScore, int minScore) {
        return new TreeMap<>(
                rankedPlayers.subMap(maxScore, true, minScore, true));
    }

    public Map<String, Integer> getScoresSnapshot() {
        return new HashMap<>(playerScores);
    }

    public void printFirstAndLast() {
        System.out.println("Перше місце: " + rankedPlayers.firstEntry());
        System.out.println("Останнє місце: " + rankedPlayers.lastEntry());
    }

    public void checkNull() {
        try {
            rankedPlayers.put(null, "Test");
        } catch (NullPointerException e) {
            System.out.println("TreeMap не підтримує null");
        }
    }
}

public class Task2LeaderboardSortedRegistry {
    public static void main(String[] args) {
        LeaderboardRegistry registry = new LeaderboardRegistry();

        registry.registerOrUpdatePlayer("CyberWolf", 1450);
        registry.registerOrUpdatePlayer("NovaStar", 2100);
        registry.registerOrUpdatePlayer("ByteNinja", 1820);
        registry.registerOrUpdatePlayer("PixelQueen", 2480);
        registry.registerOrUpdatePlayer("ShadowFox", 1290);
        registry.registerOrUpdatePlayer("IronByte", 1960);

        registry.registerOrUpdatePlayer("ByteNinja", 2220);

        System.out.println("NovaStar: " + registry.getScore("NovaStar"));
        System.out.println("GhostPlayer: " + registry.getScore("GhostPlayer"));

        System.out.println("Рейтинг гравців:");
        registry.printTopPlayers(6);

        registry.printFirstAndLast();

        System.out.println("Топ 3:");
        registry.printTopPlayers(3);

        System.out.println("Діапазон балів:");
        System.out.println(registry.getPlayersInScoreRange(2300, 1800));

        registry.checkNull();

        Map<String, Integer> copy = registry.getScoresSnapshot();
        copy.put("HACKER", 99999);

        System.out.println("HACKER: " + registry.getScore("HACKER"));
        System.out.println("Кількість гравців: " +
                registry.getScoresSnapshot().size());
    }
}
