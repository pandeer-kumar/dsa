# Sliding Window

A contiguous range `[l, r]` that **grows on the right** and **shrinks on the left**, so each element enters and leaves once: O(n).

!!! quip "Commentary"
    The sliding window pattern: expand when things are good, shrink when they're not. Honestly decent life advice.

---

## Signals

- "Longest / shortest / count of **subarray** or **substring**" (contiguous!)
- "...with at most K distinct", "...without repeating characters", "...sum ≥ target"
- "Every window of size k" (fixed window)
- Contains a permutation / anagram of `p`

## Mental model

> Expand `r` one step at a time. While the window is **invalid**, shrink from `l`. Update the answer whenever the window is valid.

It works **only if the validity is monotonic**: if a window is invalid, every larger window containing it is also invalid. That's why a sliding window **fails with negative numbers** for sum problems (a larger window could have a smaller sum). Use [prefix sums](prefix-sum.md) there instead.

---

## Templates

### 1. Variable window: longest valid

```java
// Longest Substring Without Repeating Characters
public int lengthOfLongestSubstring(String s) {
    int[] count = new int[128];
    int l = 0, best = 0;
    for (int r = 0; r < s.length(); r++) {
        char c = s.charAt(r);
        count[c]++;
        while (count[c] > 1) {          // window invalid → shrink
            count[s.charAt(l)]--;
            l++;
        }
        best = Math.max(best, r - l + 1);   // window valid → record
    }
    return best;
}
```

### 2. Variable window: shortest valid

```java
// Minimum Size Subarray Sum: shortest subarray with sum >= target (positives only)
public int minSubArrayLen(int target, int[] nums) {
    int l = 0, sum = 0, best = Integer.MAX_VALUE;
    for (int r = 0; r < nums.length; r++) {
        sum += nums[r];
        while (sum >= target) {          // valid → record, then try shrinking
            best = Math.min(best, r - l + 1);
            sum -= nums[l++];
        }
    }
    return best == Integer.MAX_VALUE ? 0 : best;
}
```

!!! note
    **Longest:** shrink *while invalid*, record *after* the loop. **Shortest:** shrink *while valid*, record *inside* the loop.

### 3. Fixed-size window

```java
// Max average / max sum of any window of size k
int sum = 0, best = Integer.MIN_VALUE;
for (int r = 0; r < nums.length; r++) {
    sum += nums[r];
    if (r >= k) sum -= nums[r - k];        // drop the element that left
    if (r >= k - 1) best = Math.max(best, sum);
}
```

### 4. "Exactly K" = atMost(K) − atMost(K−1)

```java
// Subarrays with exactly K distinct integers
public int subarraysWithKDistinct(int[] nums, int k) {
    return atMost(nums, k) - atMost(nums, k - 1);
}
private int atMost(int[] nums, int k) {
    Map<Integer, Integer> count = new HashMap<>();
    int l = 0, res = 0;
    for (int r = 0; r < nums.length; r++) {
        if (count.merge(nums[r], 1, Integer::sum) == 1) k--;   // new distinct
        while (k < 0) {
            if (count.merge(nums[l], -1, Integer::sum) == 0) k++;
            l++;
        }
        res += r - l + 1;     // number of valid subarrays ending at r
    }
    return res;
}
```

`res += r - l + 1` is the counting trick: every subarray ending at `r` and starting anywhere in `[l, r]` is valid.

### 5. Window with a "need" map (Minimum Window Substring)

```java
public String minWindow(String s, String t) {
    int[] need = new int[128];
    for (char c : t.toCharArray()) need[c]++;
    int missing = t.length(), l = 0, bestL = 0, bestLen = Integer.MAX_VALUE;
    for (int r = 0; r < s.length(); r++) {
        if (need[s.charAt(r)]-- > 0) missing--;      // this char was still needed
        while (missing == 0) {                        // valid → try to shrink
            if (r - l + 1 < bestLen) { bestLen = r - l + 1; bestL = l; }
            if (++need[s.charAt(l)] > 0) missing++;   // we just lost a needed char
            l++;
        }
    }
    return bestLen == Integer.MAX_VALUE ? "" : s.substring(bestL, bestL + bestLen);
}
```

### 6. Monotonic deque: max of every window

```java
public int[] maxSlidingWindow(int[] nums, int k) {
    Deque<Integer> dq = new ArrayDeque<>();   // indices; values decreasing front → back
    int[] res = new int[nums.length - k + 1];
    for (int r = 0; r < nums.length; r++) {
        while (!dq.isEmpty() && nums[dq.peekLast()] <= nums[r]) dq.pollLast(); // useless now
        dq.offerLast(r);
        if (dq.peekFirst() <= r - k) dq.pollFirst();                           // out of window
        if (r >= k - 1) res[r - k + 1] = nums[dq.peekFirst()];
    }
    return res;
}
```

---

## Worked example: Longest Repeating Character Replacement

> String of uppercase letters; you may replace at most `k` characters. Longest substring of a single repeated letter? `"AABABBA", k=1 → 4`.

**Reading:** "longest substring" + a condition → sliding window. **What makes a window valid?** `windowLength - countOfMostFrequentChar ≤ k`, i.e. the characters we'd have to replace fit in the budget.

```java
public int characterReplacement(String s, int k) {
    int[] count = new int[26];
    int l = 0, maxFreq = 0, best = 0;
    for (int r = 0; r < s.length(); r++) {
        maxFreq = Math.max(maxFreq, ++count[s.charAt(r) - 'A']);
        while ((r - l + 1) - maxFreq > k) {
            count[s.charAt(l) - 'A']--;
            l++;
        }
        best = Math.max(best, r - l + 1);
    }
    return best;
}
```

Subtle point: `maxFreq` is never decreased when shrinking. That's fine, because the answer only grows when a *bigger* `maxFreq` appears. A great thing to explain in an interview.

---

## Traps

!!! warning "Trap"
    - Negative numbers break "sum" windows. Use prefix sum + HashMap.
    - Forgetting to clean up map entries at count 0 when the logic depends on `map.size()`.
    - Off-by-one in the window length: it's `r - l + 1`.
    - Comparing `Integer` counts with `==` (see [Gotchas](../java/gotchas.md)).

---

## Problem ladder

### 🟢 Warm-up
- [Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/)
- [Maximum Average Subarray I](https://leetcode.com/problems/maximum-average-subarray-i/)
- [Contains Duplicate II](https://leetcode.com/problems/contains-duplicate-ii/)
- [Minimum Recolors to Get K Consecutive Black Blocks](https://leetcode.com/problems/minimum-recolors-to-get-k-consecutive-black-blocks/)

### 🟡 Core
- [Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/)
- [Longest Repeating Character Replacement](https://leetcode.com/problems/longest-repeating-character-replacement/)
- [Permutation in String](https://leetcode.com/problems/permutation-in-string/)
- [Find All Anagrams in a String](https://leetcode.com/problems/find-all-anagrams-in-a-string/)
- [Minimum Size Subarray Sum](https://leetcode.com/problems/minimum-size-subarray-sum/)
- [Max Consecutive Ones III](https://leetcode.com/problems/max-consecutive-ones-iii/)
- [Fruit Into Baskets](https://leetcode.com/problems/fruit-into-baskets/)
- [Subarray Product Less Than K](https://leetcode.com/problems/subarray-product-less-than-k/)
- [Frequency of the Most Frequent Element](https://leetcode.com/problems/frequency-of-the-most-frequent-element/)

### 🔴 Stretch
- [Minimum Window Substring](https://leetcode.com/problems/minimum-window-substring/)
- [Sliding Window Maximum](https://leetcode.com/problems/sliding-window-maximum/)
- [Subarrays with K Different Integers](https://leetcode.com/problems/subarrays-with-k-different-integers/)
- [Shortest Subarray with Sum at Least K](https://leetcode.com/problems/shortest-subarray-with-sum-at-least-k/): negatives → prefix sums + monotonic deque
- [Sliding Window Median](https://leetcode.com/problems/sliding-window-median/): two heaps or TreeMap

!!! quip "Before you go"
    Variable windows are like elastic waistbands: they grow when needed and shrink when you've had enough.
