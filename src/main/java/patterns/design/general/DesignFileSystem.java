package patterns.design.general;

import java.util.HashMap;

/**
 * https://leetcode.com/problems/design-file-system/
 */
/**
 * https://leetcode.com/problems/design-file-system/
 * Problem: Design a file system with create(path, value) (parent must exist) and get(path).
 *
 * Approach 1: Brute Force - List of Paths Scan (not implemented here)
 * Algorithm:
 *  - Keep a list of (path, value) pairs.
 *  - create(path, value): scan the list for path (reject if present) and for its parent (must exist unless parent is root).
 *  - If both checks pass, append the pair and return true.
 *  - get(path): scan the list and return the value or -1.
 * Time: O(n * L) per operation, Space: O(n * L)
 * Why not enough: every operation scans all stored paths instead of hashing them.
 *
 * Approach 2: HashMap of Path -> Value
 * Algorithm:
 *  - The constructor seeds cache with "" -> -1 so a top-level path like "/a" has an existing parent.
 *  - create(path, value): reject if path does not start with '/'.
 *  - Compute parent = path.substring(0, path.lastIndexOf("/")) and return false if it is not in cache.
 *  - Use cache.putIfAbsent(path, value) == null so an already existing path returns false.
 *  - get(path): return cache.getOrDefault(path, -1).
 * Time: O(L) per operation, Space: O(n * L)
 *
 * Follow-ups / Watch out:
 *  - Parent check: top-level paths like "/a" have parent "" (root) which always exists - handle it explicitly.
 *  - Reject duplicate paths and paths that do not start with '/'.
 *  - Deleting a node (follow-up) requires deciding whether children are removed - a trie of folders makes subtree deletes natural.
 *  - Concurrent create of a parent and child needs locking or an atomic putIfAbsent per path.
 */
public class DesignFileSystem {

    private final HashMap<String, Integer> cache = new HashMap<>();

    /**
     * Initialization of class.
     * Use a hash map to store the path and value.
     */
    public DesignFileSystem() {
        cache.put("", -1);      // avoid initially when path is "/a" regarded as false
    }

    /**
     * Creates a new path and associates a value to it if possible and returns True.
     * The valid path's parent is the path before the last "/".
     * Hence, check parent and then put the path into map if it is valid.
     * If the path has already exist, return false.
     *
     * @param path  given path
     * @param value given value
     * @return true to create a new path with value, false if the path already exists or its parent path doesn't exist
     */
    public boolean create(String path, int value) {
        if (path.charAt(0) != '/') {
            return false;
        }
        String parent = path.substring(0, path.lastIndexOf("/"));
        if (!cache.containsKey(parent)) {
            return false;
        }

        return cache.putIfAbsent(path, value) == null;      // if the path exist, m.putIfAbsent(path, value) will be null
    }

    public int get(String path) {
        return cache.getOrDefault(path, -1);
    }

}