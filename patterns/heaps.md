# Heaps & Top-K

---

!!! quip "Commentary"
    A heap is a tree that's only sorted enough to know who's in charge. Like most org charts.

## Signals

- "K-th largest / smallest", "top K", "K closest"
- "Merge K sorted ..."
- "Running median", "median of a stream"
- "Always process the smallest/cheapest/earliest next" (scheduling, Dijkstra)
- A greedy step that repeatedly needs the current min or max

## Mental model

> A heap gives you the min (or max) in O(1) and updates in O(log n). For **top K largest**, keep a **min-heap of size K**: the root is the weakest member of your top K and the first one evicted.

| Want | Heap | Size | Complexity |
|---|---|---|---|
| K largest | **min**-heap | K | O(n log k) |
| K smallest | **max**-heap | K | O(n log k) |
| Median | max-heap (low half) + min-heap (high half) | n | O(log n) per insert |

---

## Templates

### 1. K-th largest (min-heap of size k)

```java
public int findKthLargest(int[] nums, int k) {
    PriorityQueue<Integer> pq = new PriorityQueue<>();
    for (int x : nums) {
        pq.offer(x);
        if (pq.size() > k) pq.poll();     // evict the smallest
    }
    return pq.peek();
}
```

### 2. K closest points

```java
public int[][] kClosest(int[][] points, int k) {
    // max-heap by distance; evict the farthest
    PriorityQueue<int[]> pq = new PriorityQueue<>(
        (a, b) -> Integer.compare(b[0]*b[0] + b[1]*b[1], a[0]*a[0] + a[1]*a[1]));
    for (int[] p : points) {
        pq.offer(p);
        if (pq.size() > k) pq.poll();
    }
    return pq.toArray(new int[0][]);
}
```

### 3. Two heaps: median of a stream

```java
class MedianFinder {
    private final PriorityQueue<Integer> low = new PriorityQueue<>(Collections.reverseOrder()); // max-heap
    private final PriorityQueue<Integer> high = new PriorityQueue<>();                          // min-heap

    public void addNum(int x) {
        low.offer(x);
        high.offer(low.poll());                 // keep every low <= every high
        if (high.size() > low.size()) low.offer(high.poll());   // low may hold 1 extra
    }
    public double findMedian() {
        return low.size() > high.size() ? low.peek() : (low.peek() + (long) high.peek()) / 2.0;
    }
}
```

### 4. K-way merge (smallest from many sorted sources)

```java
// Kth smallest in sorted matrix / smallest range / merge k lists:
// push the first element of each source as {value, sourceIndex, elementIndex}
PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
for (int r = 0; r < n; r++) pq.offer(new int[]{matrix[r][0], r, 0});
for (int i = 0; i < k - 1; i++) {
    int[] cur = pq.poll();
    if (cur[2] + 1 < n) pq.offer(new int[]{matrix[cur[1]][cur[2] + 1], cur[1], cur[2] + 1});
}
int kth = pq.peek()[0];
```

### 5. Greedy scheduling with a heap (Task Scheduler / Reorganize String)

```java
// Reorganize String: no two adjacent chars equal
public String reorganizeString(String s) {
    int[] cnt = new int[26];
    for (char c : s.toCharArray()) cnt[c - 'a']++;
    PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> b[1] - a[1]); // most frequent first
    for (int i = 0; i < 26; i++) if (cnt[i] > 0) pq.offer(new int[]{i, cnt[i]});
    StringBuilder sb = new StringBuilder();
    int[] held = null;                           // the char used last step, cooling down
    while (!pq.isEmpty()) {
        int[] cur = pq.poll();
        sb.append((char) ('a' + cur[0]));
        cur[1]--;
        if (held != null && held[1] > 0) pq.offer(held);
        held = cur;
    }
    return sb.length() == s.length() ? sb.toString() : "";
}
```

---

## Heap vs sort vs quickselect: what to say in interviews

| Approach | Time | Space | When |
|---|---|---|---|
| Sort | O(n log n) | O(1)–O(n) | Simple, fine for one-off queries |
| Heap of size k | O(n log k) | O(k) | k ≪ n, or **streaming** data |
| Quickselect | O(n) avg | O(1) | One-off query, array fits in memory |
| Bucket sort | O(n) | O(n) | Frequencies (bounded by n) |

---

## Traps

!!! warning "Trap"
    - Java's `PriorityQueue` is a **min**-heap. For a max-heap use `Collections.reverseOrder()`.
    - `pq.remove(obj)` is O(n). For lazy deletion, keep a "to-delete" map and skip stale entries on `poll`.
    - Mutating an object's priority field after inserting it breaks the heap. Remove it and re-insert it instead.
    - Median with two `int`s: `(a + b) / 2.0` can overflow, so cast to `long` first.

---

## Problem ladder

### 🟢 Warm-up
- [Kth Largest Element in a Stream](https://leetcode.com/problems/kth-largest-element-in-a-stream/)
- [Last Stone Weight](https://leetcode.com/problems/last-stone-weight/)
- [Relative Ranks](https://leetcode.com/problems/relative-ranks/)

### 🟡 Core
- [Kth Largest Element in an Array](https://leetcode.com/problems/kth-largest-element-in-an-array/)
- [K Closest Points to Origin](https://leetcode.com/problems/k-closest-points-to-origin/)
- [Top K Frequent Words](https://leetcode.com/problems/top-k-frequent-words/): tricky comparator
- [Task Scheduler](https://leetcode.com/problems/task-scheduler/)
- [Reorganize String](https://leetcode.com/problems/reorganize-string/)
- [Kth Smallest Element in a Sorted Matrix](https://leetcode.com/problems/kth-smallest-element-in-a-sorted-matrix/)
- [Design Twitter](https://leetcode.com/problems/design-twitter/)
- [Single-Threaded CPU](https://leetcode.com/problems/single-threaded-cpu/)
- [Find K Pairs with Smallest Sums](https://leetcode.com/problems/find-k-pairs-with-smallest-sums/)

### 🔴 Stretch
- [Find Median from Data Stream](https://leetcode.com/problems/find-median-from-data-stream/)
- [Merge k Sorted Lists](https://leetcode.com/problems/merge-k-sorted-lists/)
- [Smallest Range Covering Elements from K Lists](https://leetcode.com/problems/smallest-range-covering-elements-from-k-lists/)
- [IPO](https://leetcode.com/problems/ipo/): two heaps, greedy
- [Sliding Window Median](https://leetcode.com/problems/sliding-window-median/)
- [Minimum Cost to Hire K Workers](https://leetcode.com/problems/minimum-cost-to-hire-k-workers/)

!!! quip "Before you go"
    Two heaps for a running median: one for the pessimists, one for the optimists, and the median is whoever is standing in the doorway.
