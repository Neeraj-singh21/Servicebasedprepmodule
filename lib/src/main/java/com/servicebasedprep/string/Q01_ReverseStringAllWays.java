package com.servicebasedprep.string;

import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * Question 1: Reverse a String in Java — using StringBuilder, char array, and recursion (all 3 ways).
 * 
 * Company Tags: TCS, Wipro, Infosys, Cognizant, DigitalOcean, Internshala, Glassdoor
 * Frequency: 10+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q01_ReverseStringAllWays {

    /**
     * APPROACH 1A: Two-Pointer Swap on Char Array (Custom / Algorithmic)
     * Time Complexity: O(n)
     * Space Complexity: O(n) to store mutable char array
     */
    public static String reverseWithCharArray(String str) {
        if (str == null || str.length() <= 1) return str;

        char[] chars = str.toCharArray();
        int left = 0;
        int right = chars.length - 1;

        while (left < right) {
            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;
            left++;
            right--;
        }

        return new String(chars);
    }

    /**
     * APPROACH 1B: Pure Recursion (Without Built-in)
     * Time Complexity: O(n^2) due to substring creation in each recursive step
     * Space Complexity: O(n) call stack
     * 
     * Base Case: if string length is 0 or 1, return string.
     * Recursive Step: reverse(substring(1)) + charAt(0).
     */
    public static String reverseWithRecursion(String str) {
        if (str == null || str.length() <= 1) {
            return str;
        }
        return reverseWithRecursion(str.substring(1)) + str.charAt(0);
    }

    /**
     * APPROACH 2A: Using Built-in StringBuilder.reverse() (Most Idiomatic in Production)
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public static String reverseWithStringBuilder(String str) {
        if (str == null) return null;
        return new StringBuilder(str).reverse().toString();
    }

    /**
     * APPROACH 2B: Using Java 8 Streams (Modern Java Approach)
     * Time Complexity: O(n)
     */
    public static String reverseWithStreams(String str) {
        if (str == null) return null;
        return IntStream.range(0, str.length())
                .map(i -> str.charAt(str.length() - 1 - i))
                .mapToObj(c -> String.valueOf((char) c))
                .collect(Collectors.joining());
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q01: Reverse String (All 3+ Ways) | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        String original = "JavaDeveloper2026";
        System.out.println("Original String: " + original);

        System.out.println("\n[Approach 1A - Char Array Two-Pointer]:  " + reverseWithCharArray(original));
        System.out.println("[Approach 1B - Pure Recursion]:          " + reverseWithRecursion(original));
        System.out.println("[Approach 2A - StringBuilder.reverse()]: " + reverseWithStringBuilder(original));
        System.out.println("[Approach 2B - Java 8 Streams]:          " + reverseWithStreams(original));

        // Edge case: empty and single character
        System.out.println("\nEdge Case '':  '" + reverseWithCharArray("") + "'");
        System.out.println("Edge Case 'A': '" + reverseWithCharArray("A") + "'");
    }
}
