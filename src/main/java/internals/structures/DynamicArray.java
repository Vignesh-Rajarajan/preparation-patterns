package internals.structures;

import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/**
 * PROBLEM   : Implement ArrayList: a growable array with O(1) amortized append and O(1) get.
 * IDEA      : A backing Object[] plus a size. When it is full, grow by 1.5x (the JDK's
 *             oldCap + oldCap >> 1) and copy over.
 * AMORTIZED : n appends cost n + (n/1.5 + n/1.5^2 + ...) copies, which is about 3n, so O(1) each.
 *             Growing by a CONSTANT amount instead would make n appends cost O(n^2).
 * REMOVE    : shift left with System.arraycopy, then null out the last slot so the GC can
 *             reclaim the object (the old version leaked a reference here).
 * FAIL-FAST : modCount rises on every structural change. The iterator throws
 *             ConcurrentModificationException if the list changes under it.
 * FOLLOW-UP : 1.5x vs 2x: 1.5x lets the allocator reuse freed blocks, 2x does fewer copies.
 *             Shrinking: trimToSize(), or halve when size drops below cap/4 (never at cap/2, which thrashes).
 */
public class DynamicArray<E> implements Iterable<E> {

    private static final int DEFAULT_CAPACITY = 10;

    private Object[] data;
    private int size;
    private int modCount;

    public DynamicArray() {
        this(DEFAULT_CAPACITY);
    }

    public DynamicArray(int initialCapacity) {
        if (initialCapacity < 0) throw new IllegalArgumentException("capacity < 0");
        data = new Object[Math.max(1, initialCapacity)];
    }

    public void add(E e) {
        ensureCapacity(size + 1);
        data[size++] = e;
        modCount++;
    }

    public void add(int index, E e) {
        if (index < 0 || index > size) throw new IndexOutOfBoundsException(index);
        ensureCapacity(size + 1);
        System.arraycopy(data, index, data, index + 1, size - index);
        data[index] = e;
        size++;
        modCount++;
    }

    @SuppressWarnings("unchecked")
    public E get(int index) {
        Objects.checkIndex(index, size);
        return (E) data[index];
    }

    public E set(int index, E e) {
        E old = get(index);
        data[index] = e;
        return old;
    }

    public E remove(int index) {
        E old = get(index);
        int tail = size - index - 1;
        if (tail > 0) System.arraycopy(data, index + 1, data, index, tail);
        data[--size] = null; // let the GC reclaim it
        modCount++;
        return old;
    }

    public boolean remove(Object o) {
        int i = indexOf(o);
        if (i < 0) return false;
        remove(i);
        return true;
    }

    public int indexOf(Object o) {
        for (int i = 0; i < size; i++) if (Objects.equals(o, data[i])) return i;
        return -1;
    }

    public void clear() {
        Arrays.fill(data, 0, size, null);
        size = 0;
        modCount++;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    int capacity() {
        return data.length;
    }

    private void ensureCapacity(int min) {
        if (min <= data.length) return;
        int grown = data.length + (data.length >> 1);
        data = Arrays.copyOf(data, Math.max(grown, min));
    }

    @Override
    public Iterator<E> iterator() {
        return new Iterator<>() {
            int cursor;
            final int expected = modCount;

            public boolean hasNext() {
                return cursor < size;
            }

            @SuppressWarnings("unchecked")
            public E next() {
                if (modCount != expected) throw new ConcurrentModificationException();
                if (cursor >= size) throw new NoSuchElementException();
                return (E) data[cursor++];
            }
        };
    }
}
