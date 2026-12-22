# Hard Walkthroughs

Each walkthrough shows the **thinking**, dead ends included, not just the final code. That's what you need to copy: the process. Before reading each solution, **cover it and try for 30 minutes.**

!!! quip "Commentary"
    Walkthroughs: watching someone else suffer through a hard problem so you suffer slightly less. That's not cheating; that's apprenticeship.

---

## 1. Shortest Subarray with Sum at Least K (LC 862)

> Return the length of the shortest non-empty subarray with sum ≥ k, or −1. `n ≤ 10⁵`, `-10⁵ ≤ nums[i] ≤ 10⁵`.

**Read.** "Shortest subarray with sum condition" → a sliding window comes to mind first.

**Dead end.** A sliding window needs monotonicity: shrinking the window should decrease the sum. **Negatives break that.** With `[2, -1, 2]` and k = 3, the window logic fails. Recognize this out loud. It's exactly what interviewers want to hear.

**Reformulate.** Prefix sums: we want `j > i` with `P[j] - P[i] ≥ k`, minimizing `j - i`. For each `j`, we want the **largest** `i` with `P[i] ≤ P[j] - k`.

**Insight: which `i` are useless?**
1. If `i1 < i2` and `P[i1] ≥ P[i2]`, then `i1` is never better than `i2`: `i2` is later (shorter) *and* has a smaller prefix (easier to satisfy). → Keep the candidates with **increasing** `P`. That's a monotonic deque.
2. Once candidate `i` has been used for some `j`, it never needs to be used again, because any later `j` would give a longer subarray. → Pop it from the front.

```java
public int shortestSubarray(int[] nums, int k) {
    int n = nums.length;
    long[] P = new long[n + 1];
    for (int i = 0; i < n; i++) P[i + 1] = P[i] + nums[i];
    Deque<Integer> dq = new ArrayDeque<>();          // indices with increasing P
    int best = Integer.MAX_VALUE;
    for (int j = 0; j <= n; j++) {
        while (!dq.isEmpty() && P[j] - P[dq.peekFirst()] >= k) best = Math.min(best, j - dq.pollFirst());
        while (!dq.isEmpty() && P[dq.peekLast()] >= P[j]) dq.pollLast();
        dq.offerLast(j);
    }
    return best == Integer.MAX_VALUE ? -1 : best;
}
```

**Complexity:** O(n). Each index enters and leaves the deque once.
**Lesson:** when a sliding window fails because of negatives, go to **prefix sums + "which candidates are dominated?"**

---

## 2. Median of Two Sorted Arrays (LC 4)

> Two sorted arrays; find the median in O(log(m + n)).

**Read.** O(log) on sorted data → binary search. But binary search on *what*? Searching for a value is awkward with two arrays.

**Reformulate.** The median splits the combined array into a left half and a right half of equal size. Choose how many elements `i` come from `A` for the left half; then `j = half - i` come from `B`. The split is valid iff `A[i-1] ≤ B[j]` and `B[j-1] ≤ A[i]`.

**Monotonicity.** If `A[i-1] > B[j]`, we took too many from A, so decrease `i`. Otherwise, if `B[j-1] > A[i]`, increase `i`. That's binary search on `i` over the **smaller** array.

```java
public double findMedianSortedArrays(int[] A, int[] B) {
    if (A.length > B.length) return findMedianSortedArrays(B, A);   // search the smaller one
    int m = A.length, n = B.length, half = (m + n + 1) / 2;
    int lo = 0, hi = m;
    while (lo <= hi) {
        int i = (lo + hi) / 2, j = half - i;
        int aLeft  = i == 0 ? Integer.MIN_VALUE : A[i - 1];
        int aRight = i == m ? Integer.MAX_VALUE : A[i];
        int bLeft  = j == 0 ? Integer.MIN_VALUE : B[j - 1];
        int bRight = j == n ? Integer.MAX_VALUE : B[j];
        if (aLeft <= bRight && bLeft <= aRight) {
            if ((m + n) % 2 == 1) return Math.max(aLeft, bLeft);
            return (Math.max(aLeft, bLeft) + (long) Math.min(aRight, bRight)) / 2.0;
        }
        if (aLeft > bRight) hi = i - 1; else lo = i + 1;
    }
    throw new IllegalArgumentException();
}
```

**Lesson:** binary search on a **partition** or **count**, not just on values. The sentinel values (±∞) remove the edge-case mess.

---

## 3. Russian Doll Envelopes (LC 354)

> Envelopes `[w, h]`; one fits in another if both dimensions are strictly smaller. Find the max nesting chain. `n ≤ 10⁵`.

**Read.** A chain that's increasing in two dimensions → "LIS in 2D". `n = 10⁵` rules out O(n²) DP.

**Simplify.** Sort by width, and then it's LIS on heights. **Problem:** equal widths can't nest, but LIS on heights might chain `[3,4]` → `[3,5]`.

**Trick.** Sort by width ascending and **height descending for equal widths**. Within a group of equal width, the heights then decrease, so a strictly increasing subsequence can pick at most one from each group. Then run O(n log n) LIS on the heights.

```java
public int maxEnvelopes(int[][] env) {
    Arrays.sort(env, (a, b) -> a[0] != b[0] ? Integer.compare(a[0], b[0]) : Integer.compare(b[1], a[1]));
    int[] tails = new int[env.length];
    int size = 0;
    for (int[] e : env) {
        int h = e[1], lo = 0, hi = size - 1;
        while (lo <= hi) {
            int mid = (lo + hi) / 2;
            if (tails[mid] >= h) hi = mid - 1; else lo = mid + 1;
        }
        tails[lo] = h;
        if (lo == size) size++;
    }
    return size;
}
```

**Lesson:** "sort by one dimension, then handle the other" is a top-10 Hard technique. The **tie-break direction** is often the whole trick.

---

## 4. Course Schedule III (LC 630)

> Courses `[duration, lastDay]`. Take courses one at a time starting on day 1. Maximize the number of courses completed by their deadlines.

**Read.** Scheduling with deadlines → greedy, probably sorted by deadline (earliest deadline first is the classic exchange argument).

**First attempt.** Sort by `lastDay` and take a course if it fits. **Counterexample:** a long course taken early can block two short ones later.

**Insight: greedy with regret.** Take every course in deadline order. If the total time now exceeds the current deadline, **drop the longest course taken so far** (max-heap). Dropping the longest frees the most time while reducing the count by only one, the same as skipping the current course would have done, so it's never worse.

```java
public int scheduleCourse(int[][] courses) {
    Arrays.sort(courses, (a, b) -> Integer.compare(a[1], b[1]));
    PriorityQueue<Integer> taken = new PriorityQueue<>(Collections.reverseOrder());
    int time = 0;
    for (int[] c : courses) {
        taken.offer(c[0]);
        time += c[0];
        if (time > c[1]) time -= taken.poll();     // drop the longest so far
    }
    return taken.size();
}
```

**Lesson:** "greedy + heap to undo the worst choice" solves a whole family of problems (*Minimum Number of Refueling Stops*, *Maximum Performance of a Team*, *IPO*).

---

## 5. Total Appeal of a String (LC 2262)

> The appeal of a string is its number of distinct characters. Return the sum of the appeals of all substrings. `n ≤ 10⁵`.

**Read.** "Sum over all substrings" with n = 10⁵ → there are O(n²) substrings, so we can't enumerate them. → **Contribution technique.**

**Reformulate.** Count, for each position `i`, the substrings in which `s[i]` is the **first occurrence** of its character (so each distinct character is counted exactly once per substring). The substring must start after the previous occurrence `prev` of the same character and at or before `i`, so there are `i - prev` choices for the start and `n - i` choices for the end.

```java
public long appealSum(String s) {
    int n = s.length();
    int[] last = new int[26];
    Arrays.fill(last, -1);
    long total = 0;
    for (int i = 0; i < n; i++) {
        int c = s.charAt(i) - 'a';
        total += (long) (i - last[c]) * (n - i);
        last[c] = i;
    }
    return total;
}
```

**Lesson:** for "sum over all subarrays/substrings", flip it to "**how many subarrays does this element count in?**"

---

## 6. Bus Routes (LC 815)

> `routes[i]` is a cyclic bus route. Find the minimum number of **buses** to take from `source` to `target`.

**Read.** Minimum number of something + transitions → BFS. **But what's the node?**

**Dead end.** Nodes = stops. Stops on the same route are all connected, so a route with 10⁵ stops creates 10¹⁰ edges. Too many.

**Reformulate.** We count **buses**, so make the BFS levels **routes**. Build `stop → list of routes`. Start with every route containing `source` at level 1. From a route, you can reach every route that shares a stop. Mark each **route** and each **stop** visited once, so each is expanded only once.

```java
public int numBusesToDestination(int[][] routes, int source, int target) {
    if (source == target) return 0;
    Map<Integer, List<Integer>> routesAt = new HashMap<>();
    for (int r = 0; r < routes.length; r++)
        for (int stop : routes[r]) routesAt.computeIfAbsent(stop, k -> new ArrayList<>()).add(r);
    boolean[] usedRoute = new boolean[routes.length];
    Set<Integer> seenStop = new HashSet<>();
    Queue<Integer> q = new ArrayDeque<>();
    for (int r : routesAt.getOrDefault(source, List.of())) { usedRoute[r] = true; q.offer(r); }
    seenStop.add(source);
    for (int buses = 1; !q.isEmpty(); buses++) {
        for (int size = q.size(); size > 0; size--) {
            int r = q.poll();
            for (int stop : routes[r]) {
                if (stop == target) return buses;
                if (!seenStop.add(stop)) continue;
                for (int nr : routesAt.get(stop))
                    if (!usedRoute[nr]) { usedRoute[nr] = true; q.offer(nr); }
            }
        }
    }
    return -1;
}
```

**Lesson:** **choose the node to match what you're counting.** Graph modeling is half of every hard graph problem.

---

## 7. Alien Dictionary (LC 269, premium; very common at FAANG)

> Words sorted in an unknown alphabet. Return a valid letter order, or "" if impossible.

**Read.** "Order" + "constraints" → topological sort. Where do the edges come from?

**Building edges.** Compare **adjacent** words only. The first differing character gives an edge `a → b`. Comparing every pair is unnecessary, because sortedness makes the relation transitive.

**Edge case (graded!):** if `word1` is longer than `word2` and `word2` is a prefix of it (`"abc"` before `"ab"`), the input is invalid → return "".

```java
public String alienOrder(String[] words) {
    Map<Character, Set<Character>> adj = new HashMap<>();
    Map<Character, Integer> indeg = new HashMap<>();
    for (String w : words) for (char c : w.toCharArray()) { adj.putIfAbsent(c, new HashSet<>()); indeg.putIfAbsent(c, 0); }
    for (int i = 0; i + 1 < words.length; i++) {
        String a = words[i], b = words[i + 1];
        if (a.length() > b.length() && a.startsWith(b)) return "";     // invalid order
        for (int k = 0; k < Math.min(a.length(), b.length()); k++) {
            char x = a.charAt(k), y = b.charAt(k);
            if (x != y) {
                if (adj.get(x).add(y)) indeg.merge(y, 1, Integer::sum);
                break;                                                 // only the FIRST difference matters
            }
        }
    }
    Queue<Character> q = new ArrayDeque<>();
    for (var e : indeg.entrySet()) if (e.getValue() == 0) q.offer(e.getKey());
    StringBuilder sb = new StringBuilder();
    while (!q.isEmpty()) {
        char c = q.poll();
        sb.append(c);
        for (char nxt : adj.get(c)) if (indeg.merge(nxt, -1, Integer::sum) == 0) q.offer(nxt);
    }
    return sb.length() == indeg.size() ? sb.toString() : "";             // cycle → ""
}
```

**Lesson:** extracting the graph from the problem is the real work. Topological sort is the easy part. Interviewers grade the **edge cases** (the prefix case, duplicate edges, cycles).

---

## How to use these walkthroughs

1. Read only the problem. Try it for 30 minutes with the [techniques list](techniques.md) next to you.
2. Read the walkthrough **up to the insight** and try again.
3. Code it from memory the next day. Log it in the [Tracker](../tracker.md) as 🔴 and redo it in 3 days.
4. For each one, write down which **technique** it used. After 30 or so Hards, you'll notice the same 20 techniques keep repeating.

!!! quip "Before you go"
    If a hard felt easy after the walkthrough, that's hindsight talking. Try it again tomorrow without peeking.
