# Greedy

Make the locally best choice and never look back. Greedy is **easy to code and hard to prove**. The interview skill is knowing *why* it works.

!!! quip "Commentary"
    Greedy works when the local best is the global best. Like taking the biggest slice of pizza first: optimal, until someone proves otherwise with an exchange argument.

---

## Signals

- "Minimum number of ... to cover / reach / finish"
- Scheduling with deadlines or end times
- "Jump game", "gas station", "assign cookies"
- Problems where sorting reveals an obvious order
- When the DP state feels too large, and a single choice obviously dominates

## How to convince yourself (and the interviewer) that greedy works

1. **Exchange argument:** take any optimal solution that differs from the greedy one, and show you can swap in the greedy choice without making it worse.
2. **Stays-ahead argument:** after each step, greedy is at least as good as any other strategy.
3. **Try to break it:** spend 2 minutes looking for a counterexample with small inputs. If you find one, switch to DP.

!!! warning "Trap"
    Classic greedy failure: Coin Change with coins `[1, 3, 4]` and amount 6. Greedy takes 4+1+1 (3 coins); the optimum is 3+3 (2 coins). That's why Coin Change is a DP problem.

---

## Templates

### 1. Reach / jump

```java
// Jump Game: can you reach the end?
public boolean canJump(int[] nums) {
    int farthest = 0;
    for (int i = 0; i < nums.length; i++) {
        if (i > farthest) return false;           // stuck
        farthest = Math.max(farthest, i + nums[i]);
    }
    return true;
}

// Jump Game II: minimum jumps (implicit BFS by levels)
public int jump(int[] nums) {
    int jumps = 0, curEnd = 0, farthest = 0;
    for (int i = 0; i < nums.length - 1; i++) {
        farthest = Math.max(farthest, i + nums[i]);
        if (i == curEnd) { jumps++; curEnd = farthest; }
    }
    return jumps;
}
```

### 2. Running balance (Gas Station)

```java
public int canCompleteCircuit(int[] gas, int[] cost) {
    int total = 0, tank = 0, start = 0;
    for (int i = 0; i < gas.length; i++) {
        int diff = gas[i] - cost[i];
        total += diff; tank += diff;
        if (tank < 0) { start = i + 1; tank = 0; }   // no start in [start..i] can work
    }
    return total >= 0 ? start : -1;
}
```

### 3. Partition Labels (last occurrence)

```java
public List<Integer> partitionLabels(String s) {
    int[] last = new int[26];
    for (int i = 0; i < s.length(); i++) last[s.charAt(i) - 'a'] = i;
    List<Integer> res = new ArrayList<>();
    int start = 0, end = 0;
    for (int i = 0; i < s.length(); i++) {
        end = Math.max(end, last[s.charAt(i) - 'a']);
        if (i == end) { res.add(end - start + 1); start = i + 1; }
    }
    return res;
}
```

### 4. Two-pass greedy (Candy)

```java
public int candy(int[] r) {
    int n = r.length;
    int[] c = new int[n];
    Arrays.fill(c, 1);
    for (int i = 1; i < n; i++) if (r[i] > r[i - 1]) c[i] = c[i - 1] + 1;        // left rule
    for (int i = n - 2; i >= 0; i--) if (r[i] > r[i + 1]) c[i] = Math.max(c[i], c[i + 1] + 1); // right rule
    return Arrays.stream(c).sum();
}
```

### 5. Sort, then greedy

- **Assign Cookies:** sort both lists and match the smallest cookie that satisfies each child.
- **Boats to Save People:** sort, pair the heaviest with the lightest.
- **Non-overlapping Intervals:** sort by end and keep the earliest-ending (see [Intervals](intervals.md)).
- **Hand of Straights:** TreeMap, always start a group at the smallest card.

---

## Problem ladder

### 🟢 Warm-up
- [Assign Cookies](https://leetcode.com/problems/assign-cookies/)
- [Lemonade Change](https://leetcode.com/problems/lemonade-change/)
- [Best Time to Buy and Sell Stock II](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-ii/)

### 🟡 Core
- [Jump Game](https://leetcode.com/problems/jump-game/)
- [Jump Game II](https://leetcode.com/problems/jump-game-ii/)
- [Gas Station](https://leetcode.com/problems/gas-station/)
- [Partition Labels](https://leetcode.com/problems/partition-labels/)
- [Hand of Straights](https://leetcode.com/problems/hand-of-straights/)
- [Merge Triplets to Form Target Triplet](https://leetcode.com/problems/merge-triplets-to-form-target-triplet/)
- [Valid Parenthesis String](https://leetcode.com/problems/valid-parenthesis-string/)
- [Task Scheduler](https://leetcode.com/problems/task-scheduler/)
- [Queue Reconstruction by Height](https://leetcode.com/problems/queue-reconstruction-by-height/)

### 🔴 Stretch
- [Candy](https://leetcode.com/problems/candy/)
- [Minimum Number of Refueling Stops](https://leetcode.com/problems/minimum-number-of-refueling-stops/): greedy + heap
- [Course Schedule III](https://leetcode.com/problems/course-schedule-iii/): greedy + heap
- [Patching Array](https://leetcode.com/problems/patching-array/)

!!! quip "Before you go"
    If your greedy solution fails, that's not a bug, it's a counterexample. Write it down; interviewers love those.
