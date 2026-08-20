package com.servicebasedprep.string;

import java.util.Arrays;
import java.util.stream.Collectors;

/**
 * Question 19: Sort the characters of a string alphabetically.
 * 
 * Company Tags: TCS, Infosys, Wipro, Cognizant, Internshala, GitHub
 * Frequency: 5+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q19_SortStringCharacters {

    /**
     * APPROACH 1: Counting Sort (Linear O(n) Time, O(1) Aux Space)
     * Time Complexity: O(n)
     * Space Complexity: O(1) - Fixed 256 size array
     * 
     * Logic:
     * - Count frequency of all 256 ASCII characters.
     * - Rebuild string by appending characters in increasing ASCII order.
     * - Outperforms O(n log n) comparison sorts for large strings!
     */
    public static String sortStringCountingSort(String str) {
        if (str == null || str.length() <= 1) return str;

        int[] count = new int[256];
        for (int i = 0; i < str.length(); i++) {
            count[str.charAt(i)]++;
        }

        StringBuilder sb = new StringBuilder(str.length());
        for (int i = 0; i < 256; i++) {
            while (count[i] > 0) {
                sb.append((char) i);
                count[i]--;
            }
        }

        return sb.toString();
    }

    /**
     * APPROACH 2A: Using Arrays.sort() on char array
     * Time Complexity: O(n log n) (Dual-Pivot Quicksort)
     */
    public static String sortStringArraysSort(String str) {
        if (str == null || str.length() <= 1) return str;

        char[] chars = str.toCharArray();
        Arrays.sort(chars);
        return new String(chars);
    }

    /**
     * APPROACH 2B: Using Java 8 Streams
     */
    public static String sortStringStreams(String str) {
        if (str == null || str.length() <= 1) return str;

        return str.chars()
                .sorted()
                .mapToObj(c -> String.valueOf((char) c))
                .collect(Collectors.joining());
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q19: Sort String Characters | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        String[] testCases = {
            "programming",
            "edcba",
            "JavaDeveloper2026",
            "geeksforgeeks"
        };

        for (String test : testCases) {
            String res1 = sortStringCountingSort(test);
            String res2 = sortStringArraysSort(test);
            String res3 = sortStringStreams(test);

            System.out.printf("Input: \"%-18s\" -> [Counting Sort O(n)]: %-18s | [Arrays.sort]: %s%n",
                    test, res1, res2);
        }
    }
}
