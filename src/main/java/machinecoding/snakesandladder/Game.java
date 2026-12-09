package machinecoding.snakesandladder;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * LLD      : Snakes and Ladders.
 * ENTITIES : Board (cells + jumps), Jump (snake or ladder), Player, Dice (strategy), Game (turn loop).
 * RULES    : - every piece starts at 0, off the board
 *            - a roll that would overshoot the last cell means no move ("exact finish")
 *            - landing on a jump follows it, and keeps following chained jumps
 *            - Rules.extraTurnOnSix: a 6 earns another roll, and three 6s in a row forfeit the turn
 *            - Rules.playUntilLast: keep playing to rank everyone, not just find the first winner
 * DESIGN   : - Game owns the mutable state (positions, turn queue). Board is immutable.
 *            - Dice is injected, so tests replay exact games. Output goes to a listener, not System.out.
 *            - Turn order is a queue: poll, play, then re-offer unless the player finished.
 * FOLLOW-UP: persistence/undo (event-source the moves), multiplayer over a network
 *            (Game is a state machine driven by roll events), and pluggable rules (Strategy pattern).
 */
public final class Game {

    public record Rules(boolean extraTurnOnSix, boolean playUntilLast) {
        public static Rules classic() {
            return new Rules(false, false);
        }
    }

    public record Move(Player player, int roll, int from, int to) { }

    @FunctionalInterface
    public interface Listener {
        void onMove(Move move);
    }

    private final Board board;
    private final Dice dice;
    private final Rules rules;
    private final Listener listener;
    private final Deque<Player> turns = new ArrayDeque<>();
    private final Map<Player, Integer> positions = new HashMap<>();
    private final List<Player> finished = new ArrayList<>();

    public Game(Board board, List<Player> players, Dice dice, Rules rules, Listener listener) {
        if (players.size() < 2) throw new IllegalArgumentException("need at least two players");
        this.board = board;
        this.dice = dice;
        this.rules = rules;
        this.listener = listener;
        for (Player p : players) {
            if (positions.put(p, 0) != null) throw new IllegalArgumentException("duplicate player " + p);
            turns.add(p);
        }
    }

    /** Plays to the end. Returns finishers in order (only the winner, unless playUntilLast). */
    public List<Player> play() {
        while (!isOver()) playTurn();
        return List.copyOf(finished);
    }

    public boolean isOver() {
        return rules.playUntilLast() ? turns.size() <= 1 : !finished.isEmpty();
    }

    public void playTurn() {
        if (isOver()) throw new IllegalStateException("game is over");
        Player p = turns.poll();
        int start = positions.get(p);
        int sixes = 0;
        while (true) {
            int roll = dice.roll();
            if (rules.extraTurnOnSix() && roll == 6 && ++sixes == 3) {
                listener.onMove(new Move(p, roll, positions.get(p), start));
                positions.put(p, start); // three sixes: the whole turn is cancelled
                break;
            }
            moveBy(p, roll);
            if (positions.get(p) == board.size()) break;
            if (!(rules.extraTurnOnSix() && roll == 6)) break;
        }
        if (positions.get(p) == board.size()) finished.add(p);
        else turns.add(p);
        if (rules.playUntilLast() && turns.size() == 1) finished.add(turns.peek());
    }

    public int positionOf(Player p) {
        return positions.get(p);
    }

    private void moveBy(Player p, int roll) {
        int from = positions.get(p);
        int target = from + roll;
        int to = target > board.size() ? from : board.resolve(target);
        positions.put(p, to);
        listener.onMove(new Move(p, roll, from, to));
    }
}
