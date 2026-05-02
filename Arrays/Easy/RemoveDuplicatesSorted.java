package Arrays.Easy;

/**
 * Problem: Remove Duplicates from Sorted Array - LeetCode 26
 * 
 * Remove duplicates in-place. Return length of unique elements.
 * 
 * Time: O(n), Space: O(1)
 */
public class RemoveDuplicatesSorted {

    public int removeDuplicates(int[] nums) {
        if (nums.length == 0)
            return 0;

        int writeIdx = 1;

        for (int readIdx = 1; readIdx < nums.length; readIdx++) {
            if (nums[readIdx] != nums[readIdx - 1]) {
                nums[writeIdx++] = nums[readIdx];
            }
        }

        return writeIdx;
    }

    // Allow at most 2 duplicates - LeetCode 80
    public int removeDuplicatesII(int[] nums) {
        if (nums.length <= 2)
            return nums.length;

        int writeIdx = 2;

        for (int readIdx = 2; readIdx < nums.length; readIdx++) {
            if (nums[readIdx] != nums[writeIdx - 2]) {
                nums[writeIdx++] = nums[readIdx];
            }
        }

        return writeIdx;
    }

    public static void main(String[] args) {
        RemoveDuplicatesSorted sol = new RemoveDuplicatesSorted();
        int[] nums = { 1, 1, 2 };
        System.out.println("[1,1,2]: " + sol.removeDuplicates(nums)); // 2

        int[] nums2 = { 1, 1, 1, 2, 2, 3 };
        System.out.println("[1,1,1,2,2,3] (at most 2): " + sol.removeDuplicatesII(nums2)); // 5
    }
}
