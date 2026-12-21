import java.util.*;
import static java.util.Arrays.asList;

class TestTwoPointersWindow {
    static void run() {
        T.eq(new ValidPalindrome().isPalindrome("A man, a plan, a canal: Panama"), true, "pal");
        T.eq(new ValidPalindrome().isPalindrome("race a car"), false, "pal no");
        T.eq(new ValidPalindrome().isPalindrome(" "), true, "pal blank");
        T.eq(new TwoSumII().twoSum(new int[]{2, 7, 11, 15}, 9), new int[]{1, 2}, "twoSumII");
        T.eq(new TwoSumII().twoSum(new int[]{-1, 0}, -1), new int[]{1, 2}, "twoSumII neg");
        T.eq(T.norm(new ThreeSum().threeSum(new int[]{-1, 0, 1, 2, -1, -4})),
             T.norm(asList(asList(-1, -1, 2), asList(-1, 0, 1))), "3sum");
        T.eq(new ThreeSum().threeSum(new int[]{0, 0, 0, 0}).size(), 1, "3sum zeros");
        T.eq(new ContainerWithMostWater().maxArea(new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7}), 49, "container");
        int[] mz = {0, 1, 0, 3, 12}; new MoveZeroes().moveZeroes(mz);
        T.eq(mz, new int[]{1, 3, 12, 0, 0}, "moveZeroes");
        int[] sc = {2, 0, 2, 1, 1, 0}; new SortColors().sortColors(sc);
        T.eq(sc, new int[]{0, 0, 1, 1, 2, 2}, "sortColors");
        T.eq(new ValidPalindromeII().validPalindrome("abca"), true, "vp2");
        T.eq(new ValidPalindromeII().validPalindrome("abc"), false, "vp2 no");
        T.eq(new ValidPalindromeII().validPalindrome("cupuufuc"), false, "vp2 tricky");
        T.eq(new ValidPalindromeII().validPalindrome("ebcbbececabbacecbbcbe"), true, "vp2 branch");
        int[][] np = {{1, 2, 3}, {3, 2, 1}, {1, 1, 5}, {1, 3, 2}};
        int[][] npE = {{1, 3, 2}, {1, 2, 3}, {1, 5, 1}, {2, 1, 3}};
        for (int i = 0; i < np.length; i++) { new NextPermutation().nextPermutation(np[i]); T.eq(np[i], npE[i], "nextPerm " + i); }
        T.eq(new TrappingRainWater().trap(new int[]{0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1}), 6, "trap");
        T.eq(new TrappingRainWater().trap(new int[]{4, 2, 0, 3, 2, 5}), 9, "trap 2");

        T.eq(new BestTimeStock().maxProfit(new int[]{7, 1, 5, 3, 6, 4}), 5, "stock");
        T.eq(new BestTimeStock().maxProfit(new int[]{7, 6, 4, 3, 1}), 0, "stock 0");
        T.eq(new LongestSubstringNoRepeat().lengthOfLongestSubstring("abcabcbb"), 3, "lsnr");
        T.eq(new LongestSubstringNoRepeat().lengthOfLongestSubstring("abba"), 2, "lsnr abba");
        T.eq(new LongestSubstringNoRepeat().lengthOfLongestSubstring(""), 0, "lsnr empty");
        T.eq(new CharacterReplacement().characterReplacement("AABABBA", 1), 4, "charRepl");
        T.eq(new CharacterReplacement().characterReplacement("ABAB", 2), 4, "charRepl 2");
        T.eq(new PermutationInString().checkInclusion("ab", "eidbaooo"), true, "perm in str");
        T.eq(new PermutationInString().checkInclusion("ab", "eidboaoo"), false, "perm in str no");
        T.eq(new MaxConsecutiveOnesIII().longestOnes(new int[]{1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0}, 2), 6, "ones3");
        T.eq(new MinimumWindowSubstring().minWindow("ADOBECODEBANC", "ABC"), "BANC", "minWindow");
        T.eq(new MinimumWindowSubstring().minWindow("a", "aa"), "", "minWindow none");
        T.eq(new SlidingWindowMaximum().maxSlidingWindow(new int[]{1, 3, -1, -3, 5, 3, 6, 7}, 3), new int[]{3, 3, 5, 5, 6, 7}, "windowMax");
        T.eq(new SubarraysKDistinct().subarraysWithKDistinct(new int[]{1, 2, 1, 2, 3}, 2), 7, "kDistinct");
        T.eq(new SubarraysKDistinct().subarraysWithKDistinct(new int[]{1, 2, 1, 3, 4}, 3), 3, "kDistinct 2");
    }
}
