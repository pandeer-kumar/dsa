# Binary Search

Not just "find x in a sorted array": binary search works on **any monotonic yes/no question**. That's what makes it a FAANG favorite.

!!! quip "Commentary"
    Binary search on the answer: guess, check, guess better. The scientific method, but with less funding.

---

## Signals

- Sorted array, rotated sorted array, sorted matrix
- "Find first / last position", "insert position", "boundary"
- O(log n) is required explicitly
- "**Minimize the maximum**", "**maximize the minimum**", "minimum capacity / speed / days such that ..." → binary search **on the answer**
- Huge search space (values up to 10⁹) where checking one candidate is easy

## Mental model

> Find the **boundary** in a sequence like `F F F F T T T`.
> Define a predicate `ok(x)` that is monotonic (once true, it stays true). Binary search for the first `x` where `ok(x)` is true.

Thinking in terms of "first true" removes nearly all off-by-one confusion. **Use one template for everything.**

---

## The one template (first true)

```java
// Returns the smallest x in [lo, hi] with ok(x) == true, or hi + 1 if none.
int lo = LOW, hi = HIGH;
while (lo <= hi) {
    int mid = lo + (hi - lo) / 2;
    if (ok(mid)) hi = mid - 1;     // mid might be the answer; look left for an earlier one
    else lo = mid + 1;             // mid is not ok; the answer is to the right
}
return lo;                          // lo = first true
```

When the loop ends, `lo` is the first true and `hi = lo - 1` is the last false. **Every** variant is this template with a different `ok`:

| Task | `ok(mid)` |
|---|---|
| Lower bound: first index with `a[i] >= target` | `a[mid] >= target` |
| Upper bound: first index with `a[i] > target` | `a[mid] > target` |
| Exact search | lower bound, then check `lo < n && a[lo] == target` |
| Last index with `a[i] <= target` | upper bound − 1 |
| Search insert position | `a[mid] >= target` |
| First bad version | `isBadVersion(mid)` |

```java
// Find First and Last Position of Element in Sorted Array
public int[] searchRange(int[] a, int target) {
    int first = lowerBound(a, target);
    if (first == a.length || a[first] != target) return new int[]{-1, -1};
    int last = lowerBound(a, target + 1) - 1;   // if target can be Integer.MAX_VALUE, use an upper bound (a[mid] > target) instead
    return new int[]{first, last};
}
private int lowerBound(int[] a, int target) {
    int lo = 0, hi = a.length - 1;
    while (lo <= hi) {
        int mid = lo + (hi - lo) / 2;
        if (a[mid] >= target) hi = mid - 1; else lo = mid + 1;
    }
    return lo;
}
```

---

## Binary search on the answer

**The FAANG-favorite variant.** The answer is a number in some range `[lo, hi]`. You can't compute it directly, but you can **check** whether a candidate works, and feasibility is monotonic.

Recipe:
1. What am I minimizing or maximizing? → that's `x`.
2. What's the smallest and largest possible `x`? → `lo`, `hi`.
3. Write `feasible(x)` (usually a greedy O(n) scan).
4. Confirm monotonicity: if `x` works, does `x + 1` also work (for minimizing)?
5. Binary search for the first feasible `x`.

```java
// Koko Eating Bananas: min speed k to finish all piles within h hours
public int minEatingSpeed(int[] piles, int h) {
    int lo = 1, hi = Arrays.stream(piles).max().getAsInt();
    while (lo <= hi) {
        int mid = lo + (hi - lo) / 2;
        if (hoursNeeded(piles, mid) <= h) hi = mid - 1;   // feasible → try slower
        else lo = mid + 1;
    }
    return lo;
}
private long hoursNeeded(int[] piles, int k) {
    long hours = 0;
    for (int p : piles) hours += (p + k - 1) / k;         // ceil(p / k)
    return hours;
}
```

```java
// Split Array Largest Sum: minimize the largest subarray sum with k parts
public int splitArray(int[] nums, int k) {
    int lo = Arrays.stream(nums).max().getAsInt();
    int hi = Arrays.stream(nums).sum();
    while (lo <= hi) {
        int mid = lo + (hi - lo) / 2;
        if (partsNeeded(nums, mid) <= k) hi = mid - 1; else lo = mid + 1;
    }
    return lo;
}
private int partsNeeded(int[] nums, int cap) {   // greedy: fill each part up to cap
    int parts = 1, sum = 0;
    for (int x : nums) {
        if (sum + x > cap) { parts++; sum = 0; }
        sum += x;
    }
    return parts;
}
```

For **"maximize the minimum"** (e.g. Magnetic Force Between Two Balls), the predicate flips: `ok(x)` = "can I achieve at least `x`?" is `T T T F F`. Search for the **last true**: when `ok(mid)`, set `lo = mid + 1`, otherwise `hi = mid - 1`, and return `hi`.

---

## Rotated sorted array

```java
public int search(int[] a, int target) {
    int lo = 0, hi = a.length - 1;
    while (lo <= hi) {
        int mid = lo + (hi - lo) / 2;
        if (a[mid] == target) return mid;
        if (a[lo] <= a[mid]) {                     // left half [lo..mid] is sorted
            if (a[lo] <= target && target < a[mid]) hi = mid - 1;
            else lo = mid + 1;
        } else {                                   // right half [mid..hi] is sorted
            if (a[mid] < target && target <= a[hi]) lo = mid + 1;
            else hi = mid - 1;
        }
    }
    return -1;
}
```

Key idea: **at least one half is always sorted.** Check whether the target lies in the sorted half; if not, it's in the other half.

```java
// Find Minimum in Rotated Sorted Array: ok(i) = a[i] <= a[last]
public int findMin(int[] a) {
    int lo = 0, hi = a.length - 1, last = a[a.length - 1];
    while (lo <= hi) {
        int mid = lo + (hi - lo) / 2;
        if (a[mid] <= last) hi = mid - 1; else lo = mid + 1;
    }
    return a[lo];
}
```

---

## Java built-ins

```java
Arrays.binarySearch(a, key);   // index if found; otherwise -(insertionPoint) - 1. With duplicates, ANY matching index
Collections.binarySearch(list, key);
treeSet.ceiling(x); treeMap.floorKey(x);    // often replaces hand-written binary search
```

!!! tip
    In interviews, write the binary search yourself. It's what they're testing. Use `TreeMap` when the problem also needs inserts and deletes.

---

## Traps

!!! warning "Trap"
    - `(lo + hi) / 2` overflows. Use `lo + (hi - lo) / 2`.
    - Infinite loop: when you write `lo = mid` (instead of `mid + 1`) with `while (lo < hi)`, you need `mid = lo + (hi - lo + 1) / 2`. **Avoid this by always using the first-true template above.**
    - Wrong search range for binary search on the answer: `lo` must be a feasible-or-below value and `hi` a value that's definitely feasible.
    - Overflow inside `feasible`: sums of counts can exceed `int`, so use `long`.

---

## Problem ladder

### 🟢 Warm-up
- [Binary Search](https://leetcode.com/problems/binary-search/)
- [Search Insert Position](https://leetcode.com/problems/search-insert-position/)
- [First Bad Version](https://leetcode.com/problems/first-bad-version/)
- [Sqrt(x)](https://leetcode.com/problems/sqrtx/)
- [Guess Number Higher or Lower](https://leetcode.com/problems/guess-number-higher-or-lower/)

### 🟡 Core
- [Find First and Last Position of Element in Sorted Array](https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/)
- [Search a 2D Matrix](https://leetcode.com/problems/search-a-2d-matrix/)
- [Koko Eating Bananas](https://leetcode.com/problems/koko-eating-bananas/)
- [Find Minimum in Rotated Sorted Array](https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/)
- [Search in Rotated Sorted Array](https://leetcode.com/problems/search-in-rotated-sorted-array/)
- [Time Based Key-Value Store](https://leetcode.com/problems/time-based-key-value-store/)
- [Capacity To Ship Packages Within D Days](https://leetcode.com/problems/capacity-to-ship-packages-within-d-days/)
- [Find Peak Element](https://leetcode.com/problems/find-peak-element/)
- [Magnetic Force Between Two Balls](https://leetcode.com/problems/magnetic-force-between-two-balls/)
- [Single Element in a Sorted Array](https://leetcode.com/problems/single-element-in-a-sorted-array/)

### 🔴 Stretch
- [Median of Two Sorted Arrays](https://leetcode.com/problems/median-of-two-sorted-arrays/)
- [Split Array Largest Sum](https://leetcode.com/problems/split-array-largest-sum/)
- [Find K-th Smallest Pair Distance](https://leetcode.com/problems/find-k-th-smallest-pair-distance/)
- [Kth Smallest Element in a Sorted Matrix](https://leetcode.com/problems/kth-smallest-element-in-a-sorted-matrix/)
- [Minimize Max Distance to Gas Station](https://leetcode.com/problems/minimize-max-distance-to-gas-station/) (premium; binary search on doubles)

!!! quip "Before you go"
    If your loop never ends, you wrote `lo = mid` somewhere. Every binary searcher has that scar.
