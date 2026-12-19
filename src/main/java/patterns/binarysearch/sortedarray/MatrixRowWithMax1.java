package patterns.binarysearch.sortedarray;

import java.util.ArrayList;

/**
 * https://www.geeksforgeeks.org/find-the-row-with-maximum-number-1s/
 */
/**
 * https://www.geeksforgeeks.org/find-the-row-with-maximum-number-1s/
 * Problem: In a row-sorted binary matrix, find the row(s) with the maximum number of 1s.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - For each row i, iterate through all columns j from 0 to n-1.
 *  - Count the number of 1s in the row.
 *  - Track the maximum count and the row index(es) that reach it.
 *  - Return the rows with the maximum count.
 * Time: O(m * n), Space: O(m)
 * Why not enough: it scans every cell; because rows are sorted, binary search finds the first 1 in O(log n).
 *
 * Approach 2: Binary Search per Row
 * Algorithm:
 *  - For each row i, call lowerBound(mat[i], 1) to find the first 1.
 *  - Compute onesCount = n - lowerBound index.
 *  - If onesCount > maxSoFar, reset result to [i] and update maxSoFar; if equal, add i to result.
 *  - Return result as an int array.
 * Time: O(m log n), Space: O(m)
 *
 * Follow-ups / Watch out:
 *  - Ties: the problem here returns all rows with the max count; the classic variant wants only the first (lowest index) row.
 *  - Fixed: rows with no 1s: lowerBound now checks arr[left] == x and returns arr.length otherwise, so an all-0 row has onesCount 0.
 *  - O(m + n) alternative: start at the top-right corner and move left/down along the staircase.
 */
public class MatrixRowWithMax1 {

    public int[] rowAndMaximumOnes(int[][] mat) {

        var result = new ArrayList<Integer>();
        int maxSoFar=-1;
        int m = mat.length;
        int n = mat[0].length;

        for(int i=0;i<m;i++){
            int onesCount = n-lowerBound(mat[i],1);
            if(onesCount>maxSoFar){
                maxSoFar = onesCount;
                result = new ArrayList<Integer>();
                result.add(i);
            }else if(onesCount==maxSoFar){
                result.add(i);
            }

        }

        return result.stream().mapToInt(i->i).toArray();

    }

    public int lowerBound(int[] arr, int x){
        int left=0;
        int right=arr.length-1;
        if(arr.length==0) return 0;

        while(left<right){
            int mid = (left+right)/2;

            if(arr[mid]==x){
                right=mid;
            }else{
                left=mid+1;
            }
        }
        // all-zero row: no x present, so the first-x position is arr.length (zero ones)
        return arr[left]==x ? left : arr.length;
    }

}
