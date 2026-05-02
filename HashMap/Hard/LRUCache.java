package HashMap.Hard;

import java.util.*;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Problem: LRU Cache - LeetCode 146 (Walmart Favorite!)
 *
 * Design a data structure that follows the constraints of a Least Recently Used (LRU) cache.
 *
 * Implement the LRUCache class:
 * - LRUCache(int capacity) Initialize the LRU cache with positive size capacity.
 * - int get(int key) Return the value of the key if the key exists, otherwise return -1.
 * - void put(int key, int value) Update the value of the key if the key exists.
 *   Otherwise, add the key-value pair to the cache. If the number of keys exceeds capacity,
 *   evict the least recently used key.
 *
 * Both get and put must run in O(1) time complexity.
 *
 * IMPORTANT: Must implement using HashMap + Doubly Linked List (not LinkedHashMap!)
 *
 * Example:
 * Input: ["LRUCache", "put", "put", "get", "put", "get", "put", "get", "get", "get"]
 *        [[2], [1, 1], [2, 2], [1], [3, 3], [2], [4, 4], [1], [3], [4]]
 * Output: [null, null, null, 1, null, -1, null, -1, 3, 4]
 *
 * ==================================================================================
 * WHY HashMap + Doubly Linked List?
 * ==================================================================================
 *
 * 1. HashMap: Provides O(1) access to any cache entry by key
 * 2. Doubly Linked List: Provides O(1) insertion/deletion for maintaining access order
 *    - Head = Most Recently Used (MRU)
 *    - Tail = Least Recently Used (LRU)
 *
 * Alternative: LinkedHashMap with accessOrder=true, but interviewers want you to
 * implement the underlying mechanism manually!
 *
 * ==================================================================================
 * INTERVIEW FOLLOW-UP: Thread Safety for High-Concurrency
 * ==================================================================================
 *
 * Approach 1: Simple synchronized (Low Concurrency)
 * - Add synchronized to get() and put() methods
 * - Simple but blocks all threads on every operation
 *
 * Approach 2: ReentrantReadWriteLock (Medium Concurrency)
 * - Allows multiple readers OR one writer
 * - Better for read-heavy workloads
 * - See ThreadSafeLRUCache class below
 *
 * Approach 3: Segmented Locking (High Concurrency - Production Grade)
 * - Divide cache into segments, each with its own lock
 * - Similar to ConcurrentHashMap's approach
 * - See HighConcurrencyLRUCache class below
 *
 * @author Interview Prep
 */
public class LRUCache {

    private class Node {
        int key;
        int value;
        Node prev;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private Map<Integer, Node> map;
    private Node head;
    private Node tail;
    private int capacity;

    /**
     * Initialize LRU Cache
     * Uses HashMap for O(1) access and Doubly Linked List for O(1) removal
     */
    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.map = new HashMap<>();

        // Create dummy head and tail for easier operations
        this.head = new Node(-1, -1);
        this.tail = new Node(-1, -1);
        head.next = tail;
        tail.prev = head;
    }

    /**
     * Get value by key
     * Time Complexity: O(1)
     */
    public int get(int key) {
        if (!map.containsKey(key)) {
            return -1;
        }

        Node node = map.get(key);
        moveToHead(node);
        return node.value;
    }

    /**
     * Put key-value pair
     * Time Complexity: O(1)
     */
    public void put(int key, int value) {
        if (map.containsKey(key)) {
            Node node = map.get(key);
            node.value = value;
            moveToHead(node);
        } else {
            if (map.size() == capacity) {
                // Remove least recently used (rightmost before tail)
                Node lru = tail.prev;
                removeNode(lru);
                map.remove(lru.key);
            }

            Node newNode = new Node(key, value);
            map.put(key, newNode);
            addToHead(newNode);
        }
    }

    /**
     * Move node to head (most recently used)
     */
    private void moveToHead(Node node) {
        removeNode(node);
        addToHead(node);
    }

    /**
     * Add node after head
     */
    private void addToHead(Node node) {
        node.prev = head;
        node.next = head.next;
        head.next.prev = node;
        head.next = node;
    }

    /**
     * Remove node from its position
     */
    private void removeNode(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    /**
     * Test Cases
     */
    public static void main(String[] args) {
        System.out.println("=== Basic LRU Cache Test ===");
        LRUCache cache = new LRUCache(2);

        cache.put(1, 1);
        cache.put(2, 2);
        System.out.println("get(1): " + cache.get(1)); // 1

        cache.put(3, 3); // Evicts key 2
        System.out.println("get(2): " + cache.get(2)); // -1

        cache.put(4, 4); // Evicts key 1
        System.out.println("get(1): " + cache.get(1)); // -1
        System.out.println("get(3): " + cache.get(3)); // 3
        System.out.println("get(4): " + cache.get(4)); // 4

        System.out.println("\n=== Thread-Safe LRU Cache Test ===");
        ThreadSafeLRUCache tsCache = new ThreadSafeLRUCache(2);
        tsCache.put(1, 100);
        tsCache.put(2, 200);
        System.out.println("Thread-safe get(1): " + tsCache.get(1)); // 100

        System.out.println("\n=== High Concurrency LRU Cache Test ===");
        HighConcurrencyLRUCache hcCache = new HighConcurrencyLRUCache(100, 16);
        hcCache.put(1, 1000);
        hcCache.put(2, 2000);
        System.out.println("High-concurrency get(1): " + hcCache.get(1)); // 1000
    }
}

/**
 * ==================================================================================
 * THREAD-SAFE LRU CACHE using ReentrantReadWriteLock
 * ==================================================================================
 *
 * Best for: Read-heavy workloads with moderate concurrency
 *
 * Trade-offs:
 * - Multiple readers can access simultaneously (good for cache reads)
 * - Writers get exclusive access
 * - Note: get() also needs write lock because it modifies the linked list order!
 */
class ThreadSafeLRUCache {

    private class Node {
        int key, value;
        Node prev, next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private final Map<Integer, Node> map;
    private final Node head, tail;
    private final int capacity;
    private final ReentrantReadWriteLock lock = new ReentrantReadWriteLock();
    private final ReentrantReadWriteLock.WriteLock writeLock = lock.writeLock();

    public ThreadSafeLRUCache(int capacity) {
        this.capacity = capacity;
        this.map = new HashMap<>();
        this.head = new Node(-1, -1);
        this.tail = new Node(-1, -1);
        head.next = tail;
        tail.prev = head;
    }

    /**
     * Get value - requires write lock because it modifies access order!
     * This is a key insight for interviews.
     */
    public int get(int key) {
        writeLock.lock();
        try {
            if (!map.containsKey(key)) {
                return -1;
            }
            Node node = map.get(key);
            moveToHead(node);
            return node.value;
        } finally {
            writeLock.unlock();
        }
    }

    public void put(int key, int value) {
        writeLock.lock();
        try {
            if (map.containsKey(key)) {
                Node node = map.get(key);
                node.value = value;
                moveToHead(node);
            } else {
                if (map.size() == capacity) {
                    Node lru = tail.prev;
                    removeNode(lru);
                    map.remove(lru.key);
                }
                Node newNode = new Node(key, value);
                map.put(key, newNode);
                addToHead(newNode);
            }
        } finally {
            writeLock.unlock();
        }
    }

    private void moveToHead(Node node) {
        removeNode(node);
        addToHead(node);
    }

    private void addToHead(Node node) {
        node.prev = head;
        node.next = head.next;
        head.next.prev = node;
        head.next = node;
    }

    private void removeNode(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }
}

/**
 * ==================================================================================
 * HIGH CONCURRENCY LRU CACHE using Segmented Locking
 * ==================================================================================
 *
 * Best for: High-concurrency production environments (like at Walmart!)
 *
 * Design:
 * - Divides cache into segments (like ConcurrentHashMap)
 * - Each segment has its own lock and LRU structure
 * - Different keys in different segments can be accessed concurrently
 *
 * Trade-offs:
 * - More complex implementation
 * - Higher memory overhead
 * - LRU ordering is approximate (per-segment, not global)
 * - Best for caches where strict LRU isn't critical
 */
class HighConcurrencyLRUCache {

    private final int numSegments;
    private final Segment[] segments;

    private class Node {
        int key, value;
        Node prev, next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private class Segment {
        private final Map<Integer, Node> map = new HashMap<>();
        private final Node head = new Node(-1, -1);
        private final Node tail = new Node(-1, -1);
        private final int segmentCapacity;
        private final ReentrantLock lock = new ReentrantLock();

        Segment(int segmentCapacity) {
            this.segmentCapacity = segmentCapacity;
            head.next = tail;
            tail.prev = head;
        }

        int get(int key) {
            lock.lock();
            try {
                if (!map.containsKey(key)) return -1;
                Node node = map.get(key);
                moveToHead(node);
                return node.value;
            } finally {
                lock.unlock();
            }
        }

        void put(int key, int value) {
            lock.lock();
            try {
                if (map.containsKey(key)) {
                    Node node = map.get(key);
                    node.value = value;
                    moveToHead(node);
                } else {
                    if (map.size() >= segmentCapacity) {
                        Node lru = tail.prev;
                        removeNode(lru);
                        map.remove(lru.key);
                    }
                    Node newNode = new Node(key, value);
                    map.put(key, newNode);
                    addToHead(newNode);
                }
            } finally {
                lock.unlock();
            }
        }

        private void moveToHead(Node node) {
            removeNode(node);
            addToHead(node);
        }

        private void addToHead(Node node) {
            node.prev = head;
            node.next = head.next;
            head.next.prev = node;
            head.next = node;
        }

        private void removeNode(Node node) {
            node.prev.next = node.next;
            node.next.prev = node.prev;
        }
    }

    /**
     * @param totalCapacity Total cache capacity
     * @param numSegments Number of segments (should be power of 2 for efficient hashing)
     */
    public HighConcurrencyLRUCache(int totalCapacity, int numSegments) {
        this.numSegments = numSegments;
        this.segments = new Segment[numSegments];
        int segmentCapacity = Math.max(1, totalCapacity / numSegments);
        for (int i = 0; i < numSegments; i++) {
            segments[i] = new Segment(segmentCapacity);
        }
    }

    private int getSegmentIndex(int key) {
        return (key & 0x7FFFFFFF) % numSegments;
    }

    public int get(int key) {
        return segments[getSegmentIndex(key)].get(key);
    }

    public void put(int key, int value) {
        segments[getSegmentIndex(key)].put(key, value);
    }
}
