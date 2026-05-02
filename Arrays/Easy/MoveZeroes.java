package Arrays.Easy;

/**
 * Problem: Move Zeroes - LeetCode 283
 * 
 * Move all zeroes to end maintaining relative order of non-zero elements.
 * 
 * Time: O(n), Space: O(1)
 */
public class MoveZeroes {

    public void moveZeroes(int[] nums) {
        int writeIdx = 0;

        // Move non-zero elements to front
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                nums[writeIdx++] = nums[i];
            }
        }

        // Fill remaining with zeros
        while (writeIdx < nums.length) {
            nums[writeIdx++] = 0;
        }
    }

    // Single pass with swap
    public void moveZeroesSwap(int[] nums) {
        int nonZeroIdx = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                int temp = nums[nonZeroIdx];
                nums[nonZeroIdx++] = nums[i];
                nums[i] = temp;
            }
        }
    }

    public static void main(String[] args) {
        MoveZeroes sol = new MoveZeroes();
        int[] nums = { 0, 1, 0, 3, 12 };
        sol.moveZeroes(nums);
        System.out.println("[0,1,0,3,12]: " + java.util.Arrays.toString(nums)); // [1,3,12,0,0]
    }
}
