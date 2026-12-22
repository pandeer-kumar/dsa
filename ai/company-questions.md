# Company-by-Company: What's Being Asked (2025–2026)

These are the questions candidates report for **AI engineer, agent engineer and FDE roles**, company by company, with links to where you practice each one on this site.

!!! quip "Commentary"
    Every company says its interview is "different". Then they ask you to design a rate limiter. A different rate limiter, though. Very different.

!!! warning "How to read this page"
    - Everything here is **candidate-reported** through prep sites, forums and guides ([sources](#sources)). Companies don't publish their banks. Reports conflict on details, and loops change by team and quarter.
    - **Confidence** column: 🟢 several independent reports agree · 🟡 one or two reports · ⚪ no specific reports found, so this is general prep for that kind of company.
    - Ask your recruiter which round types you'll get. They will usually tell you.

---

## Quick map: company → what to practice

| Company | Roles | Signature rounds (reported) | Confidence | Practice here |
|---|---|---|---|---|
| [OpenAI](#openai) | SWE, FDE, Applied AI | Practical multi-part coding; take-home + defense (FDE); AI-enabled coding | 🟢 | [Reported builds](reported-builds.md), [FDE](fde.md) |
| [Anthropic](#anthropic) | SWE, FDE, Applied AI Engineer | Progressive OA (in-memory DB, bank); fixed-bank onsite coding; LLM / agent coding | 🟢 | [Design sheet](../sheet/19-design.md), [Reported builds](reported-builds.md) |
| [Palantir](#palantir) | FDSE, Deployment Strategist | Decomposition; practical coding; learning round | 🟢 | [FDE: decomposition](fde.md#decomposition-rounds) |
| [Sierra](#sierra) | Agent Engineer | Take-home support agent; TS/React debugging; plan/build/review onsite with AI | 🟡 | [Agentic system design](agentic-system-design.md), [AI-assisted rounds](ai-assisted-coding.md) |
| [Scale AI](#scale-ai) | FDE, AI Engineer | Project coding; multi-file debugging; enterprise RAG / eval design; credos round | 🟡 | [FDE](fde.md), [Agentic Q&A](agentic-engineering.md) |
| [Databricks](#databricks) | FDE, SWE | Coding (often data-heavy); system design; customer scenario; concurrency round (SWE) | 🟡 | [FDE coding](fde.md#fde-coding-exercises), [All Databricks DSA](../sheet/21-databricks-replit.md) |
| [Cursor](#cursor-anysphere) | SWE / AI | Project onsite; agent harness design; eval design for code edits | 🟡 | [Agentic coding](agentic-coding.md), [System design #2](agentic-system-design.md) |
| [Perplexity](#perplexity) | AI / SWE | Agent memory design; claim-level citation; long-running queries | 🟡 | [Agentic Q&A §3–4](agentic-engineering.md) |
| [Cognition](#cognition) | SWE / AI | Build a coding agent in a day | 🟡 | [Agentic coding #1](agentic-coding.md) |
| [Glean](#glean) | AI / SWE | Walk through an agentic system you built; enterprise search | 🟡 | [RAG design](agentic-system-design.md) |
| [NVIDIA](#nvidia) | Agentic AI Engineer | Multi-agent orchestration with atomicity and error recovery | 🟡 | [Agentic Q&A §5](agentic-engineering.md) |
| [Decagon, Harvey, Cresta and others](#decagon-harvey-cresta-and-other-agent-startups) | FDE / Agent Engineer | Agent builds for enterprise customers | ⚪–🟡 | [FDE](fde.md) |
| [Google, Meta, Amazon, Microsoft](#big-tech-ai-and-agent-roles) | SWE, AI Engineer | DSA still core; AI-assisted coding at Meta; Google pilot | 🟢 | [DSA Sheet](../sheet/index.md), [AI-assisted rounds](ai-assisted-coding.md) |

---

## OpenAI

**Reported loop.** Recruiter screen → technical screen (coding, sometimes AI-enabled) → virtual onsite of 4–6 interviews. FDE candidates report a **one-week take-home** that they then discuss live with the team, plus a separate AI-enabled coding screen.

**Coding questions reported (SWE and FDE):**

| Question | Practice |
|---|---|
| **Resumable iterator**: pause, save state, resume; then multiple files; then 2D/3D | [Reported builds #1](reported-builds.md#1-resumable-iterator) |
| **Spreadsheet with formula evaluation** and update propagation | [Reported builds #2](reported-builds.md#2-spreadsheet-with-formulas) |
| **In-memory database**: create table, insert, select with filter and sort | [Design sheet #7](../sheet/19-design.md) |
| **Time-based key-value store** (value at a timestamp) | [Binary search sheet #7](../sheet/06-binary-search.md) |
| Social-network relationship store with time-travel queries | Same idea as the time-based KV store: a per-key history `TreeMap` |
| LRU cache, and variants with TTL | [Design sheet #1](../sheet/19-design.md) |

**FDE / applied questions reported:**

- "Why did you choose this approach, and what did you decide against?" (in the take-home defense)
- "How would you evaluate this agent? Walk me through your golden dataset, regression suite, and how you'd catch drift." Reports say this one sinks many final-round candidates. See [FDE deep dive](fde.md#production-ai-deep-dive-questions).
- A customer case where the right move is to **question the requirement** before designing (for example, "why does the customer want this approval step?").

**Prep focus:** clean, extensible OO code under time pressure; evals; explaining trade-offs.

---

## Anthropic

**Reported loop.** A CodeSignal OA (progressive, OO-heavy) → technical screens → onsite with coding, system design and culture/values. FDE and Applied AI Engineer are separate postings on the Applied AI team, and their loops are reported as newer and less standardized.

**Coding questions reported:**

| Question | Practice |
|---|---|
| **In-memory database in 4 levels** (set/get/delete → filtered scans → TTL → backup/restore or compression). The most consistently reported. | [Design sheet #7](../sheet/19-design.md) |
| **Banking system** (accounts, transfers, top spenders, scheduled payments, merges) | [Reported builds #3](reported-builds.md#3-banking-system-4-levels) |
| **Task scheduler** | [Reported builds #8](reported-builds.md#8-task-scheduler-with-dependencies) |
| **Web crawler**, single-threaded then concurrent | [Reported builds #4](reported-builds.md#4-concurrent-web-crawler) |
| **File deduplication** | [Reported builds #5](reported-builds.md#5-find-duplicate-files) |
| **Stack trace reconstruction** (stack samples → start/end events) | [Reported builds #6](reported-builds.md#6-stack-samples-to-trace-events) |
| **Thread-safe rate limiter** (one report: 10k req/s across 100 keys) | [Reported builds #7](reported-builds.md#7-thread-safe-rate-limiter-per-key) |
| **Image processing pipeline**: the most frequent onsite question in one late-2026 tracker. Stages applied to many images, then concurrency and failure handling as follow-ups. | Practice the shape: a list of stage functions, run over a thread pool, with per-item error capture and ordering preserved |
| **"Agents / coding with LLMs"**: build or extend something that calls a model | [Agentic coding](agentic-coding.md) |

**Applied AI / FDE topics reported:** working with models, **evaluating outputs**, designing AI-powered systems, and practical engineering trade-offs. Be ready to discuss prompt design, evals and failure analysis on a concrete use case.

**Prep focus:** write level 1 so levels 2–4 slot in; concurrency basics (thread pools, locks, concurrent maps); clear communication; strong opinions on evals and safety.

---

## Palantir

**Reported loop (FDSE).** Recruiter → phone screen (sometimes combined decomposition + coding) → onsite with **decomposition**, coding, and a learning or "re-engineering" round (pick up an unfamiliar system fast).

**Decomposition prompts reported (types, not leaked prompts):**

- A city wants faster ambulance response using call, traffic and GPS data. [Worked example](fde.md#worked-example-1-a-city-wants-to-cut-ambulance-response-times-in-half)
- Halve 911 dispatch times (answer-to-dispatch vs. dispatch-to-scene).
- Reduce traffic congestion in a city.
- Help a hospital, a supply chain or a government agency make a specific decision with their data.

**How it's scored (reported):** structure and trade-offs, not a final answer. FDSE candidates are scored most on **stakeholder mapping and deployment realism**, SWE candidates more on data-model precision and technical feasibility.

**Prep focus:** the [decomposition framework](fde.md#the-framework-memorize-the-order), writing a data model in every answer, medium-level DSA.

---

## Sierra

**Reported loop (Agent Engineer).** Recruiter → a LeetCode-style technical screen → onsite including a **take-home** plus three one-hour rounds. Sierra's own 2026 engineering write-up (as reported) describes a plan/build/review onsite where AI tools are used.

**Reported questions:**

- **Take-home:** build a small customer-support agent, judged on prioritization, metrics and observability. [Checklist](fde.md#the-take-home-build)
- **Debugging round in TypeScript/React**, framed as conceptual. Candidates called it the biggest surprise. Brush up on reading TS and React component state.
- Design a customer-service agent for a specific company. [System design #1](agentic-system-design.md)
- Design an AI system that integrates with a third party's data and workflows.

---

## Scale AI

**Reported loop (FDE / AI Engineer).** Scale doesn't publish its process. Candidates describe **project-style coding** graded on finishing working code, **debugging an unfamiliar multi-file codebase**, AI/LLM system design, and a **values round** built on Scale's credos.

**Reported questions:**

- Debugging: ~200 lines of modular code plus an API key for a live model endpoint. "Why does the system return no model output?" Approach: reproduce, read the request/response path, check config/env/auth, log the raw response, fix, verify.
- Design an enterprise RAG system, or a model-evaluation system.
- Design an insurance-claims agent **while controlling LLM token cost**. [Worked example](fde.md#worked-example-2-an-insurance-company-wants-an-ai-agent-to-process-claims)
- A data case study: cleaning and unifying data from several sources (PySpark-heavy in one report). [Dedupe exercise](fde.md#3-deduplicate-customer-records)

---

## Databricks

**Reported loop (FDE).** It looks for two things: can you build production systems, and would a customer trust you to do it? In one collection of seven 2026 loops, coding came up in 4 and design in 3.

**Reported questions:**

- "What do you know about Databricks?" (Know the lakehouse, Spark, Delta, Unity Catalog, and their agent and AI tooling at a high level.)
- Customer scenario: build an internal-docs search assistant. [RAG design](agentic-system-design.md)
- A customer wants to fine-tune a model instead of using RAG. [Answer outline](fde.md#customer-scenario-questions)

**DSA and practical coding (SWE and FDE):** all 39 LeetCode-tagged Databricks problems plus the reported custom rounds (KV store with load metrics, snapshot set iterator, CIDR firewall, shift-only division, buffered logger) are in [chapter 21 of the sheet](../sheet/21-databricks-replit.md), with tested Java solutions.

---

## Cursor (Anysphere)

**Reported loop.** Recruiter → 1–3 technical screens → a **two-day in-person project onsite** (or a shorter remote version). Scoping, autonomy and **effective AI-tool use** are explicitly graded.

**Reported questions:**

- Design the harness for an agent that makes **multi-file changes** from a natural-language task. [System design #2](agentic-system-design.md)
- Design the offline and online **eval story for tab completions or agent edits** (acceptance rate, edit survival, regressions, latency).

---

## Perplexity

**Reported questions:**

- Design an **agent memory** system. Scope it first: what is stored, when it's recalled, how it's corrected or deleted. [Agentic Q&A §3](agentic-engineering.md)
- How do you attribute **every claim** in a generated answer to a specific retrieved span? (Sentence-level citations, a support check per citation, dropping claims you can't support.)
- Design a long-running query service (async jobs, progress streaming, resumability).

---

## Cognition

**Reported signature round:** **build your own coding agent in 6–8 hours.** Practice: a loop with `read_file`, `write_file`, `run_tests` and `search` tools, a step cap, and a test-driven stop condition. Start from [Agentic coding #1](agentic-coding.md).

---

## Glean

**Reported:** "Walk through an end-to-end agentic system you have built." Have one project ready to whiteboard: the architecture, how you evaluated it, what broke in production, what you'd change. Also expect enterprise-search topics: permissions-aware retrieval, connectors, freshness.

---

## NVIDIA

**Reported (Agentic AI Engineer):** design an orchestration layer for a multi-agent system that ensures **task atomicity and error recovery**. Talk about idempotent steps, checkpoints, retries with backoff, compensating actions for partial failures, and a supervisor that can re-plan. [Agentic Q&A §5, §8](agentic-engineering.md)

---

## Decagon, Harvey, Cresta and other agent startups

Few company-specific reports exist (⚪). What has surfaced:

- **Cresta (FDE):** write a **class-balanced sampling** function. [FDE coding #1](fde.md#1-class-balanced-sampling)
- **Harvey (legal AI):** RAG **chunking** and **citation design** for long legal documents (clause-aware chunking, exact-span citations).
- **Decagon:** no interview-specific reports found. Prepare as for any customer-support-agent company: [System design #1](agentic-system-design.md), evals, escalation to humans, and the [FDE guide](fde.md).

Generic questions these startups commonly ask:

1. Design a multi-agent system for X. What happens when one agent fails? (And when is multi-agent overkill?)
2. How do you keep an agent's cost per conversation under a budget?
3. What do you put in your observability for agents? (Per-step traces, tool error rates, cost, latency, outcome labels.)
4. How do you roll out a prompt change safely?
5. Show us an agent you've built. What were its failure modes?

---

## Big Tech: AI and agent roles

| Company | What's reported | Practice |
|---|---|---|
| **Meta** | An AI-assisted coding round replaced one onsite coding round in late 2025. Trees, graphs and DFS/BFS stay heavily asked (Number of Islands, Diameter of Binary Tree, Vertical Order, Minimum Remove to Make Valid Parentheses, Basic Calculator II, Random Pick with Weight). | [AI-assisted rounds](ai-assisted-coding.md), [Company bank: Meta](../sheet/company-bank.md#meta) |
| **Google** | Piloting an AI-assisted round focused on reading, debugging and optimizing existing code. Graphs and DP are over-represented (Word Ladder, Alien Dictionary, Course Schedule, island variants). | [Company bank: Google](../sheet/company-bank.md#google) |
| **Amazon** | Trees are the most common topic, with BFS shortest paths next. The largest active question pool. Leadership Principles in every round. | [Company bank: Amazon](../sheet/company-bank.md#amazon) |
| **Microsoft** | About as much OO design as system design. Practice class-design problems. | [Design sheet](../sheet/19-design.md), [Company bank: Microsoft](../sheet/company-bank.md#microsoft) |

For agent-focused roles at big companies, add the [Agentic Q&A](agentic-engineering.md) and the [system design](agentic-system-design.md) page.

---

!!! quip "Before you go"
    Interview loops change faster than JavaScript frameworks. Check this page, then your recruiter, then check again.

## Sources

- [The 2026 OpenAI Coding Interview Question Bank](https://www.linkjob.ai/interview-questions/openai-coding-interview/) (LinkJob) · [OpenAI coding interview](https://igotanoffer.com/en/advice/openai-coding-interview) (IGotAnOffer) · [OpenAI SWE coding: actual past questions](https://www.coditioning.com/blog/14/open-ai-swe-coding-interviewquestions-actual-questions-real-candidates) (Coditioning)
- [OpenAI FDE interview guide](https://www.tryexponent.com/guides/openai-forward-deployed-engineer-interview) (Exponent) · [OpenAI FDE round by round](https://www.designgurus.io/answers/detail/what-is-the-openai-forward-deployed-engineer-interview-like-round-by-round) (DesignGurus)
- [Anthropic SWE guide](https://www.hellointerview.com/guides/anthropic/swe) (Hello Interview) · [Anthropic trends 2026 Q4](https://www.1point3acres.com/interview/guides/anthropic-interview-trend-2026q4) (1Point3Acres) · [Anthropic FDE interview](https://www.tryexponent.com/guides/anthropic-forward-deployed-engineer-interview) (Exponent)
- [Palantir decomposition](https://fonzi.ai/blog/palantir-decomposition-interview) (Fonzi) · [Scaler](https://www.scaler.com/blog/palantir-decomposition-interview/) · [Educative](https://www.educative.io/courses/palantir-forward-deployed-engineer-interview/how-decomposition-is-scored)
- [Sierra Agent Engineer guide](https://vibeengines.com/handbook/fde-interview-sierra) (Vibe Engines) · [Sierra on Glassdoor](https://www.glassdoor.com/Interview/Sierra-Agent-Engineer-Interview-Questions-EI_IE10032095.0,6_KO7,21.htm)
- [Scale AI FDE](https://fdeinterviews.com/company/scale-ai) (fdeinterviews.com) · [Scale AI FDE guide](https://www.datainterview.com/blog/scale-ai-forward-deployed-engineer-interview) (DataInterview)
- [Databricks FDE: 7 experiences](https://www.fastprep.io/experience/databricks-forward-deployed-engineer-interviews-7-experiences-2iy56qg6in) (FastPrep) · [Databricks FDE guide](https://prepfully.com/interview-guides/databricks-forward-deployed-engineer) (Prepfully)
- [Cursor / Anysphere questions](https://github.com/ombharatiya/AI-Engineer-Interview-Questions/blob/main/14-company-interview-questions/cursor-anysphere.md) (GitHub) · [Cursor interview guide](https://www.techinterview.org/companies/cursor/) (techinterview.org) · [AI companies coding questions](https://github.com/ombharatiya/FAANG-Coding-Interview-Questions/blob/main/AI-Companies-Interview-Questions.md) (GitHub)
- [AI engineering interview questions company-wise](https://github.com/pallavi-shekhar/ai-engineering-interview-questions-company-wise) (GitHub)
- [FDE interview questions (2026), every round](https://dev.to/manduks/forward-deployed-engineer-interview-questions-2026-every-round-with-real-examples-4klc) (DEV Community)
- [NVIDIA agentic AI engineer guide](https://dataford.io/interview-guides/nvidia/agentic-ai-engineer) (Dataford) · [Agentic system design interview](https://blog.promptlayer.com/the-agentic-system-design-interview-how-to-evaluate-ai-engineers/) (PromptLayer)
- [Most asked LeetCode problems 2026](https://www.dsaprep.dev/blog/most-asked-leetcode-problems-2026) (DSAPrep) · [What 3,432 reported questions show](https://dev.to/kevin2023code/is-leetcode-still-enough-for-big-tech-interviews-in-2026-what-3432-reported-questions-show-1lp0) (DEV Community)
