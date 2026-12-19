package patterns.arraymatrix.frequencymap;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * https://leetcode.com/problems/most-common-word/
 * Problem: Return the most frequent word in paragraph that is not in banned.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Tokenise paragraph into lowercase words.
 *  - For each word not in banned (linear check), count its occurrences by scanning all tokens.
 *  - Track the word with the highest count.
 * Time: O(n^2 + n * b), Space: O(n)
 * Why not enough: recounts per word; a map counts in one pass.
 *
 * Method: mostCommonWord(String paragraph, String[] banned)
 * Approach 2: Frequency Map then Scan with Banned Check
 * Algorithm:
 *  - Split paragraph by "[\\s,]+", lowercase each token and strip non-letters.
 *  - Count words into a HashMap with map.getOrDefault(val, 0) + 1.
 *  - For each entry with a count above max, linearly check it against banned.
 *  - If not banned, update max and result; return result.
 * Time: O(n + m * b), Space: O(n)
 *
 * Method: mostCommonWordLeetCode(String paragraph, String[] banned)
 * Approach 3: Single Pass with Banned Set
 * Algorithm:
 *  - Put banned words into banset and append "." to paragraph to flush the last word.
 *  - Build word char by char (letters only, lowercased) in a StringBuilder.
 *  - On a non-letter, if word is not in banset, increment count and update ans/ansfreq when it exceeds ansfreq.
 *  - Reset word and return ans.
 * Time: O(n + b), Space: O(n + b)
 *
 * Follow-ups / Watch out:
 *  - Punctuation handling is the usual bug: tokens like "hit." and "hit," must collapse into one word.
 *  - Case-insensitive comparison; banned list may be mixed case, so lowercase it too.
 *  - Banned lookup should be a HashSet, not linear, when the banned list is large.
 */
class MostCommonWord {
	public String mostCommonWord(String paragraph, String[] banned) {

		String[] arr = paragraph.split("[\\s,]+");
		boolean isBanned = banned == null || banned.length == 0 ? true : false;
		Map<String, Integer> map = new HashMap<String, Integer>();
		for (int i = 0; i < arr.length; i++) {
			String val = arr[i].toLowerCase().trim().replaceAll("[^a-z]", "");
			map.put(val, map.getOrDefault(val, 0) + 1);
		}
		int max = 0;
		String result = "";
		for (Map.Entry<String, Integer> entry : map.entrySet()) {
			boolean isBannedWord = false;
			if (entry.getValue() > max) {
				if (!isBanned) {
					for (int i = 0; i < banned.length; i++) {
						if (banned[i].equals(entry.getKey())) {
							isBannedWord = true;
							break;
						}
					}
				}
				if (!isBannedWord) {
					max = entry.getValue();
					result = entry.getKey();
				}
			}
		}
		return result;
	}

	public String mostCommonWordLeetCode(String paragraph, String[] banned) {
		paragraph += ".";

		Set<String> banset = new HashSet();
		for (String word : banned)
			banset.add(word);
		Map<String, Integer> count = new HashMap();

		String ans = "";
		int ansfreq = 0;

		StringBuilder word = new StringBuilder();
		for (char c : paragraph.toCharArray()) {
			if (Character.isLetter(c)) {
				word.append(Character.toLowerCase(c));
			} else if (word.length() > 0) {
				String finalword = word.toString();
				if (!banset.contains(finalword)) {
					count.put(finalword, count.getOrDefault(finalword, 0) + 1);
					if (count.get(finalword) > ansfreq) {
						ans = finalword;
						ansfreq = count.get(finalword);
					}
				}
				word = new StringBuilder();
			}
		}

		return ans;
	}

	public static void main(String[] args) {
		String paragraph = "Bob hit a ball, the hit BALL flew far after it was hit.";
		String[] banned = { "hit" };
		MostCommonWord mcw = new MostCommonWord();
		System.out.println(mcw.mostCommonWord(paragraph, banned));
	}
}