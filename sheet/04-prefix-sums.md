# 4 · Prefix Sums

`prefix[i]` = sum of the first `i` elements, so any range sum is `prefix[r + 1] - prefix[l]` in O(1). Combined with a hash map of earlier prefixes, this answers "how many subarrays have property X", even with negative numbers, where sliding windows fail.

Theory and templates: [Prefix Sums pattern](../patterns/prefix-sum.md)

<span data-sheet-page></span>

---

### 1. Range Sum Query – Immutable

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ps:range-sum-immutable" disabled> Done</label>
[LeetCode 303 ↗](https://leetcode.com/problems/range-sum-query-immutable/) <span class="tag">🟢 Easy</span> <span class="tag">prefix array</span>
</div>

**Problem.** Build a class answering many `sumRange(l, r)` queries (inclusive) on a fixed array.

??? question "Hint 1"
    Looping per query is O(n) each. Pay O(n) once up front instead.

??? question "Hint 2"
    Use a prefix array of length `n + 1` with `prefix[0] = 0` so there's no special case for `l = 0`.

??? tip "Approach"
    `prefix[i + 1] = prefix[i] + nums[i]`; `sumRange(l, r) = prefix[r + 1] - prefix[l]`. The extra leading zero is the detail that prevents off-by-one bugs.

??? success "Java solution · O(n) build · O(1) query"
    ```java title="NumArray.java"
    class NumArray {
        private final int[] prefix;
        public NumArray(int[] nums) {
            prefix = new int[nums.length + 1];
            for (int i = 0; i < nums.length; i++) prefix[i + 1] = prefix[i] + nums[i];
        }
        public int sumRange(int left, int right) { return prefix[right + 1] - prefix[left]; }
    }
    ```

**Follow-up they ask:** "Now values change between queries" → a Fenwick tree (see [Advanced Data Structures](../advanced/data-structures.md)).

---

### 2. Subarray Sum Equals K

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ps:subarray-sum-k" disabled> Done</label>
[LeetCode 560 ↗](https://leetcode.com/problems/subarray-sum-equals-k/) <span class="tag">🟡 Medium</span> <span class="tag">prefix + count map</span> <span class="tag">top-asked</span>
</div>

**Problem.** Count contiguous subarrays summing to `k`. Values may be **negative**.

**Example.** `nums = [1,1,1], k = 2` → `2`

??? question "Hint 1"
    Why doesn't a sliding window work? With negatives, growing the window can make the sum smaller, so you never know which way to move.

??? question "Hint 2"
    A subarray `(j, i]` sums to `k` exactly when `prefix[i] - prefix[j] = k`, i.e. `prefix[j] = prefix[i] - k`. Count how many earlier prefixes equal that.

??? tip "Approach"
    Running `sum`, and a map `count[prefixValue] = how many times seen`. Seed it with `count[0] = 1` (the empty prefix). For each element: `res += count[sum - k]`, then record `sum`.

    This "prefix + hash map of earlier prefixes" is one of the most important patterns in this whole sheet.

??? success "Java solution · O(n) time · O(n) space"
    ```java title="SubarraySumK.java"
    class Solution {
        public int subarraySum(int[] nums, int k) {
            Map<Integer, Integer> count = new HashMap<>();
            count.put(0, 1);                       // empty prefix
            int sum = 0, res = 0;
            for (int x : nums) {
                sum += x;
                res += count.getOrDefault(sum - k, 0);
                count.merge(sum, 1, Integer::sum);
            }
            return res;
        }
    }
    ```

---

### 3. Continuous Subarray Sum

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ps:continuous-subarray-sum" disabled> Done</label>
[LeetCode 523 ↗](https://leetcode.com/problems/continuous-subarray-sum/) <span class="tag">🟡 Medium</span> <span class="tag">prefix mod k</span>
</div>

**Problem.** Is there a subarray of length **≥ 2** whose sum is a multiple of `k`?

**Example.** `nums = [23,2,4,6,7], k = 6` → `true` (`[2,4]`)

??? question "Hint 1"
    A subarray sum is a multiple of `k` exactly when the two prefix sums around it have the same remainder mod `k`.

??? question "Hint 2"
    Store the **first** index where each remainder appeared. Seed remainder `0` at index `-1`.

??? tip "Approach"
    For each `i`, compute `sum % k`. If that remainder was seen at index `j` and `i - j >= 2`, return `true`. Only store the first occurrence, so the subarray is as long as possible.

??? success "Java solution · O(n) time · O(min(n, k)) space"
    ```java title="ContinuousSubarraySum.java"
    class Solution {
        public boolean checkSubarraySum(int[] nums, int k) {
            Map<Integer, Integer> firstIndex = new HashMap<>();
            firstIndex.put(0, -1);
            int sum = 0;
            for (int i = 0; i < nums.length; i++) {
                sum = (sum + nums[i]) % k;
                Integer j = firstIndex.putIfAbsent(sum, i);
                if (j != null && i - j >= 2) return true;
            }
            return false;
        }
    }
    ```

---

### 4. Contiguous Array

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ps:contiguous-array" disabled> Done</label>
[LeetCode 525 ↗](https://leetcode.com/problems/contiguous-array/) <span class="tag">🟡 Medium</span> <span class="tag">±1 transform + first index</span>
</div>

**Problem.** Binary array: return the length of the longest subarray with equal numbers of 0s and 1s.

**Example.** `[0,1,0]` → `2`

??? question "Hint 1"
    Replace each `0` with `-1`. Now "equal counts" means "sum is 0".

??? question "Hint 2"
    Longest subarray with sum 0 → the earliest index with the same prefix sum.

??? tip "Approach"
    The transformation (`0 → -1`) turns a counting condition into a sum condition, which is a common trick. Then it's the first-index map from the previous problem.

??? success "Java solution · O(n) time · O(n) space"
    ```java title="ContiguousArray.java"
    class Solution {
        public int findMaxLength(int[] nums) {
            Map<Integer, Integer> first = new HashMap<>();
            first.put(0, -1);
            int sum = 0, best = 0;
            for (int i = 0; i < nums.length; i++) {
                sum += nums[i] == 1 ? 1 : -1;
                Integer j = first.putIfAbsent(sum, i);
                if (j != null) best = Math.max(best, i - j);
            }
            return best;
        }
    }
    ```

---

### 5. Random Pick with Weight

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ps:random-pick-weight" disabled> Done</label>
[LeetCode 528 ↗](https://leetcode.com/problems/random-pick-with-weight/) <span class="tag">🟡 Medium</span> <span class="tag">prefix + binary search</span> <span class="tag">Meta favorite</span>
</div>

**Problem.** `w[i]` is the weight of index `i`. `pickIndex()` returns `i` with probability `w[i] / sum(w)`.

**Example.** `w = [1,3]` → index 1 is returned about 75% of the time.

??? question "Hint 1"
    Lay the weights end to end on a number line: `[0,1)` for index 0, `[1,4)` for index 1. Pick a random point on the line.

??? question "Hint 2"
    Prefix sums are the right ends of the segments. Binary search for the first prefix greater than the random point.

??? tip "Approach"
    `prefix = [1, 4]`. Draw `x` uniformly from `[0, total)`. The answer is the first `i` with `prefix[i] > x`. The same idea powers weighted load balancing and sampling tokens by probability.

??? success "Java solution · O(n) build · O(log n) pick"
    ```java title="RandomPickWeight.java"
    class RandomPickWeight {
        private final int[] prefix;
        private final Random rng;
        public RandomPickWeight(int[] w) { this(w, new Random()); }
        RandomPickWeight(int[] w, Random rng) {
            this.rng = rng;
            prefix = new int[w.length];
            for (int i = 0; i < w.length; i++) prefix[i] = w[i] + (i > 0 ? prefix[i - 1] : 0);
        }
        public int pickIndex() {
            int x = rng.nextInt(prefix[prefix.length - 1]);    // [0, total)
            int lo = 0, hi = prefix.length - 1;
            while (lo < hi) {                                  // first prefix > x
                int mid = (lo + hi) >>> 1;
                if (prefix[mid] > x) hi = mid; else lo = mid + 1;
            }
            return lo;
        }
    }
    ```
    (On LeetCode, name the class `Solution`.)

---

### 6. Range Sum Query 2D – Immutable

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ps:range-sum-2d" disabled> Done</label>
[LeetCode 304 ↗](https://leetcode.com/problems/range-sum-query-2d-immutable/) <span class="tag">🟡 Medium</span> <span class="tag">2D prefix / inclusion-exclusion</span>
</div>

**Problem.** Answer many `sumRegion(r1, c1, r2, c2)` queries on a fixed matrix in O(1) each.

??? question "Hint 1"
    Let `P[r][c]` be the sum of the rectangle from `(0,0)` to `(r-1, c-1)`. Add one row and one column of zeros as padding.

??? question "Hint 2"
    Region = big rectangle − the strip above − the strip to the left + the corner you subtracted twice.

??? tip "Approach"
    Build: `P[r+1][c+1] = m[r][c] + P[r][c+1] + P[r+1][c] - P[r][c]`.
    Query: `P[r2+1][c2+1] - P[r1][c2+1] - P[r2+1][c1] + P[r1][c1]`. Draw the four rectangles once and it sticks.

??? success "Java solution · O(mn) build · O(1) query"
    ```java title="NumMatrix.java"
    class NumMatrix {
        private final int[][] P;
        public NumMatrix(int[][] m) {
            int R = m.length, C = m[0].length;
            P = new int[R + 1][C + 1];
            for (int r = 0; r < R; r++)
                for (int c = 0; c < C; c++)
                    P[r + 1][c + 1] = m[r][c] + P[r][c + 1] + P[r + 1][c] - P[r][c];
        }
        public int sumRegion(int r1, int c1, int r2, int c2) {
            return P[r2 + 1][c2 + 1] - P[r1][c2 + 1] - P[r2 + 1][c1] + P[r1][c1];
        }
    }
    ```

---

### 7. Car Pooling

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ps:car-pooling" disabled> Done</label>
[LeetCode 1094 ↗](https://leetcode.com/problems/car-pooling/) <span class="tag">🟡 Medium</span> <span class="tag">difference array</span>
</div>

**Problem.** `trips[i] = [passengers, from, to]` on a road of locations `0..1000`. Passengers board at `from` and leave at `to`. Can a car with `capacity` seats do every trip?

**Example.** `trips = [[2,1,5],[3,3,7]], capacity = 4` → `false`

??? question "Hint 1"
    Adding `+p` to every location in `[from, to)` is O(length) per trip. Can you record just the change points?

??? question "Hint 2"
    Difference array: `diff[from] += p`, `diff[to] -= p`. A prefix sum over `diff` then gives the load at each location.

??? tip "Approach"
    Difference arrays are the inverse of prefix sums: O(1) per range update, one O(n) sweep at the end. When coordinates are huge, use a `TreeMap` of events (sweep line) instead.

??? success "Java solution · O(n + range) time"
    ```java title="CarPooling.java"
    class Solution {
        public boolean carPooling(int[][] trips, int capacity) {
            int[] diff = new int[1002];
            for (int[] t : trips) { diff[t[1]] += t[0]; diff[t[2]] -= t[0]; }
            int load = 0;
            for (int d : diff) if ((load += d) > capacity) return false;
            return true;
        }
    }
    ```

---

**Next:** [5 · Stack](05-stack.md)
