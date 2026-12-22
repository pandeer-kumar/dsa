# Stack & Monotonic Stack

---

!!! quip "Commentary"
    Stacks are the bouncers of data structures: whoever arrived last leaves first. No exceptions. No guest list.

## Signals

**Plain stack:**
- Matching pairs: brackets, tags
- "Most recent unmatched thing"
- Evaluate expressions, decode nested strings `3[a2[c]]`
- Simplify paths, undo operations
- Iterative DFS

**Monotonic stack:**
- "**Next greater / smaller** element"
- "How many days until warmer", "stock span"
- "Largest rectangle in histogram", "maximal rectangle"
- "Sum of subarray minimums" (contribution technique)
- "Remove k digits to make the smallest number"

## Mental model

> **Monotonic stack:** keep the stack sorted (increasing or decreasing). When a new element **breaks** the order, pop. *The element that pops each item is that item's answer* (its next greater/smaller element).

Each element is pushed and popped at most once, so it's O(n) total.

| You want | Keep the stack | Pop while |
|---|---|---|
| Next **greater** | decreasing | `nums[top] < nums[i]` |
| Next **smaller** | increasing | `nums[top] > nums[i]` |

---

## Templates

### 1. Valid parentheses

```java
public boolean isValid(String s) {
    Deque<Character> st = new ArrayDeque<>();
    for (char c : s.toCharArray()) {
        if (c == '(') st.push(')');
        else if (c == '[') st.push(']');
        else if (c == '{') st.push('}');
        else if (st.isEmpty() || st.pop() != c) return false;
    }
    return st.isEmpty();
}
```

### 2. Next greater element (store indices!)

```java
public int[] nextGreater(int[] nums) {
    int n = nums.length;
    int[] res = new int[n];
    Arrays.fill(res, -1);
    Deque<Integer> st = new ArrayDeque<>();      // indices, values decreasing
    for (int i = 0; i < n; i++) {
        while (!st.isEmpty() && nums[st.peek()] < nums[i]) {
            res[st.pop()] = nums[i];             // i is the next greater for the popped index
        }
        st.push(i);
    }
    return res;
}
// Circular array: loop i from 0 to 2n-1 and use i % n
```

### 3. Daily temperatures (distance to next greater)

```java
public int[] dailyTemperatures(int[] t) {
    int[] res = new int[t.length];
    Deque<Integer> st = new ArrayDeque<>();
    for (int i = 0; i < t.length; i++) {
        while (!st.isEmpty() && t[st.peek()] < t[i]) {
            int j = st.pop();
            res[j] = i - j;
        }
        st.push(i);
    }
    return res;
}
```

### 4. Largest rectangle in histogram

```java
public int largestRectangleArea(int[] h) {
    Deque<Integer> st = new ArrayDeque<>();      // increasing heights
    int best = 0, n = h.length;
    for (int i = 0; i <= n; i++) {
        int cur = (i == n) ? 0 : h[i];           // sentinel 0 flushes the stack
        while (!st.isEmpty() && h[st.peek()] > cur) {
            int height = h[st.pop()];
            int left = st.isEmpty() ? -1 : st.peek();  // previous smaller
            best = Math.max(best, height * (i - left - 1)); // i is next smaller
        }
        st.push(i);
    }
    return best;
}
```

The popped bar is the **shortest** bar of the rectangle. It extends from (previous smaller + 1) to (next smaller − 1).

### 5. Decode string with two stacks

```java
public String decodeString(String s) {
    Deque<Integer> counts = new ArrayDeque<>();
    Deque<StringBuilder> strs = new ArrayDeque<>();
    StringBuilder cur = new StringBuilder();
    int k = 0;
    for (char c : s.toCharArray()) {
        if (Character.isDigit(c)) k = k * 10 + (c - '0');
        else if (c == '[') { counts.push(k); strs.push(cur); cur = new StringBuilder(); k = 0; }
        else if (c == ']') {
            StringBuilder prev = strs.pop();
            int times = counts.pop();
            for (int i = 0; i < times; i++) prev.append(cur);
            cur = prev;
        } else cur.append(c);
    }
    return cur.toString();
}
```

### 6. Min stack (O(1) getMin)

```java
class MinStack {
    private final Deque<int[]> st = new ArrayDeque<>();  // {value, minSoFar}
    public void push(int x) { st.push(new int[]{x, st.isEmpty() ? x : Math.min(x, st.peek()[1])}); }
    public void pop() { st.pop(); }
    public int top() { return st.peek()[0]; }
    public int getMin() { return st.peek()[1]; }
}
```

---

## Worked example: Sum of Subarray Minimums (contribution technique)

> Sum of `min(subarray)` over all subarrays. n ≤ 3·10⁴, so enumerating all O(n²) subarrays is too slow.

**Flip the question:** instead of "for each subarray, what's its min?", ask "**for each element, in how many subarrays is it the min?**" If `left[i]` is the distance to the previous smaller element and `right[i]` is the distance to the next smaller-or-equal element, then `nums[i]` is the min of `left[i] * right[i]` subarrays.

```java
public int sumSubarrayMins(int[] arr) {
    final int MOD = 1_000_000_007;
    int n = arr.length;
    int[] left = new int[n], right = new int[n];
    Deque<Integer> st = new ArrayDeque<>();
    for (int i = 0; i < n; i++) {                       // previous STRICTLY smaller
        while (!st.isEmpty() && arr[st.peek()] >= arr[i]) st.pop();
        left[i] = st.isEmpty() ? i + 1 : i - st.peek();
        st.push(i);
    }
    st.clear();
    for (int i = n - 1; i >= 0; i--) {                  // next smaller-or-equal
        while (!st.isEmpty() && arr[st.peek()] > arr[i]) st.pop();
        right[i] = st.isEmpty() ? n - i : st.peek() - i;
        st.push(i);
    }
    long sum = 0;
    for (int i = 0; i < n; i++) sum = (sum + (long) arr[i] * left[i] * right[i]) % MOD;
    return (int) sum;
}
```

The strict/non-strict asymmetry (`>=` on one side, `>` on the other) prevents double counting when values repeat. Interviewers love asking about this.

---

## Traps

!!! warning "Trap"
    - Push **indices**, not values, whenever you need distances or widths.
    - `Stack<Integer>` is legacy; use `ArrayDeque`.
    - Check `isEmpty()` before `peek()`/`pop()`.
    - Duplicates in monotonic stack problems: decide strict vs non-strict deliberately.

---

## Problem ladder

### 🟢 Warm-up
- [Valid Parentheses](https://leetcode.com/problems/valid-parentheses/)
- [Baseball Game](https://leetcode.com/problems/baseball-game/)
- [Next Greater Element I](https://leetcode.com/problems/next-greater-element-i/)
- [Remove All Adjacent Duplicates In String](https://leetcode.com/problems/remove-all-adjacent-duplicates-in-string/)

### 🟡 Core
- [Min Stack](https://leetcode.com/problems/min-stack/)
- [Evaluate Reverse Polish Notation](https://leetcode.com/problems/evaluate-reverse-polish-notation/)
- [Daily Temperatures](https://leetcode.com/problems/daily-temperatures/)
- [Next Greater Element II](https://leetcode.com/problems/next-greater-element-ii/)
- [Online Stock Span](https://leetcode.com/problems/online-stock-span/)
- [Decode String](https://leetcode.com/problems/decode-string/)
- [Simplify Path](https://leetcode.com/problems/simplify-path/)
- [Asteroid Collision](https://leetcode.com/problems/asteroid-collision/)
- [Remove K Digits](https://leetcode.com/problems/remove-k-digits/)
- [Car Fleet](https://leetcode.com/problems/car-fleet/)

### 🔴 Stretch
- [Largest Rectangle in Histogram](https://leetcode.com/problems/largest-rectangle-in-histogram/)
- [Maximal Rectangle](https://leetcode.com/problems/maximal-rectangle/)
- [Sum of Subarray Minimums](https://leetcode.com/problems/sum-of-subarray-minimums/)
- [Basic Calculator](https://leetcode.com/problems/basic-calculator/)
- [Basic Calculator II](https://leetcode.com/problems/basic-calculator-ii/)
- [Trapping Rain Water](https://leetcode.com/problems/trapping-rain-water/): solve it with a stack this time

!!! quip "Before you go"
    The monotonic stack in one sentence: "If you're shorter than the newcomer, you're out." Put it on a T-shirt.
