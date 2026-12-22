# Graphs: BFS, DFS, Topological Sort

Many problems are graphs in disguise: grids, word ladders, dependencies, states of a puzzle. **Step one is always: what are the nodes, and what are the edges?**

!!! quip "Commentary"
    Grids, word ladders, course schedules, flights: graphs are the masters of disguise of interview land.

---

## Signals

| Problem says | Algorithm |
|---|---|
| Islands, regions, flood fill, connected components | DFS or BFS |
| **Shortest** path / min steps, unweighted | **BFS** |
| Min steps from **multiple sources** (rotting oranges, walls & gates) | **Multi-source BFS** |
| Prerequisites, ordering, build dependencies, "is it possible to finish" | **Topological sort** |
| Detect a cycle (directed) | Topo sort / DFS with 3 colors |
| Bipartite, 2-coloring | BFS/DFS coloring |
| Transform word A into B one change at a time | BFS over implicit graph |
| Weighted shortest path | Dijkstra → see [Advanced Graphs](graphs-advanced.md) |

## Modeling: build the graph

```java
// Edge list → adjacency list
List<List<Integer>> adj = new ArrayList<>();
for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
for (int[] e : edges) {
    adj.get(e[0]).add(e[1]);
    adj.get(e[1]).add(e[0]);     // omit for directed graphs
}
```

**Grid:** nodes are cells, edges go to the 4 neighbors. No need to build anything, just use `DIRS`.

**Implicit graph:** nodes are states (strings, board configurations, lock combinations). Generate neighbors on the fly.

---

## Templates

### 1. DFS on a grid (count islands)

```java
private static final int[][] DIRS = {{1,0},{-1,0},{0,1},{0,-1}};

public int numIslands(char[][] grid) {
    int count = 0;
    for (int r = 0; r < grid.length; r++)
        for (int c = 0; c < grid[0].length; c++)
            if (grid[r][c] == '1') { count++; sink(grid, r, c); }
    return count;
}
private void sink(char[][] g, int r, int c) {
    if (r < 0 || c < 0 || r >= g.length || c >= g[0].length || g[r][c] != '1') return;
    g[r][c] = '0';                      // mark visited
    for (int[] d : DIRS) sink(g, r + d[0], c + d[1]);
}
```

### 2. BFS shortest path (unweighted)

```java
public int shortestPath(int[][] grid, int[] start, int[] target) {
    int m = grid.length, n = grid[0].length;
    boolean[][] seen = new boolean[m][n];
    Queue<int[]> q = new ArrayDeque<>();
    q.offer(start);
    seen[start[0]][start[1]] = true;             // mark when ENQUEUING, not when polling
    int steps = 0;
    while (!q.isEmpty()) {
        int size = q.size();
        for (int i = 0; i < size; i++) {
            int[] cur = q.poll();
            if (cur[0] == target[0] && cur[1] == target[1]) return steps;
            for (int[] d : DIRS) {
                int nr = cur[0] + d[0], nc = cur[1] + d[1];
                if (nr < 0 || nc < 0 || nr >= m || nc >= n || seen[nr][nc] || grid[nr][nc] == 1) continue;
                seen[nr][nc] = true;
                q.offer(new int[]{nr, nc});
            }
        }
        steps++;
    }
    return -1;
}
```

!!! tip
    **BFS finds the shortest path in unweighted graphs** because it explores in layers of distance 0, 1, 2, ... DFS does **not** find shortest paths.

### 3. Multi-source BFS

```java
// Rotting Oranges: all rotten oranges start in the queue at time 0
public int orangesRotting(int[][] grid) {
    int m = grid.length, n = grid[0].length, fresh = 0, minutes = 0;
    Queue<int[]> q = new ArrayDeque<>();
    for (int r = 0; r < m; r++)
        for (int c = 0; c < n; c++) {
            if (grid[r][c] == 2) q.offer(new int[]{r, c});
            else if (grid[r][c] == 1) fresh++;
        }
    while (!q.isEmpty() && fresh > 0) {
        for (int size = q.size(); size > 0; size--) {
            int[] cur = q.poll();
            for (int[] d : DIRS) {
                int nr = cur[0] + d[0], nc = cur[1] + d[1];
                if (nr < 0 || nc < 0 || nr >= m || nc >= n || grid[nr][nc] != 1) continue;
                grid[nr][nc] = 2; fresh--;
                q.offer(new int[]{nr, nc});
            }
        }
        minutes++;
    }
    return fresh == 0 ? minutes : -1;
}
```

### 4. DFS on an adjacency list (connected components)

```java
public int countComponents(int n, int[][] edges) {
    List<List<Integer>> adj = new ArrayList<>();          // build as shown above
    for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
    for (int[] e : edges) { adj.get(e[0]).add(e[1]); adj.get(e[1]).add(e[0]); }
    boolean[] seen = new boolean[n];
    int count = 0;
    for (int i = 0; i < n; i++) if (!seen[i]) { count++; dfs(i, adj, seen); }
    return count;
}
private void dfs(int u, List<List<Integer>> adj, boolean[] seen) {
    seen[u] = true;
    for (int v : adj.get(u)) if (!seen[v]) dfs(v, adj, seen);
}
```

---

## Topological sort

Order the nodes of a **DAG** so every edge `u → v` has `u` before `v`. If no such order exists, there's a cycle.

### Kahn's algorithm (BFS by in-degree): use this one by default

```java
// Course Schedule II: prerequisites[i] = {course, prereq}  (prereq → course)
public int[] findOrder(int n, int[][] prerequisites) {
    List<List<Integer>> adj = new ArrayList<>();
    for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
    int[] indeg = new int[n];
    for (int[] p : prerequisites) { adj.get(p[1]).add(p[0]); indeg[p[0]]++; }

    Queue<Integer> q = new ArrayDeque<>();
    for (int i = 0; i < n; i++) if (indeg[i] == 0) q.offer(i);
    int[] order = new int[n]; int idx = 0;
    while (!q.isEmpty()) {
        int u = q.poll();
        order[idx++] = u;
        for (int v : adj.get(u)) if (--indeg[v] == 0) q.offer(v);
    }
    return idx == n ? order : new int[0];     // idx < n → cycle
}
```

### DFS with 3 colors (cycle detection in directed graphs)

```java
// 0 = unvisited, 1 = visiting (on the current path), 2 = done
private boolean hasCycle(int u, List<List<Integer>> adj, int[] state) {
    state[u] = 1;
    for (int v : adj.get(u)) {
        if (state[v] == 1) return true;                  // back edge → cycle
        if (state[v] == 0 && hasCycle(v, adj, state)) return true;
    }
    state[u] = 2;
    return false;
}
```

---

## Worked example: Word Ladder

> Transform `"hit"` → `"cog"` changing one letter at a time, every intermediate word in `wordList`. Find the minimum number of words in the sequence.

**Modeling:** nodes are words, and an edge connects two words that differ by one letter. "Minimum" + unweighted → **BFS**. Generating neighbors: for each position, try `'a'..'z'` (26·L per word) rather than comparing against every word (n·L).

```java
public int ladderLength(String begin, String end, List<String> wordList) {
    Set<String> dict = new HashSet<>(wordList);
    if (!dict.contains(end)) return 0;
    Queue<String> q = new ArrayDeque<>();
    q.offer(begin);
    dict.remove(begin);
    int level = 1;
    while (!q.isEmpty()) {
        for (int size = q.size(); size > 0; size--) {
            char[] w = q.poll().toCharArray();
            for (int i = 0; i < w.length; i++) {
                char orig = w[i];
                for (char c = 'a'; c <= 'z'; c++) {
                    if (c == orig) continue;
                    w[i] = c;
                    String next = new String(w);
                    if (next.equals(end)) return level + 1;
                    if (dict.remove(next)) q.offer(next);   // remove = mark visited
                }
                w[i] = orig;
            }
        }
        level++;
    }
    return 0;
}
```

---

## Traps

!!! warning "Trap"
    - In BFS, mark visited **when enqueuing**. Marking when polling lets the same node be enqueued many times (TLE).
    - Directed vs undirected: a "visited" set alone doesn't detect cycles in directed graphs; you need the 3-color state.
    - Recursive DFS on a large grid (10⁶ cells) can overflow the stack. Use BFS or an explicit stack.
    - Disconnected graphs: loop over **all** nodes as start points.

---

## Problem ladder

### 🟢 Warm-up
- [Flood Fill](https://leetcode.com/problems/flood-fill/)
- [Find if Path Exists in Graph](https://leetcode.com/problems/find-if-path-exists-in-graph/)
- [Find the Town Judge](https://leetcode.com/problems/find-the-town-judge/)
- [Island Perimeter](https://leetcode.com/problems/island-perimeter/)

### 🟡 Core
- [Number of Islands](https://leetcode.com/problems/number-of-islands/)
- [Max Area of Island](https://leetcode.com/problems/max-area-of-island/)
- [Clone Graph](https://leetcode.com/problems/clone-graph/)
- [Rotting Oranges](https://leetcode.com/problems/rotting-oranges/)
- [Pacific Atlantic Water Flow](https://leetcode.com/problems/pacific-atlantic-water-flow/)
- [Surrounded Regions](https://leetcode.com/problems/surrounded-regions/)
- [Course Schedule](https://leetcode.com/problems/course-schedule/)
- [Course Schedule II](https://leetcode.com/problems/course-schedule-ii/)
- [Is Graph Bipartite?](https://leetcode.com/problems/is-graph-bipartite/)
- [01 Matrix](https://leetcode.com/problems/01-matrix/)
- [Shortest Path in Binary Matrix](https://leetcode.com/problems/shortest-path-in-binary-matrix/)
- [Open the Lock](https://leetcode.com/problems/open-the-lock/)
- [Evaluate Division](https://leetcode.com/problems/evaluate-division/)

### 🔴 Stretch
- [Word Ladder](https://leetcode.com/problems/word-ladder/)
- [Alien Dictionary](https://leetcode.com/problems/alien-dictionary/) (premium; a very common FAANG question)
- [Longest Increasing Path in a Matrix](https://leetcode.com/problems/longest-increasing-path-in-a-matrix/): DFS + memo
- [Shortest Path in a Grid with Obstacles Elimination](https://leetcode.com/problems/shortest-path-in-a-grid-with-obstacles-elimination/): BFS over (r, c, k) states
- [Bus Routes](https://leetcode.com/problems/bus-routes/)
- [Sliding Puzzle](https://leetcode.com/problems/sliding-puzzle/)

!!! quip "Before you go"
    Topological sort: the algorithm that tells you to put on socks before shoes. Peer review is ongoing.
