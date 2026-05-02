package String.Medium;

/**
 * Problem: String Compression - LeetCode 443
 * 
 * Compress string: ["a","a","b","b","c","c","c"] -> ["a","2","b","2","c","3"]
 * 
 * Time: O(n), Space: O(1) in-place
 */
public class StringCompression {

    // In-place compression
    public int compress(char[] chars) {
        int write = 0, read = 0;

        while (read < chars.length) {
            char current = chars[read];
            int count = 0;

            while (read < chars.length && chars[read] == current) {
                read++;
                count++;
            }

            chars[write++] = current;

            if (count > 1) {
                for (char c : String.valueOf(count).toCharArray()) {
                    chars[write++] = c;
                }
            }
        }

        return write;
    }

    // Return compressed string
    public String compressString(String s) {
        if (s == null || s.isEmpty())
            return s;

        StringBuilder sb = new StringBuilder();
        int count = 1;

        for (int i = 1; i <= s.length(); i++) {
            if (i < s.length() && s.charAt(i) == s.charAt(i - 1)) {
                count++;
            } else {
                sb.append(s.charAt(i - 1));
                if (count > 1)
                    sb.append(count);
                count = 1;
            }
        }

        return sb.length() < s.length() ? sb.toString() : s;
    }

    public static void main(String[] args) {
        StringCompression sol = new StringCompression();

        char[] chars = { 'a', 'a', 'b', 'b', 'c', 'c', 'c' };
        int len = sol.compress(chars);
        System.out.print("Compressed: ");
        for (int i = 0; i < len; i++)
            System.out.print(chars[i]);
        System.out.println(" (length: " + len + ")"); // a2b2c3 (6)

        System.out.println("'aabcccccaaa': " + sol.compressString("aabcccccaaa")); // a2bc5a3
    }
}
