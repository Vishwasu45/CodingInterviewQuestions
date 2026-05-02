package Arrays.Medium;

/**
 * Problem: Set Matrix Zeroes - LeetCode 73
 * 
 * If element is 0, set entire row and column to 0.
 * 
 * Time: O(m*n), Space: O(1)
 */
public class SetMatrixZeroes {

    public void setZeroes(int[][] matrix) {
        int m = matrix.length, n = matrix[0].length;
        boolean firstRowZero = false, firstColZero = false;

        // Check first row and column
        for (int j = 0; j < n; j++)
            if (matrix[0][j] == 0)
                firstRowZero = true;
        for (int i = 0; i < m; i++)
            if (matrix[i][0] == 0)
                firstColZero = true;

        // Use first row/column as markers
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                if (matrix[i][j] == 0) {
                    matrix[i][0] = 0;
                    matrix[0][j] = 0;
                }
            }
        }

        // Set zeros based on markers
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                if (matrix[i][0] == 0 || matrix[0][j] == 0) {
                    matrix[i][j] = 0;
                }
            }
        }

        // Handle first row and column
        if (firstRowZero)
            for (int j = 0; j < n; j++)
                matrix[0][j] = 0;
        if (firstColZero)
            for (int i = 0; i < m; i++)
                matrix[i][0] = 0;
    }

    public static void main(String[] args) {
        SetMatrixZeroes sol = new SetMatrixZeroes();
        int[][] matrix = { { 1, 1, 1 }, { 1, 0, 1 }, { 1, 1, 1 } };
        sol.setZeroes(matrix);
        for (int[] row : matrix)
            System.out.println(java.util.Arrays.toString(row));
    }
}
