# Dynamic Programming

DP is **recursion + memory**. Don't try to "see" the table. Write the recursion first, then cache it. This page gives you a method that works every time.

!!! quip "Commentary"
    Richard Bellman reportedly chose the name "dynamic programming" because it sounded impressive and was hard to object to. Seventy years on, it still sounds impressive and still scares people. Mission accomplished.

---

## Signals

- "**Count** the number of ways ..."
- "**Min / max** cost / length / profit ..."
- "**Is it possible** to ..." where greedy fails
- "Longest increasing / common **subsequence**"
- Choices at each step whose consequences affect later steps
- Answer modulo 10⁹+7 (almost always DP or combinatorics)

## The 5-step method (memorize it)

1. **Define the state.** `dp(i)` = the answer for the subproblem *starting at* (or *ending at*) `i`. Say it in English: *"dp(i) = the max money I can rob from houses i..n-1."*
2. **Find the transition.** What choices do I have at state `i`? `dp(i) = best over choices of (cost of choice + dp(next state))`.
3. **Base cases.** The smallest subproblems (empty, index out of range).
4. **Memoize** (top-down) **or tabulate** (bottom-up).
5. **Optimize space** if `dp[i]` only depends on the last few states.

!!! focus "Focus rule"
    If you can't define the state in one English sentence, you don't have a DP yet. Spend your time **there**.

### Top-down vs bottom-up

| | Top-down (memo) | Bottom-up (table) |
|---|---|---|
| How | Recursion + cache | Loops filling an array |
| Pros | Easy to derive, computes only the states it needs | No recursion limit, easy to space-optimize |
| In interviews | **Start here.** Converting it is a bonus | Convert if asked, or for space optimization |

---

## Worked example: deriving House Robber from scratch

> Houses with money `nums[i]`; you can't rob two adjacent houses. Maximize the total.

**1. State:** `dp(i)` = the max money from houses `i..n-1`.
**2. Choices at house i:** rob it (`nums[i] + dp(i+2)`) or skip it (`dp(i+1)`).
**3. Base:** `dp(i) = 0` for `i >= n`.

```java
// Top-down
public int rob(int[] nums) {
    int[] memo = new int[nums.length];
    Arrays.fill(memo, -1);
    return dp(0, nums, memo);
}
private int dp(int i, int[] nums, int[] memo) {
    if (i >= nums.length) return 0;
    if (memo[i] != -1) return memo[i];
    return memo[i] = Math.max(nums[i] + dp(i + 2, nums, memo), dp(i + 1, nums, memo));
}

// Bottom-up with O(1) space: only dp(i+1) and dp(i+2) matter
public int robOptimized(int[] nums) {
    int next1 = 0, next2 = 0;        // dp(i+1), dp(i+2)
    for (int i = nums.length - 1; i >= 0; i--) {
        int cur = Math.max(nums[i] + next2, next1);
        next2 = next1; next1 = cur;
    }
    return next1;
}
```

Every DP below follows these same steps.

---

## The DP families

### 1. Linear DP (1D)

`dp[i]` depends on a few previous entries.

```java
// Climbing Stairs: dp[i] = dp[i-1] + dp[i-2]
// Min Cost Climbing Stairs: dp[i] = cost[i] + min(dp[i-1], dp[i-2])

// Decode Ways: dp[i] = ways to decode s[i..]
public int numDecodings(String s) {
    int n = s.length();
    int[] dp = new int[n + 1];
    dp[n] = 1;
    for (int i = n - 1; i >= 0; i--) {
        if (s.charAt(i) == '0') continue;                 // dp[i] = 0
        dp[i] = dp[i + 1];
        if (i + 1 < n && Integer.parseInt(s.substring(i, i + 2)) <= 26) dp[i] += dp[i + 2];
    }
    return dp[0];
}

// Word Break: dp[i] = can s[0..i) be segmented?
public boolean wordBreak(String s, List<String> wordDict) {
    Set<String> dict = new HashSet<>(wordDict);
    boolean[] dp = new boolean[s.length() + 1];
    dp[0] = true;
    for (int i = 1; i <= s.length(); i++)
        for (int j = 0; j < i; j++)
            if (dp[j] && dict.contains(s.substring(j, i))) { dp[i] = true; break; }
    return dp[s.length()];
}
```

### 2. Kadane: max subarray (DP in disguise)

```java
// dp[i] = best subarray sum ENDING at i = max(nums[i], dp[i-1] + nums[i])
public int maxSubArray(int[] nums) {
    int cur = nums[0], best = nums[0];
    for (int i = 1; i < nums.length; i++) {
        cur = Math.max(nums[i], cur + nums[i]);
        best = Math.max(best, cur);
    }
    return best;
}
// Max product subarray: track BOTH curMax and curMin (a negative flips them)
```

### 3. Knapsack

**0/1 knapsack** (each item used at most once): iterate capacity **backwards**.
**Unbounded** (reuse allowed): iterate capacity **forwards**.

```java
// Partition Equal Subset Sum (0/1): can a subset sum to total/2?
public boolean canPartition(int[] nums) {
    int total = Arrays.stream(nums).sum();
    if (total % 2 == 1) return false;
    int target = total / 2;
    boolean[] dp = new boolean[target + 1];
    dp[0] = true;
    for (int x : nums)
        for (int s = target; s >= x; s--)          // BACKWARDS: each item once
            dp[s] = dp[s] || dp[s - x];
    return dp[target];
}

// Coin Change (unbounded): fewest coins to make amount
public int coinChange(int[] coins, int amount) {
    int[] dp = new int[amount + 1];
    Arrays.fill(dp, amount + 1);                   // "infinity"
    dp[0] = 0;
    for (int a = 1; a <= amount; a++)
        for (int c : coins)
            if (c <= a) dp[a] = Math.min(dp[a], dp[a - c] + 1);
    return dp[amount] > amount ? -1 : dp[amount];
}

// Coin Change II: number of COMBINATIONS (order doesn't matter) → coins in the OUTER loop
public int change(int amount, int[] coins) {
    int[] dp = new int[amount + 1];
    dp[0] = 1;
    for (int c : coins)
        for (int a = c; a <= amount; a++)
            dp[a] += dp[a - c];
    return dp[amount];
}
// If the amount loop is outer and coins inner, you count PERMUTATIONS (Combination Sum IV).
```

### 4. Subsequences (LIS)

```java
// O(n^2): dp[i] = LIS ending at i
// O(n log n): patience sorting. tails[k] = smallest tail of an increasing subsequence of length k+1
public int lengthOfLIS(int[] nums) {
    int[] tails = new int[nums.length];
    int size = 0;
    for (int x : nums) {
        int lo = 0, hi = size - 1;
        while (lo <= hi) {                         // first tails[i] >= x
            int mid = lo + (hi - lo) / 2;
            if (tails[mid] >= x) hi = mid - 1; else lo = mid + 1;
        }
        tails[lo] = x;
        if (lo == size) size++;
    }
    return size;
}
```

### 5. Two-sequence DP (LCS, edit distance)

`dp[i][j]` = the answer for prefixes `a[0..i)` and `b[0..j)`.

```java
// Longest Common Subsequence
public int longestCommonSubsequence(String a, String b) {
    int m = a.length(), n = b.length();
    int[][] dp = new int[m + 1][n + 1];
    for (int i = 1; i <= m; i++)
        for (int j = 1; j <= n; j++)
            dp[i][j] = a.charAt(i - 1) == b.charAt(j - 1)
                     ? dp[i - 1][j - 1] + 1
                     : Math.max(dp[i - 1][j], dp[i][j - 1]);
    return dp[m][n];
}

// Edit Distance
public int minDistance(String a, String b) {
    int m = a.length(), n = b.length();
    int[][] dp = new int[m + 1][n + 1];
    for (int i = 0; i <= m; i++) dp[i][0] = i;     // delete everything
    for (int j = 0; j <= n; j++) dp[0][j] = j;     // insert everything
    for (int i = 1; i <= m; i++)
        for (int j = 1; j <= n; j++)
            dp[i][j] = a.charAt(i - 1) == b.charAt(j - 1)
                     ? dp[i - 1][j - 1]
                     : 1 + Math.min(dp[i - 1][j - 1],              // replace
                           Math.min(dp[i - 1][j], dp[i][j - 1]));  // delete, insert
    return dp[m][n];
}
```

### 6. Grid DP

```java
// Unique Paths with obstacles: dp[r][c] = dp[r-1][c] + dp[r][c-1]
// Min Path Sum:                dp[r][c] = grid[r][c] + min(up, left)
// Space trick: a single 1D row is enough
public int minPathSum(int[][] g) {
    int n = g[0].length;
    int[] dp = new int[n];
    Arrays.fill(dp, Integer.MAX_VALUE);
    dp[0] = 0;
    for (int[] row : g)
        for (int c = 0; c < n; c++)
            dp[c] = row[c] + (c == 0 ? dp[c] : Math.min(dp[c], dp[c - 1]));
    return dp[n - 1];
}
```

### 7. Interval DP

`dp[i][j]` = the answer for the subarray/substring `i..j`. Fill by **increasing length**.

```java
// Longest Palindromic Subsequence
public int longestPalindromeSubseq(String s) {
    int n = s.length();
    int[][] dp = new int[n][n];
    for (int i = n - 1; i >= 0; i--) {
        dp[i][i] = 1;
        for (int j = i + 1; j < n; j++)
            dp[i][j] = s.charAt(i) == s.charAt(j) ? dp[i + 1][j - 1] + 2
                                                  : Math.max(dp[i + 1][j], dp[i][j - 1]);
    }
    return dp[0][n - 1];
}
// Burst Balloons, Matrix Chain: dp[i][j] = best over split point k in (i, j)
```

### 8. State machine DP (stocks)

```java
// Best Time to Buy and Sell Stock with Cooldown
// States per day: hold, sold (just sold → cooldown next), rest
public int maxProfit(int[] prices) {
    int hold = Integer.MIN_VALUE / 2, sold = 0, rest = 0;
    for (int p : prices) {
        int prevSold = sold;
        sold = hold + p;                     // sell today
        hold = Math.max(hold, rest - p);     // keep holding, or buy (only from rest)
        rest = Math.max(rest, prevSold);     // cooldown is over
    }
    return Math.max(sold, rest);
}
```

### 9. Bitmask DP (n ≤ 20)

`dp[mask]` = the best result using the subset `mask`. Used for TSP-like problems, assignments, and "partition into k groups".

---

## Debugging a DP

1. Print the table for a tiny input and compare it with your hand computation.
2. Check the base cases first. Most bugs are there.
3. Check the loop direction: does `dp[i]` read values that have already been computed?
4. Check the state definition: does it really capture everything that affects the future? If not, **add a dimension** (index, remaining capacity, holding-or-not, last choice).

---

## Traps

!!! warning "Trap"
    - Greedy looks right but isn't (Coin Change with coins `[1, 3, 4]`, amount 6). Find a counterexample before trusting greedy.
    - `Integer.MAX_VALUE + 1` overflows. Use `amount + 1` or `MAX_VALUE / 2` as infinity.
    - Memo initialized to 0 when 0 is a valid answer. Use -1, or a `Integer[]`/`Boolean[]` with null.
    - 0/1 knapsack iterated forwards silently becomes unbounded.

---

## Problem ladder

### 🟢 Warm-up
- [Climbing Stairs](https://leetcode.com/problems/climbing-stairs/)
- [Min Cost Climbing Stairs](https://leetcode.com/problems/min-cost-climbing-stairs/)
- [Fibonacci Number](https://leetcode.com/problems/fibonacci-number/)
- [Pascal's Triangle](https://leetcode.com/problems/pascals-triangle/)

### 🟡 Core: 1D
- [House Robber](https://leetcode.com/problems/house-robber/)
- [House Robber II](https://leetcode.com/problems/house-robber-ii/)
- [Maximum Subarray](https://leetcode.com/problems/maximum-subarray/)
- [Maximum Product Subarray](https://leetcode.com/problems/maximum-product-subarray/)
- [Decode Ways](https://leetcode.com/problems/decode-ways/)
- [Coin Change](https://leetcode.com/problems/coin-change/)
- [Coin Change II](https://leetcode.com/problems/coin-change-ii/)
- [Word Break](https://leetcode.com/problems/word-break/)
- [Longest Increasing Subsequence](https://leetcode.com/problems/longest-increasing-subsequence/)
- [Partition Equal Subset Sum](https://leetcode.com/problems/partition-equal-subset-sum/)
- [Palindromic Substrings](https://leetcode.com/problems/palindromic-substrings/)
- [Longest Palindromic Substring](https://leetcode.com/problems/longest-palindromic-substring/)

### 🟡 Core: 2D
- [Unique Paths](https://leetcode.com/problems/unique-paths/)
- [Minimum Path Sum](https://leetcode.com/problems/minimum-path-sum/)
- [Longest Common Subsequence](https://leetcode.com/problems/longest-common-subsequence/)
- [Edit Distance](https://leetcode.com/problems/edit-distance/)
- [Target Sum](https://leetcode.com/problems/target-sum/)
- [Best Time to Buy and Sell Stock with Cooldown](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-with-cooldown/)
- [Interleaving String](https://leetcode.com/problems/interleaving-string/)
- [Maximal Square](https://leetcode.com/problems/maximal-square/)

### 🔴 Stretch
- [Burst Balloons](https://leetcode.com/problems/burst-balloons/)
- [Regular Expression Matching](https://leetcode.com/problems/regular-expression-matching/)
- [Distinct Subsequences](https://leetcode.com/problems/distinct-subsequences/)
- [Longest Increasing Path in a Matrix](https://leetcode.com/problems/longest-increasing-path-in-a-matrix/)
- [Best Time to Buy and Sell Stock IV](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iv/)
- [Russian Doll Envelopes](https://leetcode.com/problems/russian-doll-envelopes/): sort + LIS
- [Minimum Cost to Cut a Stick](https://leetcode.com/problems/minimum-cost-to-cut-a-stick/)
- [Partition to K Equal Sum Subsets](https://leetcode.com/problems/partition-to-k-equal-sum-subsets/): bitmask DP

!!! quip "Before you go"
    State, transition, base case, order. Say it four times before bed and DP problems will start appearing in your dreams. Results not guaranteed; nightmares possible.
