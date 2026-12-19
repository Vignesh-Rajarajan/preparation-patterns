package patterns.strings;

/**
 * https://leetcode.com/problems/complex-number-multiplication
 */
/**
 * https://leetcode.com/problems/complex-number-multiplication
 * Problem: Multiply two complex numbers given as strings "a+bi" and return the product in the same format.
 *
 * Approach 1: Brute Force (not implemented here)
 * Algorithm:
 *  - Locate the '+' and the trailing 'i' in each string manually by scanning characters.
 *  - Extract the real and imaginary substrings and parse them to ints.
 *  - Multiply term by term: (a + bi)(c + di) expanded over four products.
 *  - Combine like terms and format the result.
 * Time: O(1), Space: O(1)
 * Why not enough: this is already the direct approach; there is no asymptotically better one, only cleaner parsing.
 *
 * Approach 2: Parse and FOIL
 * Algorithm:
 *  - parseComplex splits each string on "+" or "i" and parses the real and imaginary parts.
 *  - Extract a, b from num1 and c, d from num2.
 *  - Compute realPart = a*c - b*d (since i^2 = -1).
 *  - Compute imaginaryPart = a*d + b*c.
 *  - Return realPart + "+" + imaginaryPart + "i".
 * Time: O(1), Space: O(1)
 *
 * Follow-ups / Watch out:
 *  - Parts can be negative ("1+-1i"), so splitting on '+' alone is fragile - split on plus or i carefully or use a regex.
 *  - Remember i^2 = -1: real = a*c - b*d, imaginary = a*d + b*c.
 *  - Check overflow if the input range is larger than the problem constraints.
 */
public class ComplexNumberMultiply {

    static void main(String[] args) {
        ComplexNumberMultiply complexNumberMultiply = new ComplexNumberMultiply();
        System.out.println(complexNumberMultiply.complexNumberMultiply("1+1i", "1+1i"));
    }

    public String complexNumberMultiply(String num1, String num2) {
        // 1. Parse coefficients using a helper to keep logic clean
        int[] c1 = parseComplex(num1);
        int[] c2 = parseComplex(num2);

        int a = c1[0], b = c1[1];
        int c = c2[0], d = c2[1];

        // 2. Apply the FOIL method: (ac - bd) + (ad + bc)i
        //If you multiply (2 + 3i)(4 + 5i)
        // First: 2  times 4  =  8
        // Outer: 2  times 5i = 10i
        // Inner: 3i times 4  = 12i
        // Last: 3i  times 5i = 15i^2 = -15
        //(8 - 15) + (10i + 12i) = {-7 + 22i}
        int realPart = (a * c) - (b * d);
        int imaginaryPart = (a * d) + (b * c);

        return realPart + "+" + imaginaryPart + "i";
    }

    private int[] parseComplex(String s) {
        // Split by '+' and remove the 'i' from the second part
        String[] parts = s.split("\\+|i");
        return new int[]{
                Integer.parseInt(parts[0]),
                Integer.parseInt(parts[1])
        };
    }
}
