# Advanced Data Structures

These come up in Hards and online assessments whenever the problem needs **range queries with updates** or **order statistics**. Each template here is short enough to write in an interview.

!!! quip "Commentary"
    Segment trees and Fenwick trees: for when a plain array has commitment issues with range queries.

---

## When do I need these?

| Need | Static array | With point updates | With range updates |
|---|---|---|---|
| Range sum | Prefix sums | **Fenwick tree** | Fenwick (2 trees) / **Segment tree + lazy** |
| Range min/max | **Sparse table** O(1) query | **Segment tree** | Segment tree + lazy |
| Count elements < x seen so far | Sort + binary search | **Fenwick over compressed values** | — |
| k-th smallest in a dynamic set | — | Fenwick binary descent / TreeMap multiset | — |
| Sorted set with duplicates | — | **TreeMap<value, count>** | — |

---

## Fenwick tree (Binary Indexed Tree)

Prefix sums with point updates in O(log n), in 15 lines. **Learn this one first.**

```java
class Fenwick {
    private final long[] tree;            // 1-indexed internally
    Fenwick(int n) { tree = new long[n + 1]; }

    void add(int i, long delta) {         // i is 0-indexed
        for (i++; i < tree.length; i += i & -i) tree[i] += delta;
    }
    long prefix(int i) {                  // sum of [0..i]
        long s = 0;
        for (i++; i > 0; i -= i & -i) s += tree[i];
        return s;
    }
    long range(int l, int r) { return prefix(r) - (l > 0 ? prefix(l - 1) : 0); }
}
```

**Why `i & -i`?** It's the lowest set bit. Each index covers a block of that size, so updates climb up through the blocks and queries hop down through them.

### Classic use: count smaller elements to the right

```java
public List<Integer> countSmaller(int[] nums) {
    int[] sorted = Arrays.stream(nums).distinct().sorted().toArray();   // coordinate compression
    Fenwick bit = new Fenwick(sorted.length);
    Integer[] res = new Integer[nums.length];
    for (int i = nums.length - 1; i >= 0; i--) {                        // scan from the right
        int rank = Arrays.binarySearch(sorted, nums[i]);
        res[i] = rank > 0 ? (int) bit.prefix(rank - 1) : 0;             // count of strictly smaller
        bit.add(rank, 1);
    }
    return Arrays.asList(res);
}
```

This is the template for **inversion counting**, *Count of Range Sum*, *Create Sorted Array through Instructions*, *Count Good Triplets in an Array*, and more.

---

## Segment tree

Handles any **associative** operation (sum, min, max, gcd) over ranges, with updates.

### Point update, range query (iterative, compact)

```java
class SegTree {
    private final int n;
    private final int[] t;
    SegTree(int[] a) {
        n = a.length; t = new int[2 * n];
        for (int i = 0; i < n; i++) t[n + i] = a[i];
        for (int i = n - 1; i > 0; i--) t[i] = Math.max(t[2 * i], t[2 * i + 1]);
    }
    void set(int i, int v) {
        for (t[i += n] = v; i > 1; i >>= 1) t[i >> 1] = Math.max(t[i], t[i ^ 1]);
    }
    int query(int l, int r) {            // max on [l, r] inclusive
        int res = Integer.MIN_VALUE;
        for (l += n, r += n + 1; l < r; l >>= 1, r >>= 1) {
            if ((l & 1) == 1) res = Math.max(res, t[l++]);
            if ((r & 1) == 1) res = Math.max(res, t[--r]);
        }
        return res;
    }
}
```

### Range add, range sum (recursive with lazy propagation)

```java
class LazySegTree {
    private final long[] sum, lazy;
    private final int n;
    LazySegTree(int n) { this.n = n; sum = new long[4 * n]; lazy = new long[4 * n]; }

    void add(int l, int r, long v) { add(1, 0, n - 1, l, r, v); }
    long query(int l, int r) { return query(1, 0, n - 1, l, r); }

    private void add(int node, int lo, int hi, int l, int r, long v) {
        if (r < lo || hi < l) return;
        if (l <= lo && hi <= r) { apply(node, lo, hi, v); return; }
        push(node, lo, hi);
        int mid = (lo + hi) / 2;
        add(2 * node, lo, mid, l, r, v);
        add(2 * node + 1, mid + 1, hi, l, r, v);
        sum[node] = sum[2 * node] + sum[2 * node + 1];
    }
    private long query(int node, int lo, int hi, int l, int r) {
        if (r < lo || hi < l) return 0;
        if (l <= lo && hi <= r) return sum[node];
        push(node, lo, hi);
        int mid = (lo + hi) / 2;
        return query(2 * node, lo, mid, l, r) + query(2 * node + 1, mid + 1, hi, l, r);
    }
    private void apply(int node, int lo, int hi, long v) { sum[node] += v * (hi - lo + 1); lazy[node] += v; }
    private void push(int node, int lo, int hi) {
        if (lazy[node] != 0) {
            int mid = (lo + hi) / 2;
            apply(2 * node, lo, mid, lazy[node]);
            apply(2 * node + 1, mid + 1, hi, lazy[node]);
            lazy[node] = 0;
        }
    }
}
```

!!! note
    In interviews, a segment tree is rarely *required*, but when it's the intended solution (e.g. *Falling Squares*, *Range Module*, *Count of Range Sum*, *Longest Increasing Subsequence II*), writing one cleanly is a strong hire signal.

---

## Sparse table: O(1) range min/max on a static array

```java
class SparseTable {
    private final int[][] st;
    private final int[] log;
    SparseTable(int[] a) {
        int n = a.length, K = 32 - Integer.numberOfLeadingZeros(n);
        st = new int[K][n]; log = new int[n + 1];
        for (int i = 2; i <= n; i++) log[i] = log[i / 2] + 1;
        st[0] = a.clone();
        for (int k = 1; k < K; k++)
            for (int i = 0; i + (1 << k) <= n; i++)
                st[k][i] = Math.min(st[k - 1][i], st[k - 1][i + (1 << (k - 1))]);
    }
    int min(int l, int r) {                 // inclusive
        int k = log[r - l + 1];
        return Math.min(st[k][l], st[k][r - (1 << k) + 1]);   // two overlapping blocks
    }
}
```

O(n log n) to build, O(1) per query. It works for min/max/gcd (where overlap doesn't matter), **not** for sum.

---

## Ordered multiset in Java

Java has no built-in multiset. Use `TreeMap<Integer, Integer>` (value → count):

```java
class MultiSet {
    private final TreeMap<Integer, Integer> map = new TreeMap<>();
    private int size = 0;
    void add(int x) { map.merge(x, 1, Integer::sum); size++; }
    boolean remove(int x) {
        Integer c = map.get(x);
        if (c == null) return false;
        if (c == 1) map.remove(x); else map.put(x, c - 1);
        size--; return true;
    }
    int min() { return map.firstKey(); }
    int max() { return map.lastKey(); }
    Integer floor(int x) { return map.floorKey(x); }
    int size() { return size; }
}
```

Uses: *Sliding Window Median* (two multisets), *Contains Duplicate III*, *Find Servers That Handled Most Requests*, a skyline with deletions.

### k-th smallest with a Fenwick tree (binary descent)

When values are compressed into `0..n-1` and you need the k-th smallest of a dynamic multiset in O(log n):

```java
// requires the internal 1-indexed tree of the Fenwick above; k is 1-based
int kth(long[] tree, int k) {
    int pos = 0, LOG = Integer.highestOneBit(tree.length - 1);
    for (int step = LOG; step > 0; step >>= 1) {
        if (pos + step < tree.length && tree[pos + step] < k) {
            pos += step;
            k -= tree[pos];
        }
    }
    return pos;      // 0-indexed value rank
}
```

---

## Monotonic deque + DP (window max in O(1) amortized)

```java
// Constrained Subsequence Sum: dp[i] = nums[i] + max(0, max(dp[i-k..i-1]))
public int constrainedSubsetSum(int[] nums, int k) {
    int n = nums.length, best = Integer.MIN_VALUE;
    int[] dp = new int[n];
    Deque<Integer> dq = new ArrayDeque<>();        // indices, dp values decreasing
    for (int i = 0; i < n; i++) {
        if (!dq.isEmpty() && dq.peekFirst() < i - k) dq.pollFirst();
        dp[i] = nums[i] + (dq.isEmpty() ? 0 : Math.max(0, dp[dq.peekFirst()]));
        while (!dq.isEmpty() && dp[dq.peekLast()] <= dp[i]) dq.pollLast();
        dq.offerLast(i);
        best = Math.max(best, dp[i]);
    }
    return best;
}
```

---

## Problem ladder

### 🟡 Core
- [Range Sum Query - Mutable](https://leetcode.com/problems/range-sum-query-mutable/): Fenwick or segment tree
- [Count of Smaller Numbers After Self](https://leetcode.com/problems/count-of-smaller-numbers-after-self/): BIT + compression
- [Sliding Window Median](https://leetcode.com/problems/sliding-window-median/): multisets
- [Constrained Subsequence Sum](https://leetcode.com/problems/constrained-subsequence-sum/): deque + DP
- [My Calendar II](https://leetcode.com/problems/my-calendar-ii/)
- [Range Module](https://leetcode.com/problems/range-module/): TreeMap intervals

### 🔴 Stretch
- [Create Sorted Array through Instructions](https://leetcode.com/problems/create-sorted-array-through-instructions/)
- [Count Good Triplets in an Array](https://leetcode.com/problems/count-good-triplets-in-an-array/)
- [Falling Squares](https://leetcode.com/problems/falling-squares/): segment tree + compression
- [Longest Increasing Subsequence II](https://leetcode.com/problems/longest-increasing-subsequence-ii/): segment tree over values
- [Rectangle Area II](https://leetcode.com/problems/rectangle-area-ii/)
- [Booking Concert Tickets in Groups](https://leetcode.com/problems/booking-concert-tickets-in-groups/): segment tree with max + sum

!!! quip "Before you go"
    Fenwick trees run on `i & -i`, and nobody fully trusts it the first time. It works. It has always worked. Don't ask questions.
