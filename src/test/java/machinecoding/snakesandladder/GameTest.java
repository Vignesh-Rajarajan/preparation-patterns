package machinecoding.snakesandladder;

import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

public class GameTest {

    private final Player alice = new Player("alice"), bob = new Player("bob"), carol = new Player("carol");

    private Game game(Board board, Dice dice, Game.Rules rules, List<Game.Move> log, Player... players) {
        return new Game(board, List.of(players), dice, rules, log::add);
    }

    @Test
    public void ladderAndSnake_areFollowed() {
        Board board = new Board(20, List.of(Jump.ladder(3, 15), Jump.snake(17, 2)));
        List<Game.Move> log = new ArrayList<>();
        Game g = game(board, Dice.fixed(3, 1), Game.Rules.classic(), log, alice, bob);
        g.playTurn(); // alice 0 -> 3 -> ladder -> 15
        g.playTurn(); // bob 0 -> 1
        assertEquals(15, g.positionOf(alice));
        assertEquals(1, g.positionOf(bob));
    }

    @Test
    public void chainedJumps_resolveToFinalCell() {
        Board board = new Board(30, List.of(Jump.snake(20, 5), Jump.ladder(5, 25)));
        assertEquals(25, board.resolve(20));
    }

    @Test
    public void overshoot_doesNotMove_andExactRollWins() {
        Board board = new Board(10, List.of());
        List<Game.Move> log = new ArrayList<>();
        // alice: 6 -> 6, bob: 1; alice: 6 overshoots (stays at 6), bob: 1; alice: 4 -> wins
        Game g = game(board, Dice.fixed(6, 1, 6, 1, 4), Game.Rules.classic(), log, alice, bob);
        assertEquals(List.of(alice), g.play());
        assertEquals(new Game.Move(alice, 6, 6, 6), log.get(2));
        assertTrue(g.isOver());
    }

    @Test
    public void playUntilLast_ranksEveryone() {
        Board board = new Board(4, List.of());
        Game g = game(board, Dice.fixed(4, 2, 1, 2), new Game.Rules(false, true), new ArrayList<>(), alice, bob, carol);
        // alice 4 (wins), bob 2, carol 1, bob 2+2=4 (second) -> carol is last
        assertEquals(List.of(alice, bob, carol), g.play());
    }

    @Test
    public void extraTurnOnSix_rollsAgain_andThreeSixesCancelTheTurn() {
        Board board = new Board(100, List.of());
        Game g = game(board, Dice.fixed(6, 2, 1, 6, 6, 6), new Game.Rules(true, false), new ArrayList<>(), alice, bob);
        g.playTurn(); // alice: 6 then 2 = 8
        assertEquals(8, g.positionOf(alice));
        g.playTurn(); // bob: 1
        g.playTurn(); // alice: 6, 6, 6 -> back to 8
        assertEquals(8, g.positionOf(alice));
    }

    @Test(expected = IllegalArgumentException.class)
    public void jumpCycle_isRejected() {
        new Board(30, List.of(new Jump(10, 20), new Jump(20, 10)));
    }

    @Test(expected = IllegalArgumentException.class)
    public void snakeGoingUp_isRejected() {
        Jump.snake(5, 10);
    }
}
