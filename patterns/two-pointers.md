# Two Pointers

Two indices that move **towards each other** or **in the same direction**, removing a whole inner loop.

!!! quip "Commentary"
    Two pointers walk into a sorted array. One says "too big", the other says "too small". They meet in the middle and find the answer. Romantic.

---

## Signals

- The array is **sorted**, or you can sort it
- "Pair / triplet that sums to X" (in sorted data)
- "Palindrome", "reverse", "compare from both ends"
- "Remove duplicates / move zeros **in place**"
- "Merge two sorted arrays/lists"
- Linked list cycles and midpoints (fast/slow, see [Linked Lists](linked-list.md))

## Mental model

> At every step, **one pointer move is provably safe**: you can discard an element because it can't be part of any better answer. That proof is why O(n²) becomes O(n).

Example: sorted array, `nums[l] + nums[r] > target`. Pairing `nums[r]` with anything ≥ `nums[l]` is also too big, so `r` can never be part of an answer and you can discard it: `r--`.

---

## Templates

### 1. Opposite ends (converging)

```java
// Two Sum II (sorted input)
public int[] twoSum(int[] nums, int target) {
    int l = 0, r = nums.length - 1;
    while (l < r) {
        int sum = nums[l] + nums[r];
        if (sum == target) return new int[]{l + 1, r + 1};
        if (sum < target) l++;      // need bigger
        else r--;                   // need smaller
    }
    return new int[0];
}
```

### 2. Same direction (read / write pointers)

```java
// Remove duplicates from sorted array in place; return new length
public int removeDuplicates(int[] nums) {
    int write = 0;
    for (int read = 0; read < nums.length; read++) {
        if (write == 0 || nums[read] != nums[write - 1]) nums[write++] = nums[read];
    }
    return write;
}
// Move Zeroes: same idea, keep non-zeros, then fill the rest with 0
```

### 3. Fix one + two pointers (k-sum)

```java
// 3Sum: all unique triplets summing to 0
public List<List<Integer>> threeSum(int[] nums) {
    Arrays.sort(nums);
    List<List<Integer>> res = new ArrayList<>();
    for (int i = 0; i < nums.length - 2; i++) {
        if (i > 0 && nums[i] == nums[i - 1]) continue;       // skip duplicate anchors
        if (nums[i] > 0) break;                               // pruning
        int l = i + 1, r = nums.length - 1;
        while (l < r) {
            int sum = nums[i] + nums[l] + nums[r];
            if (sum < 0) l++;
            else if (sum > 0) r--;
            else {
                res.add(List.of(nums[i], nums[l], nums[r]));
                l++; r--;
                while (l < r && nums[l] == nums[l - 1]) l++;  // skip duplicate l
            }
        }
    }
    return res;
}
```

### 4. Greedy squeeze (Container With Most Water)

```java
public int maxArea(int[] h) {
    int l = 0, r = h.length - 1, best = 0;
    while (l < r) {
        best = Math.max(best, Math.min(h[l], h[r]) * (r - l));
        if (h[l] < h[r]) l++; else r--;   // the shorter wall limits us, so move it
    }
    return best;
}
```

Why moving the shorter side is safe: keeping the shorter wall and moving the other one inward can only reduce the width, and the height is still capped by the shorter wall. So every remaining pair containing the shorter wall is worse, and you can discard it.

### 5. Palindrome check with skipping

```java
public boolean isPalindrome(String s) {
    int l = 0, r = s.length() - 1;
    while (l < r) {
        while (l < r && !Character.isLetterOrDigit(s.charAt(l))) l++;
        while (l < r && !Character.isLetterOrDigit(s.charAt(r))) r--;
        if (Character.toLowerCase(s.charAt(l)) != Character.toLowerCase(s.charAt(r))) return false;
        l++; r--;
    }
    return true;
}
```

---

## Worked example: Trapping Rain Water

> Given heights, compute the trapped water. `[0,1,0,2,1,0,1,3,2,1,2,1] → 6`.

**Reading:** water above index `i` = `min(maxLeft[i], maxRight[i]) - h[i]`. The brute force recomputes both maxes for each `i`: O(n²). Precomputing prefix-max and suffix-max arrays gives O(n) time and O(n) space.

**Two-pointer insight:** if `leftMax < rightMax`, the water at `l` is bounded by `leftMax` no matter what lies between, so you can settle `l` now.

```java
public int trap(int[] h) {
    int l = 0, r = h.length - 1, leftMax = 0, rightMax = 0, water = 0;
    while (l < r) {
        if (h[l] < h[r]) {
            leftMax = Math.max(leftMax, h[l]);
            water += leftMax - h[l];
            l++;
        } else {
            rightMax = Math.max(rightMax, h[r]);
            water += rightMax - h[r];
            r--;
        }
    }
    return water;
}
// O(n) time, O(1) space
```

---

## Traps

!!! warning "Trap"
    - `while (l < r)` vs `while (l <= r)`: for pairs you need two *different* elements, so use `<`.
    - In k-sum, skipping duplicates incorrectly is the #1 bug. Skip duplicate **anchors** (`i`) before the loop, and skip duplicate `l` **after** recording a result.
    - Two pointers on an **unsorted** array for pair sum doesn't work. Sort first (you lose indices) or use a HashMap.

---

## Problem ladder

### 🟢 Warm-up
- [Valid Palindrome](https://leetcode.com/problems/valid-palindrome/)
- [Reverse String](https://leetcode.com/problems/reverse-string/)
- [Move Zeroes](https://leetcode.com/problems/move-zeroes/)
- [Remove Duplicates from Sorted Array](https://leetcode.com/problems/remove-duplicates-from-sorted-array/)
- [Squares of a Sorted Array](https://leetcode.com/problems/squares-of-a-sorted-array/)
- [Is Subsequence](https://leetcode.com/problems/is-subsequence/)

### 🟡 Core
- [Two Sum II - Input Array Is Sorted](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/)
- [3Sum](https://leetcode.com/problems/3sum/)
- [3Sum Closest](https://leetcode.com/problems/3sum-closest/)
- [Container With Most Water](https://leetcode.com/problems/container-with-most-water/)
- [Valid Palindrome II](https://leetcode.com/problems/valid-palindrome-ii/)
- [Boats to Save People](https://leetcode.com/problems/boats-to-save-people/)
- [4Sum](https://leetcode.com/problems/4sum/)
- [Next Permutation](https://leetcode.com/problems/next-permutation/)

### 🔴 Stretch
- [Trapping Rain Water](https://leetcode.com/problems/trapping-rain-water/)
- [Number of Subsequences That Satisfy the Given Sum Condition](https://leetcode.com/problems/number-of-subsequences-that-satisfy-the-given-sum-condition/): sort + two pointers + powers of 2
- [Shortest Unsorted Continuous Subarray](https://leetcode.com/problems/shortest-unsorted-continuous-subarray/)

!!! quip "Before you go"
    Not sure whether to move left or right? Ask the sorted order. Sorted arrays are very chatty.
