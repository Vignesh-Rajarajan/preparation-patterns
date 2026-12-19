package patterns.bitmanipulation;

/**
 * Problem: Convert a non-negative decimal integer to its binary representation.
 *
 * Method: decToBinary()
 * Brute Force (not implemented here):
 *  - Use Integer.toBinaryString(n) from the library.
 *  - Print the returned string.
 * Time: O(log n), Space: O(log n)  (hides the logic from the interviewer)
 * Approach 1: Repeated Division with Array
 * Algorithm:
 *  - While n > 0, store n % 2 in binaryNum[i] and set n = n / 2.
 *  - Increment i after each store.
 *  - Print binaryNum from index i - 1 down to 0.
 * Time: O(log n), Space: O(log n)
 *
 * Method: intToBinary()
 * Brute Force (not implemented here):
 *  - Compare against powers of two: for p from the largest power <= n down to 1, output 1 if n >= p and subtract, else 0.
 * Time: O(log n), Space: O(log n)
 * Approach 2: Repeated Division with String
 * Algorithm:
 *  - While n > 0, compute the bit as (n % 2).
 *  - Prepend "0" or "1" to string s.
 *  - Set n = n / 2.
 *  - Return s.
 * Time: O(log^2 n), Space: O(log n)
 *
 * Follow-ups / Watch out:
 *  - Edge: n = 0 must output "0" (the while n > 0 loop prints nothing); negative n needs two's complement (Integer.toBinaryString).
 *  - Pitfall: prepending to a String in a loop is O(log^2 n); StringBuilder append + reverse is O(log n).
 *  - Follow-up: convert to any base b, or convert binary string back to decimal.
 */
class IntegerToBinary {
    // function to convert decimal to binary
    static void decToBinary(int n) {
        // array to store binary number
        int[] binaryNum = new int[1000];

        // counter for binary array
        int i = 0;
        while (n > 0) {
            // storing remainder in binary array
            binaryNum[i] = n % 2;
            n = n / 2;
            i++;
        }

        // printing binary array in reverse order
        for (int j = i - 1; j >= 0; j--)
            System.out.print(binaryNum[j]);
    }

    public static void main(String[] args) {
        int n = 4;
        // decToBinary(n);
        //  System.out.println("Default method :" + Integer.toBinaryString(4));
        System.out.println(intToBinary(4));
    }

    public static String intToBinary(int n) {
        String s = "";
        while (n > 0) {
            s = ((n % 2) == 0 ? "0" : "1") + s;
            n = n / 2;
        }
        return s;
    }
}