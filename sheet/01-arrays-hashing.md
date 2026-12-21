# 1 · Arrays & Hashing

The starting point for almost everything else. The tool you're learning is **"trade memory for time"**: a `HashMap`/`HashSet` turns a repeated O(n) scan into an O(1) lookup.

Theory and templates: [Arrays & Hashing pattern](../patterns/arrays-hashing.md) · [Java Collections](../java/collections.md)

<span data-sheet-page></span>

!!! focus "How to work each problem"
    Read the problem, then **close the hints** and try for 15 minutes (Easy) or 25 minutes (Medium). Stuck? Open **Hint 1**, try 5 more minutes, then **Hint 2**. Read the solution only after that. Then type it from memory and tick **Done**. Redo it in 3 days.

---

### 1. Contains Duplicate

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ah:contains-duplicate" disabled> Done</label>
[LeetCode 217 ↗](https://leetcode.com/problems/contains-duplicate/) <span class="tag">🟢 Easy</span> <span class="tag">HashSet</span>
</div>

**Problem.** Return `true` if any value appears at least twice in `nums`.

**Example.** `[1,2,3,1]` → `true` · `[1,2,3,4]` → `false`

??? question "Hint 1"
    The brute force compares every pair: O(n²). What would let you answer "have I seen this number before?" instantly?

??? question "Hint 2"
    `Set.add(x)` returns `false` when `x` was already in the set.

??? tip "Approach"
    Walk the array once and keep every number you've seen in a `HashSet`. The first time `add` fails, you've found a duplicate.

    Alternative: sort, then any duplicates are **adjacent**. O(n log n) time but O(1) extra space. Be ready to say both and pick based on whether memory or time matters.

??? success "Java solution · O(n) time · O(n) space"
    ```java title="ContainsDuplicate.java"
    class Solution {
        public boolean containsDuplicate(int[] nums) {
            Set<Integer> seen = new HashSet<>();
            for (int x : nums) {
                if (!seen.add(x)) return true;   // add() returns false if x was already there
            }
            return false;
        }
    }
    ```

---

### 2. Valid Anagram

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ah:valid-anagram" disabled> Done</label>
[LeetCode 242 ↗](https://leetcode.com/problems/valid-anagram/) <span class="tag">🟢 Easy</span> <span class="tag">counting</span>
</div>

**Problem.** Return `true` if `t` is a rearrangement of the letters of `s` (lowercase English letters).

**Example.** `s = "anagram", t = "nagaram"` → `true`

??? question "Hint 1"
    Two strings are anagrams exactly when every letter appears the same number of times in both.

??? question "Hint 2"
    Only 26 letters: an `int[26]` is a faster, simpler hash map. Add counts for `s`, subtract for `t`.

??? tip "Approach"
    If the lengths differ, return `false`. Otherwise count `+1` for each char of `s` and `-1` for each char of `t`. Every count must end at zero.

??? success "Java solution · O(n) time · O(1) space"
    ```java title="ValidAnagram.java"
    class Solution {
        public boolean isAnagram(String s, String t) {
            if (s.length() != t.length()) return false;
            int[] count = new int[26];
            for (int i = 0; i < s.length(); i++) {
                count[s.charAt(i) - 'a']++;
                count[t.charAt(i) - 'a']--;
            }
            for (int c : count) if (c != 0) return false;
            return true;
        }
    }
    ```

**Follow-up they ask:** "What if the input has Unicode?" Use a `HashMap<Integer, Integer>` over code points (`s.codePoints()`) instead of the array.

---

### 3. Two Sum

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ah:two-sum" disabled> Done</label>
[LeetCode 1 ↗](https://leetcode.com/problems/two-sum/) <span class="tag">🟢 Easy</span> <span class="tag">HashMap complement</span>
</div>

**Problem.** Return the indices of the two numbers in `nums` that add up to `target`. Exactly one answer exists; don't use the same element twice.

**Example.** `nums = [2,7,11,15], target = 9` → `[0,1]`

??? question "Hint 1"
    For each `x`, the partner you need is fixed: `target - x`. The question becomes "have I already seen `target - x`, and where?"

??? question "Hint 2"
    Map each value you've passed to its index. Check for the complement **before** inserting the current number, so an element can't pair with itself.

??? tip "Approach"
    One pass. For index `i`, look up `target - nums[i]` in the map. Found → return both indices. Not found → store `nums[i] → i` and continue.

    Why not sort + two pointers? Sorting loses the original indices (you'd need to carry them along). The map is simpler here.

??? success "Java solution · O(n) time · O(n) space"
    ```java title="TwoSum.java"
    class Solution {
        public int[] twoSum(int[] nums, int target) {
            Map<Integer, Integer> indexOf = new HashMap<>();
            for (int i = 0; i < nums.length; i++) {
                Integer j = indexOf.get(target - nums[i]);
                if (j != null) return new int[]{j, i};
                indexOf.put(nums[i], i);
            }
            return new int[0];
        }
    }
    ```

**Follow-up they ask:** "Count all pairs" or "return all unique pairs" → same complement idea, but count frequencies; see [3Sum](02-two-pointers.md#3-3sum) for the deduplication.

---

### 4. Group Anagrams

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ah:group-anagrams" disabled> Done</label>
[LeetCode 49 ↗](https://leetcode.com/problems/group-anagrams/) <span class="tag">🟡 Medium</span> <span class="tag">canonical key</span>
</div>

**Problem.** Group the strings that are anagrams of each other. Any order.

**Example.** `["eat","tea","tan","ate","nat","bat"]` → `[["bat"],["nat","tan"],["ate","eat","tea"]]`

??? question "Hint 1"
    If every anagram produced the **same key**, you could group by that key in a `HashMap<key, List<String>>`.

??? question "Hint 2"
    Two candidate keys: the sorted characters (`"aet"`), or the 26 letter counts written out as a string.

??? tip "Approach"
    This is the **canonical form** trick: map each item to a representative that's equal for all members of its group. Sorting each word costs O(k log k); the count key costs O(k), which matters for long words.

??? success "Java solution · O(n·k) time · O(n·k) space"
    ```java title="GroupAnagrams.java"
    class Solution {
        public List<List<String>> groupAnagrams(String[] strs) {
            Map<String, List<String>> groups = new HashMap<>();
            for (String s : strs) {
                int[] count = new int[26];
                for (char c : s.toCharArray()) count[c - 'a']++;
                String key = Arrays.toString(count);           // e.g. "[1, 0, 0, ...]"
                groups.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
            }
            return new ArrayList<>(groups.values());
        }
    }
    ```

---

### 5. Top K Frequent Elements

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ah:top-k-frequent" disabled> Done</label>
[LeetCode 347 ↗](https://leetcode.com/problems/top-k-frequent-elements/) <span class="tag">🟡 Medium</span> <span class="tag">bucket sort</span>
</div>

**Problem.** Return the `k` most frequent elements, in any order. The answer is unique.

**Example.** `nums = [1,1,1,2,2,3], k = 2` → `[1,2]`

??? question "Hint 1"
    First count frequencies with a map. Now you need the `k` largest counts: a heap of size `k` gives O(n log k).

??? question "Hint 2"
    A frequency is between 1 and `n`. Make an array of `n + 1` buckets where bucket `f` holds the numbers that appear `f` times, then read from the top.

??? tip "Approach"
    Count → bucket by frequency → walk buckets from high to low until you've collected `k` numbers. Linear time because the "sort" is over a bounded range (counting/bucket sort).

    Mention the heap version too: it's what you'd use for a **stream** where you can't bound the counts up front.

??? success "Java solution · O(n) time · O(n) space"
    ```java title="TopKFrequent.java"
    class Solution {
        public int[] topKFrequent(int[] nums, int k) {
            Map<Integer, Integer> freq = new HashMap<>();
            for (int x : nums) freq.merge(x, 1, Integer::sum);

            List<Integer>[] bucket = new List[nums.length + 1];
            for (var e : freq.entrySet()) {
                int f = e.getValue();
                if (bucket[f] == null) bucket[f] = new ArrayList<>();
                bucket[f].add(e.getKey());
            }
            int[] res = new int[k];
            int idx = 0;
            for (int f = nums.length; f >= 1 && idx < k; f--) {
                if (bucket[f] == null) continue;
                for (int x : bucket[f]) if (idx < k) res[idx++] = x;
            }
            return res;
        }
    }
    ```

---

### 6. Product of Array Except Self

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ah:product-except-self" disabled> Done</label>
[LeetCode 238 ↗](https://leetcode.com/problems/product-of-array-except-self/) <span class="tag">🟡 Medium</span> <span class="tag">prefix × suffix</span>
</div>

**Problem.** Return `answer[i]` = product of all elements except `nums[i]`, in O(n), **without division**.

**Example.** `[1,2,3,4]` → `[24,12,8,6]`

??? question "Hint 1"
    `answer[i]` = (product of everything left of `i`) × (product of everything right of `i`).

??? question "Hint 2"
    Fill `answer` with the left products in one pass, then sweep from the right with a running `suffix` product and multiply it in. No extra array needed.

??? tip "Approach"
    Pass 1 (left to right): `answer[i] = prefix`, then `prefix *= nums[i]`.
    Pass 2 (right to left): `answer[i] *= suffix`, then `suffix *= nums[i]`.

    Why no division? Zeros break it, and the interviewer wants to see the prefix/suffix idea, which comes back in Trapping Rain Water and many others.

??? success "Java solution · O(n) time · O(1) extra space"
    ```java title="ProductExceptSelf.java"
    class Solution {
        public int[] productExceptSelf(int[] nums) {
            int n = nums.length;
            int[] ans = new int[n];
            int prefix = 1;
            for (int i = 0; i < n; i++) { ans[i] = prefix; prefix *= nums[i]; }
            int suffix = 1;
            for (int i = n - 1; i >= 0; i--) { ans[i] *= suffix; suffix *= nums[i]; }
            return ans;
        }
    }
    ```

---

### 7. Valid Sudoku

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ah:valid-sudoku" disabled> Done</label>
[LeetCode 36 ↗](https://leetcode.com/problems/valid-sudoku/) <span class="tag">🟡 Medium</span> <span class="tag">sets per group</span>
</div>

**Problem.** A partially filled 9×9 board (`'.'` = empty) is valid if no digit repeats in any row, column, or 3×3 box. You don't need to solve it.

??? question "Hint 1"
    You need 27 "seen" sets: 9 rows, 9 columns, 9 boxes.

??? question "Hint 2"
    The box index of cell `(r, c)` is `(r / 3) * 3 + c / 3`.

??? tip "Approach"
    One pass over the 81 cells. For each digit, try to add it to its row set, column set, and box set; if any add fails, return `false`. Using `boolean[9][9]` arrays instead of sets keeps it fast and simple.

??? success "Java solution · O(81) time · O(81) space"
    ```java title="ValidSudoku.java"
    class Solution {
        public boolean isValidSudoku(char[][] board) {
            boolean[][] row = new boolean[9][9], col = new boolean[9][9], box = new boolean[9][9];
            for (int r = 0; r < 9; r++) {
                for (int c = 0; c < 9; c++) {
                    if (board[r][c] == '.') continue;
                    int d = board[r][c] - '1', b = (r / 3) * 3 + c / 3;
                    if (row[r][d] || col[c][d] || box[b][d]) return false;
                    row[r][d] = col[c][d] = box[b][d] = true;
                }
            }
            return true;
        }
    }
    ```

---

### 8. Encode and Decode Strings

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ah:encode-decode" disabled> Done</label>
[LeetCode 271 ↗](https://leetcode.com/problems/encode-and-decode-strings/) <span class="tag">🟡 Medium</span> <span class="tag">length-prefix framing</span>
</div>

**Problem.** Design `encode(List<String>) → String` and `decode(String) → List<String>` so that decode(encode(x)) == x for **any** strings, including ones containing your delimiter. (LeetCode Premium; the same problem is free as LintCode 659.)

??? question "Hint 1"
    Any single delimiter character can appear inside a string, so delimiters alone fail. How do network protocols know where a message ends?

??? question "Hint 2"
    Write each string's **length** first, then a separator, then the raw string: `4#abcd3#x#y`.

??? tip "Approach"
    Length-prefix framing: when decoding, read digits up to `#`, parse the length `L`, then take exactly the next `L` characters, whatever they are. The `#` inside a string is never mistaken for a separator because you never scan the payload.

    This is a real-world pattern (HTTP `Content-Length`, protobuf, Redis protocol). It's a favorite in practical rounds.

??? success "Java solution · O(total length) time"
    ```java title="Codec.java"
    class Codec {
        public String encode(List<String> strs) {
            StringBuilder sb = new StringBuilder();
            for (String s : strs) sb.append(s.length()).append('#').append(s);
            return sb.toString();
        }

        public List<String> decode(String s) {
            List<String> out = new ArrayList<>();
            int i = 0;
            while (i < s.length()) {
                int hash = s.indexOf('#', i);
                int len = Integer.parseInt(s.substring(i, hash));
                out.add(s.substring(hash + 1, hash + 1 + len));
                i = hash + 1 + len;
            }
            return out;
        }
    }
    ```

---

### 9. Longest Consecutive Sequence

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ah:longest-consecutive" disabled> Done</label>
[LeetCode 128 ↗](https://leetcode.com/problems/longest-consecutive-sequence/) <span class="tag">🟡 Medium</span> <span class="tag">HashSet, sequence starts</span>
</div>

**Problem.** Return the length of the longest run of consecutive integers (in value, not position). Must be O(n).

**Example.** `[100,4,200,1,3,2]` → `4` (the run 1,2,3,4)

??? question "Hint 1"
    Sorting gives O(n log n). For O(n), put everything in a `HashSet` so "is `x + 1` present?" is O(1).

??? question "Hint 2"
    Only start counting from numbers that **begin** a run: `x` where `x - 1` is not in the set.

??? tip "Approach"
    For each `x` with no `x - 1` in the set, walk `x, x+1, x+2, ...` while present. Each number is visited by at most one walk, so the total work is O(n) even though there's a loop inside a loop.

    Iterate over the **set**, not the array, so duplicates don't trigger repeated walks.

??? success "Java solution · O(n) time · O(n) space"
    ```java title="LongestConsecutive.java"
    class Solution {
        public int longestConsecutive(int[] nums) {
            Set<Integer> set = new HashSet<>();
            for (int x : nums) set.add(x);
            int best = 0;
            for (int x : set) {
                if (set.contains(x - 1)) continue;         // not the start of a run
                int len = 1;
                while (set.contains(x + len)) len++;
                best = Math.max(best, len);
            }
            return best;
        }
    }
    ```

---

### 10. Majority Element

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ah:majority-element" disabled> Done</label>
[LeetCode 169 ↗](https://leetcode.com/problems/majority-element/) <span class="tag">🟢 Easy</span> <span class="tag">Boyer-Moore voting</span>
</div>

**Problem.** Return the element that appears more than `n / 2` times (it always exists). Follow-up: O(1) space.

**Example.** `[2,2,1,1,1,2,2]` → `2`

??? question "Hint 1"
    A count map works in O(n) space. For O(1) space: if you cancel out pairs of *different* elements, what survives?

??? question "Hint 2"
    Keep a `candidate` and a `count`. Same as candidate → `count++`; different → `count--`; at zero, take the current element as the new candidate.

??? tip "Approach"
    Boyer-Moore voting. Each "different" element cancels one vote for the candidate. The majority has more votes than everything else combined, so it can't be fully cancelled and ends as the candidate.

    If a majority is **not** guaranteed, make a second pass to verify the candidate's count.

??? success "Java solution · O(n) time · O(1) space"
    ```java title="MajorityElement.java"
    class Solution {
        public int majorityElement(int[] nums) {
            int candidate = 0, count = 0;
            for (int x : nums) {
                if (count == 0) candidate = x;
                count += (x == candidate) ? 1 : -1;
            }
            return candidate;
        }
    }
    ```

---

### 11. First Missing Positive

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ah:first-missing-positive" disabled> Done</label>
[LeetCode 41 ↗](https://leetcode.com/problems/first-missing-positive/) <span class="tag">🔴 Hard</span> <span class="tag">index as hash (cyclic sort)</span>
</div>

**Problem.** Return the smallest positive integer not in `nums`, in O(n) time and O(1) extra space.

**Example.** `[3,4,-1,1]` → `2` · `[7,8,9]` → `1`

??? question "Hint 1"
    The answer is always in `1..n+1`. Values outside `1..n` can be ignored.

??? question "Hint 2"
    Use the array itself as the hash table: put value `v` at index `v - 1` by swapping.

??? tip "Approach"
    Cyclic sort: for each index, while `nums[i]` is in `1..n` and isn't already at its home `nums[i] - 1`, swap it home. Then the first index `i` with `nums[i] != i + 1` gives the answer `i + 1`; if all match, it's `n + 1`.

    Each swap puts one value in its final place, so there are at most `n` swaps in total: O(n).

??? success "Java solution · O(n) time · O(1) space"
    ```java title="FirstMissingPositive.java"
    class Solution {
        public int firstMissingPositive(int[] nums) {
            int n = nums.length;
            for (int i = 0; i < n; i++) {
                while (nums[i] > 0 && nums[i] <= n && nums[nums[i] - 1] != nums[i]) {
                    int home = nums[i] - 1;
                    int t = nums[home]; nums[home] = nums[i]; nums[i] = t;
                }
            }
            for (int i = 0; i < n; i++) if (nums[i] != i + 1) return i + 1;
            return n + 1;
        }
    }
    ```

---

**Next:** [2 · Two Pointers](02-two-pointers.md)
