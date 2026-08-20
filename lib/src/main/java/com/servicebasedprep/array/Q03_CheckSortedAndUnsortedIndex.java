package com.servicebasedprep.array;

import java.util.Arrays;
import java.util.stream.IntStream;

/**
 * Question 3: Check if an array is sorted (ascending/descending) and return the first unsorted index.
 * 
 * Company Tags: TCS, Infosys, Wipro, GeeksforGeeks, LeetCode Discuss
 * Frequency: 5+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q03_CheckSortedAndUnsortedIndex {

    public static class SortedResult {
        public final boolean isSorted;
        public final String order; // "Ascending", "Descending", "All Elements Equal", "Unsorted"
        public final int firstUnsortedIndex; // -1 if sorted

        public SortedResult(boolean isSorted, String order, int firstUnsortedIndex) {
            this.isSorted = isSorted;
            this.order = order;
            this.firstUnsortedIndex = firstUnsortedIndex;
        }

        @Override
        public String toString() {
            return String.format("{ isSorted: %b, order: '%s', firstUnsortedIndex: %d }",
                    isSorted, order, firstUnsortedIndex);
        }
    }

    /**
     * APPROACH 1: Without Built-in Methods (Direction-Aware Single Pass)
     * Time Complexity: O(n) - Single pass through array
     * Space Complexity: O(1) - Constant auxiliary space
     * 
     * Logic:
     * 1. If length <= 1, array is always sorted.
     * 2. Find first pair of non-equal elements to decide if it's supposed to be Ascending or Descending.
     * 3. Traverse and check if any adjacent pair violates the established order.
     * 4. Return index (i + 1) where the order broke, or -1 if fully sorted.
     */
    public static SortedResult checkSortedAndFirstUnsortedIndex(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return new SortedResult(true, "All Elements Equal / Single Element", -1);
        }

        int n = arr.length;
        // Step 1: Detect intended direction by finding first unequal pair
        int initialDir = 0; // 1 for Ascending, -1 for Descending, 0 for all equal so far
        int startIdx = 0;

        for (int i = 0; i < n - 1; i++) {
            if (arr[i] < arr[i + 1]) {
                initialDir = 1; // Ascending
                startIdx = i;
                break;
            } else if (arr[i] > arr[i + 1]) {
                initialDir = -1; // Descending
                startIdx = i;
                break;
            }
        }

        if (initialDir == 0) {
            // All elements are identical
            return new SortedResult(true, "All Elements Equal", -1);
        }

        // Step 2: Validate the rest of the array with the established direction
        for (int i = startIdx; i < n - 1; i++) {
            if (initialDir == 1 && arr[i] > arr[i + 1]) {
                // Violates Ascending order at index i + 1
                return new SortedResult(false, "Unsorted (Violated Ascending)", i + 1);
            }
            if (initialDir == -1 && arr[i] < arr[i + 1]) {
                // Violates Descending order at index i + 1
                return new SortedResult(false, "Unsorted (Violated Descending)", i + 1);
            }
        }

        return new SortedResult(true, initialDir == 1 ? "Ascending" : "Descending", -1);
    }

    /**
     * APPROACH 2: Using Built-in Methods (Java 8 Streams & Arrays.sort / Arrays.mismatch)
     * Time Complexity: O(n log n) or O(n)
     * Space Complexity: O(n) for copy
     */
    public static int findFirstUnsortedIndexAscendingStream(int[] arr) {
        if (arr == null || arr.length <= 1) return -1;

        // Method 2A: Check ascending order using IntStream.range
        return IntStream.range(0, arr.length - 1)
                .filter(i -> arr[i] > arr[i + 1])
                .map(i -> i + 1) // index of the offending element
                .findFirst()
                .orElse(-1);
    }

    public static int findMismatchWithSortedCopy(int[] arr) {
        if (arr == null || arr.length <= 1) return -1;

        // Method 2B: Clone, sort ascending, and find first mismatch
        int[] sortedCopy = arr.clone();
        Arrays.sort(sortedCopy);
        return Arrays.mismatch(arr, sortedCopy); // returns first index where arr != sortedCopy, or -1
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q03: Check Sorted & First Unsorted Index | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        int[] arr1 = {2, 4, 6, 8, 5, 10, 12};
        int[] arr2 = {90, 70, 50, 60, 30, 10};
        int[] arr3 = {1, 3, 5, 7, 9, 11};
        int[] arr4 = {5, 5, 5, 5};

        System.out.println("Array 1: " + Arrays.toString(arr1));
        System.out.println("Result: " + checkSortedAndFirstUnsortedIndex(arr1));
        System.out.println("Stream Ascending Check: Unsorted at index " + findFirstUnsortedIndexAscendingStream(arr1));

        System.out.println("\nArray 2 (Descending attempt): " + Arrays.toString(arr2));
        System.out.println("Result: " + checkSortedAndFirstUnsortedIndex(arr2));

        System.out.println("\nArray 3 (Fully Sorted Ascending): " + Arrays.toString(arr3));
        System.out.println("Result: " + checkSortedAndFirstUnsortedIndex(arr3));
        System.out.println("Mismatch with sorted copy: " + findMismatchWithSortedCopy(arr3));

        System.out.println("\nArray 4 (All equal): " + Arrays.toString(arr4));
        System.out.println("Result: " + checkSortedAndFirstUnsortedIndex(arr4));
    }
}
