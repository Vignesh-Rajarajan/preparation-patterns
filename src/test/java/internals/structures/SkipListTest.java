package internals.structures;

import org.junit.Test;

import java.util.List;
import java.util.Random;
import java.util.TreeSet;

import static org.junit.Assert.*;

public class SkipListTest {

    @Test
    public void randomOps_matchTreeSet() {
        Random r = new Random(7);
        SkipList<Integer> sl = new SkipList<>(new Random(1));
        TreeSet<Integer> ref = new TreeSet<>();
        for (int i = 0; i < 20_000; i++) {
            int k = r.nextInt(1_000);
            switch (r.nextInt(3)) {
                case 0 -> assertEquals(ref.add(k), sl.add(k));
                case 1 -> assertEquals(ref.remove(k), sl.remove(k));
                default -> assertEquals(ref.contains(k), sl.contains(k));
            }
        }
        assertEquals(ref.size(), sl.size());
        assertEquals(List.copyOf(ref.subSet(100, true, 200, true)), sl.range(100, 200));
    }

    @Test
    public void height_isLogarithmic() {
        SkipList<Integer> sl = new SkipList<>(new Random(3));
        for (int i = 0; i < 1 << 14; i++) sl.add(i);
        assertTrue("height " + sl.height(), sl.height() >= 10 && sl.height() <= SkipList.MAX_LEVEL);
    }
}
