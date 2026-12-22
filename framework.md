# How to Read a Problem → Reach a Solution

A repeatable 7-step process. You'll never again stare at a problem with nothing to do.

!!! quip "Commentary"
    Step zero of reading a problem: actually read it. Our extensive research (watching mock interviews through our fingers) shows a worrying number of wrong answers solve a problem nobody asked.

---

## The 7 steps (memorize this)

```
1. RESTATE      → say the problem in your own words: input, output, goal
2. CONSTRAINTS  → n's size tells you the target complexity
3. EXAMPLES     → solve 2–3 by hand, including edge cases
4. PATTERN      → match keywords/shape to a known pattern
5. BRUTE FORCE  → state it + its complexity (always!)
6. OPTIMIZE     → find the repeated work, remove it with a data structure
7. CODE + TEST  → write clean code, then dry-run on your example
```

In an interview, steps 1–6 should take **10–15 minutes** and you should say all of it **out loud**. Coding takes 15–20. Testing takes 5.

---

## Step 1 — Restate

Write down, in one line each:

- **Input:** types and shapes (`int[] nums`, sorted? unique? negatives?)
- **Output:** what exactly do you return? An index? A value? A count? A list of lists? Does order matter?
- **Goal:** min/max/count/exists/all/construct?

The *goal* already narrows the pattern a lot:

| Goal word | Usually points to |
|---|---|
| "Return **all** combinations / permutations / subsets" | Backtracking |
| "**Count** the number of ways" | DP (or combinatorics) |
| "**Minimum / maximum** something" | DP, Greedy, Binary search on the answer, Heap |
| "Does there **exist** / is it possible" | DP (boolean), BFS/DFS, Greedy |
| "**Shortest** path / fewest steps" | BFS (unweighted), Dijkstra (weighted) |
| "**k-th** largest / top k" | Heap, Quickselect |
| "**Longest / shortest subarray/substring** with property" | Sliding window, Prefix sum + HashMap |

### Clarifying questions to ask (in interviews, *always* ask 2–3)

- Can the input be empty? Can it be null?
- Negative numbers? Zeros? Duplicates?
- Is the array sorted?
- How large can values get? (overflow → `long`)
- If there are multiple answers, which one? Any?
- Can I modify the input in place?

---

## Step 2 — Constraints tell you the algorithm

This is the **most underrated skill**. A typical judge does about 10⁸ simple operations per second. Read `n` and work backwards:

| Max `n` | Target complexity | Typical approach |
|---|---|---|
| n ≤ 10 | O(n!) , O(n·2ⁿ) | Permutations, brute force backtracking |
| n ≤ 20 | O(2ⁿ) | Subsets, bitmask DP |
| n ≤ 100 | O(n³) | 3 nested loops, Floyd–Warshall, interval DP |
| n ≤ 1,000 | O(n²) | 2D DP, all pairs |
| n ≤ 10⁵ | **O(n log n)** | Sort, heap, binary search, TreeMap |
| n ≤ 10⁶ | O(n) | Two pointers, sliding window, hashing, prefix sums |
| n ≥ 10⁹ (values) | O(log n) or O(1) | Binary search on the answer, math |

!!! tip
    If `n ≤ 10⁵` and your idea is O(n²), it **will** TLE. Stop and find the O(n log n) idea, which usually means "sort first" or "use a heap/TreeMap".

Also look at **value ranges**:

- Values up to 10⁹ and you add/multiply them → use `long`.
- Values in a small range (0..100, lowercase letters) → counting array `int[26]` instead of a HashMap.
- "Answer modulo 10⁹+7" → it's a counting DP / combinatorics problem.

---

## Step 3 — Examples by hand

Don't skip this. Take the given example, then make up:

1. A **tiny** one (n = 1, or empty).
2. A **tricky** one: all duplicates, all negatives, already sorted, reverse sorted.
3. A **medium** one (n ≈ 6) that you solve fully by hand.

While solving by hand, **narrate what your brain does**. *"I look for the biggest... I keep track of the last time I saw..."* That narration is often the algorithm.

---

## Step 4 — Match to a pattern

### Input shape → pattern

| Input looks like | Think |
|---|---|
| **Sorted** array | Binary search, two pointers |
| Array + "subarray"/"substring" (contiguous) | Sliding window, prefix sum, Kadane |
| Array + "subsequence" (not contiguous) | DP (LIS/LCS), greedy |
| Array + "pairs/triplets summing to X" | HashMap, or sort + two pointers |
| Intervals `[start, end]` | Sort by start (or end), sweep, heap |
| Linked list | Fast/slow pointers, dummy head, reverse |
| Tree | DFS (recursion), BFS (level order) |
| BST | In-order = sorted; use the ordering to prune |
| Grid / matrix | BFS/DFS on cells, DP on grid |
| "Dependencies", "prerequisites", "order" | Graph + topological sort |
| "Connected", "groups", "union" | Union-Find, DFS |
| Strings + prefix / dictionary of words | Trie |
| Stream of numbers + median / top k | Heaps |
| "Next greater / smaller" | Monotonic stack |
| "Min/max in every window" | Monotonic deque |
| "Minimize the maximum" / "maximize the minimum" | **Binary search on the answer** |
| Parentheses, nested structure, "undo" | Stack |
| "All possible ..." with small n | Backtracking |
| Overlapping subproblems ("ways", "min cost") | DP |
| XOR, "single number", powers of 2 | Bit manipulation |

### The 3 questions that unlock most Mediums

1. **Would sorting help?** (It usually does when order doesn't matter in the output.)
2. **Would a HashMap of what I've seen so far turn O(n²) into O(n)?**
3. **Is there a monotonic property I can binary search on?** ("If X works, does everything bigger than X also work?")

---

## Step 5 — Brute force (always say it)

State it even if it's terrible: *"The brute force is to check every pair, O(n²) time, O(1) space."*

Why:
- It shows the interviewer you understand the problem.
- It gives you a correct baseline you can test the optimized version against.
- **The optimization is almost always "remove the repeated work in the brute force."**

---

## Step 6 — Optimize: find the repeated work

Look at your brute force loops and ask what gets recomputed:

| Repeated work in brute force | Fix with |
|---|---|
| Searching for a value in the inner loop | **HashMap/HashSet** → O(1) lookup |
| Recomputing a sum of a range | **Prefix sums** |
| Re-scanning a window you mostly scanned already | **Sliding window** |
| Repeatedly finding min/max | **Heap**, or monotonic deque/stack |
| Solving the same subproblem again in recursion | **Memoization → DP** |
| Checking every candidate answer linearly | **Binary search** on the answer |
| Searching for next larger/smaller element | **Monotonic stack** |
| Repeatedly finding "closest key ≤ x" | **TreeMap** `floorKey`/`ceilingKey` |

!!! note
    **BUD** (from Cracking the Coding Interview) is a handy checklist: look for **B**ottlenecks, **U**nnecessary work, **D**uplicated work.

---

## Step 7 — Code, then test like an engineer

### Coding rules

- Write the function signature first. Name variables meaningfully (`left`, `right`, `windowSum`, not `a`, `b`, `c`).
- Pull messy logic into helpers (`isValid(...)`, `neighbors(...)`).
- Handle edge cases at the top (`if (nums.length == 0) return 0;`).

### Testing checklist

1. **Dry-run** your medium example line by line, tracking variables in a small table.
2. Check edge cases: empty, single element, all same, negatives, max values (overflow!).
3. Check **off-by-one**: `<` vs `<=`, `mid + 1` vs `mid`, loop bounds.
4. State the final time and space complexity.

---

## Worked example: applying all 7 steps

> **Problem:** Given an integer array `nums` and an integer `k`, return the total number of subarrays whose sum equals `k`. `1 ≤ n ≤ 2·10⁴`, `-1000 ≤ nums[i] ≤ 1000`.

1. **Restate:** count contiguous subarrays with sum exactly `k`. Return an int.
2. **Constraints:** n = 2·10⁴ means O(n²) = 4·10⁸, which is borderline. Aim for O(n) or O(n log n). **Negatives allowed**, so sliding window won't work (the window sum isn't monotonic).
3. **Examples:** `[1,1,1], k=2 → 2`. `[1,-1,0], k=0 → 3` (`[1,-1]`, `[0]`, `[1,-1,0]`).
4. **Pattern:** "subarray" + "sum" + negatives → **prefix sum + HashMap**.
5. **Brute force:** every `(i, j)`, sum the range: O(n²) with a running sum.
6. **Optimize:** `sum(i..j) = prefix[j] - prefix[i-1] = k`, so for each `j` I need **how many earlier prefixes equal `prefix[j] - k`**. That's a HashMap lookup → O(n).
7. **Code:**

```java
public int subarraySum(int[] nums, int k) {
    Map<Integer, Integer> count = new HashMap<>();
    count.put(0, 1);              // empty prefix: handles subarrays starting at index 0
    int prefix = 0, result = 0;
    for (int x : nums) {
        prefix += x;
        result += count.getOrDefault(prefix - k, 0);
        count.merge(prefix, 1, Integer::sum);
    }
    return result;
}
// Time O(n), Space O(n)
```

Dry run `[1,1,1], k=2`: prefixes 1, 2, 3. At 2 we look up 0 → 1. At 3 we look up 1 → 1. Total 2 ✅

---

## Print this

```
RESTATE → CONSTRAINTS → EXAMPLES → PATTERN → BRUTE → OPTIMIZE → CODE → TEST
   "What?"     "How fast?"   "By hand"   "Seen it?"  "Baseline"  "Repeated work?"
```

!!! quip "Before you go"
    Do these steps every time and they become automatic, like blinking, or saying "let me think about edge cases" while thinking about absolutely nothing.
