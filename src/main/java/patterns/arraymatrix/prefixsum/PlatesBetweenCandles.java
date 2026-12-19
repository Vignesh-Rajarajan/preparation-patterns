package patterns.arraymatrix.prefixsum;

import java.util.TreeSet;

//https://leetcode.com/problems/plates-between-candles/
/**
 * Problem: For each query range, count plates ('*') lying between candles ('|') inside that range.
 * https://leetcode.com/problems/plates-between-candles/
 *
 * Brute Force (all methods, not implemented here):
 *  - For each query [l, r], move l right to the first candle and r left to the last candle.
 *  - If l >= r there are no enclosing candles, so the answer is 0.
 *  - Otherwise count the '*' characters between l and r by looping.
 *  - Time: O(q * n), Space: O(1)
 *  - Why not enough: n and q go up to 10^5; precomputed star counts and nearest-candle arrays answer each query in O(1).
 *
 * Method: platesBetweenCandles()
 * Approach 1: Prefix Count + Nearest Candle Arrays
 * Algorithm:
 *  - Left to right fill nearestLeftCandle[i] and starCount[i] (stars up to i).
 *  - Right to left fill nearestRightCandle[i].
 *  - For each query, lw = nearestRightCandle[left] and rw = nearestLeftCandle[right].
 *  - If lw/rw is -1 or lw >= rw the answer is 0; else starCount[rw] - starCount[lw].
 * Time: O(n + q), Space: O(n)
 *
 * Method: platesBetweenCandlesWithTreeSet()
 * Approach 2: Prefix Count + TreeSet Binary Search
 * Algorithm:
 *  - Scan s, storing candle indices in a TreeSet and plates[i] = plates seen before candle i.
 *  - For each query find leftCandle = candles.ceiling(query[0]) and rightCandle = candles.floor(query[1]).
 *  - If both exist and leftCandle < rightCandle, answer plates[rightCandle] - plates[leftCandle].
 *  - Otherwise the answer stays 0.
 * Time: O(n + q log n), Space: O(n)
 *
 * Follow-ups / Watch out:
 *  - Plates before the first candle or after the last candle inside the range must not be counted.
 *  - No candles in range, or a single candle, gives 0.
 *  - Online updates (strings that change) would need a Fenwick tree plus an ordered set of candles.
 *  - The TreeSet version stores plates only at candle indices, so non-candle positions are never read.
 */
public class PlatesBetweenCandles {
    public int[] platesBetweenCandles(String s, int[][] queries) {
        int n = s.length();
        int[] nearestRightCandle = new int[n], nearestLeftCandle = new int[n] , starCount = new int[n];
        int candles = -1, stars = 0;
        char[] ch = s.toCharArray();

        for(int i = 0; i< n; i++){
            if(ch[i] == '*'){
                stars++;
            } else{
                candles = i;
            }
            nearestLeftCandle[i] = candles;
            starCount[i] = stars;
        }

        candles = -1;
        for(int i = n-1; i>= 0; i--){
            if(ch[i] == '|'){
                candles = i;
            }
            nearestRightCandle[i] = candles;
        }
        int m = queries.length;
        int[] res = new int[m];

        for(int i = 0; i< m; i++){
            int lw = nearestRightCandle[queries[i][0]];
            int rw = nearestLeftCandle[queries[i][1]];

            if(lw == -1 || rw == -1 || lw >= rw){
                res[i] = 0;
                continue;
            }

            res[i] = starCount[rw] - starCount[lw];
        }

        return res;
    }
    public int[] platesBetweenCandlesWithTreeSet(String s, int[][] queries) {
        int len = s.length();
        int[] plates = new int[len];

        TreeSet<Integer> candles = new TreeSet<>();

        int plateCount = 0;

        //get the platecount and the indices of the candles
        for (int i = 0; i < len; i++) {
            if (s.charAt(i) == '|') {
                candles.add(i);
                plates[i] = plateCount;
            } else {
                plateCount++;
            }
        }

        //iterating through the queries
        int[] result = new int[queries.length];
        int i = 0;

        for (int[] query : queries) {
            Integer leftCandle = candles.ceiling(query[0]);
            Integer rightCandle = candles.floor(query[1]);

            if (leftCandle != null && rightCandle != null && leftCandle < rightCandle) {
                result[i] = plates[rightCandle] - plates[leftCandle];
            }
            i++;

        }

        return result;
    }
}
