# Prefix Sums

Precompute cumulative sums once, then answer any range sum in O(1). Combine with a HashMap to handle **negative numbers** where a sliding window fails.

!!! quip "Commentary"
    Prefix sums: do a little homework up front so every later question becomes an O(1) flex.

---

## Signals

- "Sum of range `[i, j]`" asked many times
- "Subarray sum equals / divisible by K", **negatives allowed**
- "Number of subarrays with ..." (count)
- "Equal number of 0s and 1s" (map 0 → −1, then look for sum 0)
- 2D: "sum of a sub-rectangle"

## Mental model

> `sum(i..j) = prefix[j+1] - prefix[i]`
>
> "Is there a subarray ending at `j` with sum `k`?" becomes "**Have I seen a prefix equal to `prefix[j] - k` before?**", which is a HashMap lookup.

Use the **1-indexed** prefix array (`prefix[0] = 0`) to avoid special cases.

---

## Templates

### 1. Range sum query

```java
int[] prefix = new int[n + 1];
for (int i = 0; i < n; i++) prefix[i + 1] = prefix[i] + nums[i];
int rangeSum = prefix[j + 1] - prefix[i];     // sum of nums[i..j] inclusive
```

### 2. Count subarrays with sum K (handles negatives)

```java
public int subarraySum(int[] nums, int k) {
    Map<Integer, Integer> seen = new HashMap<>();
    seen.put(0, 1);                 // the empty prefix
    int sum = 0, count = 0;
    for (int x : nums) {
        sum += x;
        count += seen.getOrDefault(sum - k, 0);
        seen.merge(sum, 1, Integer::sum);
    }
    return count;
}
```

### 3. Longest subarray with sum K: store the *first* index

```java
// e.g. Contiguous Array: longest subarray with equal 0s and 1s
public int findMaxLength(int[] nums) {
    Map<Integer, Integer> firstIdx = new HashMap<>();
    firstIdx.put(0, -1);
    int sum = 0, best = 0;
    for (int i = 0; i < nums.length; i++) {
        sum += nums[i] == 0 ? -1 : 1;
        if (firstIdx.containsKey(sum)) best = Math.max(best, i - firstIdx.get(sum));
        else firstIdx.put(sum, i);          // keep the earliest for the longest length
    }
    return best;
}
```

### 4. Divisible by K: store remainders

```java
public int subarraysDivByK(int[] nums, int k) {
    int[] count = new int[k];
    count[0] = 1;
    int sum = 0, res = 0;
    for (int x : nums) {
        sum += x;
        int mod = ((sum % k) + k) % k;   // fix negative remainders!
        res += count[mod]++;
    }
    return res;
}
```

### 5. 2D prefix sum

```java
// P[r+1][c+1] = sum of rectangle (0,0)..(r,c)
int[][] P = new int[m + 1][n + 1];
for (int r = 0; r < m; r++)
    for (int c = 0; c < n; c++)
        P[r + 1][c + 1] = grid[r][c] + P[r][c + 1] + P[r + 1][c] - P[r][c];

// Sum of rectangle (r1,c1)..(r2,c2) inclusive
int sum = P[r2 + 1][c2 + 1] - P[r1][c2 + 1] - P[r2 + 1][c1] + P[r1][c1];
```

### 6. Difference array: range updates in O(1)

```java
// Add v to every element in [l, r], many times, then read the final array
int[] diff = new int[n + 1];
diff[l] += v; diff[r + 1] -= v;
// finalize
for (int i = 1; i < n; i++) diff[i] += diff[i - 1];   // diff[i] is now the value at i
```

Used in: Car Pooling, Corporate Flight Bookings, "max overlapping intervals" sweeps.

---

## Traps

!!! warning "Trap"
    - Forgetting `seen.put(0, 1)` misses subarrays starting at index 0.
    - In Java, `%` can be negative: `-1 % 5 == -1`. Normalize with `((x % k) + k) % k`.
    - Prefix sums of large values overflow `int`. Use `long`.
    - For "longest", store the **first** occurrence. For "count", store the **frequency**.

---

## Problem ladder

### 🟢 Warm-up
- [Running Sum of 1d Array](https://leetcode.com/problems/running-sum-of-1d-array/)
- [Range Sum Query - Immutable](https://leetcode.com/problems/range-sum-query-immutable/)
- [Find Pivot Index](https://leetcode.com/problems/find-pivot-index/)

### 🟡 Core
- [Subarray Sum Equals K](https://leetcode.com/problems/subarray-sum-equals-k/)
- [Contiguous Array](https://leetcode.com/problems/contiguous-array/)
- [Subarray Sums Divisible by K](https://leetcode.com/problems/subarray-sums-divisible-by-k/)
- [Continuous Subarray Sum](https://leetcode.com/problems/continuous-subarray-sum/)
- [Range Sum Query 2D - Immutable](https://leetcode.com/problems/range-sum-query-2d-immutable/)
- [Car Pooling](https://leetcode.com/problems/car-pooling/): difference array
- [Product of Array Except Self](https://leetcode.com/problems/product-of-array-except-self/)

### 🔴 Stretch
- [Maximum Size Subarray Sum Equals k](https://leetcode.com/problems/maximum-size-subarray-sum-equals-k/) (premium)
- [Number of Submatrices That Sum to Target](https://leetcode.com/problems/number-of-submatrices-that-sum-to-target/)
- [Shortest Subarray with Sum at Least K](https://leetcode.com/problems/shortest-subarray-with-sum-at-least-k/)
- [Count of Range Sum](https://leetcode.com/problems/count-of-range-sum/)

!!! quip "Before you go"
    Difference arrays are prefix sums in reverse, like rewinding a film to find where the plot went wrong.
