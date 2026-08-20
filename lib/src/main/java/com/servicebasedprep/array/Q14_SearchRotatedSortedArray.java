package com.servicebasedprep.array;

import java.util.Arrays;
import java.util.stream.IntStream;

/**
 * Question 14: Search in a rotated sorted array (binary search variant - LeetCode #33).
 * 
 * Company Tags: TCS Digital/Prime, Infosys SP, Cognizant GenC Elevate, LeetCode #33
 * Frequency: 5+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q14_SearchRotatedSortedArray {

    /**
     * APPROACH 1: Modified Binary Search (Single Pass O(log n))
     * Time Complexity: O(log n)
     * Space Complexity: O(1)
     * 
     * Core Principle:
     * - In a rotated sorted array, whenever you pick the 'mid' element,
     *   at least ONE of the two halves (left [low..mid] or right [mid..high]) is ALWAYS normally sorted!
     * - 1. Identify which half is sorted.
     * - 2. Check if target falls within the bounds of that sorted half.
     * - 3. Adjust low or high accordingly.
     */
    public static int searchInRotatedArray(int[] nums, int target) {
        if (nums == null || nums.length == 0) return -1;

        int low = 0;
        int high = nums.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (nums[mid] == target) {
                return mid;
            }

            // Case A: Left half [low..mid] is strictly sorted
            if (nums[low] <= nums[mid]) {
                if (target >= nums[low] && target < nums[mid]) {
                    high = mid - 1; // Target lies in the left sorted half
                } else {
                    low = mid + 1;  // Target lies in the right half
                }
            }
            // Case B: Right half [mid..high] is strictly sorted
            else {
                if (target > nums[mid] && target <= nums[high]) {
                    low = mid + 1;  // Target lies in the right sorted half
                } else {
                    high = mid - 1; // Target lies in the left half
                }
            }
        }

        return -1; // Target not found
    }

    /**
     * APPROACH 2: Find Pivot + Arrays.binarySearch() / Stream Linear Search
     * Time Complexity: O(log n) with binary search, O(n) with stream
     */
    public static int searchWithPivotAndBinarySearch(int[] nums, int target) {
        if (nums == null || nums.length == 0) return -1;

        // Step 1: Find index of minimum element (pivot) using binary search
        int low = 0, high = nums.length - 1;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] > nums[high]) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        int pivot = low; // pivot is index of smallest element

        // Step 2: Binary search in appropriate half using Arrays.binarySearch
        int result = Arrays.binarySearch(nums, 0, pivot, target);
        if (result >= 0) return result;

        result = Arrays.binarySearch(nums, pivot, nums.length, target);
        return result >= 0 ? result : -1;
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q14: Search in Rotated Sorted Array | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        int[] nums = {4, 5, 6, 7, 0, 1, 2};
        int target1 = 0;
        int target2 = 3;

        System.out.println("Rotated Sorted Array: " + Arrays.toString(nums));

        // Testing Target 1 (0)
        System.out.println("\nTarget: " + target1);
        System.out.println("[Approach 1 - Modified Binary Search O(log n)]: Index = " + searchInRotatedArray(nums, target1));
        System.out.println("[Approach 2 - Pivot + Arrays.binarySearch]:     Index = " + searchWithPivotAndBinarySearch(nums, target1));

        // Testing Target 2 (3 - not in array)
        System.out.println("\nTarget: " + target2);
        System.out.println("[Approach 1 - Modified Binary Search O(log n)]: Index = " + searchInRotatedArray(nums, target2));
        System.out.println("[Approach 2 - Pivot + Arrays.binarySearch]:     Index = " + searchWithPivotAndBinarySearch(nums, target2));
    }
}
