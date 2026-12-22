# Intervals

Almost every interval problem starts with **sort by start** (or by end) and then sweeps left to right.

!!! quip "Commentary"
    Intervals: the only place where "overlapping commitments" is a solvable condition.

---

## Signals

- Input is `[start, end]` pairs: meetings, bookings, ranges
- "Merge overlapping", "insert", "minimum rooms", "remove fewest to make non-overlapping"
- "Maximum number of overlapping at any time"
- "Free time across schedules"

## Mental model

Two intervals `[a, b]` and `[c, d]` **overlap** iff `a <= d && c <= b` (adjust to `<` if touching endpoints don't count).

| Question | Sort by | Then |
|---|---|---|
| Merge / insert | **start** | Extend the last merged interval while overlapping |
| Max non-overlapping (activity selection) / min removals | **end** | Greedy: take the one that ends earliest |
| Min meeting rooms / max overlap | start (+ heap of end times) | Or a sweep line over +1/−1 events |

---

## Templates

### 1. Merge intervals

```java
public int[][] merge(int[][] intervals) {
    Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
    List<int[]> res = new ArrayList<>();
    for (int[] cur : intervals) {
        if (res.isEmpty() || res.get(res.size() - 1)[1] < cur[0]) res.add(cur);   // no overlap
        else res.get(res.size() - 1)[1] = Math.max(res.get(res.size() - 1)[1], cur[1]);
    }
    return res.toArray(new int[0][]);
}
```

### 2. Insert interval (already sorted, no overlaps)

```java
public int[][] insert(int[][] intervals, int[] nw) {
    List<int[]> res = new ArrayList<>();
    int i = 0, n = intervals.length;
    while (i < n && intervals[i][1] < nw[0]) res.add(intervals[i++]);        // entirely before
    while (i < n && intervals[i][0] <= nw[1]) {                              // overlapping
        nw[0] = Math.min(nw[0], intervals[i][0]);
        nw[1] = Math.max(nw[1], intervals[i][1]);
        i++;
    }
    res.add(nw);
    while (i < n) res.add(intervals[i++]);                                    // entirely after
    return res.toArray(new int[0][]);
}
```

### 3. Min removals for non-overlapping (greedy by end)

```java
public int eraseOverlapIntervals(int[][] intervals) {
    Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));
    int kept = 0, lastEnd = Integer.MIN_VALUE;
    for (int[] in : intervals) {
        if (in[0] >= lastEnd) { kept++; lastEnd = in[1]; }   // take the earliest-ending one
    }
    return intervals.length - kept;
}
```

**Why sort by end?** Picking the interval that finishes first leaves the most room for the rest. This is the classic exchange-argument greedy.

### 4. Meeting rooms II: min-heap of end times

```java
public int minMeetingRooms(int[][] intervals) {
    Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
    PriorityQueue<Integer> ends = new PriorityQueue<>();
    for (int[] in : intervals) {
        if (!ends.isEmpty() && ends.peek() <= in[0]) ends.poll();   // reuse a freed room
        ends.offer(in[1]);
    }
    return ends.size();
}
```

### 5. Sweep line (max overlap)

```java
// Same answer as meeting rooms, without a heap
public int maxOverlap(int[][] intervals) {
    TreeMap<Integer, Integer> delta = new TreeMap<>();
    for (int[] in : intervals) {
        delta.merge(in[0], 1, Integer::sum);
        delta.merge(in[1], -1, Integer::sum);   // end is exclusive
    }
    int cur = 0, best = 0;
    for (int d : delta.values()) { cur += d; best = Math.max(best, cur); }
    return best;
}
```

The TreeMap version handles **online** bookings too (*My Calendar II/III*).

---

## Traps

!!! warning "Trap"
    - Are endpoints inclusive? `[1,2]` and `[2,3]`: overlapping or touching? **Ask.**
    - Sorting with `a[0] - b[0]` can overflow for large coordinates.
    - When merging, use `Math.max` for the end. A later interval can be fully inside the previous one.

---

## Problem ladder

### 🟢 Warm-up
- [Meeting Rooms](https://leetcode.com/problems/meeting-rooms/) (premium; idea: sort, then check neighbors)
- [Summary Ranges](https://leetcode.com/problems/summary-ranges/)

### 🟡 Core
- [Merge Intervals](https://leetcode.com/problems/merge-intervals/)
- [Insert Interval](https://leetcode.com/problems/insert-interval/)
- [Non-overlapping Intervals](https://leetcode.com/problems/non-overlapping-intervals/)
- [Minimum Number of Arrows to Burst Balloons](https://leetcode.com/problems/minimum-number-of-arrows-to-burst-balloons/)
- [Meeting Rooms II](https://leetcode.com/problems/meeting-rooms-ii/) (premium; practice anyway, it's very common)
- [Interval List Intersections](https://leetcode.com/problems/interval-list-intersections/)
- [My Calendar I](https://leetcode.com/problems/my-calendar-i/)
- [Car Pooling](https://leetcode.com/problems/car-pooling/)

### 🔴 Stretch
- [Employee Free Time](https://leetcode.com/problems/employee-free-time/) (premium)
- [Minimum Interval to Include Each Query](https://leetcode.com/problems/minimum-interval-to-include-each-query/)
- [My Calendar III](https://leetcode.com/problems/my-calendar-iii/)
- [The Skyline Problem](https://leetcode.com/problems/the-skyline-problem/)
- [Data Stream as Disjoint Intervals](https://leetcode.com/problems/data-stream-as-disjoint-intervals/)

!!! quip "Before you go"
    Sort by start, merge if the next one starts before the current one ends. If only double-booked weekends merged that cleanly.
