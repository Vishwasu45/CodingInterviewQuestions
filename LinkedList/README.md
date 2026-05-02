# LinkedList Problems

This section covers LinkedList problems commonly asked in coding interviews.

## Overview

LinkedLists are essential for understanding:
- Pointer manipulation and node traversal
- In-place modifications without extra space
- Two-pointer techniques
- Dynamic memory management

## Problem Classification

### Easy Problems (4 problems)
| # | Problem | Difficulty | Key Concepts | Time | Space |
|---|---------|-----------|--------------|------|-------|
| 1 | Reverse Linked List | Easy | Pointer Manipulation | O(n) | O(1) |
| 2 | Middle of Linked List | Easy | Slow/Fast Pointers | O(n) | O(1) |
| 3 | Merge Two Sorted Lists | Easy | Two Pointers | O(n+m) | O(1) |
| 4 | Palindrome Linked List | Easy | Reverse, Pointers | O(n) | O(1) |
| 5 | Linked List Cycle | Easy | Floyd's Algorithm | O(n) | O(1) |

**Key Learnings**:
- Reversing linked list (iterative)
- Slow and fast pointer technique
- Merging sorted lists
- Cycle detection algorithm

### Medium Problems (3 problems)
| # | Problem | Difficulty | Key Concepts | Time | Space |
|---|---------|-----------|--------------|------|-------|
| 1 | Remove Nth Node From End | Medium | Two Pointers, Length | O(n) | O(1) |
| 2 | Reorder List | Medium | Reverse, Merge | O(n) | O(1) |
| 3 | Odd Even Linked List | Medium | Partition, Pointers | O(n) | O(1) |

**Key Learnings**:
- One/two pass approaches
- In-place modifications
- Finding midpoint and manipulation
- Partitioning lists

### Hard Problems (2 problems)
| # | Problem | Difficulty | Key Concepts | Time | Space |
|---|---------|-----------|--------------|------|-------|
| 1 | Reverse Nodes in k-Group | Hard | Recursion, Reversal | O(n) | O(n/k) |
| 2 | Merge k Sorted Lists | Hard | Divide & Conquer, Heap | O(n log k) | O(log k) |

**Key Learnings**:
- Group-based reversal
- Merging multiple lists
- Divide and conquer approach

## Interview Tips

1. **Dummy Node**: Always use dummy node to handle edge cases
2. **Slow/Fast Pointers**: Perfect for finding middle and cycle detection
3. **In-place Modification**: Optimize space complexity to O(1)
4. **Reversal**: Master both recursive and iterative approaches
5. **Two Pointers**: Can solve many LinkedList problems efficiently

## Common Patterns

### Pattern 1: Reverse Linked List
```java
ListNode prev = null;
ListNode current = head;
while (current != null) {
    ListNode next = current.next;
    current.next = prev;
    prev = current;
    current = next;
}
return prev;
```

### Pattern 2: Slow and Fast Pointers
```java
ListNode slow = head;
ListNode fast = head.next;
while (fast != null && fast.next != null) {
    slow = slow.next;
    fast = fast.next.next;
}
// slow is now at middle
```

### Pattern 3: Two Pointer Merge
```java
ListNode dummy = new ListNode(0);
ListNode current = dummy;
while (l1 != null && l2 != null) {
    if (l1.val <= l2.val) {
        current.next = l1;
        l1 = l1.next;
    } else {
        current.next = l2;
        l2 = l2.next;
    }
    current = current.next;
}
current.next = l1 != null ? l1 : l2;
return dummy.next;
```

### Pattern 4: Remove Node
```java
ListNode dummy = new ListNode(0);
dummy.next = head;
ListNode prev = dummy;
while (prev.next != null) {
    if (/* condition */) {
        prev.next = prev.next.next;
    } else {
        prev = prev.next;
    }
}
return dummy.next;
```

## Must-Know Concepts

- [ ] Node structure and pointer manipulation
- [ ] Dummy node technique
- [ ] Slow and fast pointer pattern
- [ ] Iterative and recursive reversal
- [ ] Cycle detection (Floyd's algorithm)
- [ ] Finding middle (slow-fast pointers)
- [ ] Merging linked lists
- [ ] K-group reversal
- [ ] Partitioning and reordering

## Edge Cases to Handle

- Single node
- Two nodes
- Empty list
- Cycles in list
- All nodes need modification
- Alternating node selection

## Related Problems

- Copy List with Random Pointer
- Rotate List
- Swap Nodes in Pairs
- Intersection of Two Linked Lists
- Add Two Numbers
- Design Linked List

## Complexity Analysis

| Operation | Time | Space |
|-----------|------|-------|
| Traversal | O(n) | O(1) |
| Reversal | O(n) | O(1) or O(n) |
| Search | O(n) | O(1) |
| Insert at Head | O(1) | O(1) |
| Insert at Tail | O(n) | O(1) |
| Delete | O(n) | O(1) |

## Practice Strategy

1. **Start with basic reversal** - Most fundamental operation
2. **Master slow/fast pointer** - Used in many problems
3. **Practice dummy node** - Eliminates edge case handling
4. **Try in-place modifications** - Optimize space complexity
5. **Combine techniques** - Mix reversal with other operations

---

Last Updated: February 2026

