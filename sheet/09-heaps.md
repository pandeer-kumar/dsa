# 9 · Heaps & Top-K

A heap gives you the smallest (or largest) element in O(1) and insert/remove in O(log n). Signals: **"k-th largest", "top k", "closest k", "merge k sorted", "running median", "always process the cheapest next"**.

Theory and templates: [Heaps pattern](../patterns/heaps.md)

<span data-sheet-page></span>

!!! tip "The counter-intuitive rule"
    To keep the **k largest**, use a **min**-heap of size k: the smallest of your top-k sits on top, ready to be evicted. Java: `new PriorityQueue<>()` is a min-heap; `new PriorityQueue<>(Collections.reverseOrder())` is a max-heap.

---

### 1. Kth Largest Element in a Stream

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="hp:kth-largest-stream" disabled> Done</label>
[LeetCode 703 ↗](https://leetcode.com/problems/kth-largest-element-in-a-stream/) <span class="tag">🟢 Easy</span> <span class="tag">min-heap of size k</span>
</div>

**Problem.** A class that receives numbers one at a time and returns the current k-th largest after each `add`.

??? question "Hint 1"
    You never need the numbers below the k-th largest again.

??? question "Hint 2"
    Keep exactly the k largest in a min-heap. Its top is the answer.

??? tip "Approach"
    `add`: offer, then poll if size > k. O(log k) per add, O(k) memory, whatever the stream length.

??? success "Java solution · O(log k) per add"
    ```java title="KthLargest.java"
    class KthLargest {
        private final PriorityQueue<Integer> heap = new PriorityQueue<>();
        private final int k;
        public KthLargest(int k, int[] nums) {
            this.k = k;
            for (int x : nums) add(x);
        }
        public int add(int val) {
            heap.offer(val);
            if (heap.size() > k) heap.poll();
            return heap.peek();
        }
    }
    ```

---

### 2. Last Stone Weight

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="hp:last-stone" disabled> Done</label>
[LeetCode 1046 ↗](https://leetcode.com/problems/last-stone-weight/) <span class="tag">🟢 Easy</span> <span class="tag">max-heap simulation</span>
</div>

**Problem.** Repeatedly smash the two heaviest stones; if they differ, the difference goes back. Return the last stone's weight (0 if none).

??? question "Hint 1"
    You always need the two largest of a changing collection.

??? question "Hint 2"
    Max-heap: poll two, push the difference if non-zero.

??? tip "Approach"
    Straight simulation; the heap makes each round O(log n).

??? success "Java solution · O(n log n) time"
    ```java title="LastStoneWeight.java"
    class Solution {
        public int lastStoneWeight(int[] stones) {
            PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
            for (int s : stones) pq.offer(s);
            while (pq.size() > 1) {
                int a = pq.poll(), b = pq.poll();
                if (a != b) pq.offer(a - b);
            }
            return pq.isEmpty() ? 0 : pq.peek();
        }
    }
    ```

---

### 3. K Closest Points to Origin

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="hp:k-closest" disabled> Done</label>
[LeetCode 973 ↗](https://leetcode.com/problems/k-closest-points-to-origin/) <span class="tag">🟡 Medium</span> <span class="tag">max-heap of size k</span>
</div>

**Problem.** Return the `k` points closest to `(0, 0)`, in any order.

??? question "Hint 1"
    Compare squared distances, `x² + y²`; no need for `sqrt`.

??? question "Hint 2"
    To keep the k **smallest**, use a **max**-heap of size k and evict the farthest.

??? tip "Approach"
    O(n log k). Quickselect gives O(n) on average (see the next problem). Mention both and state the trade-off: the heap also works on a stream.

??? success "Java solution · O(n log k) time"
    ```java title="KClosestPoints.java"
    class Solution {
        public int[][] kClosest(int[][] points, int k) {
            PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(dist(b), dist(a)));
            for (int[] p : points) {
                pq.offer(p);
                if (pq.size() > k) pq.poll();              // drop the farthest
            }
            return pq.toArray(new int[0][]);
        }
        private int dist(int[] p) { return p[0] * p[0] + p[1] * p[1]; }
    }
    ```

---

### 4. Kth Largest Element in an Array

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="hp:kth-largest-array" disabled> Done</label>
[LeetCode 215 ↗](https://leetcode.com/problems/kth-largest-element-in-an-array/) <span class="tag">🟡 Medium</span> <span class="tag">quickselect</span> <span class="tag">top-asked</span>
</div>

**Problem.** Return the k-th largest element (not the k-th distinct).

**Example.** `[3,2,1,5,6,4], k = 2` → `5`

??? question "Hint 1"
    A min-heap of size k gives O(n log k). Can you do O(n) on average?

??? question "Hint 2"
    Quicksort's partition puts the pivot at its final sorted position. If that position is the one you want, stop; otherwise recurse into **one** side only.

??? tip "Approach"
    Target index in ascending order: `n - k`. Partition around a **random** pivot (to avoid O(n²) on sorted input); with many duplicates, use a three-way partition so equal elements don't degrade it.

??? success "Java solution · O(n) average time · O(1) space"
    ```java title="KthLargestArray.java"
    class Solution {
        private final Random rng = new Random();
        public int findKthLargest(int[] nums, int k) {
            int target = nums.length - k, lo = 0, hi = nums.length - 1;
            while (true) {
                int pivot = nums[lo + rng.nextInt(hi - lo + 1)];
                int lt = lo, i = lo, gt = hi;                // three-way partition
                while (i <= gt) {
                    if (nums[i] < pivot) swap(nums, lt++, i++);
                    else if (nums[i] > pivot) swap(nums, i, gt--);
                    else i++;
                }
                if (target < lt) hi = lt - 1;               // [lo, lt) < pivot
                else if (target > gt) lo = gt + 1;          // (gt, hi] > pivot
                else return pivot;                          // [lt, gt] == pivot
            }
        }
        private void swap(int[] a, int i, int j) { int t = a[i]; a[i] = a[j]; a[j] = t; }
    }
    ```

---

### 5. Task Scheduler

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="hp:task-scheduler" disabled> Done</label>
[LeetCode 621 ↗](https://leetcode.com/problems/task-scheduler/) <span class="tag">🟡 Medium</span> <span class="tag">counting / greedy</span>
</div>

**Problem.** Tasks are letters; the same letter needs `n` intervals between runs. Each interval runs one task or idles. Minimum total intervals?

**Example.** `["A","A","A","B","B","B"], n = 2` → `8` (`A B idle A B idle A B`)

??? question "Hint 1"
    The most frequent task decides the shape: it creates `maxCount - 1` gaps of size `n`.

??? question "Hint 2"
    Frame length = `(maxCount - 1) * (n + 1) + (number of tasks that have maxCount)`. If there are more tasks than that, no idling is needed at all.

??? tip "Approach"
    Answer = `max(tasks.length, (maxCount - 1) * (n + 1) + countOfMax)`. The heap simulation (always run the most frequent available task) also works and generalizes to "return the actual schedule", which is a common follow-up.

??? success "Java solution · O(n) time · O(1) space"
    ```java title="TaskScheduler.java"
    class Solution {
        public int leastInterval(char[] tasks, int n) {
            int[] count = new int[26];
            for (char t : tasks) count[t - 'A']++;
            int max = Arrays.stream(count).max().getAsInt();
            int countOfMax = 0;
            for (int c : count) if (c == max) countOfMax++;
            return Math.max(tasks.length, (max - 1) * (n + 1) + countOfMax);
        }
    }
    ```

---

### 6. Find Median from Data Stream

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="hp:median-stream" disabled> Done</label>
[LeetCode 295 ↗](https://leetcode.com/problems/find-median-from-data-stream/) <span class="tag">🔴 Hard</span> <span class="tag">two heaps</span>
</div>

**Problem.** Support `addNum(x)` and `findMedian()` over a growing stream.

??? question "Hint 1"
    The median only depends on the largest element of the smaller half and the smallest element of the larger half.

??? question "Hint 2"
    A max-heap `low` for the smaller half and a min-heap `high` for the larger half. Keep `low.size()` equal to `high.size()` or one bigger.

??? tip "Approach"
    `add`: push to `low`, move `low`'s top to `high` (this keeps the order invariant), then if `high` got bigger, move its top back. Median = `low.peek()` (odd count) or the average of both tops.

    **Follow-ups:** "values are in 0..100" → counting array. "Sliding window median" → two heaps with lazy deletion, or two `TreeMap` multisets.

??? success "Java solution · O(log n) add · O(1) median"
    ```java title="MedianFinder.java"
    class MedianFinder {
        private final PriorityQueue<Integer> low = new PriorityQueue<>(Collections.reverseOrder());
        private final PriorityQueue<Integer> high = new PriorityQueue<>();
        public void addNum(int num) {
            low.offer(num);
            high.offer(low.poll());
            if (high.size() > low.size()) low.offer(high.poll());
        }
        public double findMedian() {
            if (low.size() > high.size()) return low.peek();
            return (low.peek() + (double) high.peek()) / 2;
        }
    }
    ```

---

**Next:** [10 · Intervals](10-intervals.md)
