# Advanced Graphs: Union-Find, Dijkstra, MST

---

!!! quip "Commentary"
    Advanced graphs: for when BFS isn't enough and you need algorithms named after people.

## Union-Find

### Signals
- "Are x and y connected?" with edges arriving over time (**online** connectivity)
- Count components, find the redundant edge, merge accounts
- Kruskal's MST
- "Number of islands II" (cells added one at a time)

### Template (path compression + union by size)

```java
class DSU {
    private final int[] parent, size;
    int components;

    DSU(int n) {
        parent = new int[n]; size = new int[n]; components = n;
        for (int i = 0; i < n; i++) { parent[i] = i; size[i] = 1; }
    }

    int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];   // path halving
            x = parent[x];
        }
        return x;
    }

    boolean union(int a, int b) {             // false if already connected
        int ra = find(a), rb = find(b);
        if (ra == rb) return false;
        if (size[ra] < size[rb]) { int t = ra; ra = rb; rb = t; }
        parent[rb] = ra;
        size[ra] += size[rb];
        components--;
        return true;
    }
}
```

```java
// Redundant Connection: the first edge that connects two already-connected nodes
public int[] findRedundantConnection(int[][] edges) {
    DSU dsu = new DSU(edges.length + 1);
    for (int[] e : edges) if (!dsu.union(e[0], e[1])) return e;
    return new int[0];
}
```

**DSU vs DFS:** use DSU when edges arrive incrementally or you only need connectivity. Use DFS/BFS when you need the actual paths or distances.

---

## Dijkstra

### Signals
- Shortest path with **non-negative weights**
- "Minimum cost / time / effort to reach ..."
- "Network delay", "cheapest path", "path with minimum effort"

### Template

```java
// n nodes 0..n-1, edges {u, v, w}, directed
public int[] dijkstra(int n, int[][] edges, int src) {
    List<List<int[]>> adj = new ArrayList<>();
    for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
    for (int[] e : edges) adj.get(e[0]).add(new int[]{e[1], e[2]});

    int[] dist = new int[n];
    Arrays.fill(dist, Integer.MAX_VALUE);
    dist[src] = 0;
    PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1])); // {node, dist}
    pq.offer(new int[]{src, 0});
    while (!pq.isEmpty()) {
        int[] cur = pq.poll();
        int u = cur[0], d = cur[1];
        if (d > dist[u]) continue;                 // stale entry, skip
        for (int[] e : adj.get(u)) {
            int v = e[0], nd = d + e[1];
            if (nd < dist[v]) { dist[v] = nd; pq.offer(new int[]{v, nd}); }
        }
    }
    return dist;
}
// O((V + E) log V)
```

### Variants
- **Grid Dijkstra** (Path With Minimum Effort, Swim in Rising Water): nodes are cells, and "distance" may be a max along the path instead of a sum. The same template works with `nd = Math.max(d, cost)`.
- **K stops constraint** (Cheapest Flights Within K Stops): Bellman-Ford with k+1 rounds, or BFS by levels. Plain Dijkstra is wrong here.
- **0-1 BFS:** weights are only 0 or 1. Use a deque: push front for 0, back for 1. O(V + E).
- **Negative weights:** Bellman-Ford O(VE). Rare in interviews.
- **All pairs, small n (≤ 400):** Floyd-Warshall O(n³).

```java
// Floyd-Warshall
for (int k = 0; k < n; k++)
    for (int i = 0; i < n; i++)
        for (int j = 0; j < n; j++)
            if (d[i][k] + d[k][j] < d[i][j]) d[i][j] = d[i][k] + d[k][j];   // use a safe INF
```

---

## Minimum spanning tree

### Kruskal (sort edges + DSU)

```java
public int minCostConnectPoints(int[][] pts) {
    int n = pts.length;
    List<int[]> edges = new ArrayList<>();     // {cost, i, j}
    for (int i = 0; i < n; i++)
        for (int j = i + 1; j < n; j++)
            edges.add(new int[]{Math.abs(pts[i][0]-pts[j][0]) + Math.abs(pts[i][1]-pts[j][1]), i, j});
    edges.sort((a, b) -> Integer.compare(a[0], b[0]));
    DSU dsu = new DSU(n);
    int cost = 0, used = 0;
    for (int[] e : edges) {
        if (dsu.union(e[1], e[2])) { cost += e[0]; if (++used == n - 1) break; }
    }
    return cost;
}
```

### Prim (heap, good for dense graphs)

Start from any node and repeatedly add the cheapest edge leading to an unvisited node. It's the same shape as Dijkstra, but the priority is the **edge weight**, not the total distance.

---

## Problem ladder

### 🟡 Core
- [Number of Provinces](https://leetcode.com/problems/number-of-provinces/): try both DFS and DSU
- [Redundant Connection](https://leetcode.com/problems/redundant-connection/)
- [Accounts Merge](https://leetcode.com/problems/accounts-merge/)
- [Network Delay Time](https://leetcode.com/problems/network-delay-time/)
- [Path With Minimum Effort](https://leetcode.com/problems/path-with-minimum-effort/)
- [Min Cost to Connect All Points](https://leetcode.com/problems/min-cost-to-connect-all-points/)
- [Cheapest Flights Within K Stops](https://leetcode.com/problems/cheapest-flights-within-k-stops/)
- [Number of Operations to Make Network Connected](https://leetcode.com/problems/number-of-operations-to-make-network-connected/)
- [Most Stones Removed with Same Row or Column](https://leetcode.com/problems/most-stones-removed-with-same-row-or-column/)
- [Graph Valid Tree](https://leetcode.com/problems/graph-valid-tree/) (premium)

### 🔴 Stretch
- [Swim in Rising Water](https://leetcode.com/problems/swim-in-rising-water/)
- [Reconstruct Itinerary](https://leetcode.com/problems/reconstruct-itinerary/): Hierholzer (Eulerian path)
- [Critical Connections in a Network](https://leetcode.com/problems/critical-connections-in-a-network/): Tarjan bridges
- [Making A Large Island](https://leetcode.com/problems/making-a-large-island/)
- [Minimum Cost to Make at Least One Valid Path in a Grid](https://leetcode.com/problems/minimum-cost-to-make-at-least-one-valid-path-in-a-grid/): 0-1 BFS
- [Number of Islands II](https://leetcode.com/problems/number-of-islands-ii/) (premium)

!!! quip "Before you go"
    Kruskal and Prim both build the minimum spanning tree; they just argue about whether to start with the cheapest road or the nearest town. Classic flatmates.
