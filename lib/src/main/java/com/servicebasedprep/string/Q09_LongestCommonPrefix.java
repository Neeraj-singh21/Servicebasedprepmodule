package com.servicebasedprep.string;

import java.util.Arrays;

/**
 * Question 9: Find the longest common prefix among an array of strings (LeetCode #14).
 * 
 * Company Tags: TCS, Infosys, Cognizant, Wipro, LeetCode #14, GitHub
 * Frequency: 5+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q09_LongestCommonPrefix {

    /**
     * APPROACH 1A: Horizontal Scanning (Without Sorting)
     * Time Complexity: O(S) where S is sum of all characters across all strings
     * Space Complexity: O(1)
     * 
     * Logic:
     * - Assume prefix = strs[0].
     * - Loop through strs[1..n-1]:
     *   - While strs[i].indexOf(prefix) != 0, shrink prefix: prefix = prefix.substring(0, prefix.length() - 1).
     *   - If prefix becomes empty -> return "".
     */
    public static String longestCommonPrefixHorizontal(String[] strs) {
        if (strs == null || strs.length == 0) return "";

        String prefix = strs[0];

        for (int i = 1; i < strs.length; i++) {
            while (strs[i].indexOf(prefix) != 0) {
                prefix = prefix.substring(0, prefix.length() - 1);
                if (prefix.isEmpty()) return "";
            }
        }

        return prefix;
    }

    /**
     * APPROACH 1B: Vertical Scanning (Character by Character)
     * Time Complexity: O(S)
     * Space Complexity: O(1)
     */
    public static String longestCommonPrefixVertical(String[] strs) {
        if (strs == null || strs.length == 0) return "";

        for (int col = 0; col < strs[0].length(); col++) {
            char c = strs[0].charAt(col);
            for (int row = 1; row < strs.length; row++) {
                if (col == strs[row].length() || strs[row].charAt(col) != c) {
                    return strs[0].substring(0, col);
                }
            }
        }

        return strs[0];
    }

    /**
     * APPROACH 2: Sorting Comparison (First vs Last String)
     * Time Complexity: O(N * K log N) where N is number of strings and K is max string length
     * Space Complexity: O(1) auxiliary space
     * 
     * Logic: After lexicographical sorting, common prefix between first and last string
     * is guaranteed to be common to ALL strings!
     */
    public static String longestCommonPrefixSorting(String[] strs) {
        if (strs == null || strs.length == 0) return "";

        String[] copy = strs.clone();
        Arrays.sort(copy);

        String first = copy[0];
        String last = copy[copy.length - 1];
        int i = 0;

        while (i < first.length() && i < last.length() && first.charAt(i) == last.charAt(i)) {
            i++;
        }

        return first.substring(0, i);
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q09: Longest Common Prefix | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        String[][] testCases = {
            {"flower", "flow", "flight"},
            {"dog", "racecar", "car"},
            {"interspecies", "interstellar", "interstate"},
            {"throne", "throne"},
            {"prefix"}
        };

        for (String[] test : testCases) {
            String res1 = longestCommonPrefixHorizontal(test);
            String res2 = longestCommonPrefixVertical(test);
            String res3 = longestCommonPrefixSorting(test);

            System.out.println("Input: " + Arrays.toString(test));
            System.out.printf("  [Horizontal]: \"%s\" | [Vertical]: \"%s\" | [Sorting]: \"%s\"%n%n",
                    res1, res2, res3);
        }
    }
}
