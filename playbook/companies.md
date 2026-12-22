# Company Guide

Interview formats change often. This page describes **commonly reported patterns** (updated late 2026) as a starting point. **Always ask your recruiter** for the current format and any official prep material. Most companies send a prep guide, and they mean it.

!!! quip "Commentary"
    Stripe wants you to debug real code, Google wants graphs, Meta wants speed, and Amazon wants a story about a time you disagreed and committed.

!!! tip "Company-specific practice"
    - **Which problems each company asks:** [Company Question Bank](../sheet/company-bank.md) (Google, Meta, Amazon, Microsoft, Apple, Bloomberg, Uber/Airbnb, AI labs), each linked to a full solution.
    - **AI, agent and FDE roles:** [Company-by-Company](../ai/company-questions.md), [FDE Interviews](../ai/fde.md) and [Reported Practical Problems](../ai/reported-builds.md).

---

## Two families of coding interviews

| | Classic algorithmic (most FAANG) | Practical / implementation (Stripe, OpenAI, Anthropic, many startups) |
|---|---|---|
| Problem | LeetCode-style, one or two per round | A realistic task, often **multi-part** with growing requirements |
| Goal | Optimal algorithm + clean code | **Working, well-structured code** that's easy to extend |
| Environment | Shared doc or editor, sometimes no execution | Often a real IDE, run code and tests |
| Prep | Patterns on this site | Patterns + [Design & Implementation](../patterns/design.md) + [reported practical builds](../ai/reported-builds.md) + timed build exercises |

You need **both**. The algorithmic base makes practical rounds easier, because you instantly know which data structure fits.

!!! note "New in 2025–2026: AI-assisted rounds"
    A third family is now common: coding **with an AI assistant**, graded on problem solving, verification of the AI's output, code quality and communication. See [AI-Assisted Coding Rounds](../ai/ai-assisted-coding.md). AI-engineer roles add [agentic engineering](../ai/agentic-engineering.md) and [agentic system design](../ai/agentic-system-design.md) rounds.

---

## Google

- **Format (commonly reported):** several 45-minute coding rounds, usually one Medium-Hard problem with follow-ups. Historically in a shared doc without autocomplete or execution.
- **Emphasis:** problem solving depth, optimal complexity, handling follow-ups ("what if the data doesn't fit in memory?"), clean code.
- **Common topics:** graphs, trees, DP, binary search on the answer, strings, intervals.
- **Prep tip:** practice writing code **without running it** and dry-running carefully. Expect a follow-up that changes the constraints.
- **2026:** Google has reportedly piloted an AI-assisted round focused on **reading, debugging and optimizing existing code**, and leadership has talked about adding in-person rounds to check fundamentals. DSA rounds remain in the loop. Practice the [code-review drills](../ai/ai-assisted-coding.md#practice-drills).

## Meta

- **Format (commonly reported):** coding rounds of about 45 minutes, often **two problems per round**, so speed matters. Since late 2025, one onsite coding round is reportedly an **AI-enabled round** (an assistant in the editor, code execution allowed, graded on problem solving, verification, code quality and communication), with a classic no-AI round still in the loop.
- **Emphasis:** speed and accuracy on Mediums, communication, bug-free code on the first pass.
- **Common topics:** arrays/strings, hashing, trees, graphs (BFS), intervals, two pointers, sliding window.
- **Prep tip:** drill Mediums to under 20 minutes each. Practice the frequently asked problem lists (LeetCode company tags); the [DSA Sheet](../sheet/index.md) tags problems candidates commonly report from Meta. For the AI-enabled round, follow the [workflow](../ai/ai-assisted-coding.md#a-step-by-step-workflow).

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
- **Emphasis:** writing correct, clean code fast; good abstractions; handling follow-ups like persistence, concurrency or serialization; strong engineering judgment. Candidates also report debugging a multi-file codebase and, in some loops, a piloted agentic coding round.
- **Prep:**
  1. Everything in the **Design** section, especially the multi-part exercises.
  2. Be fluent with iterators/generators, serialization (JSON-like formats), and concurrency basics in Java (`synchronized`, `ConcurrentHashMap`, `ExecutorService`).
  3. Practice extending your own code under time pressure: write v1, then add a new requirement in 15 minutes without rewriting everything.

## Anthropic

- **Format (commonly reported):** often starts with an online assessment that's **progressive**: one problem in several levels, each adding requirements to the same system (e.g. an in-memory store or banking-style system that gains features like TTL, history or scheduled operations). Later rounds include practical coding, system design, and a values/mission-alignment conversation.
- **Emphasis:** clean, extensible code under time pressure; correctness across all levels; thoughtfulness about trade-offs; genuine interest in AI safety and the mission. Some 2026 loops reportedly include an AI-collaborative round where you may use an AI assistant and are graded on how you decompose, prompt, verify and integrate.
- **Prep:**
  1. The [In-Memory Database](../sheet/19-design.md#7-in-memory-database-progressive-4-levels) (4 levels, timed) and the KV store with transactions in [Design](../patterns/design.md): build it, then add TTL, then add history/"get at timestamp", then add a "top-k by value" query. Time each step.
  2. **Design your v1 for extension:** store timestamps, keep data in maps of small objects, avoid clever one-liners that are hard to modify.
  3. Read about Anthropic's mission and research, and be ready to discuss why it matters to *you*.

!!! note
    For progressive OAs, **finishing the early levels perfectly** is worth more than half-finishing a later one. Make sure each level passes before moving on.

---

## What this means for your plan

| Target | Extra focus in Phase 4 |
|---|---|
| Google | Hards, follow-up variations, code without running it |
| Meta | Speed: two Mediums in 40 min, repeatedly |
| Amazon | LP stories + OOD |
| Stripe | Build exercises, debugging unfamiliar code, API-doc integration |
| OpenAI / Anthropic | Multi-part build exercises with timers, extensible design, concurrency basics, [agentic coding exercises](../ai/agentic-coding.md) |
| Databricks | Design classes with follow-ups, BFS with extra state, a concurrency round: [chapter 21](../sheet/21-databricks-replit.md) |
| Replit | Editor builds (operational transforms, cursors), allocator, rate limiter; clarify vague specs first: [chapter 21](../sheet/21-databricks-replit.md#replit-reported-problems) |
| Any AI-assisted round | The [AI-assisted workflow](../ai/ai-assisted-coding.md) and drills, plus strong DSA so you can judge generated code |

Everyone should do **system design** prep in parallel from around week 16 if you have 2+ years of experience. That's outside the scope of this DSA site, but schedule it.

!!! quip "Before you go"
    Have at least one story where you were wrong. Interviewers trust people who have met failure and lived to write the retro.
