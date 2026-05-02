package String.Medium;

/**
 * Problem: Multiply Strings - LeetCode 43
 * 
 * Multiply two non-negative integers represented as strings.
 * Cannot use BigInteger or convert to integer directly.
 * 
 * Time: O(n*m), Space: O(n+m)
 */
public class MultiplyStrings {

    public String multiply(String num1, String num2) {
        int n = num1.length(), m = num2.length();
        int[] result = new int[n + m];

        // Multiply each digit
        for (int i = n - 1; i >= 0; i--) {
            for (int j = m - 1; j >= 0; j--) {
                int mul = (num1.charAt(i) - '0') * (num2.charAt(j) - '0');
                int p1 = i + j, p2 = i + j + 1;
                int sum = mul + result[p2];

                result[p2] = sum % 10;
                result[p1] += sum / 10;
            }
        }

        // Build result string
        StringBuilder sb = new StringBuilder();
        for (int digit : result) {
            if (!(sb.length() == 0 && digit == 0)) {
                sb.append(digit);
            }
        }

        return sb.length() == 0 ? "0" : sb.toString();
    }

    public static void main(String[] args) {
        MultiplyStrings sol = new MultiplyStrings();
        System.out.println("'2' * '3': " + sol.multiply("2", "3")); // 6
        System.out.println("'123' * '456': " + sol.multiply("123", "456")); // 56088
        System.out.println("'0' * '999': " + sol.multiply("0", "999")); // 0
    }
}
