# The 30-Week Roadmap

From "my brain won't do sorting" to "ready for a top-tier onsite at today's bar". The plan assumes about **1.5–2 hours a day, 6 days a week**. If you have more time, compress it; if you have less, stretch it. Just don't skip phases.

!!! quip "Commentary"
    30 weeks: roughly one season of a long TV drama, except at the end of this one the main character gets an offer instead of a cliffhanger.

---

## The weekly rhythm

| Day | What |
|---|---|
| Mon–Thu | **New material:** read the pattern page, type the templates, then solve 2–3 problems from that topic in the [DSA Sheet](sheet/index.md) |
| Fri | **Mixed day:** 2 problems from *earlier* patterns, chosen at random |
| Sat | **Redo day:** redo every 🔴 problem from the [Tracker](tracker.md) that's due. Timed. |
| Sun | Rest, or one easy problem plus the weekly 3-line reflection |

!!! focus "Focus rule"
    **Volume target:** about 2–3 problems a day for 30 weeks ≈ 400–500 problems *including re-solves*, plus 15+ contests. Quality over count: 400 problems you can re-solve beat 900 you've only seen once.

---

## Phase 0 — Reboot (Weeks 1–2)

**Goal:** rebuild the habit and focus stamina. Easy wins only.

| Week | Focus | Do |
|---|---|---|
| 1 | Habit + Java | Read [Focus Protocol](focus.md), [How to Read a Problem](framework.md), [Java Toolkit](java/index.md). Type every Java snippet once. **1–2 Easy problems/day** from [Arrays & Hashing](patterns/arrays-hashing.md) 🟢 |
| 2 | Sorting confidence | [Sorting](patterns/sorting.md): 🟢 warm-ups. Implement merge sort + quicksort from memory (*Sort an Array*). Sessions go from 25 → 30 min |

**Exit check:** you can solve an Easy in under 15 minutes and write merge sort without looking.

---

## Phase 1 — Foundations (Weeks 3–8)

**Goal:** the linear-time patterns that appear in about half of all interviews.

| Week | Pattern | Target |
|---|---|---|
| 3 | [Arrays & Hashing](patterns/arrays-hashing.md) 🟡 + [Sorting](patterns/sorting.md) 🟡 | 10 problems |
| 4 | [Two Pointers](patterns/two-pointers.md) | 8–10 |
| 5 | [Sliding Window](patterns/sliding-window.md) | 8–10 |
| 6 | [Prefix Sums](patterns/prefix-sum.md) + [Stack](patterns/stack.md) | 10 |
| 7 | [Binary Search](patterns/binary-search.md) (incl. on the answer) | 10 |
| 8 | [Linked Lists](patterns/linked-list.md) + **review week** | 8 + redo |

**Exit check:** Mediums in these patterns in under 30 minutes, about 70% of the time.

---

## Phase 2 — Core structures (Weeks 9–14)

**Goal:** recursion becomes comfortable. Trees and graphs are where most FAANG rounds live.

| Week | Pattern | Target |
|---|---|---|
| 9 | [Trees](patterns/trees.md): traversals, bottom-up recursion | 10 |
| 10 | [Trees](patterns/trees.md): BST, LCA, construction, serialization | 8 |
| 11 | [Heaps](patterns/heaps.md) + [Intervals](patterns/intervals.md) | 10 |
| 12 | [Backtracking](patterns/backtracking.md) | 8–10 |
| 13 | [Graphs](patterns/graphs.md): BFS/DFS/grids | 10 |
| 14 | [Graphs](patterns/graphs.md): topo sort + **review week** | 6 + redo |

**Exit check:** you can explain *why* BFS gives shortest paths and write topological sort from memory.

---

## Phase 3 — Advanced patterns (Weeks 15–19)

**From here on:** one LeetCode contest per week (virtual or live), with a full upsolve. See [Contest Training](advanced/contests.md).

| Week | Pattern | Target |
|---|---|---|
| 15 | [DP](patterns/dp.md): 1D, knapsack | 10 |
| 16 | [DP](patterns/dp.md): 2D, strings, LIS | 10 |
| 17 | [DP](patterns/dp.md): intervals, state machines + [Greedy](patterns/greedy.md) | 10 |
| 18 | [Advanced Graphs](patterns/graphs-advanced.md) + [Tries](patterns/tries.md) | 10 |
| 19 | [Bits & Math](patterns/bits-math.md) + [Design](patterns/design.md) | 8 + 2 builds |

**Exit check:** for a new DP problem, you can write the state definition in English within 10 minutes.

---

## Phase 4 — Level Up: Hards (Weeks 20–25)

**Goal:** get from "I can solve Mediums I've practiced" to "I can attack Hards I've never seen". This is what the current bar requires (see [The Bar](bar.md)).

| Week | Focus | Target |
|---|---|---|
| 20 | [Hard-Problem Techniques](advanced/techniques.md): techniques 1–10 + the first 4 [Walkthroughs](advanced/walkthroughs.md) | 8 Hards |
| 21 | Techniques 11–20 + the remaining walkthroughs | 8 Hards |
| 22 | [Advanced Data Structures](advanced/data-structures.md): Fenwick, segment tree, sparse table | 6 + write each template 3× |
| 23 | [Advanced DP](advanced/dp-advanced.md): bitmask, digit, tree/rerooting | 8 |
| 24 | [String Algorithms](advanced/strings.md) + [Graph Techniques](advanced/graph-techniques.md) | 8 |
| 25 | **Review week:** redo every 🔴 Hard, 2 contests | redo |

**Exit check:** contest rating 1800+, and about 50% of unseen Hards solved within 45 minutes.

---

## Phase 5 — Interview mode (Weeks 26–30)

**Goal:** perform under pressure. New material stops here.

| Week | Focus |
|---|---|
| 26 | **Random mixed Mediums + Hards**, timed (25 / 40 min), talking out loud the whole time. 2 mock interviews |
| 27 | One [Design](patterns/design.md) build-from-scratch exercise every other day, with a 45-minute timer and multi-part extensions |
| 28 | **Company-specific prep:** see the [Playbook](playbook/companies.md). Company-tagged problems |
| 29 | Mocks: 3+ this week. Redo every 🔴 in the tracker |
| 30 | Taper: light review of templates, [Communication](playbook/communication.md), sleep well |

!!! note "AI-era add-on"
    Targeting AI labs or AI-engineer roles, or expecting an AI-assisted coding round? Run the [4-week AI add-on plan](ai/index.md#a-4-week-add-on-plan) in parallel with Phase 4 or 5.

!!! tip
    Start applying around **week 20–22**. Recruiter screens and online assessments take weeks to schedule, so by the time onsites arrive you'll be in Phase 5.

---

## Progress checkpoints

| Checkpoint | You should be able to |
|---|---|
| End of week 2 | Show up daily; solve Easys; write merge sort |
| End of week 8 | Solve most "array/string" Mediums; know which pattern within 5 minutes |
| End of week 14 | Solve tree/graph Mediums; recursion doesn't scare you |
| End of week 19 | Attempt any Medium with a plan; solve some Hards |
| End of week 25 | Contest rating ~1800+; can write Fenwick/segment tree, bitmask DP, KMP from memory |
| End of week 30 | Pass mocks consistently: 2 Mediums in 40 min, or 1 unseen Hard in 45 min |

---

## If you fall off the plan

It will happen. When it does:

1. Don't try to "catch up" by doubling the load. That leads to burnout and a second fall-off.
2. Go back to **Phase 0 mode** for 3 days: 25-minute sessions, Easy problems from patterns you already know.
3. Then resume at the week you left off.

!!! focus "Focus rule"
    Never miss twice.

!!! quip "Before you go"
    Fell off the plan for a week? You haven't failed; you've run a very realistic simulation of every roadmap in history. Pick it back up on Monday.
