import java.util.*;
import static java.util.Arrays.asList;

/** Round 2 problems: arrays & hashing, two pointers, sliding window, prefix sums, stack. */
class TestRound2A {
    static void run() {
        // ---- arrays & hashing ----
        int[] m1 = {1, 2, 3, 0, 0, 0}; new MergeSortedArray().merge(m1, 3, new int[]{2, 5, 6}, 3);
        T.eq(m1, new int[]{1, 2, 2, 3, 5, 6}, "mergeSorted");
        int[] m2 = {0}; new MergeSortedArray().merge(m2, 0, new int[]{1}, 1);
        T.eq(m2, new int[]{1}, "mergeSorted empty1");
        T.eq(new LongestCommonPrefix().longestCommonPrefix(new String[]{"flower", "flow", "flight"}), "fl", "lcp");
        T.eq(new LongestCommonPrefix().longestCommonPrefix(new String[]{"dog", "racecar", "car"}), "", "lcp none");
        T.eq(new LongestCommonPrefix().longestCommonPrefix(new String[]{"ab", "a"}), "a", "lcp short");
        T.eq(new IsomorphicStrings().isIsomorphic("egg", "add"), true, "iso");
        T.eq(new IsomorphicStrings().isIsomorphic("foo", "bar"), false, "iso no");
        T.eq(new IsomorphicStrings().isIsomorphic("badc", "baba"), false, "iso reverse");
        int[] rot = {1, 2, 3, 4, 5, 6, 7}; new RotateArray().rotate(rot, 3);
        T.eq(rot, new int[]{5, 6, 7, 1, 2, 3, 4}, "rotate");
        int[] rot2 = {1, 2}; new RotateArray().rotate(rot2, 5);
        T.eq(rot2, new int[]{2, 1}, "rotate k>n");
        T.eq(T.sorted(new FindAllDuplicates().findDuplicates(new int[]{4, 3, 2, 7, 8, 2, 3, 1})), asList(2, 3), "findDups");
        T.eq(T.sorted(new MajorityElementII().majorityElement(new int[]{3, 2, 3})), asList(3), "maj2");
        T.eq(T.sorted(new MajorityElementII().majorityElement(new int[]{1, 2})), asList(1, 2), "maj2 both");
        T.eq(T.sorted(new MajorityElementII().majorityElement(new int[]{1, 1, 1, 3, 3, 2, 2, 2})), asList(1, 2), "maj2 two");
        T.eq(new MajorityElementII().majorityElement(new int[]{1, 0, 1, 0, 2, 3}), asList(), "maj2 none");
        T.eq(new CustomSortString().customSortString("cba", "abcd"), "cbad", "customSort");
        T.eq(new SparseVector(new int[]{1, 0, 0, 2, 3}).dotProduct(new SparseVector(new int[]{0, 3, 0, 4, 0})), 8, "sparse");
        T.eq(new SparseVector(new int[]{0, 1, 0, 0, 0}).dotProduct(new SparseVector(new int[]{0, 0, 0, 0, 2})), 0, "sparse 0");
        T.eq(new BrickWall().leastBricks(asList(asList(1, 2, 2, 1), asList(3, 1, 2), asList(1, 3, 2), asList(2, 4), asList(3, 1, 2), asList(1, 3, 1, 1))), 2, "brick");
        T.eq(new BrickWall().leastBricks(asList(asList(1), asList(1), asList(1))), 3, "brick single");

        // ---- two pointers ----
        int[] rd = {0, 0, 1, 1, 1, 2, 2, 3, 3, 4};
        int k = new RemoveDuplicatesSorted().removeDuplicates(rd);
        T.eq(Arrays.copyOf(rd, k), new int[]{0, 1, 2, 3, 4}, "removeDup");
        T.eq(new SquaresSortedArray().sortedSquares(new int[]{-4, -1, 0, 3, 10}), new int[]{0, 1, 9, 16, 100}, "squares");
        T.eq(new SquaresSortedArray().sortedSquares(new int[]{-7, -3, 2, 3, 11}), new int[]{4, 9, 9, 49, 121}, "squares 2");
        T.eq(new IsSubsequence().isSubsequence("abc", "ahbgdc"), true, "isSubseq");
        T.eq(new IsSubsequence().isSubsequence("axc", "ahbgdc"), false, "isSubseq no");
        T.eq(new IsSubsequence().isSubsequence("", "x"), true, "isSubseq empty");
        T.eq(new ValidWordAbbreviation().validWordAbbreviation("internationalization", "i12iz4n"), true, "abbr");
        T.eq(new ValidWordAbbreviation().validWordAbbreviation("apple", "a2e"), false, "abbr no");
        T.eq(new ValidWordAbbreviation().validWordAbbreviation("a", "01"), false, "abbr zero");
        T.eq(new ValidWordAbbreviation().validWordAbbreviation("hi", "3"), false, "abbr overshoot");
        T.eq(new ThreeSumClosest().threeSumClosest(new int[]{-1, 2, 1, -4}, 1), 2, "3sumClosest");
        T.eq(new ThreeSumClosest().threeSumClosest(new int[]{0, 0, 0}, 1), 0, "3sumClosest zeros");
        T.eq(T.norm(new FourSum().fourSum(new int[]{1, 0, -1, 0, -2, 2}, 0)),
             T.norm(asList(asList(-2, -1, 1, 2), asList(-2, 0, 0, 2), asList(-1, 0, 0, 1))), "4sum");
        T.eq(new FourSum().fourSum(new int[]{2, 2, 2, 2, 2}, 8).size(), 1, "4sum dups");
        T.eq(new FourSum().fourSum(new int[]{1000000000, 1000000000, 1000000000, 1000000000}, -294967296).size(), 0, "4sum overflow");
        T.eq(new BoatsToSavePeople().numRescueBoats(new int[]{3, 2, 2, 1}, 3), 3, "boats");
        T.eq(new BoatsToSavePeople().numRescueBoats(new int[]{3, 5, 3, 4}, 5), 4, "boats 2");

        // ---- sliding window ----
        T.eq(new MinSizeSubarraySum().minSubArrayLen(7, new int[]{2, 3, 1, 2, 4, 3}), 2, "minSize");
        T.eq(new MinSizeSubarraySum().minSubArrayLen(11, new int[]{1, 1, 1, 1}), 0, "minSize none");
        T.eq(new FindAllAnagrams().findAnagrams("cbaebabacd", "abc"), asList(0, 6), "anagrams");
        T.eq(new FindAllAnagrams().findAnagrams("abab", "ab"), asList(0, 1, 2), "anagrams 2");
        T.eq(new FindAllAnagrams().findAnagrams("a", "ab"), asList(), "anagrams short");
        T.eq(new FruitIntoBaskets().totalFruit(new int[]{1, 2, 3, 2, 2}), 4, "fruit");
        T.eq(new FruitIntoBaskets().totalFruit(new int[]{3, 3, 3, 1, 2, 1, 1, 2, 3, 3, 4}), 5, "fruit 2");
        T.eq(new LongestOnesDeleteOne().longestSubarray(new int[]{0, 1, 1, 1, 0, 1, 1, 0, 1}), 5, "ones delete");
        T.eq(new LongestOnesDeleteOne().longestSubarray(new int[]{1, 1, 1}), 2, "ones all");
        T.eq(new ShortestSubarraySumK().shortestSubarray(new int[]{2, -1, 2}, 3), 3, "shortestK");
        T.eq(new ShortestSubarraySumK().shortestSubarray(new int[]{1, 2}, 4), -1, "shortestK none");
        T.eq(new ShortestSubarraySumK().shortestSubarray(new int[]{84, -37, 32, 40, 95}, 167), 3, "shortestK neg");

        // ---- prefix sums ----
        T.eq(new FindPivotIndex().pivotIndex(new int[]{1, 7, 3, 6, 5, 6}), 3, "pivot");
        T.eq(new FindPivotIndex().pivotIndex(new int[]{1, 2, 3}), -1, "pivot none");
        T.eq(new FindPivotIndex().pivotIndex(new int[]{2, 1, -1}), 0, "pivot zero");
        T.eq(new MaxSizeSubarraySumK().maxSubArrayLen(new int[]{1, -1, 5, -2, 3}, 3), 4, "maxSizeK");
        T.eq(new MaxSizeSubarraySumK().maxSubArrayLen(new int[]{-2, -1, 2, 1}, 1), 2, "maxSizeK 2");
        T.eq(new SubarraySumsDivisibleK().subarraysDivByK(new int[]{4, 5, 0, -2, -3, 1}, 5), 7, "divK");
        T.eq(new SubarraySumsDivisibleK().subarraysDivByK(new int[]{-1, 2, 9}, 2), 2, "divK neg");
        T.eq(new NiceSubarrays().numberOfSubarrays(new int[]{1, 1, 2, 1, 1}, 3), 2, "nice");
        T.eq(new NiceSubarrays().numberOfSubarrays(new int[]{2, 2, 2, 1, 2, 2, 1, 2, 2, 2}, 2), 16, "nice 2");
        T.eq(new CorporateFlightBookings().corpFlightBookings(new int[][]{{1, 2, 10}, {2, 3, 20}, {2, 5, 25}}, 5),
             new int[]{10, 55, 45, 25, 25}, "flights");

        // ---- stack ----
        T.eq(new NextGreaterElementI().nextGreaterElement(new int[]{4, 1, 2}, new int[]{1, 3, 4, 2}), new int[]{-1, 3, -1}, "nge1");
        T.eq(new NextGreaterElementII().nextGreaterElements(new int[]{1, 2, 1}), new int[]{2, -1, 2}, "nge2");
        T.eq(new NextGreaterElementII().nextGreaterElements(new int[]{1, 2, 3, 4, 3}), new int[]{2, 3, 4, -1, 4}, "nge2 b");
        StockSpanner sp = new StockSpanner();
        int[] spans = new int[7]; int[] prices = {100, 80, 60, 70, 60, 75, 85};
        for (int i = 0; i < 7; i++) spans[i] = sp.next(prices[i]);
        T.eq(spans, new int[]{1, 1, 1, 2, 1, 4, 6}, "stockSpan");
        T.eq(new RemoveKDigits().removeKdigits("1432219", 3), "1219", "removeK");
        T.eq(new RemoveKDigits().removeKdigits("10200", 1), "200", "removeK zeros");
        T.eq(new RemoveKDigits().removeKdigits("10", 2), "0", "removeK all");
        T.eq(new RemoveKDigits().removeKdigits("112", 1), "11", "removeK tail");
        T.eq(new SimplifyPath().simplifyPath("/a/./b/../../c/"), "/c", "path");
        T.eq(new SimplifyPath().simplifyPath("/../"), "/", "path root");
        T.eq(new SimplifyPath().simplifyPath("/home//foo/"), "/home/foo", "path slashes");
        T.eq(new SimplifyPath().simplifyPath("/.../a/../b"), "/.../b", "path dots");
        T.eq(new ExclusiveTime().exclusiveTime(2, asList("0:start:0", "1:start:2", "1:end:5", "0:end:6")), new int[]{3, 4}, "exclusive");
        T.eq(new ExclusiveTime().exclusiveTime(1, asList("0:start:0", "0:start:2", "0:end:5", "0:start:6", "0:end:6", "0:end:7")), new int[]{8}, "exclusive recursive");
        T.eq(new SumSubarrayMinimums().sumSubarrayMins(new int[]{3, 1, 2, 4}), 17, "sumMins");
        T.eq(new SumSubarrayMinimums().sumSubarrayMins(new int[]{11, 81, 94, 43, 3}), 444, "sumMins 2");
        T.eq(new SumSubarrayMinimums().sumSubarrayMins(new int[]{2, 2, 2}), 12, "sumMins dups");
        T.eq(new BasicCalculator().calculate("(1+(4+5+2)-3)+(6+8)"), 23, "calc");
        T.eq(new BasicCalculator().calculate(" 2-1 + 2 "), 3, "calc simple");
        T.eq(new BasicCalculator().calculate("-(2 + 3)"), -5, "calc unary");
        T.eq(new BasicCalculator().calculate("1-(     -2)"), 3, "calc nested unary");
    }
}
