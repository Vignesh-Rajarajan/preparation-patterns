package internals.maps;

import org.junit.Test;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import static org.junit.Assert.*;

public class ChainedHashMapTest {

    @Test
    public void putGetRemove_basicContract() {
        ChainedHashMap<String, Integer> m = new ChainedHashMap<>();
        assertNull(m.put("a", 1));
        assertEquals(Integer.valueOf(1), m.put("a", 2));
        assertEquals(Integer.valueOf(2), m.get("a"));
        assertTrue(m.containsKey("a"));
        assertEquals(Integer.valueOf(2), m.remove("a"));
        assertNull(m.remove("a"));
        assertTrue(m.isEmpty());
    }

    @Test
    public void nullKey_isSupported() {
        ChainedHashMap<String, String> m = new ChainedHashMap<>();
        m.put(null, "x");
        assertEquals("x", m.get(null));
        assertTrue(m.containsKey(null));
    }

    @Test
    public void resize_keepsPowerOfTwoAndAllEntries() {
        ChainedHashMap<Integer, Integer> m = new ChainedHashMap<>(2);
        for (int i = 0; i < 1000; i++) m.put(i, i * i);
        assertEquals(1000, m.size());
        assertEquals(0, Integer.bitCount(m.capacity()) - 1);
        for (int i = 0; i < 1000; i++) assertEquals(Integer.valueOf(i * i), m.get(i));
    }

    @Test
    public void randomOps_matchJdkHashMap() {
        Random r = new Random(42);
        ChainedHashMap<Integer, Integer> mine = new ChainedHashMap<>();
        Map<Integer, Integer> ref = new HashMap<>();
        for (int i = 0; i < 20_000; i++) {
            int k = r.nextInt(500);
            switch (r.nextInt(3)) {
                case 0 -> assertEquals(ref.put(k, i), mine.put(k, i));
                case 1 -> assertEquals(ref.remove(k), mine.remove(k));
                default -> assertEquals(ref.get(k), mine.get(k));
            }
            assertEquals(ref.size(), mine.size());
        }
    }
}
