import java.util.*;
import static java.util.Arrays.asList;

class TestArraysHashing {
    static void run() {
        T.eq(new ContainsDuplicate().containsDuplicate(new int[]{1, 2, 3, 1}), true, "containsDup yes");
        T.eq(new ContainsDuplicate().containsDuplicate(new int[]{1, 2, 3, 4}), false, "containsDup no");
        T.eq(new ValidAnagram().isAnagram("anagram", "nagaram"), true, "anagram yes");
        T.eq(new ValidAnagram().isAnagram("rat", "car"), false, "anagram no");
        T.eq(new TwoSum().twoSum(new int[]{2, 7, 11, 15}, 9), new int[]{0, 1}, "twoSum");
        T.eq(new TwoSum().twoSum(new int[]{3, 3}, 6), new int[]{0, 1}, "twoSum dup");
        T.eq(T.norm(new GroupAnagrams().groupAnagrams(new String[]{"eat", "tea", "tan", "ate", "nat", "bat"})),
             T.norm(asList(asList("bat"), asList("nat", "tan"), asList("ate", "eat", "tea"))), "groupAnagrams");
        T.eq(T.sorted(new TopKFrequent().topKFrequent(new int[]{1, 1, 1, 2, 2, 3}, 2)), new int[]{1, 2}, "topK");
        T.eq(new ProductExceptSelf().productExceptSelf(new int[]{1, 2, 3, 4}), new int[]{24, 12, 8, 6}, "product");
        T.eq(new ProductExceptSelf().productExceptSelf(new int[]{-1, 1, 0, -3, 3}), new int[]{0, 0, 9, 0, 0}, "product zero");
        char[][] board = T.chars(
            "53..7....", "6..195...", ".98....6.", "8...6...3", "4..8.3..1",
            "7...2...6", ".6....28.", "...419..5", "....8..79");
        T.eq(new ValidSudoku().isValidSudoku(board), true, "sudoku valid");
        board[0][0] = '8';
        T.eq(new ValidSudoku().isValidSudoku(board), false, "sudoku invalid");
        Codec codec = new Codec();
        List<String> in = asList("lint", "co#de", "", "4#x", "love");
        T.eq(codec.decode(codec.encode(in)), in, "codec");
        T.eq(codec.decode(codec.encode(new ArrayList<>())), new ArrayList<>(), "codec empty");
        T.eq(new LongestConsecutive().longestConsecutive(new int[]{100, 4, 200, 1, 3, 2}), 4, "longestConsecutive");
        T.eq(new LongestConsecutive().longestConsecutive(new int[]{0, 3, 7, 2, 5, 8, 4, 6, 0, 1}), 9, "longestConsecutive 2");
        T.eq(new MajorityElement().majorityElement(new int[]{2, 2, 1, 1, 1, 2, 2}), 2, "majority");
        T.eq(new FirstMissingPositive().firstMissingPositive(new int[]{3, 4, -1, 1}), 2, "fmp");
        T.eq(new FirstMissingPositive().firstMissingPositive(new int[]{7, 8, 9, 11, 12}), 1, "fmp 2");
        T.eq(new FirstMissingPositive().firstMissingPositive(new int[]{1, 2, 0}), 3, "fmp 3");
        T.eq(new FirstMissingPositive().firstMissingPositive(new int[]{1, 1}), 2, "fmp dup");
    }
}
