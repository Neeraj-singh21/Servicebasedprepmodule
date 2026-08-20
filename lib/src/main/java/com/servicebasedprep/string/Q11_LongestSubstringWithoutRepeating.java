package com.servicebasedprep.string;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * Question 11: Find the longest substring without repeating characters (Sliding Window - LeetCode #3).
 * 
 * Company Tags: TCS Digital/Prime, Infosys SP, Cognizant Elevate, LeetCode #3, Glassdoor
 * Frequency: 8+ times (High Priority DSA Problem)
 * 
 * @author Neeraj Singh
 */
public class Q11_LongestSubstringWithoutRepeating {

    public static class SubstringResult {
        public final int maxLength;
        public final String substring;

        public SubstringResult(int maxLength, String substring) {
            this.maxLength = maxLength;
            this.substring = substring;
        }

        @Override
        public String toString() {
            return "Max Length: " + maxLength + ", Substring: \"" + substring + "\"";
        }
    }

    /**
     * APPROACH 1: Sliding Window with Last-Seen Index Array (Most Optimal O(n) Time, O(1) Aux Space)
     * Time Complexity: O(n) - Single pass
     * Space Complexity: O(1) - Fixed 256 integer array
     * 
     * Logic:
     * - Maintain 'lastSeen[256]' initialized to -1.
     * - 'left' pointer tracks the start of current non-repeating window.
     * - When character c is seen at index 'right':
     *   - If lastSeen[c] >= left, jump 'left = lastSeen[c] + 1'.
     *   - Update lastSeen[c] = right.
     *   - Update max length: maxLen = max(maxLen, right - left + 1).
     */
    public static SubstringResult lengthOfLongestSubstringOptimal(String s) {
        if (s == null || s.isEmpty()) {
            return new SubstringResult(0, "");
        }

        int[] lastSeen = new int[256];
        Arrays.fill(lastSeen, -1);

        int maxLen = 0;
        int left = 0;
        int bestStart = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);

            if (lastSeen[c] >= left) {
                left = lastSeen[c] + 1; // Jump left pointer past the duplicate
            }

            lastSeen[c] = right;

            int currentLen = right - left + 1;
            if (currentLen > maxLen) {
                maxLen = currentLen;
                bestStart = left;
            }
        }

        String longestSub = s.substring(bestStart, bestStart + maxLen);
        return new SubstringResult(maxLen, longestSub);
    }

    /**
     * APPROACH 2: HashSet Sliding Window
     * Time Complexity: O(2n) = O(n) (Each character visited at most twice)
     * Space Complexity: O(k) where k is distinct characters
     */
    public static int lengthOfLongestSubstringSet(String s) {
        if (s == null || s.isEmpty()) return 0;

        Set<Character> windowSet = new HashSet<>();
        int left = 0, right = 0, maxLen = 0;

        while (right < s.length()) {
            char c = s.charAt(right);
            while (windowSet.contains(c)) {
                windowSet.remove(s.charAt(left));
                left++;
            }
            windowSet.add(c);
            maxLen = Math.max(maxLen, right - left + 1);
            right++;
        }

        return maxLen;
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q11: Longest Substring Without Repeating | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        String[] testCases = {
            "abcabcbb", // "abc" -> 3
            "bbbbb",    // "b" -> 1
            "pwwkew",   // "wke" -> 3
            "geeksforgeeks", // "eksforg" -> 7
            "",         // 0
            "au"        // 2
        };

        for (String test : testCases) {
            SubstringResult res1 = lengthOfLongestSubstringOptimal(test);
            int res2 = lengthOfLongestSubstringSet(test);

            System.out.printf("Input: \"%-15s\" -> [Optimal Index Array]: %-35s | [Set]: %d%n",
                    test, res1, res2);
        }
    }
}
