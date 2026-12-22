# Focus Protocol

How to rebuild the attention span DSA needs.

!!! quip "Commentary"
    This page was going to be written yesterday, but the author got distracted by a video about how not to get distracted. Read it in one sitting, out of solidarity.

---

## Why DSA feels impossible right now

A DSA problem goes like this: **long stretch of confusion → small insight → more confusion → solution.** The reward comes at the very end. Short-form content trains the opposite: a reward every 3 to 15 seconds. After months of that, the confused stretch feels *physically* uncomfortable, and your hand reaches for the phone on its own.

The fix isn't willpower. It's:

1. **Remove the escape hatch.** No phone, no second tab.
2. **Shrink the unit of work** so a reward (one finished step) arrives every few minutes.
3. **Stretch the session length** gradually, like progressive overload in the gym.

---

## The environment (non-negotiable)

- Phone in **another room**, not face-down on the desk. Out of reach, out of mind.
- One browser window: LeetCode + this guide. Close everything else.
- A site blocker (Cold Turkey, LeechBlock, Freedom, or iOS/Android Screen Time) on YouTube, Instagram, Reddit, X and so on during sessions.
- Paper and pen next to you. **Thinking happens on paper**, not in the editor.
- Water. Headphones with brown noise or lo-fi with no lyrics, or silence.

---

## The session structure

Use this structure for every session:

```
[ 2 min ]  Write on paper: "Today I will solve: ______"
[ 5 min ]  Read the problem with the Framework (no code!)
[ 15 min]  Think + draw + brute force on paper
[ 20 min]  Code it
[ 5 min ]  Test with edge cases by hand
[ 5 min ]  Log it in the tracker
----------
~50 min, then a 10 min break AWAY from screens (walk, stretch, water)
```

### Progressive overload for your attention

| Week | Session length | Sessions/day | Notes |
|---|---|---|---|
| 1 | 25 min | 1–2 | Easy problems only. The goal is to *show up*. |
| 2 | 30 min | 2 | Easy plus your first Mediums with heavy hints. |
| 3–4 | 45 min | 2 | Mediums. |
| 5+ | 50–90 min | 2–3 | Mediums plus Hards. Mock interviews. |

!!! focus "Focus rule"
    If you miss a day, the rule is **never miss twice**. One missed day is noise. Two is the start of a new habit.

---

## The "stuck" protocol

Being stuck is where the learning happens. Here is what to do, in order, when you're stuck:

1. **Minutes 0–5.** Re-read the problem. Write out 2 to 3 examples by hand and solve them *manually*. Watch what your brain does; that's the algorithm.
2. **Minutes 5–10.** Write the brute force on paper. Even O(n³). Something correct beats nothing.
3. **Minutes 10–15.** Go through the [Pattern Recognition table](framework.md#step-4-match-to-a-pattern). Which keyword matches?
4. **Minutes 15–25.** Ask: *what work is the brute force repeating?* Can a HashMap, a sort, a pointer or a stack remove it?
5. **Minute 25.** If still stuck: read **only the first hint** (LeetCode hints, or the pattern page here). Try again for 10 minutes.
6. **Minute 35.** Read the solution. **Don't copy it.** Understand it, close it, and write it from memory. Then mark it 🔴 in the tracker so you redo it in 3 days.

!!! warning "Trap"
    Reading solutions after 2 minutes teaches you nothing. Fighting for 3 hours teaches you very little more than fighting for 35. The 25 to 35 minute window is the sweet spot.

---

## Dopamine hygiene outside sessions

You don't have to quit everything. Just:

- **No short-form video before your first DSA session of the day.** Do DSA first, then the reward.
- Use the phone as the *reward after* a session, not as the break *during* it.
- Sleep. Pattern recognition consolidates during sleep. 7+ hours isn't optional if you want to learn this fast.
- Walk without your phone for 10 minutes a day. Boredom tolerance is a skill.

---

## Make progress visible

Your brain wants a reward, so give it one that pays off:

- Tick problems off in the [Tracker](tracker.md). Seeing the list grow is real dopamine.
- Push your solutions to this repo (`solutions/<pattern>/ProblemName.java`). Your GitHub contribution graph turning green is real feedback.
- Every Sunday, write 3 lines: *what patterns clicked, what's still shaky, what's next week.*

!!! tip
    Motivation follows action, not the other way around. Starting the first problem is the hardest part of the day. The second one is easier.

!!! quip "Before you go"
    Your phone is in another room, right? ...Right? It says hi, by the way. It misses you. Ignore it.
