package internals.maps;

import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;

public class LinkedHashMapImplTest {

    @Test
    public void insertionOrder_isKeptAcrossUpdates() {
        LinkedHashMapImpl<String, Integer> m = new LinkedHashMapImpl<>();
        m.put("b", 1);
        m.put("a", 2);
        m.put("c", 3);
        m.put("b", 10);
        assertEquals(List.of("b", "a", "c"), m.keys());
        m.remove("a");
        assertEquals(List.of("b", "c"), m.keys());
    }

    @Test
    public void lruCache_evictsLeastRecentlyUsed() {
        LinkedHashMapImpl<Integer, String> lru = LinkedHashMapImpl.lruCache(2);
        lru.put(1, "one");
        lru.put(2, "two");
        lru.get(1);           // 2 is now the LRU entry
        lru.put(3, "three");  // evicts 2
        assertNull(lru.get(2));
        assertEquals(List.of(1, 3), lru.keys());
        assertEquals(2, lru.size());
    }
}
