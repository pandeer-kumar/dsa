# 3 · Sliding Window

A window `[l, r]` over a contiguous subarray or substring. `r` grows the window, and `l` shrinks it whenever the window becomes invalid. Each index enters and leaves at most once, so the pass is O(n).

!!! quip "Commentary"
    Sliding window: the only window in tech you're *allowed* to shrink while people are still looking through it.

Theory and templates: [Sliding Window pattern](../patterns/sliding-window.md)

<span data-sheet-page></span>

!!! tip "The one template"
    ```text
    for r in 0..n-1:
        add a[r] to the window state
        while window is invalid: remove a[l], l++
        update the answer with the window [l, r]
    ```
    "Longest valid" → update after shrinking. "Shortest valid" → update *inside* the shrink loop while it is still valid.

---

### 1. Best Time to Buy and Sell Stock

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="sw:best-time-stock" disabled> Done</label>
[LeetCode 121 ↗](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) <span class="tag">🟢 Easy</span> <span class="tag">running minimum</span>
</div>

**Problem.** Buy one day, sell on a later day. Return the max profit (0 if none).

**Example.** `[7,1,5,3,6,4]` → `5` (buy at 1, sell at 6)

??? question "Hint 1"
    If you sell on day `i`, which buy day is best?

??? question "Hint 2"
    The cheapest price seen **before** day `i`. Track it as you scan.

??? tip "Approach"
    One pass with `minSoFar`. Profit if selling today = `price - minSoFar`. It's a window whose left edge jumps to any new minimum.

??? success "Java solution · O(n) time · O(1) space"
    ```java title="BestTimeStock.java"
    class Solution {
        public int maxProfit(int[] prices) {
            int minSoFar = Integer.MAX_VALUE, best = 0;
            for (int p : prices) {
                minSoFar = Math.min(minSoFar, p);
                best = Math.max(best, p - minSoFar);
            }
            return best;
        }
    }
    ```

---

### 2. Longest Substring Without Repeating Characters

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="sw:longest-no-repeat" disabled> Done</label>
[LeetCode 3 ↗](https://leetcode.com/problems/longest-substring-without-repeating-characters/) <span class="tag">🟡 Medium</span> <span class="tag">variable window + last index</span>
</div>

**Problem.** Length of the longest substring with all distinct characters.

**Example.** `"abcabcbb"` → `3` (`"abc"`)

??? question "Hint 1"
    Grow the window to the right. When the new char is already inside the window, the window is invalid. Where must `l` move?

??? question "Hint 2"
    Remember the last index of every char. On a repeat, jump `l` to `last[c] + 1`, but never move `l` backwards.

??? tip "Approach"
    `l = max(l, last[c] + 1)` handles the case where the repeat is *before* the current window. Then `best = max(best, r - l + 1)`. Use an `int[128]` for ASCII.

??? success "Java solution · O(n) time · O(1) space"
    ```java title="LongestSubstringNoRepeat.java"
    class Solution {
        public int lengthOfLongestSubstring(String s) {
            int[] last = new int[128];
            Arrays.fill(last, -1);
            int l = 0, best = 0;
            for (int r = 0; r < s.length(); r++) {
                char c = s.charAt(r);
                l = Math.max(l, last[c] + 1);
                last[c] = r;
                best = Math.max(best, r - l + 1);
            }
            return best;
        }
    }
    ```

---

### 3. Longest Repeating Character Replacement

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="sw:char-replacement" disabled> Done</label>
[LeetCode 424 ↗](https://leetcode.com/problems/longest-repeating-character-replacement/) <span class="tag">🟡 Medium</span> <span class="tag">window + max frequency</span>
</div>

**Problem.** You may change up to `k` characters (uppercase letters). Return the length of the longest substring of one repeated letter you can get.

**Example.** `s = "AABABBA", k = 1` → `4`

??? question "Hint 1"
    A window can be made uniform if `windowLength - (count of its most frequent char) <= k`.

??? question "Hint 2"
    Keep `maxFreq` as the highest count seen so far. It's fine never to decrease it: the answer only improves when `maxFreq` grows.

??? tip "Approach"
    Grow `r`, update counts and `maxFreq`. While `(r - l + 1) - maxFreq > k`, shrink from the left. The stale `maxFreq` trick works because a window only beats the best answer if some char reaches a new higher frequency.

??? success "Java solution · O(n) time · O(1) space"
    ```java title="CharacterReplacement.java"
    class Solution {
        public int characterReplacement(String s, int k) {
            int[] count = new int[26];
            int l = 0, maxFreq = 0, best = 0;
            for (int r = 0; r < s.length(); r++) {
                maxFreq = Math.max(maxFreq, ++count[s.charAt(r) - 'A']);
                while (r - l + 1 - maxFreq > k) count[s.charAt(l++) - 'A']--;
                best = Math.max(best, r - l + 1);
            }
            return best;
        }
    }
    ```

---

### 4. Permutation in String

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="sw:permutation-in-string" disabled> Done</label>
[LeetCode 567 ↗](https://leetcode.com/problems/permutation-in-string/) <span class="tag">🟡 Medium</span> <span class="tag">fixed-size window</span>
</div>

**Problem.** Does `s2` contain a permutation of `s1` as a substring?

**Example.** `s1 = "ab", s2 = "eidbaooo"` → `true` (`"ba"`)

??? question "Hint 1"
    A permutation of `s1` has the same length and the same letter counts. So slide a window of length `|s1|` over `s2`.

??? question "Hint 2"
    Comparing two `int[26]` arrays on each step is O(26), which is fine. Faster: track how many of the 26 letters currently have equal counts.

??? tip "Approach"
    Fixed window: add `s2[r]`, remove `s2[r - m]` once the window exceeds length `m`, compare counts. The `matches` counter version avoids re-comparing arrays and is a good optimization to mention.

??? success "Java solution · O(26·n) time · O(1) space"
    ```java title="PermutationInString.java"
    class Solution {
        public boolean checkInclusion(String s1, String s2) {
            int m = s1.length();
            if (m > s2.length()) return false;
            int[] need = new int[26], have = new int[26];
            for (char c : s1.toCharArray()) need[c - 'a']++;
            for (int r = 0; r < s2.length(); r++) {
                have[s2.charAt(r) - 'a']++;
                if (r >= m) have[s2.charAt(r - m) - 'a']--;
                if (Arrays.equals(need, have)) return true;
            }
            return false;
        }
    }
    ```

**Follow-up they ask:** "Return all start indices" → Find All Anagrams in a String (LeetCode 438), same code collecting `r - m + 1`.

---

### 5. Max Consecutive Ones III

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="sw:max-ones-iii" disabled> Done</label>
[LeetCode 1004 ↗](https://leetcode.com/problems/max-consecutive-ones-iii/) <span class="tag">🟡 Medium</span> <span class="tag">window with ≤ k bad items</span>
</div>

**Problem.** Binary array; you may flip at most `k` zeros. Return the longest run of 1s possible.

**Example.** `nums = [1,1,1,0,0,0,1,1,1,1,0], k = 2` → `6`

??? question "Hint 1"
    Rephrase: the longest window that contains **at most k zeros**.

??? question "Hint 2"
    Count zeros in the window; shrink while the count exceeds `k`.

??? tip "Approach"
    This "longest window with at most k bad things" shape is one of the most reused templates in interviews. Learn to spot the rephrasing.

??? success "Java solution · O(n) time · O(1) space"
    ```java title="MaxConsecutiveOnesIII.java"
    class Solution {
        public int longestOnes(int[] nums, int k) {
            int l = 0, zeros = 0, best = 0;
            for (int r = 0; r < nums.length; r++) {
                if (nums[r] == 0) zeros++;
                while (zeros > k) if (nums[l++] == 0) zeros--;
                best = Math.max(best, r - l + 1);
            }
            return best;
        }
    }
    ```

---

### 6. Minimum Window Substring

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="sw:min-window" disabled> Done</label>
[LeetCode 76 ↗](https://leetcode.com/problems/minimum-window-substring/) <span class="tag">🔴 Hard</span> <span class="tag">shortest valid window</span>
</div>

**Problem.** Return the shortest substring of `s` containing every character of `t` (with multiplicity). `""` if none.

**Example.** `s = "ADOBECODEBANC", t = "ABC"` → `"BANC"`

??? question "Hint 1"
    Expand `r` until the window covers `t`. Then shrink `l` as far as possible while it still covers `t`, recording the best window.

??? question "Hint 2"
    Track `missing` = how many characters of `t` are still not covered. A char reduces `missing` only when its need was positive.

??? tip "Approach"
    `need[c]` starts as the count in `t`. Adding `s[r]`: if `need[c] > 0`, `missing--`; then `need[c]--` (it can go negative = surplus). While `missing == 0`: record, then remove `s[l]`: `need[c]++`, and if it becomes positive, `missing++`.

??? success "Java solution · O(|s| + |t|) time · O(1) space"
    ```java title="MinimumWindowSubstring.java"
    class Solution {
        public String minWindow(String s, String t) {
            int[] need = new int[128];
            for (char c : t.toCharArray()) need[c]++;
            int missing = t.length(), l = 0, bestL = 0, bestLen = Integer.MAX_VALUE;
            for (int r = 0; r < s.length(); r++) {
                if (need[s.charAt(r)]-- > 0) missing--;
                while (missing == 0) {
                    if (r - l + 1 < bestLen) { bestLen = r - l + 1; bestL = l; }
                    if (++need[s.charAt(l++)] > 0) missing++;
                }
            }
            return bestLen == Integer.MAX_VALUE ? "" : s.substring(bestL, bestL + bestLen);
        }
    }
    ```

---

### 7. Sliding Window Maximum

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="sw:window-max" disabled> Done</label>
[LeetCode 239 ↗](https://leetcode.com/problems/sliding-window-maximum/) <span class="tag">🔴 Hard</span> <span class="tag">monotonic deque</span>
</div>

**Problem.** Return the max of every window of size `k`.

**Example.** `nums = [1,3,-1,-3,5,3,6,7], k = 3` → `[3,3,5,5,6,7]`

??? question "Hint 1"
    A heap gives O(n log n). For O(n): when a new number arrives, which older numbers can **never** be a window max again?

??? question "Hint 2"
    Any older number smaller than the new one is useless: the new one is bigger and stays in the window longer. Keep a deque of indices with decreasing values.

??? tip "Approach"
    Deque of indices, values decreasing from front to back.
    1. Pop the front if it has left the window (`idx <= r - k`).
    2. Pop from the back while the back's value `<=` the new value.
    3. Push `r`. The front is the window max.

??? success "Java solution · O(n) time · O(k) space"
    ```java title="SlidingWindowMaximum.java"
    class Solution {
        public int[] maxSlidingWindow(int[] nums, int k) {
            int n = nums.length;
            int[] res = new int[n - k + 1];
            Deque<Integer> dq = new ArrayDeque<>();      // indices, values decreasing
            for (int r = 0; r < n; r++) {
                if (!dq.isEmpty() && dq.peekFirst() <= r - k) dq.pollFirst();
                while (!dq.isEmpty() && nums[dq.peekLast()] <= nums[r]) dq.pollLast();
                dq.offerLast(r);
                if (r >= k - 1) res[r - k + 1] = nums[dq.peekFirst()];
            }
            return res;
        }
    }
    ```

---

### 8. Subarrays with K Different Integers

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="sw:k-different" disabled> Done</label>
[LeetCode 992 ↗](https://leetcode.com/problems/subarrays-with-k-different-integers/) <span class="tag">🔴 Hard</span> <span class="tag">exactly K = atMost(K) − atMost(K−1)</span>
</div>

**Problem.** Count subarrays with **exactly** `k` distinct integers.

**Example.** `nums = [1,2,1,2,3], k = 2` → `7`

??? question "Hint 1"
    "Exactly k" windows don't shrink cleanly: removing one element might keep or break the condition. "At most k" windows do.

??? question "Hint 2"
    exactly(k) = atMost(k) − atMost(k − 1). For "at most", every valid window `[l, r]` contributes `r - l + 1` subarrays ending at `r`.

??? tip "Approach"
    Write `atMost(k)` with the standard window (shrink while distinct > k, add `r - l + 1`). Call it twice. The same trick solves Count Number of Nice Subarrays and Binary Subarrays With Sum.

??? success "Java solution · O(n) time · O(n) space"
    ```java title="SubarraysKDistinct.java"
    class Solution {
        public int subarraysWithKDistinct(int[] nums, int k) {
            return atMost(nums, k) - atMost(nums, k - 1);
        }
        private int atMost(int[] nums, int k) {
            Map<Integer, Integer> count = new HashMap<>();
            int l = 0, res = 0;
            for (int r = 0; r < nums.length; r++) {
                count.merge(nums[r], 1, Integer::sum);
                while (count.size() > k) {
                    if (count.merge(nums[l], -1, Integer::sum) == 0) count.remove(nums[l]);
                    l++;
                }
                res += r - l + 1;
            }
            return res;
        }
    }
    ```


---

!!! quip "Meanwhile"
    If your window keeps growing and never shrinks, it's not a sliding window any more. It's a lifestyle.

## Round 2: more practice

The problems above are the core. These widen your coverage: more variants of the same patterns, and more company favorites. Do them after the core set, or when a company you're targeting asks them often (see the [Company Question Bank](company-bank.md)).

### 9. Minimum Size Subarray Sum

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="sw:min-size-subarray-sum" disabled> Done</label>
[LeetCode 209 ↗](https://leetcode.com/problems/minimum-size-subarray-sum/) <span class="tag">🟡 Medium</span> <span class="tag">shortest valid window</span>
</div>

**Problem.** Positive integers. Return the length of the shortest subarray with sum `≥ target` (0 if none).

**Example.** `target = 7, [2,3,1,2,4,3]` → `2` (`[4,3]`)

??? question "Hint 1"
    All values are positive. When the window's sum is already ≥ target, does growing it help?

??? question "Hint 2"
    No. Record the length, then shrink from the left while the window stays valid.

??? tip "Approach"
    The "shortest valid" template: update the answer **inside** the shrink loop. Positivity is what makes sliding work. With negative numbers you need [Shortest Subarray with Sum at Least K](#13-shortest-subarray-with-sum-at-least-k).

??? success "Java solution · O(n) time"
    ```java title="MinSizeSubarraySum.java"
    class Solution {
        public int minSubArrayLen(int target, int[] nums) {
            int l = 0, sum = 0, best = Integer.MAX_VALUE;
            for (int r = 0; r < nums.length; r++) {
                sum += nums[r];
                while (sum >= target) {
                    best = Math.min(best, r - l + 1);
                    sum -= nums[l++];
                }
            }
            return best == Integer.MAX_VALUE ? 0 : best;
        }
    }
    ```

---

### 10. Find All Anagrams in a String

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="sw:find-all-anagrams" disabled> Done</label>
[LeetCode 438 ↗](https://leetcode.com/problems/find-all-anagrams-in-a-string/) <span class="tag">🟡 Medium</span> <span class="tag">fixed window + counts</span>
</div>

**Problem.** Return every start index in `s` where an anagram of `p` begins.

**Example.** `s = "cbaebabacd", p = "abc"` → `[0,6]`

??? question "Hint 1"
    Every anagram of `p` has length `|p|`, so the window size is fixed.

??? question "Hint 2"
    Keep a count array for the window and a counter of how many letters still **differ** from `p`'s counts, so each slide costs O(1).

??? tip "Approach"
    Like [Permutation in String](#4-permutation-in-string), but collect every match. Keep `need[c]` = count in `p` minus count in the window, and `diff` = number of letters with `need ≠ 0`. Adding or removing a char updates `diff` in O(1). Record `l` whenever `diff == 0`.

??? success "Java solution · O(n) time"
    ```java title="FindAllAnagrams.java"
    class Solution {
        public List<Integer> findAnagrams(String s, String p) {
            List<Integer> out = new ArrayList<>();
            if (p.length() > s.length()) return out;
            int[] need = new int[26];
            for (char c : p.toCharArray()) need[c - 'a']++;
            int diff = 0;
            for (int x : need) if (x != 0) diff++;
            for (int r = 0; r < s.length(); r++) {
                diff += change(need, s.charAt(r) - 'a', -1);
                int l = r - p.length();
                if (l >= 0) diff += change(need, s.charAt(l) - 'a', +1);
                if (diff == 0) out.add(r - p.length() + 1);
            }
            return out;
        }
        /** Applies delta to need[i]; returns the change in the number of non-zero entries. */
        private int change(int[] need, int i, int delta) {
            boolean wasZero = need[i] == 0;
            need[i] += delta;
            boolean isZero = need[i] == 0;
            return wasZero == isZero ? 0 : (isZero ? -1 : 1);
        }
    }
    ```

---

### 11. Fruit Into Baskets

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="sw:fruit-into-baskets" disabled> Done</label>
[LeetCode 904 ↗](https://leetcode.com/problems/fruit-into-baskets/) <span class="tag">🟡 Medium</span> <span class="tag">at most K distinct</span>
</div>

**Problem.** Walk right along a row of trees picking one fruit from each. You have 2 baskets and each holds one fruit type. Return the most fruit you can pick, in other words the longest subarray with at most 2 distinct values.

**Example.** `[1,2,3,2,2]` → `4` (`[2,3,2,2]`)

??? question "Hint 1"
    Strip away the story: "longest subarray with at most 2 distinct values".

??? question "Hint 2"
    Keep a count map for the window. Shrink while it has more than 2 keys.

??? tip "Approach"
    The standard "at most K distinct" window with K = 2. Remove a key from the map when its count hits 0, so `map.size()` is the distinct count. This exact helper is half of [Subarrays with K Different Integers](#8-subarrays-with-k-different-integers).

??? success "Java solution · O(n) time"
    ```java title="FruitIntoBaskets.java"
    class Solution {
        public int totalFruit(int[] fruits) {
            Map<Integer, Integer> count = new HashMap<>();
            int l = 0, best = 0;
            for (int r = 0; r < fruits.length; r++) {
                count.merge(fruits[r], 1, Integer::sum);
                while (count.size() > 2) {
                    if (count.merge(fruits[l], -1, Integer::sum) == 0) count.remove(fruits[l]);
                    l++;
                }
                best = Math.max(best, r - l + 1);
            }
            return best;
        }
    }
    ```

---

### 12. Longest Subarray of 1's After Deleting One Element

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="sw:longest-ones-delete-one" disabled> Done</label>
[LeetCode 1493 ↗](https://leetcode.com/problems/longest-subarray-of-1s-after-deleting-one-element/) <span class="tag">🟡 Medium</span> <span class="tag">window with ≤ 1 zero</span>
</div>

**Problem.** Delete exactly one element. Return the length of the longest run of 1s that's left.

**Example.** `[0,1,1,1,0,1,1,0,1]` → `5` · `[1,1,1]` → `2` (you must delete one)

??? question "Hint 1"
    It's [Max Consecutive Ones III](#5-max-consecutive-ones-iii) with `k = 1`, with one twist.

??? question "Hint 2"
    The window keeps at most one zero, and the deleted element is always inside the window, so the answer is `window length − 1`.

??? tip "Approach"
    Slide with `zeros ≤ 1` and answer `r − l` (not `r − l + 1`). That also handles the all-ones case, where you must still delete one.

??? success "Java solution · O(n) time"
    ```java title="LongestOnesDeleteOne.java"
    class Solution {
        public int longestSubarray(int[] nums) {
            int l = 0, zeros = 0, best = 0;
            for (int r = 0; r < nums.length; r++) {
                if (nums[r] == 0) zeros++;
                while (zeros > 1) if (nums[l++] == 0) zeros--;
                best = Math.max(best, r - l);
            }
            return best;
        }
    }
    ```

---

### 13. Shortest Subarray with Sum at Least K

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="sw:shortest-subarray-sum-k" disabled> Done</label>
[LeetCode 862 ↗](https://leetcode.com/problems/shortest-subarray-with-sum-at-least-k/) <span class="tag">🔴 Hard</span> <span class="tag">prefix sums + monotonic deque</span>
</div>

**Problem.** Like [#9](#9-minimum-size-subarray-sum), but the values can be **negative**. Return the shortest subarray length with sum `≥ k`, or `-1`.

**Example.** `[2,-1,2], k = 3` → `3`

??? question "Hint 1"
    With negatives, a plain sliding window breaks, because shrinking can *raise* the sum. Switch to prefix sums: you want the shortest `j − i` with `P[j] − P[i] ≥ k`.

??? question "Hint 2"
    Keep a deque of indices with **increasing** prefix sums. From the front: pop while `P[j] − P[front] ≥ k` (record the answer; that front can't do better later). From the back: pop while `P[back] ≥ P[j]` (that start is worse than `j` in every way).

??? tip "Approach"
    Both pops are safe. A popped front already got its shortest partner `j`. A popped back has a higher prefix *and* an earlier index than `j`, so `j` beats it as a start for every future end. Each index enters and leaves once: O(n). Use `long` for the prefix sums.

??? success "Java solution · O(n) time"
    ```java title="ShortestSubarraySumK.java"
    class Solution {
        public int shortestSubarray(int[] nums, int k) {
            int n = nums.length;
            long[] p = new long[n + 1];
            for (int i = 0; i < n; i++) p[i + 1] = p[i] + nums[i];
            Deque<Integer> dq = new ArrayDeque<>();
            int best = Integer.MAX_VALUE;
            for (int j = 0; j <= n; j++) {
                while (!dq.isEmpty() && p[j] - p[dq.peekFirst()] >= k) best = Math.min(best, j - dq.pollFirst());
                while (!dq.isEmpty() && p[dq.peekLast()] >= p[j]) dq.pollLast();
                dq.addLast(j);
            }
            return best == Integer.MAX_VALUE ? -1 : best;
        }
    }
    ```

!!! quip "Before you go"
    You will now see sliding windows everywhere: the bus queue, the coffee line, your inbox. There is no cure.

---

**Next:** [4 · Prefix Sums](04-prefix-sums.md)
