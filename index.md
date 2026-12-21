# DSA Comeback

A guide for getting your brain back to solving problems and then pushing it to the level FAANG, OpenAI, Anthropic and Stripe expect. Every code sample is in Java.

[Do today's session](#your-first-session-today){ .md-button .md-button--primary }
[Open the DSA Sheet](sheet/index.md){ .md-button }
[See the roadmap](roadmap.md){ .md-button }

---

## Be honest about where you are

If you sit down with a sorting problem and your mind goes blank, you don't lack intelligence. You have a **tolerance problem**: your brain is used to rewards every few seconds, and a DSA problem gives you nothing for 20 minutes. That can be trained, the same way you train a muscle.

This guide is built around three rules:

1. **Small, finishable units.** Each page and each problem should be something you can finish in one sitting.
2. **A process, not inspiration.** You'll never sit there waiting for an idea. There is always a next step to take (see [How to Read a Problem](framework.md)).
3. **Patterns beat problem count.** Roughly 20 patterns cover about 90% of interview questions. Learn the patterns and the problems start to look familiar.

!!! focus "Focus rule"
    You don't need motivation. You need to start the timer.

---

## How this site is organized

| Section | What it's for | When to use it |
|---|---|---|
| [The Bar](bar.md) | What "ready" means at today's level: speed targets, contest rating, the knowledge checklist. | Read once now; re-test yourself monthly. |
| [Focus Protocol](focus.md) | Rebuilding your attention span. The session structure. | **Read first.** Re-read whenever you're slipping. |
| [How to Read a Problem](framework.md) | The step-by-step method from problem statement to solution. Constraints → complexity. Keywords → pattern. | Before every problem until it's automatic. |
| [Complexity Cheatsheet](complexity.md) | Big-O of everything, and what fits inside the time limit. | Reference. |
| [Java Toolkit](java/index.md) | Every built-in you need: Collections, comparators, `TreeMap`, `PriorityQueue`, and the gotchas. | Week 1, then as reference. |
| [DSA Sheet](sheet/index.md) | **298 problems you can learn from:** a problem summary, two hints, the key insight and a tested Java solution for each, with progress tracking. A [Company Question Bank](sheet/company-bank.md) maps what Google, Meta, Amazon, Microsoft, AI labs and others ask to those solutions. | Daily: this is where you practice. |
| [Patterns](patterns/index.md) | The theory: each pattern with its recognition signals, template, worked examples and an extra problem ladder. | Read the pattern before its sheet topic. |
| [Level Up (Hard)](advanced/index.md) | Hard-problem techniques, worked walkthroughs of hard problems, Fenwick/segment trees, string algorithms, advanced DP & graphs, contest + OA training. | From week ~15. This is what separates strong candidates. |
| [Roadmap](roadmap.md) | A 30-week plan from "can't do sorting" to "ready for onsite at today's bar". | Weekly check-in. |
| [AI-Era Interviews](ai/index.md) | AI-assisted coding rounds, agentic engineering Q&A, agent coding exercises and agentic system design. | From week ~15, or now if you target AI roles. |
| [Interview Playbook](playbook/index.md) | How to communicate, plus what each company actually tests (Stripe and the AI labs are *different*). | From week 8 on. |
| [Tracker](tracker.md) | Spaced repetition log template. | After every problem. |

---

## Your first session today

Don't read the whole site. Do this, **today**, in 45 minutes:

1. **5 min.** Read the [Focus Protocol](focus.md) and put your phone in another room.
2. **10 min.** Read [Sorting → the mental model](patterns/sorting.md#the-mental-model) (just that section).
3. **25 min.** Solve [Contains Duplicate](sheet/01-arrays-hashing.md#1-contains-duplicate) **two ways**: by sorting and by `HashSet`. Write both in Java. Say the time complexity of each out loud. Tick **Done** on the sheet.
4. **5 min.** Log it in the [Tracker](tracker.md).

That's it. You're back. Tomorrow, follow [Week 1 of the roadmap](roadmap.md#phase-0-reboot-weeks-12).

!!! tip
    Coming back after a break? Skip theory and start with the "Warm-up" problems on any pattern page. Easy wins rebuild momentum.
