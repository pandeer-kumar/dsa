# 13 · Advanced Graphs: Dijkstra, Union-Find, MST

When edges have **weights**, BFS no longer finds shortest paths: use **Dijkstra** (non-negative weights) or **Bellman-Ford** (a limited number of edges, or negative weights). When you need to merge groups and ask "same group?", use **Union-Find**. To connect everything at minimum cost, build a **minimum spanning tree**.

!!! quip "Commentary"
    Dijkstra, Union-Find and MST: the superhero team of graph algorithms. Dijkstra is the one who refuses to work with negative people.

Theory and templates: [Advanced Graphs pattern](../patterns/graphs-advanced.md) · [Graph Methods (hard)](../advanced/graph-techniques.md)

<span data-sheet-page></span>

---

### 1. Network Delay Time

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ag:network-delay" disabled> Done</label>
[LeetCode 743 ↗](https://leetcode.com/problems/network-delay-time/) <span class="tag">🟡 Medium</span> <span class="tag">Dijkstra</span>
</div>

**Problem.** Directed weighted edges `times[i] = [u, v, w]`. A signal starts at node `k` (nodes are `1..n`). How long until every node receives it? `-1` if some can't.

??? question "Hint 1"
    Each node receives the signal at its shortest-path distance from `k`. The answer is the largest of those distances.

??? question "Hint 2"
    Dijkstra: a min-heap of `(distance, node)`. When you pop a node whose distance is out of date, skip it (lazy deletion).

??? tip "Approach"
    Dijkstra works because with non-negative weights, the closest unfinished node can't be improved by going through a farther node. O((V + E) log V).

??? success "Java solution · O(E log V) time"
    ```java title="NetworkDelay.java"
    class Solution {
        public int networkDelayTime(int[][] times, int n, int k) {
            List<List<int[]>> adj = new ArrayList<>();
            for (int i = 0; i <= n; i++) adj.add(new ArrayList<>());
            for (int[] t : times) adj.get(t[0]).add(new int[]{t[1], t[2]});
            int[] dist = new int[n + 1];
            Arrays.fill(dist, Integer.MAX_VALUE);
            dist[k] = 0;
            PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0])); // {dist, node}
            pq.offer(new int[]{0, k});
            while (!pq.isEmpty()) {
                int[] cur = pq.poll();
                int d = cur[0], u = cur[1];
                if (d > dist[u]) continue;                       // stale entry
                for (int[] e : adj.get(u)) {
                    int v = e[0], nd = d + e[1];
                    if (nd < dist[v]) { dist[v] = nd; pq.offer(new int[]{nd, v}); }
                }
            }
            int worst = 0;
            for (int i = 1; i <= n; i++) worst = Math.max(worst, dist[i]);
            return worst == Integer.MAX_VALUE ? -1 : worst;
        }
    }
    ```

---

### 2. Swim in Rising Water

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ag:swim-rising-water" disabled> Done</label>
[LeetCode 778 ↗](https://leetcode.com/problems/swim-in-rising-water/) <span class="tag">🔴 Hard</span> <span class="tag">Dijkstra on max-of-path</span>
</div>

**Problem.** `grid[r][c]` is an elevation. At time `t` you can swim through cells with elevation ≤ `t`. Minimum `t` to get from top-left to bottom-right?

??? question "Hint 1"
    The cost of a path is the **highest** cell on it, not the sum. You want the path whose highest cell is lowest.

??? question "Hint 2"
    Dijkstra still works when the path cost is `max(cost so far, next cell)`, because that can only grow along a path.

??? tip "Approach"
    Grid Dijkstra with `nd = max(d, grid[nr][nc])`. Two alternatives worth naming: binary search on `t` + BFS, and Union-Find adding cells in increasing height until start and end connect. Path With Minimum Effort (LeetCode 1631) is the same problem.

??? success "Java solution · O(n² log n) time"
    ```java title="SwimInRisingWater.java"
    class Solution {
        public int swimInWater(int[][] grid) {
            int n = grid.length;
            int[][] dist = new int[n][n];
            for (int[] row : dist) Arrays.fill(row, Integer.MAX_VALUE);
            dist[0][0] = grid[0][0];
            PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0])); // {time, r, c}
            pq.offer(new int[]{grid[0][0], 0, 0});
            int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
            while (!pq.isEmpty()) {
                int[] cur = pq.poll();
                int d = cur[0], r = cur[1], c = cur[2];
                if (r == n - 1 && c == n - 1) return d;
                if (d > dist[r][c]) continue;
                for (int[] dd : dirs) {
                    int nr = r + dd[0], nc = c + dd[1];
                    if (nr < 0 || nc < 0 || nr >= n || nc >= n) continue;
                    int nd = Math.max(d, grid[nr][nc]);
                    if (nd < dist[nr][nc]) { dist[nr][nc] = nd; pq.offer(new int[]{nd, nr, nc}); }
                }
            }
            return -1;
        }
    }
    ```

---

### 3. Cheapest Flights Within K Stops

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ag:cheapest-flights" disabled> Done</label>
[LeetCode 787 ↗](https://leetcode.com/problems/cheapest-flights-within-k-stops/) <span class="tag">🟡 Medium</span> <span class="tag">Bellman-Ford, k+1 rounds</span>
</div>

**Problem.** Cheapest price from `src` to `dst` using at most `k` stops (so at most `k + 1` flights). `-1` if impossible.

??? question "Hint 1"
    Plain Dijkstra fails: the cheapest way to reach a middle city might use too many stops, and it would block a pricier route with fewer stops.

??? question "Hint 2"
    Bellman-Ford relaxes every edge once per round; after round `i`, `dist` holds the best price using at most `i` edges. Run `k + 1` rounds.

??? tip "Approach"
    Relax from a **copy** of the previous round's distances, so a single round can't chain several flights together. O(k·E).

??? success "Java solution · O(k·E) time"
    ```java title="CheapestFlights.java"
    class Solution {
        public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
            int[] dist = new int[n];
            Arrays.fill(dist, Integer.MAX_VALUE);
            dist[src] = 0;
            for (int round = 0; round <= k; round++) {
                int[] next = dist.clone();
                for (int[] f : flights) {
                    int u = f[0], v = f[1], w = f[2];
                    if (dist[u] != Integer.MAX_VALUE && dist[u] + w < next[v]) next[v] = dist[u] + w;
                }
                dist = next;
            }
            return dist[dst] == Integer.MAX_VALUE ? -1 : dist[dst];
        }
    }
    ```

---

### 4. Min Cost to Connect All Points

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ag:min-cost-connect" disabled> Done</label>
[LeetCode 1584 ↗](https://leetcode.com/problems/min-cost-to-connect-all-points/) <span class="tag">🟡 Medium</span> <span class="tag">Prim's MST (dense)</span>
</div>

**Problem.** Connect all points with minimum total Manhattan distance.

??? question "Hint 1"
    "Connect everything at minimum total cost" = minimum spanning tree.

??? question "Hint 2"
    Every pair of points is an edge, so the graph is dense (n² edges). Prim's with a plain array is O(n²) and needs no heap.

??? tip "Approach"
    Keep `minDist[i]` = cheapest edge from the tree to point `i`. Repeatedly add the closest point outside the tree, then update the others. Kruskal (sort edges + Union-Find) is O(n² log n) here; fine to mention but slower.

??? success "Java solution · O(n²) time · O(n) space"
    ```java title="MinCostConnectPoints.java"
    class Solution {
        public int minCostConnectPoints(int[][] pts) {
            int n = pts.length, total = 0;
            int[] minDist = new int[n];
            Arrays.fill(minDist, Integer.MAX_VALUE);
            boolean[] inTree = new boolean[n];
            minDist[0] = 0;
            for (int added = 0; added < n; added++) {
                int u = -1;
                for (int i = 0; i < n; i++)
                    if (!inTree[i] && (u == -1 || minDist[i] < minDist[u])) u = i;
                inTree[u] = true;
                total += minDist[u];
                for (int v = 0; v < n; v++) {
                    if (inTree[v]) continue;
                    int d = Math.abs(pts[u][0] - pts[v][0]) + Math.abs(pts[u][1] - pts[v][1]);
                    if (d < minDist[v]) minDist[v] = d;
                }
            }
            return total;
        }
    }
    ```

---

### 5. Redundant Connection

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ag:redundant-connection" disabled> Done</label>
[LeetCode 684 ↗](https://leetcode.com/problems/redundant-connection/) <span class="tag">🟡 Medium</span> <span class="tag">Union-Find cycle edge</span>
</div>

**Problem.** A tree with one extra edge added. Return the edge that can be removed (the last such edge in the input).

??? question "Hint 1"
    Add edges one by one. The redundant edge is the first one whose two ends are **already connected**.

??? question "Hint 2"
    Union-Find: `find(a) == find(b)` before the union → that's the answer.

??? tip "Approach"
    Union by size + path compression gives near-constant time per edge. This is the cleanest demonstration of why Union-Find exists.

??? success "Java solution · O(n·α(n)) time"
    ```java title="RedundantConnection.java"
    class Solution {
        private int[] parent, size;
        public int[] findRedundantConnection(int[][] edges) {
            int n = edges.length;
            parent = new int[n + 1];
            size = new int[n + 1];
            for (int i = 0; i <= n; i++) { parent[i] = i; size[i] = 1; }
            for (int[] e : edges) if (!union(e[0], e[1])) return e;
            return new int[0];
        }
        private int find(int x) {
            while (parent[x] != x) { parent[x] = parent[parent[x]]; x = parent[x]; }
            return x;
        }
        private boolean union(int a, int b) {
            int ra = find(a), rb = find(b);
            if (ra == rb) return false;
            if (size[ra] < size[rb]) { int t = ra; ra = rb; rb = t; }
            parent[rb] = ra;
            size[ra] += size[rb];
            return true;
        }
    }
    ```

---

### 6. Accounts Merge

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ag:accounts-merge" disabled> Done</label>
[LeetCode 721 ↗](https://leetcode.com/problems/accounts-merge/) <span class="tag">🟡 Medium</span> <span class="tag">Union-Find on emails</span>
</div>

**Problem.** Each account is `[name, email1, email2, ...]`. Accounts sharing any email belong to the same person. Merge them; output each person's emails sorted.

??? question "Hint 1"
    The nodes are **emails**. An account connects all of its emails together.

??? question "Hint 2"
    Union every email in an account with the account's first email. Then group emails by their root.

??? tip "Approach"
    Union-Find over a `Map<String, String>` parent (or map emails to ids). Remember each email's owner name. Finally, group by root, sort each group, and prepend the name. This "entity resolution" problem shows up in practical rounds too.

??? success "Java solution · O(N log N) time (sorting)"
    ```java title="AccountsMerge.java"
    class Solution {
        private final Map<String, String> parent = new HashMap<>();
        public List<List<String>> accountsMerge(List<List<String>> accounts) {
            Map<String, String> owner = new HashMap<>();
            for (List<String> acc : accounts) {
                for (int i = 1; i < acc.size(); i++) {
                    owner.put(acc.get(i), acc.get(0));
                    union(acc.get(1), acc.get(i));
                }
            }
            Map<String, TreeSet<String>> groups = new HashMap<>();
            for (String email : owner.keySet())
                groups.computeIfAbsent(find(email), r -> new TreeSet<>()).add(email);
            List<List<String>> res = new ArrayList<>();
            for (Map.Entry<String, TreeSet<String>> g : groups.entrySet()) {
                List<String> row = new ArrayList<>();
                row.add(owner.get(g.getKey()));
                row.addAll(g.getValue());
                res.add(row);
            }
            return res;
        }
        private String find(String x) {
            parent.putIfAbsent(x, x);
            String p = parent.get(x);
            if (!p.equals(x)) { p = find(p); parent.put(x, p); }
            return p;
        }
        private void union(String a, String b) { parent.put(find(a), find(b)); }
    }
    ```

---

### 7. Alien Dictionary

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ag:alien-dictionary" disabled> Done</label>
[LeetCode 269 ↗](https://leetcode.com/problems/alien-dictionary/) <span class="tag">🔴 Hard</span> <span class="tag">build graph + topological sort</span>
</div>

**Problem.** Words sorted in an unknown alphabet. Return a valid letter order, or `""` if the input is inconsistent. (Premium; free as LintCode 892, which wants the smallest order in normal lexicographic terms.)

**Example.** `["wrt","wrf","er","ett","rftt"]` → `"wertf"`

??? question "Hint 1"
    Compare each **adjacent** pair of words. The first position where they differ gives one rule: `a` comes before `b`.

??? question "Hint 2"
    Rules are edges; a valid alphabet is a topological order. Invalid cases: a cycle, or a word followed by its own strict prefix (`"abc"` before `"ab"`).

??? tip "Approach"
    1. Add every letter that appears as a node (even letters with no rules).
    2. For each adjacent pair, find the first differing char and add an edge; check the prefix case.
    3. Kahn's algorithm. If not every letter is output, there's a cycle → `""`.

??? success "Java solution · O(total characters) time"
    ```java title="AlienDictionary.java"
    class Solution {
        public String alienOrder(String[] words) {
            Map<Character, Set<Character>> adj = new TreeMap<>();
            Map<Character, Integer> indeg = new TreeMap<>();
            for (String w : words)
                for (char c : w.toCharArray()) { adj.putIfAbsent(c, new TreeSet<>()); indeg.putIfAbsent(c, 0); }
            for (int i = 0; i + 1 < words.length; i++) {
                String a = words[i], b = words[i + 1];
                int len = Math.min(a.length(), b.length()), j = 0;
                while (j < len && a.charAt(j) == b.charAt(j)) j++;
                if (j == len) { if (a.length() > b.length()) return ""; continue; }   // prefix case
                if (adj.get(a.charAt(j)).add(b.charAt(j))) indeg.merge(b.charAt(j), 1, Integer::sum);
            }
            PriorityQueue<Character> q = new PriorityQueue<>();   // deterministic: smallest first
            for (var e : indeg.entrySet()) if (e.getValue() == 0) q.offer(e.getKey());
            StringBuilder sb = new StringBuilder();
            while (!q.isEmpty()) {
                char c = q.poll();
                sb.append(c);
                for (char nx : adj.get(c)) if (indeg.merge(nx, -1, Integer::sum) == 0) q.offer(nx);
            }
            return sb.length() == indeg.size() ? sb.toString() : "";
        }
    }
    ```


---

!!! quip "Meanwhile"
    Union-Find with path compression is a family tree where everyone eventually just calls the great-grandparent directly.

## Round 2: more practice

The problems above are the core. These widen your coverage: more variants of the same patterns, and more company favorites. Do them after the core set, or when a company you're targeting asks them often (see the [Company Question Bank](company-bank.md)).

### 8. Path With Minimum Effort

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ag:path-minimum-effort" disabled> Done</label>
[LeetCode 1631 ↗](https://leetcode.com/problems/path-with-minimum-effort/) <span class="tag">🟡 Medium</span> <span class="tag">Dijkstra with max instead of sum</span>
</div>

**Problem.** Move from the top-left to the bottom-right of a height grid. A path's effort is the **largest** absolute height difference between consecutive cells. Minimize the effort.

**Example.** `[[1,2,2],[3,8,2],[5,3,5]]` → `2`

??? question "Hint 1"
    A path's cost is the *max* edge, not the sum. Does Dijkstra still work?

??? question "Hint 2"
    Yes. Relax with `newCost = max(cost[u], |h[u] − h[v]|)`. The cost never decreases along a path, which is all Dijkstra needs.

??? tip "Approach"
    A min-heap of `(effort, r, c)`, returning when you pop the target. Alternatives: binary-search the effort and check with BFS, or union-find edges in increasing weight order until the corners connect. Same family as [Swim in Rising Water](#2-swim-in-rising-water).

??? success "Java solution · O(mn log(mn)) time"
    ```java title="PathMinimumEffort.java"
    class Solution {
        public int minimumEffortPath(int[][] h) {
            int m = h.length, n = h[0].length;
            int[][] best = new int[m][n];
            for (int[] row : best) Arrays.fill(row, Integer.MAX_VALUE);
            best[0][0] = 0;
            PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
            pq.add(new int[]{0, 0, 0});
            int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
            while (!pq.isEmpty()) {
                int[] cur = pq.poll();
                int e = cur[0], r = cur[1], c = cur[2];
                if (r == m - 1 && c == n - 1) return e;
                if (e > best[r][c]) continue;
                for (int[] d : dirs) {
                    int nr = r + d[0], nc = c + d[1];
                    if (nr < 0 || nc < 0 || nr >= m || nc >= n) continue;
                    int ne = Math.max(e, Math.abs(h[nr][nc] - h[r][c]));
                    if (ne < best[nr][nc]) { best[nr][nc] = ne; pq.add(new int[]{ne, nr, nc}); }
                }
            }
            return 0;
        }
    }
    ```

---

### 9. Find the City With the Smallest Number of Neighbors at a Threshold Distance

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ag:city-fewest-neighbors" disabled> Done</label>
[LeetCode 1334 ↗](https://leetcode.com/problems/find-the-city-with-the-smallest-number-of-neighbors-at-a-threshold-distance/) <span class="tag">🟡 Medium</span> <span class="tag">Floyd–Warshall</span>
</div>

**Problem.** A weighted undirected graph of `n ≤ 100` cities. For each city, count the cities reachable within `distanceThreshold`. Return the city with the fewest; ties go to the **largest** index.

**Example.** `n = 4, edges = [[0,1,3],[1,2,1],[1,3,4],[2,3,1]], threshold = 4` → `3`

??? question "Hint 1"
    You need shortest distances between **all** pairs, and `n` is small.

??? question "Hint 2"
    Floyd–Warshall: for each intermediate `k`, relax `d[i][j]` through `k`. O(n³) = 10⁶.

??? tip "Approach"
    Initialize `d[i][i] = 0`, edges both ways, everything else "infinite" (use a big value that won't overflow when added). Three nested loops with `k` **outermost**, which is the detail people get wrong. Then count per city. When the graph is large and sparse, run Dijkstra from every node instead.

??? success "Java solution · O(n³) time"
    ```java title="CityFewestNeighbors.java"
    class Solution {
        public int findTheCity(int n, int[][] edges, int distanceThreshold) {
            int INF = 1_000_000_000;
            int[][] d = new int[n][n];
            for (int i = 0; i < n; i++) { Arrays.fill(d[i], INF); d[i][i] = 0; }
            for (int[] e : edges) { d[e[0]][e[1]] = Math.min(d[e[0]][e[1]], e[2]); d[e[1]][e[0]] = d[e[0]][e[1]]; }
            for (int k = 0; k < n; k++)
                for (int i = 0; i < n; i++)
                    for (int j = 0; j < n; j++)
                        if (d[i][k] + d[k][j] < d[i][j]) d[i][j] = d[i][k] + d[k][j];
            int best = -1, bestCount = Integer.MAX_VALUE;
            for (int i = 0; i < n; i++) {
                int count = 0;
                for (int j = 0; j < n; j++) if (i != j && d[i][j] <= distanceThreshold) count++;
                if (count <= bestCount) { bestCount = count; best = i; }
            }
            return best;
        }
    }
    ```

---

### 10. Bus Routes

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ag:bus-routes" disabled> Done</label>
[LeetCode 815 ↗](https://leetcode.com/problems/bus-routes/) <span class="tag">🔴 Hard</span> <span class="tag">BFS over routes, not stops</span>
</div>

**Problem.** `routes[i]` is the loop of stops bus `i` visits. Return the minimum number of **buses** to get from `source` to `target`, or `-1`.

**Example.** `routes = [[1,2,7],[3,6,7]], source = 1, target = 6` → `2`

??? question "Hint 1"
    The cost is per bus, not per stop. What should a BFS node be?

??? question "Hint 2"
    A **route**. Map `stop → routes`. BFS level = number of buses taken. When you board a route, mark all its stops as reached at once.

??? tip "Approach"
    Start with every route through `source` (level 1). Expand a route by visiting its stops, and from each stop the other routes not yet taken. Mark routes visited, and clear `stopToRoutes[stop]` after using it, so each stop is expanded once. Check `source == target` first (answer 0).

??? success "Java solution · O(sum of route lengths) time"
    ```java title="BusRoutes.java"
    class Solution {
        public int numBusesToDestination(int[][] routes, int source, int target) {
            if (source == target) return 0;
            Map<Integer, List<Integer>> stopToRoutes = new HashMap<>();
            for (int i = 0; i < routes.length; i++)
                for (int s : routes[i]) stopToRoutes.computeIfAbsent(s, k -> new ArrayList<>()).add(i);
            boolean[] taken = new boolean[routes.length];
            Deque<Integer> q = new ArrayDeque<>();
            for (int r : stopToRoutes.getOrDefault(source, List.of())) { taken[r] = true; q.add(r); }
            for (int buses = 1; !q.isEmpty(); buses++) {
                for (int i = q.size(); i > 0; i--) {
                    int r = q.poll();
                    for (int stop : routes[r]) {
                        if (stop == target) return buses;
                        for (int next : stopToRoutes.getOrDefault(stop, List.of()))
                            if (!taken[next]) { taken[next] = true; q.add(next); }
                        stopToRoutes.remove(stop);               // expand each stop once
                    }
                }
            }
            return -1;
        }
    }
    ```

---

### 11. Reconstruct Itinerary

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ag:reconstruct-itinerary" disabled> Done</label>
[LeetCode 332 ↗](https://leetcode.com/problems/reconstruct-itinerary/) <span class="tag">🔴 Hard</span> <span class="tag">Eulerian path (Hierholzer)</span>
</div>

**Problem.** Use **every** ticket `[from, to]` exactly once, starting from `"JFK"`. If several itineraries work, return the lexicographically smallest.

**Example.** `[["MUC","LHR"],["JFK","MUC"],["SFO","SJC"],["LHR","SFO"]]` → `["JFK","MUC","LHR","SFO","SJC"]`

??? question "Hint 1"
    "Use every edge exactly once" is an **Eulerian path**. Greedy "always take the smallest destination" can get stuck in a dead end.

??? question "Hint 2"
    Hierholzer's algorithm: DFS, always taking the smallest remaining destination, and add an airport to the answer only once it has **no edges left** (post-order). Reverse at the end.

??? tip "Approach"
    Each airport's destinations go in a min-heap. The post-order append handles dead ends: a dead-end airport is appended first, so it ends up last in the reversed route, which is exactly where a dead end must be. O(E log E).

??? success "Java solution · O(E log E) time"
    ```java title="ReconstructItinerary.java"
    class Solution {
        public List<String> findItinerary(List<List<String>> tickets) {
            Map<String, PriorityQueue<String>> g = new HashMap<>();
            for (List<String> t : tickets) g.computeIfAbsent(t.get(0), k -> new PriorityQueue<>()).add(t.get(1));
            LinkedList<String> route = new LinkedList<>();
            Deque<String> stack = new ArrayDeque<>(List.of("JFK"));
            while (!stack.isEmpty()) {                      // iterative Hierholzer
                PriorityQueue<String> next = g.get(stack.peek());
                if (next != null && !next.isEmpty()) stack.push(next.poll());
                else route.addFirst(stack.pop());
            }
            return route;
        }
    }
    ```

---

### 12. Critical Connections in a Network

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ag:critical-connections" disabled> Done</label>
[LeetCode 1192 ↗](https://leetcode.com/problems/critical-connections-in-a-network/) <span class="tag">🔴 Hard</span> <span class="tag">bridges (Tarjan low-link)</span>
</div>

**Problem.** Return every edge whose removal disconnects the network (the **bridges**).

**Example.** `n = 4, [[0,1],[1,2],[2,0],[1,3]]` → `[[1,3]]`

??? question "Hint 1"
    An edge on a cycle can't be a bridge. How do you detect "this subtree has a way back up"?

??? question "Hint 2"
    DFS with discovery times `tin[u]` and `low[u]` = the earliest `tin` reachable from `u`'s subtree using one back edge. Tree edge `u→v` is a bridge if `low[v] > tin[u]`.

??? tip "Approach"
    Tarjan's bridge algorithm. Skip the edge back to the parent (by parent node here, since there are no parallel edges). The same `low` values also find articulation points (`low[v] ≥ tin[u]`). It's asked at Amazon in "single point of failure" framing. For very deep graphs an iterative DFS avoids stack overflow; mention it.

??? success "Java solution · O(V + E) time"
    ```java title="CriticalConnections.java"
    class Solution {
        private List<Integer>[] g;
        private int[] tin, low;
        private int timer = 0;
        private final List<List<Integer>> bridges = new ArrayList<>();

        @SuppressWarnings("unchecked")
        public List<List<Integer>> criticalConnections(int n, List<List<Integer>> connections) {
            g = new List[n];
            for (int i = 0; i < n; i++) g[i] = new ArrayList<>();
            for (List<Integer> e : connections) { g[e.get(0)].add(e.get(1)); g[e.get(1)].add(e.get(0)); }
            tin = new int[n]; low = new int[n];
            Arrays.fill(tin, -1);
            for (int i = 0; i < n; i++) if (tin[i] == -1) dfs(i, -1);
            return bridges;
        }
        private void dfs(int u, int parent) {
            tin[u] = low[u] = timer++;
            for (int v : g[u]) {
                if (v == parent) continue;
                if (tin[v] != -1) low[u] = Math.min(low[u], tin[v]);        // back edge
                else {
                    dfs(v, u);
                    low[u] = Math.min(low[u], low[v]);
                    if (low[v] > tin[u]) bridges.add(List.of(u, v));
                }
            }
        }
    }
    ```

!!! quip "Before you go"
    Bellman-Ford handles negative weights, Dijkstra doesn't, and Floyd-Warshall just checks on everybody. Every group project has these three.

---

**Next:** [14 · Dynamic Programming 1D](14-dp-1d.md)
