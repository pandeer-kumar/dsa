# Arrays & Hashing

The most common first step in interviews: **trade space for time** with a HashMap or HashSet.

!!! quip "Commentary"
    Hashing turns any problem into "have I seen this before?", which is also how most of us walk into parties.

---

## Signals

- The brute force has a nested loop where the inner loop **searches** for something
- "Find a pair / complement / duplicate"
- "Group by some property" (anagrams, same pattern)
- "Count frequencies", "most common", "first unique"
- "Check whether X exists in O(1)"

## Mental model

> **"What do I need to remember about the elements I've already seen?"**
> Store exactly that in a HashMap (`value → index`, `value → count`, `key → group`) so each later element can query it in O(1).

---

## Templates

### 1. Seen-set: complement lookup

```java
// Two Sum: indices of two numbers adding to target
public int[] twoSum(int[] nums, int target) {
    Map<Integer, Integer> indexOf = new HashMap<>();   // value → index
    for (int i = 0; i < nums.length; i++) {
        int need = target - nums[i];
        if (indexOf.containsKey(need)) return new int[]{indexOf.get(need), i};
        indexOf.put(nums[i], i);       // put AFTER checking: don't pair with yourself
    }
    return new int[0];
}
```

### 2. Frequency count

```java
int[] freq = new int[26];                       // lowercase letters
for (char c : s.toCharArray()) freq[c - 'a']++;

Map<Integer, Integer> count = new HashMap<>();  // general values
for (int x : nums) count.merge(x, 1, Integer::sum);
```

### 3. Group by canonical key

```java
// Group Anagrams
public List<List<String>> groupAnagrams(String[] strs) {
    Map<String, List<String>> groups = new HashMap<>();
    for (String s : strs) {
        char[] c = s.toCharArray();
        Arrays.sort(c);
        groups.computeIfAbsent(new String(c), k -> new ArrayList<>()).add(s);
    }
    return new ArrayList<>(groups.values());
}
```

The general trick: **design a key** such that "same group" ⟺ "same key". Sorted string, frequency array as a string, the difference sequence (for "shifted strings"), `(row, col)` normalized for shapes, and so on.

### 4. Longest consecutive run with a set (O(n) without sorting)

```java
public int longestConsecutive(int[] nums) {
    Set<Integer> set = new HashSet<>();
    for (int x : nums) set.add(x);
    int best = 0;
    for (int x : set) {
        if (set.contains(x - 1)) continue;      // only start counting at the run's beginning
        int len = 1;
        while (set.contains(x + len)) len++;
        best = Math.max(best, len);
    }
    return best;
}
```

Why O(n): each number is visited by the inner `while` at most once, because only run starts trigger it.

### 5. In-place index marking (O(1) extra space)

When values are in `1..n`, the array itself can be your hash table. Mark `nums[v-1]` as negative to record "seen v".

```java
// Find All Numbers Disappeared in an Array
public List<Integer> findDisappearedNumbers(int[] nums) {
    for (int x : nums) {
        int i = Math.abs(x) - 1;
        if (nums[i] > 0) nums[i] = -nums[i];
    }
    List<Integer> res = new ArrayList<>();
    for (int i = 0; i < nums.length; i++) if (nums[i] > 0) res.add(i + 1);
    return res;
}
```

### 6. Product except self (prefix × suffix)

```java
public int[] productExceptSelf(int[] nums) {
    int n = nums.length;
    int[] res = new int[n];
    res[0] = 1;
    for (int i = 1; i < n; i++) res[i] = res[i - 1] * nums[i - 1];   // prefix products
    int suffix = 1;
    for (int i = n - 1; i >= 0; i--) { res[i] *= suffix; suffix *= nums[i]; }
    return res;
}
```

---

## Worked example: reading "Two Sum" with the framework

1. **Restate:** return the indices of two different elements that sum to target. Exactly one answer.
2. **Constraints:** n ≤ 10⁴. Even O(n²) passes, but the interviewer wants O(n).
3. **Brute:** every pair, O(n²).
4. **Repeated work:** for each `i`, the inner loop *searches* for `target - nums[i]`. Searching is what a HashMap is for.
5. **Optimized:** one pass. Check for the complement, then store the current element. O(n) time, O(n) space.
6. **Follow-up they'll ask:** *"What if the array is sorted?"* → Two pointers, O(1) space. *"What if it's a stream with many queries?"* → a design question, see [Design](design.md).

---

## Traps

!!! warning "Trap"
    - Compare `Integer` values from maps with `.equals()`, not `==` (see [Gotchas](../java/gotchas.md)).
    - In Two Sum, insert **after** checking, or `[3, 3]` with target 6 pairs index 0 with itself.
    - `HashMap` is O(1) *average*. If the interviewer asks about the worst case: O(n) per operation with adversarial collisions (Java 8+ degrades to O(log n) because of treeified buckets).
    - Using a `HashMap<Character, Integer>` when an `int[26]` would do is slower and wordier.

---

## Problem ladder

### 🟢 Warm-up
- [Two Sum](https://leetcode.com/problems/two-sum/)
- [Contains Duplicate](https://leetcode.com/problems/contains-duplicate/)
- [Valid Anagram](https://leetcode.com/problems/valid-anagram/)
- [Ransom Note](https://leetcode.com/problems/ransom-note/)
- [Isomorphic Strings](https://leetcode.com/problems/isomorphic-strings/)
- [Find All Numbers Disappeared in an Array](https://leetcode.com/problems/find-all-numbers-disappeared-in-an-array/)

### 🟡 Core
- [Group Anagrams](https://leetcode.com/problems/group-anagrams/)
- [Top K Frequent Elements](https://leetcode.com/problems/top-k-frequent-elements/)
- [Product of Array Except Self](https://leetcode.com/problems/product-of-array-except-self/)
- [Valid Sudoku](https://leetcode.com/problems/valid-sudoku/)
- [Longest Consecutive Sequence](https://leetcode.com/problems/longest-consecutive-sequence/)
- [Encode and Decode Strings](https://leetcode.com/problems/encode-and-decode-strings/) (premium; practice length-prefix encoding anyway)
- [Subarray Sum Equals K](https://leetcode.com/problems/subarray-sum-equals-k/)
- [Insert Delete GetRandom O(1)](https://leetcode.com/problems/insert-delete-getrandom-o1/)
- [Brick Wall](https://leetcode.com/problems/brick-wall/)

### 🔴 Stretch
- [First Missing Positive](https://leetcode.com/problems/first-missing-positive/)
- [Longest Duplicate Substring](https://leetcode.com/problems/longest-duplicate-substring/): rolling hash + binary search
- [Max Points on a Line](https://leetcode.com/problems/max-points-on-a-line/): slope as a reduced fraction key

!!! quip "Before you go"
    When in doubt, HashMap. When still in doubt, HashMap of HashMaps. When the interviewer frowns, maybe sort instead.
