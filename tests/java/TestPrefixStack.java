import java.util.*;

class TestPrefixStack {
    static void run() {
        NumArray na = new NumArray(new int[]{-2, 0, 3, -5, 2, -1});
        T.eq(na.sumRange(0, 2), 1, "numArray"); T.eq(na.sumRange(2, 5), -1, "numArray 2"); T.eq(na.sumRange(0, 5), -3, "numArray 3");
        T.eq(new SubarraySumK().subarraySum(new int[]{1, 1, 1}, 2), 2, "subarraySum");
        T.eq(new SubarraySumK().subarraySum(new int[]{1, -1, 0}, 0), 3, "subarraySum neg");
        T.eq(new ContinuousSubarraySum().checkSubarraySum(new int[]{23, 2, 4, 6, 7}, 6), true, "contSum");
        T.eq(new ContinuousSubarraySum().checkSubarraySum(new int[]{23, 2, 6, 4, 7}, 13), false, "contSum no");
        T.eq(new ContinuousSubarraySum().checkSubarraySum(new int[]{0}, 1), false, "contSum len1");
        T.eq(new ContiguousArray().findMaxLength(new int[]{0, 1, 0}), 2, "contiguous");
        T.eq(new ContiguousArray().findMaxLength(new int[]{0, 0, 1, 0, 0, 0, 1, 1}), 6, "contiguous 2");
        RandomPickWeight rp = new RandomPickWeight(new int[]{1, 3}, new Random(7));
        int ones = 0; for (int i = 0; i < 40000; i++) ones += rp.pickIndex();
        T.ok(Math.abs(ones / 40000.0 - 0.75) < 0.02, "randomPickWeight ~75%");
        T.eq(new RandomPickWeight(new int[]{5}).pickIndex(), 0, "randomPick single");
        NumMatrix nm = new NumMatrix(new int[][]{{3, 0, 1, 4, 2}, {5, 6, 3, 2, 1}, {1, 2, 0, 1, 5}, {4, 1, 0, 1, 7}, {1, 0, 3, 0, 5}});
        T.eq(nm.sumRegion(2, 1, 4, 3), 8, "numMatrix"); T.eq(nm.sumRegion(1, 1, 2, 2), 11, "numMatrix 2"); T.eq(nm.sumRegion(1, 2, 2, 4), 12, "numMatrix 3");
        T.eq(new CarPooling().carPooling(new int[][]{{2, 1, 5}, {3, 3, 7}}, 4), false, "carPool");
        T.eq(new CarPooling().carPooling(new int[][]{{2, 1, 5}, {3, 5, 7}}, 3), true, "carPool ok");

        T.eq(new ValidParentheses().isValid("([]{})"), true, "parens");
        T.eq(new ValidParentheses().isValid("(]"), false, "parens bad");
        T.eq(new ValidParentheses().isValid("(("), false, "parens open");
        MinStack ms = new MinStack(); ms.push(-2); ms.push(0); ms.push(-3);
        T.eq(ms.getMin(), -3, "minStack"); ms.pop(); T.eq(ms.top(), 0, "minStack top"); T.eq(ms.getMin(), -2, "minStack min2");
        T.eq(new EvalRPN().evalRPN(new String[]{"2", "1", "+", "3", "*"}), 9, "rpn");
        T.eq(new EvalRPN().evalRPN(new String[]{"10", "6", "9", "3", "+", "-11", "*", "/", "*", "17", "+", "5", "+"}), 22, "rpn 2");
        T.eq(new DailyTemperatures().dailyTemperatures(new int[]{73, 74, 75, 71, 69, 72, 76, 73}), new int[]{1, 1, 4, 2, 1, 1, 0, 0}, "temps");
        T.eq(new CarFleet().carFleet(12, new int[]{10, 8, 0, 5, 3}, new int[]{2, 4, 1, 1, 3}), 3, "carFleet");
        T.eq(new CarFleet().carFleet(100, new int[]{0, 2, 4}, new int[]{4, 2, 1}), 1, "carFleet 1");
        T.eq(new DecodeString().decodeString("3[a2[c]]"), "accaccacc", "decode");
        T.eq(new DecodeString().decodeString("2[abc]3[cd]ef"), "abcabccdcdcdef", "decode 2");
        T.eq(new DecodeString().decodeString("10[a]"), "aaaaaaaaaa", "decode 10");
        T.eq(new AsteroidCollision().asteroidCollision(new int[]{5, 10, -5}), new int[]{5, 10}, "asteroid");
        T.eq(new AsteroidCollision().asteroidCollision(new int[]{8, -8}), new int[]{}, "asteroid eq");
        T.eq(new AsteroidCollision().asteroidCollision(new int[]{10, 2, -5}), new int[]{10}, "asteroid chain");
        T.eq(new AsteroidCollision().asteroidCollision(new int[]{-2, -1, 1, 2}), new int[]{-2, -1, 1, 2}, "asteroid none");
        T.eq(new MinRemoveParentheses().minRemoveToMakeValid("lee(t(c)o)de)"), "lee(t(c)o)de", "minRemove");
        T.eq(new MinRemoveParentheses().minRemoveToMakeValid("))(("), "", "minRemove all");
        T.eq(new BasicCalculatorII().calculate("3+2*2"), 7, "calc");
        T.eq(new BasicCalculatorII().calculate(" 3+5 / 2 "), 5, "calc 2");
        T.eq(new BasicCalculatorII().calculate("14-3/2"), 13, "calc 3");
        T.eq(new BasicCalculatorII().calculate("3-2*2"), -1, "calc 4");
        T.eq(new LargestRectangle().largestRectangleArea(new int[]{2, 1, 5, 6, 2, 3}), 10, "histogram");
        T.eq(new LargestRectangle().largestRectangleArea(new int[]{2, 4}), 4, "histogram 2");
    }
}
