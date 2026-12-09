package machinecoding.snakesandladder;

import java.util.Random;
import java.util.random.RandomGenerator;

/** Strategy for rolling. Inject a fixed sequence in tests so games are deterministic. */
@FunctionalInterface
public interface Dice {

    int roll();

    static Dice standard(int count) {
        return standard(count, new Random());
    }

    static Dice standard(int count, RandomGenerator rng) {
        if (count < 1) throw new IllegalArgumentException("need at least one die");
        return () -> {
            int total = 0;
            for (int i = 0; i < count; i++) total += rng.nextInt(1, 7);
            return total;
        };
    }

    /** Returns these values in order, then repeats them. */
    static Dice fixed(int... values) {
        int[] i = {0};
        return () -> values[i[0]++ % values.length];
    }
}
