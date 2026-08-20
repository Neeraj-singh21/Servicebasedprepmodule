package com.servicebasedprep.array;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Optional;

/**
 * Question 4: Find the second largest element in an array — without sorting.
 * 
 * Company Tags: TCS Ninja/Digital, Infosys DSE, Wipro, Glassdoor, Reddit r/cscareerquestions
 * Frequency: 10+ times (Very high priority for Service-based interviews)
 * 
 * @author Neeraj Singh
 */
public class Q04_SecondLargestElement {

    /**
     * APPROACH 1: Without Sorting (Single Pass Linear Scan)
     * Time Complexity: O(n) - Single traversal
     * Space Complexity: O(1) - Constant auxiliary space
     * 
     * Logic & Pitfall Handling:
     * 1. Initialize largest = Integer.MIN_VALUE and secondLargest = Integer.MIN_VALUE.
     * 2. When arr[i] > largest:
     *    - Old largest becomes new secondLargest.
     *    - Current element becomes new largest.
     * 3. When arr[i] < largest AND arr[i] > secondLargest:
     *    - Only update secondLargest (this strictly prevents duplicate largest from being secondLargest).
     * 4. If secondLargest is still Integer.MIN_VALUE after the loop, return null or indicator (no second largest exists).
     */
    public static Integer findSecondLargestWithoutSorting(int[] arr) {
        if (arr == null || arr.length < 2) {
            return null; // Cannot have a second largest element
        }

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        boolean foundValidSecond = false;

        for (int val : arr) {
            if (val > largest) {
                if (largest != Integer.MIN_VALUE) {
                    secondLargest = largest;
                    foundValidSecond = true;
                }
                largest = val;
            } else if (val > secondLargest && val < largest) {
                secondLargest = val;
                foundValidSecond = true;
            }
        }

        return foundValidSecond ? secondLargest : null;
    }

    /**
     * APPROACH 2: Using Built-in Methods (Java 8 Streams)
     * Time Complexity: O(n log n) due to sorting internally
     * Space Complexity: O(n) for boxing
     * 
     * Logic: distinct() removes duplicate values, sort descending, skip 1 (the largest), get next.
     */
    public static Optional<Integer> findSecondLargestWithStreams(int[] arr) {
        if (arr == null || arr.length < 2) {
            return Optional.empty();
        }

        return Arrays.stream(arr)
                .distinct()
                .boxed()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst();
    }

    public static void main(String[] args) {
        System.out.println("==================================================================");
        System.out.println(" Q04: Find Second Largest Element | Author: Neeraj Singh");
        System.out.println("==================================================================");

        int[][] testCases = {
            {12, 35, 1, 10, 34, 1},       // Standard case -> 34
            {10, 5, 10},                  // Duplicate largest -> 5
            {10, 10, 10},                 // All equal -> null
            {-5, -2, -9, -1, -12},        // All negative -> -2
            {50}                          // Single element -> null
        };

        for (int[] test : testCases) {
            System.out.println("\nInput: " + Arrays.toString(test));
            
            Integer res1 = findSecondLargestWithoutSorting(test);
            System.out.println("-> [Approach 1 - Custom Single Pass]: " + 
                    (res1 != null ? res1 : "No Second Largest Exists"));
            
            Optional<Integer> res2 = findSecondLargestWithStreams(test);
            System.out.println("-> [Approach 2 - Java 8 Stream API]: " + 
                    (res2.isPresent() ? res2.get() : "No Second Largest Exists"));
        }
    }
}
