package Stack.Easy;

import java.util.*;

/**
 * Problem: Min Stack - LeetCode 155
 *
 * Design a stack that supports push, pop, top, and retrieving the minimum element in constant time.
 *
 * Implement the MinStack class:
 * - MinStack() initializes the stack object
 * - void push(int val) pushes the element val onto the stack
 * - void pop() removes the element on the top of the stack
 * - int top() gets the top element of the stack
 * - int getMin() retrieves the minimum element in the stack
 *
 * All operations must run in O(1) time complexity.
 *
 * Example:
 * Input: ["MinStack", "push", "push", "push", "getMin", "pop", "top", "getMin"]
 *        [[], [2147483646], [2147483646], [2147483647], [], [], [], []]
 * Output: [null, null, null, null, 2147483646, null, 2147483647, 2147483646]
 *
 * @author Interview Prep
 */
public class MinStack {

    private Stack<Integer> stack;
    private Stack<Integer> minStack;

    /**
     * Initialize the stack with a companion min stack
     * Min stack stores minimum value at each level
     */
    public MinStack() {
        stack = new Stack<>();
        minStack = new Stack<>();
    }

    /**
     * Push element onto stack
     * Also update min stack with current minimum
     */
    public void push(int val) {
        stack.push(val);

        if (minStack.isEmpty() || val <= minStack.peek()) {
            minStack.push(val);
        }
    }

    /**
     * Pop element from stack
     * Also pop from min stack if it was the minimum
     */
    public void pop() {
        if (stack.pop().equals(minStack.peek())) {
            minStack.pop();
        }
    }

    /**
     * Get top element
     */
    public int top() {
        return stack.peek();
    }

    /**
     * Get minimum element in constant time
     */
    public int getMin() {
        return minStack.peek();
    }

    /**
     * Test Cases
     */
    public static void main(String[] args) {
        MinStack minStack = new MinStack();

        minStack.push(2147483646);
        minStack.push(2147483646);
        minStack.push(2147483647);

        System.out.println("getMin: " + minStack.getMin()); // 2147483646
        minStack.pop();
        System.out.println("top: " + minStack.top()); // 2147483646
        System.out.println("getMin: " + minStack.getMin()); // 2147483646

        // Test Case 2
        MinStack ms2 = new MinStack();
        ms2.push(-2);
        ms2.push(0);
        ms2.push(-3);

        System.out.println("getMin: " + ms2.getMin()); // -3
        ms2.pop();
        System.out.println("top: " + ms2.top()); // 0
        System.out.println("getMin: " + ms2.getMin()); // -2
    }
}

