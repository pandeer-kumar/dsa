# AI-Era Interviews

Coding interviews changed in 2025–2026. DSA rounds didn't go away, but new round types now sit next to them, and AI/agent engineering became its own interview track. This section covers what's being asked now and how to prepare.

!!! quip "Commentary"
    AI-era interviews: build an agent, explain why it hallucinated, then do it all again without any AI. Character development.

!!! warning "Formats change fast"
    Everything below is based on **candidate reports and prep-industry write-ups** from 2025–2026 (sources at the bottom), not official company statements. Details differ by team and change often. **Always ask your recruiter** which round types you'll get and whether AI tools are allowed.

---

## What changed

| Round type | What happens | Who reportedly uses it | Prepare with |
|---|---|---|---|
| **Classic DSA** | One or two algorithm problems, no AI. Still in most loops. | Nearly everyone. Analyses of 2026 interview reports still find DSA in most FAANG loops. | [DSA Sheet](../sheet/index.md), [Patterns](../patterns/index.md) |
| **AI-assisted coding** | You get an AI assistant inside the editor. You're graded on problem solving, **verifying** the AI's output, code quality and communication, not on typing speed. | Meta (since late 2025, replacing one onsite coding round); Google piloting a version focused on reading, debugging and optimizing existing code; several others. | [AI-Assisted Coding Rounds](ai-assisted-coding.md) |
| **Progressive / practical build** | One system built in levels (in-memory DB, bank, cache, parser); tests unlock each level. | Anthropic (OA), OpenAI, Stripe, many startups. | [Design sheet](../sheet/19-design.md), [Agentic Coding Exercises](agentic-coding.md) |
| **Code comprehension & debugging** | Fix bugs or improve performance in an unfamiliar, multi-file codebase, sometimes with AI help. | Stripe (bug squash), Google pilot, OpenAI. | Read open-source code; the debugging drills in [AI-Assisted Coding](ai-assisted-coding.md#practice-drills) |
| **Forward Deployed Engineer (FDE)** | Decomposition of vague real-world problems, customer role-play, a take-home build you defend live, production-AI deep dives, practical data coding. | Palantir (originated the role), OpenAI, Anthropic, Scale AI, Databricks, Sierra, many agent startups. | [FDE Interviews](fde.md), [Company-by-Company](company-questions.md) |
| **Agentic / AI engineering** | Concepts (agent loops, tools, RAG, evals, prompt injection), building a small agent, and designing an agentic system. | AI labs, AI-product teams, "AI engineer" roles at most large companies. | [Agentic Engineering Q&A](agentic-engineering.md), [Coding Exercises](agentic-coding.md), [System Design](agentic-system-design.md) |

### What it means for your prep

1. **DSA is still the foundation.** AI-assisted rounds reward the people who can tell immediately whether generated code is right, and that comes from having solved these problems yourself. The bar for *understanding* went up, not down.
2. **Reading and verifying code is now a tested skill.** Practice reviewing code you didn't write: find the bug, the missing edge case, the wrong complexity.
3. **Practical, extensible code matters more.** Multi-level problems punish code that works for level 1 but can't absorb level 2.
4. **If you're applying to AI teams, agent knowledge is expected.** Even general SWE loops at AI companies now ask how you'd build, evaluate and secure an agent.

---

## Pages in this section

| Page | What you get |
|---|---|
| [AI-Assisted Coding Rounds](ai-assisted-coding.md) | How these rounds are graded, a step-by-step workflow, what to say, common mistakes, and practice drills |
| [Agentic Engineering Q&A](agentic-engineering.md) | 45 frequently asked conceptual questions with model answers: agent loops, tool calling, context engineering, RAG, MCP, multi-agent, evals, safety, cost |
| [Agentic Coding Exercises](agentic-coding.md) | 7 hands-on Java builds that AI-engineering rounds ask for (agent loop, rate limiter with retries, context-window packing, retrieval + recall@k, chunking, streaming parser, tool-argument validation), each with tested solutions |
| [Agentic System Design](agentic-system-design.md) | A reusable answer framework and 6 worked designs: support agent, coding agent, RAG assistant, deep-research agent, LLM gateway, eval pipeline |
| [FDE Interviews](fde.md) | The Forward Deployed Engineer loop round by round: a decomposition framework with 2 worked cases and 12 practice prompts, 10 customer scenarios, 12 production-AI deep-dive questions, a take-home checklist, 4 tested coding exercises, behavioral questions and a 2-week plan |
| [Company-by-Company](company-questions.md) | What OpenAI, Anthropic, Palantir, Sierra, Scale AI, Databricks, Cursor, Perplexity, Cognition, Glean, NVIDIA, agent startups and Big Tech are reported to ask for AI, agent and FDE roles, with links to practice each one |
| [Reported Practical Problems](reported-builds.md) | 8 multi-part builds candidates report from AI labs (resumable iterator, spreadsheet, bank system, concurrent crawler, duplicate files, stack-trace events, keyed rate limiter, dependency scheduler), each with a tested Java solution |

---

## A 4-week add-on plan

Run this alongside the main [Roadmap](../roadmap.md) once you're in Phase 3 or later (or now, if you're targeting AI-engineering roles).

| Week | Focus | Output |
|---|---|---|
| 1 | Read [Agentic Engineering Q&A](agentic-engineering.md) sections 1–4. Build exercise 1 (agent loop) and 2 (rate limiter). | Answer 15 questions out loud, 2 minutes each |
| 2 | Q&A sections 5–8. Exercises 3–5 (context packing, retrieval, chunking). | A tiny RAG pipeline you can explain end to end |
| 3 | Q&A sections 9–11. Exercises 6–7. Two AI-assisted practice sessions using the [drills](ai-assisted-coding.md#practice-drills). | A written checklist of how you verify AI-generated code |
| 4 | [System design](agentic-system-design.md): one design per day, 45 minutes, out loud. One mock AI-assisted round. | 6 design write-ups |

---

### Targeting FDE or agent-engineer roles?

Swap week 4 for the [2-week FDE plan](fde.md#a-2-week-fde-prep-plan), and look up your target company in [Company-by-Company](company-questions.md) before each loop.

---

!!! quip "Before you go"
    Yes, the AI can write the code. No, it can't sit the interview for you. Not yet. Probably. Prepare anyway.

## Sources

These are the 2025–2026 reports this section is based on. Quality varies, and most are prep-industry or candidate write-ups, so use them as signals, not ground truth.

- [Where leetcode still matters in 2026: 74 recent engineering interviews across 8 companies](https://leetcode.com/discuss/post/8446005/) (LeetCode Discuss)
- [AI-Assisted Coding Interviews: How to Prepare (2026)](https://www.interviewcake.com/ai-assisted-coding-interview) (Interview Cake)
- [Google's AI-Assisted Coding Interview (2026 Guide)](https://customcareer.miami.edu/blog/2026/05/14/googles-ai-assisted-coding-interview-2026-guide/) (University of Miami career blog)
- [AI Can Write the Code. Here's What the AI-Assisted Coding Interview Actually Tests](https://spacecomplexity.ai/blog/ai-assisted-coding-interview) (SpaceComplexity)
- [Anthropic Software Engineer Interview](https://igotanoffer.com/en/advice/anthropic-software-engineer-interview) (IGotAnOffer)
- [Anthropic Interview Process Deep Dive (2026)](https://www.techinterview.org/post/3233474914/anthropic-interview-process-ai-collaborative-2026/) (techinterview.org)
- [What applied-AI engineer interviews test in 2026](https://www.techinterview.org/post/3233476824/ai-engineer-interview-rag-agents-evals/) (techinterview.org)
- [AI Agent Engineer Interview Questions 2026](https://www.kore1.com/ai-agent-engineer-interview-questions/) (KORE1)
- [The Complete Agentic AI System Design Interview Guide 2026](https://atul4u.medium.com/the-complete-agentic-ai-system-design-interview-guide-2026-f95d0cfeb7cf) (Medium)
- [AI Engineering Interview Questions](https://github.com/amitshekhariitbhu/ai-engineering-interview-questions) (GitHub)
- FDE and company-specific sources are listed at the bottom of [FDE Interviews](fde.md#sources), [Company-by-Company](company-questions.md#sources) and [Reported Practical Problems](reported-builds.md#sources).
