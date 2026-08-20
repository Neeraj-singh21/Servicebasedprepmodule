package com.servicebasedprep.array;

import java.util.Arrays;

/**
 * Question 15: Sort an array of 0s, 1s, and 2s without using sort() — Dutch National Flag Algorithm (LeetCode #75).
 * 
 * Company Tags: Infosys, TCS Ninja/Digital, Cognizant, Wipro, LeetCode #75, Glassdoor
 * Frequency: 7+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q15_Sort012DutchNationalFlag {

    /**
     * APPROACH 1: Dutch National Flag Algorithm (3-Way Partitioning - Single Pass)
     * Time Complexity: O(n) - Exactly single pass
     * Space Complexity: O(1) - In-place
     * 
     * Invariants / Region Rules:
     * - [0 .. low-1]     -> All 0s
     * - [low .. mid-1]   -> All 1s
     * - [mid .. high]    -> Unsorted / Unknown elements
     * - [high+1 .. n-1]  -> All 2s
     * 
     * Key Trick:
     * - When swapping arr[mid] with arr[low], we increment BOTH low and mid (because we know arr[low] was 1).
     * - When swapping arr[mid] with arr[high], we ONLY decrement high (do NOT increment mid because the new element from high is uninspected).
     */
    public static void sort012DNF(int[] nums) {
        if (nums == null || nums.length <= 1) return;

        int low = 0;
        int mid = 0;
        int high = nums.length - 1;

        while (mid <= high) {
            switch (nums[mid]) {
                case 0:
                    swap(nums, low, mid);
                    low++;
                    mid++;
                    break;
                case 1:
                    mid++;
                    break;
                case 2:
                    swap(nums, mid, high);
                    high--;
                    break;
            }
        }
    }

    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    /**
     * APPROACH 2A: Counting Sort (Two-Pass O(n))
     * Time Complexity: O(n) - 2 passes
     * Space Complexity: O(1)
     */
    public static void sort012Counting(int[] nums) {
        if (nums == null || nums.length <= 1) return;

        int c0 = 0, c1 = 0, c2 = 0;
        for (int num : nums) {
            if (num == 0) c0++;
            else if (num == 1) c1++;
            else c2++;
        }

        int idx = 0;
        while (c0-- > 0) nums[idx++] = 0;
        while (c1-- > 0) nums[idx++] = 1;
        while (c2-- > 0) nums[idx++] = 2;
    }

    /**
     * APPROACH 2B: Using Built-in Arrays.sort()
     * Time Complexity: O(n log n)
     */
    public static void sortWithBuiltIn(int[] nums) {
        if (nums != null) Arrays.sort(nums);
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q15: Sort 0s, 1s, and 2s (DNF) | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        int[] arr1 = {2, 0, 2, 1, 1, 0, 1, 2, 0, 0};
        System.out.println("Original Array: " + Arrays.toString(arr1));

        // Testing Approach 1 (DNF)
        int[] dnfCopy = arr1.clone();
        sort012DNF(dnfCopy);
        System.out.println("\n[Approach 1 - Dutch National Flag (Single Pass O(n), O(1) space)]:");
        System.out.println("Sorted: " + Arrays.toString(dnfCopy));

        // Testing Approach 2A (Counting Sort)
        int[] countCopy = arr1.clone();
        sort012Counting(countCopy);
        System.out.println("\n[Approach 2A - Counting Sort (Two-Pass O(n))]:");
        System.out.println("Sorted: " + Arrays.toString(countCopy));

        // Testing Approach 2B (Arrays.sort)
        int[] builtInCopy = arr1.clone();
        sortWithBuiltIn(builtInCopy);
        System.out.println("\n[Approach 2B - Arrays.sort()]:");
        System.out.println("Sorted: " + Arrays.toString(builtInCopy));
    }
}
