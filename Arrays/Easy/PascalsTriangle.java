package Arrays.Easy;

import java.util.*;

/**
 * Problem: Pascal's Triangle - LeetCode 118
 * 
 * Generate first numRows of Pascal's triangle.
 * 
 * Time: O(n²), Space: O(n²)
 */
public class PascalsTriangle {

    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> result = new ArrayList<>();

        for (int i = 0; i < numRows; i++) {
            List<Integer> row = new ArrayList<>();

            for (int j = 0; j <= i; j++) {
                if (j == 0 || j == i) {
                    row.add(1);
                } else {
                    row.add(result.get(i - 1).get(j - 1) + result.get(i - 1).get(j));
                }
            }

            result.add(row);
        }

        return result;
    }

    // Get specific row - LeetCode 119
    public List<Integer> getRow(int rowIndex) {
        List<Integer> row = new ArrayList<>();
        row.add(1);

        for (int i = 1; i <= rowIndex; i++) {
            for (int j = i - 1; j >= 1; j--) {
                row.set(j, row.get(j) + row.get(j - 1));
            }
            row.add(1);
        }

        return row;
    }

    public static void main(String[] args) {
        PascalsTriangle sol = new PascalsTriangle();
        System.out.println("numRows=5: " + sol.generate(5));
        System.out.println("rowIndex=3: " + sol.getRow(3)); // [1,3,3,1]
    }
}
