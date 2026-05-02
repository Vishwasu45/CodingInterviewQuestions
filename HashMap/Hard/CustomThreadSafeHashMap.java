package HashMap.Hard;

import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/**
 * Problem: Design a Thread-Safe HashMap without using ConcurrentHashMap
 *
 * This is a common interview question that tests knowledge of:
 * - synchronized blocks
 * - ReentrantLock and ReentrantReadWriteLock
 * - Bucket chaining (linked list for collision handling)
 * - Hashing and hash table internals
 *
 * ==================================================================================
 * INTERVIEW APPROACHES (3 Solutions Provided)
 * ==================================================================================
 *
 * 1. SynchronizedHashMap: Uses synchronized blocks
 *    - Simple to implement
 *    - Coarse-grained locking (entire map locked)
 *    - Best for: Low-concurrency scenarios
 *
 * 2. ReadWriteLockHashMap: Uses ReentrantReadWriteLock
 *    - Allows multiple concurrent readers
 *    - Writers get exclusive access
 *    - Best for: Read-heavy workloads
 *
 * 3. StripedLockHashMap: Uses segmented/striped locking
 *    - Fine-grained locking (lock per bucket group)
 *    - Similar to how ConcurrentHashMap works
 *    - Best for: High-concurrency production environments
 *
 * ==================================================================================
 * KEY CONCEPTS TO EXPLAIN IN INTERVIEW
 * ==================================================================================
 *
 * 1. Hash Function: Convert key to array index
 *    - Use key.hashCode() & 0x7FFFFFFF to get positive value
 *    - Modulo with capacity to get bucket index
 *
 * 2. Collision Handling: Bucket Chaining
 *    - Each bucket is a linked list
 *    - New entries added at head
 *    - Search requires linear scan of chain
 *
 * 3. Load Factor & Resizing:
 *    - When size > capacity * loadFactor, resize
 *    - Typically double capacity
 *    - Rehash all entries (expensive operation)
 *
 * 4. Thread Safety Strategies:
 *    - synchronized: Simple but blocks all operations
 *    - ReadWriteLock: Better for read-heavy workloads
 *    - Striped Locks: Best concurrency, most complex
 *
 * @author Interview Prep
 */

// ===================================================================================
// APPROACH 1: Basic Thread-Safe HashMap using synchronized
// ===================================================================================
class SynchronizedHashMap<K, V> {

    /**
     * Node class for bucket chaining
     * Each bucket contains a linked list of nodes for collision handling
     */
    private static class Node<K, V> {
        final K key;
        final int hash;
        V value;
        Node<K, V> next;

        Node(int hash, K key, V value, Node<K, V> next) {
            this.hash = hash;
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    private Node<K, V>[] buckets;
    private int size;
    private int capacity;
    private static final int DEFAULT_CAPACITY = 16;
    private static final float LOAD_FACTOR = 0.75f;

    @SuppressWarnings("unchecked")
    public SynchronizedHashMap() {
        this.capacity = DEFAULT_CAPACITY;
        this.buckets = new Node[capacity];
        this.size = 0;
    }

    /**
     * Hash function: converts key to bucket index
     * Using & 0x7FFFFFFF to ensure positive value
     */
    private int hash(K key) {
        int h = key.hashCode();
        return (h ^ (h >>> 16)) & 0x7FFFFFFF;
    }

    private int getBucketIndex(int hash) {
        return hash % capacity;
    }

    /**
     * Put operation - Thread-safe using synchronized
     * Time Complexity: O(1) average, O(n) worst case for chain traversal
     */
    public synchronized void put(K key, V value) {
        if (key == null) throw new IllegalArgumentException("Key cannot be null");

        // Check if resize needed
        if (size >= capacity * LOAD_FACTOR) {
            resize();
        }

        int hash = hash(key);
        int index = getBucketIndex(hash);
        Node<K, V> current = buckets[index];

        // Check if key exists, update value
        while (current != null) {
            if (current.hash == hash && current.key.equals(key)) {
                current.value = value;
                return;
            }
            current = current.next;
        }

        // Key not found, add new node at head of chain
        buckets[index] = new Node<>(hash, key, value, buckets[index]);
        size++;
    }

    /**
     * Get operation - Thread-safe using synchronized
     * Time Complexity: O(1) average, O(n) worst case for chain traversal
     */
    public synchronized V get(K key) {
        if (key == null) return null;

        int hash = hash(key);
        int index = getBucketIndex(hash);
        Node<K, V> current = buckets[index];

        while (current != null) {
            if (current.hash == hash && current.key.equals(key)) {
                return current.value;
            }
            current = current.next;
        }
        return null;
    }

    /**
     * Remove operation - Thread-safe using synchronized
     */
    public synchronized V remove(K key) {
        if (key == null) return null;

        int hash = hash(key);
        int index = getBucketIndex(hash);
        Node<K, V> current = buckets[index];
        Node<K, V> prev = null;

        while (current != null) {
            if (current.hash == hash && current.key.equals(key)) {
                V value = current.value;
                if (prev == null) {
                    buckets[index] = current.next;
                } else {
                    prev.next = current.next;
                }
                size--;
                return value;
            }
            prev = current;
            current = current.next;
        }
        return null;
    }

    public synchronized boolean containsKey(K key) {
        return get(key) != null;
    }

    public synchronized int size() {
        return size;
    }

    /**
     * Resize the hash table when load factor exceeded
     * Doubles capacity and rehashes all entries
     */
    @SuppressWarnings("unchecked")
    private void resize() {
        int newCapacity = capacity * 2;
        Node<K, V>[] newBuckets = new Node[newCapacity];

        // Rehash all entries
        for (int i = 0; i < capacity; i++) {
            Node<K, V> current = buckets[i];
            while (current != null) {
                Node<K, V> next = current.next;
                int newIndex = current.hash % newCapacity;
                current.next = newBuckets[newIndex];
                newBuckets[newIndex] = current;
                current = next;
            }
        }

        buckets = newBuckets;
        capacity = newCapacity;
    }
}

// ===================================================================================
// APPROACH 2: Thread-Safe HashMap using ReentrantReadWriteLock
// ===================================================================================
/**
 * Better for read-heavy workloads
 * - Multiple threads can read simultaneously
 * - Writers get exclusive access
 */
class ReadWriteLockHashMap<K, V> {

    private static class Node<K, V> {
        final K key;
        final int hash;
        V value;
        Node<K, V> next;

        Node(int hash, K key, V value, Node<K, V> next) {
            this.hash = hash;
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    private Node<K, V>[] buckets;
    private int size;
    private int capacity;
    private static final int DEFAULT_CAPACITY = 16;
    private static final float LOAD_FACTOR = 0.75f;

    // ReadWriteLock for better read concurrency
    private final ReentrantReadWriteLock lock = new ReentrantReadWriteLock();
    private final ReentrantReadWriteLock.ReadLock readLock = lock.readLock();
    private final ReentrantReadWriteLock.WriteLock writeLock = lock.writeLock();

    @SuppressWarnings("unchecked")
    public ReadWriteLockHashMap() {
        this.capacity = DEFAULT_CAPACITY;
        this.buckets = new Node[capacity];
        this.size = 0;
    }

    private int hash(K key) {
        int h = key.hashCode();
        return (h ^ (h >>> 16)) & 0x7FFFFFFF;
    }

    private int getBucketIndex(int hash) {
        return hash % capacity;
    }

    /**
     * Get with read lock - multiple threads can read simultaneously
     */
    public V get(K key) {
        if (key == null) return null;

        readLock.lock();
        try {
            int hash = hash(key);
            int index = getBucketIndex(hash);
            Node<K, V> current = buckets[index];

            while (current != null) {
                if (current.hash == hash && current.key.equals(key)) {
                    return current.value;
                }
                current = current.next;
            }
            return null;
        } finally {
            readLock.unlock();
        }
    }

    /**
     * Put with write lock - exclusive access
     */
    public void put(K key, V value) {
        if (key == null) throw new IllegalArgumentException("Key cannot be null");

        writeLock.lock();
        try {
            if (size >= capacity * LOAD_FACTOR) {
                resize();
            }

            int hash = hash(key);
            int index = getBucketIndex(hash);
            Node<K, V> current = buckets[index];

            while (current != null) {
                if (current.hash == hash && current.key.equals(key)) {
                    current.value = value;
                    return;
                }
                current = current.next;
            }

            buckets[index] = new Node<>(hash, key, value, buckets[index]);
            size++;
        } finally {
            writeLock.unlock();
        }
    }

    public V remove(K key) {
        if (key == null) return null;

        writeLock.lock();
        try {
            int hash = hash(key);
            int index = getBucketIndex(hash);
            Node<K, V> current = buckets[index];
            Node<K, V> prev = null;

            while (current != null) {
                if (current.hash == hash && current.key.equals(key)) {
                    V value = current.value;
                    if (prev == null) {
                        buckets[index] = current.next;
                    } else {
                        prev.next = current.next;
                    }
                    size--;
                    return value;
                }
                prev = current;
                current = current.next;
            }
            return null;
        } finally {
            writeLock.unlock();
        }
    }

    public boolean containsKey(K key) {
        return get(key) != null;
    }

    public int size() {
        readLock.lock();
        try {
            return size;
        } finally {
            readLock.unlock();
        }
    }

    @SuppressWarnings("unchecked")
    private void resize() {
        int newCapacity = capacity * 2;
        Node<K, V>[] newBuckets = new Node[newCapacity];

        for (int i = 0; i < capacity; i++) {
            Node<K, V> current = buckets[i];
            while (current != null) {
                Node<K, V> next = current.next;
                int newIndex = current.hash % newCapacity;
                current.next = newBuckets[newIndex];
                newBuckets[newIndex] = current;
                current = next;
            }
        }

        buckets = newBuckets;
        capacity = newCapacity;
    }
}

// ===================================================================================
// APPROACH 3: Thread-Safe HashMap using Striped/Segmented Locks (ConcurrentHashMap style)
// ===================================================================================
/**
 * Best for high-concurrency scenarios
 * - Fine-grained locking: different buckets can be accessed concurrently
 * - Similar to how ConcurrentHashMap achieves high throughput
 */
class StripedLockHashMap<K, V> {

    private static class Node<K, V> {
        final K key;
        final int hash;
        volatile V value;  // volatile for visibility
        volatile Node<K, V> next;

        Node(int hash, K key, V value, Node<K, V> next) {
            this.hash = hash;
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    private volatile Node<K, V>[] buckets;
    private volatile int size;
    private int capacity;
    private final int numLocks;
    private final ReentrantLock[] locks;
    private static final int DEFAULT_CAPACITY = 16;
    private static final int DEFAULT_NUM_LOCKS = 16;
    private static final float LOAD_FACTOR = 0.75f;

    @SuppressWarnings("unchecked")
    public StripedLockHashMap() {
        this(DEFAULT_CAPACITY, DEFAULT_NUM_LOCKS);
    }

    @SuppressWarnings("unchecked")
    public StripedLockHashMap(int capacity, int numLocks) {
        this.capacity = capacity;
        this.numLocks = numLocks;
        this.buckets = new Node[capacity];
        this.locks = new ReentrantLock[numLocks];
        for (int i = 0; i < numLocks; i++) {
            locks[i] = new ReentrantLock();
        }
    }

    private int hash(K key) {
        int h = key.hashCode();
        return (h ^ (h >>> 16)) & 0x7FFFFFFF;
    }

    private int getBucketIndex(int hash) {
        return hash % capacity;
    }

    /**
     * Get lock for a specific bucket
     * Multiple buckets may share the same lock
     */
    private ReentrantLock getLock(int bucketIndex) {
        return locks[bucketIndex % numLocks];
    }

    /**
     * Get operation - only locks the specific bucket's stripe
     */
    public V get(K key) {
        if (key == null) return null;

        int hash = hash(key);
        int index = getBucketIndex(hash);
        ReentrantLock lock = getLock(index);

        lock.lock();
        try {
            Node<K, V> current = buckets[index];
            while (current != null) {
                if (current.hash == hash && current.key.equals(key)) {
                    return current.value;
                }
                current = current.next;
            }
            return null;
        } finally {
            lock.unlock();
        }
    }

    /**
     * Put operation - only locks the specific bucket's stripe
     * Different threads can put to different buckets concurrently!
     */
    public void put(K key, V value) {
        if (key == null) throw new IllegalArgumentException("Key cannot be null");

        int hash = hash(key);
        int index = getBucketIndex(hash);
        ReentrantLock lock = getLock(index);

        lock.lock();
        try {
            // Check if resize needed (simplified - full impl would need global lock)
            Node<K, V> current = buckets[index];

            while (current != null) {
                if (current.hash == hash && current.key.equals(key)) {
                    current.value = value;
                    return;
                }
                current = current.next;
            }

            buckets[index] = new Node<>(hash, key, value, buckets[index]);
            size++;  // Not perfectly thread-safe, but close enough for demo
        } finally {
            lock.unlock();
        }
    }

    public V remove(K key) {
        if (key == null) return null;

        int hash = hash(key);
        int index = getBucketIndex(hash);
        ReentrantLock lock = getLock(index);

        lock.lock();
        try {
            Node<K, V> current = buckets[index];
            Node<K, V> prev = null;

            while (current != null) {
                if (current.hash == hash && current.key.equals(key)) {
                    V value = current.value;
                    if (prev == null) {
                        buckets[index] = current.next;
                    } else {
                        prev.next = current.next;
                    }
                    size--;
                    return value;
                }
                prev = current;
                current = current.next;
            }
            return null;
        } finally {
            lock.unlock();
        }
    }

    public boolean containsKey(K key) {
        return get(key) != null;
    }

    public int size() {
        return size;  // Approximate, good enough for most use cases
    }
}

// ===================================================================================
// MAIN CLASS with Test Cases
// ===================================================================================
public class CustomThreadSafeHashMap {

    public static void main(String[] args) {
        System.out.println("=== Testing SynchronizedHashMap ===");
        testSynchronizedHashMap();

        System.out.println("\n=== Testing ReadWriteLockHashMap ===");
        testReadWriteLockHashMap();

        System.out.println("\n=== Testing StripedLockHashMap ===");
        testStripedLockHashMap();

        System.out.println("\n=== Concurrent Access Test ===");
        testConcurrentAccess();
    }

    private static void testSynchronizedHashMap() {
        SynchronizedHashMap<String, Integer> map = new SynchronizedHashMap<>();

        map.put("one", 1);
        map.put("two", 2);
        map.put("three", 3);

        System.out.println("get('one'): " + map.get("one"));      // 1
        System.out.println("get('two'): " + map.get("two"));      // 2
        System.out.println("size: " + map.size());                 // 3

        map.put("one", 100);  // Update
        System.out.println("get('one') after update: " + map.get("one")); // 100

        map.remove("two");
        System.out.println("get('two') after remove: " + map.get("two")); // null
        System.out.println("size after remove: " + map.size());            // 2
    }

    private static void testReadWriteLockHashMap() {
        ReadWriteLockHashMap<String, Integer> map = new ReadWriteLockHashMap<>();

        map.put("apple", 10);
        map.put("banana", 20);
        map.put("cherry", 30);

        System.out.println("get('apple'): " + map.get("apple"));   // 10
        System.out.println("containsKey('banana'): " + map.containsKey("banana")); // true
        System.out.println("containsKey('grape'): " + map.containsKey("grape"));   // false
    }

    private static void testStripedLockHashMap() {
        StripedLockHashMap<Integer, String> map = new StripedLockHashMap<>();

        for (int i = 0; i < 20; i++) {
            map.put(i, "value" + i);
        }

        System.out.println("get(5): " + map.get(5));    // value5
        System.out.println("get(15): " + map.get(15));  // value15
        System.out.println("size: " + map.size());       // 20
    }

    /**
     * Test concurrent access with multiple threads
     */
    private static void testConcurrentAccess() {
        StripedLockHashMap<Integer, Integer> map = new StripedLockHashMap<>(64, 16);
        int numThreads = 4;
        int operationsPerThread = 1000;

        Thread[] threads = new Thread[numThreads];

        for (int t = 0; t < numThreads; t++) {
            final int threadId = t;
            threads[t] = new Thread(() -> {
                for (int i = 0; i < operationsPerThread; i++) {
                    int key = threadId * operationsPerThread + i;
                    map.put(key, key * 2);
                    map.get(key);
                }
            });
        }

        long startTime = System.currentTimeMillis();

        for (Thread thread : threads) {
            thread.start();
        }

        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        long endTime = System.currentTimeMillis();

        System.out.println("Concurrent test completed!");
        System.out.println("Total operations: " + (numThreads * operationsPerThread * 2));
        System.out.println("Time taken: " + (endTime - startTime) + "ms");
        System.out.println("Final size: " + map.size());
    }
}

/*
==================================================================================
INTERVIEW DISCUSSION POINTS
==================================================================================

1. Why not just use Collections.synchronizedMap()?
   - It uses coarse-grained locking on entire map
   - Poor performance under high concurrency
   - Iterators are not thread-safe

2. Why not use ConcurrentHashMap?
   - The question specifically asks you NOT to use it
   - Shows understanding of underlying concepts
   - Real implementations should use ConcurrentHashMap

3. Trade-offs between approaches:

   | Approach        | Read Performance | Write Performance | Complexity | Best For              |
   |-----------------|------------------|-------------------|------------|-----------------------|
   | synchronized    | Poor             | Poor              | Low        | Simple, low-concurrency|
   | ReadWriteLock   | Good             | Poor              | Medium     | Read-heavy workloads  |
   | Striped Locks   | Good             | Good              | High       | High-concurrency      |

4. Why is the size field not perfectly accurate in StripedLockHashMap?
   - We'd need to lock all stripes or use AtomicInteger
   - For approximate size, the current approach is acceptable
   - ConcurrentHashMap uses a clever counting mechanism

5. What about resizing in StripedLockHashMap?
   - Full implementation would need to lock all stripes during resize
   - Or use copy-on-write approach
   - This is complex and often asked as follow-up

==================================================================================
*/

