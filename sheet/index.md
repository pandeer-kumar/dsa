# The DSA Sheet

**328 problems across 20 topics plus a Databricks & Replit chapter, every one with a plain-English problem summary, an example, two progressive hints, the key insight, a tested Java solution, and its complexity.** Each topic has a **core set** (the must-dos, 170 in total) followed by a **Round 2** set (128 more) for depth: more variants, more hards, and the problems companies keep asking in 2025–2026 reports.

!!! quip "Commentary"
    328 problems. Don't panic: nobody eats an elephant in one bite, and nobody solves the elephant problem without Hint 1 either.

Targeting a company? The [Company Question Bank](company-bank.md) lists every company-reported problem once, tagged with the companies that ask it, and filters by company.

Every Java solution on these pages is compiled and run against test cases by `scripts/verify_java.py`, so the code you study is known to work.

<div class="sheet-meta" markdown>
**Your progress:** <span data-sheet-progress="*" data-total="328"></span>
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

| # | Topic | Problems (core + round 2) | Mix | Progress |
|---|---|---|---|---|
| 1 | [Arrays & Hashing](01-arrays-hashing.md) | 20 (11 + 9) | 🟢7 🟡12 🔴1 | <span data-sheet-progress="ah" data-total="20"></span> |
| 2 | [Two Pointers](02-two-pointers.md) | 16 (9 + 7) | 🟢7 🟡8 🔴1 | <span data-sheet-progress="tp" data-total="16"></span> |
| 3 | [Sliding Window](03-sliding-window.md) | 13 (8 + 5) | 🟢1 🟡8 🔴4 | <span data-sheet-progress="sw" data-total="13"></span> |
| 4 | [Prefix Sums](04-prefix-sums.md) | 12 (7 + 5) | 🟢2 🟡10 | <span data-sheet-progress="ps" data-total="12"></span> |
| 5 | [Stack & Monotonic Stack](05-stack.md) | 18 (10 + 8) | 🟢2 🟡14 🔴2 | <span data-sheet-progress="st" data-total="18"></span> |
| 6 | [Binary Search](06-binary-search.md) | 15 (9 + 6) | 🟢2 🟡11 🔴2 | <span data-sheet-progress="bs" data-total="15"></span> |
| 7 | [Linked Lists](07-linked-list.md) | 15 (9 + 6) | 🟢6 🟡7 🔴2 | <span data-sheet-progress="ll" data-total="15"></span> |
| 8 | [Trees](08-trees.md) | 27 (17 + 10) | 🟢9 🟡16 🔴2 | <span data-sheet-progress="tr" data-total="27"></span> |
| 9 | [Heaps & Top-K](09-heaps.md) | 11 (6 + 5) | 🟢2 🟡7 🔴2 | <span data-sheet-progress="hp" data-total="11"></span> |
| 10 | [Intervals](10-intervals.md) | 10 (6 + 4) | 🟢1 🟡7 🔴2 | <span data-sheet-progress="iv" data-total="10"></span> |
| 11 | [Backtracking](11-backtracking.md) | 15 (10 + 5) | 🟡12 🔴3 | <span data-sheet-progress="bt" data-total="15"></span> |
| 12 | [Graphs: BFS / DFS / Topo](12-graphs.md) | 19 (12 + 7) | 🟢1 🟡16 🔴2 | <span data-sheet-progress="gr" data-total="19"></span> |
| 13 | [Advanced Graphs](13-advanced-graphs.md) | 12 (7 + 5) | 🟡7 🔴5 | <span data-sheet-progress="ag" data-total="12"></span> |
| 14 | [DP 1D](14-dp-1d.md) | 18 (12 + 6) | 🟢2 🟡15 🔴1 | <span data-sheet-progress="d1" data-total="18"></span> |
| 15 | [DP 2D](15-dp-2d.md) | 17 (10 + 7) | 🟡11 🔴6 | <span data-sheet-progress="d2" data-total="17"></span> |
| 16 | [Greedy](16-greedy.md) | 13 (7 + 6) | 🟢1 🟡11 🔴1 | <span data-sheet-progress="gd" data-total="13"></span> |
| 17 | [Tries](17-tries.md) | 7 (3 + 4) | 🟡5 🔴2 | <span data-sheet-progress="tt" data-total="7"></span> |
| 18 | [Bits, Math & Matrices](18-bits-math.md) | 17 (10 + 7) | 🟢7 🟡10 | <span data-sheet-progress="bm" data-total="17"></span> |
| 19 | [Design & Practical Builds](19-design.md) | 14 (7 + 7) | 🟢1 🟡10 🔴3 | <span data-sheet-progress="ds" data-total="14"></span> |
| 20 | [Strings & Parsing](20-strings.md) | 9 (new topic) | 🟢2 🟡6 🔴1 | <span data-sheet-progress="sg" data-total="9"></span> |
| 21 | [Databricks & Replit](21-databricks-replit.md) | 30 (19 tagged + 5 Databricks rounds + 6 Replit) | 🟢2 🟡18 🔴10 | <span data-sheet-progress="dr" data-total="30"></span> |
| | **[Company Question Bank](company-bank.md)** | 176 problems, each listed once | Tagged by company (Google, Meta, Amazon, Microsoft, Apple, Bloomberg, Uber/Airbnb, AI labs, Databricks, Replit), with a company filter | ✅ per problem |

---

## Pace

| Plan | What | Per day | Finishes in |
|---|---|---|---|
| Comeback | Core sets only (170) | 2 problems | ~14 weeks with redo days |
| Standard | Core, then Round 2 for your weakest 6 topics | 3 problems | ~12 weeks |
| Exhaustive | All 328 | 4 problems | ~12 weeks with redo days |
| Company sprint | [Company bank](company-bank.md): the most-asked tier, then filter to your target company | 4–5 problems | 2–3 weeks |

Once you've ticked about 80% of the sheet, move on to:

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
| You know your target company | [Company Question Bank](company-bank.md): its most-reported problems, linked to full solutions |
| AI labs ask **practical, multi-part builds** (iterators, spreadsheets, bank systems, crawlers) | [Reported Practical Problems](../ai/reported-builds.md) |
| **Forward Deployed Engineer** loops (decomposition, customer cases, take-homes) | [FDE Interviews](../ai/fde.md) |

!!! quip "Before you go"
    The Done checkbox is very satisfying. Please don't tick it for problems you have merely *looked at with intent*.
