# AI-Assisted Coding Rounds

In an AI-assisted round you code with an AI assistant built into the interview editor. The AI can write most of the code. **That's not what's being graded.** What's graded is what you do around it: understanding the problem, steering the AI, catching its mistakes, and explaining the result.

!!! quip "Commentary"
    AI-assisted rounds: they hand you an AI and judge how well you supervise it. It's a management interview in disguise.

!!! note "Reported formats (confirm with your recruiter)"
    - **Meta** has reportedly run an AI-enabled coding round since late 2025, replacing one of the two onsite coding rounds, with a classic no-AI round still in the loop. Candidates report a choice of models and the ability to run code.
    - **Google** has reportedly piloted an AI-assisted round in 2026 that emphasizes **reading, debugging and optimizing existing code** rather than writing from scratch.
    - **Anthropic** and **OpenAI** have reportedly used AI-collaborative or "agentic" coding rounds in some loops.

---

## What you're graded on

Rubrics reported across companies converge on the same four or five dimensions:

| Dimension | What a strong candidate does | What a weak candidate does |
|---|---|---|
| **Problem solving** | Clarifies requirements and edge cases *before* prompting; states the approach and complexity first | Pastes the problem into the AI immediately |
| **Decomposition & prompting** | Breaks the task into small, checkable steps; gives the AI precise context and constraints | Asks for the whole solution in one prompt |
| **Verification** | Reads every line, runs tests, adds edge cases, checks complexity, catches the AI's bugs | Accepts output that "looks right" |
| **Code quality** | Keeps structure clean; refactors AI output; names things well | Leaves a pile of generated code no one could maintain |
| **Communication** | Narrates decisions: why this prompt, why reject that suggestion | Silent while the AI types |

!!! focus "The one-line summary"
    Treat the AI as a fast junior engineer whose code you are responsible for. You design, it drafts, you review.

---

## A step-by-step workflow

Use this in every practice session until it's automatic.

**1. Understand (3–5 min, no AI).**
Restate the problem. Ask about input size, edge cases, and what "done" means. Write 2–3 example inputs with expected outputs. These become your tests.

**2. Plan (3–5 min, no AI or AI as a sounding board).**
State the approach and its complexity out loud. If you're unsure, it's fine to ask the AI for options, but **you** choose, and say why.

**3. Scaffold.**
Ask for small pieces with clear contracts, e.g. "Write a method `int[] topK(int[] nums, int k)` using a min-heap of size k. Don't handle input parsing." Small prompts give you small diffs to review.

**4. Review every line.**
Read the generated code as if it came from a pull request. Look for: off-by-one errors, missing null/empty checks, wrong data structure (O(n) where O(1) was needed), integer overflow, mutable shared state, and requirements it quietly ignored.

**5. Test.**
Run your examples from step 1. Then add the edge cases: empty, single element, duplicates, negatives, max size. Ask the AI to generate *additional* tests, but check that the expected values are right (AI-written tests are often wrong).

**6. Iterate on the next requirement.**
Multi-part problems add requirements. Before prompting, decide **where** the change belongs in the current design; then ask for that change only.

**7. Wrap up.**
Summarize the final complexity, known limitations, and what you'd do with more time.

---

## What to say out loud

| Moment | Example |
|---|---|
| Before the first prompt | "Before I use the assistant, I want to confirm the constraints. n up to 10⁵ means I need O(n log n) or better." |
| Writing a prompt | "I'll ask only for the parsing function, so the diff is small enough to review properly." |
| Rejecting output | "It used a list for membership checks, which is O(n) per lookup. I'll switch to a HashSet." |
| Catching a bug | "This loop stops at `n - 1`, so the last element is never checked. Let me add a test that would have caught that." |
| Trusting output | "This matches the standard two-heap approach; I've checked the rebalancing condition and both tests pass." |

---

## Common mistakes

!!! warning "These are what lose candidates the round"
    - **Prompting before understanding.** The interviewer sees that you don't have a plan.
    - **Huge prompts, huge diffs.** You can't review 150 lines in an interview, and the interviewer knows it.
    - **No tests.** "It compiles" isn't verification.
    - **Fighting the AI.** Re-prompting five times for the same thing. After two failed attempts, write it yourself.
    - **Not knowing the algorithm.** If the AI suggests the wrong approach and you can't tell, you fail. This is why DSA practice still matters.
    - **Silence.** The interviewer can't grade reasoning they don't hear.

---

## Practice drills

Do these with any AI assistant (an IDE assistant or a chat window). Set a timer and talk out loud as if an interviewer were listening.

### Drill 1: Bug hunt (15 min)
Pick a solved problem from the [DSA Sheet](../sheet/index.md). Ask an AI: *"Write a solution to [problem] but introduce one subtle bug. Don't tell me where."* Find the bug by reading and testing only. Repeat with a different bug type (off-by-one, overflow, wrong data structure, missing edge case).

### Drill 2: Spec first, then generate (30 min)
Pick a Medium. Write the method signature, the approach in comments, and 5 test cases **before** asking the AI for anything. Then generate only the body and make all 5 tests pass.

### Drill 3: Progressive build with AI (45 min)
Do the [In-Memory Database](../sheet/19-design.md#7-in-memory-database-progressive-4-levels) with an AI assistant. Rule: you write the class skeleton and data model yourself; the AI may only fill in method bodies you describe. Compare your time and code quality against doing it without AI.

### Drill 4: Unfamiliar codebase (45 min)
Clone a small open-source Java project you've never seen. Pick an open issue labeled "good first issue". Use the AI to help navigate ("where is X handled?"), but write the fix yourself and add a test. This is close to the debugging and code-comprehension rounds.

### Drill 5: Optimize existing code (20 min)
Ask an AI for a correct but slow (O(n²)) solution to a sheet problem. Without looking at the sheet's solution, identify the bottleneck, explain the faster approach, and make the change with the AI's help.

---

## Checklist: reviewing AI-generated code

Print this and keep it next to you while practicing.

- [ ] Does it solve the problem **as stated**, including every requirement?
- [ ] Is the time and space complexity what I planned?
- [ ] Empty input, one element, duplicates, negatives, max values?
- [ ] Off-by-one in loops and ranges? Overflow in sums and products (`long`)?
- [ ] Are data structures right for each operation (HashSet vs List, Deque vs Stack)?
- [ ] Does it mutate inputs or shared state unexpectedly?
- [ ] Are AI-written tests' expected values actually correct?
- [ ] Is there dead code, a duplicated helper, or a confusing name I should clean up?

!!! quip "Before you go"
    Golden rule: never paste AI output you haven't read. The AI is confident. Confidence is not a test suite.
