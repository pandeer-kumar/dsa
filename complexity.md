# Complexity Cheatsheet

---

!!! quip "Commentary"
    O(n!) is not a complexity class. It's a cry for help.

## Growth rates in practice (n = 10⁵)

| Complexity | Ops for n = 10⁵ | Verdict |
|---|---|---|
| O(1), O(log n) | ~17 | Instant |
| O(n) | 10⁵ | Instant |
| O(n log n) | ~1.7·10⁶ | Fast ✅ |
| O(n√n) | ~3·10⁷ | OK |
| O(n²) | 10¹⁰ | **TLE** ❌ |

## Java collections: cost of each operation

| Structure | Access | Search | Insert | Delete | Notes |
|---|---|---|---|---|---|
| `int[]` / `ArrayList` | O(1) | O(n) | O(1) amortized at end, O(n) middle | O(n) | `ArrayList.remove(0)` is O(n)! |
| `LinkedList` | O(n) | O(n) | O(1) at ends | O(1) at ends | Prefer `ArrayDeque` |
| `ArrayDeque` | — | O(n) | O(1) both ends | O(1) both ends | Stack **and** queue |
| `HashMap` / `HashSet` | — | O(1) avg | O(1) avg | O(1) avg | No ordering |
| `TreeMap` / `TreeSet` | — | O(log n) | O(log n) | O(log n) | Sorted; floor/ceiling |
| `PriorityQueue` | peek O(1) | O(n) | O(log n) | poll O(log n), `remove(obj)` O(n) | Min-heap by default |
| `String` | `charAt` O(1) | `indexOf` O(n·m) | concat O(n) | — | Immutable! Use `StringBuilder` |

## Algorithms

| Algorithm | Time | Space |
|---|---|---|
| Binary search | O(log n) | O(1) |
| `Arrays.sort(int[])` (dual-pivot quicksort) | O(n log n) avg | O(log n) |
| `Arrays.sort(Object[])` / `Collections.sort` (TimSort) | O(n log n) | O(n) |
| Merge sort | O(n log n) | O(n) |
| Quickselect | O(n) avg, O(n²) worst | O(1) |
| Heap build (`new PriorityQueue<>(collection)`) | O(n) | O(n) |
| BFS / DFS on graph | O(V + E) | O(V) |
| Dijkstra (binary heap) | O((V + E) log V) | O(V + E) |
| Topological sort | O(V + E) | O(V) |
| Union-Find (path compression + rank) | ~O(α(n)) per op ≈ O(1) | O(n) |
| Trie insert/search | O(L) word length | O(total chars) |
| Subsets / backtracking | O(n · 2ⁿ) | O(n) |
| Permutations | O(n · n!) | O(n) |

## Recursion complexity: quick rules

- **Time ≈ (number of nodes in the recursion tree) × (work per node).**
- A branching factor of `b` with depth `d` gives O(bᵈ) nodes.
- With memoization: time = (number of distinct states) × (work per state).
- Recursion space = maximum depth of the call stack (a skewed tree is O(n)!).

### Master theorem (the common cases)

| Recurrence | Result | Example |
|---|---|---|
| T(n) = T(n/2) + O(1) | O(log n) | Binary search |
| T(n) = 2T(n/2) + O(1) | O(n) | Tree traversal |
| T(n) = 2T(n/2) + O(n) | O(n log n) | Merge sort |
| T(n) = T(n-1) + O(1) | O(n) | Linear recursion |
| T(n) = T(n-1) + O(n) | O(n²) | Selection sort |
| T(n) = 2T(n-1) + O(1) | O(2ⁿ) | Naive Fibonacci |

## Space: common surprises

- `String s = s + c` inside a loop → O(n²) time. Use `StringBuilder`.
- `substring()` creates a new string: O(k) time and space.
- A recursive DFS on a 10⁵-node linked-list-shaped tree → **StackOverflowError**. Use an iterative version or note it to the interviewer.
- `int` max ≈ 2.1·10⁹. Sums of 10⁵ values up to 10⁹ need `long`.

!!! quip "Before you go"
    Every interviewer has met someone who called their solution O(1) because "n is at most 10⁵, which is a constant". Don't become a legend for the wrong reasons.
