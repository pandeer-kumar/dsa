import java.util.*;
import static java.util.Arrays.asList;

/** Round 2 problems: tries, bits & math, design, strings. */
class TestRound2D {
    static void run() {
        // ---- tries ----
        T.eq(new LongestWordDictionary().longestWord(new String[]{"w", "wo", "wor", "worl", "world"}), "world", "longestWord");
        T.eq(new LongestWordDictionary().longestWord(new String[]{"a", "banana", "app", "appl", "ap", "apply", "apple"}), "apple", "longestWord tie");
        T.eq(new LongestWordDictionary().longestWord(new String[]{"b", "ab"}), "b", "longestWord needs chain");
        T.eq(new ReplaceWords().replaceWords(asList("cat", "bat", "rat"), "the cattle was rattled by the battery"), "the cat was rat by the bat", "replaceWords");
        T.eq(new ReplaceWords().replaceWords(asList("a", "aa"), "aadsfasf absbs bbab cadsfafs"), "a a bbab cadsfafs", "replaceWords shortest");
        T.eq(new SearchSuggestions().suggestedProducts(new String[]{"mobile", "mouse", "moneypot", "monitor", "mousepad"}, "mouse"),
             asList(asList("mobile", "moneypot", "monitor"), asList("mobile", "moneypot", "monitor"), asList("mouse", "mousepad"), asList("mouse", "mousepad"), asList("mouse", "mousepad")), "suggestions");
        T.eq(new SearchSuggestions().suggestedProducts(new String[]{"havana"}, "tatiana"), asList(asList(), asList(), asList(), asList(), asList(), asList(), asList()), "suggestions none");
        T.eq(new MaxXorTwoNumbers().findMaximumXOR(new int[]{3, 10, 5, 25, 2, 8}), 28, "maxXor");
        T.eq(new MaxXorTwoNumbers().findMaximumXOR(new int[]{14, 70, 53, 83, 49, 91, 36, 80, 92, 51, 66, 70}), 127, "maxXor 2");
        T.eq(new MaxXorTwoNumbers().findMaximumXOR(new int[]{0}), 0, "maxXor single");

        // ---- bits & math ----
        T.eq(new AddBinary().addBinary("11", "1"), "100", "addBinary");
        T.eq(new AddBinary().addBinary("1010", "1011"), "10101", "addBinary 2");
        T.eq(new HappyNumber().isHappy(19), true, "happy");
        T.eq(new HappyNumber().isHappy(2), false, "happy no");
        T.eq(new HappyNumber().isHappy(1), true, "happy 1");
        T.eq(new SingleNumberII().singleNumber(new int[]{0, 1, 0, 1, 0, 1, 99}), 99, "single2");
        T.eq(new SingleNumberII().singleNumber(new int[]{-2, -2, 1, 1, 4, 1, 4, 4, -4, -2}), -4, "single2 neg");
        T.eq(new RangeBitwiseAnd().rangeBitwiseAnd(5, 7), 4, "rangeAnd");
        T.eq(new RangeBitwiseAnd().rangeBitwiseAnd(1, 2147483647), 0, "rangeAnd big");
        T.eq(new RangeBitwiseAnd().rangeBitwiseAnd(0, 0), 0, "rangeAnd 0");
        T.eq(new CountPrimes().countPrimes(10), 4, "primes");
        T.eq(new CountPrimes().countPrimes(2), 0, "primes 2");
        T.eq(new CountPrimes().countPrimes(5_000_000), 348513, "primes big");
        T.eq(new MultiplyStrings().multiply("123", "456"), "56088", "multiply");
        T.eq(new MultiplyStrings().multiply("0", "9133"), "0", "multiply 0");
        T.eq(new MultiplyStrings().multiply("99", "99"), "9801", "multiply carry");
        int[][] life = {{0, 1, 0}, {0, 0, 1}, {1, 1, 1}, {0, 0, 0}};
        new GameOfLife().gameOfLife(life);
        T.eq(life, new int[][]{{0, 0, 0}, {1, 0, 1}, {0, 1, 1}, {0, 1, 0}}, "life");

        // ---- design ----
        MyCircularQueue cq = new MyCircularQueue(3);
        T.eq(asList(cq.enQueue(1), cq.enQueue(2), cq.enQueue(3), cq.enQueue(4)), asList(true, true, true, false), "cq enqueue");
        T.eq(cq.Rear(), 3, "cq rear"); T.eq(cq.isFull(), true, "cq full");
        T.eq(cq.deQueue(), true, "cq dequeue"); T.eq(cq.enQueue(4), true, "cq wrap");
        T.eq(cq.Rear(), 4, "cq rear wrap"); T.eq(cq.Front(), 2, "cq front");
        MyCircularQueue empty = new MyCircularQueue(1);
        T.eq(asList(empty.Front(), empty.Rear()), asList(-1, -1), "cq empty");
        T.eq(empty.deQueue(), false, "cq empty dequeue");
        Logger lg = new Logger();
        T.eq(asList(lg.shouldPrintMessage(1, "foo"), lg.shouldPrintMessage(2, "bar"), lg.shouldPrintMessage(3, "foo"),
                    lg.shouldPrintMessage(8, "bar"), lg.shouldPrintMessage(10, "foo"), lg.shouldPrintMessage(11, "foo")),
             asList(true, true, false, false, false, true), "logger");
        BrowserHistory bh = new BrowserHistory("leetcode.com");
        bh.visit("google.com"); bh.visit("facebook.com"); bh.visit("youtube.com");
        T.eq(asList(bh.back(1), bh.back(1), bh.forward(1)), asList("facebook.com", "google.com", "facebook.com"), "browser");
        bh.visit("linkedin.com");
        T.eq(asList(bh.forward(2), bh.back(2), bh.back(7)), asList("linkedin.com", "google.com", "leetcode.com"), "browser 2");
        UndergroundSystem us = new UndergroundSystem();
        us.checkIn(45, "Leyton", 3); us.checkIn(32, "Paradise", 8); us.checkIn(27, "Leyton", 10);
        us.checkOut(45, "Waterloo", 15); us.checkOut(27, "Waterloo", 20); us.checkOut(32, "Cambridge", 22);
        T.near(us.getAverageTime("Paradise", "Cambridge"), 14.0, "underground");
        T.near(us.getAverageTime("Leyton", "Waterloo"), 11.0, "underground avg");
        TicTacToe ttt = new TicTacToe(3);
        T.eq(asList(ttt.move(0, 0, 1), ttt.move(0, 2, 2), ttt.move(2, 2, 1), ttt.move(1, 1, 2), ttt.move(2, 0, 1), ttt.move(1, 0, 2), ttt.move(2, 1, 1)),
             asList(0, 0, 0, 0, 0, 0, 1), "tictactoe");
        TicTacToe anti = new TicTacToe(2);
        T.eq(asList(anti.move(0, 1, 2), anti.move(1, 1, 1), anti.move(1, 0, 2)), asList(0, 0, 2), "tictactoe anti");
        Twitter tw = new Twitter();
        tw.postTweet(1, 5);
        T.eq(tw.getNewsFeed(1), asList(5), "twitter own");
        tw.follow(1, 2); tw.postTweet(2, 6);
        T.eq(tw.getNewsFeed(1), asList(6, 5), "twitter follow");
        tw.unfollow(1, 2);
        T.eq(tw.getNewsFeed(1), asList(5), "twitter unfollow");
        Twitter many = new Twitter();
        for (int i = 0; i < 12; i++) many.postTweet(i % 2 == 0 ? 1 : 2, i);
        many.follow(1, 2); many.follow(1, 1);
        T.eq(many.getNewsFeed(1), asList(11, 10, 9, 8, 7, 6, 5, 4, 3, 2), "twitter top 10");
        FileSystem fs = new FileSystem();
        T.eq(fs.ls("/"), asList(), "fs empty");
        fs.mkdir("/a/b/c");
        fs.addContentToFile("/a/b/c/d", "hello");
        T.eq(fs.ls("/"), asList("a"), "fs ls root");
        T.eq(fs.readContentFromFile("/a/b/c/d"), "hello", "fs read");
        fs.addContentToFile("/a/b/c/d", " world");
        T.eq(fs.readContentFromFile("/a/b/c/d"), "hello world", "fs append");
        T.eq(fs.ls("/a/b/c/d"), asList("d"), "fs ls file");
        fs.mkdir("/a/b/a");
        T.eq(fs.ls("/a/b"), asList("a", "c"), "fs sorted");

        // ---- strings ----
        T.eq(new RomanToInteger().romanToInt("LVIII"), 58, "roman");
        T.eq(new RomanToInteger().romanToInt("MCMXCIV"), 1994, "roman 2");
        T.eq(new IntegerToRoman().intToRoman(1994), "MCMXCIV", "toRoman");
        T.eq(new IntegerToRoman().intToRoman(3749), "MMMDCCXLIX", "toRoman 2");
        boolean round = true;
        for (int i = 1; i < 4000; i++) round &= new RomanToInteger().romanToInt(new IntegerToRoman().intToRoman(i)) == i;
        T.ok(round, "roman round trip");
        T.eq(new ReverseWords().reverseWords("  the sky  is blue "), "blue is sky the", "reverseWords");
        T.eq(new ReverseWords().reverseWords("a"), "a", "reverseWords one");
        char[] comp = "aabbccc".toCharArray();
        int cl = new StringCompression().compress(comp);
        T.eq(new String(comp, 0, cl), "a2b2c3", "compress");
        char[] comp2 = "abbbbbbbbbbbb".toCharArray();
        int cl2 = new StringCompression().compress(comp2);
        T.eq(new String(comp2, 0, cl2), "ab12", "compress multi-digit");
        T.eq(new ZigzagConversion().convert("PAYPALISHIRING", 3), "PAHNAPLSIIGYIR", "zigzag3");
        T.eq(new ZigzagConversion().convert("PAYPALISHIRING", 4), "PINALSIGYAHRPI", "zigzag4");
        T.eq(new ZigzagConversion().convert("AB", 1), "AB", "zigzag1");
        T.eq(new ZigzagConversion().convert("A", 5), "A", "zigzag short");
        T.eq(new StringToInteger().myAtoi("   -42"), -42, "atoi");
        T.eq(new StringToInteger().myAtoi("4193 with words"), 4193, "atoi words");
        T.eq(new StringToInteger().myAtoi("-91283472332"), Integer.MIN_VALUE, "atoi min");
        T.eq(new StringToInteger().myAtoi("2147483648"), Integer.MAX_VALUE, "atoi max");
        T.eq(new StringToInteger().myAtoi("-2147483648"), Integer.MIN_VALUE, "atoi exact min");
        T.eq(new StringToInteger().myAtoi("+-1"), 0, "atoi signs");
        T.eq(new StringToInteger().myAtoi(""), 0, "atoi empty");
        T.eq(new StrStrKMP().strStr("sadbutsad", "sad"), 0, "kmp");
        T.eq(new StrStrKMP().strStr("leetcode", "leeto"), -1, "kmp none");
        T.eq(new StrStrKMP().strStr("aabaaabaaac", "aabaaac"), 4, "kmp fallback");
        T.eq(new StrStrKMP().strStr("mississippi", "issip"), 4, "kmp miss");
        T.eq(new RepeatedSubstringPattern().repeatedSubstringPattern("abab"), true, "repeated");
        T.eq(new RepeatedSubstringPattern().repeatedSubstringPattern("aba"), false, "repeated no");
        T.eq(new RepeatedSubstringPattern().repeatedSubstringPattern("abcabcabcabc"), true, "repeated 3");
        T.eq(new RepeatedSubstringPattern().repeatedSubstringPattern("abaababaab"), true, "repeated 5");
        T.eq(new RepeatedSubstringPattern().repeatedSubstringPattern("a"), false, "repeated single");
        T.eq(new TextJustification().fullJustify(new String[]{"This", "is", "an", "example", "of", "text", "justification."}, 16),
             asList("This    is    an", "example  of text", "justification.  "), "justify");
        T.eq(new TextJustification().fullJustify(new String[]{"What", "must", "be", "acknowledgment", "shall", "be"}, 16),
             asList("What   must   be", "acknowledgment  ", "shall be        "), "justify 2");
        T.eq(new TextJustification().fullJustify(new String[]{"Science", "is", "what", "we", "understand", "well", "enough", "to", "explain", "to", "a", "computer.", "Art", "is", "everything", "else", "we", "do"}, 20),
             asList("Science  is  what we", "understand      well", "enough to explain to", "a  computer.  Art is", "everything  else  we", "do                  "), "justify 3");
    }
}
