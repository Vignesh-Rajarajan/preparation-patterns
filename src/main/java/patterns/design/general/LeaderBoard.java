package patterns.design.general;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeSet;

/**
 * https://leetcode.com/problems/design-a-leaderboard/
 */
/**
 * https://leetcode.com/problems/design-a-leaderboard/
 * Problem: Design a leaderboard supporting addScore, top(K) sum and reset of a player.
 *
 * Approach 1: Brute Force - HashMap + Sort on Demand (not implemented here)
 * Algorithm:
 *  - Keep a HashMap playerId -> score.
 *  - addScore: add to the player's score in the map.
 *  - top(K): copy all scores into a list, sort descending and sum the first K.
 *  - reset(playerId): set the score to 0 (or remove the player).
 * Time: addScore/reset O(1), top O(n log n), Space: O(n)
 * Why not enough: top(K) sorts every player on every call.
 *
 * Approach 2: HashMap + TreeSet Ordered by Score
 * Algorithm:
 *  - players maps playerId -> Player; scores is a TreeSet ordered by score descending, then id ascending.
 *  - addScore: if the player exists, remove it from scores, add to cur.score and re-insert; otherwise create the Player and insert it.
 *  - top(K): iterate scores from the highest and sum the first K scores.
 *  - reset(playerId): remove the player from scores and set cur.score = 0.
 * Time: addScore/reset O(log n), top O(K), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Players can be re-added after reset - reset removes the old ordering entry first.
 *  - Equal scores need a tie-break (id) in the TreeSet or the second player is silently dropped.
 *  - If K is small, a size-K min-heap gives O(n log K); for huge boards use a bucketed/skip-list structure (Redis sorted set).
 *  - Negative score deltas and concurrency: updates are remove + insert, which must be atomic.
 */
public class LeaderBoard {
    Map<Integer, Player> players = new HashMap<>();
    TreeSet<Player> scores = new TreeSet<>((a, b) -> b.score - a.score == 0 ? a.id - b.id : b.score - a.score);

    //Log(N)

    /**
     * addScore(playerId, score): Update the leaderboard by adding score to the given player's score.
     * If there is no player with such id in the leaderboard, add him to the leaderboard with the given score.
     */
    public void addScore(int playerId, int score) {
        Player cur;
        if (players.containsKey(playerId)) {
            cur = players.get(playerId);
            scores.remove(cur);
            cur.score += score;
            scores.add(cur);
        } else {
            cur = new Player(playerId, score);
            players.put(playerId, cur);
            scores.add(cur);
        }
    }

    /**
     * Return the score sum of the top K players.
     */
    public int top(int K) {
        Iterator<Player> iterator = scores.iterator();
        int res = 0;
        while (K-- > 0 && iterator.hasNext()) {
            res += iterator.next().score;
        }
        return res;
    }

    /**
     * Reset the score of the player with the given id to 0 (in other words erase it from the leaderboard).
     * It is guaranteed that the player was added to the leaderboard before calling this function.
     */
    public void reset(int playerId) {
        Player cur = players.get(playerId);
        scores.remove(cur);
        cur.score = 0;
    }

    class Player {
        int id;
        int score;

        public Player(int id, int score) {
            this.id = id;
            this.score = score;
        }
    }
}
