# 16 · Greedy

Greedy = make the locally best choice and never look back. It's fast and short, but **only correct when you can argue why**. The standard arguments are an *exchange argument* ("any optimal solution can be changed to include my choice without getting worse") or an *invariant* ("after each step, X still holds").

Theory and templates: [Greedy pattern](../patterns/greedy.md)

<span data-sheet-page></span>

!!! warning "Trap"
    If you can't explain why the greedy choice is safe, try a small counterexample by hand. If you find one, it's DP. (Coin Change is the classic example where greedy fails.)

---

### 1. Maximum Subarray

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="gd:max-subarray" disabled> Done</label>
[LeetCode 53 ↗](https://leetcode.com/problems/maximum-subarray/) <span class="tag">🟡 Medium</span> <span class="tag">Kadane</span>
</div>

**Problem.** Largest sum of a non-empty contiguous subarray.

**Example.** `[-2,1,-3,4,-1,2,1,-5,4]` → `6` (`[4,-1,2,1]`)

??? question "Hint 1"
    For the best subarray ending at `i`, should you extend the previous one or start fresh at `i`?

??? question "Hint 2"
    Extend only if the running sum so far is positive: a negative prefix can only hurt.

??? tip "Approach"
    Kadane: `cur = max(x, cur + x)`, `best = max(best, cur)`. It's DP with O(1) state. Follow-up: "return the indices" → remember where `cur` last restarted.

??? success "Java solution · O(n) time · O(1) space"
    ```java title="MaximumSubarray.java"
    class Solution {
        public int maxSubArray(int[] nums) {
            int cur = nums[0], best = nums[0];
            for (int i = 1; i < nums.length; i++) {
                cur = Math.max(nums[i], cur + nums[i]);
                best = Math.max(best, cur);
            }
            return best;
        }
    }
    ```

---

### 2. Jump Game

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="gd:jump-game" disabled> Done</label>
[LeetCode 55 ↗](https://leetcode.com/problems/jump-game/) <span class="tag">🟡 Medium</span> <span class="tag">farthest reach</span>
</div>

**Problem.** `nums[i]` is the max jump length from `i`. Can you reach the last index from index 0?

??? question "Hint 1"
    You don't need to know *how* you reach each index, only the farthest index reachable so far.

??? question "Hint 2"
    Scan left to right; if `i` is beyond the farthest reach, you're stuck.

??? tip "Approach"
    `reach = max(reach, i + nums[i])`, return false the moment `i > reach`. Invariant: every index ≤ `reach` is reachable.

??? success "Java solution · O(n) time · O(1) space"
    ```java title="JumpGame.java"
    class Solution {
        public boolean canJump(int[] nums) {
            int reach = 0;
            for (int i = 0; i < nums.length; i++) {
                if (i > reach) return false;
                reach = Math.max(reach, i + nums[i]);
            }
            return true;
        }
    }
    ```

---

### 3. Jump Game II

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="gd:jump-game-ii" disabled> Done</label>
[LeetCode 45 ↗](https://leetcode.com/problems/jump-game-ii/) <span class="tag">🟡 Medium</span> <span class="tag">implicit BFS levels</span>
</div>

**Problem.** Minimum number of jumps to reach the last index (always reachable).

**Example.** `[2,3,1,1,4]` → `2`

??? question "Hint 1"
    Think BFS: all indices reachable with `j` jumps form a contiguous range.

??? question "Hint 2"
    While scanning the current range, track the farthest you could go with one more jump. When you hit the end of the range, jump: the next range ends at that farthest point.

??? tip "Approach"
    `curEnd` = end of the current level, `farthest` = end of the next level. At `i == curEnd` (and not at the last index), `jumps++` and `curEnd = farthest`. O(n), no queue.

??? success "Java solution · O(n) time · O(1) space"
    ```java title="JumpGameII.java"
    class Solution {
        public int jump(int[] nums) {
            int jumps = 0, curEnd = 0, farthest = 0;
            for (int i = 0; i < nums.length - 1; i++) {
                farthest = Math.max(farthest, i + nums[i]);
                if (i == curEnd) { jumps++; curEnd = farthest; }
            }
            return jumps;
        }
    }
    ```

---

### 4. Gas Station

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="gd:gas-station" disabled> Done</label>
[LeetCode 134 ↗](https://leetcode.com/problems/gas-station/) <span class="tag">🟡 Medium</span> <span class="tag">reset start on deficit</span>
</div>

**Problem.** Circular route; station `i` gives `gas[i]` and it costs `cost[i]` to reach the next. Return the unique start index that completes the loop, or `-1`.

??? question "Hint 1"
    If total gas < total cost, it's impossible. Otherwise a solution exists.

??? question "Hint 2"
    If starting at `s` you run dry before reaching `j`, then no station between `s` and `j` can be the start either. Jump the start to `j + 1`.

??? tip "Approach"
    One pass: keep `tank` from the current candidate start; when it goes negative, reset `start = i + 1` and `tank = 0`. The skip-ahead argument is what makes it O(n); explain it.

??? success "Java solution · O(n) time · O(1) space"
    ```java title="GasStation.java"
    class Solution {
        public int canCompleteCircuit(int[] gas, int[] cost) {
            int total = 0, tank = 0, start = 0;
            for (int i = 0; i < gas.length; i++) {
                int diff = gas[i] - cost[i];
                total += diff;
                tank += diff;
                if (tank < 0) { start = i + 1; tank = 0; }
            }
            return total < 0 ? -1 : start;
        }
    }
    ```

---

### 5. Hand of Straights

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="gd:hand-of-straights" disabled> Done</label>
[LeetCode 846 ↗](https://leetcode.com/problems/hand-of-straights/) <span class="tag">🟡 Medium</span> <span class="tag">smallest card starts a group</span>
</div>

**Problem.** Can the cards be split into groups of `groupSize` consecutive values?

**Example.** `[1,2,3,6,2,3,4,7,8], groupSize = 3` → `true`

??? question "Hint 1"
    The smallest card left **must** start a group: nothing smaller exists to put before it.

??? question "Hint 2"
    Use a `TreeMap<card, count>`. Take the smallest card `x` and consume `x, x+1, ..., x+size-1`, each one copy.

??? tip "Approach"
    Forced choices are the easiest greedy proofs. O(n log n). Same as Divide Array in Sets of K Consecutive Numbers (LeetCode 1296).

??? success "Java solution · O(n log n) time"
    ```java title="HandOfStraights.java"
    class Solution {
        public boolean isNStraightHand(int[] hand, int groupSize) {
            if (hand.length % groupSize != 0) return false;
            TreeMap<Integer, Integer> count = new TreeMap<>();
            for (int c : hand) count.merge(c, 1, Integer::sum);
            while (!count.isEmpty()) {
                int start = count.firstKey();
                for (int v = start; v < start + groupSize; v++) {
                    Integer c = count.get(v);
                    if (c == null) return false;
                    if (c == 1) count.remove(v); else count.put(v, c - 1);
                }
            }
            return true;
        }
    }
    ```

---

### 6. Partition Labels

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="gd:partition-labels" disabled> Done</label>
[LeetCode 763 ↗](https://leetcode.com/problems/partition-labels/) <span class="tag">🟡 Medium</span> <span class="tag">last occurrence</span>
</div>

**Problem.** Split `s` into as many parts as possible so each letter appears in at most one part. Return the part sizes.

**Example.** `"ababcbacadefegdehijhklij"` → `[9,7,8]`

??? question "Hint 1"
    Once a part contains letter `c`, it must extend at least to the last occurrence of `c`.

??? question "Hint 2"
    Precompute `last[c]`. Scan, extending `end = max(end, last[s[i]])`. When `i == end`, close the part.

??? tip "Approach"
    It's Merge Intervals in disguise: each letter is the interval `[first, last]`, and the parts are the merged intervals.

??? success "Java solution · O(n) time"
    ```java title="PartitionLabels.java"
    class Solution {
        public List<Integer> partitionLabels(String s) {
            int[] last = new int[26];
            for (int i = 0; i < s.length(); i++) last[s.charAt(i) - 'a'] = i;
            List<Integer> res = new ArrayList<>();
            int start = 0, end = 0;
            for (int i = 0; i < s.length(); i++) {
                end = Math.max(end, last[s.charAt(i) - 'a']);
                if (i == end) { res.add(end - start + 1); start = i + 1; }
            }
            return res;
        }
    }
    ```

---

### 7. Valid Parenthesis String

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="gd:valid-paren-string" disabled> Done</label>
[LeetCode 678 ↗](https://leetcode.com/problems/valid-parenthesis-string/) <span class="tag">🟡 Medium</span> <span class="tag">range of open counts</span>
</div>

**Problem.** `*` can be `(`, `)`, or empty. Can the string be valid?

**Example.** `"(*))"` → `true`

??? question "Hint 1"
    Instead of trying every choice for `*`, track the **range** of possible open-bracket counts.

??? question "Hint 2"
    `lo` = fewest opens possible, `hi` = most. `(`: both +1. `)`: both −1. `*`: `lo − 1`, `hi + 1`. Clamp `lo` at 0; if `hi < 0`, fail.

??? tip "Approach"
    Valid at the end if `lo == 0`. Tracking a range of states instead of a single state is a neat trick that turns exponential search into O(n).

??? success "Java solution · O(n) time · O(1) space"
    ```java title="ValidParenthesisString.java"
    class Solution {
        public boolean checkValidString(String s) {
            int lo = 0, hi = 0;
            for (char c : s.toCharArray()) {
                if (c == '(') { lo++; hi++; }
                else if (c == ')') { lo--; hi--; }
                else { lo--; hi++; }
                if (hi < 0) return false;          // too many ')' even with every '*' as '('
                lo = Math.max(lo, 0);
            }
            return lo == 0;
        }
    }
    ```

---

**Next:** [17 · Tries](17-tries.md)
