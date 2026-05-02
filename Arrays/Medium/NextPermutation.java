package Arrays.Medium;

/**
 * Problem: Next Permutation - LeetCode 31
 * 
 * Rearrange to next lexicographically greater permutation.
 * 
 * Time: O(n), Space: O(1)
 */
public class NextPermutation {

    public void nextPermutation(int[] nums) {
        int n = nums.length, i = n - 2;

        // Find first decreasing element from right
        while (i >= 0 && nums[i] >= nums[i + 1])
            i--;

        if (i >= 0) {
            // Find element just larger than nums[i]
            int j = n - 1;
            while (nums[j] <= nums[i])
                j--;
            swap(nums, i, j);
        }

        // Reverse suffix
        reverse(nums, i + 1, n - 1);
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    private void reverse(int[] nums, int left, int right) {
        while (left < right)
            swap(nums, left++, right--);
    }

    public static void main(String[] args) {
        NextPermutation sol = new NextPermutation();
        int[] nums = { 1, 2, 3 };
        sol.nextPermutation(nums);
        System.out.println(java.util.Arrays.toString(nums)); // [1,3,2]
    }
}
