package patterns.design.general;

import java.util.List;

/*
https://algo.monster/liteproblems/251
Understand the problem:
The question itself is very easy to solve. Just several corner cases need to think of:
  -- What if the 2d vector contains empty arrays, e.g. [ ], [ ], 1 2 3 ? In this case, the next() should not output anything, but the return type is int. There the hasNext() should be more complicated in which it handles this situation.
  -- What if the 2d vector itself is empty? Again, handle it in hasNext()
*/
/**
 * https://algo.monster/liteproblems/251
 * Problem: Design an iterator over a 2D vector with next() and hasNext().
 *
 * Approach 1: Brute Force - Copy Into a Flat List (not implemented here)
 * Algorithm:
 *  - In the constructor, copy every element of every row into one flat ArrayList.
 *  - Keep an index idx = 0.
 *  - next(): return flat.get(idx++).
 *  - hasNext(): return idx < flat.size().
 * Time: O(n) to build, O(1) per call, Space: O(n)
 * Why not enough: copying all elements costs O(n) extra memory and up-front time.
 *
 * Approach 2: Two Pointers (row x, column y) Lazy Iteration
 * Algorithm:
 *  - Store the list and keep pointers x (row) and y (column), both starting at 0.
 *  - hasNext(): skip empty rows with while (x < list.size() && list.get(x).isEmpty()) { x++; y = 0; }.
 *  - hasNext() returns true only if x is in range and y < list.get(x).size().
 *  - next(): return -1 if !hasNext(); read list.get(x).get(y), then advance y or move to the next row (x++, y = 0) when the row ends.
 * Time: O(1) amortized per call, Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Empty rows (and an empty outer list) must be skipped in hasNext, not only in next.
 *  - Support remove() follow-up: remember the last returned position and delete from the correct inner list.
 *  - Lazy two-pointer iteration is preferable when the data is huge or arrives lazily.
 *  - Iterators of Iterators generalisation: keep an iterator of rows plus the current row iterator.
 */
public class Flatten2DVector {
    private int x;
    private int y;
    private List<List<Integer>> list;

    public Flatten2DVector(List<List<Integer>> vec2d) {
        if (vec2d == null) {
            return;
        }
        this.x = 0;
        this.y = 0;
        this.list = vec2d;
    }

    public int next() {
        if (!hasNext()) {
            return -1;
        }
        int rst = list.get(x).get(y);
        // when y(column) reaches end increment row(x) and reset y
        if (y + 1 >= list.get(x).size()) {
            y = 0;
            x++;
        } else {
            y++;
        }
        return rst;
    }

    public boolean hasNext() {
        if (list == null) {
            return false;
        }
        // this condition is to check for empty rows
        while (x < list.size() && list.get(x).isEmpty()) {
            x++;
            y = 0;
        }
        if (x >= list.size()) {
            return false;
        }
        return y < list.get(x).size();
    }
}
