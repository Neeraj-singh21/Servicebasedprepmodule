package com.servicebasedprep.string;

import java.util.StringTokenizer;

/**
 * Question 20: Count number of words in a string (handle multiple spaces gracefully).
 * 
 * Company Tags: TCS, Infosys, Wipro, Cognizant, W3Schools, GitHub Practice Repos
 * Frequency: 4+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q20_CountWordsInString {

    /**
     * APPROACH 1: State Machine / Character-by-Character Scan (Optimal O(n) Time, O(1) Space)
     * Time Complexity: O(n)
     * Space Complexity: O(1) - Zero array or string allocations
     * 
     * Logic:
     * - Maintain boolean 'inWord = false'.
     * - When encountering a non-whitespace character and inWord == false:
     *   - We entered a new word! Increment wordCount, set inWord = true.
     * - When encountering a whitespace character:
     *   - Set inWord = false.
     */
    public static int countWordsStateMachine(String s) {
        if (s == null || s.isEmpty()) return 0;

        int wordCount = 0;
        boolean inWord = false;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (c != ' ' && c != '\t' && c != '\n' && c != '\r') {
                if (!inWord) {
                    wordCount++;
                    inWord = true;
                }
            } else {
                inWord = false;
            }
        }

        return wordCount;
    }

    /**
     * APPROACH 2A: Using Regex Split ("\\s+")
     */
    public static int countWordsRegexSplit(String s) {
        if (s == null) return 0;
        String trimmed = s.trim();
        if (trimmed.isEmpty()) return 0;

        return trimmed.split("\\s+").length;
    }

    /**
     * APPROACH 2B: Using Legacy StringTokenizer
     */
    public static int countWordsStringTokenizer(String s) {
        if (s == null || s.trim().isEmpty()) return 0;
        return new StringTokenizer(s).countTokens();
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q20: Count Words in String | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        String[] testCases = {
            "Java is a powerful programming language",
            "   Hello    World   2026   ",
            "SingleWord",
            "    ",
            "",
            "Tabs\tand\nnewlines\rcounted\tproperly"
        };

        for (String test : testCases) {
            int res1 = countWordsStateMachine(test);
            int res2 = countWordsRegexSplit(test);
            int res3 = countWordsStringTokenizer(test);

            System.out.printf("Input: \"%-35s\" -> [State Machine O(1) space]: %d | [Regex Split]: %d | [Tokenizer]: %d%n",
                    test.replace("\n", "\\n").replace("\t", "\\t").replace("\r", "\\r"),
                    res1, res2, res3);
        }
    }
}
