package com.servicebasedprep.string;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Question 3: Check if two strings are anagrams of each other (LeetCode #242).
 * 
 * Company Tags: TCS, Infosys, Wipro, Cognizant, LeetCode #242, Glassdoor
 * Frequency: 8+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q03_AnagramCheck {

    /**
     * APPROACH 1: Constant Space Frequency Array (Optimal O(n) Time, O(1) Space)
     * Time Complexity: O(n) - Single pass
     * Space Complexity: O(1) - Fixed 256 size ASCII array
     * 
     * Logic:
     * - If lengths differ, they can NEVER be anagrams.
     * - In a single loop: increment count for s1.charAt(i), decrement count for s2.charAt(i).
     * - Finally verify all buckets are 0.
     */
    public static boolean isAnagramFrequencyArray(String s1, String s2) {
        if (s1 == null || s2 == null) return false;
        if (s1.length() != s2.length()) return false;

        int[] count = new int[256]; // ASCII character set

        for (int i = 0; i < s1.length(); i++) {
            count[s1.charAt(i)]++;
            count[s2.charAt(i)]--;
        }

        for (int c : count) {
            if (c != 0) return false;
        }

        return true;
    }

    /**
     * APPROACH 2A: Sorting Character Arrays
     * Time Complexity: O(n log n)
     * Space Complexity: O(n)
     */
    public static boolean isAnagramSorting(String s1, String s2) {
        if (s1 == null || s2 == null || s1.length() != s2.length()) return false;

        char[] c1 = s1.toCharArray();
        char[] c2 = s2.toCharArray();
        Arrays.sort(c1);
        Arrays.sort(c2);

        return Arrays.equals(c1, c2);
    }

    /**
     * APPROACH 2B: Java 8 Streams groupingBy
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public static boolean isAnagramStreams(String s1, String s2) {
        if (s1 == null || s2 == null || s1.length() != s2.length()) return false;

        Map<Character, Long> map1 = s1.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        Map<Character, Long> map2 = s2.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        return map1.equals(map2);
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q03: Valid Anagram Check | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        String[][] pairs = {
            {"anagram", "nagaram"},
            {"rat", "car"},
            {"listen", "silent"},
            {"triangle", "integral"},
            {"hello", "world"}
        };

        for (String[] pair : pairs) {
            String s1 = pair[0];
            String s2 = pair[1];
            boolean res1 = isAnagramFrequencyArray(s1, s2);
            boolean res2 = isAnagramSorting(s1, s2);
            boolean res3 = isAnagramStreams(s1, s2);

            System.out.printf("\"%s\" & \"%s\" -> [Freq Array O(1) space]: %-5b | [Sort]: %-5b | [Streams]: %b%n",
                    s1, s2, res1, res2, res3);
        }
    }
}
