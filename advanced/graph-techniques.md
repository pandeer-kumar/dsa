# Advanced Graph Techniques

Beyond BFS/DFS/Dijkstra: the graph tools that appear in Hard problems.

!!! quip "Commentary"
    Bridges, articulation points, strongly connected components: graph theory's equivalent of reading the terms and conditions.

---

## Binary lifting: k-th ancestor and LCA in O(log n)

**Signal:** many queries about ancestors, the LCA of node pairs, or path aggregates in a tree.

`up[j][v]` = the 2ʲ-th ancestor of `v`. Any jump of k steps decomposes into powers of two.

```java
class BinaryLifting {
    private final int LOG;
    private final int[][] up;
    private final int[] depth;

    // parent[root] = -1
    BinaryLifting(int[] parent, List<List<Integer>> children, int root) {
        int n = parent.length;
        LOG = Math.max(1, 32 - Integer.numberOfLeadingZeros(n));
        up = new int[LOG][n];
        depth = new int[n];
        // BFS for depths (avoids recursion depth issues)
        Deque<Integer> q = new ArrayDeque<>();
        q.offer(root);
        while (!q.isEmpty()) {
            int u = q.poll();
            for (int c : children.get(u)) { depth[c] = depth[u] + 1; q.offer(c); }
        }
        for (int v = 0; v < n; v++) up[0][v] = parent[v] == -1 ? v : parent[v];   // root points to itself
        for (int j = 1; j < LOG; j++)
            for (int v = 0; v < n; v++) up[j][v] = up[j - 1][up[j - 1][v]];
    }

    int kthAncestor(int v, int k) {
        if (k > depth[v]) return -1;
        for (int j = 0; j < LOG; j++) if ((k >> j & 1) == 1) v = up[j][v];
        return v;
    }

    int lca(int a, int b) {
        if (depth[a] < depth[b]) { int t = a; a = b; b = t; }
        a = kthAncestor(a, depth[a] - depth[b]);       // lift to the same depth
        if (a == b) return a;
        for (int j = LOG - 1; j >= 0; j--)
            if (up[j][a] != up[j][b]) { a = up[j][a]; b = up[j][b]; }
        return up[0][a];
    }

    int dist(int a, int b) { return depth[a] + depth[b] - 2 * depth[lca(a, b)]; }
}
```

Practice: [Kth Ancestor of a Tree Node](https://leetcode.com/problems/kth-ancestor-of-a-tree-node/), [Minimum Edge Weight Equilibrium Queries in a Tree](https://leetcode.com/problems/minimum-edge-weight-equilibrium-queries-in-a-tree/).

---

## Bridges & articulation points (Tarjan)

**Signal:** "critical connections", "which edge removal disconnects the graph", "single points of failure".

`tin[u]` = discovery time; `low[u]` = the earliest discovery time reachable from u's subtree using at most one back edge. Edge `(u, v)` is a **bridge** iff `low[v] > tin[u]`.

```java
// Critical Connections in a Network (LC 1192)
private int timer = 0;
private int[] tin, low;
private List<List<Integer>> adj;
private List<List<Integer>> bridges = new ArrayList<>();

public List<List<Integer>> criticalConnections(int n, List<List<Integer>> connections) {
    adj = new ArrayList<>();
    for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
    for (List<Integer> e : connections) { adj.get(e.get(0)).add(e.get(1)); adj.get(e.get(1)).add(e.get(0)); }
    tin = new int[n]; low = new int[n];
    Arrays.fill(tin, -1);
    for (int i = 0; i < n; i++) if (tin[i] == -1) dfs(i, -1);
    return bridges;
}
private void dfs(int u, int parent) {
    tin[u] = low[u] = timer++;
    for (int v : adj.get(u)) {
        if (v == parent) continue;
        if (tin[v] != -1) low[u] = Math.min(low[u], tin[v]);        // back edge
        else {
            dfs(v, u);
            low[u] = Math.min(low[u], low[v]);
            if (low[v] > tin[u]) bridges.add(List.of(u, v));
        }
    }
}
```

(For multigraphs with parallel edges, skip the parent *edge id* instead of the parent node.)

---

## Strongly connected components (Kosaraju)

**Signal:** directed graph; "groups where everyone can reach everyone", condensing cycles into a DAG.

```java
// 1) DFS on G and record the finish order. 2) DFS on reversed G in reverse finish order.
public int[] scc(int n, List<List<Integer>> g) {
    List<List<Integer>> rg = new ArrayList<>();
    for (int i = 0; i < n; i++) rg.add(new ArrayList<>());
    for (int u = 0; u < n; u++) for (int v : g.get(u)) rg.get(v).add(u);
    boolean[] seen = new boolean[n];
    Deque<Integer> order = new ArrayDeque<>();
    for (int i = 0; i < n; i++) if (!seen[i]) dfsOrder(i, g, seen, order);
    int[] comp = new int[n];
    Arrays.fill(comp, -1);
    int c = 0;
    while (!order.isEmpty()) {
        int u = order.pop();
        if (comp[u] == -1) assign(u, rg, comp, c++);
    }
    return comp;               // comp[v] = component id; the components are in topological order
}
private void dfsOrder(int u, List<List<Integer>> g, boolean[] seen, Deque<Integer> order) {
    seen[u] = true;
    for (int v : g.get(u)) if (!seen[v]) dfsOrder(v, g, seen, order);
    order.push(u);
}
private void assign(int u, List<List<Integer>> rg, int[] comp, int c) {
    comp[u] = c;
    for (int v : rg.get(u)) if (comp[v] == -1) assign(v, rg, comp, c);
}
```

---

## 0-1 BFS

**Signal:** shortest path where every edge costs 0 or 1. It's Dijkstra without the heap: O(V + E).

```java
// Minimum Cost to Make at Least One Valid Path in a Grid (LC 1368)
public int minCost(int[][] grid) {
    int m = grid.length, n = grid[0].length;
    int[][] dirs = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};     // matches grid values 1..4
    int[][] dist = new int[m][n];
    for (int[] row : dist) Arrays.fill(row, Integer.MAX_VALUE);
    Deque<int[]> dq = new ArrayDeque<>();
    dist[0][0] = 0;
    dq.offer(new int[]{0, 0});
    while (!dq.isEmpty()) {
        int[] cur = dq.pollFirst();
        int r = cur[0], c = cur[1];
        for (int d = 0; d < 4; d++) {
            int nr = r + dirs[d][0], nc = c + dirs[d][1];
            if (nr < 0 || nc < 0 || nr >= m || nc >= n) continue;
            int w = (grid[r][c] == d + 1) ? 0 : 1;
            if (dist[r][c] + w < dist[nr][nc]) {
                dist[nr][nc] = dist[r][c] + w;
                if (w == 0) dq.offerFirst(new int[]{nr, nc}); else dq.offerLast(new int[]{nr, nc});
            }
        }
    }
    return dist[m - 1][n - 1];
}
```

---

## Eulerian path (Hierholzer)

**Signal:** "use every edge exactly once", reconstruct an itinerary or a sequence from overlapping pairs.

```java
// Reconstruct Itinerary (LC 332): lexicographically smallest Euler path from "JFK"
public List<String> findItinerary(List<List<String>> tickets) {
    Map<String, PriorityQueue<String>> g = new HashMap<>();
    for (List<String> t : tickets) g.computeIfAbsent(t.get(0), k -> new PriorityQueue<>()).add(t.get(1));
    LinkedList<String> route = new LinkedList<>();
    Deque<String> st = new ArrayDeque<>();
    st.push("JFK");
    while (!st.isEmpty()) {
        String u = st.peek();
        PriorityQueue<String> next = g.get(u);
        if (next != null && !next.isEmpty()) st.push(next.poll());
        else route.addFirst(st.pop());        // stuck → part of the final path (in reverse)
    }
    return route;
}
```

---

## Dijkstra variants you should recognize

| Variant | Twist |
|---|---|
| Path with minimum **max** edge | `nd = max(d, w)` (*Path With Minimum Effort*, *Swim in Rising Water*) |
| Shortest path with **at most k** edges | Bellman-Ford k rounds, or state `(node, edgesUsed)` |
| Count shortest paths | Keep `ways[v]`. On a tie, add; on an improvement, reset (*Number of Ways to Arrive at Destination*) |
| Multiple sources | Push every source with dist 0 |
| Shortest path through a required node | Run Dijkstra from both endpoints and combine |
| Second-best path | Keep the two best distances per node |

---

## Problem ladder (Hard)

- [Critical Connections in a Network](https://leetcode.com/problems/critical-connections-in-a-network/)
- [Reconstruct Itinerary](https://leetcode.com/problems/reconstruct-itinerary/)
- [Valid Arrangement of Pairs](https://leetcode.com/problems/valid-arrangement-of-pairs/)
- [Minimum Cost to Make at Least One Valid Path in a Grid](https://leetcode.com/problems/minimum-cost-to-make-at-least-one-valid-path-in-a-grid/)
- [Number of Ways to Arrive at Destination](https://leetcode.com/problems/number-of-ways-to-arrive-at-destination/)
- [Kth Ancestor of a Tree Node](https://leetcode.com/problems/kth-ancestor-of-a-tree-node/)
- [Parallel Courses III](https://leetcode.com/problems/parallel-courses-iii/): topo + DP
- [Largest Color Value in a Directed Graph](https://leetcode.com/problems/largest-color-value-in-a-directed-graph/): topo + DP
- [Maximum Employees to Be Invited to a Meeting](https://leetcode.com/problems/maximum-employees-to-be-invited-to-a-meeting/): functional graph cycles
- [Second Minimum Time to Reach Destination](https://leetcode.com/problems/second-minimum-time-to-reach-destination/)
- [Checking Existence of Edge Length Limited Paths](https://leetcode.com/problems/checking-existence-of-edge-length-limited-paths/): offline + DSU

!!! quip "Before you go"
    Tarjan invented so many graph algorithms that if you don't know who came up with one, guessing "Tarjan" is right more often than it should be.
