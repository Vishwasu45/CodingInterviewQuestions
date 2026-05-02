package Arrays.Medium;

/**
 * Problem: Find the Duplicate Number - LeetCode 287
 * 
 * Find duplicate in [1, n] range using Floyd's Cycle Detection.
 * 
 * Time: O(n), Space: O(1)
 */
public class FindDuplicateNumber {

    // Floyd's Tortoise and Hare
    public int findDuplicate(int[] nums) {
        int slow = nums[0], fast = nums[0];

        // Find intersection point
        do {
            slow = nums[slow];
            fast = nums[nums[fast]];
        } while (slow != fast);

        // Find cycle entrance
        slow = nums[0];
        while (slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }

        return slow;
    }

    public static void main(String[] args) {
        FindDuplicateNumber sol = new FindDuplicateNumber();
        System.out.println("[1,3,4,2,2]: " + sol.findDuplicate(new int[] { 1, 3, 4, 2, 2 })); // 2
        System.out.println("[3,1,3,4,2]: " + sol.findDuplicate(new int[] { 3, 1, 3, 4, 2 })); // 3
    }
}
