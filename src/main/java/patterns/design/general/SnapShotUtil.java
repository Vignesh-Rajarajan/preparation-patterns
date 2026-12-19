package patterns.design.general;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.TreeMap;
import java.util.stream.IntStream;

/**
 * https://leetcode.com/problems/snapshot-array/
 */
/**
 * https://leetcode.com/problems/snapshot-array/
 * Problem: Design a snapshot array supporting set(index, val), snap() and get(index, snap_id).
 *
 * Approach 1: Brute Force - Copy Array on Every Snapshot
 * Algorithm:
 *  - set(index, val): write arr[index] = val and track maxIndex.
 *  - snap(): store Arrays.copyOfRange(arr, 0, maxIndex + 1) in snapShot and return snapShot.size() - 1.
 *  - get(index, snap_id): read the stored copy and return 0 if index is beyond its length, else arr[index].
 * Time: snap O(n), others O(1), Space: O(n * snaps)
 *
 * Approach 2: Optimised: Per-Index TreeMap of Snap Id -> Value
 * Algorithm:
 *  - shot holds one TreeMap per index, mapping snap id -> value.
 *  - setOptimised(index, val): shot[index].put(count, val), where count is the current snap id.
 *  - snapOptimised(): return count++.
 *  - getOptimised(index, snap_id): floorKey(snap_id) on shot[index]; return its value or 0 if null.
 * Time: set/get O(log s), snap O(1), Space: O(number of sets)
 *
 * Follow-ups / Watch out:
 *  - Memory is the main concern - sparse arrays with few sets between snaps favour the TreeMap/list of changes approach.
 *  - get with snap_id uses floorKey, since an index may not have changed since that snapshot.
 *  - Binary search on a per-index list of (snapId, value) pairs works and avoids TreeMap overhead as snap ids only grow.
 *  - Unset indices default to 0; validate index bounds and snap_id.
 */
class SnapShotUtil {

    int[] arr;
    List<int[]> snapShot;
    int maxIndex = 0;

    /**
     * initializes an array-like data structure with the given length.  Initially, each element equals 0.
     */
    public SnapShotUtil(int length) {
        arr = new int[length];
        snapShot = new ArrayList<>();
    }

    /**
     * sets the element at the given index to be equal to val.
     */
    public void set(int index, int val) {
        arr[index] = val;
        maxIndex = Math.max(index, maxIndex);
    }

    /**
     * takes a snapshot of the array and returns the snap_id: the total number of times we called snap() minus 1.
     */
    public int snap() {
        snapShot.add(Arrays.copyOfRange(arr, 0, maxIndex + 1));
        return snapShot.size() - 1;
    }

    /**
     * returns the value at the given index, at the time we took the snapshot with the given snap_id
     */
    public int get(int index, int snap_id) {
        int[] arr = snapShot.get(snap_id);
        if (index >= arr.length) return 0;
        return arr[index];
    }


    private int count;
    private List<TreeMap<Integer, Integer>> shot = new ArrayList<>();

    public SnapShotUtil(int length, int k) {
        IntStream.range(0, length).forEach(i -> shot.add(new TreeMap<>()));
    }

    public void setOptimised(int index, int val) {
        shot.get(index).put(count, val);
    }

    public int snapOptimised() {
        return count++;
    }

    public int getOptimised(int index, int snap_id) {
        Integer key = shot.get(index).floorKey(snap_id);
        return key == null ? 0 : shot.get(index).get(key);
    }
}

