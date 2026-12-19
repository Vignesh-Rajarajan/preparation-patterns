package patterns.design.general;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Create a time based key-value store class TimeMap, that supports two operations.
 * <p>
 * 1. set(string key, string value, int timestamp)
 * <p>
 * Stores the key and value, along with the given timestamp.
 * 2. get(string key, int timestamp)
 * <p>
 * Returns a value such that set(key, value, timestamp_prev) was called previously,
 * with timestamp_prev <= timestamp.
 * If there are multiple such values, it returns the one with the largest timestamp_prev.
 * If there are no values, it returns the empty string ("").
 * <p>
 * Input: inputs = ["TimeMap","set","get","get","set","get","get"], inputs = [[],["foo","bar",1],["foo",1],["foo",3],["foo","bar2",4],["foo",4],["foo",5]]
 * Output: [null,null,"bar","bar",null,"bar2","bar2"]
 * Explanation:
 * TimeMap kv;
 * kv.set("foo", "bar", 1); // store the key "foo" and value "bar" along with timestamp = 1
 * kv.get("foo", 1);  // output "bar"
 * kv.get("foo", 3); // output "bar" since there is no value corresponding to foo at timestamp 3 and timestamp 2, then the only value is at timestamp 1 ie "bar"
 * kv.set("foo", "bar2", 4);
 * kv.get("foo", 4); // output "bar2"
 * kv.get("foo", 5); //output "bar2"
 */

/**
 * Problem: Design a time-based key-value store: set(key, value, timestamp) and get(key, timestamp).
 *
 * Approach 1: Brute Force - HashMap of Key -> List of (value, time) with Backward Scan
 * Algorithm:
 *  - map maps each key to a list of Value(val, time) appended in timestamp order.
 *  - set(key, value, timestamp): computeIfAbsent the list and add a new Value.
 *  - get(key, timestamp): return "" if the key is absent.
 *  - Scan the list from the end and return the first Value with time <= timestamp; otherwise return "".
 * Time: set O(1), get O(n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - set timestamps are strictly increasing per key, so binary search on the list gives O(log n) get.
 *  - get returns the value with the largest timestamp <= given timestamp, or "" if none.
 *  - Same timestamp set twice must overwrite/replace; clarify if allowed.
 *  - Memory growth and TTL/compaction of old versions; persistence needs an append-only log.
 */
class TimeMap {

    class Value {
        String val;
        int time;

        public Value(String val, int time) {
            this.val = val;
            this.time = time;
        }
    }

    Map<String, List<Value>> map;

    public TimeMap() {
        map = new HashMap<>();
    }

    public void set(String key, String value, int timestamp) {
        map.computeIfAbsent(key, x->new ArrayList<>()).add(new Value(value, timestamp));
    }

    public String get(String key, int timestamp) {
        if (!map.containsKey(key)) return "";
        List<Value> values = map.get(key);
        for (int i = values.size() - 1; i >= 0; i--) {
            if (timestamp >= values.get(i).time) return values.get(i).val;
        }
        return "";
    }
}