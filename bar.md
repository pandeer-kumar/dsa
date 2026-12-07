---
title: The Bar (Read This)
nav_order: 1.5
---

# The Bar: what "ready" means today
{: .no_toc }

The bar has risen a lot. Most candidates have ground through the popular problem lists, so companies now separate people with harder problems, follow-ups, and speed. This page gives you **measurable targets**, so you know whether you're ready instead of guessing.
{: .fs-6 .fw-300 }

1. TOC
{:toc}

---

## What changed

| Then | Now |
|---|---|
| Solving a well-known Medium got you through | The well-known Medium is the **warm-up**. Then comes a follow-up that changes the constraints. |
| One problem per round | Often 2 problems, or 1 problem with 2–3 escalating parts |
| Memorizing the top 150 problems worked | Interviewers rotate problems and use **unseen variants**. You need to *derive* solutions, not recall them. |
| A clean O(n²) was acceptable | The optimal complexity is expected, and you need to *justify* it (why can't it be done faster?) |
| Pure LeetCode style | AI labs and fintech companies use **practical multi-part builds**. Online assessments often look like contest problems. |
| Coding interviews were independent of AI | Some companies now allow or test AI tools. The bar for *your own* reasoning and code review has gone **up**, not down. |

**What this means:** pattern recognition is the starting point. On top of it you need:
1. **Derivation skill.** Reach a solution you've never seen, using a toolkit of techniques ([Hard Techniques](advanced/techniques.md)).
2. **Depth.** Advanced structures and algorithms that show up in Hards and online assessments ([Level Up](advanced/index.md)).
3. **Speed under pressure.** Contest practice ([Contest Training](advanced/contests.md)).
4. **Engineering quality.** Extensible code for practical rounds ([Design](patterns/design.md)).

---

## Readiness benchmarks

Test yourself honestly against these. They describe a strong candidate for top-tier companies.

### Speed (timed, unseen problems, no hints)

| Level | Target | Strong |
|---|---|---|
| Easy | < 10 min | < 5 min |
| Medium | < 25 min, ~80% solve rate | < 15 min, ~90% |
| Hard | < 45 min, ~50% solve rate | < 35 min, ~70% |

### Contest rating (the most honest external signal)

| LeetCode contest rating | What it roughly means |
|---|---|
| < 1600 | Not ready for top-tier yet: keep building fundamentals |
| 1700–1900 | Solid for most FAANG loops |
| 1900–2100 | Strong. Comfortable with unseen Mediums and many Hards |
| 2100+ | Very strong: you'll rarely see a problem you can't attack |

{: .note }
> Rating isn't required by any company, but it's an unbiased measure of exactly the skill being tested: solving **unseen** problems **under time pressure**. Aim for 1900+ before onsites.

### Knowledge checklist: can you write each of these from memory in under 10 minutes?

**Core (must-have):**
- [ ] Binary search (first-true template) + binary search on the answer
- [ ] BFS (grid + level order), DFS (recursive + iterative), topological sort (Kahn)
- [ ] Union-Find with path compression + union by size
- [ ] Dijkstra with lazy deletion
- [ ] Monotonic stack and monotonic deque
- [ ] Sliding window (longest / shortest / exactly-K)
- [ ] Merge sort with inversion counting, quickselect
- [ ] Trie with insert/search/prefix
- [ ] Backtracking: subsets, permutations, combinations with duplicates
- [ ] DP: knapsack (0/1 + unbounded), LIS in O(n log n), LCS / edit distance, interval DP

**Advanced (separates strong candidates):**
- [ ] Fenwick tree (BIT), segment tree (with lazy propagation)
- [ ] KMP or Z-function, rolling hash
- [ ] Bitmask DP, digit DP, tree DP / rerooting
- [ ] Binary lifting (k-th ancestor, LCA)
- [ ] Tarjan (bridges / SCC) or Kosaraju
- [ ] Coordinate compression, sweep line with events
- [ ] Sparse table (RMQ), difference arrays in 2D
- [ ] Meet in the middle

### Communication & follow-ups

- [ ] You can explain **why** your solution is correct (invariant, exchange argument, or monotonicity)
- [ ] You can prove a lower bound or explain why a faster approach is unlikely
- [ ] When the interviewer changes a constraint ("now the data is a stream", "now values can be negative", "now there are 10⁹ elements"), you adapt in under 5 minutes

---

## The volume reality

Strong candidates for top-tier roles typically have:
- **400–600 problems** solved, with **about a third re-solved** at least once
- **30+ virtual or live contests**
- **10+ mock interviews**

That's a lot. It's also why the [Roadmap](roadmap.md) runs for 24+ weeks and why the [Focus Protocol](focus.md) matters: consistency beats intensity.

{: .focus }
> Don't let this page scare you into paralysis. It's the destination, not today's task. Today's task is one problem.
