# 21 · Databricks & Replit

Two companies with distinctive loops. **Databricks** asks LeetCode-tagged mediums that lean on design classes, BFS and interval bookkeeping, plus practical "build a class" rounds and a concurrency round for backend roles. **Replit** rarely asks puzzle problems: candidates report practical builds around its multiplayer editor (operational transforms, cursors, memory and rate limits), with lots of edge cases and deliberately vague wording.

!!! quip "Commentary"
    Databricks will ask you to count QPS on a key-value store. Replit will ask you to merge two people typing in the same file. Somewhere a Spark job and a multiplayer repl are both quietly judging your off-by-one errors.

Related: [Company Question Bank](company-bank.md#databricks) (filter by Databricks or Replit) · [Design & Practical Builds](19-design.md) · [Reported Practical Problems](../ai/reported-builds.md)

<span data-sheet-page></span>

!!! warning "How this page was made"
    The Databricks list combines public LeetCode company-tag snapshots (all-time, 1-year and 6-month lists, 2022–2025) with candidate reports from 2024–2026. Replit has no LeetCode company tag, so its section is built from candidate reports of the online assessment and onsite rounds. All of it is *reported*, not official, and loops change. Check with your recruiter.

---

## Databricks: the whole tagged list

All **39 LeetCode-tagged Databricks problems** plus 5 reported custom builds. Twenty are already in other chapters (linked below); the other 19 are on this page, followed by the custom rounds. Ordered roughly by how often they're reported.

| # | Problem | Difficulty | Where |
|---|---|---|---|
| 1 | Design Hit Counter | 🟡 Medium | [19 · Design](19-design.md#4-design-hit-counter) |
| 2 | IP to CIDR | 🟡 Medium | [below](#1-ip-to-cidr) |
| 3 | Design Tic-Tac-Toe | 🟡 Medium | [19 · Design](19-design.md#12-design-tic-tac-toe) |
| 4 | Find All Anagrams in a String | 🟡 Medium | [3 · Sliding Window](03-sliding-window.md) |
| 5 | Time Based Key-Value Store | 🟡 Medium | [6 · Binary Search](06-binary-search.md) |
| 6 | Step-By-Step Directions From a Binary Tree Node to Another | 🟡 Medium | [below](#2-step-by-step-directions-from-a-binary-tree-node-to-another) |
| 7 | Longest Palindrome by Concatenating Two Letter Words | 🟡 Medium | [below](#3-longest-palindrome-by-concatenating-two-letter-words) |
| 8 | Closest Leaf in a Binary Tree | 🟡 Medium | [below](#4-closest-leaf-in-a-binary-tree) |
| 9 | RLE Iterator | 🟡 Medium | [below](#5-rle-iterator) |
| 10 | House Robber | 🟡 Medium | [14 · DP 1D](14-dp-1d.md) |
| 11 | House Robber II | 🟡 Medium | [14 · DP 1D](14-dp-1d.md) |
| 12 | Snapshot Array | 🟡 Medium | [19 · Design](19-design.md#5-snapshot-array) |
| 13 | Shortest Path in a Grid with Obstacles Elimination | 🔴 Hard | [below](#6-shortest-path-in-a-grid-with-obstacles-elimination) |
| 14 | Count Integers in Intervals | 🔴 Hard | [below](#7-count-integers-in-intervals) |
| 15 | Permutation in String | 🟡 Medium | [3 · Sliding Window](03-sliding-window.md) |
| 16 | Rotting Oranges | 🟡 Medium | [12 · Graphs](12-graphs.md) |
| 17 | Number of Recent Calls | 🟢 Easy | [below](#8-number-of-recent-calls) |
| 18 | Unique Paths III | 🔴 Hard | [below](#9-unique-paths-iii) |
| 19 | Minimum Knight Moves | 🟡 Medium | [below](#10-minimum-knight-moves) |
| 20 | Minimum Cost to Reach Destination in Time | 🔴 Hard | [below](#11-minimum-cost-to-reach-destination-in-time) |
| 21 | Shortest Path in Binary Matrix | 🟡 Medium | [12 · Graphs](12-graphs.md) |
| 22 | Merge Intervals | 🟡 Medium | [10 · Intervals](10-intervals.md) |
| 23 | Two Sum | 🟢 Easy | [1 · Arrays & Hashing](01-arrays-hashing.md) |
| 24 | Binary Tree Vertical Order Traversal | 🟡 Medium | [8 · Trees](08-trees.md) |
| 25 | Web Crawler Multithreaded | 🟡 Medium | [below](#12-web-crawler-multithreaded) |
| 26 | Remove Comments | 🟡 Medium | [below](#13-remove-comments) |
| 27 | Insert Delete GetRandom O(1) | 🟡 Medium | [19 · Design](19-design.md#3-insert-delete-getrandom-o1) |
| 28 | Sparse Matrix Multiplication | 🟡 Medium | [below](#14-sparse-matrix-multiplication) |
| 29 | First Missing Positive | 🔴 Hard | [1 · Arrays & Hashing](01-arrays-hashing.md) |
| 30 | Sliding Window Maximum | 🔴 Hard | [3 · Sliding Window](03-sliding-window.md) |
| 31 | Decode Ways | 🟡 Medium | [14 · DP 1D](14-dp-1d.md) |
| 32 | The Skyline Problem | 🔴 Hard | [below](#15-the-skyline-problem) |
| 33 | Convert Binary Search Tree to Sorted Doubly Linked List | 🟡 Medium | [below](#16-convert-binary-search-tree-to-sorted-doubly-linked-list) |
| 34 | Vertical Order Traversal of a Binary Tree | 🔴 Hard | [below](#17-vertical-order-traversal-of-a-binary-tree) |
| 35 | Insert Delete GetRandom O(1) - Duplicates allowed | 🔴 Hard | [below](#18-insert-delete-getrandom-o1-duplicates-allowed) |
| 36 | Trapping Rain Water | 🔴 Hard | [2 · Two Pointers](02-two-pointers.md) |
| 37 | Regular Expression Matching | 🔴 Hard | [15 · DP 2D](15-dp-2d.md) |
| 38 | Flatten Binary Tree to Linked List | 🟡 Medium | [8 · Trees](08-trees.md) |
| 39 | Intersection of Two Arrays II | 🟢 Easy | [below](#19-intersection-of-two-arrays-ii) |

**Reported custom rounds** (all below): [key-value store with load metrics](#20-key-value-store-with-load-metrics), [snapshot set with iterator](#21-snapshot-set-with-an-iterator), [IP firewall with CIDR rules](#22-ip-firewall-with-cidr-rules), [division with only shifts and subtraction](#23-division-with-only-shifts-and-subtraction), [concurrent buffered logger](#24-concurrent-buffered-logger). Also reported: a web crawler with a depth limit (see [#12](#12-web-crawler-multithreaded)), a top-K variant ([Heaps](09-heaps.md)), and atoi ([Strings](20-strings.md#6-string-to-integer-atoi)).

!!! tip "What Databricks rounds reward"
    - **Class design under follow-ups.** Many questions start as "implement a class with these methods" and then add load metrics, snapshots or thread safety. Keep state small and methods honest about their complexity.
    - **BFS done right.** Several tagged problems are BFS with an extra dimension in the state (eliminations left, time spent). Say what a state is before you write the queue.
    - **Concurrency.** Backend loops include a concurrency round: bounded queues, background writers, thread pools. Know `BlockingQueue`, `ExecutorService` and when a lock is needed.

---

### 1. IP to CIDR

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="dr:ip-to-cidr" disabled> Done</label>
[LeetCode 751 ↗](https://leetcode.com/problems/ip-to-cidr/) <span class="tag">🟡 Medium</span> <span class="tag">lowest set bit = largest aligned block</span>
</div>

**Problem.** Cover exactly the `n` IP addresses starting at `ip` with the fewest CIDR blocks. A block `a.b.c.d/p` covers the `2^(32-p)` addresses that share the first `p` bits.

**Example.** `"255.0.0.7", n = 10` → `["255.0.0.7/32", "255.0.0.8/29", "255.0.0.16/32"]`

??? question "Hint 1"
    Treat the address as a 32-bit number. A block of size `2^k` must start at a multiple of `2^k`.

??? question "Hint 2"
    The biggest block that can start at `x` has size `x & -x` (its lowest set bit). Shrink it while it's bigger than what's left to cover.

??? tip "Approach"
    Greedy: at each step take the largest aligned block that fits in the remaining count, then move `x` past it. Each step at least halves either the alignment or the remainder, so there are O(32) blocks. Use `long` so `x & -x` works for address 0 and nothing overflows.

??? success "Java solution · O(log n) blocks"
    ```java title="IpToCidr.java"
    class Solution {
        public List<String> ipToCIDR(String ip, int n) {
            long x = 0;
            for (String part : ip.split("\\.")) x = x * 256 + Integer.parseInt(part);
            List<String> out = new ArrayList<>();
            while (n > 0) {
                long step = x == 0 ? 1L << 32 : x & -x;    // largest block aligned at x
                while (step > n) step >>= 1;               // shrink to what's left
                out.add(toIp(x) + "/" + (32 - Long.numberOfTrailingZeros(step)));
                x += step;
                n -= (int) step;
            }
            return out;
        }

        private String toIp(long x) {
            return (x >> 24 & 255) + "." + (x >> 16 & 255) + "." + (x >> 8 & 255) + "." + (x & 255);
        }
    }
    ```

---

### 2. Step-By-Step Directions From a Binary Tree Node to Another

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="dr:step-directions" disabled> Done</label>
[LeetCode 2096 ↗](https://leetcode.com/problems/step-by-step-directions-from-a-binary-tree-node-to-another/) <span class="tag">🟡 Medium</span> <span class="tag">two root paths, drop the shared prefix</span>
</div>

**Problem.** Values are unique. Return the shortest path from `startValue` to `destValue` as a string of `'U'` (to parent), `'L'` and `'R'`.

**Example.** `[5,1,2,3,null,6,4], start = 3, dest = 6` → `"UURL"`

??? question "Hint 1"
    The path goes up to the lowest common ancestor, then down. Can you get both halves without parent pointers?

??? question "Hint 2"
    Write down the root-to-start path and the root-to-dest path as `L`/`R` strings. Their common prefix is the path to the LCA.

??? tip "Approach"
    Find both root paths with DFS (append a move, recurse, undo it on failure). Strip the common prefix. Every remaining step of the start path becomes `U`; then follow the rest of the dest path. For very deep trees, say you'd make the DFS iterative.

??? success "Java solution · O(n)"
    ```java title="StepByStepDirections.java"
    class Solution {
        public String getDirections(TreeNode root, int startValue, int destValue) {
            StringBuilder s = new StringBuilder(), d = new StringBuilder();
            path(root, startValue, s);
            path(root, destValue, d);
            int i = 0;
            while (i < s.length() && i < d.length() && s.charAt(i) == d.charAt(i)) i++;
            return "U".repeat(s.length() - i) + d.substring(i);
        }

        // Appends the moves from n to target; true if target is in this subtree.
        private boolean path(TreeNode n, int target, StringBuilder sb) {
            if (n == null) return false;
            if (n.val == target) return true;
            sb.append('L');
            if (path(n.left, target, sb)) return true;
            sb.setCharAt(sb.length() - 1, 'R');
            if (path(n.right, target, sb)) return true;
            sb.deleteCharAt(sb.length() - 1);
            return false;
        }
    }
    ```

---

### 3. Longest Palindrome by Concatenating Two Letter Words

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="dr:two-letter-palindrome" disabled> Done</label>
[LeetCode 2131 ↗](https://leetcode.com/problems/longest-palindrome-by-concatenating-two-letter-words/) <span class="tag">🟡 Medium</span> <span class="tag">pair each word with its reverse</span>
</div>

**Problem.** Each word has two letters. Concatenate some of them (each at most once) into the longest palindrome and return its length.

**Example.** `["lc","cl","gg"]` → `6` (`"lcggcl"`) · `["cc","ll","xx"]` → `2`

??? question "Hint 1"
    In a palindrome made of 2-letter blocks, the block at position `i` from the left is the reverse of the block at position `i` from the right.

??? question "Hint 2"
    Pair `"ab"` with a waiting `"ba"`: each pair adds 4. A leftover `"aa"`-style word can sit in the middle once, adding 2.

??? tip "Approach"
    Keep a 26×26 count of unpaired words. For each word, if its reverse is waiting, use the pair (+4); otherwise store it. At the end, any unpaired double-letter word can be the center (+2).

??? success "Java solution · O(n)"
    ```java title="LongestPalindromeTwoLetter.java"
    class Solution {
        public int longestPalindrome(String[] words) {
            int[][] waiting = new int[26][26];
            int len = 0;
            for (String w : words) {
                int a = w.charAt(0) - 'a', b = w.charAt(1) - 'a';
                if (waiting[b][a] > 0) { waiting[b][a]--; len += 4; }
                else waiting[a][b]++;
            }
            for (int i = 0; i < 26; i++) if (waiting[i][i] > 0) return len + 2;   // one center word
            return len;
        }
    }
    ```

---

### 4. Closest Leaf in a Binary Tree

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="dr:closest-leaf" disabled> Done</label>
[LeetCode 742 ↗](https://leetcode.com/problems/closest-leaf-in-a-binary-tree/) <span class="tag">🟡 Medium</span> <span class="tag">tree → graph, then BFS</span>
</div>

**Problem.** Values are unique. Return the value of the leaf nearest to the node with value `k` (distance counts edges, and you may go up through parents).

**Example.** `[1,2,3,4,null,null,null,5,null,6], k = 2` → `3` (going up to 1 and down to 3 beats going down to 6)

??? question "Hint 1"
    The nearest leaf might be above-and-across, not just below. What lets you move up?

??? question "Hint 2"
    Record each node's parent. Now the tree is an undirected graph, and "nearest" is a BFS.

??? tip "Approach"
    One DFS records parents and finds the start node. BFS from it over left, right and parent; the first leaf dequeued is the answer. Same trick as "All Nodes Distance K in Binary Tree".

??? success "Java solution · O(n)"
    ```java title="ClosestLeaf.java"
    class Solution {
        public int findClosestLeaf(TreeNode root, int k) {
            Map<TreeNode, TreeNode> parent = new HashMap<>();
            TreeNode start = null;
            Deque<TreeNode> stack = new ArrayDeque<>(List.of(root));
            while (!stack.isEmpty()) {
                TreeNode n = stack.pop();
                if (n.val == k) start = n;
                for (TreeNode c : new TreeNode[]{n.left, n.right})
                    if (c != null) { parent.put(c, n); stack.push(c); }
            }
            Deque<TreeNode> q = new ArrayDeque<>(List.of(start));
            Set<TreeNode> seen = new HashSet<>(q);
            while (!q.isEmpty()) {
                TreeNode n = q.poll();
                if (n.left == null && n.right == null) return n.val;
                for (TreeNode m : new TreeNode[]{n.left, n.right, parent.get(n)})
                    if (m != null && seen.add(m)) q.add(m);
            }
            return -1;
        }
    }
    ```

---

### 5. RLE Iterator

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="dr:rle-iterator" disabled> Done</label>
[LeetCode 900 ↗](https://leetcode.com/problems/rle-iterator/) <span class="tag">🟡 Medium</span> <span class="tag">consume counts in place</span>
</div>

**Problem.** `encoding = [count0, value0, count1, value1, ...]` describes a run-length encoded sequence. `next(n)` skips `n` elements and returns the last one skipped, or `-1` if the sequence runs out.

**Example.** `[3,8,0,9,2,5]`: `next(2)` → `8`, `next(1)` → `8`, `next(1)` → `5`, `next(2)` → `-1`

??? question "Hint 1"
    Counts can be up to 10⁹, so never expand the sequence.

??? question "Hint 2"
    Keep a pointer to the current run. If the run has at least `n` left, take `n` from it; otherwise use it up and move on.

??? tip "Approach"
    Each `next` is amortized O(1): runs are only ever passed once. Copy the input so the caller's array isn't changed, and skip zero-count runs naturally (a run with count 0 never satisfies `count >= n` for `n ≥ 1`).

??? success "Java solution · amortized O(1) per call"
    ```java title="RLEIterator.java"
    class RLEIterator {
        private final int[] enc;
        private int i = 0;

        public RLEIterator(int[] encoding) { enc = encoding.clone(); }

        public int next(int n) {
            while (i < enc.length) {
                if (enc[i] >= n) { enc[i] -= n; return enc[i + 1]; }
                n -= enc[i];
                i += 2;
            }
            return -1;
        }
    }
    ```

---

### 6. Shortest Path in a Grid with Obstacles Elimination

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="dr:obstacles-elimination" disabled> Done</label>
[LeetCode 1293 ↗](https://leetcode.com/problems/shortest-path-in-a-grid-with-obstacles-elimination/) <span class="tag">🔴 Hard</span> <span class="tag">BFS over (cell, eliminations left)</span>
</div>

**Problem.** Walk from the top-left to the bottom-right of a 0/1 grid in 4 directions. You may remove up to `k` obstacles. Return the minimum number of steps, or `-1`.

**Example.** `[[0,0,0],[1,1,0],[0,0,0],[0,1,1],[0,0,0]], k = 1` → `6`

??? question "Hint 1"
    Plain BFS on cells fails: reaching a cell with more eliminations left is better than reaching it with fewer.

??? question "Hint 2"
    The state is `(row, col, eliminationsLeft)`. Only revisit a cell if you arrive with **more** eliminations than any earlier visit.

??? tip "Approach"
    BFS level by level, keeping `best[r][c]` = most eliminations left on arrival. A newer arrival (same or more steps) with fewer or equal eliminations is dominated, so skip it. Shortcut: if `k ≥ m + n − 2`, you can bulldoze the Manhattan path. Time O(m·n·k).

??? success "Java solution · O(m·n·k)"
    ```java title="ShortestPathObstacles.java"
    class Solution {
        public int shortestPath(int[][] grid, int k) {
            int m = grid.length, n = grid[0].length;
            if (k >= m + n - 2) return m + n - 2;
            int[][] best = new int[m][n];                  // most eliminations left on arrival
            for (int[] row : best) Arrays.fill(row, -1);
            Deque<int[]> q = new ArrayDeque<>();
            q.add(new int[]{0, 0, k});
            best[0][0] = k;
            int[] dr = {1, -1, 0, 0}, dc = {0, 0, 1, -1};
            for (int steps = 0; !q.isEmpty(); steps++) {
                for (int size = q.size(); size > 0; size--) {
                    int[] cur = q.poll();
                    if (cur[0] == m - 1 && cur[1] == n - 1) return steps;
                    for (int d = 0; d < 4; d++) {
                        int r = cur[0] + dr[d], c = cur[1] + dc[d];
                        if (r < 0 || c < 0 || r >= m || c >= n) continue;
                        int left = cur[2] - grid[r][c];
                        if (left > best[r][c]) { best[r][c] = left; q.add(new int[]{r, c, left}); }
                    }
                }
            }
            return -1;
        }
    }
    ```

---

### 7. Count Integers in Intervals

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="dr:count-intervals" disabled> Done</label>
[LeetCode 2276 ↗](https://leetcode.com/problems/count-integers-in-intervals/) <span class="tag">🔴 Hard</span> <span class="tag">TreeMap of disjoint intervals</span>
</div>

**Problem.** `add(left, right)` adds the integers in `[left, right]`. `count()` returns how many distinct integers have been added so far.

**Example.** `add(2,3)`, `add(7,10)`, `count()` → `6`, `add(5,8)`, `count()` → `8`

??? question "Hint 1"
    Keep the covered set as **disjoint** intervals, and keep a running total so `count()` is O(1).

??? question "Hint 2"
    A `TreeMap<start, end>`. When adding, repeatedly find the interval with the largest start ≤ `right`; if it reaches `left`, it overlaps, so absorb it.

??? tip "Approach"
    Each absorbed interval is removed for good, so `add` is amortized O(log n). Subtract an absorbed interval's size from the total, then add the merged interval's size. A segment tree also works but is far more code.

??? success "Java solution · amortized O(log n) add · O(1) count"
    ```java title="CountIntervals.java"
    class CountIntervals {
        private final TreeMap<Integer, Integer> map = new TreeMap<>();   // start -> end, disjoint
        private int total = 0;

        public CountIntervals() {}

        public void add(int left, int right) {
            Map.Entry<Integer, Integer> e = map.floorEntry(right);
            while (e != null && e.getValue() >= left) {                  // overlaps [left, right]
                left = Math.min(left, e.getKey());
                right = Math.max(right, e.getValue());
                total -= e.getValue() - e.getKey() + 1;
                map.remove(e.getKey());
                e = map.floorEntry(right);
            }
            map.put(left, right);
            total += right - left + 1;
        }

        public int count() { return total; }
    }
    ```

---

### 8. Number of Recent Calls

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="dr:recent-calls" disabled> Done</label>
[LeetCode 933 ↗](https://leetcode.com/problems/number-of-recent-calls/) <span class="tag">🟢 Easy</span> <span class="tag">queue of timestamps</span>
</div>

**Problem.** `ping(t)` records a request at time `t` (strictly increasing) and returns how many requests happened in `[t − 3000, t]`.

**Example.** pings `1, 100, 3001, 3002` → `1, 2, 3, 3`

??? question "Hint 1"
    Old pings never come back into the window.

??? question "Hint 2"
    A queue: add the new ping, pop from the front while it's older than `t − 3000`.

??? tip "Approach"
    Each ping enters and leaves once: amortized O(1). This is the warm-up for Databricks' favorite, Design Hit Counter, and the "QPS of a key-value store" round below. Expect the follow-up "what if there are millions of pings per second?" (answer: fixed time buckets, as in [#20](#20-key-value-store-with-load-metrics)).

??? success "Java solution · amortized O(1)"
    ```java title="RecentCounter.java"
    class RecentCounter {
        private final Deque<Integer> q = new ArrayDeque<>();

        public int ping(int t) {
            q.add(t);
            while (q.peek() < t - 3000) q.poll();
            return q.size();
        }
    }
    ```

---

### 9. Unique Paths III

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="dr:unique-paths-iii" disabled> Done</label>
[LeetCode 980 ↗](https://leetcode.com/problems/unique-paths-iii/) <span class="tag">🔴 Hard</span> <span class="tag">backtracking that must visit every cell</span>
</div>

**Problem.** Grid cells: `1` start, `2` end, `0` empty, `-1` wall. Count paths from start to end that walk over every non-wall cell exactly once.

**Example.** `[[1,0,0,0],[0,0,0,0],[0,0,2,-1]]` → `2`

??? question "Hint 1"
    The grid has at most 20 cells, so trying every path is fine.

??? question "Hint 2"
    Count the cells that must be visited. DFS, marking cells as visited and unmarking on the way back; at the end cell, it's a valid path only if the count reached zero.

??? tip "Approach"
    Classic backtracking. Count empty cells plus the start; each step into a cell decrements it. Restore each cell's original value when you return, so the input isn't damaged.

??? success "Java solution · O(3^cells)"
    ```java title="UniquePathsIII.java"
    class Solution {
        public int uniquePathsIII(int[][] grid) {
            int toVisit = 1, sr = 0, sc = 0;                 // the start counts too
            for (int r = 0; r < grid.length; r++)
                for (int c = 0; c < grid[0].length; c++) {
                    if (grid[r][c] == 0) toVisit++;
                    else if (grid[r][c] == 1) { sr = r; sc = c; }
                }
            return dfs(grid, sr, sc, toVisit);
        }

        private int dfs(int[][] g, int r, int c, int left) {
            if (r < 0 || c < 0 || r >= g.length || c >= g[0].length || g[r][c] < 0) return 0;
            if (g[r][c] == 2) return left == 0 ? 1 : 0;
            int saved = g[r][c];
            g[r][c] = -1;                                     // visited
            int paths = dfs(g, r + 1, c, left - 1) + dfs(g, r - 1, c, left - 1)
                      + dfs(g, r, c + 1, left - 1) + dfs(g, r, c - 1, left - 1);
            g[r][c] = saved;
            return paths;
        }
    }
    ```

---

### 10. Minimum Knight Moves

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="dr:knight-moves" disabled> Done</label>
[LeetCode 1197 ↗](https://leetcode.com/problems/minimum-knight-moves/) <span class="tag">🟡 Medium</span> <span class="tag">BFS + symmetry pruning</span>
</div>

**Problem.** On an infinite board, return the minimum knight moves from `(0, 0)` to `(x, y)`.

**Example.** `(2, 1)` → `1` · `(5, 5)` → `4` · `(1, 1)` → `2`

??? question "Hint 1"
    Shortest path in an unweighted graph is BFS. The trouble is the infinite board.

??? question "Hint 2"
    The answer is the same for `(|x|, |y|)`, so work in the first quadrant. A shortest path never needs to go more than 2 squares into negative coordinates.

??? tip "Approach"
    BFS from the origin with a visited set of packed coordinates, skipping squares with a coordinate below −2. That keeps the explored area to roughly the box around the target. Bidirectional BFS is the natural follow-up.

??? success "Java solution · O(|x|·|y|)"
    ```java title="MinKnightMoves.java"
    class Solution {
        public int minKnightMoves(int x, int y) {
            x = Math.abs(x);
            y = Math.abs(y);
            int[][] moves = {{1, 2}, {2, 1}, {-1, 2}, {2, -1}, {1, -2}, {-2, 1}, {-1, -2}, {-2, -1}};
            Deque<int[]> q = new ArrayDeque<>();
            q.add(new int[]{0, 0});
            Set<Long> seen = new HashSet<>(List.of(0L));
            for (int steps = 0; ; steps++) {
                for (int size = q.size(); size > 0; size--) {
                    int[] p = q.poll();
                    if (p[0] == x && p[1] == y) return steps;
                    for (int[] m : moves) {
                        int nx = p[0] + m[0], ny = p[1] + m[1];
                        if (nx < -2 || ny < -2) continue;     // never useful to go further back
                        long key = ((long) nx << 32) ^ (ny & 0xffffffffL);
                        if (seen.add(key)) q.add(new int[]{nx, ny});
                    }
                }
            }
        }
    }
    ```

---

### 11. Minimum Cost to Reach Destination in Time

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="dr:cost-in-time" disabled> Done</label>
[LeetCode 1928 ↗](https://leetcode.com/problems/minimum-cost-to-reach-destination-in-time/) <span class="tag">🔴 Hard</span> <span class="tag">DP over (time, city)</span>
</div>

**Problem.** Undirected roads `[u, v, minutes]`; entering city `i` (including the start) costs `passingFees[i]`. Travel from city `0` to `n − 1` within `maxTime` minutes for the least total fee, or return `-1`.

**Example.** `maxTime = 30`, edges `[[0,1,10],[1,2,10],[2,5,10],[0,3,1],[3,4,10],[4,5,15]]`, fees `[5,1,2,20,20,3]` → `11`

??? question "Hint 1"
    Dijkstra on fee alone ignores time: the cheapest route may be too slow. You need both in the state.

??? question "Hint 2"
    `dp[t][v]` = cheapest fee to be at city `v` at exactly time `t`. Time only increases, so fill it in increasing `t`.

??? tip "Approach"
    For every `t` from 1 to `maxTime`, relax every edge in both directions from `t − w`. Answer = min over `t` of `dp[t][n−1]`. O(maxTime · E), at most a million steps here. Dijkstra on `(fee, time)` that keeps the best time per city also works.

??? success "Java solution · O(maxTime · E)"
    ```java title="MinCostInTime.java"
    class Solution {
        public int minCost(int maxTime, int[][] edges, int[] passingFees) {
            int n = passingFees.length, INF = Integer.MAX_VALUE;
            int[][] dp = new int[maxTime + 1][n];          // dp[t][v]: cheapest fee at v at time t
            for (int[] row : dp) Arrays.fill(row, INF);
            dp[0][0] = passingFees[0];
            for (int t = 1; t <= maxTime; t++)
                for (int[] e : edges) {
                    int u = e[0], v = e[1], w = e[2];
                    if (w > t) continue;
                    if (dp[t - w][u] != INF) dp[t][v] = Math.min(dp[t][v], dp[t - w][u] + passingFees[v]);
                    if (dp[t - w][v] != INF) dp[t][u] = Math.min(dp[t][u], dp[t - w][v] + passingFees[u]);
                }
            int best = INF;
            for (int t = 0; t <= maxTime; t++) best = Math.min(best, dp[t][n - 1]);
            return best == INF ? -1 : best;
        }
    }
    ```

---

### 12. Web Crawler Multithreaded

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="dr:web-crawler-mt" disabled> Done</label>
[LeetCode 1242 ↗](https://leetcode.com/problems/web-crawler-multithreaded/) <span class="tag">🟡 Medium</span> <span class="tag">BFS in waves on a thread pool</span>
</div>

**Problem.** Starting from `startUrl`, return every URL reachable through `htmlParser.getUrls(url)` that has the **same hostname**. `getUrls` is slow (a network call), so crawl in parallel.

**Example.** start `http://news.yahoo.com/news/topics/` → every `news.yahoo.com` page linked from it, transitively; `news.google.com` links are ignored.

??? question "Hint 1"
    Single-threaded, this is BFS with a visited set. What's slow, and what can run at the same time?

??? question "Hint 2"
    Submit each `getUrls` call to a thread pool. Collect a whole BFS level (a "wave") of futures, then process their results on the main thread.

??? tip "Approach"
    Only the main thread touches `seen`, so it needs no lock; the pool only does the slow fetches. Waves also make the **depth-limit follow-up** Databricks candidates report trivial: stop after `d` waves. Shut the pool down in `finally`. Other follow-ups: per-host politeness limits, and retries for failed fetches.

??? success "Java solution · O(V + E) fetches, parallel per level"
    ```java title="WebCrawlerMultithreaded.java"
    class Solution {
        public List<String> crawl(String startUrl, HtmlParser htmlParser) {
            String host = host(startUrl);
            Set<String> seen = new HashSet<>(List.of(startUrl));      // only this thread touches it
            ExecutorService pool = Executors.newFixedThreadPool(8);
            try {
                List<Future<List<String>>> wave = List.of(pool.submit(() -> htmlParser.getUrls(startUrl)));
                while (!wave.isEmpty()) {                             // one BFS level per wave
                    List<Future<List<String>>> next = new ArrayList<>();
                    for (Future<List<String>> f : wave)
                        for (String u : f.get())
                            if (host(u).equals(host) && seen.add(u))
                                next.add(pool.submit(() -> htmlParser.getUrls(u)));
                    wave = next;
                }
            } catch (InterruptedException | ExecutionException e) {
                throw new RuntimeException(e);
            } finally {
                pool.shutdownNow();
            }
            return new ArrayList<>(seen);
        }

        private static String host(String url) { return url.split("/")[2]; }   // "http://host/path"
    }
    ```

---

### 13. Remove Comments

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="dr:remove-comments" disabled> Done</label>
[LeetCode 722 ↗](https://leetcode.com/problems/remove-comments/) <span class="tag">🟡 Medium</span> <span class="tag">character state machine</span>
</div>

**Problem.** Remove `//` line comments and `/* ... */` block comments from C++ source lines. A block comment can span lines and join the text before and after it into one line. Drop lines that end up empty.

**Example.** `["a/*comment", "line", "more_comment*/b"]` → `["ab"]`

??? question "Hint 1"
    Read character by character with one flag: are we inside a block comment?

??? question "Hint 2"
    Keep building the current output line across source lines while inside a block, and only emit it when you're outside a block at the end of a source line.

??? tip "Approach"
    Outside a block: `/*` starts one (skip both chars), `//` drops the rest of the line, anything else is copied. Inside: only `*/` matters. Skipping both characters of a marker is what makes `/*/` correctly *not* close the comment.

??? success "Java solution · O(total characters)"
    ```java title="RemoveComments.java"
    class Solution {
        public List<String> removeComments(String[] source) {
            List<String> out = new ArrayList<>();
            StringBuilder line = new StringBuilder();
            boolean inBlock = false;
            for (String s : source) {
                for (int i = 0; i < s.length(); i++) {
                    if (inBlock) {
                        if (s.startsWith("*/", i)) { inBlock = false; i++; }
                    } else if (s.startsWith("/*", i)) {
                        inBlock = true;
                        i++;
                    } else if (s.startsWith("//", i)) {
                        break;
                    } else {
                        line.append(s.charAt(i));
                    }
                }
                if (!inBlock && line.length() > 0) { out.add(line.toString()); line.setLength(0); }
            }
            return out;
        }
    }
    ```

---

### 14. Sparse Matrix Multiplication

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="dr:sparse-matrix" disabled> Done</label>
[LeetCode 311 ↗](https://leetcode.com/problems/sparse-matrix-multiplication/) <span class="tag">🟡 Medium</span> <span class="tag">skip the zeros</span>
</div>

**Problem.** Multiply two sparse matrices `mat1` (m×k) and `mat2` (k×n).

**Example.** `[[1,0,0],[-1,0,3]] × [[7,0,0],[0,0,0],[0,0,1]]` → `[[7,0,0],[-7,0,3]]`

??? question "Hint 1"
    The textbook triple loop does m·k·n multiplications, most of them by zero.

??? question "Hint 2"
    Loop `i`, then `p`, then `j`. If `mat1[i][p]` is zero, the whole inner loop contributes nothing, so skip it.

??? tip "Approach"
    Reordering the loops lets you skip zero entries of `mat1` early. The follow-up candidates report (sparse matrix × vector, or "the matrices don't fit in memory") wants a compressed form: store each row as a list of `(col, value)` pairs and only multiply the non-zeros. Say how you'd pick a format: rows of pairs (CSR) for row-wise products.

??? success "Java solution · O(m·k + nnz(mat1)·n)"
    ```java title="SparseMatrixMultiply.java"
    class Solution {
        public int[][] multiply(int[][] mat1, int[][] mat2) {
            int m = mat1.length, k = mat2.length, n = mat2[0].length;
            int[][] out = new int[m][n];
            for (int i = 0; i < m; i++)
                for (int p = 0; p < k; p++) {
                    if (mat1[i][p] == 0) continue;
                    for (int j = 0; j < n; j++)
                        if (mat2[p][j] != 0) out[i][j] += mat1[i][p] * mat2[p][j];
                }
            return out;
        }
    }
    ```

---

### 15. The Skyline Problem

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="dr:skyline" disabled> Done</label>
[LeetCode 218 ↗](https://leetcode.com/problems/the-skyline-problem/) <span class="tag">🔴 Hard</span> <span class="tag">sweep line + multiset of heights</span>
</div>

**Problem.** Buildings are `[left, right, height]`. Return the skyline's key points: `[x, height]` wherever the outline's height changes.

**Example.** `[[2,9,10],[3,7,15],[5,12,12],[15,20,10],[19,24,8]]` → `[[2,10],[3,15],[7,12],[12,0],[15,10],[20,8],[24,0]]`

??? question "Hint 1"
    The outline only changes where a building starts or ends. Sweep those x-coordinates left to right.

??? question "Hint 2"
    Keep the heights of the buildings currently "open" in a multiset. The outline height is its maximum; record a point whenever the maximum changes.

??? tip "Approach"
    Events: start as `(x, −h)`, end as `(x, h)`. Sorting by `x` then by that number processes starts before ends at the same `x` (taller starts first, lower ends first), which avoids fake points. A `TreeMap<height, count>` is the multiset, seeded with ground level `0`.

??? success "Java solution · O(n log n)"
    ```java title="Skyline.java"
    class Solution {
        public List<List<Integer>> getSkyline(int[][] buildings) {
            List<int[]> events = new ArrayList<>();                  // {x, -h} start, {x, h} end
            for (int[] b : buildings) { events.add(new int[]{b[0], -b[2]}); events.add(new int[]{b[1], b[2]}); }
            events.sort((a, b) -> a[0] != b[0] ? Integer.compare(a[0], b[0]) : Integer.compare(a[1], b[1]));
            TreeMap<Integer, Integer> live = new TreeMap<>(Map.of(0, 1));   // height -> count
            List<List<Integer>> out = new ArrayList<>();
            int prev = 0;
            for (int[] e : events) {
                if (e[1] < 0) live.merge(-e[1], 1, Integer::sum);
                else if (live.merge(e[1], -1, Integer::sum) == 0) live.remove(e[1]);
                int cur = live.lastKey();
                if (cur != prev) { out.add(List.of(e[0], cur)); prev = cur; }
            }
            return out;
        }
    }
    ```

---

### 16. Convert Binary Search Tree to Sorted Doubly Linked List

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="dr:bst-to-dll" disabled> Done</label>
[LeetCode 426 ↗](https://leetcode.com/problems/convert-binary-search-tree-to-sorted-doubly-linked-list/) <span class="tag">🟡 Medium</span> <span class="tag">inorder with a "last" pointer</span>
</div>

**Problem.** Rewire a BST in place into a **circular** sorted doubly linked list: `left` = previous, `right` = next. Return the smallest node.

**Example.** `[4,2,5,1,3]` → `1 ⇄ 2 ⇄ 3 ⇄ 4 ⇄ 5`, and `5.right = 1`, `1.left = 5`

??? question "Hint 1"
    Inorder traversal visits the nodes in sorted order.

??? question "Hint 2"
    Keep the previously visited node. When you visit a node, link `last.right = node` and `node.left = last`.

??? tip "Approach"
    Inorder with two fields: `first` (the smallest node) and `last`. After the traversal, close the circle. Rewiring `left` is safe because inorder has already finished with a node's left subtree by the time it's visited.

??? success "Java solution · O(n) · O(h) stack"
    ```java title="BstToDll.java"
    class Solution {
        private Node first, last;

        public Node treeToDoublyList(Node root) {
            if (root == null) return null;
            first = last = null;
            inorder(root);
            last.right = first;                            // close the circle
            first.left = last;
            return first;
        }

        private void inorder(Node n) {
            if (n == null) return;
            inorder(n.left);
            if (last == null) first = n;
            else { last.right = n; n.left = last; }
            last = n;
            inorder(n.right);
        }
    }
    ```

---

### 17. Vertical Order Traversal of a Binary Tree

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="dr:vertical-traversal" disabled> Done</label>
[LeetCode 987 ↗](https://leetcode.com/problems/vertical-order-traversal-of-a-binary-tree/) <span class="tag">🔴 Hard</span> <span class="tag">sort by (column, row, value)</span>
</div>

**Problem.** Group nodes by column, left to right. Within a column, order top to bottom; nodes at the **same row and column** are ordered by value.

**Example.** `[1,2,3,4,5,6,7]` → `[[4],[2],[1,5,6],[3],[7]]`

??? question "Hint 1"
    How is this different from Binary Tree Vertical Order Traversal (chapter 8)? Look at the tie rule.

??? question "Hint 2"
    Collect `(column, row, value)` for every node, sort, then cut into groups by column.

??? tip "Approach"
    The tie-break by value is what breaks BFS-only solutions. Sorting all triples is simple and O(n log n). Be ready to explain why the medium version (BFS order for ties) doesn't need the sort.

??? success "Java solution · O(n log n)"
    ```java title="VerticalTraversal.java"
    class Solution {
        public List<List<Integer>> verticalTraversal(TreeNode root) {
            List<int[]> nodes = new ArrayList<>();                    // {col, row, val}
            collect(root, 0, 0, nodes);
            nodes.sort((a, b) -> a[0] != b[0] ? a[0] - b[0] : a[1] != b[1] ? a[1] - b[1] : a[2] - b[2]);
            List<List<Integer>> out = new ArrayList<>();
            int col = Integer.MIN_VALUE;
            for (int[] n : nodes) {
                if (n[0] != col) { col = n[0]; out.add(new ArrayList<>()); }
                out.get(out.size() - 1).add(n[2]);
            }
            return out;
        }

        private void collect(TreeNode n, int row, int col, List<int[]> nodes) {
            if (n == null) return;
            nodes.add(new int[]{col, row, n.val});
            collect(n.left, row + 1, col - 1, nodes);
            collect(n.right, row + 1, col + 1, nodes);
        }
    }
    ```

---

### 18. Insert Delete GetRandom O(1) - Duplicates allowed

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="dr:randomized-collection" disabled> Done</label>
[LeetCode 381 ↗](https://leetcode.com/problems/insert-delete-getrandom-o1-duplicates-allowed/) <span class="tag">🔴 Hard</span> <span class="tag">array + value → set of indexes</span>
</div>

**Problem.** A multiset with `insert`, `remove` (one copy) and `getRandom` (each element equally likely, so duplicates are more likely), all average O(1). `insert` returns true if the value was absent; `remove` returns true if it was present.

**Example.** `insert(1)` → true, `insert(1)` → false, `insert(2)` → true, `getRandom()` → 1 with probability 2/3

??? question "Hint 1"
    Start from the no-duplicates version (chapter 19): an array for random access, a map for positions, and "swap with last, then pop" for removal.

??? question "Hint 2"
    With duplicates, the map stores a **set** of indexes per value.

??? tip "Approach"
    To remove `val`: take any index `i` from its set, move the last element into slot `i`, and fix the last element's index set (add `i`, remove the old last index, **in that order**, which also handles `i` being the last slot). Then pop the array.

??? success "Java solution · O(1) average"
    ```java title="RandomizedCollection.java"
    class RandomizedCollection {
        private final List<Integer> vals = new ArrayList<>();
        private final Map<Integer, Set<Integer>> idx = new HashMap<>();   // value -> positions
        private final Random rnd = new Random();

        public boolean insert(int val) {
            Set<Integer> s = idx.computeIfAbsent(val, k -> new HashSet<>());
            s.add(vals.size());
            vals.add(val);
            return s.size() == 1;
        }

        public boolean remove(int val) {
            Set<Integer> s = idx.get(val);
            if (s == null) return false;
            int i = s.iterator().next();
            s.remove(i);
            int lastIdx = vals.size() - 1, last = vals.get(lastIdx);
            vals.set(i, last);
            Set<Integer> ls = idx.get(last);
            ls.add(i);                                     // add before remove: i may equal lastIdx
            ls.remove(lastIdx);
            vals.remove(lastIdx);
            if (s.isEmpty()) idx.remove(val);
            return true;
        }

        public int getRandom() { return vals.get(rnd.nextInt(vals.size())); }
    }
    ```

---

### 19. Intersection of Two Arrays II

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="dr:intersect-ii" disabled> Done</label>
[LeetCode 350 ↗](https://leetcode.com/problems/intersection-of-two-arrays-ii/) <span class="tag">🟢 Easy</span> <span class="tag">count the smaller array</span>
</div>

**Problem.** Return the intersection of two arrays, with each element appearing as many times as it appears in both.

**Example.** `[1,2,2,1], [2,2]` → `[2,2]` · `[4,9,5], [9,4,9,8,4]` → `[9,4]` (any order)

??? question "Hint 1"
    Count occurrences in one array, then walk the other and use up counts.

??? question "Hint 2"
    Count the **smaller** array to keep the map small.

??? tip "Approach"
    The follow-ups are the interesting part, and Databricks likes data-size follow-ups. *Both sorted?* Two pointers, O(1) extra space. *`nums2` on disk and too big for memory?* Stream it in chunks against the counts of `nums1`. *Both too big?* External sort both, then merge with two pointers.

??? success "Java solution · O(m + n)"
    ```java title="IntersectArraysII.java"
    class Solution {
        public int[] intersect(int[] nums1, int[] nums2) {
            if (nums1.length > nums2.length) return intersect(nums2, nums1);
            Map<Integer, Integer> count = new HashMap<>();
            for (int x : nums1) count.merge(x, 1, Integer::sum);
            int[] out = new int[nums1.length];
            int k = 0;
            for (int x : nums2)
                if (count.getOrDefault(x, 0) > 0) { count.merge(x, -1, Integer::sum); out[k++] = x; }
            return Arrays.copyOf(out, k);
        }
    }
    ```

!!! quip "Meanwhile"
    Halfway through Databricks. If you've started describing your weekend in terms of "eliminations left", that's normal here.

---

## Databricks: reported custom rounds

These aren't on LeetCode. Candidates describe them as "implement a class" rounds that grow with follow-ups.

### 20. Key-value store with load metrics

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="dr:kv-load" disabled> Done</label>
<span class="tag">🟡 Medium</span> <span class="tag">ring of per-second buckets</span>
</div>

**Problem.** Build a key-value store with `put(key, value)` and `get(key)`, plus `getLoad()` and `putLoad()`: the average number of calls per second over the **last 5 minutes**. (Reported on 1Point3Acres and prep sites as "KV store with rolling QPS"; a recent onsite asked a variant of Design Hit Counter.)

**Example.** 3 `get`s at second 10 and 1 at second 200: at second 250, `getLoad()` = 4 / 300. At second 400, the second-10 calls have expired: 1 / 300.

??? question "Hint 1"
    Storing every timestamp works but grows with traffic. You only need counts per second.

??? question "Hint 2"
    A ring of 300 buckets indexed by `second % 300`. Each bucket remembers which second it belongs to, so a stale bucket can be reset on reuse.

??? tip "Approach"
    Memory is O(window), not O(requests). `record` is O(1); `load` sums 300 buckets, also O(1) in the window size. The clock is passed in so the class is testable; in production you'd read it inside. **Follow-ups:** thread safety (synchronize, or use `AtomicLong` buckets with a CAS when resetting a stale one), per-key load (a ring per hot key), and finer windows (ms buckets, or two levels).

??? success "Java solution · O(1) per call, O(window) memory"
    ```java title="KVStoreWithLoad.java"
    class KVStoreWithLoad {
        private static final int WINDOW = 300;                         // seconds
        private final Map<String, String> data = new HashMap<>();
        private final int[] getSecond = new int[WINDOW], getCount = new int[WINDOW];
        private final int[] putSecond = new int[WINDOW], putCount = new int[WINDOW];

        public void put(String key, String value, int now) { record(putSecond, putCount, now); data.put(key, value); }
        public String get(String key, int now) { record(getSecond, getCount, now); return data.get(key); }

        public double getLoad(int now) { return total(getSecond, getCount, now) / (double) WINDOW; }
        public double putLoad(int now) { return total(putSecond, putCount, now) / (double) WINDOW; }

        private static void record(int[] second, int[] count, int now) {
            int b = now % WINDOW;
            if (second[b] != now) { second[b] = now; count[b] = 0; }    // stale bucket: reuse it
            count[b]++;
        }

        private static int total(int[] second, int[] count, int now) {
            int sum = 0;
            for (int b = 0; b < WINDOW; b++) if (now - second[b] < WINDOW) sum += count[b];
            return sum;
        }
    }
    ```

---

### 21. Snapshot set with an iterator

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="dr:snapshot-set" disabled> Done</label>
<span class="tag">🔴 Hard</span> <span class="tag">versioned entries, O(1) snapshot</span>
</div>

**Problem.** A set with `add`, `remove` and `contains`, plus `iterator()`: the iterator must return the elements exactly as they were **when it was created**, even if the set changes while you iterate. Creating an iterator must be O(1) (no copying).

**Example.** `add(1)`, `add(2)`, `it = iterator()`, `remove(1)`, `add(3)` → `it` yields `1, 2`; a new iterator yields `2, 3`.

??? question "Hint 1"
    Copy-on-iterate is O(n) per iterator. Instead, never destroy information: record **when** each element was added and removed.

??? question "Hint 2"
    Keep a version counter that increases each time an iterator is created. An element belongs to snapshot `s` if it was added at version ≤ `s` and removed at a version > `s`.

??? tip "Approach"
    An append-only log of entries (value, addedAt, removedAt) and a map from value to its live entry. The iterator remembers its version and the log length at creation, then skips entries that weren't alive at its version. Same idea as Snapshot Array and as MVCC in databases (a good thing to say at Databricks). **Follow-up:** the log keeps dead entries forever; compact it once no open iterator can see them (track the oldest live iterator version).

??? success "Java solution · O(1) add/remove/contains/iterator()"
    ```java title="SnapshotSet.java"
    class SnapshotSet<T> {
        private static final class Entry<T> {
            final T value;
            final int addedAt;
            int removedAt = Integer.MAX_VALUE;
            Entry(T value, int addedAt) { this.value = value; this.addedAt = addedAt; }
        }

        private final List<Entry<T>> log = new ArrayList<>();          // every add, in order
        private final Map<T, Entry<T>> live = new HashMap<>();
        private int version = 0;                                       // bumps on each snapshot

        public boolean add(T x) {
            if (live.containsKey(x)) return false;
            Entry<T> e = new Entry<>(x, version);
            log.add(e);
            live.put(x, e);
            return true;
        }

        public boolean remove(T x) {
            Entry<T> e = live.remove(x);
            if (e == null) return false;
            e.removedAt = version;
            return true;
        }

        public boolean contains(T x) { return live.containsKey(x); }

        /** Sees the set as it is now, whatever happens to the set afterwards. */
        public Iterator<T> iterator() {
            final int snap = version++, end = log.size();
            return new Iterator<T>() {
                private int i = -1;                                    // -1: not positioned yet

                private int advance(int j) {
                    while (j < end && !(log.get(j).addedAt <= snap && log.get(j).removedAt > snap)) j++;
                    return j;
                }

                public boolean hasNext() {
                    if (i < 0) i = advance(0);
                    return i < end;
                }

                public T next() {
                    if (!hasNext()) throw new NoSuchElementException();
                    T v = log.get(i).value;
                    i = advance(i + 1);
                    return v;
                }
            };
        }
    }
    ```

---

### 22. IP firewall with CIDR rules

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="dr:firewall" disabled> Done</label>
<span class="tag">🟡 Medium</span> <span class="tag">binary trie on address bits</span>
</div>

**Problem.** Rules like `ALLOW 10.0.0.0/8` or `DENY 10.1.0.0/16` are checked **in the order they were added**; the first rule whose block contains the address decides. No match means deny. Support `addRule(action, cidr)` and `isAllowed(ip)` for many lookups. (Reported as "IP/CIDR firewall matching", the practical cousin of IP to CIDR.)

**Example.** `DENY 10.1.0.0/16`, `ALLOW 10.0.0.0/8` → `10.1.2.3` denied, `10.2.3.4` allowed, `8.8.8.8` denied

??? question "Hint 1"
    Scanning all rules per lookup is O(rules). Each rule is really a bit prefix of length `p`.

??? question "Hint 2"
    Insert each rule's prefix into a binary trie and store the rule's index at the prefix's node. A lookup walks the address's 32 bits and sees every matching prefix on the way.

??? tip "Approach"
    Lookup = minimum rule index over the trie nodes on the address's path (first match wins), so O(32) per query however many rules there are. If the policy were *longest prefix wins* (as in routers), keep the deepest match instead: one line changes, and saying so shows you understood the rule. A rule without `/p` means `/32`.

??? success "Java solution · O(32) per rule and per lookup"
    ```java title="Firewall.java"
    class Firewall {
        private static final class TrieNode {
            final TrieNode[] kid = new TrieNode[2];
            int rule = Integer.MAX_VALUE;                              // earliest rule ending here
        }

        private final TrieNode root = new TrieNode();
        private final List<Boolean> allow = new ArrayList<>();

        public void addRule(String action, String cidr) {
            String[] parts = cidr.split("/");
            long ip = parse(parts[0]);
            int len = parts.length > 1 ? Integer.parseInt(parts[1]) : 32;
            TrieNode n = root;
            for (int b = 0; b < len; b++) {
                int bit = (int) (ip >> (31 - b)) & 1;
                if (n.kid[bit] == null) n.kid[bit] = new TrieNode();
                n = n.kid[bit];
            }
            n.rule = Math.min(n.rule, allow.size());
            allow.add(action.equals("ALLOW"));
        }

        public boolean isAllowed(String address) {
            long ip = parse(address);
            int first = root.rule;
            TrieNode n = root;
            for (int b = 0; b < 32 && n != null; b++) {
                n = n.kid[(int) (ip >> (31 - b)) & 1];
                if (n != null) first = Math.min(first, n.rule);
            }
            return first != Integer.MAX_VALUE && allow.get(first);    // no match: deny
        }

        static long parse(String ip) {
            long x = 0;
            for (String part : ip.split("\\.")) x = x * 256 + Integer.parseInt(part);
            return x;
        }
    }
    ```

---

### 23. Division with only shifts and subtraction

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="dr:shift-divide" disabled> Done</label>
<span class="tag">🟡 Medium</span> <span class="tag">binary long division</span>
</div>

**Problem.** A candidate was handed the documentation of a small assembly-like language (add, subtract, shift, compare, jump) and asked to write division returning **quotient and remainder**. Here's the algorithm you'd translate: divide non-negative `a` by positive `b` using only shifts, `+`, `-` and comparisons.

**Example.** `17 / 5` → quotient `3`, remainder `2`

??? question "Hint 1"
    Repeated subtraction works but takes up to `a / b` steps (two billion for `a = 2³¹ − 1`, `b = 1`).

??? question "Hint 2"
    Do grade-school long division in base 2: bring down one bit of `a` at a time into a running remainder; if the remainder is ≥ `b`, subtract and write a 1 in the quotient.

??? tip "Approach"
    32 iterations, each a shift, an OR, a compare and maybe a subtract, which maps one-to-one onto a few assembly instructions with a loop counter. In the round, write the algorithm in pseudocode first, then translate register by register. The signed version with overflow rules is LeetCode 29, Divide Two Integers.

??? success "Java solution · O(32)"
    ```java title="ShiftDivide.java"
    class ShiftDivide {
        /** {quotient, remainder} for a >= 0 and b > 0, with no * / or %. */
        public int[] divide(int a, int b) {
            long rem = 0;
            int q = 0;
            for (int bit = 31; bit >= 0; bit--) {
                rem = (rem << 1) | ((a >> bit) & 1);       // bring down the next bit
                q <<= 1;
                if (rem >= b) { rem -= b; q |= 1; }
            }
            return new int[]{q, (int) rem};
        }
    }
    ```

---

### 24. Concurrent buffered logger

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="dr:buffered-logger" disabled> Done</label>
<span class="tag">🟡 Medium</span> <span class="tag">bounded queue + background writer</span>
</div>

**Problem.** Many threads call `log(message)`. Writing to disk is slow, so messages go into a buffer that a background thread writes out **in batches**. The buffer is bounded. `close()` must write everything logged before it and stop the writer. (Reported for Databricks' concurrency round; interviewing.io describes "a logger that processes messages in a queue".)

**Example.** 4 threads × 250 messages, buffer 16, batches of at most 10 → the sink receives 1,000 messages in batches of ≤ 10, each thread's messages in its own order.

??? question "Hint 1"
    What should happen when producers are faster than the disk: drop messages, grow memory forever, or slow the producers down?

??? question "Hint 2"
    `ArrayBlockingQueue`: `put` blocks when full (backpressure). The writer blocks on `take()` for the first message, then `drainTo` grabs whatever else is ready, up to the batch size.

??? tip "Approach"
    One writer thread means the sink needs no locking, and per-producer order is preserved because the queue is FIFO. Shut down with a **poison pill** (a sentinel object compared by identity) so everything queued before it is flushed. Things to say: what if the sink throws (retry, or count and drop), a time-based flush for quiet periods (`poll(timeout)` instead of `take()`), and why not just `synchronized` around file writes (every caller would wait for the disk).

??? success "Java solution · O(1) per log call"
    ```java title="BufferedLogger.java"
    class BufferedLogger implements AutoCloseable {
        private static final String STOP = new String("stop");     // unique object, compared by ==
        private final BlockingQueue<String> queue;
        private final Consumer<List<String>> sink;
        private final int batchSize;
        private final Thread writer;

        BufferedLogger(int capacity, int batchSize, Consumer<List<String>> sink) {
            this.queue = new ArrayBlockingQueue<>(capacity);
            this.batchSize = batchSize;
            this.sink = sink;
            this.writer = new Thread(this::drainLoop, "log-writer");
            writer.start();
        }

        /** Blocks while the buffer is full, so a slow disk slows producers instead of eating memory. */
        public void log(String message) throws InterruptedException { queue.put(message); }

        private void drainLoop() {
            List<String> batch = new ArrayList<>();
            try {
                while (true) {
                    batch.add(queue.take());                       // wait for work
                    queue.drainTo(batch, batchSize - 1);           // plus whatever else is ready
                    boolean stop = batch.removeIf(m -> m == STOP);
                    if (!batch.isEmpty()) sink.accept(List.copyOf(batch));
                    batch.clear();
                    if (stop) return;
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        /** Flushes everything logged before this call, then stops the writer. */
        @Override public void close() throws InterruptedException {
            queue.put(STOP);
            writer.join();
        }
    }
    ```

---

## Replit: reported problems

!!! note "What Replit's loop looks like (candidate reports, 2023–2026)"
    - **Online assessment** on HackerRank: two or three problems, for example one LeetCode medium/hard and one multi-part medium. New-grad OAs have also included a "RAM scheduler" class to implement and a short essay.
    - **Live coding**, about an hour, sometimes inside a Replit workspace. Problems are "not hard, but full of edge cases" with deliberately vague wording, so **ask clarifying questions** and say your assumptions out loud. Some rounds favor JavaScript/TypeScript; Java is usually fine for algorithmic rounds.
    - **Multiplayer editing** is the recurring theme: operational transformation (apply, validate, compress, transform), editor keystrokes and cursors.
    - **Design**: a rate limiter, a notification service, scaling the AI Agent's tool-call orchestration. See [Agentic System Design](../ai/agentic-system-design.md).
    - A new-grad report also mentions a **sliding window** problem with edge-case follow-ups; practice [chapter 3](03-sliding-window.md).

Problems 25 to 27 share one operation format: a list of components applied left to right with a cursor over the old document. `skip(n)` keeps the next `n` characters, `insert(s)` writes `s`, and `delete(n)` drops the next `n` characters. Anything after the last component is kept.

### 25. Apply and validate an OT operation

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="dr:ot-apply" disabled> Done</label>
<span class="tag">🟡 Medium</span> <span class="tag">cursor over the old document</span>
</div>

**Problem.** Write `apply(doc, op)` returning the new document, and `isValid(doc, op)`: false if the operation skips or deletes past the end of the document or has a negative count. Interviewers then add harder cases.

**Example.** `apply("abcdef", [skip 1, delete 2, insert "XY", skip 1])` → `"aXYdef"` · `isValid("abc", [skip 2, delete 2])` → false

??? question "Hint 1"
    Keep two things: a cursor into the old document and a builder for the new one.

??? question "Hint 2"
    `skip` copies from the cursor and advances it; `delete` only advances it; `insert` only appends. Check bounds before every advance.

??? tip "Approach"
    Clarify first: are trailing characters kept or must the op cover the whole document? Are empty or zero-length components allowed? Are counts in characters or UTF-16 code units (emoji!)? This version keeps the tail and rejects negative counts. Harder cases interviewers add: inserts at the very end, an empty document, consecutive components of the same type, and validating against a document length only.

??? success "Java solution · O(document + op)"
    ```java title="OTApply.java"
    class OTApply {
        /** One component: skip(n), insert(text) or delete(n). */
        record Op(String type, String text, int count) {
            static Op skip(int n) { return new Op("skip", null, n); }
            static Op insert(String s) { return new Op("insert", s, 0); }
            static Op delete(int n) { return new Op("delete", null, n); }
        }

        public boolean isValid(String doc, List<Op> ops) { return apply(doc, ops) != null; }

        /** The new document, or null if the operation doesn't fit the document. */
        public String apply(String doc, List<Op> ops) {
            StringBuilder out = new StringBuilder();
            int cursor = 0;
            for (Op op : ops) {
                switch (op.type()) {
                    case "insert" -> out.append(op.text());
                    case "skip", "delete" -> {
                        if (op.count() < 0 || cursor + op.count() > doc.length()) return null;
                        if (op.type().equals("skip")) out.append(doc, cursor, cursor + op.count());
                        cursor += op.count();
                    }
                    default -> { return null; }
                }
            }
            return out.append(doc, cursor, doc.length()).toString();   // the tail is kept
        }
    }
    ```

---

### 26. Compress editor actions into one OT operation

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="dr:ot-compress" disabled> Done</label>
<span class="tag">🟡 Medium</span> <span class="tag">track where each character came from</span>
</div>

**Problem.** An editor records keystroke-level actions: `insert(pos, text)` and `delete(pos, len)`, where positions refer to the document **as it is at that moment**. Turn a sequence of them into a single compact operation (adjacent components of the same type merged, no trailing skip) that takes the original document to the final one.

**Example.** On `"abc"`: `delete(1, 1)` then `insert(1, "X")` → `[skip 1, insert "X", delete 1]` (`"abc"` → `"aXc"`). Typing `h`,`e`,`l`,`l`,`o` into an empty document → `[insert "hello"]`.

??? question "Hint 1"
    Positions shift after every action, so you can't translate actions one at a time without bookkeeping. What if every character remembered where it came from?

??? question "Hint 2"
    Model the document as a list of pieces: "original character `i`" or "inserted character `c`". Apply the actions to that list. At the end, walk it: gaps in the original indexes are deletes, inserted pieces are inserts, original pieces are skips.

??? tip "Approach"
    Applying actions to the piece list is O(n) each, fine for an interview. Merge as you emit. **Test it by property**, as interviewers like to see: for random actions, `apply(original, compress(...))` must equal the document you get by applying the actions directly. Typing then backspacing the same text compresses to nothing. Follow-up: a rope or piece table for big documents.

??? success "Java solution · O(n) per action"
    ```java title="CompressEdits.java"
    class CompressEdits {
        /** pos and len refer to the document at the moment the action happens. */
        record Action(boolean insert, int pos, String text, int len) {
            static Action insert(int pos, String text) { return new Action(true, pos, text, 0); }
            static Action delete(int pos, int len) { return new Action(false, pos, null, len); }
        }

        private record Piece(int orig, char ch) {}                     // orig = -1 for inserted chars

        public List<OTApply.Op> compress(String original, List<Action> actions) {
            List<Piece> doc = new ArrayList<>();
            for (int i = 0; i < original.length(); i++) doc.add(new Piece(i, original.charAt(i)));
            for (Action a : actions) {
                if (a.insert()) {
                    List<Piece> typed = new ArrayList<>();
                    for (char c : a.text().toCharArray()) typed.add(new Piece(-1, c));
                    doc.addAll(a.pos(), typed);
                } else {
                    doc.subList(a.pos(), a.pos() + a.len()).clear();
                }
            }
            List<OTApply.Op> out = new ArrayList<>();
            int next = 0;                                              // next original index expected
            for (Piece p : doc) {
                if (p.orig() < 0) { add(out, OTApply.Op.insert(String.valueOf(p.ch()))); continue; }
                if (p.orig() > next) add(out, OTApply.Op.delete(p.orig() - next));
                add(out, OTApply.Op.skip(1));
                next = p.orig() + 1;
            }
            if (next < original.length()) add(out, OTApply.Op.delete(original.length() - next));
            if (!out.isEmpty() && out.get(out.size() - 1).type().equals("skip")) out.remove(out.size() - 1);
            return out;
        }

        private static void add(List<OTApply.Op> out, OTApply.Op op) {
            OTApply.Op last = out.isEmpty() ? null : out.get(out.size() - 1);
            if (last == null || !last.type().equals(op.type())) { out.add(op); return; }
            out.set(out.size() - 1, switch (op.type()) {
                case "insert" -> OTApply.Op.insert(last.text() + op.text());
                case "skip" -> OTApply.Op.skip(last.count() + op.count());
                default -> OTApply.Op.delete(last.count() + op.count());
            });
        }
    }
    ```

---

### 27. Transform two concurrent operations

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="dr:ot-transform" disabled> Done</label>
<span class="tag">🔴 Hard</span> <span class="tag">walk both ops in lockstep</span>
</div>

**Problem.** Two users edit the same document at the same time, producing operations `a` and `b`. Write `transform(a, b)` that rewrites `a` so it can be applied **after** `b`, such that both users end up with the same text: `apply(apply(doc, a), transform(b, a)) == apply(apply(doc, b), transform(a, b))`. This is the core of multiplayer editing, and the natural "harder case" after #25.

**Example.** On `"abc"`, user A types `X` after `a` (`a = [skip 1, insert "X"]`) while user B deletes `a` (`b = [delete 1]`). `transform(a, b)` = `[insert "X", skip 2]` turns B's `"bc"` into `"Xbc"`, and `transform(b, a)` = `[delete 1, skip 3]` turns A's `"aXbc"` into `"Xbc"`. Both converge.

??? question "Hint 1"
    Pad both operations with a final `skip` so each consumes the whole document. Then walk them in lockstep over the original text.

??? question "Hint 2"
    `a`'s inserts are copied through. `b`'s inserts become skips in the result (that text now exists). When both consume original text, take the smaller count: skip/skip → skip, delete/skip → delete, anything/delete → nothing (`b` already removed it).

??? tip "Approach"
    The one subtle part is two inserts at the same spot: both sides must agree whose goes first, so `transform` takes a tie-break flag, and the two directions use opposite flags. Test convergence with random documents and random operations, not just a hand example. Real systems (Replit, Google Docs) run this on a server that orders operations, and transform each client's pending ops against the ones it missed.

??? success "Java solution · O(|a| + |b|)"
    ```java title="OTTransform.java"
    class OTTransform {
        /** Rewrites a to apply after b. Both were made on a document of docLength chars. */
        public List<OTApply.Op> transform(List<OTApply.Op> a, List<OTApply.Op> b, int docLength, boolean aWinsTies) {
            Deque<OTApply.Op> qa = padded(a, docLength), qb = padded(b, docLength);
            List<OTApply.Op> out = new ArrayList<>();
            while (!qa.isEmpty() || !qb.isEmpty()) {
                OTApply.Op x = qa.peek(), y = qb.peek();
                boolean xIns = x != null && x.type().equals("insert"), yIns = y != null && y.type().equals("insert");
                if (xIns && (!yIns || aWinsTies)) { emit(out, x); qa.poll(); continue; }
                if (yIns) { emit(out, OTApply.Op.skip(y.text().length())); qb.poll(); continue; }
                int n = Math.min(x.count(), y.count());          // both consume original text
                if (y.type().equals("skip"))
                    emit(out, x.type().equals("skip") ? OTApply.Op.skip(n) : OTApply.Op.delete(n));
                take(qa, n);                                     // if b deleted it, a has nothing to do
                take(qb, n);
            }
            return out;
        }

        private static Deque<OTApply.Op> padded(List<OTApply.Op> ops, int docLength) {
            Deque<OTApply.Op> q = new ArrayDeque<>();
            int consumed = 0;
            for (OTApply.Op op : ops) {
                boolean empty = op.type().equals("insert") ? op.text().isEmpty() : op.count() == 0;
                if (empty) continue;
                if (!op.type().equals("insert")) consumed += op.count();
                q.add(op);
            }
            if (consumed < docLength) q.add(OTApply.Op.skip(docLength - consumed));
            return q;
        }

        private static void emit(List<OTApply.Op> out, OTApply.Op op) {       // merge with a same-type neighbor
            OTApply.Op last = out.isEmpty() ? null : out.get(out.size() - 1);
            if (last == null || !last.type().equals(op.type())) { out.add(op); return; }
            out.set(out.size() - 1, op.type().equals("insert") ? OTApply.Op.insert(last.text() + op.text())
                                                               : new OTApply.Op(op.type(), null, last.count() + op.count()));
        }

        private static void take(Deque<OTApply.Op> q, int n) {
            OTApply.Op head = q.poll();
            if (head.count() > n) q.push(new OTApply.Op(head.type(), null, head.count() - n));
        }
    }
    ```

---

### 28. Design a Text Editor

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="dr:text-editor" disabled> Done</label>
[LeetCode 2296 ↗](https://leetcode.com/problems/design-a-text-editor/) <span class="tag">🔴 Hard</span> <span class="tag">two stacks around the cursor</span>
</div>

**Problem.** An editor with a cursor: `addText(text)` types at the cursor, `deleteText(k)` backspaces up to `k` characters and returns how many were deleted, `cursorLeft(k)` / `cursorRight(k)` move the cursor and return the last `min(10, len)` characters to its left. (Replit candidates report a keystroke editor with append, move cursor, backspace, insert and delete; this LeetCode problem is the closest public version.)

**Example.** `addText("leetcode")`, `deleteText(4)` → `4`, `addText("practice")`, `cursorRight(3)` → `"etpractice"`, `cursorLeft(8)` → `"leet"`

??? question "Hint 1"
    A single string makes every edit in the middle O(n). Where do edits happen?

??? question "Hint 2"
    Always at the cursor. Split the text into "left of the cursor" and "right of the cursor (stored reversed)". Moving the cursor moves characters between the two.

??? tip "Approach"
    Two `StringBuilder`s used as stacks: typing and backspace are O(length) at the end of `left`, and moving by `k` is O(k). This is the "gap buffer" real editors use. **Follow-ups:** undo/redo (a stack of inverse actions, which is exactly what #26 compresses), and multiple cursors, which is where OT comes back in.

??? success "Java solution · O(k) per call"
    ```java title="TextEditor.java"
    class TextEditor {
        private final StringBuilder left = new StringBuilder();       // text before the cursor
        private final StringBuilder right = new StringBuilder();      // text after it, reversed

        public void addText(String text) { left.append(text); }

        public int deleteText(int k) {
            int n = Math.min(k, left.length());
            left.setLength(left.length() - n);
            return n;
        }

        public String cursorLeft(int k) {
            for (; k > 0 && left.length() > 0; k--) move(left, right);
            return tail();
        }

        public String cursorRight(int k) {
            for (; k > 0 && right.length() > 0; k--) move(right, left);
            return tail();
        }

        private static void move(StringBuilder from, StringBuilder to) {
            to.append(from.charAt(from.length() - 1));
            from.setLength(from.length() - 1);
        }

        private String tail() { return left.substring(Math.max(0, left.length() - 10)); }
    }
    ```

---

### 29. Design Memory Allocator (the "RAM scheduler")

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="dr:memory-allocator" disabled> Done</label>
[LeetCode 2502 ↗](https://leetcode.com/problems/design-memory-allocator/) <span class="tag">🟡 Medium</span> <span class="tag">first fit over a unit array</span>
</div>

**Problem.** Memory has `n` units. `allocate(size, mID)` reserves the **leftmost** block of `size` consecutive free units for `mID` and returns its start, or `-1`. `freeMemory(mID)` frees every unit owned by `mID` and returns how many. (A Replit new-grad OA asked candidates to implement a "RAM scheduler" class; this is the matching public problem.)

**Example.** `Allocator(10)`: `allocate(1,1)` → `0`, `allocate(1,2)` → `1`, `allocate(1,3)` → `2`, `freeMemory(2)` → `1`, `allocate(3,4)` → `3`, `allocate(1,1)` → `1`

??? question "Hint 1"
    With `n ≤ 1000`, an array of owners (0 = free) is plenty. How do you find the leftmost free run of length `size`?

??? question "Hint 2"
    Scan left to right counting consecutive free units; the moment the run reaches `size`, you've found the leftmost fit.

??? tip "Approach"
    O(n) per call is the expected answer. Be ready for the scale-up follow-up: a `TreeMap<start, length>` of free blocks (merge neighbors on free) plus a map from `mID` to its blocks makes both operations about O(log n) per block. Mention fragmentation, and first fit vs best fit, if the interviewer leans into OS topics.

??? success "Java solution · O(n) per call"
    ```java title="Allocator.java"
    class Allocator {
        private final int[] owner;                                    // 0 means free

        public Allocator(int n) { owner = new int[n]; }

        public int allocate(int size, int mID) {
            int run = 0;
            for (int i = 0; i < owner.length; i++) {
                run = owner[i] == 0 ? run + 1 : 0;
                if (run == size) {
                    int start = i - size + 1;
                    Arrays.fill(owner, start, i + 1, mID);
                    return start;
                }
            }
            return -1;
        }

        public int freeMemory(int mID) {
            int freed = 0;
            for (int i = 0; i < owner.length; i++)
                if (owner[i] == mID) { owner[i] = 0; freed++; }
            return freed;
        }
    }
    ```

---

### 30. Token bucket rate limiter

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="dr:token-bucket" disabled> Done</label>
<span class="tag">🟡 Medium</span> <span class="tag">lazy refill on each request</span>
</div>

**Problem.** Allow bursts of up to `capacity` requests, refilling at `rate` tokens per second. `tryAcquire(now)` returns true and spends a token if one is available. (Reported in Replit coding rounds; rate limiting also comes up in its design round.)

**Example.** capacity 3, 1 token/s: at `t = 0 ms` three calls succeed and the fourth fails; at `999 ms` it still fails; at `1000 ms` one succeeds.

??? question "Hint 1"
    You don't need a timer that adds tokens. When can you compute how many tokens *would* have arrived?

??? question "Hint 2"
    On each request: add `elapsed × rate` tokens (capped at `capacity`), then try to spend one.

??? tip "Approach"
    Keep tokens in **milli-tokens** as a `long` so the arithmetic is exact (floating point turns `0.999 + 0.001` into `0.9999999…`, and a request is wrongly refused). `synchronized` makes it thread-safe. **Follow-ups:** a limiter per user (`ConcurrentHashMap<String, TokenBucketLimiter>` with `computeIfAbsent`), a distributed limiter (Redis with an atomic script), and token bucket vs sliding window (bursts allowed vs smooth).

??? success "Java solution · O(1) per request"
    ```java title="TokenBucketLimiter.java"
    class TokenBucketLimiter {
        private final long capacity;                 // in milli-tokens
        private final long refillPerMs;              // milli-tokens per ms = tokens per second
        private long tokens, lastMs;

        TokenBucketLimiter(int capacity, int tokensPerSecond, long nowMs) {
            this.capacity = capacity * 1000L;
            this.refillPerMs = tokensPerSecond;
            this.tokens = this.capacity;
            this.lastMs = nowMs;
        }

        public synchronized boolean tryAcquire(long nowMs) {
            if (nowMs > lastMs) {                    // ignore clocks that go backwards
                tokens = Math.min(capacity, tokens + (nowMs - lastMs) * refillPerMs);
                lastMs = nowMs;
            }
            if (tokens < 1000) return false;
            tokens -= 1000;
            return true;
        }
    }
    ```

!!! quip "Before you go"
    You can now merge two people typing in the same file without anyone losing a semicolon. That's more than most group chats manage.

---

**Back to:** [Sheet overview](index.md) · **Company favorites:** [Company Question Bank](company-bank.md)
