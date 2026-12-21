# 12 · Graphs: BFS, DFS, Topological Sort

Graphs are the most common topic in today's FAANG rounds, often disguised as grids, word puzzles, or dependency lists. Learn three moves:

- **DFS / flood fill** for connectivity ("how many groups", "can I reach").
- **BFS** for **shortest path in steps** (unweighted), including **multi-source BFS** (start the queue with every source).
- **Topological sort** for dependencies ("order", "prerequisites", "is there a cycle").

Theory and templates: [Graphs pattern](../patterns/graphs.md)

<span data-sheet-page></span>

!!! tip "Grid boilerplate"
    ```java
    int[][] DIRS = {{1,0},{-1,0},{0,1},{0,-1}};
    for (int[] d : DIRS) { int nr = r + d[0], nc = c + d[1];
        if (nr < 0 || nc < 0 || nr >= R || nc >= C) continue; ... }
    ```
    Mark a cell visited **when you enqueue it**, not when you dequeue it. Otherwise the same cell enters the queue many times.

---

### 1. Number of Islands

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="gr:islands" disabled> Done</label>
[LeetCode 200 ↗](https://leetcode.com/problems/number-of-islands/) <span class="tag">🟡 Medium</span> <span class="tag">flood fill</span> <span class="tag">top-asked</span>
</div>

**Problem.** Count groups of `'1'` cells connected horizontally/vertically.

??? question "Hint 1"
    Each time you find an unvisited land cell, you've found a new island.

??? question "Hint 2"
    Then "sink" the whole island (DFS turning `'1'` into `'0'`) so you never count it again.

??? tip "Approach"
    Scan + flood fill: O(R·C). Mention that recursive DFS can overflow the stack on a 1000×1000 all-land grid. BFS or an explicit stack avoids that, and Union-Find works too (and handles the "islands added one at a time" follow-up, LeetCode 305).

??? success "Java solution · O(R·C) time"
    ```java title="NumberOfIslands.java"
    class Solution {
        public int numIslands(char[][] grid) {
            int count = 0;
            for (int r = 0; r < grid.length; r++)
                for (int c = 0; c < grid[0].length; c++)
                    if (grid[r][c] == '1') { count++; sink(grid, r, c); }
            return count;
        }
        private void sink(char[][] g, int r, int c) {
            if (r < 0 || c < 0 || r >= g.length || c >= g[0].length || g[r][c] != '1') return;
            g[r][c] = '0';
            sink(g, r + 1, c); sink(g, r - 1, c); sink(g, r, c + 1); sink(g, r, c - 1);
        }
    }
    ```

---

### 2. Max Area of Island

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="gr:max-area-island" disabled> Done</label>
[LeetCode 695 ↗](https://leetcode.com/problems/max-area-of-island/) <span class="tag">🟡 Medium</span> <span class="tag">DFS returning size</span>
</div>

**Problem.** Return the size of the largest island (grid of `0/1` ints).

??? question "Hint 1"
    Same scan as Number of Islands.

??? question "Hint 2"
    Make the DFS **return** the number of cells it sank: `1 + dfs(4 neighbors)`.

??? tip "Approach"
    A small change with a useful lesson: DFS can compute values on the way back, just like tree recursion.

??? success "Java solution · O(R·C) time"
    ```java title="MaxAreaOfIsland.java"
    class Solution {
        public int maxAreaOfIsland(int[][] grid) {
            int best = 0;
            for (int r = 0; r < grid.length; r++)
                for (int c = 0; c < grid[0].length; c++)
                    best = Math.max(best, area(grid, r, c));
            return best;
        }
        private int area(int[][] g, int r, int c) {
            if (r < 0 || c < 0 || r >= g.length || c >= g[0].length || g[r][c] != 1) return 0;
            g[r][c] = 0;
            return 1 + area(g, r + 1, c) + area(g, r - 1, c) + area(g, r, c + 1) + area(g, r, c - 1);
        }
    }
    ```

---

### 3. Clone Graph

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="gr:clone-graph" disabled> Done</label>
[LeetCode 133 ↗](https://leetcode.com/problems/clone-graph/) <span class="tag">🟡 Medium</span> <span class="tag">DFS + old→new map</span>
</div>

**Problem.** Deep-copy a connected undirected graph given one node.

??? question "Hint 1"
    Cycles mean you'll reach the same node again. How do you avoid copying it twice?

??? question "Hint 2"
    A map `original → copy` doubles as the visited set. Create the copy **before** recursing into neighbors.

??? tip "Approach"
    `clone(node)`: if mapped, return the copy. Otherwise create it, store it, then for each neighbor add `clone(neighbor)`. Same idea as Copy List with Random Pointer.

??? success "Java solution · O(V + E) time"
    ```java title="CloneGraph.java"
    class Solution {
        private final Map<Node, Node> copies = new HashMap<>();
        public Node cloneGraph(Node node) {
            if (node == null) return null;
            Node existing = copies.get(node);
            if (existing != null) return existing;
            Node copy = new Node(node.val);
            copies.put(node, copy);                       // before recursing: handles cycles
            for (Node nb : node.neighbors) copy.neighbors.add(cloneGraph(nb));
            return copy;
        }
    }
    ```

---

### 4. Rotting Oranges

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="gr:rotting-oranges" disabled> Done</label>
[LeetCode 994 ↗](https://leetcode.com/problems/rotting-oranges/) <span class="tag">🟡 Medium</span> <span class="tag">multi-source BFS</span> <span class="tag">top-asked</span>
</div>

**Problem.** `2` = rotten, `1` = fresh, `0` = empty. Each minute, rot spreads to adjacent fresh oranges. Minutes until none are fresh, or `-1` if impossible.

??? question "Hint 1"
    Rot spreads from **all** rotten oranges at the same time.

??? question "Hint 2"
    Put every rotten orange in the queue at time 0, then BFS level by level. Count fresh oranges so you can detect the impossible case.

??? tip "Approach"
    Multi-source BFS = BFS from a virtual super-source connected to all sources. It's one of the most frequently reported patterns in 2025–2026 interviews (also: 01 Matrix, Walls and Gates, "distance to nearest X").

??? success "Java solution · O(R·C) time"
    ```java title="RottingOranges.java"
    class Solution {
        public int orangesRotting(int[][] grid) {
            int R = grid.length, C = grid[0].length, fresh = 0;
            Deque<int[]> q = new ArrayDeque<>();
            for (int r = 0; r < R; r++)
                for (int c = 0; c < C; c++) {
                    if (grid[r][c] == 2) q.offer(new int[]{r, c});
                    else if (grid[r][c] == 1) fresh++;
                }
            int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
            int minutes = 0;
            while (!q.isEmpty() && fresh > 0) {
                for (int size = q.size(); size > 0; size--) {
                    int[] cur = q.poll();
                    for (int[] d : dirs) {
                        int nr = cur[0] + d[0], nc = cur[1] + d[1];
                        if (nr < 0 || nc < 0 || nr >= R || nc >= C || grid[nr][nc] != 1) continue;
                        grid[nr][nc] = 2;                   // mark on enqueue
                        fresh--;
                        q.offer(new int[]{nr, nc});
                    }
                }
                minutes++;
            }
            return fresh == 0 ? minutes : -1;
        }
    }
    ```

---

### 5. Pacific Atlantic Water Flow

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="gr:pacific-atlantic" disabled> Done</label>
[LeetCode 417 ↗](https://leetcode.com/problems/pacific-atlantic-water-flow/) <span class="tag">🟡 Medium</span> <span class="tag">reverse search from the targets</span>
</div>

**Problem.** Water flows to neighbors with height ≤ current. The Pacific touches the top and left edges; the Atlantic, the bottom and right. Return cells that can reach both.

??? question "Hint 1"
    Searching from every cell is O((RC)²). Flip it: which cells can the ocean "reach" if water flows uphill?

??? question "Hint 2"
    DFS from all Pacific-edge cells moving to neighbors with height **≥** current. Same for the Atlantic. Answer = cells in both sets.

??? tip "Approach"
    "Search backwards from the targets" turns many-to-many into two multi-source searches. A very reusable idea.

??? success "Java solution · O(R·C) time"
    ```java title="PacificAtlantic.java"
    class Solution {
        public List<List<Integer>> pacificAtlantic(int[][] h) {
            int R = h.length, C = h[0].length;
            boolean[][] pac = new boolean[R][C], atl = new boolean[R][C];
            for (int r = 0; r < R; r++) { dfs(h, pac, r, 0); dfs(h, atl, r, C - 1); }
            for (int c = 0; c < C; c++) { dfs(h, pac, 0, c); dfs(h, atl, R - 1, c); }
            List<List<Integer>> res = new ArrayList<>();
            for (int r = 0; r < R; r++)
                for (int c = 0; c < C; c++)
                    if (pac[r][c] && atl[r][c]) res.add(List.of(r, c));
            return res;
        }
        private void dfs(int[][] h, boolean[][] seen, int r, int c) {
            if (seen[r][c]) return;
            seen[r][c] = true;
            int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
            for (int[] d : dirs) {
                int nr = r + d[0], nc = c + d[1];
                if (nr < 0 || nc < 0 || nr >= h.length || nc >= h[0].length) continue;
                if (h[nr][nc] >= h[r][c]) dfs(h, seen, nr, nc);   // water flows uphill in reverse
            }
        }
    }
    ```

---

### 6. Surrounded Regions

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="gr:surrounded-regions" disabled> Done</label>
[LeetCode 130 ↗](https://leetcode.com/problems/surrounded-regions/) <span class="tag">🟡 Medium</span> <span class="tag">mark the safe ones first</span>
</div>

**Problem.** Flip every `'O'` region that is fully surrounded by `'X'` (not touching the border) to `'X'`.

??? question "Hint 1"
    It's hard to prove a region is surrounded. It's easy to prove one is **not**: it touches the border.

??? question "Hint 2"
    Flood fill from every border `'O'`, marking those cells safe (e.g. `'S'`). Then flip the remaining `'O'` to `'X'` and `'S'` back to `'O'`.

??? tip "Approach"
    Same "start from the border" idea as Pacific Atlantic. Count of Enclaves (LeetCode 1020) is the same problem.

??? success "Java solution · O(R·C) time"
    ```java title="SurroundedRegions.java"
    class Solution {
        public void solve(char[][] b) {
            int R = b.length, C = b[0].length;
            for (int r = 0; r < R; r++) { mark(b, r, 0); mark(b, r, C - 1); }
            for (int c = 0; c < C; c++) { mark(b, 0, c); mark(b, R - 1, c); }
            for (int r = 0; r < R; r++)
                for (int c = 0; c < C; c++)
                    b[r][c] = b[r][c] == 'S' ? 'O' : 'X';
        }
        private void mark(char[][] b, int r, int c) {
            if (r < 0 || c < 0 || r >= b.length || c >= b[0].length || b[r][c] != 'O') return;
            b[r][c] = 'S';
            mark(b, r + 1, c); mark(b, r - 1, c); mark(b, r, c + 1); mark(b, r, c - 1);
        }
    }
    ```

---

### 7. Course Schedule

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="gr:course-schedule" disabled> Done</label>
[LeetCode 207 ↗](https://leetcode.com/problems/course-schedule/) <span class="tag">🟡 Medium</span> <span class="tag">cycle detection (Kahn)</span> <span class="tag">top-asked</span>
</div>

**Problem.** `prerequisites[i] = [a, b]` means take `b` before `a`. Can you finish all `n` courses?

??? question "Hint 1"
    You can finish everything exactly when the dependency graph has **no cycle**.

??? question "Hint 2"
    Kahn's algorithm: repeatedly take a course with no remaining prerequisites (in-degree 0). If you process all `n`, there is no cycle.

??? tip "Approach"
    Build `b → a` edges and in-degrees. Queue all zero in-degree nodes; each time you pop one, decrement its neighbors and enqueue those that hit zero. Count processed nodes.

    DFS with three colors (unvisited / visiting / done) is the alternative: reaching a "visiting" node means a cycle.

??? success "Java solution · O(V + E) time"
    ```java title="CourseSchedule.java"
    class Solution {
        public boolean canFinish(int n, int[][] prerequisites) {
            List<List<Integer>> adj = new ArrayList<>();
            for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
            int[] indeg = new int[n];
            for (int[] p : prerequisites) { adj.get(p[1]).add(p[0]); indeg[p[0]]++; }
            Deque<Integer> q = new ArrayDeque<>();
            for (int i = 0; i < n; i++) if (indeg[i] == 0) q.offer(i);
            int done = 0;
            while (!q.isEmpty()) {
                int u = q.poll();
                done++;
                for (int v : adj.get(u)) if (--indeg[v] == 0) q.offer(v);
            }
            return done == n;
        }
    }
    ```

---

### 8. Course Schedule II

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="gr:course-schedule-ii" disabled> Done</label>
[LeetCode 210 ↗](https://leetcode.com/problems/course-schedule-ii/) <span class="tag">🟡 Medium</span> <span class="tag">topological order</span>
</div>

**Problem.** Return a valid order to take all courses, or `[]` if impossible.

??? question "Hint 1"
    The order in which Kahn's algorithm pops nodes **is** a topological order.

??? question "Hint 2"
    Record each popped node. If fewer than `n` were popped, there's a cycle.

??? tip "Approach"
    Same code as Course Schedule, collecting the order. Follow-ups: "lexicographically smallest order" → use a min-heap instead of a queue; "minimum number of semesters" → BFS level count (LeetCode 1136).

??? success "Java solution · O(V + E) time"
    ```java title="CourseScheduleII.java"
    class Solution {
        public int[] findOrder(int n, int[][] prerequisites) {
            List<List<Integer>> adj = new ArrayList<>();
            for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
            int[] indeg = new int[n];
            for (int[] p : prerequisites) { adj.get(p[1]).add(p[0]); indeg[p[0]]++; }
            Deque<Integer> q = new ArrayDeque<>();
            for (int i = 0; i < n; i++) if (indeg[i] == 0) q.offer(i);
            int[] order = new int[n];
            int idx = 0;
            while (!q.isEmpty()) {
                int u = q.poll();
                order[idx++] = u;
                for (int v : adj.get(u)) if (--indeg[v] == 0) q.offer(v);
            }
            return idx == n ? order : new int[0];
        }
    }
    ```

---

### 9. Number of Connected Components in an Undirected Graph

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="gr:connected-components" disabled> Done</label>
[LeetCode 323 ↗](https://leetcode.com/problems/number-of-connected-components-in-an-undirected-graph/) <span class="tag">🟡 Medium</span> <span class="tag">Union-Find</span>
</div>

**Problem.** `n` nodes and an edge list. Count connected components. (Premium; free as LintCode 3651.)

??? question "Hint 1"
    Start with `n` components. Each edge that joins two **different** components reduces the count by one.

??? question "Hint 2"
    Union-Find answers "are these already connected?" in near O(1).

??? tip "Approach"
    Union-Find with path compression. DFS from each unvisited node also works; Union-Find is better when edges arrive one at a time.

??? success "Java solution · O(E·α(n)) time"
    ```java title="ConnectedComponents.java"
    class Solution {
        public int countComponents(int n, int[][] edges) {
            int[] parent = new int[n];
            for (int i = 0; i < n; i++) parent[i] = i;
            int components = n;
            for (int[] e : edges) {
                int a = find(parent, e[0]), b = find(parent, e[1]);
                if (a != b) { parent[a] = b; components--; }
            }
            return components;
        }
        private int find(int[] p, int x) {
            while (p[x] != x) { p[x] = p[p[x]]; x = p[x]; }   // path halving
            return x;
        }
    }
    ```

---

### 10. Graph Valid Tree

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="gr:graph-valid-tree" disabled> Done</label>
[LeetCode 261 ↗](https://leetcode.com/problems/graph-valid-tree/) <span class="tag">🟡 Medium</span> <span class="tag">n−1 edges + no cycle</span>
</div>

**Problem.** Do the `n` nodes and undirected edges form a tree? (Premium; free as LintCode 178.)

??? question "Hint 1"
    A tree on `n` nodes has exactly `n - 1` edges and is connected.

??? question "Hint 2"
    With exactly `n - 1` edges, "connected" and "no cycle" are equivalent. Check for a cycle with Union-Find.

??? tip "Approach"
    If `edges.length != n - 1`, return `false`. Otherwise, any edge whose ends are already connected creates a cycle → `false`.

??? success "Java solution · O(n·α(n)) time"
    ```java title="GraphValidTree.java"
    class Solution {
        public boolean validTree(int n, int[][] edges) {
            if (edges.length != n - 1) return false;
            int[] parent = new int[n];
            for (int i = 0; i < n; i++) parent[i] = i;
            for (int[] e : edges) {
                int a = find(parent, e[0]), b = find(parent, e[1]);
                if (a == b) return false;
                parent[a] = b;
            }
            return true;
        }
        private int find(int[] p, int x) {
            while (p[x] != x) { p[x] = p[p[x]]; x = p[x]; }
            return x;
        }
    }
    ```

---

### 11. Shortest Path in Binary Matrix

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="gr:shortest-path-binary" disabled> Done</label>
[LeetCode 1091 ↗](https://leetcode.com/problems/shortest-path-in-binary-matrix/) <span class="tag">🟡 Medium</span> <span class="tag">BFS, 8 directions</span>
</div>

**Problem.** Shortest path of `0` cells from top-left to bottom-right, moving in 8 directions. Path length counts cells. `-1` if none.

??? question "Hint 1"
    Unweighted shortest path → BFS. DFS does not find shortest paths.

??? question "Hint 2"
    Check that the start and end cells are `0` before you begin. Store the distance in the grid or alongside the cell.

??? tip "Approach"
    BFS reaches every cell first by a shortest path, so the first time you pop the target you're done. Follow-up "with obstacles you may remove k times" (LeetCode 1293) → BFS over states `(r, c, k)`.

??? success "Java solution · O(n²) time"
    ```java title="ShortestPathBinaryMatrix.java"
    class Solution {
        public int shortestPathBinaryMatrix(int[][] grid) {
            int n = grid.length;
            if (grid[0][0] != 0 || grid[n - 1][n - 1] != 0) return -1;
            Deque<int[]> q = new ArrayDeque<>();
            q.offer(new int[]{0, 0});
            grid[0][0] = 1;                                   // store distance in the grid
            while (!q.isEmpty()) {
                int[] cur = q.poll();
                int r = cur[0], c = cur[1], d = grid[r][c];
                if (r == n - 1 && c == n - 1) return d;
                for (int dr = -1; dr <= 1; dr++)
                    for (int dc = -1; dc <= 1; dc++) {
                        int nr = r + dr, nc = c + dc;
                        if (nr < 0 || nc < 0 || nr >= n || nc >= n || grid[nr][nc] != 0) continue;
                        grid[nr][nc] = d + 1;
                        q.offer(new int[]{nr, nc});
                    }
            }
            return -1;
        }
    }
    ```

---

### 12. Word Ladder

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="gr:word-ladder" disabled> Done</label>
[LeetCode 127 ↗](https://leetcode.com/problems/word-ladder/) <span class="tag">🔴 Hard</span> <span class="tag">implicit graph BFS</span>
</div>

**Problem.** Transform `beginWord` into `endWord`, changing one letter at a time, every intermediate word in `wordList`. Return the number of words in the shortest sequence, or 0.

**Example.** `hit → hot → dot → dog → cog` → `5`

??? question "Hint 1"
    Words are nodes; an edge joins words differing in one letter. Shortest sequence → BFS.

??? question "Hint 2"
    Don't compare every pair of words. For each word, try all `L × 26` one-letter changes and look them up in a `HashSet`.

??? tip "Approach"
    Remove a word from the set when you enqueue it (that's the visited marking). O(N·L·26). Faster in practice: **bidirectional BFS**, always expanding the smaller frontier.

??? success "Java solution · O(N·L·26) time"
    ```java title="WordLadder.java"
    class Solution {
        public int ladderLength(String begin, String end, List<String> wordList) {
            Set<String> words = new HashSet<>(wordList);
            if (!words.contains(end)) return 0;
            Deque<String> q = new ArrayDeque<>();
            q.offer(begin);
            words.remove(begin);
            for (int steps = 1; !q.isEmpty(); steps++) {
                for (int size = q.size(); size > 0; size--) {
                    char[] w = q.poll().toCharArray();
                    for (int i = 0; i < w.length; i++) {
                        char orig = w[i];
                        for (char c = 'a'; c <= 'z'; c++) {
                            if (c == orig) continue;
                            w[i] = c;
                            String next = new String(w);
                            if (next.equals(end)) return steps + 1;
                            if (words.remove(next)) q.offer(next);
                        }
                        w[i] = orig;
                    }
                }
            }
            return 0;
        }
    }
    ```

---

**Next:** [13 · Advanced Graphs](13-advanced-graphs.md)
