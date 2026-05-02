package String.Medium;

/**
 * Problem: Zigzag Conversion - LeetCode 6
 * 
 * Write string in zigzag pattern across numRows and read line by line.
 * Example: "PAYPALISHIRING", 3 rows -> "PAHNAPLSIIGYIR"
 * 
 * Time: O(n), Space: O(n)
 */
public class ZigzagConversion {

    public String convert(String s, int numRows) {
        if (numRows == 1 || numRows >= s.length())
            return s;

        StringBuilder[] rows = new StringBuilder[numRows];
        for (int i = 0; i < numRows; i++)
            rows[i] = new StringBuilder();

        int curRow = 0;
        boolean goingDown = false;

        for (char c : s.toCharArray()) {
            rows[curRow].append(c);

            if (curRow == 0 || curRow == numRows - 1) {
                goingDown = !goingDown;
            }

            curRow += goingDown ? 1 : -1;
        }

        StringBuilder result = new StringBuilder();
        for (StringBuilder row : rows)
            result.append(row);

        return result.toString();
    }

    public static void main(String[] args) {
        ZigzagConversion sol = new ZigzagConversion();
        System.out.println("'PAYPALISHIRING', 3: " + sol.convert("PAYPALISHIRING", 3));
        // PAHNAPLSIIGYIR
        System.out.println("'PAYPALISHIRING', 4: " + sol.convert("PAYPALISHIRING", 4));
        // PINALSIGYAHRPI
    }
}
