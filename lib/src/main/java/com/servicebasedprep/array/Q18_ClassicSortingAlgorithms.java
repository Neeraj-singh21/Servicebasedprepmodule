package com.servicebasedprep.array;

import java.util.Arrays;

/**
 * Question 18: Implement Bubble Sort, Selection Sort, and Insertion Sort; state their time complexities.
 * 
 * Company Tags: TCS Ninja Walk-in, Infosys, Wipro, Cognizant, Internshala
 * Frequency: 6+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q18_ClassicSortingAlgorithms {

    /**
     * 1. BUBBLE SORT (With Optimization Flag)
     * - Best Time: O(n) (When array is already sorted)
     * - Worst & Average Time: O(n^2)
     * - Space: O(1)
     * - Stability: STABLE
     * 
     * How it works: Repeatedly steps through the list, compares adjacent elements, and swaps them if in wrong order.
     */
    public static void bubbleSort(int[] arr) {
        if (arr == null || arr.length <= 1) return;
        int n = arr.length;
        boolean swapped;

        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            // Last i elements are already in place
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            // If no two elements were swapped in inner loop, array is sorted
            if (!swapped) break;
        }
    }

    /**
     * 2. SELECTION SORT
     * - Best, Worst & Average Time: O(n^2)
     * - Space: O(1)
     * - Stability: UNSTABLE (e.g. {4a, 5, 4b, 2} -> 4a swaps with 2, landing after 4b)
     * 
     * How it works: Repeatedly finds the minimum element from the unsorted part and places it at the beginning.
     */
    public static void selectionSort(int[] arr) {
        if (arr == null || arr.length <= 1) return;
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
            }
            if (minIdx != i) {
                int temp = arr[i];
                arr[i] = arr[minIdx];
                arr[minIdx] = temp;
            }
        }
    }

    /**
     * 3. INSERTION SORT
     * - Best Time: O(n) (When array is already sorted)
     * - Worst & Average Time: O(n^2)
     * - Space: O(1)
     * - Stability: STABLE
     * 
     * How it works: Builds the sorted array one item at a time by picking the current element
     * and inserting it into its correct position among previously sorted elements.
     */
    public static void insertionSort(int[] arr) {
        if (arr == null || arr.length <= 1) return;
        int n = arr.length;

        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;

            // Move elements of arr[0..i-1] that are greater than key to one position ahead
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    /**
     * BUILT-IN COMPARISON: Java's Arrays.sort()
     * - Uses Dual-Pivot Quicksort for primitives: O(n log n) average, O(n log n) worst.
     * - Uses TimSort for Objects (Arrays.sort(T[])): O(n log n), Stable, Adaptive.
     */
    public static void builtInSort(int[] arr) {
        if (arr != null) Arrays.sort(arr);
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q18: Classic Sorting Algorithms | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        int[] sample = {64, 25, 12, 22, 11, 90, 34};

        // 1. Bubble Sort
        int[] bArr = sample.clone();
        bubbleSort(bArr);
        System.out.println("1. Bubble Sort    (O(n^2), Best O(n), Stable)  : " + Arrays.toString(bArr));

        // 2. Selection Sort
        int[] sArr = sample.clone();
        selectionSort(sArr);
        System.out.println("2. Selection Sort (O(n^2), Unstable)           : " + Arrays.toString(sArr));

        // 3. Insertion Sort
        int[] iArr = sample.clone();
        insertionSort(iArr);
        System.out.println("3. Insertion Sort (O(n^2), Best O(n), Stable)  : " + Arrays.toString(iArr));

        // 4. Built-in Sort
        int[] jArr = sample.clone();
        builtInSort(jArr);
        System.out.println("4. Arrays.sort()  (Dual-Pivot Quicksort O(n log n)): " + Arrays.toString(jArr));
    }
}
