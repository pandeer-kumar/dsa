# 6 · Binary Search

Binary search works on any **monotonic yes/no question**, not just sorted arrays: false, false, …, false, true, true, …. Find the first `true`. Combined with "binary search on the answer", this is one of the most valuable patterns at FAANG.

!!! quip "Commentary"
    Binary search: ten lines of code, three off-by-one errors, one existential crisis about `<` versus `<=`.

Theory and templates: [Binary Search pattern](../patterns/binary-search.md)

<span data-sheet-page></span>

!!! tip "One template for everything (first true)"
    ```java
    int lo = LOW, hi = HIGH;            // the answer is in [lo, hi], or hi + 1 if none
    while (lo <= hi) {
        int mid = lo + (hi - lo) / 2;
        if (ok(mid)) hi = mid - 1; else lo = mid + 1;
    }
    return lo;                          // first index/value where ok() is true
    ```

---

### 1. Binary Search

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="bs:binary-search" disabled> Done</label>
[LeetCode 704 ↗](https://leetcode.com/problems/binary-search/) <span class="tag">🟢 Easy</span> <span class="tag">lower bound</span>
</div>

**Problem.** Return the index of `target` in a sorted array, or `-1`.

??? question "Hint 1"
    Write it with the first-true template, `ok(i) = nums[i] >= target`, so you only ever learn one template.

??? question "Hint 2"
    After the loop, `lo` is the first index with `nums[lo] >= target`. Check that it exists and equals `target`.

??? tip "Approach"
    Use `lo + (hi - lo) / 2` to avoid overflow. Practicing the lower-bound form here pays off later, because it also handles duplicates, insert positions, and "first/last occurrence".

??? success "Java solution · O(log n) time · O(1) space"
    ```java title="BinarySearch.java"
    class Solution {
        public int search(int[] nums, int target) {
            int lo = 0, hi = nums.length - 1;
            while (lo <= hi) {
                int mid = lo + (hi - lo) / 2;
                if (nums[mid] >= target) hi = mid - 1; else lo = mid + 1;
            }
            return (lo < nums.length && nums[lo] == target) ? lo : -1;
        }
    }
    ```

---

### 2. Search a 2D Matrix

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="bs:search-2d-matrix" disabled> Done</label>
[LeetCode 74 ↗](https://leetcode.com/problems/search-a-2d-matrix/) <span class="tag">🟡 Medium</span> <span class="tag">flatten indices</span>
</div>

**Problem.** Each row is sorted, and each row's first element is greater than the previous row's last. Is `target` in the matrix?

??? question "Hint 1"
    Read row by row, and the matrix is just one sorted array of length `m·n`.

??? question "Hint 2"
    Index `k` of that virtual array is cell `(k / n, k % n)`.

??? tip "Approach"
    Binary search over `0..m·n-1` and map each `mid` to a cell. No copying.

    Don't confuse it with **Search a 2D Matrix II** (LeetCode 240), where only rows and columns are sorted: there you start at the top-right corner and step left or down, O(m + n).

??? success "Java solution · O(log(mn)) time"
    ```java title="Search2DMatrix.java"
    class Solution {
        public boolean searchMatrix(int[][] matrix, int target) {
            int m = matrix.length, n = matrix[0].length;
            int lo = 0, hi = m * n - 1;
            while (lo <= hi) {
                int mid = lo + (hi - lo) / 2;
                int v = matrix[mid / n][mid % n];
                if (v == target) return true;
                if (v < target) lo = mid + 1; else hi = mid - 1;
            }
            return false;
        }
    }
    ```

---

### 3. Koko Eating Bananas

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="bs:koko" disabled> Done</label>
[LeetCode 875 ↗](https://leetcode.com/problems/koko-eating-bananas/) <span class="tag">🟡 Medium</span> <span class="tag">binary search on the answer</span>
</div>

**Problem.** Piles of bananas; each hour Koko eats up to `k` bananas from one pile. Find the minimum `k` to finish within `h` hours.

**Example.** `piles = [3,6,7,11], h = 8` → `4`

??? question "Hint 1"
    If Koko can finish at speed `k`, she can also finish at any speed above `k`. That's a monotonic yes/no question.

??? question "Hint 2"
    Search `k` in `[1, max(piles)]`. Checking a speed: hours = sum of `ceil(pile / k)`.

??? tip "Approach"
    **Binary search on the answer** recipe: (1) what am I minimizing? `k`. (2) bounds: `1..max`. (3) `feasible(k)` in O(n). Total O(n log max).

    `ceil(a / b)` for positive ints is `(a + b - 1) / b`. Sum the hours in a `long`.

??? success "Java solution · O(n log max) time"
    ```java title="KokoBananas.java"
    class Solution {
        public int minEatingSpeed(int[] piles, int h) {
            int lo = 1, hi = Arrays.stream(piles).max().getAsInt();
            while (lo <= hi) {
                int k = lo + (hi - lo) / 2;
                if (hours(piles, k) <= h) hi = k - 1; else lo = k + 1;
            }
            return lo;
        }
        private long hours(int[] piles, int k) {
            long total = 0;
            for (int p : piles) total += (p + k - 1) / k;
            return total;
        }
    }
    ```

---

### 4. Find Minimum in Rotated Sorted Array

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="bs:min-rotated" disabled> Done</label>
[LeetCode 153 ↗](https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/) <span class="tag">🟡 Medium</span> <span class="tag">compare with last element</span>
</div>

**Problem.** A sorted array of distinct values was rotated. Find the minimum in O(log n).

**Example.** `[4,5,6,7,0,1,2]` → `0`

??? question "Hint 1"
    Compare each element with the **last** element. Which elements are `<=` the last one?

??? question "Hint 2"
    Exactly the elements from the minimum to the end. So `ok(i) = nums[i] <= nums[n-1]` is false…false, true…true, and the minimum is the first true.

??? tip "Approach"
    Turning the problem into a first-true question removes all the case analysis people usually struggle with.

??? success "Java solution · O(log n) time"
    ```java title="FindMinRotated.java"
    class Solution {
        public int findMin(int[] nums) {
            int last = nums[nums.length - 1], lo = 0, hi = nums.length - 1;
            while (lo <= hi) {
                int mid = lo + (hi - lo) / 2;
                if (nums[mid] <= last) hi = mid - 1; else lo = mid + 1;
            }
            return nums[lo];
        }
    }
    ```

---

### 5. Search in Rotated Sorted Array

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="bs:search-rotated" disabled> Done</label>
[LeetCode 33 ↗](https://leetcode.com/problems/search-in-rotated-sorted-array/) <span class="tag">🟡 Medium</span> <span class="tag">which half is sorted?</span>
</div>

**Problem.** Find `target`'s index in a rotated sorted array of distinct values, in O(log n). `-1` if absent.

**Example.** `nums = [4,5,6,7,0,1,2], target = 0` → `4`

??? question "Hint 1"
    Split at `mid`. At least one of the two halves is in normal sorted order. Which?

??? question "Hint 2"
    If `nums[lo] <= nums[mid]`, the left half is sorted. Check whether `target` lies inside its range; if so, go left, otherwise go right. Symmetric for the right half.

??? tip "Approach"
    Alternative that reuses problem 4: find the rotation point (index of the minimum), then binary search the correct half. Two simple searches are easier to get right under pressure than one clever one.

??? success "Java solution · O(log n) time"
    ```java title="SearchRotated.java"
    class Solution {
        public int search(int[] nums, int target) {
            int lo = 0, hi = nums.length - 1;
            while (lo <= hi) {
                int mid = lo + (hi - lo) / 2;
                if (nums[mid] == target) return mid;
                if (nums[lo] <= nums[mid]) {                         // left half sorted
                    if (nums[lo] <= target && target < nums[mid]) hi = mid - 1;
                    else lo = mid + 1;
                } else {                                             // right half sorted
                    if (nums[mid] < target && target <= nums[hi]) lo = mid + 1;
                    else hi = mid - 1;
                }
            }
            return -1;
        }
    }
    ```

---

### 6. Find Peak Element

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="bs:find-peak" disabled> Done</label>
[LeetCode 162 ↗](https://leetcode.com/problems/find-peak-element/) <span class="tag">🟡 Medium</span> <span class="tag">binary search on slope</span>
</div>

**Problem.** Return any index `i` with `nums[i]` greater than its neighbors (out-of-range neighbors count as −∞). Adjacent values differ. O(log n).

**Example.** `[1,2,1,3,5,6,4]` → `1` or `5`

??? question "Hint 1"
    The array isn't sorted, so what's monotonic? Look at the slope between `mid` and `mid + 1`.

??? question "Hint 2"
    If `nums[mid] < nums[mid+1]`, you're going uphill, and a peak must exist to the right (the edge is −∞, so the climb has to stop somewhere).

??? tip "Approach"
    `ok(i) = nums[i] > nums[i+1]` ("going down after i"). The first true index is a peak. This shows binary search needs only a **local** guarantee, not a sorted array, which is a common interview insight.

??? success "Java solution · O(log n) time"
    ```java title="FindPeak.java"
    class Solution {
        public int findPeakElement(int[] nums) {
            int lo = 0, hi = nums.length - 1;
            while (lo < hi) {
                int mid = lo + (hi - lo) / 2;
                if (nums[mid] > nums[mid + 1]) hi = mid; else lo = mid + 1;
            }
            return lo;
        }
    }
    ```

---

### 7. Time Based Key-Value Store

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="bs:time-kv" disabled> Done</label>
[LeetCode 981 ↗](https://leetcode.com/problems/time-based-key-value-store/) <span class="tag">🟡 Medium</span> <span class="tag">TreeMap floor / binary search</span> <span class="tag">AI-lab favorite</span>
</div>

**Problem.** `set(key, value, timestamp)` and `get(key, timestamp)` → the value with the largest timestamp `<=` the given one, or `""`. Timestamps for `set` are strictly increasing.

??? question "Hint 1"
    For each key, keep its history of `(timestamp, value)`.

??? question "Hint 2"
    "Largest timestamp ≤ t" is a **floor** query: `TreeMap.floorEntry(t)`, or binary search on a list (which is already sorted because timestamps increase).

??? tip "Approach"
    `Map<String, TreeMap<Integer, String>>` is the cleanest. This is the core of the multi-level "in-memory database" problems reported at OpenAI and Anthropic, where it's extended with deletes, TTLs and "get at time t". See [Design](19-design.md).

??? success "Java solution · O(log n) per operation"
    ```java title="TimeMap.java"
    class TimeMap {
        private final Map<String, TreeMap<Integer, String>> store = new HashMap<>();
        public void set(String key, String value, int timestamp) {
            store.computeIfAbsent(key, k -> new TreeMap<>()).put(timestamp, value);
        }
        public String get(String key, int timestamp) {
            TreeMap<Integer, String> history = store.get(key);
            if (history == null) return "";
            Map.Entry<Integer, String> e = history.floorEntry(timestamp);
            return e == null ? "" : e.getValue();
        }
    }
    ```

---

### 8. Split Array Largest Sum

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="bs:split-array" disabled> Done</label>
[LeetCode 410 ↗](https://leetcode.com/problems/split-array-largest-sum/) <span class="tag">🔴 Hard</span> <span class="tag">minimize the max</span>
</div>

**Problem.** Split `nums` (non-negative) into `k` non-empty contiguous parts, minimizing the largest part's sum.

**Example.** `nums = [7,2,5,10,8], k = 2` → `18` (`[7,2,5]`, `[10,8]`)

??? question "Hint 1"
    "Minimize the maximum" is the classic signal for binary search on the answer.

??? question "Hint 2"
    Fix a cap `X`. Greedily pack elements left to right, starting a new part when adding the next one would exceed `X`. Feasible if you used at most `k` parts.

??? tip "Approach"
    Answer range: `[max(nums), sum(nums)]`. The greedy check is O(n), so O(n log sum) overall. The same skeleton solves Capacity to Ship Packages, Minimize Max Distance to Gas Station, and many OA problems.

??? success "Java solution · O(n log sum) time"
    ```java title="SplitArrayLargestSum.java"
    class Solution {
        public int splitArray(int[] nums, int k) {
            long lo = 0, hi = 0;
            for (int x : nums) { lo = Math.max(lo, x); hi += x; }
            while (lo <= hi) {
                long mid = lo + (hi - lo) / 2;
                if (parts(nums, mid) <= k) hi = mid - 1; else lo = mid + 1;
            }
            return (int) lo;
        }
        private int parts(int[] nums, long cap) {
            int parts = 1; long cur = 0;
            for (int x : nums) {
                if (cur + x > cap) { parts++; cur = 0; }
                cur += x;
            }
            return parts;
        }
    }
    ```

---

### 9. Median of Two Sorted Arrays

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="bs:median-two-arrays" disabled> Done</label>
[LeetCode 4 ↗](https://leetcode.com/problems/median-of-two-sorted-arrays/) <span class="tag">🔴 Hard</span> <span class="tag">binary search a partition</span>
</div>

**Problem.** Median of two sorted arrays in O(log(min(m, n))).

**Example.** `[1,3]`, `[2]` → `2.0` · `[1,2]`, `[3,4]` → `2.5`

??? question "Hint 1"
    The median splits the merged array into a left half and a right half of (almost) equal size. Take `i` elements from A and `j = half - i` from B for the left half.

??? question "Hint 2"
    The split is valid when `A[i-1] <= B[j]` and `B[j-1] <= A[i]`. If `A[i-1] > B[j]`, you took too many from A, so move `i` left.

??? tip "Approach"
    Binary search `i` over the **shorter** array, in `[0, m]`. Use −∞/+∞ for out-of-range neighbors. When valid: odd total → `max(leftA, leftB)`; even → average of `max(lefts)` and `min(rights)`.

    State the invariant out loud; interviewers care more about your reasoning here than about the code.

??? success "Java solution · O(log min(m, n)) time"
    ```java title="MedianTwoSortedArrays.java"
    class Solution {
        public double findMedianSortedArrays(int[] a, int[] b) {
            if (a.length > b.length) return findMedianSortedArrays(b, a);
            int m = a.length, n = b.length, half = (m + n + 1) / 2;
            int lo = 0, hi = m;
            while (true) {
                int i = (lo + hi) / 2, j = half - i;
                int aL = i > 0 ? a[i - 1] : Integer.MIN_VALUE, aR = i < m ? a[i] : Integer.MAX_VALUE;
                int bL = j > 0 ? b[j - 1] : Integer.MIN_VALUE, bR = j < n ? b[j] : Integer.MAX_VALUE;
                if (aL > bR) hi = i - 1;            // too many from a
                else if (bL > aR) lo = i + 1;       // too few from a
                else {
                    int leftMax = Math.max(aL, bL);
                    if ((m + n) % 2 == 1) return leftMax;
                    return (leftMax + (double) Math.min(aR, bR)) / 2;
                }
            }
        }
    }
    ```


---

!!! quip "Meanwhile"
    Halfway through, which in binary-search terms means you've already eliminated half your problems. Optimism!

## Round 2: more practice

The problems above are the core. These widen your coverage: more variants of the same patterns, and more company favorites. Do them after the core set, or when a company you're targeting asks them often (see the [Company Question Bank](company-bank.md)).

### 10. Search Insert Position

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="bs:search-insert-position" disabled> Done</label>
[LeetCode 35 ↗](https://leetcode.com/problems/search-insert-position/) <span class="tag">🟢 Easy</span> <span class="tag">lower bound</span>
</div>

**Problem.** Sorted distinct array. Return the index of `target`, or the index where it would be inserted.

**Example.** `[1,3,5,6], 5` → `2` · `[1,3,5,6], 2` → `1` · `[1,3,5,6], 7` → `4`

??? question "Hint 1"
    "Where it would be inserted" = the first index whose value is `≥ target`.

??? question "Hint 2"
    That's the **lower bound**. Use the half-open template `lo = 0, hi = n` with `while (lo < hi)`.

??? tip "Approach"
    Memorize this template once; it solves half of all binary-search problems. `if (a[mid] < target) lo = mid + 1; else hi = mid;`. When the loop ends, `lo` is the answer, and it can be `n`.

??? success "Java solution · O(log n) time"
    ```java title="SearchInsertPosition.java"
    class Solution {
        public int searchInsert(int[] nums, int target) {
            int lo = 0, hi = nums.length;
            while (lo < hi) {
                int mid = (lo + hi) >>> 1;
                if (nums[mid] < target) lo = mid + 1;
                else hi = mid;
            }
            return lo;
        }
    }
    ```

---

### 11. Find First and Last Position of Element in Sorted Array

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="bs:first-last-position" disabled> Done</label>
[LeetCode 34 ↗](https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/) <span class="tag">🟡 Medium</span> <span class="tag">two lower bounds</span>
</div>

**Problem.** Return `[first, last]` index of `target` in a sorted array with duplicates, or `[-1,-1]`, in O(log n).

**Example.** `[5,7,7,8,8,10], 8` → `[3,4]`

??? question "Hint 1"
    Finding any 8 and then scanning outward is O(n) when the array is all 8s.

??? question "Hint 2"
    `first = lowerBound(target)`. `last = lowerBound(target + 1) − 1`.

??? tip "Approach"
    Two calls to the same lower-bound function. Check that `first < n && a[first] == target`, or the target isn't there. If `target + 1` could overflow, write an upper-bound variant (`a[mid] <= target`) instead. More in the [binary search pattern](../patterns/binary-search.md).

??? success "Java solution · O(log n) time"
    ```java title="FirstLastPosition.java"
    class Solution {
        public int[] searchRange(int[] nums, int target) {
            int first = lowerBound(nums, target);
            if (first == nums.length || nums[first] != target) return new int[]{-1, -1};
            return new int[]{first, upperBound(nums, target) - 1};
        }
        private int lowerBound(int[] a, int t) {           // first index with a[i] >= t
            int lo = 0, hi = a.length;
            while (lo < hi) { int mid = (lo + hi) >>> 1; if (a[mid] < t) lo = mid + 1; else hi = mid; }
            return lo;
        }
        private int upperBound(int[] a, int t) {           // first index with a[i] > t
            int lo = 0, hi = a.length;
            while (lo < hi) { int mid = (lo + hi) >>> 1; if (a[mid] <= t) lo = mid + 1; else hi = mid; }
            return lo;
        }
    }
    ```

---

### 12. Capacity To Ship Packages Within D Days

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="bs:ship-within-days" disabled> Done</label>
[LeetCode 1011 ↗](https://leetcode.com/problems/capacity-to-ship-packages-within-d-days/) <span class="tag">🟡 Medium</span> <span class="tag">binary search on the answer</span>
</div>

**Problem.** Packages must ship in order. Each day the ship carries a run of consecutive packages up to its capacity. Find the minimum capacity that ships everything within `days` days.

**Example.** `weights = [1,2,3,4,5,6,7,8,9,10], days = 5` → `15`

??? question "Hint 1"
    If capacity `C` works, does `C + 1` also work? What does that mean for the set of valid capacities?

??? question "Hint 2"
    It's monotonic, so binary-search `C` in `[max(weights), sum(weights)]`. To check a `C`, greedily pack each day.

??? tip "Approach"
    The same family as [Koko Eating Bananas](#3-koko-eating-bananas) and [Split Array Largest Sum](#8-split-array-largest-sum): "minimize the max" → binary search the max, with a greedy check. The lower bound is `max(weights)` because the heaviest package must fit.

??? success "Java solution · O(n log(sum)) time"
    ```java title="ShipWithinDays.java"
    class Solution {
        public int shipWithinDays(int[] weights, int days) {
            int lo = 0, hi = 0;
            for (int w : weights) { lo = Math.max(lo, w); hi += w; }
            while (lo < hi) {
                int mid = (lo + hi) >>> 1;
                if (daysNeeded(weights, mid) <= days) hi = mid;
                else lo = mid + 1;
            }
            return lo;
        }
        private int daysNeeded(int[] weights, int cap) {
            int d = 1, load = 0;
            for (int w : weights) {
                if (load + w > cap) { d++; load = 0; }
                load += w;
            }
            return d;
        }
    }
    ```

---

### 13. Single Element in a Sorted Array

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="bs:single-element-sorted" disabled> Done</label>
[LeetCode 540 ↗](https://leetcode.com/problems/single-element-in-a-sorted-array/) <span class="tag">🟡 Medium</span> <span class="tag">binary search on parity</span>
</div>

**Problem.** In a sorted array every value appears twice except one. Find it in O(log n).

**Example.** `[1,1,2,3,3,4,4,8,8]` → `2`

??? question "Hint 1"
    Before the single element, pairs start at **even** indices. After it, they start at odd indices.

??? question "Hint 2"
    Look at an even `mid`. If `a[mid] == a[mid+1]`, the single element is to the right; otherwise it's at `mid` or to the left.

??? tip "Approach"
    Force `mid` to be even (`mid -= mid & 1`), then compare with `mid + 1`. The predicate "the pair at this even index is intact" is true and then false, so it's binary-searchable. XOR of everything works too, but it's O(n).

??? success "Java solution · O(log n) time"
    ```java title="SingleElementSorted.java"
    class Solution {
        public int singleNonDuplicate(int[] nums) {
            int lo = 0, hi = nums.length - 1;
            while (lo < hi) {
                int mid = (lo + hi) >>> 1;
                mid -= mid & 1;                              // make mid even
                if (nums[mid] == nums[mid + 1]) lo = mid + 2;
                else hi = mid;
            }
            return nums[lo];
        }
    }
    ```

---

### 14. Find K Closest Elements

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="bs:k-closest-elements" disabled> Done</label>
[LeetCode 658 ↗](https://leetcode.com/problems/find-k-closest-elements/) <span class="tag">🟡 Medium</span> <span class="tag">binary search the window start</span>
</div>

**Problem.** From a sorted array, return the `k` elements closest to `x`, sorted ascending (ties go to the smaller value).

**Example.** `[1,2,3,4,5], k = 4, x = 3` → `[1,2,3,4]`

??? question "Hint 1"
    The answer is a contiguous window of length `k`. Find its left edge `L` in `[0, n − k]`.

??? question "Hint 2"
    Compare `x − a[mid]` with `a[mid + k] − x`. If the left end is farther from `x`, the window should move right.

??? tip "Approach"
    Binary search on `L`: if `x − a[mid] > a[mid+k] − x`, then `lo = mid + 1`, else `hi = mid`. O(log(n − k) + k). The simpler alternative is two pointers shrinking from both ends in O(n). Mention it, then optimize.

??? success "Java solution · O(log n + k) time"
    ```java title="KClosestElements.java"
    class Solution {
        public List<Integer> findClosestElements(int[] arr, int k, int x) {
            int lo = 0, hi = arr.length - k;
            while (lo < hi) {
                int mid = (lo + hi) >>> 1;
                if (x - arr[mid] > arr[mid + k] - x) lo = mid + 1;
                else hi = mid;
            }
            List<Integer> out = new ArrayList<>();
            for (int i = lo; i < lo + k; i++) out.add(arr[i]);
            return out;
        }
    }
    ```

---

### 15. Kth Smallest Element in a Sorted Matrix

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="bs:kth-smallest-matrix" disabled> Done</label>
[LeetCode 378 ↗](https://leetcode.com/problems/kth-smallest-element-in-a-sorted-matrix/) <span class="tag">🟡 Medium</span> <span class="tag">binary search on value</span>
</div>

**Problem.** Each row and column of an `n×n` matrix is sorted. Return the kth smallest element.

**Example.** `[[1,5,9],[10,11,13],[12,13,15]], k = 8` → `13`

??? question "Hint 1"
    Binary-search the **value**, not an index. For a candidate `v`, can you count the elements `≤ v` quickly?

??? question "Hint 2"
    Start at the bottom-left corner. If the cell is `≤ v`, the whole column above it is too (add `row + 1` and move right); otherwise move up. O(n) per count.

??? tip "Approach"
    Find the smallest `v` with `count(≤ v) ≥ k`. That `v` is always a real matrix value. O(n log(max − min)). The alternative is a min-heap of row heads popped `k` times, O(k log n); know both.

??? success "Java solution · O(n log(range)) time"
    ```java title="KthSmallestMatrix.java"
    class Solution {
        public int kthSmallest(int[][] matrix, int k) {
            int n = matrix.length, lo = matrix[0][0], hi = matrix[n - 1][n - 1];
            while (lo < hi) {
                int mid = lo + (hi - lo) / 2;
                if (countLessEqual(matrix, mid) >= k) hi = mid;
                else lo = mid + 1;
            }
            return lo;
        }
        private int countLessEqual(int[][] m, int v) {
            int n = m.length, r = n - 1, c = 0, count = 0;
            while (r >= 0 && c < n) {
                if (m[r][c] <= v) { count += r + 1; c++; }
                else r--;
            }
            return count;
        }
    }
    ```

!!! quip "Before you go"
    The JDK's own binary search hid an integer-overflow bug for years. That's why we write `lo + (hi - lo) / 2`, and why you're allowed to feel smug about it.

---

**Next:** [7 · Linked Lists](07-linked-list.md)
