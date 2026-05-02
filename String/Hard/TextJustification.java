package String.Hard;

import java.util.*;

/**
 * Problem: Text Justification - LeetCode 68
 * 
 * Format text with full justification given maxWidth.
 * 
 * Time: O(n), Space: O(n)
 */
public class TextJustification {

    public List<String> fullJustify(String[] words, int maxWidth) {
        List<String> result = new ArrayList<>();
        int i = 0;

        while (i < words.length) {
            int j = i, lineLen = 0;

            // Find words that fit in current line
            while (j < words.length && lineLen + words[j].length() + (j - i) <= maxWidth) {
                lineLen += words[j++].length();
            }

            int spaces = maxWidth - lineLen;
            int gaps = j - i - 1;

            StringBuilder line = new StringBuilder();

            // Last line or single word - left justify
            if (j == words.length || gaps == 0) {
                for (int k = i; k < j; k++) {
                    line.append(words[k]);
                    if (k < j - 1)
                        line.append(" ");
                }
                while (line.length() < maxWidth)
                    line.append(" ");
            } else {
                int spacePerGap = spaces / gaps;
                int extraSpaces = spaces % gaps;

                for (int k = i; k < j; k++) {
                    line.append(words[k]);
                    if (k < j - 1) {
                        for (int s = 0; s < spacePerGap + (k - i < extraSpaces ? 1 : 0); s++) {
                            line.append(" ");
                        }
                    }
                }
            }

            result.add(line.toString());
            i = j;
        }

        return result;
    }

    public static void main(String[] args) {
        TextJustification sol = new TextJustification();
        String[] words = { "This", "is", "an", "example", "of", "text", "justification." };
        List<String> result = sol.fullJustify(words, 16);
        for (String line : result)
            System.out.println("'" + line + "'");
    }
}
