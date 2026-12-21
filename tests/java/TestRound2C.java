import java.util.*;
import static java.util.Arrays.asList;

/** Round 2 problems: backtracking, graphs, advanced graphs, DP 1D, DP 2D, greedy. */
class TestRound2C {
    static void run() {
        // ---- backtracking ----
        T.eq(new Combinations().combine(4, 2), asList(asList(1, 2), asList(1, 3), asList(1, 4), asList(2, 3), asList(2, 4), asList(3, 4)), "combine");
        T.eq(new Combinations().combine(1, 1), asList(asList(1)), "combine 1");
        T.eq(T.norm(new PermutationsII().permuteUnique(new int[]{1, 1, 2})), T.norm(asList(asList(1, 1, 2), asList(1, 2, 1), asList(2, 1, 1))), "permII");
        T.eq(new PermutationsII().permuteUnique(new int[]{1, 2, 3}).size(), 6, "permII distinct");
        T.eq(new PermutationsII().permuteUnique(new int[]{2, 2, 1, 1}).size(), 6, "permII 2x2");
        T.eq(T.sorted(new RestoreIpAddresses().restoreIpAddresses("25525511135")), asList("255.255.11.135", "255.255.111.35"), "ip");
        T.eq(new RestoreIpAddresses().restoreIpAddresses("0000"), asList("0.0.0.0"), "ip zeros");
        T.eq(T.sorted(new RestoreIpAddresses().restoreIpAddresses("101023")), asList("1.0.10.23", "1.0.102.3", "10.1.0.23", "10.10.2.3", "101.0.2.3"), "ip 3");
        T.eq(T.sorted(new ExpressionAddOperators().addOperators("123", 6)), asList("1*2*3", "1+2+3"), "addOps");
        T.eq(T.sorted(new ExpressionAddOperators().addOperators("232", 8)), asList("2*3+2", "2+3*2"), "addOps 2");
        T.eq(T.sorted(new ExpressionAddOperators().addOperators("105", 5)), asList("1*0+5", "10-5"), "addOps zero");
        T.eq(new ExpressionAddOperators().addOperators("3456237490", 9191), asList(), "addOps none");
        char[][] board = {
            "53..7....".toCharArray(), "6..195...".toCharArray(), ".98....6.".toCharArray(),
            "8...6...3".toCharArray(), "4..8.3..1".toCharArray(), "7...2...6".toCharArray(),
            ".6....28.".toCharArray(), "...419..5".toCharArray(), "....8..79".toCharArray()};
        new SudokuSolver().solveSudoku(board);
        String[] solved = {"534678912", "672195348", "198342567", "859761423", "426853791", "713924856", "961537284", "287419635", "345286179"};
        boolean sOk = true;
        for (int r = 0; r < 9; r++) sOk &= new String(board[r]).equals(solved[r]);
        T.ok(sOk, "sudoku");

        // ---- graphs ----
        T.eq(new FloodFill().floodFill(new int[][]{{1, 1, 1}, {1, 1, 0}, {1, 0, 1}}, 1, 1, 2), new int[][]{{2, 2, 2}, {2, 2, 0}, {2, 0, 1}}, "flood");
        T.eq(new FloodFill().floodFill(new int[][]{{0, 0, 0}, {0, 0, 0}}, 0, 0, 0), new int[][]{{0, 0, 0}, {0, 0, 0}}, "flood same");
        T.eq(new ZeroOneMatrix().updateMatrix(new int[][]{{0, 0, 0}, {0, 1, 0}, {1, 1, 1}}), new int[][]{{0, 0, 0}, {0, 1, 0}, {1, 2, 1}}, "01matrix");
        T.eq(new IsGraphBipartite().isBipartite(new int[][]{{1, 3}, {0, 2}, {1, 3}, {0, 2}}), true, "bipartite");
        T.eq(new IsGraphBipartite().isBipartite(new int[][]{{1, 2, 3}, {0, 2}, {0, 1, 3}, {0, 2}}), false, "bipartite no");
        T.eq(new IsGraphBipartite().isBipartite(new int[][]{{}, {2}, {1}, {}}), true, "bipartite disconnected");
        T.eq(new OpenTheLock().openLock(new String[]{"0201", "0101", "0102", "1212", "2002"}, "0202"), 6, "lock");
        T.eq(new OpenTheLock().openLock(new String[]{"8888"}, "0009"), 1, "lock wrap");
        T.eq(new OpenTheLock().openLock(new String[]{"8887", "8889", "8878", "8898", "8788", "8988", "7888", "9888"}, "8888"), -1, "lock blocked");
        T.eq(new OpenTheLock().openLock(new String[]{"0000"}, "8888"), -1, "lock start dead");
        T.eq(new EventualSafeStates().eventualSafeNodes(new int[][]{{1, 2}, {2, 3}, {5}, {0}, {5}, {}, {}}), asList(2, 4, 5, 6), "safe");
        T.eq(new EventualSafeStates().eventualSafeNodes(new int[][]{{1, 2, 3, 4}, {1, 2}, {3, 4}, {0, 4}, {}}), asList(4), "safe 2");
        double[] div = new EvaluateDivision().calcEquation(asList(asList("a", "b"), asList("b", "c")), new double[]{2.0, 3.0},
            asList(asList("a", "c"), asList("b", "a"), asList("a", "e"), asList("a", "a"), asList("x", "x")));
        T.eq(div, new double[]{6.0, 0.5, -1.0, 1.0, -1.0}, "division");
        T.eq(new MakingLargeIsland().largestIsland(new int[][]{{1, 0}, {0, 1}}), 3, "largeIsland");
        T.eq(new MakingLargeIsland().largestIsland(new int[][]{{1, 1}, {1, 1}}), 4, "largeIsland full");
        T.eq(new MakingLargeIsland().largestIsland(new int[][]{{1, 1, 0}, {1, 0, 1}, {0, 1, 1}}), 7, "largeIsland dedupe ids");

        // ---- advanced graphs ----
        T.eq(new PathMinimumEffort().minimumEffortPath(new int[][]{{1, 2, 2}, {3, 8, 2}, {5, 3, 5}}), 2, "effort");
        T.eq(new PathMinimumEffort().minimumEffortPath(new int[][]{{1, 2, 1, 1, 1}, {1, 2, 1, 2, 1}, {1, 2, 1, 2, 1}, {1, 2, 1, 2, 1}, {1, 1, 1, 2, 1}}), 0, "effort 0");
        T.eq(new CityFewestNeighbors().findTheCity(4, new int[][]{{0, 1, 3}, {1, 2, 1}, {1, 3, 4}, {2, 3, 1}}, 4), 3, "city");
        T.eq(new CityFewestNeighbors().findTheCity(5, new int[][]{{0, 1, 2}, {0, 4, 8}, {1, 2, 3}, {1, 4, 2}, {2, 3, 1}, {3, 4, 1}}, 2), 0, "city 2");
        T.eq(new BusRoutes().numBusesToDestination(new int[][]{{1, 2, 7}, {3, 6, 7}}, 1, 6), 2, "bus");
        T.eq(new BusRoutes().numBusesToDestination(new int[][]{{7, 12}, {4, 5, 15}, {6}, {15, 19}, {9, 12, 13}}, 15, 12), -1, "bus none");
        T.eq(new BusRoutes().numBusesToDestination(new int[][]{{1, 2}}, 3, 3), 0, "bus same");
        T.eq(new ReconstructItinerary().findItinerary(asList(asList("MUC", "LHR"), asList("JFK", "MUC"), asList("SFO", "SJC"), asList("LHR", "SFO"))),
             asList("JFK", "MUC", "LHR", "SFO", "SJC"), "itinerary");
        T.eq(new ReconstructItinerary().findItinerary(asList(asList("JFK", "SFO"), asList("JFK", "ATL"), asList("SFO", "ATL"), asList("ATL", "JFK"), asList("ATL", "SFO"))),
             asList("JFK", "ATL", "JFK", "SFO", "ATL", "SFO"), "itinerary 2");
        T.eq(new ReconstructItinerary().findItinerary(asList(asList("JFK", "KUL"), asList("JFK", "NRT"), asList("NRT", "JFK"))),
             asList("JFK", "NRT", "JFK", "KUL"), "itinerary dead end");
        List<List<Integer>> br = new CriticalConnections().criticalConnections(4, asList(asList(0, 1), asList(1, 2), asList(2, 0), asList(1, 3)));
        T.eq(br.size() == 1 && new HashSet<>(br.get(0)).equals(Set.of(1, 3)), true, "bridges");
        T.eq(new CriticalConnections().criticalConnections(2, asList(asList(0, 1))).size(), 1, "bridges single");

        // ---- DP 1D ----
        T.eq(new PerfectSquares().numSquares(12), 3, "squares12");
        T.eq(new PerfectSquares().numSquares(13), 2, "squares13");
        T.eq(new CombinationSumIV().combinationSum4(new int[]{1, 2, 3}, 4), 7, "combSum4");
        T.eq(new CombinationSumIV().combinationSum4(new int[]{9}, 3), 0, "combSum4 none");
        T.eq(new DeleteAndEarn().deleteAndEarn(new int[]{3, 4, 2}), 6, "deleteEarn");
        T.eq(new DeleteAndEarn().deleteAndEarn(new int[]{2, 2, 3, 3, 3, 4}), 9, "deleteEarn 2");
        T.eq(new MaxCircularSubarray().maxSubarraySumCircular(new int[]{1, -2, 3, -2}), 3, "circular");
        T.eq(new MaxCircularSubarray().maxSubarraySumCircular(new int[]{5, -3, 5}), 10, "circular wrap");
        T.eq(new MaxCircularSubarray().maxSubarraySumCircular(new int[]{-3, -2, -3}), -2, "circular negative");
        T.eq(new NumberOfLIS().findNumberOfLIS(new int[]{1, 3, 5, 4, 7}), 2, "numLIS");
        T.eq(new NumberOfLIS().findNumberOfLIS(new int[]{2, 2, 2, 2, 2}), 5, "numLIS same");
        T.eq(new NumberOfLIS().findNumberOfLIS(new int[]{1, 2, 4, 3, 5, 4, 7, 2}), 3, "numLIS 3");
        T.eq(new RussianDollEnvelopes().maxEnvelopes(new int[][]{{5, 4}, {6, 4}, {6, 7}, {2, 3}}), 3, "envelopes");
        T.eq(new RussianDollEnvelopes().maxEnvelopes(new int[][]{{1, 1}, {1, 1}, {1, 1}}), 1, "envelopes equal");
        T.eq(new RussianDollEnvelopes().maxEnvelopes(new int[][]{{4, 5}, {4, 6}, {6, 7}, {2, 3}, {1, 1}}), 4, "envelopes 2");

        // ---- DP 2D ----
        T.eq(new UniquePathsII().uniquePathsWithObstacles(new int[][]{{0, 0, 0}, {0, 1, 0}, {0, 0, 0}}), 2, "paths2");
        T.eq(new UniquePathsII().uniquePathsWithObstacles(new int[][]{{1}}), 0, "paths2 blocked");
        T.eq(new UniquePathsII().uniquePathsWithObstacles(new int[][]{{0, 1}, {0, 0}}), 1, "paths2 b");
        T.eq(new MinimumPathSum().minPathSum(new int[][]{{1, 3, 1}, {1, 5, 1}, {4, 2, 1}}), 7, "minPath");
        T.eq(new MinimumPathSum().minPathSum(new int[][]{{1, 2, 3}, {4, 5, 6}}), 12, "minPath 2");
        T.eq(new MaximalSquare().maximalSquare(new char[][]{"10100".toCharArray(), "10111".toCharArray(), "11111".toCharArray(), "10010".toCharArray()}), 4, "maxSquare");
        T.eq(new MaximalSquare().maximalSquare(new char[][]{"0".toCharArray()}), 0, "maxSquare 0");
        T.eq(new LongestPalindromicSubsequence().longestPalindromeSubseq("bbbab"), 4, "lps");
        T.eq(new LongestPalindromicSubsequence().longestPalindromeSubseq("cbbd"), 2, "lps 2");
        T.eq(new StockIII().maxProfit(new int[]{3, 3, 5, 0, 0, 3, 1, 4}), 6, "stock3");
        T.eq(new StockIII().maxProfit(new int[]{1, 2, 3, 4, 5}), 4, "stock3 rising");
        T.eq(new StockIII().maxProfit(new int[]{7, 6, 4, 3, 1}), 0, "stock3 falling");
        T.eq(new DistinctSubsequences().numDistinct("rabbbit", "rabbit"), 3, "distinct");
        T.eq(new DistinctSubsequences().numDistinct("babgbag", "bag"), 5, "distinct 2");
        T.eq(new WildcardMatching().isMatch("aa", "a"), false, "wild");
        T.eq(new WildcardMatching().isMatch("aa", "*"), true, "wild star");
        T.eq(new WildcardMatching().isMatch("cb", "?a"), false, "wild ?");
        T.eq(new WildcardMatching().isMatch("adceb", "*a*b"), true, "wild 2");
        T.eq(new WildcardMatching().isMatch("acdcb", "a*c?b"), false, "wild 3");
        T.eq(new WildcardMatching().isMatch("", "***"), true, "wild empty");

        // ---- greedy ----
        T.eq(new AssignCookies().findContentChildren(new int[]{1, 2, 3}, new int[]{1, 1}), 1, "cookies");
        T.eq(new AssignCookies().findContentChildren(new int[]{1, 2}, new int[]{1, 2, 3}), 2, "cookies 2");
        T.eq(new StockII().maxProfit(new int[]{7, 1, 5, 3, 6, 4}), 7, "stock2");
        T.eq(new StockII().maxProfit(new int[]{1, 2, 3, 4, 5}), 4, "stock2 rising");
        T.eq(new TwoCityScheduling().twoCitySchedCost(new int[][]{{10, 20}, {30, 200}, {400, 50}, {30, 20}}), 110, "twoCity");
        T.eq(new QueueReconstruction().reconstructQueue(new int[][]{{7, 0}, {4, 4}, {7, 1}, {5, 0}, {6, 1}, {5, 2}}),
             new int[][]{{5, 0}, {7, 0}, {5, 2}, {6, 1}, {4, 4}, {7, 1}}, "queue");
        T.eq(new MergeTriplets().mergeTriplets(new int[][]{{2, 5, 3}, {1, 8, 4}, {1, 7, 5}}, new int[]{2, 7, 5}), true, "triplets");
        T.eq(new MergeTriplets().mergeTriplets(new int[][]{{3, 4, 5}, {4, 5, 6}}, new int[]{3, 2, 5}), false, "triplets no");
        T.eq(new Candy().candy(new int[]{1, 0, 2}), 5, "candy");
        T.eq(new Candy().candy(new int[]{1, 2, 2}), 4, "candy equal");
        T.eq(new Candy().candy(new int[]{1, 3, 2, 2, 1}), 7, "candy 3");
    }
}
