package com.servicebasedprep.array;

import java.util.Arrays;
import java.util.BitSet;
import java.util.stream.IntStream;

/**
 * Question 11: Find the missing number from an array of 1 to N (with and without XOR method).
 * 
 * Company Tags: TCS, Infosys, Wipro, Cognizant, LeetCode #268, GitHub Interview Sheets
 * Frequency: 8+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q11_MissingNumber1ToN {

    /**
     * APPROACH 1A: XOR Method (Most Optimal - Zero Risk of Integer Overflow!)
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     * 
     * Principle:
     * - a ^ a = 0
     * - a ^ 0 = a
     * - If we XOR all numbers from 1 to N, and also XOR all elements in the array,
     *   all present numbers will cancel out (become 0), leaving ONLY the missing number!
     */
    public static int findMissingNumberXOR(int[] arr, int n) {
        int xorFull = 0;
        int xorArr = 0;

        // XOR all numbers from 1 to N
        for (int i = 1; i <= n; i++) {
            xorFull ^= i;
        }

        // XOR all numbers present in array
        for (int num : arr) {
            xorArr ^= num;
        }

        return xorFull ^ xorArr;
    }

    /**
     * APPROACH 1B: Mathematical Gauss Formula
     * Formula: Sum(1 to N) = N * (N + 1) / 2
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     * 
     * Pro Tip: Use 'long' for expectedSum to avoid integer overflow for large N!
     */
    public static int findMissingNumberMath(int[] arr, int n) {
        long expectedSum = ((long) n * (n + 1)) / 2;
        long actualSum = 0;

        for (int num : arr) {
            actualSum += num;
        }

        return (int) (expectedSum - actualSum);
    }

    /**
     * APPROACH 2: Using Built-in Methods (Java 8 Streams & BitSet)
     * Time Complexity: O(n)
     */
    public static int findMissingNumberStreams(int[] arr, int n) {
        long expectedSum = IntStream.rangeClosed(1, n).asLongStream().sum();
        long actualSum = Arrays.stream(arr).asLongStream().sum();
        return (int) (expectedSum - actualSum);
    }

    public static int findMissingNumberBitSet(int[] arr, int n) {
        BitSet bitSet = new BitSet(n + 1);
        for (int num : arr) {
            bitSet.set(num);
        }
        // Find first clear bit starting from 1
        return bitSet.nextClearBit(1);
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q11: Find Missing Number (1 to N) | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        int[] arr = {1, 2, 4, 6, 3, 7, 8}; // N = 8, missing = 5
        int n = 8;

        System.out.println("Array: " + Arrays.toString(arr) + ", N: " + n);

        int missingXOR = findMissingNumberXOR(arr, n);
        System.out.println("\n[Approach 1A - XOR Method]: " + missingXOR);

        int missingMath = findMissingNumberMath(arr, n);
        System.out.println("[Approach 1B - Gauss Sum Formula]: " + missingMath);

        int missingStream = findMissingNumberStreams(arr, n);
        System.out.println("[Approach 2A - Java 8 Streams]: " + missingStream);

        int missingBitSet = findMissingNumberBitSet(arr, n);
        System.out.println("[Approach 2B - Java BitSet]: " + missingBitSet);
    }
}
