package String.Hard;

import java.util.*;

/**
 * Problem: Palindrome Pairs - LeetCode 336
 * 
 * Find all pairs (i,j) where words[i] + words[j] is palindrome.
 * 
 * Time: O(n * k²) where k is average word length
 * Space: O(n * k)
 */
public class PalindromePairs {

    public List<List<Integer>> palindromePairs(String[] words) {
        List<List<Integer>> result = new ArrayList<>();
        Map<String, Integer> wordMap = new HashMap<>();

        for (int i = 0; i < words.length; i++) {
            wordMap.put(words[i], i);
        }

        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            String reversed = new StringBuilder(word).reverse().toString();

            // Case 1: Exact reverse exists
            if (wordMap.containsKey(reversed) && wordMap.get(reversed) != i) {
                result.add(Arrays.asList(i, wordMap.get(reversed)));
            }

            // Case 2: Word has palindrome prefix, check if reverse of suffix exists
            for (int j = 1; j <= word.length(); j++) {
                if (isPalindrome(word, 0, j - 1)) {
                    String suffix = new StringBuilder(word.substring(j)).reverse().toString();
                    if (wordMap.containsKey(suffix) && wordMap.get(suffix) != i) {
                        result.add(Arrays.asList(wordMap.get(suffix), i));
                    }
                }

                // Case 3: Word has palindrome suffix
                if (isPalindrome(word, j, word.length() - 1)) {
                    String prefix = new StringBuilder(word.substring(0, j)).reverse().toString();
                    if (wordMap.containsKey(prefix) && wordMap.get(prefix) != i) {
                        result.add(Arrays.asList(i, wordMap.get(prefix)));
                    }
                }
            }
        }

        return result;
    }

    private boolean isPalindrome(String s, int left, int right) {
        while (left < right) {
            if (s.charAt(left++) != s.charAt(right--))
                return false;
        }
        return true;
    }

    public static void main(String[] args) {
        PalindromePairs sol = new PalindromePairs();
        System.out.println("['abcd','dcba','lls','s','sssll']: " +
                sol.palindromePairs(new String[] { "abcd", "dcba", "lls", "s", "sssll" }));
    }
}
