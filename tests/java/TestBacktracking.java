import java.util.*;
import static java.util.Arrays.asList;

class TestBacktracking {
    static void run() {
        T.eq(T.norm(new Subsets().subsets(new int[]{1, 2, 3})),
             T.norm(asList(asList(), asList(1), asList(2), asList(1, 2), asList(3), asList(1, 3), asList(2, 3), asList(1, 2, 3))), "subsets");
        T.eq(T.norm(new SubsetsII().subsetsWithDup(new int[]{1, 2, 2})),
             T.norm(asList(asList(), asList(1), asList(1, 2), asList(1, 2, 2), asList(2), asList(2, 2))), "subsetsII");
        List<List<Integer>> perms = new Permutations().permute(new int[]{1, 2, 3});
        T.eq(perms.size(), 6, "perms count"); T.eq(new HashSet<>(perms).size(), 6, "perms unique");
        T.eq(T.norm(new CombinationSum().combinationSum(new int[]{2, 3, 6, 7}, 7)), T.norm(asList(asList(2, 2, 3), asList(7))), "combSum");
        T.eq(T.norm(new CombinationSum().combinationSum(new int[]{2, 3, 5}, 8)), T.norm(asList(asList(2, 2, 2, 2), asList(2, 3, 3), asList(3, 5))), "combSum 2");
        T.eq(T.norm(new CombinationSumII().combinationSum2(new int[]{10, 1, 2, 7, 6, 1, 5}, 8)),
             T.norm(asList(asList(1, 1, 6), asList(1, 2, 5), asList(1, 7), asList(2, 6))), "combSum2");
        T.eq(new LetterCombinations().letterCombinations("23"), asList("ad", "ae", "af", "bd", "be", "bf", "cd", "ce", "cf"), "letters");
        T.eq(new LetterCombinations().letterCombinations(""), asList(), "letters empty");
        T.eq(new GenerateParentheses().generateParenthesis(3), asList("((()))", "(()())", "(())()", "()(())", "()()()"), "parens");
        char[][] board = T.chars("ABCE", "SFCS", "ADEE");
        T.eq(new WordSearch().exist(board, "ABCCED"), true, "wordSearch");
        T.eq(new WordSearch().exist(board, "SEE"), true, "wordSearch 2");
        T.eq(new WordSearch().exist(board, "ABCB"), false, "wordSearch reuse");
        T.eq(T.normKeepInner(new PalindromePartitioning().partition("aab")), T.normKeepInner(asList(asList("a", "a", "b"), asList("aa", "b"))), "palPart");
        T.eq(new NQueens().solveNQueens(4), asList(asList(".Q..", "...Q", "Q...", "..Q."), asList("..Q.", "Q...", "...Q", ".Q..")), "nqueens 4");
        T.eq(new NQueens().solveNQueens(8).size(), 92, "nqueens 8");
        T.eq(new NQueens().solveNQueens(1).size(), 1, "nqueens 1");
    }
}
