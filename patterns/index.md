# Patterns

Every page follows the same structure, so your brain knows what to expect:

1. **Signals.** How to recognize the pattern from the problem statement.
2. **Mental model.** The one idea to remember.
3. **Java template(s).** Type these from memory until you can do it in under 2 minutes.
4. **Worked example.** The template applied, with reasoning.
5. **Traps.** Where people lose points.
6. **Problem ladder.** 🟢 Warm-up → 🟡 Core → 🔴 Stretch. Do them in order.

!!! quip "Commentary"
    Patterns are like dance moves: learn twenty and you can survive almost any wedding. Or interview. Same energy.

!!! tip "Where to practice"
    These pages teach the pattern. The [DSA Sheet](../sheet/index.md) is where you practice it: the same topics, with hints and a tested Java solution for every problem.

!!! warning "Trap"
    These pages get you to **solid Medium level**. Today's bar at top companies is higher. Once you've done the core ladders, continue to [Level Up (Hard)](../advanced/index.md) and check yourself against [The Bar](../bar.md).

---

## Recommended order

The order matters: each pattern builds on the ones before it.

| # | Pattern | Builds on | Interview frequency |
|---|---|---|---|
| 1 | [Arrays & Hashing](arrays-hashing.md) | — | ⭐⭐⭐⭐⭐ |
| 2 | [Sorting](sorting.md) | 1 | ⭐⭐⭐⭐ |
| 3 | [Two Pointers](two-pointers.md) | 1, 2 | ⭐⭐⭐⭐⭐ |
| 4 | [Sliding Window](sliding-window.md) | 1, 3 | ⭐⭐⭐⭐⭐ |
| 5 | [Prefix Sums](prefix-sum.md) | 1 | ⭐⭐⭐⭐ |
| 6 | [Stack & Monotonic Stack](stack.md) | — | ⭐⭐⭐⭐ |
| 7 | [Binary Search](binary-search.md) | 2 | ⭐⭐⭐⭐⭐ |
| 8 | [Linked Lists](linked-list.md) | 3 | ⭐⭐⭐ |
| 9 | [Trees](trees.md) | recursion | ⭐⭐⭐⭐⭐ |
| 10 | [Heaps & Top-K](heaps.md) | 2 | ⭐⭐⭐⭐ |
| 11 | [Intervals](intervals.md) | 2, 10 | ⭐⭐⭐⭐ |
| 12 | [Backtracking](backtracking.md) | 9 | ⭐⭐⭐⭐ |
| 13 | [Graphs: BFS, DFS, Topo Sort](graphs.md) | 9 | ⭐⭐⭐⭐⭐ |
| 14 | [Advanced Graphs: Union-Find, Dijkstra, MST](graphs-advanced.md) | 10, 13 | ⭐⭐⭐⭐ |
| 15 | [Dynamic Programming](dp.md) | 12 | ⭐⭐⭐⭐⭐ |
| 16 | [Greedy](greedy.md) | 2 | ⭐⭐⭐ |
| 17 | [Tries](tries.md) | 9 | ⭐⭐⭐ |
| 18 | [Bit Manipulation & Math](bits-math.md) | — | ⭐⭐ |
| 19 | [Design & Implementation](design.md) | all | ⭐⭐⭐⭐⭐ for Stripe / OpenAI / Anthropic |

---

## The master recognition table

When you're stuck, scan this table top to bottom.

| If the problem says... | Try |
|---|---|
| sorted array, find target / boundary | [Binary Search](binary-search.md) |
| minimize the max / maximize the min / "smallest X such that" | [Binary Search on Answer](binary-search.md#binary-search-on-the-answer) |
| pair/triplet with sum, palindrome, reverse in place | [Two Pointers](two-pointers.md) |
| longest/shortest substring/subarray with condition | [Sliding Window](sliding-window.md) |
| subarray sum equals K (negatives allowed), range sum queries | [Prefix Sums](prefix-sum.md) |
| next greater/smaller, histogram, temperatures | [Monotonic Stack](stack.md) |
| matching brackets, evaluate expression, nested decode | [Stack](stack.md) |
| top K, K-th largest, merge K sorted, running median | [Heaps](heaps.md) |
| overlapping meetings/intervals | [Intervals](intervals.md) |
| all subsets/permutations/combinations, N-Queens, word search | [Backtracking](backtracking.md) |
| islands, flood fill, shortest steps in grid | [Graphs: BFS/DFS](graphs.md) |
| course schedule, build order, dependencies | [Topological Sort](graphs.md#topological-sort) |
| connected components, redundant edge, accounts merge | [Union-Find](graphs-advanced.md#union-find) |
| weighted shortest path, network delay | [Dijkstra](graphs-advanced.md#dijkstra) |
| number of ways, min cost, can you reach, longest subsequence | [DP](dp.md) |
| prefix matching, autocomplete, word dictionary | [Tries](tries.md) |
| find the unique element, subsets via mask, power of 2 | [Bits](bits-math.md) |
| "design a ..." / "implement a class with methods ..." | [Design](design.md) |

!!! quip "Before you go"
    The day you read a problem and think "oh, that's just a monotonic stack", frame that moment. It doesn't come often, and it feels amazing.
