package String.Hard;

/**
 * Problem: Count and Say - LeetCode 38
 * 
 * Generate nth term of count-and-say sequence.
 * 1, 11, 21, 1211, 111221, ...
 * 
 * Time: O(n * m) where m is length of term
 * Space: O(m)
 */
public class CountAndSay {

    public String countAndSay(int n) {
        String result = "1";

        for (int i = 1; i < n; i++) {
            result = say(result);
        }

        return result;
    }

    private String say(String s) {
        StringBuilder sb = new StringBuilder();
        int count = 1;

        for (int i = 1; i <= s.length(); i++) {
            if (i < s.length() && s.charAt(i) == s.charAt(i - 1)) {
                count++;
            } else {
                sb.append(count).append(s.charAt(i - 1));
                count = 1;
            }
        }

        return sb.toString();
    }

    public static void main(String[] args) {
        CountAndSay sol = new CountAndSay();
        for (int i = 1; i <= 6; i++) {
            System.out.println("n=" + i + ": " + sol.countAndSay(i));
        }
    }
}
