package internals.maps;

import org.junit.Test;

import static org.junit.Assert.*;

public class TreeifyingHashMapTest {

    /** Every instance has the same hashCode: the worst case that treeification defends against. */
    record BadKey(int id) implements Comparable<BadKey> {
        @Override
        public int hashCode() {
            return 7;
        }

        @Override
        public int compareTo(BadKey o) {
            return Integer.compare(id, o.id);
        }
    }

    @Test
    public void collidingKeys_treeifyOnlyOnceTableIsLargeEnough() {
        TreeifyingHashMap<BadKey, Integer> m = new TreeifyingHashMap<>(4);
        for (int i = 0; i < TreeifyingHashMap.TREEIFY_THRESHOLD; i++) m.put(new BadKey(i), i);
        assertFalse("small tables resize instead of treeifying", m.isTreeBin(new BadKey(0)));

        for (int i = TreeifyingHashMap.TREEIFY_THRESHOLD; i < 40; i++) m.put(new BadKey(i), i);
        assertTrue(m.capacity() >= TreeifyingHashMap.MIN_TREEIFY_CAPACITY);
        assertTrue(m.isTreeBin(new BadKey(0)));
        for (int i = 0; i < 40; i++) assertEquals(Integer.valueOf(i), m.get(new BadKey(i)));
    }

    @Test
    public void removingBelowUntreeifyThreshold_revertsToChain() {
        TreeifyingHashMap<BadKey, Integer> m = new TreeifyingHashMap<>(64);
        for (int i = 0; i < 10; i++) m.put(new BadKey(i), i);
        assertTrue(m.isTreeBin(new BadKey(0)));
        for (int i = 0; i < 4; i++) m.remove(new BadKey(i));
        assertFalse(m.isTreeBin(new BadKey(9)));
        assertEquals(6, m.size());
        assertEquals(Integer.valueOf(9), m.get(new BadKey(9)));
    }

    @Test
    public void putExistingKeyInTree_doesNotGrowSize() {
        TreeifyingHashMap<BadKey, Integer> m = new TreeifyingHashMap<>(64);
        for (int i = 0; i < 10; i++) m.put(new BadKey(i), i);
        assertEquals(Integer.valueOf(3), m.put(new BadKey(3), 99));
        assertEquals(10, m.size());
    }
}
