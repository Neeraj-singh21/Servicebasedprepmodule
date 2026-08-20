package com.servicebasedprep.string;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Question 6: Remove duplicate characters from a string while preserving order.
 * 
 * Company Tags: TCS, Infosys, Cognizant, Wipro, Internshala, LinkedIn
 * Frequency: 7+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q06_RemoveDuplicateChars {

    /**
     * APPROACH 1: Boolean Visited Array + StringBuilder (Optimal O(n) Time, O(1) Aux Space)
     * Time Complexity: O(n)
     * Space Complexity: O(1) - Fixed 256 boolean array
     * 
     * Logic:
     * - boolean seen[256] tracks characters encountered so far.
     * - If seen[c] == false, mark seen[c] = true and append c to StringBuilder.
     * - Insertion order is naturally preserved.
     */
    public static String removeDuplicatesVisitedArray(String str) {
        if (str == null || str.length() <= 1) return str;

        boolean[] seen = new boolean[256];
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (!seen[c]) {
                seen[c] = true;
                sb.append(c);
            }
        }

        return sb.toString();
    }

    /**
     * APPROACH 2A: Using LinkedHashSet (Maintains Insertion Order)
     * Time Complexity: O(n)
     * Space Complexity: O(k)
     */
    public static String removeDuplicatesLinkedHashSet(String str) {
        if (str == null || str.length() <= 1) return str;

        Set<Character> set = new LinkedHashSet<>();
        for (char c : str.toCharArray()) {
            set.add(c);
        }

        StringBuilder sb = new StringBuilder();
        for (char c : set) {
            sb.append(c);
        }

        return sb.toString();
    }

    /**
     * APPROACH 2B: Using Java 8 Streams distinct()
     * Time Complexity: O(n)
     */
    public static String removeDuplicatesStream(String str) {
        if (str == null || str.length() <= 1) return str;

        return str.chars()
                .distinct()
                .mapToObj(c -> String.valueOf((char) c))
                .collect(Collectors.joining());
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q06: Remove Duplicate Characters | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        String[] testCases = {
            "programming",
            "banana",
            "geeksforgeeks",
            "aabbccddeeff",
            "JavaDeveloper"
        };

        for (String test : testCases) {
            String res1 = removeDuplicatesVisitedArray(test);
            String res2 = removeDuplicatesLinkedHashSet(test);
            String res3 = removeDuplicatesStream(test);

            System.out.printf("Input: \"%-15s\" -> [Visited Array]: %-12s | [Set]: %-12s | [Stream]: %s%n",
                    test, res1, res2, res3);
        }
    }
}
