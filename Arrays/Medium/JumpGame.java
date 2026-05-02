package Arrays.Medium;

/**
 * Problem: Jump Game - LeetCode 55
 * 
 * Can you reach the last index?
 * 
 * Time: O(n), Space: O(1)
 */
public class JumpGame {

    // Greedy
    public boolean canJump(int[] nums) {
        int maxReach = 0;

        for (int i = 0; i < nums.length; i++) {
            if (i > maxReach)
                return false;
            maxReach = Math.max(maxReach, i + nums[i]);
        }

        return true;
    }

    // LeetCode 45 - Minimum jumps to reach end
    public int jump(int[] nums) {
        int jumps = 0, currentEnd = 0, farthest = 0;

        for (int i = 0; i < nums.length - 1; i++) {
            farthest = Math.max(farthest, i + nums[i]);

            if (i == currentEnd) {
                jumps++;
                currentEnd = farthest;
            }
        }

        return jumps;
    }

    public static void main(String[] args) {
        JumpGame sol = new JumpGame();
        System.out.println("[2,3,1,1,4]: " + sol.canJump(new int[] { 2, 3, 1, 1, 4 })); // true
        System.out.println("[3,2,1,0,4]: " + sol.canJump(new int[] { 3, 2, 1, 0, 4 })); // false
        System.out.println("[2,3,1,1,4] min jumps: " + sol.jump(new int[] { 2, 3, 1, 1, 4 })); // 2
    }
}
