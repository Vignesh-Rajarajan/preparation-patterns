package machinecoding.snakesandladder;

/**
 * Snakes and ladders are the same thing: "if you land on {@code from}, move to {@code to}".
 * A snake goes down (to < from) and a ladder goes up (to > from). Modelling them as one type
 * removes two near-identical classes and two lookup loops.
 */
public record Jump(int from, int to) {

    public static Jump snake(int head, int tail) {
        if (tail >= head) throw new IllegalArgumentException("snake must go down: " + head + " -> " + tail);
        return new Jump(head, tail);
    }

    public static Jump ladder(int bottom, int top) {
        if (top <= bottom) throw new IllegalArgumentException("ladder must go up: " + bottom + " -> " + top);
        return new Jump(bottom, top);
    }

    public boolean isSnake() {
        return to < from;
    }
}
