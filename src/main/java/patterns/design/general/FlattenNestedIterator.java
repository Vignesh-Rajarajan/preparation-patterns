package patterns.design.general;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Problem: Design an iterator that flattens a nested list of integers.
 *
 * Approach 1: Brute Force - Pre-Flatten (this approach) (not implemented here)
 * Algorithm:
 *  - Recursively walk the nested list when the iterator is constructed.
 *  - Append every integer to a flat list.
 *  - next() returns the element at an index and advances it.
 *  - hasNext() checks that the index is within the flat list.
 * Time: O(n) to build, O(1) per call, Space: O(n)
 * Why not enough: this is the simple solution; its cost is memory and up-front work (a stack-based lazy version avoids both).
 *
 * Approach 2: Pre-Flatten with Recursion
 * Algorithm:
 *  - The constructor creates flattenedList and calls populateList(nestedList).
 *  - populateList recurses into nestedInteger.getList() for each element.
 *  - If nestedInteger.getInteger() is not null, append it to flattenedList.
 *  - next() returns flattenedList.get(index) and increments index.
 *  - hasNext() returns flattenedList.size() > index.
 * Time: O(n) to build, O(1) per call, Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Lazy version: keep a stack of iterators/lists and flatten only inside hasNext() so next() is O(1) amortised.
 *  - Empty nested lists like [[],[[]]] must not produce hasNext() == true.
 *  - Deep nesting can overflow the recursion stack - use an explicit stack.
 *  - Calling next() without hasNext() should be defined (exception or sentinel).
 */
public class FlattenNestedIterator implements Iterator<Integer> {


    List<Integer> flattenedList;
    int index = 0;

    public FlattenNestedIterator(List<NestedInteger> nestedList) {
        flattenedList = new ArrayList<>();
        populateList(nestedList);
    }

    @Override
    public Integer next() {
        Integer temp = flattenedList.get(index);
        index++;
        return temp;
    }

    @Override
    public boolean hasNext() {
        return flattenedList.size() > index;
    }

    private void populateList(List<NestedInteger> nestedList) {
        if (nestedList == null || nestedList.isEmpty()) return;
        for (NestedInteger nestedInteger : nestedList) {
            populateList(nestedInteger.getList());
            if (nestedInteger.getInteger() != null) flattenedList.add(nestedInteger.getInteger());
        }
    }
}

interface NestedInteger {

    public boolean isInteger();

    // @return the single integer that this NestedInteger holds, if it holds a single integer
    // Return null if this NestedInteger holds a nested list
    public Integer getInteger();

    // @return the nested list that this NestedInteger holds, if it holds a nested list
    // Return null if this NestedInteger holds a single integer
    public List<NestedInteger> getList();
}


