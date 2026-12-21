# 2 · Two Pointers

Two indices that move toward each other, or in the same direction, so that one O(n) pass replaces a nested loop. The skill to learn: **prove that each pointer move throws away only candidates that can't be the answer.**

Theory and templates: [Two Pointers pattern](../patterns/two-pointers.md)

<span data-sheet-page></span>

---

### 1. Valid Palindrome

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="tp:valid-palindrome" disabled> Done</label>
[LeetCode 125 ↗](https://leetcode.com/problems/valid-palindrome/) <span class="tag">🟢 Easy</span> <span class="tag">converging pointers</span>
</div>

**Problem.** Ignoring case and every non-alphanumeric character, does `s` read the same forwards and backwards?

**Example.** `"A man, a plan, a canal: Panama"` → `true`

??? question "Hint 1"
    Building a cleaned copy works but uses O(n) space. Can you compare in place?

??? question "Hint 2"
    Put `l` at the start and `r` at the end. Skip characters that aren't letters or digits, then compare lower-cased characters.

??? tip "Approach"
    Converging pointers. Inner `while` loops skip junk (always guard them with `l < r`). Compare with `Character.toLowerCase`. Mismatch → `false`.

??? success "Java solution · O(n) time · O(1) space"
    ```java title="ValidPalindrome.java"
    class Solution {
        public boolean isPalindrome(String s) {
            int l = 0, r = s.length() - 1;
            while (l < r) {
                while (l < r && !Character.isLetterOrDigit(s.charAt(l))) l++;
                while (l < r && !Character.isLetterOrDigit(s.charAt(r))) r--;
                if (Character.toLowerCase(s.charAt(l)) != Character.toLowerCase(s.charAt(r))) return false;
                l++; r--;
            }
            return true;
        }
    }
    ```

---

### 2. Two Sum II – Input Array Is Sorted

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="tp:two-sum-ii" disabled> Done</label>
[LeetCode 167 ↗](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/) <span class="tag">🟡 Medium</span> <span class="tag">converging pointers</span>
</div>

**Problem.** `numbers` is sorted ascending. Return the **1-indexed** positions of the two numbers that add to `target`, using O(1) extra space.

**Example.** `[2,7,11,15], target 9` → `[1,2]`

??? question "Hint 1"
    Start with the smallest and largest. If their sum is too big, which of the two can never be part of the answer?

??? question "Hint 2"
    Too big → the right number is too big even with the smallest partner, so drop it (`r--`). Too small → drop the left one (`l++`).

??? tip "Approach"
    Every step eliminates one element **for good**, which is why one pass suffices. This "safe discard" argument is the heart of every two-pointer proof: say it out loud in the interview.

??? success "Java solution · O(n) time · O(1) space"
    ```java title="TwoSumII.java"
    class Solution {
        public int[] twoSum(int[] numbers, int target) {
            int l = 0, r = numbers.length - 1;
            while (l < r) {
                int sum = numbers[l] + numbers[r];
                if (sum == target) return new int[]{l + 1, r + 1};
                if (sum < target) l++; else r--;
            }
            return new int[0];
        }
    }
    ```

---

### 3. 3Sum

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="tp:3sum" disabled> Done</label>
[LeetCode 15 ↗](https://leetcode.com/problems/3sum/) <span class="tag">🟡 Medium</span> <span class="tag">sort + fix one + two pointers</span>
</div>

**Problem.** Return all **unique** triplets `[a, b, c]` from `nums` with `a + b + c = 0`.

**Example.** `[-1,0,1,2,-1,-4]` → `[[-1,-1,2],[-1,0,1]]`

??? question "Hint 1"
    Fix the first number `nums[i]`. Now you need two numbers summing to `-nums[i]`, which is Two Sum II if the array is sorted.

??? question "Hint 2"
    Duplicates: after sorting, skip an anchor `i` equal to the previous anchor, and after recording a triplet, move `l` past equal values.

??? tip "Approach"
    Sort (O(n log n)), then for each anchor run the converging two-pointer scan (O(n)) → O(n²) overall, which is optimal enough for interviews.

    Pruning: once `nums[i] > 0`, no triplet can sum to zero, so break.

??? success "Java solution · O(n²) time · O(1) extra space"
    ```java title="ThreeSum.java"
    class Solution {
        public List<List<Integer>> threeSum(int[] nums) {
            Arrays.sort(nums);
            List<List<Integer>> res = new ArrayList<>();
            for (int i = 0; i < nums.length - 2; i++) {
                if (nums[i] > 0) break;
                if (i > 0 && nums[i] == nums[i - 1]) continue;      // skip duplicate anchors
                int l = i + 1, r = nums.length - 1;
                while (l < r) {
                    int sum = nums[i] + nums[l] + nums[r];
                    if (sum < 0) l++;
                    else if (sum > 0) r--;
                    else {
                        res.add(List.of(nums[i], nums[l], nums[r]));
                        l++; r--;
                        while (l < r && nums[l] == nums[l - 1]) l++; // skip duplicate l
                    }
                }
            }
            return res;
        }
    }
    ```

**Follow-up they ask:** 4Sum / kSum → recurse: fix one number and call (k-1)-Sum on the rest, bottoming out at Two Sum II. Use `long` for the sum to avoid overflow.

---

### 4. Container With Most Water

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="tp:container-water" disabled> Done</label>
[LeetCode 11 ↗](https://leetcode.com/problems/container-with-most-water/) <span class="tag">🟡 Medium</span> <span class="tag">greedy squeeze</span>
</div>

**Problem.** `height[i]` is a vertical line at `x = i`. Choose two lines that hold the most water: `min(h[l], h[r]) * (r - l)`.

**Example.** `[1,8,6,2,5,4,8,3,7]` → `49`

??? question "Hint 1"
    Start with the widest container (`l = 0`, `r = n - 1`). Moving either pointer inward makes it narrower, so the only hope is a taller wall.

??? question "Hint 2"
    Which wall limits the water? Moving the **taller** one can never help, because the height stays capped by the shorter one.

??? tip "Approach"
    Always move the shorter wall. Proof: every container that keeps the shorter wall and moves the other one inward is narrower and no taller, so all of them are worse than the current one. You can discard the shorter wall.

??? success "Java solution · O(n) time · O(1) space"
    ```java title="ContainerWithMostWater.java"
    class Solution {
        public int maxArea(int[] height) {
            int l = 0, r = height.length - 1, best = 0;
            while (l < r) {
                best = Math.max(best, Math.min(height[l], height[r]) * (r - l));
                if (height[l] < height[r]) l++; else r--;
            }
            return best;
        }
    }
    ```

---

### 5. Move Zeroes

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="tp:move-zeroes" disabled> Done</label>
[LeetCode 283 ↗](https://leetcode.com/problems/move-zeroes/) <span class="tag">🟢 Easy</span> <span class="tag">read / write pointers</span>
</div>

**Problem.** Move all `0`s to the end in place, keeping the order of the non-zero elements.

**Example.** `[0,1,0,3,12]` → `[1,3,12,0,0]`

??? question "Hint 1"
    Use a `write` index for "where the next non-zero belongs" and a `read` index that scans everything.

??? question "Hint 2"
    Swap `nums[read]` into `nums[write]` whenever it's non-zero. Swapping (instead of copying) leaves the zeros behind automatically.

??? tip "Approach"
    The same-direction read/write template, also used in Remove Duplicates, Remove Element, and string compaction. Invariant: everything before `write` is the non-zero prefix, in original order.

??? success "Java solution · O(n) time · O(1) space"
    ```java title="MoveZeroes.java"
    class Solution {
        public void moveZeroes(int[] nums) {
            int write = 0;
            for (int read = 0; read < nums.length; read++) {
                if (nums[read] != 0) {
                    int t = nums[write]; nums[write] = nums[read]; nums[read] = t;
                    write++;
                }
            }
        }
    }
    ```

---

### 6. Sort Colors

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="tp:sort-colors" disabled> Done</label>
[LeetCode 75 ↗](https://leetcode.com/problems/sort-colors/) <span class="tag">🟡 Medium</span> <span class="tag">Dutch national flag</span>
</div>

**Problem.** Sort an array of `0`, `1`, `2` in place in one pass.

**Example.** `[2,0,2,1,1,0]` → `[0,0,1,1,2,2]`

??? question "Hint 1"
    Keep three regions: `[0, lo)` all 0s, `[lo, mid)` all 1s, `(hi, end]` all 2s. `[mid, hi]` is still unknown.

??? question "Hint 2"
    Look at `nums[mid]`: 0 → swap into the 0 region and advance both; 1 → just advance `mid`; 2 → swap with `hi` and shrink `hi`, but **don't** advance `mid` (the value you swapped in hasn't been checked).

??? tip "Approach"
    Three-way partitioning, the same idea as quicksort with many duplicates. The loop runs while `mid <= hi`.

??? success "Java solution · O(n) time · O(1) space"
    ```java title="SortColors.java"
    class Solution {
        public void sortColors(int[] nums) {
            int lo = 0, mid = 0, hi = nums.length - 1;
            while (mid <= hi) {
                if (nums[mid] == 0) swap(nums, lo++, mid++);
                else if (nums[mid] == 1) mid++;
                else swap(nums, mid, hi--);
            }
        }
        private void swap(int[] a, int i, int j) { int t = a[i]; a[i] = a[j]; a[j] = t; }
    }
    ```

---

### 7. Valid Palindrome II

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="tp:valid-palindrome-ii" disabled> Done</label>
[LeetCode 680 ↗](https://leetcode.com/problems/valid-palindrome-ii/) <span class="tag">🟢 Easy</span> <span class="tag">two pointers + one skip</span> <span class="tag">Meta favorite</span>
</div>

**Problem.** Can `s` become a palindrome after deleting **at most one** character?

**Example.** `"abca"` → `true` (delete `c`)

??? question "Hint 1"
    Compare from both ends as usual. Nothing changes until the first mismatch.

??? question "Hint 2"
    At the first mismatch you have exactly two choices: skip the left char or skip the right char. Check if either remaining range is a palindrome.

??? tip "Approach"
    Greedy matching until a mismatch, then branch once. Each branch is an O(n) check, so the total stays O(n). Meta often follows up with "at most **k** deletions" → that becomes DP (longest palindromic subsequence ≥ n − k).

??? success "Java solution · O(n) time · O(1) space"
    ```java title="ValidPalindromeII.java"
    class Solution {
        public boolean validPalindrome(String s) {
            int l = 0, r = s.length() - 1;
            while (l < r) {
                if (s.charAt(l) != s.charAt(r)) return isPal(s, l + 1, r) || isPal(s, l, r - 1);
                l++; r--;
            }
            return true;
        }
        private boolean isPal(String s, int l, int r) {
            while (l < r) if (s.charAt(l++) != s.charAt(r--)) return false;
            return true;
        }
    }
    ```

---

### 8. Next Permutation

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="tp:next-permutation" disabled> Done</label>
[LeetCode 31 ↗](https://leetcode.com/problems/next-permutation/) <span class="tag">🟡 Medium</span> <span class="tag">scan from right + reverse</span>
</div>

**Problem.** Rearrange `nums` into the next lexicographically greater permutation, in place. If it's the largest, wrap to the smallest (sorted ascending).

**Example.** `[1,2,3]` → `[1,3,2]` · `[3,2,1]` → `[1,2,3]` · `[1,3,2]` → `[2,1,3]`

??? question "Hint 1"
    Look from the right. A suffix that is **non-increasing** is already the largest arrangement of those numbers, so you have to change something to its left.

??? question "Hint 2"
    Find the first `i` from the right with `nums[i] < nums[i+1]`. Swap `nums[i]` with the smallest number in the suffix that is larger than it, then make the suffix as small as possible.

??? tip "Approach"
    1. Find pivot `i` (rightmost with `nums[i] < nums[i+1]`). None → reverse the whole array.
    2. Find `j` = rightmost index with `nums[j] > nums[i]`, and swap them.
    3. Reverse the suffix after `i` (it's non-increasing, so reversing sorts it ascending).

??? success "Java solution · O(n) time · O(1) space"
    ```java title="NextPermutation.java"
    class Solution {
        public void nextPermutation(int[] nums) {
            int i = nums.length - 2;
            while (i >= 0 && nums[i] >= nums[i + 1]) i--;
            if (i >= 0) {
                int j = nums.length - 1;
                while (nums[j] <= nums[i]) j--;
                swap(nums, i, j);
            }
            for (int l = i + 1, r = nums.length - 1; l < r; l++, r--) swap(nums, l, r);
        }
        private void swap(int[] a, int i, int j) { int t = a[i]; a[i] = a[j]; a[j] = t; }
    }
    ```

---

### 9. Trapping Rain Water

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="tp:trapping-rain-water" disabled> Done</label>
[LeetCode 42 ↗](https://leetcode.com/problems/trapping-rain-water/) <span class="tag">🔴 Hard</span> <span class="tag">two pointers with running max</span>
</div>

**Problem.** Given bar heights, how much rain water is trapped?

**Example.** `[0,1,0,2,1,0,1,3,2,1,2,1]` → `6`

??? question "Hint 1"
    Water above bar `i` = `min(highest bar to its left, highest bar to its right) - height[i]`. Prefix-max and suffix-max arrays give an O(n)-space solution.

??? question "Hint 2"
    If `leftMax < rightMax`, the water at the left pointer depends only on `leftMax`, whatever lies in the middle. So you can settle that position now.

??? tip "Approach"
    Move the pointer on the lower side. Its water level is fully determined by its own side's max, because the other side is known to have something at least as tall. Add `max - height` and step inward.

    Know all three versions: prefix/suffix arrays (easiest to explain), two pointers (O(1) space), and monotonic stack (fills water layer by layer).

??? success "Java solution · O(n) time · O(1) space"
    ```java title="TrappingRainWater.java"
    class Solution {
        public int trap(int[] height) {
            int l = 0, r = height.length - 1, leftMax = 0, rightMax = 0, water = 0;
            while (l < r) {
                if (height[l] < height[r]) {
                    leftMax = Math.max(leftMax, height[l]);
                    water += leftMax - height[l++];
                } else {
                    rightMax = Math.max(rightMax, height[r]);
                    water += rightMax - height[r--];
                }
            }
            return water;
        }
    }
    ```

---

**Next:** [3 · Sliding Window](03-sliding-window.md)
