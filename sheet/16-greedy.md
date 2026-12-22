# 16 · Greedy

Greedy = make the locally best choice and never look back. It's fast and short, but **only correct when you can argue why**. The standard arguments are an *exchange argument* ("any optimal solution can be changed to include my choice without getting worse") or an *invariant* ("after each step, X still holds").

!!! quip "Commentary"
    Greedy algorithms: take the best thing right now and hope it works out. Also known as the vending-machine strategy.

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

!!! quip "Meanwhile"
    Greedy is right when you can prove it's right. When you can't, it's called vibes, and vibes don't pass hidden test cases.

## Round 2: more practice

The problems above are the core. These widen your coverage: more variants of the same patterns, and more company favorites. Do them after the core set, or when a company you're targeting asks them often (see the [Company Question Bank](company-bank.md)).

### 8. Assign Cookies

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="gd:assign-cookies" disabled> Done</label>
[LeetCode 455 ↗](https://leetcode.com/problems/assign-cookies/) <span class="tag">🟢 Easy</span> <span class="tag">sort both, match smallest</span>
</div>

**Problem.** Child `i` is content with a cookie of size `≥ g[i]`. Each child gets at most one cookie. Maximize the number of content children.

**Example.** `g = [1,2,3], s = [1,1]` → `1`

??? question "Hint 1"
    Which child should the smallest cookie go to?

??? question "Hint 2"
    The least greedy child it satisfies. Sort both, then two pointers.

??? tip "Approach"
    Exchange argument: giving a bigger cookie than needed never helps, since it could serve a greedier child later. This is the simplest form of the "sort + match" greedy.

??? success "Java solution · O(n log n) time"
    ```java title="AssignCookies.java"
    class Solution {
        public int findContentChildren(int[] g, int[] s) {
            Arrays.sort(g); Arrays.sort(s);
            int child = 0;
            for (int cookie = 0; cookie < s.length && child < g.length; cookie++)
                if (s[cookie] >= g[child]) child++;
            return child;
        }
    }
    ```

---

### 9. Best Time to Buy and Sell Stock II

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="gd:stock-ii" disabled> Done</label>
[LeetCode 122 ↗](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-ii/) <span class="tag">🟡 Medium</span> <span class="tag">sum every rise</span>
</div>

**Problem.** Unlimited transactions (but only one share held at a time). Maximize the profit.

**Example.** `[7,1,5,3,6,4]` → `7` (buy 1 sell 5, buy 3 sell 6)

??? question "Hint 1"
    Any profitable run from a low to a high splits into daily rises.

??? question "Hint 2"
    Add `max(0, p[i] − p[i−1])` for every day.

??? tip "Approach"
    Capturing every positive day-to-day difference equals capturing every rising run. Say why: a long rise `a < b < c` gives `(b−a) + (c−b) = c − a`. With a transaction fee or a cooldown, greedy breaks down and you need the [state DP](15-dp-2d.md#3-best-time-to-buy-and-sell-stock-with-cooldown).

??? success "Java solution · O(n) time"
    ```java title="StockII.java"
    class Solution {
        public int maxProfit(int[] prices) {
            int profit = 0;
            for (int i = 1; i < prices.length; i++) profit += Math.max(0, prices[i] - prices[i - 1]);
            return profit;
        }
    }
    ```

---

### 10. Two City Scheduling

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="gd:two-city-scheduling" disabled> Done</label>
[LeetCode 1029 ↗](https://leetcode.com/problems/two-city-scheduling/) <span class="tag">🟡 Medium</span> <span class="tag">sort by cost difference</span>
</div>

**Problem.** `2n` people; `costs[i] = [toA, toB]`. Send exactly `n` to each city at the minimum total cost.

**Example.** `[[10,20],[30,200],[400,50],[30,20]]` → `110`

??? question "Hint 1"
    Imagine everyone goes to B first. Moving person `i` to A changes the cost by `toA − toB`.

??? question "Hint 2"
    Pick the `n` people with the most negative (smallest) `toA − toB` for A.

??? tip "Approach"
    Sort by `a − b`. The first half goes to A, the rest to B. That turns a 2D choice into a 1D ranking, a reusable greedy trick.

??? success "Java solution · O(n log n) time"
    ```java title="TwoCityScheduling.java"
    class Solution {
        public int twoCitySchedCost(int[][] costs) {
            Arrays.sort(costs, Comparator.comparingInt(c -> c[0] - c[1]));
            int n = costs.length / 2, total = 0;
            for (int i = 0; i < costs.length; i++) total += i < n ? costs[i][0] : costs[i][1];
            return total;
        }
    }
    ```

---

### 11. Queue Reconstruction by Height

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="gd:queue-reconstruction" disabled> Done</label>
[LeetCode 406 ↗](https://leetcode.com/problems/queue-reconstruction-by-height/) <span class="tag">🟡 Medium</span> <span class="tag">tallest first, insert at k</span>
</div>

**Problem.** `people[i] = [h, k]`: height `h`, and exactly `k` people in front are at least as tall. Rebuild the queue.

**Example.** `[[7,0],[4,4],[7,1],[5,0],[6,1],[5,2]]` → `[[5,0],[7,0],[5,2],[6,1],[4,4],[7,1]]`

??? question "Hint 1"
    Shorter people are invisible to taller people's `k`. So who should you place first?

??? question "Hint 2"
    The tallest first (ties: smaller `k` first). Then insert each person at index `k`: everyone already placed is at least as tall.

??? tip "Approach"
    Sort by `h` descending, `k` ascending. Insert each person into a list at position `k`. Inserting a shorter person later never changes a taller person's count. O(n²) with list inserts, fine for n ≤ 2000.

??? success "Java solution · O(n²) time"
    ```java title="QueueReconstruction.java"
    class Solution {
        public int[][] reconstructQueue(int[][] people) {
            Arrays.sort(people, (a, b) -> a[0] != b[0] ? b[0] - a[0] : a[1] - b[1]);
            List<int[]> out = new ArrayList<>();
            for (int[] p : people) out.add(p[1], p);
            return out.toArray(new int[0][]);
        }
    }
    ```

---

### 12. Merge Triplets to Form Target Triplet

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="gd:merge-triplets" disabled> Done</label>
[LeetCode 1899 ↗](https://leetcode.com/problems/merge-triplets-to-form-target-triplet/) <span class="tag">🟡 Medium</span> <span class="tag">filter, then cover</span>
</div>

**Problem.** Merging two triplets takes the element-wise max. Can repeated merges produce `target` exactly?

**Example.** `[[2,5,3],[1,8,4],[1,7,5]], target = [2,7,5]` → `true`

??? question "Hint 1"
    A triplet with any value **bigger** than the target's in that position can never be used. Why?

??? question "Hint 2"
    Max only grows. Skip those triplets. From the rest, check that each target position is matched by at least one.

??? tip "Approach"
    Keep three booleans for "position `i` can be hit". The usable triplets can all be merged safely, since none overshoots. A clean example of greedy by elimination.

??? success "Java solution · O(n) time"
    ```java title="MergeTriplets.java"
    class Solution {
        public boolean mergeTriplets(int[][] triplets, int[] target) {
            boolean[] hit = new boolean[3];
            for (int[] t : triplets) {
                if (t[0] > target[0] || t[1] > target[1] || t[2] > target[2]) continue;
                for (int i = 0; i < 3; i++) if (t[i] == target[i]) hit[i] = true;
            }
            return hit[0] && hit[1] && hit[2];
        }
    }
    ```

---

### 13. Candy

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="gd:candy" disabled> Done</label>
[LeetCode 135 ↗](https://leetcode.com/problems/candy/) <span class="tag">🔴 Hard</span> <span class="tag">two passes</span>
</div>

**Problem.** Every child gets at least 1 candy, and a child with a higher rating than a neighbor gets more candy than that neighbor. Minimize the total.

**Example.** `[1,0,2]` → `5` · `[1,2,2]` → `4`

??? question "Hint 1"
    Two constraints: one with the left neighbor and one with the right. Handle them separately.

??? question "Hint 2"
    Left-to-right: if `r[i] > r[i-1]`, `c[i] = c[i-1] + 1`. Right-to-left: if `r[i] > r[i+1]`, `c[i] = max(c[i], c[i+1] + 1)`.

??? tip "Approach"
    Each pass satisfies one side without breaking the other, and taking the `max` keeps both. Equal ratings impose no constraint (hence `[1,2,2]` → 4). There's also an O(1)-space slope-counting solution as a stretch.

??? success "Java solution · O(n) time"
    ```java title="Candy.java"
    class Solution {
        public int candy(int[] ratings) {
            int n = ratings.length, total = 0;
            int[] c = new int[n];
            Arrays.fill(c, 1);
            for (int i = 1; i < n; i++) if (ratings[i] > ratings[i - 1]) c[i] = c[i - 1] + 1;
            for (int i = n - 2; i >= 0; i--) if (ratings[i] > ratings[i + 1]) c[i] = Math.max(c[i], c[i + 1] + 1);
            for (int x : c) total += x;
            return total;
        }
    }
    ```

!!! quip "Before you go"
    Greed is frowned upon in life but rewarded in Jump Game. Choose your arenas wisely.

---

**Next:** [17 · Tries](17-tries.md)
