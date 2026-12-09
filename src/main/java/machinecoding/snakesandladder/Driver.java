package machinecoding.snakesandladder;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Reads from stdin:
 * <pre>
 * S            number of snakes, then S lines "head tail"
 * L            number of ladders, then L lines "bottom top"
 * P            number of players, then P names
 * </pre>
 * and plays a classic game on a 100-cell board.
 */
public final class Driver {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        List<Jump> jumps = new ArrayList<>();
        for (int i = in.nextInt(); i > 0; i--) jumps.add(Jump.snake(in.nextInt(), in.nextInt()));
        for (int i = in.nextInt(); i > 0; i--) jumps.add(Jump.ladder(in.nextInt(), in.nextInt()));
        List<Player> players = new ArrayList<>();
        for (int i = in.nextInt(); i > 0; i--) players.add(new Player(in.next()));

        Game game = new Game(new Board(100, jumps), players, Dice.standard(1), Game.Rules.classic(),
                m -> System.out.printf("%s rolled a %d and moved from %d to %d%n",
                        m.player().name(), m.roll(), m.from(), m.to()));
        System.out.println(game.play().getFirst().name() + " wins the game");
    }
}
