package patterns.graphs;

/**
 * Helper record: generic immutable pair holding a key and a value (used e.g. as a priority queue entry).
 */
public record Pair<T, U>(T key, U value) {
}
