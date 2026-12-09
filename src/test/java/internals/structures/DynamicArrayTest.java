package internals.structures;

import org.junit.Test;

import java.util.ConcurrentModificationException;

import static org.junit.Assert.*;

public class DynamicArrayTest {

    @Test
    public void addGetRemove_shiftCorrectly() {
        DynamicArray<String> a = new DynamicArray<>(1);
        a.add("a");
        a.add("c");
        a.add(1, "b");
        assertEquals("b", a.get(1));
        assertEquals("a", a.remove(0));
        assertEquals(2, a.size());
        assertEquals("c", a.get(1));
        assertTrue(a.remove("c"));
        assertFalse(a.remove("zzz"));
    }

    @Test
    public void growth_isGeometric() {
        DynamicArray<Integer> a = new DynamicArray<>(10);
        for (int i = 0; i < 11; i++) a.add(i);
        assertEquals(15, a.capacity());
    }

    @Test(expected = IndexOutOfBoundsException.class)
    public void get_outOfBounds_throws() {
        new DynamicArray<>().get(0);
    }

    @Test(expected = ConcurrentModificationException.class)
    public void iterator_failsFast() {
        DynamicArray<Integer> a = new DynamicArray<>();
        a.add(1);
        a.add(2);
        for (Integer x : a) a.add(x);
    }
}
