package String.Medium;

import java.util.*;

/**
 * Problem: Simplify Path - LeetCode 71
 * 
 * Convert Unix-style file path to simplified canonical path.
 * 
 * Time: O(n), Space: O(n)
 */
public class SimplifyPath {

    public String simplifyPath(String path) {
        Deque<String> stack = new ArrayDeque<>();
        String[] parts = path.split("/");

        for (String part : parts) {
            if (part.equals("..")) {
                if (!stack.isEmpty())
                    stack.pop();
            } else if (!part.isEmpty() && !part.equals(".")) {
                stack.push(part);
            }
        }

        if (stack.isEmpty())
            return "/";

        StringBuilder result = new StringBuilder();
        while (!stack.isEmpty()) {
            result.insert(0, "/" + stack.pop());
        }

        return result.toString();
    }

    public static void main(String[] args) {
        SimplifyPath sol = new SimplifyPath();
        System.out.println("'/home/': " + sol.simplifyPath("/home/")); // "/home"
        System.out.println("'/../': " + sol.simplifyPath("/../")); // "/"
        System.out.println("'/home//foo/': " + sol.simplifyPath("/home//foo/")); // "/home/foo"
        System.out.println("'/a/./b/../../c/': " + sol.simplifyPath("/a/./b/../../c/")); // "/c"
    }
}
