# Communication & the 45-Minute Script

---

!!! quip "Commentary"
    Thinking out loud is a skill. Typing silently for twelve minutes and then announcing "done" is also a skill, just not one that gets offers.

## What interviewers actually score

Most top companies grade on roughly these axes:

1. **Problem solving:** did you reach a good approach, and how independently?
2. **Coding:** correct, clean, idiomatic code at a reasonable speed
3. **Verification:** did you test, find your own bugs, and handle edge cases?
4. **Communication:** could they follow your thinking? Did you collaborate?

A candidate who explains well and reaches a near-optimal solution often beats a silent candidate who reaches the optimal one.

---

## The script (45-minute coding round)

| Minutes | Phase | What you say |
|---|---|---|
| 0–2 | Listen | Read carefully. Write the key constraints in a comment. |
| 2–5 | **Clarify** | *"Can the array be empty? Are there negative numbers? Is it sorted? If there are multiple answers, can I return any?"* |
| 5–7 | **Example** | *"Let me walk through an example to make sure I understand..."* Make up an edge case. |
| 7–10 | **Brute force** | *"The straightforward approach is ... which is O(n²). Let me see if I can do better."* |
| 10–17 | **Optimize** | Think **out loud**: *"The repeated work is searching for the complement... a HashMap would make that O(1)..."* Then: *"So my plan is: 1)... 2)... 3)... Time O(n), space O(n). Does that sound good before I code?"* |
| 17–35 | **Code** | Narrate briefly at the block level, not line by line: *"Now I'll handle the shrinking of the window..."* |
| 35–42 | **Test** | Dry-run your example line by line. Then the edge cases. Fix bugs calmly: *"Ah, off by one here, the window length is r − l + 1."* |
| 42–45 | **Wrap** | State the final complexity. Mention any trade-offs and possible improvements. |

!!! tip
    **Get buy-in before coding.** "Does this approach sound reasonable?" saves you from spending 20 minutes coding the wrong idea, and interviewers often nudge you at this point.

---

## When you're stuck (it will happen)

Silence is the worst thing you can do. Say what you're doing:

- *"I'm thinking about whether sorting helps here. If it's sorted, then..."*
- *"Let me try a smaller example to find a pattern."*
- *"My brute force recomputes this sum each time. Can I cache it?"*
- *"I'm considering a heap, but I'm not sure it gives the right order. Let me check with this example."*

Go through the [pattern table](../framework.md#step-4-match-to-a-pattern) out loud. Interviewers *want* to give hints to candidates who are visibly reasoning.

### Taking hints well

- Treat the hint as an expected part of the interview, not a failure.
- Repeat it back in your own words, then build on it: *"So if I track the minimum so far, then at each index I can..."*
- Don't argue with a hint unless you're sure. If you are, explain politely why your approach also works.

---

## Code quality signals that matter at top companies

- Meaningful names (`windowStart`, not `i2`)
- Helper functions for repeated or complex logic
- No dead code, and comments only where the logic isn't obvious
- Edge cases handled explicitly at the top
- Consistent style. Java idioms: `ArrayDeque`, `getOrDefault`, `merge`, enhanced for loops

---

## Behavioral basics (don't neglect this)

Every company has at least one behavioral round, and **Amazon weighs it heavily**. Prepare 6–8 stories in **STAR** format (Situation, Task, Action, Result) covering:

- A hard technical problem you solved
- A conflict with a teammate or stakeholder
- A failure, and what you learned
- Leading without authority
- A time you went beyond scope / took ownership
- A tight deadline and a trade-off you made
- Why this company (be specific, especially for OpenAI/Anthropic: know their mission and products)

!!! quip "Before you go"
    Stuck? Say so, and say what you're trying. "Hmmm" nine times in a row is not a strategy; it's a podcast intro.
