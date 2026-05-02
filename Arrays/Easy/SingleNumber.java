package Arrays.Easy;

/**
 * Problem: Single Number - LeetCode 136
 * 
 * Every element appears twice except one. Find it.
 * 
 * Time: O(n), Space: O(1)
 */
public class SingleNumber {

    // XOR - a ^ a = 0, a ^ 0 = a
    public int singleNumber(int[] nums) {
        int result = 0;
        for (int n : nums)
            result ^= n;
        return result;
    }

    // LeetCode 137 - Every element appears three times except one
    public int singleNumberII(int[] nums) {
        int ones = 0, twos = 0;
        for (int n : nums) {
            ones = (ones ^ n) & ~twos;
            twos = (twos ^ n) & ~ones;
        }
        return ones;
    }

    public static void main(String[] args) {
        SingleNumber sol = new SingleNumber();
        System.out.println("[2,2,1]: " + sol.singleNumber(new int[] { 2, 2, 1 })); // 1
        System.out.println("[4,1,2,1,2]: " + sol.singleNumber(new int[] { 4, 1, 2, 1, 2 })); // 4
        System.out.println("[2,2,3,2]: " + sol.singleNumberII(new int[] { 2, 2, 3, 2 })); // 3
    }
}
