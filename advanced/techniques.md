# Hard-Problem Techniques

Patterns tell you *which tool*. Techniques tell you *how to transform a problem you don't recognize into one you do*. Strong problem solvers carry roughly these 20 moves. When stuck, **go through the list**.

!!! quip "Commentary"
    Hard problems aren't hard because the code is longer. They're hard because the trick is hiding behind sunglasses and a fake moustache.

---

## The meta-process for an unseen Hard

```
1. Solve tiny cases by hand (n = 1, 2, 3). Look for structure.
2. Write the brute force. Find what it RECOMPUTES.
3. Ask the "big five" questions:
   - What if I SORT?            (order often doesn't matter)
   - What if I FIX one thing?   (fix an endpoint / the max / the answer)
   - What if I go BACKWARDS?    (reverse time / reverse the process)
   - What does each element CONTRIBUTE?   (count per element, not per subarray)
   - Is the answer MONOTONIC?   (binary search on it)
4. Look at the constraints for the intended complexity.
5. Simplify: solve an easier version first (1D before 2D, k=1 before general k,
   no deletions before deletions), then generalize.
```

---

## 1. Fix one thing, optimize the rest

Most O(n²) → O(n log n) or O(n) improvements come from **fixing one variable** (an index, the max element, the left endpoint, the answer value) and computing the best choice for the rest with a data structure.

- **Fix the right endpoint** of a subarray and ask what the best left endpoint is (sliding window, prefix sums, monotonic deque).
- **Fix the minimum** of a subarray and ask how far it extends (monotonic stack).
- **Fix the middle element** in a triple and count valid left and right partners independently (*Count Increasing Triplets*: left count × right count).

> **Example: Count Number of Teams (LC 1395).** Count triplets `i<j<k` with `a[i]<a[j]<a[k]` or `a[i]>a[j]>a[k]`. Fix `j`: count `lessLeft`, `greaterLeft`, `lessRight`, `greaterRight`. The answer for `j` is `lessLeft·greaterRight + greaterLeft·lessRight`. That's O(n²) brute counting, or O(n log n) with a [Fenwick tree](data-structures.md#fenwick-tree-binary-indexed-tree).

## 2. Contribution technique (count per element)

Instead of enumerating every structure (subarray, pair, path) and computing its value, ask: **how much does each element contribute to the total?**

- Sum of subarray minimums: `a[i]` is the min of `left[i] × right[i]` subarrays → [Stack page](../patterns/stack.md#worked-example-sum-of-subarray-minimums-contribution-technique)
- Sum over all pairs of `|a[i] - a[j]|`: sort, and then `a[i]` contributes `a[i]·i - (sum of the previous i elements)`.
- Total appeal / unique characters over all substrings (LC 2262, 828): each character contributes based on the position of its previous occurrence.
- Sum of distances in a tree: each edge contributes `size × (n - size)`.

```java
// Sum of |a[i] - a[j]| over all pairs, O(n log n)
Arrays.sort(a);
long total = 0, prefix = 0;
for (int i = 0; i < a.length; i++) {
    total += (long) a[i] * i - prefix;
    prefix += a[i];
}
```

## 3. Think backwards (reverse time)

Deletions are hard and insertions are easy. **Reverse the process.**

- *Bricks Falling When Hit* (LC 803): remove all hits, then add bricks back in reverse order with Union-Find.
- *Burst Balloons*: instead of choosing which balloon to burst **first**, choose which bursts **last** in the interval. Then the subproblems become independent.
- Process offline queries in reverse when they delete edges.
- "Minimum operations to reach target from start": often easier from target to start (*Broken Calculator*: work backwards from `target`, halving when even).

## 4. Binary search on the answer (when "optimize" is hard but "check" is easy)

If you're asked for the min/max value of something and **checking** whether a value `x` is achievable is easy (usually greedy, O(n)), binary search on `x`. The total is O(n log(range)). See [Binary Search](../patterns/binary-search.md#binary-search-on-the-answer).

Hard-level twist: the check itself needs a clever structure. For example, *Find K-th Smallest Pair Distance*: binary search on distance `d`, then count the pairs with distance ≤ `d` using two pointers.

## 5. Reformulate with prefix sums / transform the values

- "Equal number of 0s and 1s" → map 0 to −1 and look for a subarray sum of 0.
- "Subarray with odd count of X" → prefix parity, count matching parities.
- "Number of subarrays with at most K odd numbers" → replace odd with 1 and even with 0, then it's sum ≤ K.
- "Bitmask of character parities" (*Longest Awesome Substring*, LC 1542): prefix XOR of 10 bits, look up equal masks or masks that differ by one bit.
- `a[j] - a[i] = j - i` → `a[j] - j = a[i] - i`, so define `b[i] = a[i] - i` and count equal values.

!!! tip
    **Algebraic rearrangement** is a superpower: move everything about `i` to one side and everything about `j` to the other. Then one side is a HashMap key.

## 6. Sort to impose structure

When order in the input doesn't matter, sort by the right key and the problem often collapses:

- *Russian Doll Envelopes*: sort by width ascending and height **descending**, then LIS on heights.
- *Maximum Performance of a Team*: sort by efficiency descending, then keep the top-k speeds with a heap.
- *Minimum Cost to Hire K Workers*: sort by wage/quality ratio; the ratio of the current worker sets the price.

**Pattern:** sort by one dimension, then handle the second dimension with a heap, BIT or LIS.

## 7. Sweep line with events

Turn intervals or rectangles into **events** (start: +1, end: −1), sort them by coordinate, and sweep while maintaining state in a TreeMap or heap.

- *The Skyline Problem*: events at building edges, max-heap (or TreeMap multiset) of active heights.
- *Rectangle Area II*: sweep over x, track covered y-length (coordinate compression + segment tree).
- *Number of Flowers in Full Bloom*: sort starts and ends separately and binary search each query.

## 8. Coordinate compression

Values up to 10⁹ but only n ≤ 10⁵ distinct values? Map them to `0..n-1`, which lets you use arrays, BITs and segment trees.

```java
int[] sorted = Arrays.stream(nums).distinct().sorted().toArray();
// rank of x: Arrays.binarySearch(sorted, x)   (0-based)
```

## 9. Monotonic structures as filters

If a candidate becomes **useless** once a better one appears, keep only the useful candidates in a monotonic stack or deque.

- *Shortest Subarray with Sum at Least K* (negatives allowed): prefix sums + an increasing deque of prefix indices.
- *Constrained Subsequence Sum*: DP + monotonic deque for the max over a window.
- *Jump Game VI*: `dp[i] = nums[i] + max(dp[i-k..i-1])` with a deque, O(n).

## 10. Graph modeling (it's a graph in disguise)

Ask: **what are the states? What are the transitions?** Then BFS, Dijkstra or topological sort.

- *Bus Routes*: nodes are **routes**, not stops.
- *Shortest Path with Obstacle Elimination*: state = `(r, c, eliminationsLeft)`.
- *Shortest Path Visiting All Nodes*: state = `(node, visitedMask)`, BFS.
- *Minimum Cost to Make a Valid Path*: 0-1 BFS (following the arrow costs 0, changing it costs 1).
- Dependency constraints like "a before b" → topological sort. Sorting by constraints → *Alien Dictionary*.

## 11. Invariants and parity

Find a quantity that **never changes** (or changes predictably) under the allowed operations. It tells you what's reachable.

- Sliding puzzles: inversion parity decides solvability.
- "Can you transform A into B with swaps of adjacent equal-parity elements?" → compare sorted elements by parity class.
- Chip/coin games: parity of positions, sums mod k.

## 12. Greedy with an exchange argument + "regret" (heap)

Take greedily, and if a better option shows up later, **undo** the worst past choice (pop it from a heap).

- *Course Schedule III*: sort by deadline, take each course, and if you exceed the deadline, drop the longest one taken so far.
- *Minimum Number of Refueling Stops*: pass stations, and when you run dry, refuel from the largest station you passed (max-heap).
- *IPO*: two heaps.

## 13. Meet in the middle

n ≈ 40 is too big for 2⁴⁰ but fine for 2 × 2²⁰. Split the set in half, enumerate all subset sums of each half, sort one side, and binary search or two-pointer to combine.

- *Partition Array Into Two Arrays to Minimize Sum Difference* (LC 2035)
- *Closest Subsequence Sum* (LC 1755)

## 14. Divide and conquer

Split, solve the halves, then **combine in linear time** while counting cross pairs. Merge sort counting is the template: *Count of Smaller Numbers After Self*, *Reverse Pairs*, *Count of Range Sum*.

## 15. Bit-by-bit greedy (from the highest bit)

For maximum XOR/AND/OR problems, decide the answer **one bit at a time from the top**, checking feasibility with a trie or a hash set.

- *Maximum XOR of Two Numbers*: binary trie, or prefix hash sets per bit.
- *Maximum XOR With an Element From Array*: offline queries sorted by limit + trie.

## 16. Offline processing (sort the queries)

If the queries don't need to be answered online, **sort the queries** together with the data and process both with a sweeping pointer.

- *Minimum Interval to Include Each Query*: sort the queries, push intervals by start into a heap keyed by size, pop the expired ones.
- *Checking Existence of Edge Length Limited Paths*: sort edges and queries by limit, Union-Find while sweeping.

## 17. State compression (bitmask)

Small n (≤ 20) and "set of used items" → `dp[mask]`. See [Advanced DP](dp-advanced.md#bitmask-dp).

## 18. Two passes (left-to-right, then right-to-left)

When each element depends on both sides, compute `left[i]` and `right[i]` separately and combine: *Candy*, *Trapping Rain Water*, *Product Except Self*, *Count Increasing Triplets*.

## 19. Count the complement

Counting "at least one" is hard; counting "none" is easy. `answer = total − bad`.

- Subarrays containing at least one X = all subarrays − subarrays with no X.
- "Exactly K" = atMost(K) − atMost(K−1).

## 20. Simplify, then generalize

Solve the easier version first and keep it in your notes:
- k = 1 → general k (stock problems, k-th smallest)
- 1D → 2D (*Max Sum Rectangle ≤ K*: fix a row pair, then it's a 1D problem with a TreeSet)
- No duplicates → duplicates
- Static → with updates (prefix sums → Fenwick tree)

---

## Quick reference: which technique, given the constraints?

| Constraint smell | Try |
|---|---|
| n ≤ 20 | Bitmask DP, backtracking with pruning |
| n ≤ 40 | Meet in the middle |
| n ≤ 500 | O(n³) interval DP, Floyd-Warshall |
| n ≤ 5000 | O(n²) DP |
| n ≤ 10⁵, values ≤ 10⁹ | Sort + BIT/segment tree after compression, binary search on answer, heap |
| Many queries | Prefix sums, offline sorting, BIT, sparse table |
| Updates + range queries | Fenwick / segment tree |
| "Answer mod 10⁹+7" | DP / combinatorics with contribution counting |
| Delete operations | Reverse time, lazy deletion |

---

## Practice set: one problem per technique

| # | Technique | Problem |
|---|---|---|
| 1 | Fix one | [Count Number of Teams](https://leetcode.com/problems/count-number-of-teams/) |
| 2 | Contribution | [Total Appeal of A String](https://leetcode.com/problems/total-appeal-of-a-string/) |
| 3 | Reverse time | [Bricks Falling When Hit](https://leetcode.com/problems/bricks-falling-when-hit/) |
| 4 | BS on answer | [Find K-th Smallest Pair Distance](https://leetcode.com/problems/find-k-th-smallest-pair-distance/) |
| 5 | Transform values | [Longest Awesome Substring](https://leetcode.com/problems/find-longest-awesome-substring/) |
| 6 | Sort for structure | [Russian Doll Envelopes](https://leetcode.com/problems/russian-doll-envelopes/) |
| 7 | Sweep line | [The Skyline Problem](https://leetcode.com/problems/the-skyline-problem/) |
| 8 | Compression + BIT | [Count of Smaller Numbers After Self](https://leetcode.com/problems/count-of-smaller-numbers-after-self/) |
| 9 | Monotonic filter | [Shortest Subarray with Sum at Least K](https://leetcode.com/problems/shortest-subarray-with-sum-at-least-k/) |
| 10 | Graph modeling | [Shortest Path Visiting All Nodes](https://leetcode.com/problems/shortest-path-visiting-all-nodes/) |
| 12 | Greedy + regret | [Course Schedule III](https://leetcode.com/problems/course-schedule-iii/) |
| 13 | Meet in middle | [Closest Subsequence Sum](https://leetcode.com/problems/closest-subsequence-sum/) |
| 14 | Divide & conquer | [Reverse Pairs](https://leetcode.com/problems/reverse-pairs/) |
| 15 | Bitwise greedy | [Maximum XOR With an Element From Array](https://leetcode.com/problems/maximum-xor-with-an-element-from-array/) |
| 16 | Offline | [Checking Existence of Edge Length Limited Paths](https://leetcode.com/problems/checking-existence-of-edge-length-limited-paths/) |
| 17 | Bitmask | [Smallest Sufficient Team](https://leetcode.com/problems/smallest-sufficient-team/) |
| 19 | Complement | [Number of Substrings Containing All Three Characters](https://leetcode.com/problems/number-of-substrings-containing-all-three-characters/) |
| 20 | Simplify→generalize | [Max Sum of Rectangle No Larger Than K](https://leetcode.com/problems/max-sum-of-rectangle-no-larger-than-k/) |

!!! quip "Before you go"
    Stuck on a hard? Reverse the problem, fix one variable, binary search the answer, or go for a walk. The walk is underrated.
