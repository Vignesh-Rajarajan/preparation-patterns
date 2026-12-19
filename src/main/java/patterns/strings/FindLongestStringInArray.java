package patterns.strings;

import java.util.Arrays;
import java.util.Comparator;

/**
 * Problem: Sort an array of strings so the longest strings come first.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Scan the array once while tracking the longest length seen.
 *  - If only the longest string is needed, return it directly.
 *  - For a full ordering, repeatedly select the longest remaining element (selection sort).
 *  - Place it at the front and repeat.
 * Time: O(n^2), Space: O(1)
 * Why not enough: selection sort is quadratic; a comparator-based sort is O(n log n), and a single scan is O(n) if only the max is required.
 *
 * Approach 2: Sort with Custom Comparator
 * Algorithm:
 *  - Create a StringComparator that compares strings by length.
 *  - compare(o1, o2) returns Integer.compare(o2.length(), o1.length()) (negative when o1 is longer).
 *  - Call Arrays.sort(arr, str) so longer strings are moved toward the front.
 *  - Print the sorted array.
 * Time: O(n log n), Space: O(1) extra
 *
 * Follow-ups / Watch out:
 *  - Fixed: the comparator used to never return 1, which violated the Comparator contract (compare(a,b) and compare(b,a) must be consistent); it now returns Integer.compare(o2.length(), o1.length()).
 *  - Ties: Arrays.sort on objects is stable, so equal-length strings keep input order.
 *  - If only the k longest are needed, use a min-heap of size k instead of sorting everything.
 */
public class FindLongestStringInArray {

	public static void main(String[] args) {
		String arr[] = { "geeks", "for", "geeksfor", "practiceproblems"};
		StringComparator str = new StringComparator();
		Arrays.sort(arr, str);
		System.out.println(Arrays.toString(arr));
	}
}

class StringComparator implements Comparator<String> {

	@Override
	public int compare(String o1, String o2) {
		return Integer.compare(o2.length(), o1.length());
	}

}