package com.servicebasedprep.string;

import java.util.*;

/**
 * Question 13: Print all permutations of a given string (Handling distinct & duplicate characters).
 * 
 * Company Tags: TCS Ninja/Digital, Infosys SP, Cognizant, Wipro, LeetCode #46/#47
 * Frequency: 5+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q13_StringPermutations {

    /**
     * APPROACH 1: Recursive Backtracking with Character Swapping
     * Time Complexity: O(n * n!)
     * Space Complexity: O(n) call stack
     * 
     * Logic:
     * - Fix character at index 'idx' by swapping it with each character from idx to n-1.
     * - Recursively permute for 'idx + 1'.
     * - Backtrack (swap back) to restore the original state.
     * - Uses a local Set at each recursion level to prevent duplicate permutations for strings with duplicate chars.
     */
    public static List<String> permuteBacktracking(String str) {
        List<String> result = new ArrayList<>();
        if (str == null || str.isEmpty()) return result;

        char[] chars = str.toCharArray();
        backtrack(chars, 0, result);
        Collections.sort(result); // for neat sorted output
        return result;
    }

    private static void backtrack(char[] chars, int idx, List<String> result) {
        if (idx == chars.length - 1) {
            result.add(new String(chars));
            return;
        }

        Set<Character> seenAtThisLevel = new HashSet<>();

        for (int i = idx; i < chars.length; i++) {
            // Prune duplicate character branch
            if (seenAtThisLevel.contains(chars[i])) {
                continue;
            }
            seenAtThisLevel.add(chars[i]);

            swap(chars, idx, i);
            backtrack(chars, idx + 1, result);
            swap(chars, idx, i); // backtrack
        }
    }

    private static void swap(char[] a, int i, int j) {
        char temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }

    /**
     * APPROACH 2: Lexicographical / Next Permutation Iteration
     * Time Complexity: O(n * n!)
     * Space Complexity: O(1) auxiliary space
     */
    public static List<String> permuteIterativeLexicographic(String str) {
        List<String> result = new ArrayList<>();
        if (str == null || str.isEmpty()) return result;

        char[] chars = str.toCharArray();
        Arrays.sort(chars); // start with smallest lexicographical permutation

        while (true) {
            result.add(new String(chars));

            // Find largest index i such that chars[i] < chars[i + 1]
            int i = chars.length - 2;
            while (i >= 0 && chars[i] >= chars[i + 1]) {
                i--;
            }
            if (i < 0) break; // All permutations generated

            // Find largest index j such that chars[i] < chars[j]
            int j = chars.length - 1;
            while (chars[j] <= chars[i]) {
                j--;
            }

            swap(chars, i, j);
            reverse(chars, i + 1, chars.length - 1);
        }

        return result;
    }

    private static void reverse(char[] a, int start, int end) {
        while (start < end) {
            swap(a, start, end);
            start++;
            end--;
        }
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q13: All Permutations of a String | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        String test1 = "ABC";
        String test2 = "ABA"; // duplicate characters

        List<String> res1 = permuteBacktracking(test1);
        System.out.println("Permutations of \"" + test1 + "\" (Total: " + res1.size() + "):");
        System.out.println("  " + res1);

        List<String> res2 = permuteBacktracking(test2);
        System.out.println("\nPermutations of \"" + test2 + "\" with duplicates (Total: " + res2.size() + "):");
        System.out.println("  " + res2);

        List<String> resLex = permuteIterativeLexicographic(test1);
        System.out.println("\nIterative Lexicographical Permutations of \"" + test1 + "\":");
        System.out.println("  " + resLex);
    }
}
