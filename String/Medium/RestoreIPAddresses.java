package String.Medium;

import java.util.*;

/**
 * Problem: Restore IP Addresses - LeetCode 93
 * 
 * Given string of digits, return all valid IP addresses.
 * 
 * Time: O(3^4) = O(1), Space: O(1)
 */
public class RestoreIPAddresses {

    public List<String> restoreIpAddresses(String s) {
        List<String> result = new ArrayList<>();
        if (s.length() < 4 || s.length() > 12)
            return result;

        backtrack(s, 0, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(String s, int start, List<String> path, List<String> result) {
        if (path.size() == 4) {
            if (start == s.length()) {
                result.add(String.join(".", path));
            }
            return;
        }

        for (int len = 1; len <= 3 && start + len <= s.length(); len++) {
            String segment = s.substring(start, start + len);

            if (isValidSegment(segment)) {
                path.add(segment);
                backtrack(s, start + len, path, result);
                path.remove(path.size() - 1);
            }
        }
    }

    private boolean isValidSegment(String segment) {
        if (segment.length() > 1 && segment.charAt(0) == '0')
            return false;
        int value = Integer.parseInt(segment);
        return value >= 0 && value <= 255;
    }

    public static void main(String[] args) {
        RestoreIPAddresses sol = new RestoreIPAddresses();
        System.out.println("'25525511135': " + sol.restoreIpAddresses("25525511135"));
        // ["255.255.11.135","255.255.111.35"]
        System.out.println("'0000': " + sol.restoreIpAddresses("0000")); // ["0.0.0.0"]
    }
}
