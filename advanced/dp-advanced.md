# Advanced Dynamic Programming

Hard DP problems are mostly about choosing a **clever state**. This page covers the state designs that show up again and again in Hard problems and online assessments.

!!! quip "Commentary"
    Advanced DP: bitmasks, intervals, digits and trees. DP's final form. Yes, it has a bitmask.

---

## Choosing the state: the questions to ask

1. **What do I need to know about the past to make the next decision?** That *is* the state. Nothing more.
2. Is that information small? Then it can be a dimension: an index, a count ≤ k, a boolean, a last-used value, a bitmask of ≤ 20 items, a digit position + a tight flag.
3. If the state seems huge, look for a **dominance** argument: among states with the same key, only the best one matters (→ sort + LIS, monotonic structures).

| State shape | Typical problems |
|---|---|
| `dp[i]` | Linear sequences |
| `dp[i][j]` two prefixes | LCS, edit distance, regex/wildcard matching |
| `dp[l][r]` interval | Burst balloons, palindromes, stone merging |
| `dp[i][k]` index + count used | k transactions, partition into k groups, paint houses |
| `dp[mask]` / `dp[mask][last]` | Assignments, TSP, shortest superstring |
| `dp[pos][tight][...]` | Digit DP: count numbers ≤ N with a property |
| `dp[node][state]` on a tree | House robber III, tree cameras, max independent set |
| `dp[i][last value]` | Increasing with constraints → often a BIT/segment tree over values |

---

## Bitmask DP

**Signal:** n ≤ 20 (sometimes ≤ 16) and you need to track **which items have been used**.

### Template: assignment / "visit all" with last position

```java
// Shortest path visiting all nodes (any start), unweighted graph, n ≤ 12: BFS over (node, mask)
public int shortestPathLength(int[][] graph) {
    int n = graph.length, full = (1 << n) - 1;
    boolean[][] seen = new boolean[n][1 << n];
    Queue<int[]> q = new ArrayDeque<>();
    for (int i = 0; i < n; i++) { q.offer(new int[]{i, 1 << i}); seen[i][1 << i] = true; }
    for (int steps = 0; !q.isEmpty(); steps++) {
        for (int size = q.size(); size > 0; size--) {
            int[] cur = q.poll();
            if (cur[1] == full) return steps;
            for (int nxt : graph[cur[0]]) {
                int mask = cur[1] | (1 << nxt);
                if (!seen[nxt][mask]) { seen[nxt][mask] = true; q.offer(new int[]{nxt, mask}); }
            }
        }
    }
    return -1;
}
```

### Template: partition into groups (Partition to K Equal Sum Subsets)

```java
// dp[mask] = remainder of the current (partial) bucket after using the items in mask, or -1 if unreachable
public boolean canPartitionKSubsets(int[] nums, int k) {
    int total = Arrays.stream(nums).sum();
    if (total % k != 0) return false;
    int target = total / k, n = nums.length;
    int[] dp = new int[1 << n];
    Arrays.fill(dp, -1);
    dp[0] = 0;
    for (int mask = 0; mask < (1 << n); mask++) {
        if (dp[mask] == -1) continue;
        for (int i = 0; i < n; i++) {
            if ((mask >> i & 1) == 0 && dp[mask] + nums[i] <= target) {
                dp[mask | 1 << i] = (dp[mask] + nums[i]) % target;
            }
        }
    }
    return dp[(1 << n) - 1] == 0;
}
```

Complexity O(2ⁿ · n). For n = 16 that's about 10⁶. Fine.

---

## Digit DP

**Signal:** "Count integers in `[L, R]` such that (some property of their digits)". Compute `f(R) - f(L-1)`, where `f(N)` counts in `[0, N]`.

**State:** `(pos, tight, ...property state...)`. `tight` means the prefix so far equals N's prefix, which limits the current digit to at most `N[pos]`.

```java
// Example: count numbers in [0, N] whose digit sum equals S.
private char[] digits;
private Long[][][] memo;

public long countDigitSum(long N, int S) {
    digits = Long.toString(N).toCharArray();
    memo = new Long[digits.length][S + 1][2];
    return go(0, S, 1);
}
private long go(int pos, int remain, int tight) {
    if (remain < 0) return 0;
    if (pos == digits.length) return remain == 0 ? 1 : 0;
    if (memo[pos][remain][tight] != null) return memo[pos][remain][tight];
    int limit = tight == 1 ? digits[pos] - '0' : 9;
    long res = 0;
    for (int d = 0; d <= limit; d++)
        res += go(pos + 1, remain - d, (tight == 1 && d == limit) ? 1 : 0);
    return memo[pos][remain][tight] = res;
}
```

Add more state as needed: `started` (to handle leading zeros), `lastDigit`, `mask of used digits`, `remainder mod k`.

Practice: [Numbers At Most N Given Digit Set](https://leetcode.com/problems/numbers-at-most-n-given-digit-set/), [Count Numbers with Unique Digits](https://leetcode.com/problems/count-numbers-with-unique-digits/), [Numbers With Repeated Digits](https://leetcode.com/problems/numbers-with-repeated-digits/), [Count the Number of Powerful Integers](https://leetcode.com/problems/count-the-number-of-powerful-integers/), [Number of Digit One](https://leetcode.com/problems/number-of-digit-one/).

---

## Tree DP

**Signal:** optimization or counting over a tree, where each node's answer depends on its children. Return **several values** per node (one per state).

```java
// House Robber III: return {bestIfRobbed, bestIfNotRobbed}
public int rob(TreeNode root) { int[] r = dfs(root); return Math.max(r[0], r[1]); }
private int[] dfs(TreeNode n) {
    if (n == null) return new int[]{0, 0};
    int[] L = dfs(n.left), R = dfs(n.right);
    int robThis = n.val + L[1] + R[1];
    int skipThis = Math.max(L[0], L[1]) + Math.max(R[0], R[1]);
    return new int[]{robThis, skipThis};
}
```

### Rerooting: an answer for **every** node as the root in O(n)

**Signal:** "For each node, compute the sum of distances / the best value if it were the root". Doing a DFS from every node is O(n²).

1. DFS 1 (post-order): compute subtree answers rooted at 0.
2. DFS 2 (pre-order): move the root from parent `p` to child `c` and update the answer in O(1).

```java
// Sum of Distances in Tree (LC 834)
private List<List<Integer>> adj;
private int[] size, ans;
private int n;

public int[] sumOfDistancesInTree(int n, int[][] edges) {
    this.n = n;
    adj = new ArrayList<>();
    for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
    for (int[] e : edges) { adj.get(e[0]).add(e[1]); adj.get(e[1]).add(e[0]); }
    size = new int[n]; ans = new int[n];
    dfs1(0, -1);           // ans[0] = sum of depths, size[] = subtree sizes
    dfs2(0, -1);
    return ans;
}
private void dfs1(int u, int p) {
    size[u] = 1;
    for (int v : adj.get(u)) if (v != p) {
        dfs1(v, u);
        size[u] += size[v];
        ans[0] += size[v];        // every node in v's subtree is 1 deeper through edge (u, v)
    }
}
private void dfs2(int u, int p) {
    for (int v : adj.get(u)) if (v != p) {
        ans[v] = ans[u] - size[v] + (n - size[v]);   // size[v] nodes get closer, the rest farther
        dfs2(v, u);
    }
}
```

---

## Interval DP: think about the **last** action

```java
// Burst Balloons: dp[l][r] = max coins from bursting all balloons strictly between l and r
public int maxCoins(int[] nums) {
    int n = nums.length + 2;
    int[] a = new int[n];
    a[0] = a[n - 1] = 1;
    for (int i = 0; i < nums.length; i++) a[i + 1] = nums[i];
    int[][] dp = new int[n][n];
    for (int len = 2; len < n; len++)
        for (int l = 0; l + len < n; l++) {
            int r = l + len;
            for (int k = l + 1; k < r; k++)      // k is the LAST balloon burst in (l, r)
                dp[l][r] = Math.max(dp[l][r], dp[l][k] + a[l] * a[k] * a[r] + dp[k][r]);
        }
    return dp[0][n - 1];
}
```

Choosing the *last* action makes the left and right subproblems independent. That's the key insight for Burst Balloons, *Minimum Cost to Cut a Stick*, *Strange Printer* and *Remove Boxes*.

---

## DP + data structures

When the transition is `dp[i] = best over j < i with some condition on values`, a naive version is O(n²). Speed it up with:

| Transition | Structure |
|---|---|
| max over the last k indices | Monotonic deque |
| max over j with `a[j] < a[i]` | Fenwick / segment tree indexed by **value** |
| min over j with `a[j]` in `[a[i]-k, a[i]-1]` | Segment tree over values (LIS II) |
| best over j where intervals end before i starts | Sort + binary search (*Weighted Job Scheduling*) |

```java
// Maximum Profit in Job Scheduling: sort by end, dp[i] = max(dp[i-1], profit[i] + dp[last job ending <= start[i]])
public int jobScheduling(int[] start, int[] end, int[] profit) {
    int n = start.length;
    Integer[] idx = new Integer[n];
    for (int i = 0; i < n; i++) idx[i] = i;
    Arrays.sort(idx, (a, b) -> Integer.compare(end[a], end[b]));
    int[] ends = new int[n];
    for (int i = 0; i < n; i++) ends[i] = end[idx[i]];
    int[] dp = new int[n + 1];                  // dp[i] = best using the first i jobs (by end)
    for (int i = 1; i <= n; i++) {
        int job = idx[i - 1];
        int lo = 0, hi = i - 2;                 // last job (0-indexed among sorted) with end <= start[job]
        while (lo <= hi) {
            int mid = (lo + hi) / 2;
            if (ends[mid] <= start[job]) lo = mid + 1; else hi = mid - 1;
        }
        dp[i] = Math.max(dp[i - 1], profit[job] + dp[lo]);   // lo = count of compatible jobs
    }
    return dp[n];
}
```

---

## Classic hard states, one line each

- **Regex matching:** `dp[i][j]` = does `s[i..]` match `p[j..]`. For `*`, either skip `x*` or consume one char and stay at `j`.
- **Distinct Subsequences:** `dp[i][j]` = ways for `s[i..]` to form `t[j..]`.
- **Stock with k transactions:** `dp[k][holding]` updated per day.
- **Paint House II in O(nk):** keep the min and second min of the previous row.
- **Cherry Pickup:** two walkers moving simultaneously → `dp[step][r1][r2]`.
- **Minimum Difficulty of a Job Schedule:** `dp[day][i]` = best schedule for jobs `i..` with `day` days left.
- **Profitable Schemes:** knapsack with two capacities, with profit capped at P.

---

## Problem ladder

### 🔴 Bitmask
- [Shortest Path Visiting All Nodes](https://leetcode.com/problems/shortest-path-visiting-all-nodes/)
- [Partition to K Equal Sum Subsets](https://leetcode.com/problems/partition-to-k-equal-sum-subsets/)
- [Smallest Sufficient Team](https://leetcode.com/problems/smallest-sufficient-team/)
- [Find the Shortest Superstring](https://leetcode.com/problems/find-the-shortest-superstring/)
- [Maximum Students Taking Exam](https://leetcode.com/problems/maximum-students-taking-exam/)

### 🔴 Digit
- [Numbers At Most N Given Digit Set](https://leetcode.com/problems/numbers-at-most-n-given-digit-set/)
- [Number of Digit One](https://leetcode.com/problems/number-of-digit-one/)
- [Numbers With Repeated Digits](https://leetcode.com/problems/numbers-with-repeated-digits/)

### 🔴 Tree / rerooting
- [House Robber III](https://leetcode.com/problems/house-robber-iii/)
- [Binary Tree Cameras](https://leetcode.com/problems/binary-tree-cameras/)
- [Sum of Distances in Tree](https://leetcode.com/problems/sum-of-distances-in-tree/)
- [Minimum Edge Weight Equilibrium Queries in a Tree](https://leetcode.com/problems/minimum-edge-weight-equilibrium-queries-in-a-tree/)

### 🔴 Interval & strings
- [Burst Balloons](https://leetcode.com/problems/burst-balloons/)
- [Strange Printer](https://leetcode.com/problems/strange-printer/)
- [Regular Expression Matching](https://leetcode.com/problems/regular-expression-matching/)
- [Wildcard Matching](https://leetcode.com/problems/wildcard-matching/)
- [Distinct Subsequences](https://leetcode.com/problems/distinct-subsequences/)

### 🔴 DP + structures
- [Maximum Profit in Job Scheduling](https://leetcode.com/problems/maximum-profit-in-job-scheduling/)
- [Jump Game VI](https://leetcode.com/problems/jump-game-vi/)
- [Longest Increasing Subsequence II](https://leetcode.com/problems/longest-increasing-subsequence-ii/)
- [Cherry Pickup](https://leetcode.com/problems/cherry-pickup/)

!!! quip "Before you go"
    Solved a bitmask DP? You're now legally allowed to say "it's just 2ⁿ states" as if that's nothing.
