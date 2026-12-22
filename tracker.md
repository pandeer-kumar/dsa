# Problem Tracker & Spaced Repetition

Solving a problem once doesn't mean you know it. **Re-solving it from scratch a few days later** is what builds pattern recognition.

!!! quip "Commentary"
    Spaced repetition: the scientifically proven way to meet the same problem again exactly when you've convinced yourself you've never seen it before.

---

## The rating system

After every problem, rate it honestly:

| Rating | Meaning | Redo after |
|---|---|---|
| 🟢 | Solved alone, under the time target, clean code | 14 days (optional), then done |
| 🟡 | Solved, but slow / needed a hint / buggy | 7 days |
| 🔴 | Needed the solution | **3 days**, then 7, then 14 |

A problem is "mastered" after **two consecutive 🟢** re-solves.

## What to log

For each problem, write **one line of insight**: the key realization, phrased so it helps with *other* problems.

- ❌ "Used a HashMap."
- ✅ "Subarray sum with negatives → prefix sum + count of earlier prefixes equal to `sum - k`."

These one-liners become your personal pattern cheat sheet. Re-read them before interviews.

---

## How to track in this repo

Create `tracker/log.md` in the repo root (it is excluded from the website) and append rows:

```markdown
| Date | Problem | Pattern | Rating | Time | Insight | Next redo |
|---|---|---|---|---|---|---|
| 2027-01-04 | [Contains Duplicate](https://leetcode.com/problems/contains-duplicate/) | Hashing | 🟢 | 8m | Sort → dupes adjacent; or HashSet.add returns false | — |
| 2027-01-04 | [Group Anagrams](https://leetcode.com/problems/group-anagrams/) | Hashing | 🟡 | 28m | Design a canonical key: sorted chars or freq array | 2027-01-11 |
| 2027-01-05 | [3Sum](https://leetcode.com/problems/3sum/) | Two Pointers | 🔴 | 45m | Fix one, two-pointer the rest; skip dup anchors | 2027-01-08 |
```

And save solutions as:

```
solutions/
  arrays-hashing/
    TwoSum.java
    GroupAnagrams.java
  sorting/
    SortAnArray.java
  ...
```

Put a comment at the top of each solution:

```java
/**
 * Problem: 3Sum — https://leetcode.com/problems/3sum/
 * Pattern: sort + two pointers
 * Insight: fix nums[i], two-pointer on the rest; skip duplicate anchors and duplicate l
 * Time: O(n^2)   Space: O(1) extra (excluding output)
 * Rating: 🔴 (2027-01-05)  → redo 2027-01-08
 */
```

!!! tip
    Commit after every session. Watching the GitHub contribution graph fill in is a healthy dopamine loop, and it's one that works in your favor.

---

## Weekly reflection template

Every Sunday, append to `tracker/weekly.md`:

```markdown
## Week N (dates)
- Solved: X new, Y redos
- Clicked: ...
- Still shaky: ...
- Next week: ...
```

!!! quip "Before you go"
    "I'll remember this one, no need to log it." Famous last words, engraved on the tombstone of many a Two Sum.
