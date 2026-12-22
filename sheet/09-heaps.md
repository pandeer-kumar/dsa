# 9 · Heaps & Top-K

A heap gives you the smallest (or largest) element in O(1) and insert/remove in O(log n). Signals: **"k-th largest", "top k", "closest k", "merge k sorted", "running median", "always process the cheapest next"**.

!!! quip "Commentary"
    Heaps: the data structure that only cares about who's on top. Very corporate.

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

!!! quip "Meanwhile"
    Java's `PriorityQueue` is a min-heap by default, the most passive-aggressive default in the standard library. Pass a comparator and assert yourself.

## Round 2: more practice

The problems above are the core. These widen your coverage: more variants of the same patterns, and more company favorites. Do them after the core set, or when a company you're targeting asks them often (see the [Company Question Bank](company-bank.md)).

### 7. Top K Frequent Words

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="hp:top-k-frequent-words" disabled> Done</label>
[LeetCode 692 ↗](https://leetcode.com/problems/top-k-frequent-words/) <span class="tag">🟡 Medium</span> <span class="tag">size-k heap with a tie-break</span>
</div>

**Problem.** Return the `k` most frequent words, sorted by frequency (high to low), ties alphabetically.

**Example.** `["i","love","leetcode","i","love","coding"], k = 2` → `["i","love"]`

??? question "Hint 1"
    Count with a map. Then you need the top `k` under a **two-part** ordering.

??? question "Hint 2"
    Keep a min-heap of size `k` whose "smallest" element is the one to evict: the lowest count, and for equal counts the alphabetically **larger** word.

??? tip "Approach"
    The heap's comparator is the *reverse* of the output order. Pop everything at the end and reverse. O(n log k). Getting the tie-break direction right in the heap is exactly what's being tested.

??? success "Java solution · O(n log k) time"
    ```java title="TopKFrequentWords.java"
    class Solution {
        public List<String> topKFrequent(String[] words, int k) {
            Map<String, Integer> count = new HashMap<>();
            for (String w : words) count.merge(w, 1, Integer::sum);
            PriorityQueue<String> heap = new PriorityQueue<>((a, b) ->
                count.get(a).equals(count.get(b)) ? b.compareTo(a) : count.get(a) - count.get(b));
            for (String w : count.keySet()) {
                heap.add(w);
                if (heap.size() > k) heap.poll();
            }
            LinkedList<String> out = new LinkedList<>();
            while (!heap.isEmpty()) out.addFirst(heap.poll());
            return out;
        }
    }
    ```

---

### 8. Reorganize String

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="hp:reorganize-string" disabled> Done</label>
[LeetCode 767 ↗](https://leetcode.com/problems/reorganize-string/) <span class="tag">🟡 Medium</span> <span class="tag">greedy by most frequent</span>
</div>

**Problem.** Rearrange the string so no two adjacent characters are equal, or return `""` if impossible.

**Example.** `"aab"` → `"aba"` · `"aaab"` → `""`

??? question "Hint 1"
    When is it impossible? Think about the most frequent character.

??? question "Hint 2"
    It's impossible if `maxCount > (n + 1) / 2`. Otherwise, place the most frequent character at even indices 0, 2, 4, …, then fill the rest.

??? tip "Approach"
    Two valid answers: (1) a max-heap that each step emits the most frequent character that differs from the previous one, O(n log 26); (2) filling even indices first, O(n). The even-index fill works because once the most frequent character fits on the evens, nothing else can collide. Related: [Task Scheduler](#5-task-scheduler).

??? success "Java solution · O(n) time"
    ```java title="ReorganizeString.java"
    class Solution {
        public String reorganizeString(String s) {
            int n = s.length();
            int[] count = new int[26];
            int maxC = 0;
            for (char c : s.toCharArray()) if (++count[c - 'a'] > count[maxC]) maxC = c - 'a';
            if (count[maxC] > (n + 1) / 2) return "";
            char[] out = new char[n];
            int i = 0;
            while (count[maxC]-- > 0) { out[i] = (char) ('a' + maxC); i += 2; }
            for (int c = 0; c < 26; c++)
                while (count[c] > 0) {
                    if (i >= n) i = 1;                   // switch to odd slots
                    out[i] = (char) ('a' + c);
                    i += 2;
                    count[c]--;
                }
            return new String(out);
        }
    }
    ```

---

### 9. Find K Pairs with Smallest Sums

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="hp:k-pairs-smallest-sums" disabled> Done</label>
[LeetCode 373 ↗](https://leetcode.com/problems/find-k-pairs-with-smallest-sums/) <span class="tag">🟡 Medium</span> <span class="tag">k-way merge frontier</span>
</div>

**Problem.** Two sorted arrays. Return the `k` pairs `(u, v)`, one from each, with the smallest sums.

**Example.** `[1,7,11], [2,4,6], k = 3` → `[[1,2],[1,4],[1,6]]`

??? question "Hint 1"
    Picture the `m × n` grid of sums. Each row is sorted. That's [merge k sorted lists](07-linked-list.md).

??? question "Hint 2"
    Seed the heap with `(i, 0)` for the first `min(m, k)` rows. When you pop `(i, j)`, push `(i, j + 1)`.

??? tip "Approach"
    The heap holds at most `k` items: O(k log k). Pushing only the right neighbor avoids duplicates without a visited set, because every row has its own starting entry.

??? success "Java solution · O(k log k) time"
    ```java title="KPairsSmallestSums.java"
    class Solution {
        public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
            List<List<Integer>> out = new ArrayList<>();
            PriorityQueue<int[]> heap = new PriorityQueue<>(Comparator.comparingInt(p -> nums1[p[0]] + nums2[p[1]]));
            for (int i = 0; i < Math.min(nums1.length, k); i++) heap.add(new int[]{i, 0});
            while (out.size() < k && !heap.isEmpty()) {
                int[] p = heap.poll();
                out.add(List.of(nums1[p[0]], nums2[p[1]]));
                if (p[1] + 1 < nums2.length) heap.add(new int[]{p[0], p[1] + 1});
            }
            return out;
        }
    }
    ```

---

### 10. Single-Threaded CPU

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="hp:single-threaded-cpu" disabled> Done</label>
[LeetCode 1834 ↗](https://leetcode.com/problems/single-threaded-cpu/) <span class="tag">🟡 Medium</span> <span class="tag">event simulation with two orders</span>
</div>

**Problem.** `tasks[i] = [enqueueTime, processingTime]`. When idle, the CPU picks the available task with the shortest processing time (ties: smallest index) and runs it to completion. Return the processing order.

**Example.** `[[1,2],[2,4],[3,2],[4,1]]` → `[0,2,3,1]`

??? question "Hint 1"
    Two orderings are in play: by enqueue time (what's become available) and by processing time (what to run next).

??? question "Hint 2"
    Sort the task indices by enqueue time. A min-heap holds the available tasks by `(processing, index)`. If the heap is empty, jump `time` forward to the next enqueue time.

??? tip "Approach"
    The standard scheduler simulation: add every task with `enqueue ≤ time` to the heap, pop one, advance `time += processing`. The "jump when idle" step avoids looping one tick at a time. Use `long` for time. The same skeleton fits [Meeting Rooms III](https://leetcode.com/problems/meeting-rooms-iii/) and the [task scheduler build](../ai/reported-builds.md#8-task-scheduler-with-dependencies).

??? success "Java solution · O(n log n) time"
    ```java title="SingleThreadedCPU.java"
    class Solution {
        public int[] getOrder(int[][] tasks) {
            int n = tasks.length;
            Integer[] idx = new Integer[n];
            for (int i = 0; i < n; i++) idx[i] = i;
            Arrays.sort(idx, Comparator.comparingInt(i -> tasks[i][0]));
            PriorityQueue<Integer> ready = new PriorityQueue<>((a, b) ->
                tasks[a][1] != tasks[b][1] ? Integer.compare(tasks[a][1], tasks[b][1]) : Integer.compare(a, b));
            int[] out = new int[n];
            long time = 0;
            for (int done = 0, j = 0; done < n; ) {
                if (ready.isEmpty() && time < tasks[idx[j]][0]) time = tasks[idx[j]][0];
                while (j < n && tasks[idx[j]][0] <= time) ready.add(idx[j++]);
                int t = ready.poll();
                out[done++] = t;
                time += tasks[t][1];
            }
            return out;
        }
    }
    ```

---

### 11. IPO

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="hp:ipo" disabled> Done</label>
[LeetCode 502 ↗](https://leetcode.com/problems/ipo/) <span class="tag">🔴 Hard</span> <span class="tag">two heaps: unlock + pick best</span>
</div>

**Problem.** Start with capital `w`. Project `i` needs `capital[i]` to start and adds `profits[i]` when done. Do at most `k` projects. Maximize the final capital.

**Example.** `k = 2, w = 0, profits = [1,2,3], capital = [0,1,1]` → `4`

??? question "Hint 1"
    Among the projects you can afford right now, which is best to do next?

??? question "Hint 2"
    The most profitable one, since capital only grows. Sort projects by required capital and "unlock" them into a max-heap of profits as `w` grows.

??? tip "Approach"
    Greedy with two structures: a pointer over projects sorted by capital (locked → unlocked), and a max-heap of unlocked profits. Each round, unlock everything `≤ w`, then take the top profit. Stop early if nothing is affordable. O(n log n).

??? success "Java solution · O(n log n) time"
    ```java title="IPO.java"
    class Solution {
        public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
            int n = profits.length;
            Integer[] idx = new Integer[n];
            for (int i = 0; i < n; i++) idx[i] = i;
            Arrays.sort(idx, Comparator.comparingInt(i -> capital[i]));
            PriorityQueue<Integer> best = new PriorityQueue<>(Comparator.reverseOrder());
            int j = 0;
            while (k-- > 0) {
                while (j < n && capital[idx[j]] <= w) best.add(profits[idx[j++]]);
                if (best.isEmpty()) break;
                w += best.poll();
            }
            return w;
        }
    }
    ```

!!! quip "Before you go"
    Top-K: because sometimes you don't need everything sorted, you just need to know who the K loudest elements are.

---

**Next:** [10 · Intervals](10-intervals.md)
