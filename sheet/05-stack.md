# 5 · Stack & Monotonic Stack

Use a stack when the most recent unfinished thing has to be dealt with first: brackets, nested expressions, undo. A **monotonic** stack keeps elements in sorted order and answers "next greater / smaller element" for every index in O(n).

!!! quip "Commentary"
    The stack: last in, first out. Exactly like your to-do list, where the newest panic always gets handled first.

Theory and templates: [Stack pattern](../patterns/stack.md)

<span data-sheet-page></span>

!!! tip "Java"
    Use `Deque<Integer> st = new ArrayDeque<>()` with `push`/`pop`/`peek`. Avoid the legacy `Stack` class.

---

### 1. Valid Parentheses

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="st:valid-parentheses" disabled> Done</label>
[LeetCode 20 ↗](https://leetcode.com/problems/valid-parentheses/) <span class="tag">🟢 Easy</span> <span class="tag">matching stack</span>
</div>

**Problem.** Is a string of `()[]{}` correctly nested and closed?

**Example.** `"([]{})"` → `true` · `"(]"` → `false`

??? question "Hint 1"
    Each closing bracket must match the **most recent** unmatched opening bracket.

??? question "Hint 2"
    When you see an opener, push the closer you expect. When you see a closer, the top of the stack must equal it.

??? tip "Approach"
    Pushing the *expected* closer removes the need for a lookup map. At the end the stack must be empty (`"(("` is invalid).

??? success "Java solution · O(n) time · O(n) space"
    ```java title="ValidParentheses.java"
    class Solution {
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
    }
    ```

---

### 2. Min Stack

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="st:min-stack" disabled> Done</label>
[LeetCode 155 ↗](https://leetcode.com/problems/min-stack/) <span class="tag">🟡 Medium</span> <span class="tag">store state with each element</span>
</div>

**Problem.** A stack supporting `push`, `pop`, `top`, and `getMin`, all in O(1).

??? question "Hint 1"
    A single `min` variable breaks when you pop the minimum. What was the minimum before it was pushed?

??? question "Hint 2"
    Store, with each element, the minimum of the stack **at the time it was pushed**.

??? tip "Approach"
    Push pairs `{value, minSoFar}`. The top pair always holds the current min. The general lesson: when an operation needs a summary of "everything below", store that summary alongside each element.

??? success "Java solution · O(1) per operation"
    ```java title="MinStack.java"
    class MinStack {
        private final Deque<int[]> st = new ArrayDeque<>();   // {value, min at this level}
        public void push(int val) {
            int min = st.isEmpty() ? val : Math.min(val, st.peek()[1]);
            st.push(new int[]{val, min});
        }
        public void pop() { st.pop(); }
        public int top() { return st.peek()[0]; }
        public int getMin() { return st.peek()[1]; }
    }
    ```

---

### 3. Evaluate Reverse Polish Notation

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="st:eval-rpn" disabled> Done</label>
[LeetCode 150 ↗](https://leetcode.com/problems/evaluate-reverse-polish-notation/) <span class="tag">🟡 Medium</span> <span class="tag">operand stack</span>
</div>

**Problem.** Evaluate tokens in postfix notation (`+ - * /`, integer division truncating toward zero).

**Example.** `["2","1","+","3","*"]` → `9`

??? question "Hint 1"
    Numbers wait on a stack until an operator arrives.

??? question "Hint 2"
    Operator: pop `b` first, then `a`, and push `a op b`. The order matters for `-` and `/`.

??? tip "Approach"
    Postfix needs no precedence rules, because the order of tokens *is* the evaluation order. Java's `/` already truncates toward zero.

??? success "Java solution · O(n) time · O(n) space"
    ```java title="EvalRPN.java"
    class Solution {
        public int evalRPN(String[] tokens) {
            Deque<Integer> st = new ArrayDeque<>();
            for (String t : tokens) {
                switch (t) {
                    case "+" -> st.push(st.pop() + st.pop());
                    case "*" -> st.push(st.pop() * st.pop());
                    case "-" -> { int b = st.pop(), a = st.pop(); st.push(a - b); }
                    case "/" -> { int b = st.pop(), a = st.pop(); st.push(a / b); }
                    default -> st.push(Integer.parseInt(t));
                }
            }
            return st.pop();
        }
    }
    ```

---

### 4. Daily Temperatures

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="st:daily-temperatures" disabled> Done</label>
[LeetCode 739 ↗](https://leetcode.com/problems/daily-temperatures/) <span class="tag">🟡 Medium</span> <span class="tag">monotonic stack: next greater</span>
</div>

**Problem.** For each day, how many days until a warmer temperature? 0 if never.

**Example.** `[73,74,75,71,69,72,76,73]` → `[1,1,4,2,1,1,0,0]`

??? question "Hint 1"
    This is "next greater element" for every index. Brute force is O(n²).

??? question "Hint 2"
    Keep a stack of indices still **waiting** for a warmer day. Their temperatures are decreasing from bottom to top. Why?

??? tip "Approach"
    For each day `i`: while today is warmer than the day on top, pop it and set its answer to `i - popped`. Then push `i`. Each index is pushed and popped once → O(n).

    The waiting days are decreasing because a warmer day would have resolved the cooler ones below it.

??? success "Java solution · O(n) time · O(n) space"
    ```java title="DailyTemperatures.java"
    class Solution {
        public int[] dailyTemperatures(int[] t) {
            int[] ans = new int[t.length];
            Deque<Integer> waiting = new ArrayDeque<>();
            for (int i = 0; i < t.length; i++) {
                while (!waiting.isEmpty() && t[waiting.peek()] < t[i]) {
                    int j = waiting.pop();
                    ans[j] = i - j;
                }
                waiting.push(i);
            }
            return ans;
        }
    }
    ```

---

### 5. Car Fleet

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="st:car-fleet" disabled> Done</label>
[LeetCode 853 ↗](https://leetcode.com/problems/car-fleet/) <span class="tag">🟡 Medium</span> <span class="tag">sort + arrival times</span>
</div>

**Problem.** Cars drive toward `target` at different speeds, can't pass each other, and merge into fleets when they catch up. How many fleets arrive?

**Example.** `target = 12, position = [10,8,0,5,3], speed = [2,4,1,1,3]` → `3`

??? question "Hint 1"
    Compute each car's arrival time if it were alone: `(target - pos) / speed`.

??? question "Hint 2"
    Process cars from **closest to the target** backwards. A car that would arrive no later than the fleet ahead of it joins that fleet.

??? tip "Approach"
    Sort by position descending. Keep the arrival time of the current leading fleet. A car with a strictly larger time can't catch up, so it starts a new fleet. (This is a monotonic stack where you only need the top.)

??? success "Java solution · O(n log n) time · O(n) space"
    ```java title="CarFleet.java"
    class Solution {
        public int carFleet(int target, int[] position, int[] speed) {
            int n = position.length;
            Integer[] order = new Integer[n];
            for (int i = 0; i < n; i++) order[i] = i;
            Arrays.sort(order, (a, b) -> position[b] - position[a]);   // closest to target first
            int fleets = 0;
            double leadTime = 0;
            for (int i : order) {
                double time = (double) (target - position[i]) / speed[i];
                if (time > leadTime) { fleets++; leadTime = time; }
            }
            return fleets;
        }
    }
    ```

---

### 6. Decode String

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="st:decode-string" disabled> Done</label>
[LeetCode 394 ↗](https://leetcode.com/problems/decode-string/) <span class="tag">🟡 Medium</span> <span class="tag">stack of contexts</span>
</div>

**Problem.** Decode `k[encoded]` (repeat `k` times), with nesting.

**Example.** `"3[a2[c]]"` → `"accaccacc"`

??? question "Hint 1"
    When you see `[`, you're starting a new nested string, and you must remember the outer string and the repeat count.

??? question "Hint 2"
    Two stacks: counts and the outer `StringBuilder`s. On `]`, pop both and append `count × current` to the outer builder.

??? tip "Approach"
    Read numbers digit by digit (`k` can be multi-digit). `[` → push `(k, current)`, reset both. `]` → `current = outer + current × k`. Letters → append to `current`.

??? success "Java solution · O(output) time"
    ```java title="DecodeString.java"
    class Solution {
        public String decodeString(String s) {
            Deque<Integer> counts = new ArrayDeque<>();
            Deque<StringBuilder> outers = new ArrayDeque<>();
            StringBuilder cur = new StringBuilder();
            int k = 0;
            for (char c : s.toCharArray()) {
                if (Character.isDigit(c)) k = k * 10 + (c - '0');
                else if (c == '[') { counts.push(k); outers.push(cur); cur = new StringBuilder(); k = 0; }
                else if (c == ']') {
                    String inner = cur.toString().repeat(counts.pop());
                    cur = outers.pop().append(inner);
                } else cur.append(c);
            }
            return cur.toString();
        }
    }
    ```

---

### 7. Asteroid Collision

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="st:asteroid-collision" disabled> Done</label>
[LeetCode 735 ↗](https://leetcode.com/problems/asteroid-collision/) <span class="tag">🟡 Medium</span> <span class="tag">simulation stack</span>
</div>

**Problem.** Positive = moving right, negative = moving left. Colliding asteroids: the smaller one explodes; equal sizes both explode. Return the survivors.

**Example.** `[5,10,-5]` → `[5,10]` · `[8,-8]` → `[]`

??? question "Hint 1"
    A collision only happens when the top of the stack moves right (`> 0`) and the new one moves left (`< 0`).

??? question "Hint 2"
    The new left-mover may destroy several right-movers in a row, so loop.

??? tip "Approach"
    For each asteroid `a`: while it's alive, `a < 0`, and the top is `> 0`: if the top is smaller, pop it and continue; if equal, pop it and `a` dies; if bigger, `a` dies. If `a` survives, push it.

??? success "Java solution · O(n) time · O(n) space"
    ```java title="AsteroidCollision.java"
    class Solution {
        public int[] asteroidCollision(int[] asteroids) {
            Deque<Integer> st = new ArrayDeque<>();
            for (int a : asteroids) {
                boolean alive = true;
                while (alive && a < 0 && !st.isEmpty() && st.peek() > 0) {
                    if (st.peek() < -a) st.pop();                  // top explodes, keep checking
                    else { if (st.peek() == -a) st.pop(); alive = false; }
                }
                if (alive) st.push(a);
            }
            int[] res = new int[st.size()];
            for (int i = res.length - 1; i >= 0; i--) res[i] = st.pop();
            return res;
        }
    }
    ```

---

### 8. Minimum Remove to Make Valid Parentheses

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="st:min-remove-parens" disabled> Done</label>
[LeetCode 1249 ↗](https://leetcode.com/problems/minimum-remove-to-make-valid-parentheses/) <span class="tag">🟡 Medium</span> <span class="tag">index stack</span> <span class="tag">Meta favorite</span>
</div>

**Problem.** Remove the fewest parentheses so the string is valid. Letters stay. Return any valid result.

**Example.** `"lee(t(c)o)de)"` → `"lee(t(c)o)de"`

??? question "Hint 1"
    A `)` with no open `(` before it must go. A `(` that never gets closed must go.

??? question "Hint 2"
    Push the **indices** of `(` onto a stack. A `)` with an empty stack is marked for removal. After the scan, every index left on the stack is also removed.

??? tip "Approach"
    Two kinds of bad brackets, both found in one pass. Mark them in a `boolean[]`, then build the result skipping marked indices. (A counter-only version also works: left-to-right removes bad `)`, right-to-left removes bad `(`.)

??? success "Java solution · O(n) time · O(n) space"
    ```java title="MinRemoveParentheses.java"
    class Solution {
        public String minRemoveToMakeValid(String s) {
            boolean[] remove = new boolean[s.length()];
            Deque<Integer> open = new ArrayDeque<>();
            for (int i = 0; i < s.length(); i++) {
                char c = s.charAt(i);
                if (c == '(') open.push(i);
                else if (c == ')') { if (open.isEmpty()) remove[i] = true; else open.pop(); }
            }
            while (!open.isEmpty()) remove[open.pop()] = true;
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < s.length(); i++) if (!remove[i]) sb.append(s.charAt(i));
            return sb.toString();
        }
    }
    ```

---

### 9. Basic Calculator II

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="st:basic-calculator-ii" disabled> Done</label>
[LeetCode 227 ↗](https://leetcode.com/problems/basic-calculator-ii/) <span class="tag">🟡 Medium</span> <span class="tag">precedence with a stack</span> <span class="tag">Meta favorite</span>
</div>

**Problem.** Evaluate an expression with non-negative integers, `+ - * /`, and spaces (no parentheses). Integer division truncates toward zero.

**Example.** `" 3+5 / 2 "` → `5`

??? question "Hint 1"
    `*` and `/` bind tighter than `+` and `-`. Apply them immediately; delay the additions.

??? question "Hint 2"
    Keep the **previous operator**. When a number ends: `+` → push it, `-` → push its negative, `*`/`/` → pop, combine, push. Finally sum the stack.

??? tip "Approach"
    The stack holds terms that will be added at the end. You can even drop the stack: keep `result` (finished terms) and `last` (the term still being built) for O(1) space. That's a good follow-up to offer.

    With parentheses (Basic Calculator III, LeetCode 772), recurse on `(` with the same function.

??? success "Java solution · O(n) time · O(1) space"
    ```java title="BasicCalculatorII.java"
    class Solution {
        public int calculate(String s) {
            int result = 0, last = 0, num = 0;
            char op = '+';
            for (int i = 0; i <= s.length(); i++) {
                char c = i < s.length() ? s.charAt(i) : '+';      // sentinel flushes the last number
                if (c == ' ') continue;
                if (Character.isDigit(c)) { num = num * 10 + (c - '0'); continue; }
                switch (op) {
                    case '+' -> { result += last; last = num; }
                    case '-' -> { result += last; last = -num; }
                    case '*' -> last *= num;
                    case '/' -> last /= num;
                }
                op = c;
                num = 0;
            }
            return result + last;
        }
    }
    ```

---

### 10. Largest Rectangle in Histogram

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="st:largest-rectangle" disabled> Done</label>
[LeetCode 84 ↗](https://leetcode.com/problems/largest-rectangle-in-histogram/) <span class="tag">🔴 Hard</span> <span class="tag">monotonic stack: prev/next smaller</span>
</div>

**Problem.** Bars of width 1 with heights `h`. Return the area of the largest rectangle.

**Example.** `[2,1,5,6,2,3]` → `10` (bars 5 and 6, height 5)

??? question "Hint 1"
    Suppose bar `i` is the **shortest** bar in the rectangle. How far can the rectangle extend left and right?

??? question "Hint 2"
    Until the previous smaller bar and the next smaller bar. A stack of increasing heights finds both: when you pop a bar, the bar causing the pop is its next smaller, and the bar below it on the stack is its previous smaller.

??? tip "Approach"
    Iterate `i` from `0` to `n` (with height 0 at `n` as a sentinel to flush the stack). While `h[i] < h[top]`: pop `top`, height = `h[top]`, width = `i - (new top) - 1` (or `i` if the stack is empty). Track the max area.

    Builds directly into Maximal Rectangle (LeetCode 85): run this on each row's histogram of consecutive 1s.

??? success "Java solution · O(n) time · O(n) space"
    ```java title="LargestRectangle.java"
    class Solution {
        public int largestRectangleArea(int[] h) {
            Deque<Integer> st = new ArrayDeque<>();          // indices, heights increasing
            int best = 0, n = h.length;
            for (int i = 0; i <= n; i++) {
                int cur = (i == n) ? 0 : h[i];
                while (!st.isEmpty() && cur < h[st.peek()]) {
                    int height = h[st.pop()];
                    int width = st.isEmpty() ? i : i - st.peek() - 1;
                    best = Math.max(best, height * width);
                }
                st.push(i);
            }
            return best;
        }
    }
    ```


---

!!! quip "Meanwhile"
    A monotonic stack is just a stack with very strong opinions about who gets to stay.

## Round 2: more practice

The problems above are the core. These widen your coverage: more variants of the same patterns, and more company favorites. Do them after the core set, or when a company you're targeting asks them often (see the [Company Question Bank](company-bank.md)).

### 11. Next Greater Element I

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="st:next-greater-i" disabled> Done</label>
[LeetCode 496 ↗](https://leetcode.com/problems/next-greater-element-i/) <span class="tag">🟢 Easy</span> <span class="tag">monotonic stack + map</span>
</div>

**Problem.** `nums1` is a subset of `nums2` (distinct values). For each `x` in `nums1`, find the first greater element to the right of `x` **in `nums2`**, or `-1`.

**Example.** `nums1 = [4,1,2], nums2 = [1,3,4,2]` → `[-1,3,-1]`

??? question "Hint 1"
    Solve "next greater" for every element of `nums2` once, then just look up the answers.

??? question "Hint 2"
    Keep a decreasing stack. When a bigger value arrives, it's the answer for everything it pops.

??? tip "Approach"
    This is the base template for every monotonic-stack problem. Each element waits on the stack until something bigger shows up. Store the answers in a map `value → next greater`.

??? success "Java solution · O(n + m) time"
    ```java title="NextGreaterElementI.java"
    class Solution {
        public int[] nextGreaterElement(int[] nums1, int[] nums2) {
            Map<Integer, Integer> next = new HashMap<>();
            Deque<Integer> stack = new ArrayDeque<>();
            for (int x : nums2) {
                while (!stack.isEmpty() && stack.peek() < x) next.put(stack.pop(), x);
                stack.push(x);
            }
            int[] out = new int[nums1.length];
            for (int i = 0; i < nums1.length; i++) out[i] = next.getOrDefault(nums1[i], -1);
            return out;
        }
    }
    ```

---

### 12. Next Greater Element II

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="st:next-greater-ii" disabled> Done</label>
[LeetCode 503 ↗](https://leetcode.com/problems/next-greater-element-ii/) <span class="tag">🟡 Medium</span> <span class="tag">circular: loop twice</span>
</div>

**Problem.** Same, but the array is **circular** (after the last element comes the first). Duplicates are allowed.

**Example.** `[1,2,1]` → `[2,-1,2]`

??? question "Hint 1"
    How do you simulate wrap-around without copying the array?

??? question "Hint 2"
    Loop `i` from 0 to `2n − 1` and use `i % n`. Only push indices during the first pass.

??? tip "Approach"
    The stack holds **indices** (values can repeat). The second pass gives the elements left on the stack their chance to see the earlier part of the array. Anything still on the stack afterwards keeps `-1`.

??? success "Java solution · O(n) time"
    ```java title="NextGreaterElementII.java"
    class Solution {
        public int[] nextGreaterElements(int[] nums) {
            int n = nums.length;
            int[] out = new int[n];
            Arrays.fill(out, -1);
            Deque<Integer> stack = new ArrayDeque<>();
            for (int i = 0; i < 2 * n; i++) {
                int x = nums[i % n];
                while (!stack.isEmpty() && nums[stack.peek()] < x) out[stack.pop()] = x;
                if (i < n) stack.push(i);
            }
            return out;
        }
    }
    ```

---

### 13. Online Stock Span

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="st:online-stock-span" disabled> Done</label>
[LeetCode 901 ↗](https://leetcode.com/problems/online-stock-span/) <span class="tag">🟡 Medium</span> <span class="tag">stack of (price, span)</span>
</div>

**Problem.** `next(price)` returns how many consecutive days, ending today, had a price `≤` today's price.

**Example.** `100, 80, 60, 70, 60, 75, 85` → `1, 1, 1, 2, 1, 4, 6`

??? question "Hint 1"
    Once today's price is higher than an earlier day's, that earlier day can never stop a future span. Why?

??? question "Hint 2"
    Keep a decreasing stack of `(price, span)`. Pop the smaller-or-equal prices and add up their spans.

??? tip "Approach"
    Merging the popped spans into today's entry means each day is pushed and popped once: amortized O(1) per call. This is the "previous greater element" template in streaming form.

??? success "Java solution · amortized O(1) per call"
    ```java title="StockSpanner.java"
    class StockSpanner {
        private final Deque<int[]> stack = new ArrayDeque<>();   // {price, span}

        public int next(int price) {
            int span = 1;
            while (!stack.isEmpty() && stack.peek()[0] <= price) span += stack.pop()[1];
            stack.push(new int[]{price, span});
            return span;
        }
    }
    ```

---

### 14. Remove K Digits

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="st:remove-k-digits" disabled> Done</label>
[LeetCode 402 ↗](https://leetcode.com/problems/remove-k-digits/) <span class="tag">🟡 Medium</span> <span class="tag">greedy monotonic stack</span>
</div>

**Problem.** Remove `k` digits from the number string to make the smallest possible number. No leading zeros in the result (return `"0"` if it's empty).

**Example.** `"1432219", k = 3` → `"1219"` · `"10200", k = 1` → `"200"`

??? question "Hint 1"
    Which digit should go first? Look at the leftmost place where a digit is bigger than the one after it.

??? question "Hint 2"
    Keep an **increasing** stack. While the top is bigger than the incoming digit and `k > 0`, pop it (that's a removal).

??? tip "Approach"
    Higher places matter more, so removing a "peak" as far left as possible is the greedy optimum. Then: if `k` is still left over, cut from the end (the stack is increasing). Strip leading zeros. Return `"0"` if nothing's left.

??? success "Java solution · O(n) time"
    ```java title="RemoveKDigits.java"
    class Solution {
        public String removeKdigits(String num, int k) {
            StringBuilder st = new StringBuilder();
            for (char c : num.toCharArray()) {
                while (k > 0 && st.length() > 0 && st.charAt(st.length() - 1) > c) {
                    st.deleteCharAt(st.length() - 1);
                    k--;
                }
                st.append(c);
            }
            st.setLength(st.length() - k);
            int i = 0;
            while (i < st.length() - 1 && st.charAt(i) == '0') i++;
            String out = st.substring(i);
            return out.isEmpty() ? "0" : out;
        }
    }
    ```

---

### 15. Simplify Path

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="st:simplify-path" disabled> Done</label>
[LeetCode 71 ↗](https://leetcode.com/problems/simplify-path/) <span class="tag">🟡 Medium</span> <span class="tag">stack of directory names</span>
</div>

**Problem.** Simplify a Unix absolute path: resolve `.` and `..`, collapse multiple slashes, and drop any trailing slash.

**Example.** `"/a/./b/../../c/"` → `"/c"` · `"/../"` → `"/"` · `"/.../a"` → `"/.../a"`

??? question "Hint 1"
    Split on `/`. Which parts do you ignore, and which one undoes the previous part?

??? question "Hint 2"
    Ignore `""` and `"."`. `".."` pops (if possible). Everything else, including `"..."`, is a name to push.

??? tip "Approach"
    A deque used as a stack, then join with `/`. Edge cases interviewers check: `..` at the root stays at the root, and `...` is a valid name.

??? success "Java solution · O(n) time"
    ```java title="SimplifyPath.java"
    class Solution {
        public String simplifyPath(String path) {
            Deque<String> stack = new ArrayDeque<>();
            for (String part : path.split("/")) {
                if (part.isEmpty() || part.equals(".")) continue;
                if (part.equals("..")) { if (!stack.isEmpty()) stack.pollLast(); }
                else stack.addLast(part);
            }
            return "/" + String.join("/", stack);
        }
    }
    ```

---

### 16. Exclusive Time of Functions

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="st:exclusive-time" disabled> Done</label>
[LeetCode 636 ↗](https://leetcode.com/problems/exclusive-time-of-functions/) <span class="tag">🟡 Medium</span> <span class="tag">call stack simulation</span> <span class="tag">Meta favorite</span>
</div>

**Problem.** A single-threaded CPU runs `n` functions. Logs look like `"id:start:ts"` or `"id:end:ts"`; an end timestamp is **inclusive** (it covers the whole unit). Return each function's exclusive time (excluding time spent in calls it made).

**Example.** `n = 2, ["0:start:0","1:start:2","1:end:5","0:end:6"]` → `[3,4]`

??? question "Hint 1"
    The running function is always on top of a stack. When a new one starts, the one below it pauses.

??? question "Hint 2"
    Keep `prev` = the start of the current time slice. On `start`, credit `ts − prev` to the top, then push. On `end`, credit `ts − prev + 1` to the top, pop, and set `prev = ts + 1`.

??? tip "Approach"
    The `+1` on end is the whole trick: an end at `ts` uses the unit `ts`, so the next slice starts at `ts + 1`. It's a common Meta question because the off-by-one catches people, so walk through the example out loud.

??? success "Java solution · O(logs) time"
    ```java title="ExclusiveTime.java"
    class Solution {
        public int[] exclusiveTime(int n, List<String> logs) {
            int[] res = new int[n];
            Deque<Integer> stack = new ArrayDeque<>();
            int prev = 0;
            for (String log : logs) {
                String[] p = log.split(":");
                int id = Integer.parseInt(p[0]), ts = Integer.parseInt(p[2]);
                if (p[1].equals("start")) {
                    if (!stack.isEmpty()) res[stack.peek()] += ts - prev;
                    stack.push(id);
                    prev = ts;
                } else {
                    res[stack.pop()] += ts - prev + 1;
                    prev = ts + 1;
                }
            }
            return res;
        }
    }
    ```

---

### 17. Sum of Subarray Minimums

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="st:sum-subarray-minimums" disabled> Done</label>
[LeetCode 907 ↗](https://leetcode.com/problems/sum-of-subarray-minimums/) <span class="tag">🟡 Medium</span> <span class="tag">contribution technique</span>
</div>

**Problem.** Return the sum of `min(subarray)` over every subarray, modulo 10⁹+7.

**Example.** `[3,1,2,4]` → `17`

??? question "Hint 1"
    Flip the question: for each element, in how many subarrays is it the minimum?

??? question "Hint 2"
    `left[i]` = how far it extends left before hitting a **smaller** element, and `right[i]` = the same to the right. It's the minimum of `left[i] × right[i]` subarrays.

??? tip "Approach"
    The **contribution technique**: answer = Σ `a[i] · left[i] · right[i]`. Get `left` and `right` with monotonic stacks. With duplicates, use `<` on one side and `≤` on the other so each subarray is counted exactly once. The same idea solves "sum of subarray ranges" and "largest rectangle".

??? success "Java solution · O(n) time"
    ```java title="SumSubarrayMinimums.java"
    class Solution {
        public int sumSubarrayMins(int[] arr) {
            int n = arr.length;
            long mod = 1_000_000_007L, total = 0;
            int[] left = new int[n], right = new int[n];
            Deque<Integer> st = new ArrayDeque<>();
            for (int i = 0; i < n; i++) {                     // previous strictly smaller
                while (!st.isEmpty() && arr[st.peek()] >= arr[i]) st.pop();
                left[i] = st.isEmpty() ? i + 1 : i - st.peek();
                st.push(i);
            }
            st.clear();
            for (int i = n - 1; i >= 0; i--) {                // next smaller-or-equal
                while (!st.isEmpty() && arr[st.peek()] > arr[i]) st.pop();
                right[i] = st.isEmpty() ? n - i : st.peek() - i;
                st.push(i);
            }
            for (int i = 0; i < n; i++) total = (total + (long) arr[i] * left[i] % mod * right[i]) % mod;
            return (int) total;
        }
    }
    ```

---

### 18. Basic Calculator

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="st:basic-calculator" disabled> Done</label>
[LeetCode 224 ↗](https://leetcode.com/problems/basic-calculator/) <span class="tag">🔴 Hard</span> <span class="tag">stack of (result, sign)</span>
</div>

**Problem.** Evaluate an expression with `+`, `-`, parentheses, spaces and unary minus. No `eval`.

**Example.** `"(1+(4+5+2)-3)+(6+8)"` → `23` · `"-(2 + 3)"` → `-5`

??? question "Hint 1"
    Without parentheses, keep a running `result` and the `sign` of the next number.

??? question "Hint 2"
    On `(`, push the current `result` and `sign`, then start fresh. On `)`, finish the inner value and combine: `result = pushedResult + pushedSign × inner`.

??? tip "Approach"
    A single pass. Parse multi-digit numbers. Unary minus works naturally: `-(` just sets `sign = -1` before the push. Compare it with [Basic Calculator II](#9-basic-calculator-ii) (`*` and `/`, no parentheses). Calculator III combines both with recursion.

??? success "Java solution · O(n) time"
    ```java title="BasicCalculator.java"
    class Solution {
        public int calculate(String s) {
            Deque<Integer> stack = new ArrayDeque<>();
            int result = 0, sign = 1, num = 0;
            for (char c : s.toCharArray()) {
                if (Character.isDigit(c)) num = num * 10 + (c - '0');
                else if (c == '+' || c == '-') {
                    result += sign * num;
                    num = 0;
                    sign = c == '+' ? 1 : -1;
                } else if (c == '(') {
                    stack.push(result);
                    stack.push(sign);
                    result = 0; sign = 1;
                } else if (c == ')') {
                    result += sign * num;
                    num = 0;
                    result = stack.pop() * result + stack.pop();
                }
            }
            return result + sign * num;
        }
    }
    ```

!!! quip "Before you go"
    If an interviewer says "maybe a stack?" out loud, they've basically handed you the answer. Accept the gift gracefully.

---

**Next:** [6 · Binary Search](06-binary-search.md)
