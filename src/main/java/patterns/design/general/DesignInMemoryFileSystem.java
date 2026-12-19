package patterns.design.general;
/**
 * tricky trie
 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/**
 * Problem: Design an in-memory file system supporting ls, mkdir, addContentToFile and readContentFromFile.
 *
 * Approach 1: Brute Force - Flat HashMap of Full Paths (not implemented here)
 * Algorithm:
 *  - Keep a HashMap path -> content (files) and a set of directory paths.
 *  - mkdir: add every prefix of the path to the directory set.
 *  - addContentToFile/readContentFromFile: append to / read map[path].
 *  - ls(path): scan all stored paths, keep those directly under path, then sort.
 * Time: ls O(n * L + k log k), others O(L), Space: O(total path length + content)
 * Why not enough: ls must scan every path in the system rather than just one directory's children.
 *
 * Approach 2: Trie of Folders/Files
 * Algorithm:
 *  - Each Trie node has isFile, a map folders (name -> child) and a content string; root represents "/".
 *  - mkdir(path): split by "/" and walk from index 1, creating children with putIfAbsent.
 *  - addContentToFile(filePath, content): walk to the parent folder, create the file node, set isFile = true and append content.
 *  - readContentFromFile(filePath): walk to the parent folder and return the file node's content.
 *  - ls(path): walk to the node; if it is a file return just its name, else return the sorted keys of trie.folders.
 * Time: O(L + k log k) per operation, Space: O(total path length + content)
 *
 * Follow-ups / Watch out:
 *  - ls on a file returns just the file name, ls on a directory returns sorted children - both cases must be handled.
 *  - Missing parents: mkdir creates all intermediate dirs, addContentToFile assumes the parent exists - clarify.
 *  - Appending with String concatenation is O(len); use StringBuilder for big files.
 *  - Large directories: keep children in a TreeMap to avoid sorting on every ls; add locking per node for concurrency.
 */
public class DesignInMemoryFileSystem {
    class Trie {
        boolean isFile = false;
        HashMap<String, Trie> folders = new HashMap<>();
        String content = "";
    }

    Trie root;

    public DesignInMemoryFileSystem() {
        root = new Trie();
    }

    public List<String> ls(String path) {
        Trie trie = root;
        List<String> files = new ArrayList<>();
        if (!path.equals("/")) {
            String[] arr = path.split("/");
            for (int i = 1; i < arr.length; i++) {
                trie = trie.folders.get(arr[i]);
            }
            if (trie.isFile) {
                files.add(arr[arr.length - 1]);
                return files;
            }
        }
        List<String> res_files = new ArrayList<>(trie.folders.keySet());
        Collections.sort(res_files);
        return res_files;
    }

    public void mkdir(String path) {
        Trie trie = root;
        String[] arr = path.split("/");
        // we start from 1st index because "/a/b/c".split("/") =>  ["", "a", "b", "c"]
        for (int i = 1; i < arr.length; i++) {
            trie.folders.putIfAbsent(arr[i], new Trie());
            trie = trie.folders.get(arr[i]);
        }
    }

    public void addContentToFile(String filePath, String content) {
        Trie trie = root;
        String[] arr = filePath.split("/");
        for (int i = 1; i < arr.length - 1; i++) {
            trie = trie.folders.get(arr[i]);
        }
        trie.folders.putIfAbsent(arr[arr.length - 1], new Trie());
        trie = trie.folders.get(arr[arr.length - 1]);
        trie.isFile = true;
        trie.content = trie.content + content;
    }

    public String readContentFromFile(String filePath) {
        Trie trie = root;
        String[] arr = filePath.split("/");
        for (int i = 1; i < arr.length - 1; i++) {
            trie = trie.folders.get(arr[i]);
        }
        return trie.folders.get(arr[arr.length - 1]).content;
    }
}