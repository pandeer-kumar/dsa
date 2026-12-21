import java.util.*;
import static java.util.Arrays.asList;

class TestDP {
    static void run() {
        T.eq(new ClimbingStairs().climbStairs(2), 2, "stairs 2"); T.eq(new ClimbingStairs().climbStairs(5), 8, "stairs 5"); T.eq(new ClimbingStairs().climbStairs(1), 1, "stairs 1");
        T.eq(new MinCostStairs().minCostClimbingStairs(new int[]{10, 15, 20}), 15, "minCost");
        T.eq(new MinCostStairs().minCostClimbingStairs(new int[]{1, 100, 1, 1, 1, 100, 1, 1, 100, 1}), 6, "minCost 2");
        T.eq(new HouseRobber().rob(new int[]{2, 7, 9, 3, 1}), 12, "rob");
        T.eq(new HouseRobberII().rob(new int[]{2, 3, 2}), 3, "rob2"); T.eq(new HouseRobberII().rob(new int[]{1, 2, 3, 1}), 4, "rob2 b"); T.eq(new HouseRobberII().rob(new int[]{5}), 5, "rob2 one");
        T.eq(new DecodeWays().numDecodings("226"), 3, "decode"); T.eq(new DecodeWays().numDecodings("06"), 0, "decode 06");
        T.eq(new DecodeWays().numDecodings("10"), 1, "decode 10"); T.eq(new DecodeWays().numDecodings("2101"), 1, "decode 2101");
        T.eq(new CoinChange().coinChange(new int[]{1, 2, 5}, 11), 3, "coin"); T.eq(new CoinChange().coinChange(new int[]{2}, 3), -1, "coin none");
        T.eq(new CoinChange().coinChange(new int[]{1, 3, 4}, 6), 2, "coin greedy-fails"); T.eq(new CoinChange().coinChange(new int[]{1}, 0), 0, "coin 0");
        T.eq(new MaxProductSubarray().maxProduct(new int[]{2, 3, -2, 4}), 6, "maxProd"); T.eq(new MaxProductSubarray().maxProduct(new int[]{-2, 3, -4}), 24, "maxProd neg");
        T.eq(new MaxProductSubarray().maxProduct(new int[]{-2, 0, -1}), 0, "maxProd zero");
        T.eq(new WordBreak().wordBreak("leetcode", asList("leet", "code")), true, "wordBreak");
        T.eq(new WordBreak().wordBreak("catsandog", asList("cats", "dog", "sand", "and", "cat")), false, "wordBreak no");
        T.eq(new LongestIncreasingSubsequence().lengthOfLIS(new int[]{10, 9, 2, 5, 3, 7, 101, 18}), 4, "lis");
        T.eq(new LongestIncreasingSubsequence().lengthOfLIS(new int[]{7, 7, 7, 7}), 1, "lis same");
        T.eq(new PartitionEqualSubset().canPartition(new int[]{1, 5, 11, 5}), true, "partition");
        T.eq(new PartitionEqualSubset().canPartition(new int[]{1, 2, 3, 5}), false, "partition no");
        String lp = new LongestPalindromicSubstring().longestPalindrome("babad"); T.ok(lp.equals("bab") || lp.equals("aba"), "lps");
        T.eq(new LongestPalindromicSubstring().longestPalindrome("cbbd"), "bb", "lps even");
        T.eq(new PalindromicSubstrings().countSubstrings("aaa"), 6, "palCount"); T.eq(new PalindromicSubstrings().countSubstrings("abc"), 3, "palCount 2");

        T.eq(new UniquePaths().uniquePaths(3, 7), 28, "paths"); T.eq(new UniquePaths().uniquePaths(3, 2), 3, "paths 2"); T.eq(new UniquePaths().uniquePaths(1, 1), 1, "paths 1");
        T.eq(new LongestCommonSubsequence().longestCommonSubsequence("abcde", "ace"), 3, "lcs"); T.eq(new LongestCommonSubsequence().longestCommonSubsequence("abc", "def"), 0, "lcs 0");
        T.eq(new StockCooldown().maxProfit(new int[]{1, 2, 3, 0, 2}), 3, "cooldown"); T.eq(new StockCooldown().maxProfit(new int[]{1}), 0, "cooldown 1");
        T.eq(new CoinChangeII().change(5, new int[]{1, 2, 5}), 4, "coin2"); T.eq(new CoinChangeII().change(3, new int[]{2}), 0, "coin2 none");
        T.eq(new TargetSum().findTargetSumWays(new int[]{1, 1, 1, 1, 1}, 3), 5, "targetSum"); T.eq(new TargetSum().findTargetSumWays(new int[]{1}, 2), 0, "targetSum none");
        T.eq(new TargetSum().findTargetSumWays(new int[]{0, 0, 1}, 1), 4, "targetSum zeros"); T.eq(new TargetSum().findTargetSumWays(new int[]{1, 2}, -1), 1, "targetSum negative");
        T.eq(new InterleavingString().isInterleave("aabcc", "dbbca", "aadbbcbcac"), true, "interleave");
        T.eq(new InterleavingString().isInterleave("aabcc", "dbbca", "aadbbbaccc"), false, "interleave no");
        T.eq(new EditDistance().minDistance("horse", "ros"), 3, "edit"); T.eq(new EditDistance().minDistance("intention", "execution"), 5, "edit 2");
        T.eq(new LongestIncreasingPath().longestIncreasingPath(new int[][]{{9, 9, 4}, {6, 6, 8}, {2, 1, 1}}), 4, "lip");
        T.eq(new BurstBalloons().maxCoins(new int[]{3, 1, 5, 8}), 167, "balloons"); T.eq(new BurstBalloons().maxCoins(new int[]{1, 5}), 10, "balloons 2");
        T.eq(new RegexMatching().isMatch("aa", "a"), false, "regex"); T.eq(new RegexMatching().isMatch("aa", "a*"), true, "regex star");
        T.eq(new RegexMatching().isMatch("ab", ".*"), true, "regex dotstar"); T.eq(new RegexMatching().isMatch("aab", "c*a*b"), true, "regex c*a*b");
        T.eq(new RegexMatching().isMatch("mississippi", "mis*is*p*."), false, "regex miss");
    }
}
