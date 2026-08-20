package com.servicebasedprep.array;

import java.util.Arrays;
import java.util.stream.IntStream;

/**
 * Question 10: Move all zeroes to the end of an array while maintaining the order of non-zero elements.
 * 
 * Company Tags: TCS, Infosys, Wipro, Cognizant, LeetCode #283, Reddit r/cscareerquestions
 * Frequency: 7+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q10_MoveZeroesToEnd {

    /**
     * APPROACH 1: In-Place Two-Pointer Partition (LeetCode #283 Standard)
     * Time Complexity: O(n) - Single pass
     * Space Complexity: O(1) - In-place modification, zero extra array
     * 
     * Logic:
     * - 'insertPos' tracks the index where the next non-zero element should go.
     * - Loop through array with 'i':
     *   - If arr[i] != 0:
     *     - Swap arr[insertPos] with arr[i] (or overwrite and fill zeroes later).
     *     - Increment insertPos.
     * - This maintains the relative order of all non-zero elements and pushes zeros to the end.
     */
    public static void moveZeroesInPlace(int[] nums) {
        if (nums == null || nums.length <= 1) return;

        int insertPos = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                // Swap if i != insertPos to avoid redundant self-swaps
                if (i != insertPos) {
                    int temp = nums[insertPos];
                    nums[insertPos] = nums[i];
                    nums[i] = temp;
                }
                insertPos++;
            }
        }
    }

    /**
     * APPROACH 2: Using Built-in Methods (Java 8 Streams Partitioning)
     * Time Complexity: O(n)
     * Space Complexity: O(n) - Creates new array
     */
    public static int[] moveZeroesWithStreams(int[] nums) {
        if (nums == null) return new int[0];

        // Concat non-zero stream followed by zero stream
        return IntStream.concat(
                Arrays.stream(nums).filter(x -> x != 0),
                Arrays.stream(nums).filter(x -> x == 0)
        ).toArray();
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q10: Move Zeroes To End | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        int[] arr1 = {0, 1, 0, 3, 12};
        int[] arr2 = {0, 0, 0, 5, 2, 0, 1, 0, 9};
        int[] arr3 = {1, 2, 3, 4}; // No zeroes

        System.out.println("Original Array 1: " + Arrays.toString(arr1));
        moveZeroesInPlace(arr1);
        System.out.println("[Approach 1 - In-Place Two-Pointer Swap]: " + Arrays.toString(arr1));

        System.out.println("\nOriginal Array 2: " + Arrays.toString(arr2));
        int[] streamRes = moveZeroesWithStreams(arr2);
        System.out.println("[Approach 2 - Java 8 Streams Filter/Concat]: " + Arrays.toString(streamRes));

        System.out.println("\nOriginal Array 3 (No Zeroes): " + Arrays.toString(arr3));
        moveZeroesInPlace(arr3);
        System.out.println("Result: " + Arrays.toString(arr3));
    }
}
