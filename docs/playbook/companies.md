---
title: Company Guide
parent: Interview Playbook
nav_order: 2
---

# Company Guide
{: .no_toc }

Interview formats change often. This page describes **commonly reported patterns** as a starting point. **Always ask your recruiter** for the current format and any official prep material. Most companies send a prep guide, and they mean it.
{: .fs-6 .fw-300 }

1. TOC
{:toc}

---

## Two families of coding interviews

| | Classic algorithmic (most FAANG) | Practical / implementation (Stripe, OpenAI, Anthropic, many startups) |
|---|---|---|
| Problem | LeetCode-style, one or two per round | A realistic task, often **multi-part** with growing requirements |
| Goal | Optimal algorithm + clean code | **Working, well-structured code** that's easy to extend |
| Environment | Shared doc or editor, sometimes no execution | Often a real IDE, run code and tests |
| Prep | Patterns on this site | Patterns + [Design & Implementation](../patterns/design.md) + timed build exercises |

You need **both**. The algorithmic base makes practical rounds easier, because you instantly know which data structure fits.

---

## Google

- **Format (commonly reported):** several 45-minute coding rounds, usually one Medium-Hard problem with follow-ups. Historically in a shared doc without autocomplete or execution.
- **Emphasis:** problem solving depth, optimal complexity, handling follow-ups ("what if the data doesn't fit in memory?"), clean code.
- **Common topics:** graphs, trees, DP, binary search on the answer, strings, intervals.
- **Prep tip:** practice writing code **without running it** and dry-running carefully. Expect a follow-up that changes the constraints.

## Meta

- **Format (commonly reported):** coding rounds of about 45 minutes, often **two problems per round**, so speed matters. Meta has also reported experimenting with AI-assisted coding rounds, so ask your recruiter.
- **Emphasis:** speed and accuracy on Mediums, communication, bug-free code on the first pass.
- **Common topics:** arrays/strings, hashing, trees, graphs (BFS), intervals, two pointers, sliding window.
- **Prep tip:** drill Mediums to under 20 minutes each. Practice the frequently asked problem lists (LeetCode company tags).

## Amazon

- **Format (commonly reported):** online assessment, then a loop where **every** round includes Leadership Principles (LP) questions.
- **Emphasis:** LPs are graded as seriously as coding. Medium DSA. Sometimes object-oriented design (parking lot, file system).
- **Prep tip:** write 2 STAR stories per Leadership Principle. Practice OOD with clean class design.

## Apple / Microsoft / Netflix

- **Format:** varies by team, and team-specific domain questions are common.
- **Emphasis:** solid Mediums, practical engineering, depth in your domain (Apple: often low-level/systems for some teams; Netflix: senior-heavy, culture memo).
- **Prep tip:** ask the recruiter what the team focuses on.

---

## Stripe

- **Format (commonly reported):** practical rounds rather than LeetCode puzzles. Commonly reported round types include:
  - **Coding:** a realistic, multi-part problem (parsing data, processing transactions, applying business rules) where requirements arrive in stages.
  - **Bug squash / debugging:** fix bugs in an unfamiliar, existing codebase.
  - **Integration:** read API documentation and build something that uses it.
  - System design and behavioral rounds.
- **Emphasis:** working code, readability, testing, handling messy real-world input, speed of *getting it working*.
- **Prep:**
  1. Do the [Design & Implementation](../patterns/design.md) build-from-scratch exercises with a 45-minute timer.
  2. Practice **reading unfamiliar code fast**: clone an open-source Java project, pick an issue, find the relevant code.
  3. Get very comfortable with Java string parsing, `HashMap`/`TreeMap`, sorting with comparators, and writing small test harnesses.
  4. Money: use `long` cents, never `double`.

## OpenAI

- **Format (commonly reported):** practical coding problems that build a working component, often multi-part with increasing complexity (examples people report include in-memory databases, time-based stores, iterators, spreadsheet-like evaluation). Plus system design and discussion of past work.
- **Emphasis:** writing correct, clean code fast; good abstractions; handling follow-ups like persistence, concurrency or serialization; strong engineering judgment.
- **Prep:**
  1. Everything in the **Design** section, especially the multi-part exercises.
  2. Be fluent with iterators/generators, serialization (JSON-like formats), and concurrency basics in Java (`synchronized`, `ConcurrentHashMap`, `ExecutorService`).
  3. Practice extending your own code under time pressure: write v1, then add a new requirement in 15 minutes without rewriting everything.

## Anthropic

- **Format (commonly reported):** often starts with an online assessment that's **progressive**: one problem in several levels, each adding requirements to the same system (e.g. an in-memory store or banking-style system that gains features like TTL, history or scheduled operations). Later rounds include practical coding, system design, and a values/mission-alignment conversation.
- **Emphasis:** clean, extensible code under time pressure; correctness across all levels; thoughtfulness about trade-offs; genuine interest in AI safety and the mission.
- **Prep:**
  1. The KV store with transactions in [Design](../patterns/design.md): build it, then add TTL, then add history/"get at timestamp", then add a "top-k by value" query. Time each step.
  2. **Design your v1 for extension:** store timestamps, keep data in maps of small objects, avoid clever one-liners that are hard to modify.
  3. Read about Anthropic's mission and research, and be ready to discuss why it matters to *you*.

{: .note }
> For progressive OAs, **finishing the early levels perfectly** is worth more than half-finishing a later one. Make sure each level passes before moving on.

---

## What this means for your plan

| Target | Extra focus in Phase 4 |
|---|---|
| Google | Hards, follow-up variations, code without running it |
| Meta | Speed: two Mediums in 40 min, repeatedly |
| Amazon | LP stories + OOD |
| Stripe | Build exercises, debugging unfamiliar code, API-doc integration |
| OpenAI / Anthropic | Multi-part build exercises with timers, extensible design, concurrency basics |

Everyone should do **system design** prep in parallel from around week 16 if you have 2+ years of experience. That's outside the scope of this DSA site, but schedule it.
