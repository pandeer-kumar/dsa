# Sorting

Sorting is less about writing sort algorithms and more about **what becomes easy once data is sorted**. Learn both.

!!! quip "Commentary"
    Sorting: the first thing you learn, the last thing you think of, and somehow the key to a third of all medium problems.

---

## The mental model

> **Sorting buys you structure for O(n log n).** Once the data is sorted:
> - equal elements sit **next to each other** → duplicates and grouping are trivial
> - you can use **two pointers** from both ends → pair sums
> - you can **binary search**
> - overlapping intervals become **adjacent**
> - greedy choices become obvious ("always take the smallest/earliest")

So when you read a problem, ask: **"If this input were sorted, would the problem be easy?"** If yes, and the output doesn't depend on the original order (or you can carry indices along), sort first. The O(n log n) cost is almost always acceptable (see [constraints](../framework.md#step-2-constraints-tell-you-the-algorithm)).

### Signals

- "Find duplicates / group similar items" → sort, then compare neighbors
- "Pairs / triplets with sum" → sort + two pointers
- "Intervals / meetings / schedules" → sort by start (or end)
- "Arrange to form the largest/smallest ..." → **custom comparator**
- "K-th largest / smallest" → sort (O(n log n)), heap (O(n log k)), or quickselect (O(n))
- Values in a small range (0..k) → **counting sort**, O(n + k)
- Values are a permutation of 1..n → **cyclic sort**, O(n)

---

## How to get unstuck on a sorting question

Work through this checklist:

1. **Is it "sort by a custom rule"?** Then the entire problem is writing the comparator. Ask: *given two elements `a` and `b`, which one comes first and why?* Write that as `compare(a, b)`.
2. **Is it "sort, then scan"?** Then the problem is the scan after sorting. Sort and look at neighbors, or use two pointers.
3. **Is it "implement a sort / partition"?** Then it's merge sort, quicksort partition, counting sort, or Dutch flag. Use the templates below.
4. **Is it "sort but faster than n log n"?** Small value range → counting/bucket sort. Values 1..n → cyclic sort. Only the k-th element is needed → quickselect.

---

## Built-in sorting in Java (90% of real usage)

```java
Arrays.sort(nums);                                        // int[] ascending
Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0])); // int[][] by first col
Collections.sort(list);                                   // List ascending
list.sort(Comparator.reverseOrder());                     // List descending
Arrays.sort(strs, (a, b) -> (b + a).compareTo(a + b));    // String[] custom
```

See [Arrays, Strings & Sorting](../java/arrays-strings.md#sorting-with-custom-order) for the full comparator cookbook.

### Writing a comparator without panic

A comparator answers: **"should `a` come before `b`?"**

- return **negative** → `a` first
- return **positive** → `b` first
- return **0** → tie

```java
(a, b) -> Integer.compare(a, b)     // ascending  (small first)
(a, b) -> Integer.compare(b, a)     // descending (swap the arguments!)
```

Multi-key: compare the first key. If it ties, compare the second.

```java
(a, b) -> {
    if (a.score != b.score) return Integer.compare(b.score, a.score); // score desc
    return a.name.compareTo(b.name);                                  // name asc
}
```

---

## Templates you must be able to write

### Merge sort: stable, O(n log n), the basis for "count inversions"

```java
public void mergeSort(int[] a, int lo, int hi, int[] tmp) {   // sorts [lo, hi]
    if (lo >= hi) return;
    int mid = lo + (hi - lo) / 2;
    mergeSort(a, lo, mid, tmp);
    mergeSort(a, mid + 1, hi, tmp);
    // merge two sorted halves [lo..mid] and [mid+1..hi]
    int i = lo, j = mid + 1, k = lo;
    while (i <= mid && j <= hi) tmp[k++] = (a[i] <= a[j]) ? a[i++] : a[j++];
    while (i <= mid) tmp[k++] = a[i++];
    while (j <= hi)  tmp[k++] = a[j++];
    for (k = lo; k <= hi; k++) a[k] = tmp[k];
}
// call: mergeSort(nums, 0, nums.length - 1, new int[nums.length]);
```

**Why it matters:** during the merge, when you take `a[j]` from the right half, every remaining element in the left half (`mid - i + 1` of them) is **greater** than it. That's how you count inversions and solve *Count of Smaller Numbers After Self* and *Reverse Pairs* in O(n log n).

### Quicksort partition (Lomuto): the basis for quickselect

```java
// Places pivot at its final sorted index; returns that index.
private int partition(int[] a, int lo, int hi) {
    int pivotIdx = lo + new Random().nextInt(hi - lo + 1);   // random pivot avoids O(n^2)
    swap(a, pivotIdx, hi);
    int pivot = a[hi], store = lo;
    for (int i = lo; i < hi; i++) {
        if (a[i] < pivot) swap(a, i, store++);
    }
    swap(a, store, hi);
    return store;
}

public void quickSort(int[] a, int lo, int hi) {
    if (lo >= hi) return;
    int p = partition(a, lo, hi);
    quickSort(a, lo, p - 1);
    quickSort(a, p + 1, hi);
}

private void swap(int[] a, int i, int j) { int t = a[i]; a[i] = a[j]; a[j] = t; }
```

### Quickselect: k-th smallest in O(n) on average

```java
// k is 0-indexed: k = 0 → smallest. For k-th LARGEST use k = n - k_largest.
public int quickSelect(int[] a, int k) {
    int lo = 0, hi = a.length - 1;
    while (true) {
        int p = partition(a, lo, hi);
        if (p == k) return a[p];
        if (p < k) lo = p + 1; else hi = p - 1;
    }
}
```

### Counting sort: O(n + k) when values are in a small range

```java
public void countingSort(int[] a, int maxVal) {        // 0 <= a[i] <= maxVal
    int[] count = new int[maxVal + 1];
    for (int x : a) count[x]++;
    int idx = 0;
    for (int v = 0; v <= maxVal; v++)
        while (count[v]-- > 0) a[idx++] = v;
}
```

### Bucket sort by frequency: Top K Frequent in O(n)

```java
public int[] topKFrequent(int[] nums, int k) {
    Map<Integer, Integer> freq = new HashMap<>();
    for (int x : nums) freq.merge(x, 1, Integer::sum);
    List<Integer>[] buckets = new List[nums.length + 1];   // index = frequency
    for (var e : freq.entrySet()) {
        int f = e.getValue();
        if (buckets[f] == null) buckets[f] = new ArrayList<>();
        buckets[f].add(e.getKey());
    }
    int[] res = new int[k]; int i = 0;
    for (int f = nums.length; f >= 0 && i < k; f--)
        if (buckets[f] != null)
            for (int x : buckets[f]) { if (i < k) res[i++] = x; }
    return res;
}
```

### Dutch National Flag: 3-way partition in one pass

```java
// Sort Colors: 0s, 1s, 2s
public void sortColors(int[] a) {
    int lo = 0, mid = 0, hi = a.length - 1;
    // invariant: [0,lo) = 0s, [lo,mid) = 1s, (hi,end] = 2s, [mid,hi] = unknown
    while (mid <= hi) {
        if (a[mid] == 0) swap(a, lo++, mid++);
        else if (a[mid] == 1) mid++;
        else swap(a, mid, hi--);       // don't advance mid: the swapped-in value is unchecked
    }
}
```

### Cyclic sort: values in 1..n, O(n), O(1) space

```java
// Put each value v at index v-1. Then the first index i with a[i] != i+1 is the answer.
public int firstMissingPositive(int[] a) {
    int n = a.length;
    for (int i = 0; i < n; i++) {
        while (a[i] > 0 && a[i] <= n && a[a[i] - 1] != a[i]) swap(a, i, a[i] - 1);
    }
    for (int i = 0; i < n; i++) if (a[i] != i + 1) return i + 1;
    return n + 1;
}
```

### Insertion sort (know it conceptually)

O(n²), but O(n) on nearly sorted data and stable. TimSort uses it for small runs. You'll rarely code it in interviews, but you might be asked *"which sort would you use for nearly sorted data?"*

---

## Worked example: Largest Number (custom comparator)

> Given `[3, 30, 34, 5, 9]`, arrange them to form the largest number → `"9534330"`.

**Reading:** "arrange to form the largest" means a custom sort. **Which of `a`, `b` goes first?** Compare the two concatenations: `a+b` vs `b+a`. `"3"+"30" = "330"` beats `"30"+"3" = "303"`, so 3 goes before 30.

```java
public String largestNumber(int[] nums) {
    String[] s = new String[nums.length];
    for (int i = 0; i < nums.length; i++) s[i] = String.valueOf(nums[i]);
    Arrays.sort(s, (a, b) -> (b + a).compareTo(a + b));   // descending by concatenation
    if (s[0].equals("0")) return "0";                     // all zeros edge case
    return String.join("", s);
}
```

**Trap:** `[0, 0]` must return `"0"`, not `"00"`.

## Worked example: Count of Smaller Numbers After Self (merge sort)

> For each `nums[i]`, count how many elements to its right are smaller. n ≤ 10⁵, so O(n²) is out.

**Reading:** "for each element, count elements to the right that are smaller" counts *inversions per element*. Use merge sort over **indices** so you know whose count to increase.

```java
public List<Integer> countSmaller(int[] nums) {
    int n = nums.length;
    int[] idx = new int[n], tmp = new int[n], count = new int[n];
    for (int i = 0; i < n; i++) idx[i] = i;
    sort(nums, idx, tmp, count, 0, n - 1);
    List<Integer> res = new ArrayList<>();
    for (int c : count) res.add(c);
    return res;
}

private void sort(int[] nums, int[] idx, int[] tmp, int[] count, int lo, int hi) {
    if (lo >= hi) return;
    int mid = lo + (hi - lo) / 2;
    sort(nums, idx, tmp, count, lo, mid);
    sort(nums, idx, tmp, count, mid + 1, hi);
    int i = lo, j = mid + 1, k = lo, rightSmaller = 0;
    while (i <= mid && j <= hi) {
        if (nums[idx[j]] < nums[idx[i]]) { rightSmaller++; tmp[k++] = idx[j++]; }
        else { count[idx[i]] += rightSmaller; tmp[k++] = idx[i++]; }
    }
    while (i <= mid) { count[idx[i]] += rightSmaller; tmp[k++] = idx[i++]; }
    while (j <= hi) tmp[k++] = idx[j++];
    for (k = lo; k <= hi; k++) idx[k] = tmp[k];
}
```

---

## Traps

!!! warning "Trap"
    - `(a, b) -> a - b` overflows for large or negative values. Use `Integer.compare`.
    - Sorting destroys the original indices. If the output needs indices (e.g. Two Sum), sort an index array or store `int[]{value, index}` pairs.
    - `Arrays.sort(int[])` has no comparator overload. Use `Integer[]` or sort `int[][]`.
    - Quicksort without a random pivot degrades to O(n²) on sorted input, and some LeetCode tests are built to hit that.
    - In Dutch flag, after swapping with `hi`, **don't** advance `mid`.

---

## Complexity comparison

| Sort | Best | Avg | Worst | Space | Stable |
|---|---|---|---|---|---|
| Insertion | O(n) | O(n²) | O(n²) | O(1) | ✅ |
| Merge | O(n log n) | O(n log n) | O(n log n) | O(n) | ✅ |
| Quick | O(n log n) | O(n log n) | O(n²) | O(log n) | ❌ |
| Heap | O(n log n) | O(n log n) | O(n log n) | O(1) | ❌ |
| Counting | O(n + k) | O(n + k) | O(n + k) | O(k) | ✅ |
| TimSort (Java objects) | O(n) | O(n log n) | O(n log n) | O(n) | ✅ |

---

## Problem ladder

### 🟢 Warm-up (rebuild confidence)
- [Contains Duplicate](https://leetcode.com/problems/contains-duplicate/): sort and compare neighbors, then redo it with a HashSet
- [Valid Anagram](https://leetcode.com/problems/valid-anagram/): sort both, or count chars
- [Merge Sorted Array](https://leetcode.com/problems/merge-sorted-array/): merge from the **back**
- [Relative Sort Array](https://leetcode.com/problems/relative-sort-array/): counting sort / custom comparator
- [Sort Array By Parity](https://leetcode.com/problems/sort-array-by-parity/): two-pointer partition
- [Missing Number](https://leetcode.com/problems/missing-number/): cyclic sort, or math/XOR

### 🟡 Core
- [Sort an Array](https://leetcode.com/problems/sort-an-array/): **implement merge sort AND quicksort**
- [Sort Colors](https://leetcode.com/problems/sort-colors/): Dutch flag
- [Kth Largest Element in an Array](https://leetcode.com/problems/kth-largest-element-in-an-array/): heap, then quickselect
- [Top K Frequent Elements](https://leetcode.com/problems/top-k-frequent-elements/): bucket sort
- [Sort Characters By Frequency](https://leetcode.com/problems/sort-characters-by-frequency/)
- [Largest Number](https://leetcode.com/problems/largest-number/): comparator
- [Merge Intervals](https://leetcode.com/problems/merge-intervals/): sort by start
- [H-Index](https://leetcode.com/problems/h-index/): sort or counting
- [Find All Duplicates in an Array](https://leetcode.com/problems/find-all-duplicates-in-an-array/): cyclic sort / index marking
- [Custom Sort String](https://leetcode.com/problems/custom-sort-string/)
- [Non-overlapping Intervals](https://leetcode.com/problems/non-overlapping-intervals/): sort by end + greedy
- [Car Fleet](https://leetcode.com/problems/car-fleet/): sort by position + stack thinking

### 🔴 Stretch (FAANG-hard)
- [First Missing Positive](https://leetcode.com/problems/first-missing-positive/): cyclic sort, O(1) space
- [Count of Smaller Numbers After Self](https://leetcode.com/problems/count-of-smaller-numbers-after-self/): merge sort
- [Reverse Pairs](https://leetcode.com/problems/reverse-pairs/): merge sort
- [Maximum Gap](https://leetcode.com/problems/maximum-gap/): bucket sort (pigeonhole)
- [Wiggle Sort II](https://leetcode.com/problems/wiggle-sort-ii/): quickselect + virtual indexing
- [Count of Range Sum](https://leetcode.com/problems/count-of-range-sum/): prefix sums + merge sort

!!! quip "Before you go"
    Bogosort is technically a sorting algorithm, in the same way that lottery tickets are technically a retirement plan.
