package patterns.design.general;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/**
 * https://leetcode.com/problems/design-log-storage-system/
 * tricky
 */
/**
 * https://leetcode.com/problems/design-log-storage-system/
 * Problem: Design a log storage system that retrieves log ids within a timestamp range at a given granularity.
 *
 * Approach 1: Brute Force - List of Logs with Linear Filter (not implemented here)
 * Algorithm:
 *  - Keep a list of (id, timestamp) pairs.
 *  - put: append the pair.
 *  - retrieve(start, end, granularity): truncate start, end and each timestamp to the granularity prefix.
 *  - Scan all logs and collect ids with start <= prefix <= end.
 * Time: put O(1), retrieve O(n * L), Space: O(n)
 * Why not enough: each retrieve examines every stored log.
 *
 * Approach 2: TreeMap Range Query with Padded Bounds
 * Algorithm:
 *  - put(id, timestamp): append id to the list logStorage[timestamp] in a sorted TreeMap.
 *  - indices maps granularity (Year..Second) to the substring length to keep.
 *  - retrieve(): build startTime = start prefix + MIN_TIMESTAMP suffix and endTime = end prefix + MAX_TIMESTAMP suffix.
 *  - Use logStorage.subMap(startTime, true, endTime, true) and collect all ids of the entries into result.
 * Time: put O(log n), retrieve O(log n + k), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Granularity truncation must be inclusive on both ends, achieved by padding start with the minimum and end with the maximum suffix.
 *  - Multiple logs may share a timestamp - store a list of ids per key.
 *  - Timestamp format is fixed-width so lexicographic order equals chronological order.
 *  - At scale partition logs by time bucket and keep them sorted/indexed; add retention and deletion policies.
 */
public class LogSystem {

    private final String MIN_TIMESTAMP = "2000:01:01:00:00:00";
    private final String MAX_TIMESTAMP = "2017:12:31:23:59:59";

    HashMap<String, Integer> indices;
    TreeMap<String, List<Integer>> logStorage;

    public LogSystem() {
        indices = new HashMap<>();
        indices.put("Year", 4);
        indices.put("Month", 7);
        indices.put("Day", 10);
        indices.put("Hour", 13);
        indices.put("Minute", 16);
        indices.put("Second", 19);

        logStorage = new TreeMap<>();
    }

    /**
     * Stores the given log (id, timestamp) in your storage system.
     */
    public void put(int id, String timestamp) {
        logStorage.putIfAbsent(timestamp, new ArrayList<>());
        logStorage.get(timestamp).add(id);
    }

    /**
     * Returns the IDs of the logs whose timestamps are within the range from start to end inclusive.
     * start and end all have the same format as timestamp, and granularity means how precise the range should be (i.e. to the exact Day, Minute, etc.).
     * For example, start = "2017:01:01:23:59:59", end = "2017:01:02:23:59:59", and granularity = "Day"
     * means that we need to find the logs within the inclusive range from Jan. 1st 2017 to Jan. 2nd 2017,
     * and the Hour, Minute, and Second for each log entry can be ignored.
     */
    public List<Integer> retrieve(String start, String end, String granularity) {

        int index = indices.get(granularity);

        String startTime = start.substring(0, index) + MIN_TIMESTAMP.substring(index);
        String endTime = end.substring(0, index) + MAX_TIMESTAMP.substring(index);

        List<Integer> result = new ArrayList<>();

        for (Map.Entry<String, List<Integer>> entry : logStorage.subMap(startTime, true, endTime, true).entrySet()) {
            result.addAll(entry.getValue());
        }
        return result;
    }
}
