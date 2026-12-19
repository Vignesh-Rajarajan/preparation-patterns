package patterns.design.general;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;

/**
 * https://leetcode.com/problems/insert-delete-getrandom-o1/
 */
/**
 * https://leetcode.com/problems/insert-delete-getrandom-o1/
 * Problem: Design a set with O(1) insert, remove and getRandom.
 *
 * Approach 1: Brute Force - ArrayList with Linear Operations (not implemented here)
 * Algorithm:
 *  - Keep an ArrayList of values.
 *  - insert(val): scan for val; if absent, append.
 *  - remove(val): scan and remove it from the list (shifts the tail).
 *  - getRandom(): return list.get(random index).
 * Time: insert/remove O(n), getRandom O(1), Space: O(n)
 * Why not enough: contains and remove are linear.
 *
 * Approach 2: ArrayList + HashMap of Value -> Index
 * Algorithm:
 *  - list stores the values; map stores value -> its index in list.
 *  - insert(val): return false if present; otherwise map.put(val, list.size()) and list.add(val).
 *  - remove(val): get loc = map.get(val); if it is not last, move lastOne to list[loc] and update map[lastOne] = loc.
 *  - Remove val from map and delete the last element of list.
 *  - getRandom(): return list.get(rand.nextInt(list.size())).
 * Time: O(1) average per operation, Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Swap-with-last removal: update the moved element's index BEFORE removing val from the map, and handle removing the last element itself.
 *  - getRandom on an empty set - define behaviour.
 *  - For duplicates use the multiset variant (GetRandomWithDuplicates).
 *  - Random must be uniform; use one Random instance, and synchronise for multithreading.
 */
class OwnDataStructureUtil {
    ArrayList<Integer> list;
    HashMap<Integer, Integer> map;
    Random rand = new Random();

    public OwnDataStructureUtil() {
        list = new ArrayList<>();
        map = new HashMap<>();
    }

    public boolean insert(int val) {
        if (map.containsKey(val)) {
            return false;
        }
        map.put(val, list.size());
        list.add(val);
        return true;
    }

    public boolean remove(int val) {
        if (!map.containsKey(val)) {
            return false;
        }
        int loc = map.get(val);
        if (loc < list.size() - 1) { // not the last one than swap the last one with this val
            int lastOne = list.get(list.size() - 1);
            list.set(loc, lastOne);
            map.put(lastOne, loc);
        }
        map.remove(val);
        list.remove(list.size() - 1);
        return true;
    }

    public int getRandom() {
        return list.get(rand.nextInt(list.size()));
    }

    public static void main(String[] args) {
        OwnDataStructureUtil ds = new OwnDataStructureUtil();
        ds.insert(10);
        ds.insert(20);
        ds.insert(30);
        ds.insert(40);
        ds.remove(20);
        ds.insert(50);
        System.out.println(ds.getRandom());
    }
}
