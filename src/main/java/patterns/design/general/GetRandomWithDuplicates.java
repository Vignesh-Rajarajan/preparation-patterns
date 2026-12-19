package patterns.design.general;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;

/**
 * https://leetcode.com/problems/insert-delete-getrandom-o1-duplicates-allowed/
 *
 * tricky
 */
/**
 * https://leetcode.com/problems/insert-delete-getrandom-o1-duplicates-allowed/
 * Problem: Design a multiset with O(1) insert, remove and getRandom, allowing duplicates.
 *
 * Approach 1: Brute Force - ArrayList with Linear Scans (not implemented here)
 * Algorithm:
 *  - Keep an ArrayList of all values.
 *  - insert(val): check if the list contains val (O(n)), then append.
 *  - remove(val): find the first occurrence by scanning and remove it from the list.
 *  - getRandom(): return list.get(random index).
 * Time: insert/remove O(n), getRandom O(1), Space: O(n)
 * Why not enough: contains/remove on the list is linear.
 *
 * Approach 2: ArrayList + HashMap of Value -> Index Set
 * Algorithm:
 *  - randomList stores all values; cache maps each value to a LinkedHashSet of its indices in randomList.
 *  - insert(val): add randomList.size() to cache[val], append val to the list, and return true if it is the first copy.
 *  - remove(val): take removeIndex from cache[val], remove it from the set.
 *  - Overwrite randomList[removeIndex] with lastVal, add removeIndex to cache[lastVal] and delete the old last index from it.
 *  - Remove the last list element; getRandom() returns randomList.get(rand.nextInt(size)).
 * Time: O(1) average per operation, Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - getRandom must be proportional to frequency - a value with 3 copies is 3x as likely.
 *  - remove with swap-with-last: update the index sets of both the removed value and the moved last value, and beware when removeIndex == lastIndex.
 *  - Use a LinkedHashSet/HashSet of indices so removing an arbitrary index is O(1).
 *  - Return value of insert/remove: true only if the value was newly added/was present.
 */
public class GetRandomWithDuplicates {

    ArrayList<Integer> randomList;
    HashMap<Integer, Set<Integer>> cache;
    java.util.Random rand = new java.util.Random();

    /**
     * Initialize your data structure here.
     */

    public GetRandomWithDuplicates() {
        randomList = new ArrayList<>();
        cache = new HashMap<>();
    }

    /**
     * Inserts a value to the collection. Returns true if the collection did not already contain the specified element.
     */
    public boolean insert(int val) {
        cache.putIfAbsent(val,new LinkedHashSet<>());
        cache.get(val).add(randomList.size());
        randomList.add(val);
        return cache.get(val).size() == 1;
    }

    /**
     *This is the tricky part. We find the index of the element using the HashMap.
     *  We use the trick discussed in the intuition to remove the element from the list in O(1)O(1)O(1).
     *  Since the last element in the list gets moved around, we have to update its value in the HashMap.
     * We also have to get rid of the index of the element we removed from the HashMap.
     */
    public boolean remove(int val) {
        if (!cache.containsKey(val) || cache.get(val).isEmpty()) return false;
        int removeIndex = cache.get(val).iterator().next();

        // remove from linkedHashSet
        cache.get(val).remove(removeIndex);

        int lastVal = randomList.get(randomList.size() - 1);

        randomList.set(removeIndex, lastVal);

        cache.get(lastVal).add(removeIndex);

        cache.get(lastVal).remove(randomList.size() - 1);

        randomList.remove(randomList.size() - 1);

        return true;
    }

    /**
     * Get a random element from the collection.
     */
    public int getRandom() {
        return randomList.get(rand.nextInt(randomList.size()));
    }
}
