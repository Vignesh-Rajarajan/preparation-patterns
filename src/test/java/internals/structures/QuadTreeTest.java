package internals.structures;

import org.junit.Test;

import java.util.Random;

import static org.junit.Assert.*;

public class QuadTreeTest {

    private final QuadTree.Rect world = new QuadTree.Rect(0, 0, 100, 100);

    @Test
    public void query_matchesBruteForce() {
        QuadTree<Integer> qt = new QuadTree<>(world);
        Random r = new Random(5);
        double[][] pts = new double[2_000][];
        for (int i = 0; i < pts.length; i++) {
            pts[i] = new double[]{r.nextDouble() * 100, r.nextDouble() * 100};
            assertTrue(qt.insert(pts[i][0], pts[i][1], i));
        }
        QuadTree.Rect q = new QuadTree.Rect(20, 30, 45, 60);
        long expected = java.util.Arrays.stream(pts).filter(p -> q.contains(p[0], p[1])).count();
        assertEquals(expected, qt.query(q).size());
        assertEquals(pts.length, qt.size());
    }

    @Test
    public void pointOutsideBounds_isRejected() {
        assertFalse(new QuadTree<String>(world).insert(100, 50, "edge"));
    }

    @Test
    public void manyDuplicatePoints_stopAtMaxDepth() {
        QuadTree<Integer> qt = new QuadTree<>(world);
        for (int i = 0; i < 100; i++) qt.insert(10, 10, i);
        assertEquals(100, qt.query(new QuadTree.Rect(9, 9, 11, 11)).size());
        assertTrue(qt.depth() <= QuadTree.MAX_DEPTH);
    }
}
