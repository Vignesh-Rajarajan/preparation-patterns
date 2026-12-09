package machinecoding.snakesandladder;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Immutable board: a size and a map from cell to destination, giving O(1) lookup.
 * Validation happens once at construction, so the game loop never sees a bad board.
 */
public final class Board {

    private final int size;
    private final Map<Integer, Integer> jumps = new HashMap<>();

    public Board(int size, List<Jump> jumpList) {
        if (size < 2) throw new IllegalArgumentException("board too small");
        this.size = size;
        for (Jump j : jumpList) {
            if (j.from() <= 1 || j.from() >= size || j.to() < 1 || j.to() > size) {
                throw new IllegalArgumentException("jump out of bounds: " + j);
            }
            if (jumps.putIfAbsent(j.from(), j.to()) != null) {
                throw new IllegalArgumentException("two jumps start at cell " + j.from());
            }
        }
        // chains like snake -> ladder -> snake are allowed, but a cycle would loop forever
        for (int start : jumps.keySet()) resolve(start);
    }

    public int size() {
        return size;
    }

    /** Follows chained jumps (e.g. a snake's tail landing on a ladder) to the final cell. */
    public int resolve(int cell) {
        int hops = 0;
        while (jumps.containsKey(cell)) {
            cell = jumps.get(cell);
            if (++hops > jumps.size()) throw new IllegalArgumentException("jump cycle through cell " + cell);
        }
        return cell;
    }
}
