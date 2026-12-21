# The DSA Sheet

**170 problems, every one with a plain-English problem summary, two progressive hints, the key insight, a tested Java solution, and its complexity.** It covers the core interview list plus the problems that keep showing up in 2025–2026 interview reports (multi-source BFS, Meta's favorites, design and progressive "build a system" problems).

Every Java solution on these pages is compiled and run against test cases by `scripts/verify_java.py`, so the code you study is known to work.

<div class="sheet-meta" markdown>
**Your progress:** <span data-sheet-progress="*" data-total="170"></span>
<button class="md-button" onclick="sheetReset()" style="font-size:.65rem;padding:.2rem .6rem">Reset</button>
</div>

Tick **Done** on any problem to track it. Progress is saved in this browser only (nothing leaves your device).

---

## How to learn from this sheet

The sheet is built so you **work** each problem instead of just reading the answer:

| Step | What to do | Time |
|---|---|---|
| 1. Read | The problem summary and example. Restate it in your own words. | 2 min |
| 2. Attempt | Hints **closed**. Write the brute force first, then improve it. | 15 min (Easy) / 25 min (Medium) / 40 min (Hard) |
| 3. Hint 1 | Open it only when you're stuck. It points at the right *question* to ask. | +5 min |
| 4. Hint 2 | Names the technique. Try once more. | +5–10 min |
| 5. Approach + solution | Read *why* it works, not just the code. Then close it and **type it from memory**. | 10 min |
| 6. Log it | Tick Done. Note one line of insight in your [Tracker](../tracker.md). Redo it in 3 days if you needed Hint 2 or the solution. | 2 min |

!!! focus "The rule that makes this work"
    Needing a hint isn't failure. Reading the solution **without** trying first is. A problem you struggled with for 20 minutes and then understood teaches you far more than three you skimmed.

---

## The sheet

Do the topics in this order: each one builds on the ones above it. Inside a topic, problems go from easier to harder.

| # | Topic | Problems | Mix | Progress |
|---|---|---|---|---|
| 1 | [Arrays & Hashing](01-arrays-hashing.md) | 11 | 🟢4 🟡6 🔴1 | <span data-sheet-progress="ah" data-total="11"></span> |
| 2 | [Two Pointers](02-two-pointers.md) | 9 | 🟢3 🟡5 🔴1 | <span data-sheet-progress="tp" data-total="9"></span> |
| 3 | [Sliding Window](03-sliding-window.md) | 8 | 🟢1 🟡4 🔴3 | <span data-sheet-progress="sw" data-total="8"></span> |
| 4 | [Prefix Sums](04-prefix-sums.md) | 7 | 🟢1 🟡6 | <span data-sheet-progress="ps" data-total="7"></span> |
| 5 | [Stack & Monotonic Stack](05-stack.md) | 10 | 🟢1 🟡8 🔴1 | <span data-sheet-progress="st" data-total="10"></span> |
| 6 | [Binary Search](06-binary-search.md) | 9 | 🟢1 🟡6 🔴2 | <span data-sheet-progress="bs" data-total="9"></span> |
| 7 | [Linked Lists](07-linked-list.md) | 9 | 🟢3 🟡4 🔴2 | <span data-sheet-progress="ll" data-total="9"></span> |
| 8 | [Trees](08-trees.md) | 17 | 🟢6 🟡9 🔴2 | <span data-sheet-progress="tr" data-total="17"></span> |
| 9 | [Heaps & Top-K](09-heaps.md) | 6 | 🟢2 🟡3 🔴1 | <span data-sheet-progress="hp" data-total="6"></span> |
| 10 | [Intervals](10-intervals.md) | 6 | 🟢1 🟡4 🔴1 | <span data-sheet-progress="iv" data-total="6"></span> |
| 11 | [Backtracking](11-backtracking.md) | 10 | 🟡9 🔴1 | <span data-sheet-progress="bt" data-total="10"></span> |
| 12 | [Graphs: BFS / DFS / Topo](12-graphs.md) | 12 | 🟡11 🔴1 | <span data-sheet-progress="gr" data-total="12"></span> |
| 13 | [Advanced Graphs](13-advanced-graphs.md) | 7 | 🟡5 🔴2 | <span data-sheet-progress="ag" data-total="7"></span> |
| 14 | [DP 1D](14-dp-1d.md) | 12 | 🟢2 🟡10 | <span data-sheet-progress="d1" data-total="12"></span> |
| 15 | [DP 2D](15-dp-2d.md) | 10 | 🟡7 🔴3 | <span data-sheet-progress="d2" data-total="10"></span> |
| 16 | [Greedy](16-greedy.md) | 7 | 🟡7 | <span data-sheet-progress="gd" data-total="7"></span> |
| 17 | [Tries](17-tries.md) | 3 | 🟡2 🔴1 | <span data-sheet-progress="tt" data-total="3"></span> |
| 18 | [Bits, Math & Matrices](18-bits-math.md) | 10 | 🟢5 🟡5 | <span data-sheet-progress="bm" data-total="10"></span> |
| 19 | [Design & Practical Builds](19-design.md) | 7 | 🟡5 🔴2 | <span data-sheet-progress="ds" data-total="7"></span> |

---

## Pace

| Plan | Per day | Finishes in |
|---|---|---|
| Comeback | 2 problems | ~12 weeks (with redo days) |
| Standard | 3 problems | ~8 weeks |
| Sprint | 5 problems | ~5 weeks, only if you already know the basics |

This sheet is the **core**. Once you've ticked about 80% of it, move on to:

- the 🔴 Stretch problems in each [pattern page's](../patterns/index.md) ladder,
- [Level Up (Hard)](../advanced/index.md) for Fenwick trees, string algorithms, bitmask DP and contest training,
- [AI-Era Interviews](../ai/index.md) if you're targeting AI-assisted coding rounds or AI/agent engineering roles.

---

## What's new in interviews (late 2026), and how this sheet covers it

| Trend | Where to practice |
|---|---|
| Problems are **variants** with follow-ups, not the textbook version | Every problem has a "Follow-up they ask" note where a common one exists |
| **Multi-source BFS**, course-schedule variants and grid problems show up constantly | [Graphs](12-graphs.md) #4, #7, #8 |
| Candidates report Meta reusing a familiar set (Valid Palindrome II, Min Remove Parentheses, Basic Calculator II, Vertical Order, Random Pick with Weight, Pow(x, n)) | Tagged **Meta favorite** throughout |
| **Progressive multi-level builds** (in-memory DB, KV store with TTL and backups) at AI labs and fintech | [Design](19-design.md) #7, then [AI coding exercises](../ai/agentic-coding.md) |
| **AI-assisted coding rounds** (Meta; Google pilot): you must still verify, debug and explain the code | [AI-Assisted Coding Rounds](../ai/ai-assisted-coding.md) |
