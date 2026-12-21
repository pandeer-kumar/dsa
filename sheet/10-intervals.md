# 10 · Intervals

Almost every interval problem starts the same way: **sort by start** (or by end, for greedy selection). After sorting, overlaps can only happen between neighbors. For "how many at the same time", use a sweep line of start/end events or a min-heap of end times.

Theory and templates: [Intervals pattern](../patterns/intervals.md)

<span data-sheet-page></span>

!!! tip "Two intervals `[a, b]` and `[c, d]` overlap if and only if `a <= d && c <= b`"
    Clarify with the interviewer whether touching endpoints (`b == c`) count as overlapping. It differs between problems.

---

### 1. Merge Intervals

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="iv:merge" disabled> Done</label>
[LeetCode 56 ↗](https://leetcode.com/problems/merge-intervals/) <span class="tag">🟡 Medium</span> <span class="tag">sort by start</span> <span class="tag">top-asked</span>
</div>

**Problem.** Merge all overlapping intervals.

**Example.** `[[1,3],[2,6],[8,10],[15,18]]` → `[[1,6],[8,10],[15,18]]`

??? question "Hint 1"
    After sorting by start, can interval 3 overlap interval 1 without also overlapping the merged result of 1 and 2?

??? question "Hint 2"
    Keep the last merged interval. If the next one starts at or before its end, extend the end; otherwise start a new merged interval.

??? tip "Approach"
    Sort, then one pass. Extend with `max(end, next.end)`, since a contained interval can end earlier.

??? success "Java solution · O(n log n) time"
    ```java title="MergeIntervals.java"
    class Solution {
        public int[][] merge(int[][] intervals) {
            Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
            List<int[]> res = new ArrayList<>();
            for (int[] in : intervals) {
                if (!res.isEmpty() && in[0] <= res.get(res.size() - 1)[1]) {
                    int[] last = res.get(res.size() - 1);
                    last[1] = Math.max(last[1], in[1]);
                } else res.add(new int[]{in[0], in[1]});
            }
            return res.toArray(new int[0][]);
        }
    }
    ```

---

### 2. Insert Interval

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="iv:insert" disabled> Done</label>
[LeetCode 57 ↗](https://leetcode.com/problems/insert-interval/) <span class="tag">🟡 Medium</span> <span class="tag">three phases</span>
</div>

**Problem.** Insert `newInterval` into a sorted, non-overlapping list, merging as needed.

**Example.** `[[1,3],[6,9]]` + `[2,5]` → `[[1,5],[6,9]]`

??? question "Hint 1"
    The intervals fall into three groups: entirely before the new one, overlapping it, entirely after it.

??? question "Hint 2"
    Copy the "before" group, fold all overlapping intervals into the new one (min start, max end), add it, then copy the rest.

??? tip "Approach"
    Three `while` loops over one index. O(n) because the input is already sorted.

??? success "Java solution · O(n) time"
    ```java title="InsertInterval.java"
    class Solution {
        public int[][] insert(int[][] intervals, int[] newInterval) {
            List<int[]> res = new ArrayList<>();
            int i = 0, n = intervals.length;
            int start = newInterval[0], end = newInterval[1];
            while (i < n && intervals[i][1] < start) res.add(intervals[i++]);
            while (i < n && intervals[i][0] <= end) {
                start = Math.min(start, intervals[i][0]);
                end = Math.max(end, intervals[i][1]);
                i++;
            }
            res.add(new int[]{start, end});
            while (i < n) res.add(intervals[i++]);
            return res.toArray(new int[0][]);
        }
    }
    ```

---

### 3. Non-overlapping Intervals

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="iv:non-overlapping" disabled> Done</label>
[LeetCode 435 ↗](https://leetcode.com/problems/non-overlapping-intervals/) <span class="tag">🟡 Medium</span> <span class="tag">greedy by end time</span>
</div>

**Problem.** Remove the fewest intervals so the rest don't overlap (touching is fine).

**Example.** `[[1,2],[2,3],[3,4],[1,3]]` → `1`

??? question "Hint 1"
    Equivalent: keep as many non-overlapping intervals as possible (activity selection).

??? question "Hint 2"
    Sort by **end**. Always keep the interval that finishes first, because it leaves the most room for the rest.

??? tip "Approach"
    Exchange argument: any optimal solution can swap its first interval for the earliest-ending one without losing anything. Count the kept intervals; answer = `n - kept`. The same code solves Minimum Number of Arrows to Burst Balloons.

??? success "Java solution · O(n log n) time"
    ```java title="NonOverlappingIntervals.java"
    class Solution {
        public int eraseOverlapIntervals(int[][] intervals) {
            Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));
            int kept = 0;
            long lastEnd = Long.MIN_VALUE;
            for (int[] in : intervals) {
                if (in[0] >= lastEnd) { kept++; lastEnd = in[1]; }
            }
            return intervals.length - kept;
        }
    }
    ```

---

### 4. Meeting Rooms

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="iv:meeting-rooms" disabled> Done</label>
[LeetCode 252 ↗](https://leetcode.com/problems/meeting-rooms/) <span class="tag">🟢 Easy</span> <span class="tag">sort + neighbor check</span>
</div>

**Problem.** Can one person attend all meetings? (Premium; free as LintCode 920.)

??? question "Hint 1"
    Sort by start time.

??? question "Hint 2"
    Then you only need to compare each meeting with the previous one.

??? tip "Approach"
    Any overlap after sorting shows up between neighbors: `meetings[i].start < meetings[i-1].end`.

??? success "Java solution · O(n log n) time"
    ```java title="MeetingRooms.java"
    class Solution {
        public boolean canAttendMeetings(int[][] intervals) {
            Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
            for (int i = 1; i < intervals.length; i++)
                if (intervals[i][0] < intervals[i - 1][1]) return false;
            return true;
        }
    }
    ```

---

### 5. Meeting Rooms II

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="iv:meeting-rooms-ii" disabled> Done</label>
[LeetCode 253 ↗](https://leetcode.com/problems/meeting-rooms-ii/) <span class="tag">🟡 Medium</span> <span class="tag">sweep line / heap of ends</span> <span class="tag">top-asked</span>
</div>

**Problem.** Minimum number of rooms needed for all meetings. (Premium; free as LintCode 919.)

**Example.** `[[0,30],[5,10],[15,20]]` → `2`

??? question "Hint 1"
    The answer is the maximum number of meetings happening at the same moment.

??? question "Hint 2"
    Sort start times and end times **separately**. Sweep: each start needs a room; each end that happens at or before the current start frees one.

??? tip "Approach"
    Two-pointer sweep over sorted starts and ends. Equivalent heap version: sort by start and keep a min-heap of end times; pop while the earliest end ≤ the current start. The heap size at the end is the answer.

    **Follow-up they ask:** "Which room does each meeting go to?" (LeetCode 2402, Meeting Rooms III) → two heaps: free rooms by id, busy rooms by end time.

??? success "Java solution · O(n log n) time"
    ```java title="MeetingRoomsII.java"
    class Solution {
        public int minMeetingRooms(int[][] intervals) {
            int n = intervals.length;
            int[] starts = new int[n], ends = new int[n];
            for (int i = 0; i < n; i++) { starts[i] = intervals[i][0]; ends[i] = intervals[i][1]; }
            Arrays.sort(starts);
            Arrays.sort(ends);
            int rooms = 0, best = 0, e = 0;
            for (int s : starts) {
                while (ends[e] <= s) { e++; rooms--; }       // meetings that ended free their rooms (start < end, so e stays in range)
                rooms++;
                best = Math.max(best, rooms);
            }
            return best;
        }
    }
    ```

---

### 6. Minimum Interval to Include Each Query

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="iv:min-interval-query" disabled> Done</label>
[LeetCode 1851 ↗](https://leetcode.com/problems/minimum-interval-to-include-each-query/) <span class="tag">🔴 Hard</span> <span class="tag">offline queries + heap</span>
</div>

**Problem.** For each query point `q`, return the size (`right - left + 1`) of the smallest interval containing `q`, or `-1`.

**Example.** `intervals = [[1,4],[2,4],[3,6],[4,4]], queries = [2,3,4,5]` → `[3,3,1,4]`

??? question "Hint 1"
    Answer queries in **sorted order** instead of input order (remember original indices). This is called processing queries *offline*.

??? question "Hint 2"
    Sweep queries from small to large. Add every interval whose left ≤ q to a min-heap keyed by size. Pop intervals whose right < q: they'll never contain a later query either.

??? tip "Approach"
    Sort intervals by left, sort query indices by value. Each interval is pushed and popped once → O((n + q) log n). Offline sorting + a heap is a reusable technique for many hard "for each query" problems.

??? success "Java solution · O((n + q) log n) time"
    ```java title="MinIntervalQuery.java"
    class Solution {
        public int[] minInterval(int[][] intervals, int[] queries) {
            Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
            Integer[] order = new Integer[queries.length];
            for (int i = 0; i < order.length; i++) order[i] = i;
            Arrays.sort(order, (a, b) -> Integer.compare(queries[a], queries[b]));
            PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0])); // {size, right}
            int[] res = new int[queries.length];
            int i = 0;
            for (int qi : order) {
                int q = queries[qi];
                while (i < intervals.length && intervals[i][0] <= q) {
                    pq.offer(new int[]{intervals[i][1] - intervals[i][0] + 1, intervals[i][1]});
                    i++;
                }
                while (!pq.isEmpty() && pq.peek()[1] < q) pq.poll();
                res[qi] = pq.isEmpty() ? -1 : pq.peek()[0];
            }
            return res;
        }
    }
    ```

---

**Next:** [11 · Backtracking](11-backtracking.md)
