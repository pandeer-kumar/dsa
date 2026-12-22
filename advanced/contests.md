# Contest & Online Assessment Training

Contests are the best simulation of a hard interview: **unseen problems, a clock, no hints.** Online assessments (OAs) are usually the first filter at top companies, and they often look like contest problems.

!!! quip "Commentary"
    Contests: 90 minutes of adrenaline, four problems, and one wrong answer on test 47 that will haunt you for a week.

---

## Why contests

- **Unseen problems.** That's exactly the skill interviews now test.
- **Time pressure** trains you to commit to an approach and execute it.
- **Rating** is an honest, external progress signal (see [The Bar](../bar.md)).
- Weekly contests also keep you consistent.

## The plan

| Phase (roadmap weeks) | What to do |
|---|---|
| 8–12 | **Virtual** contests (past contests, run on your own clock). Target: solve Q1 + Q2 every time. |
| 12–18 | **Live weekly + biweekly** LeetCode contests. Target: Q1–Q3 consistently. |
| 18–24 | Live contests + upsolve Q4. Target rating 1900+. Optional: Codeforces Div. 2 / Div. 3 for extra Hard practice. |

### Problem ratings

Third-party tools estimate a difficulty rating for every LeetCode contest problem (search "LeetCode problem rating"). Use them to pick practice problems **just above your level**:

| Your contest rating | Practice problems rated |
|---|---|
| < 1600 | 1300–1700 |
| 1600–1900 | 1600–2000 |
| 1900+ | 1900–2300 |

---

## Upsolving: where the learning actually happens

The contest itself is assessment. **Upsolving is training.**

1. After each contest, take every problem you didn't solve.
2. Give it another 30 minutes *without* time pressure.
3. Then read the editorial or a top solution. Identify the **technique** you were missing (from the [techniques list](techniques.md)).
4. Code it yourself from scratch. Log it as 🔴 in the [Tracker](../tracker.md).
5. Write one line: *"I didn't see X because I didn't think of Y."*

!!! focus "Focus rule"
    One contest + full upsolve beats three contests with no upsolve.

---

## Contest strategy

- Read **all four problems** in the first 2 minutes. Sometimes Q3 is easier for you than Q2.
- Before coding, check the **constraints** → target complexity ([table](../framework.md#step-2-constraints-tell-you-the-algorithm)).
- For Q1/Q2: correct > clever. Brute force is often fine, and the constraints tell you when.
- A wrong answer costs a penalty. **Test edge cases mentally** before submitting: n = 1, all equal values, overflow.
- Stuck more than 15 minutes on a problem? Move on, then come back.

---

## Online assessments (OAs)

Typically 70–120 minutes, 2–4 problems, on a platform like HackerRank or CodeSignal, with hidden test cases.

### Common formats

| Format | How to prepare |
|---|---|
| 2–3 LeetCode-style Mediums/Hards | Contests + this site's ladders |
| One **progressive** multi-level problem (common at AI labs and some fintech) | [Design](../patterns/design.md) build exercises with a timer; write code that extends easily |
| Implementation-heavy problems with long statements | Practice careful reading: underline every rule, then translate each rule into code |

### OA checklist

- [ ] Read the **whole** statement and every example. Long statements hide rules.
- [ ] Identify the constraints → intended complexity.
- [ ] Write a brute force first if you're unsure, and submit it for **partial credit** (many platforms score per test case).
- [ ] Then optimize.
- [ ] Use `long` for sums and products. Check for `% MOD`.
- [ ] Read input **exactly** as specified if the platform uses stdin (see below).
- [ ] Leave 10 minutes at the end to re-check edge cases.

### Fast Java I/O (for stdin-based platforms)

```java
import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int[] a = new int[n];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) a[i] = Integer.parseInt(st.nextToken());

        StringBuilder out = new StringBuilder();
        // ... solve ...
        out.append(n).append('\n');
        System.out.print(out);              // one print at the end: much faster than many println calls
    }
}
```

!!! warning "Trap"
    `Scanner` is slow for 10⁵+ numbers and can time out. Use `BufferedReader` + `StringTokenizer`.

---

## Where to practice

- **LeetCode** weekly (Sunday) and biweekly (Saturday) contests, plus virtual contests from the archive
- **Codeforces** Div. 2 / Div. 3 for harder algorithmic thinking (optional, for 2000+ goals)
- **AtCoder Beginner Contest** problems are clean, well-designed and great for building technique
- Company-tagged problem lists on LeetCode, for the 2–3 weeks before a specific company's interview

!!! quip "Before you go"
    Your rating will go down sometimes. That's not failure; that's the rating system keeping you humble.
