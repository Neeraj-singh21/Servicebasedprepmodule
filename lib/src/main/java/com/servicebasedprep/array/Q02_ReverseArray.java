package com.servicebasedprep.array;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * Question 2: Reverse an array in-place without extra space,
 * and also using built-in methods / Collections / Streams.
 * 
 * Company Tags: TCS, Infosys, Wipro, Cognizant, Reddit r/javahelp, W3Schools, Internshala
 * Frequency: 9+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q02_ReverseArray {

    /**
     * APPROACH 1: In-Place Two-Pointer Swap (No Extra Space)
     * Time Complexity: O(n) - Exactly n/2 iterations
     * Space Complexity: O(1) - Constant auxiliary memory (only 1 temp variable)
     * 
     * Logic:
     * - Pointer 'start' at 0, 'end' at length - 1.
     * - Swap arr[start] and arr[end].
     * - Increment start, decrement end until start >= end.
     */
    public static void reverseInPlace(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }

        int start = 0;
        int end = arr.length - 1;

        while (start < end) {
            // Swap without extra data structures
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start++;
            end--;
        }
    }

    /**
     * APPROACH 2: Using Built-in Methods (Collections.reverse & Java 8 Streams)
     * Time Complexity: O(n)
     * Space Complexity: O(n) for boxing / list wrapper
     * 
     * Great to show mastery of Collections framework & Streams in Java.
     */
    public static int[] reverseWithStreams(int[] arr) {
        if (arr == null) return null;

        // Method 2A: Using IntStream mapping by index
        return IntStream.rangeClosed(1, arr.length)
                .map(i -> arr[arr.length - i])
                .toArray();
    }

    public static void reverseWithCollections(Integer[] arr) {
        // Method 2B: Using Collections.reverse()
        List<Integer> list = Arrays.asList(arr);
        Collections.reverse(list);
    }

    public static void main(String[] args) {
        System.out.println("==========================================================");
        System.out.println(" Q02: Reverse Array In-Place | Author: Neeraj Singh");
        System.out.println("==========================================================");

        int[] arr1 = {10, 20, 30, 40, 50, 60};
        System.out.println("Original Array: " + Arrays.toString(arr1));

        // Testing Approach 1 (In-place)
        reverseInPlace(arr1);
        System.out.println("\n[Approach 1 - In-place Two-Pointer Swap]:");
        System.out.println("Reversed Array: " + Arrays.toString(arr1));

        // Testing Approach 2 (Streams)
        int[] arr2 = {1, 2, 3, 4, 5};
        int[] reversedStream = reverseWithStreams(arr2);
        System.out.println("\n[Approach 2 - Java 8 IntStream]:");
        System.out.println("Original: " + Arrays.toString(arr2));
        System.out.println("Reversed: " + Arrays.toString(reversedStream));

        // Testing Approach 2 (Collections.reverse)
        Integer[] arr3 = {100, 200, 300, 400};
        reverseWithCollections(arr3);
        System.out.println("\n[Approach 2 - Collections.reverse()]:");
        System.out.println("Reversed: " + Arrays.toString(arr3));
    }
}
