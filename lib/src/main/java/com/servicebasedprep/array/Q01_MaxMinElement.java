package com.servicebasedprep.array;

import java.util.Arrays;
import java.util.IntSummaryStatistics;

/**
 * Question 1: Find the maximum and minimum element in an array without using built-in methods,
 * and also using built-in / Stream methods.
 * 
 * Company Tags: TCS, Infosys, Wipro, Cognizant, Accenture, Internshala, DigitalOcean
 * Frequency: 8+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q01_MaxMinElement {

    /**
     * APPROACH 1: Without Built-in Methods (Linear Scan)
     * Time Complexity: O(n) - Single pass (n comparisons)
     * Space Complexity: O(1) - Constant auxiliary space
     * 
     * Logic:
     * - Initialize max and min with the first element arr[0].
     * - Loop from index 1 to n-1.
     * - Update max if current element > max.
     * - Update min if current element < min.
     */
    public static int[] findMaxMinWithoutBuiltIn(int[] arr) {
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("Array must not be null or empty!");
        }

        int max = arr[0];
        int min = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            } else if (arr[i] < min) { // optimization: if element is greater than max, it can't be smaller than min
                min = arr[i];
            }
        }

        return new int[]{min, max};
    }

    /**
     * APPROACH 2: Using Built-in Methods (Java 8 Streams & IntSummaryStatistics)
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     * 
     * Stream API single-pass reduction using summaryStatistics() - interviewers love this!
     */
    public static int[] findMaxMinWithBuiltIn(int[] arr) {
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("Array must not be null or empty!");
        }

        // Method 2A: Using IntSummaryStatistics (Calculates min, max, sum, count in 1 pass)
        IntSummaryStatistics stats = Arrays.stream(arr).summaryStatistics();
        int min = stats.getMin();
        int max = stats.getMax();

        return new int[]{min, max};
    }

    public static void main(String[] args) {
        System.out.println("==========================================================");
        System.out.println(" Q01: Find Max and Min in Array | Author: Neeraj Singh");
        System.out.println("==========================================================");

        int[] testArr = {23, -5, 67, 12, 89, 0, -42, 55};
        System.out.println("Input Array: " + Arrays.toString(testArr));

        // Testing Approach 1
        int[] res1 = findMaxMinWithoutBuiltIn(testArr);
        System.out.println("\n[Approach 1 - Custom Loop]");
        System.out.println("Min Element: " + res1[0]);
        System.out.println("Max Element: " + res1[1]);

        // Testing Approach 2
        int[] res2 = findMaxMinWithBuiltIn(testArr);
        System.out.println("\n[Approach 2 - Java 8 Streams SummaryStatistics]");
        System.out.println("Min Element: " + res2[0]);
        System.out.println("Max Element: " + res2[1]);

        // Edge Case: Single Element Array
        int[] single = {42};
        int[] resSingle = findMaxMinWithoutBuiltIn(single);
        System.out.println("\n[Edge Case - Single Element {42}] -> Min: " + resSingle[0] + ", Max: " + resSingle[1]);
    }
}
