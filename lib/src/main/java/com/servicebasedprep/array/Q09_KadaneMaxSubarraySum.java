package com.servicebasedprep.array;

import java.util.Arrays;

/**
 * Question 9: Find the subarray with the maximum sum (Kadane's Algorithm - LeetCode #53).
 * 
 * Company Tags: TCS, Infosys, Wipro, Cognizant, Amazon, LeetCode #53, Glassdoor
 * Frequency: 9+ times (Crucial DSA problem)
 * 
 * @author Neeraj Singh
 */
public class Q09_KadaneMaxSubarraySum {

    public static class SubarrayResult {
        public final int maxSum;
        public final int startIndex;
        public final int endIndex;
        public final int[] subarray;

        public SubarrayResult(int maxSum, int startIndex, int endIndex, int[] subarray) {
            this.maxSum = maxSum;
            this.startIndex = startIndex;
            this.endIndex = endIndex;
            this.subarray = subarray;
        }

        @Override
        public String toString() {
            return "Max Sum: " + maxSum + ", Range: [" + startIndex + " to " + endIndex + 
                   "], Subarray: " + Arrays.toString(subarray);
        }
    }

    /**
     * APPROACH 1: Kadane's Algorithm (With Subarray Index Tracking)
     * Time Complexity: O(n) - Single pass
     * Space Complexity: O(1) - Constant auxiliary space
     * 
     * Core Intuition (Kadane's Rule):
     * - At each index 'i', we decide: Should we add arr[i] to the existing running sum,
     *   or start a fresh subarray from arr[i]?
     * - If running sum becomes negative, it can NEVER help future subarrays; so reset it!
     * - Special care: Works seamlessly even when ALL numbers are negative.
     */
    public static SubarrayResult findMaxSubarrayKadane(int[] arr) {
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("Array cannot be empty!");
        }

        int maxSum = arr[0];
        int currentSum = arr[0];

        int start = 0;
        int end = 0;
        int tempStart = 0;

        for (int i = 1; i < arr.length; i++) {
            // Decide whether to extend existing subarray or start fresh from index i
            if (arr[i] > currentSum + arr[i]) {
                currentSum = arr[i];
                tempStart = i;
            } else {
                currentSum += arr[i];
            }

            // Update overall maximum and range
            if (currentSum > maxSum) {
                maxSum = currentSum;
                start = tempStart;
                end = i;
            }
        }

        int[] sub = Arrays.copyOfRange(arr, start, end + 1);
        return new SubarrayResult(maxSum, start, end, sub);
    }

    /**
     * APPROACH 2: Dynamic Programming with Math.max & Java 8 Accumulator
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public static int maxSubArrayDP(int[] nums) {
        if (nums == null || nums.length == 0) return 0;

        int currentMax = nums[0];
        int globalMax = nums[0];

        for (int i = 1; i < nums.length; i++) {
            currentMax = Math.max(nums[i], currentMax + nums[i]);
            globalMax = Math.max(globalMax, currentMax);
        }

        return globalMax;
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q09: Maximum Subarray Sum (Kadane) | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        int[] arr1 = {-2, 1, -3, 4, -1, 2, 1, -5, 4}; // standard -> [4, -1, 2, 1] = 6
        int[] arr2 = {-5, -2, -8, -1, -4};             // all negative -> [-1] = -1
        int[] arr3 = {5, 4, -1, 7, 8};                 // mostly positive -> 23

        System.out.println("Input 1: " + Arrays.toString(arr1));
        System.out.println("Kadane with indices: " + findMaxSubarrayKadane(arr1));
        System.out.println("DP Math.max sum: " + maxSubArrayDP(arr1));

        System.out.println("\nInput 2 (All Negative): " + Arrays.toString(arr2));
        System.out.println("Kadane with indices: " + findMaxSubarrayKadane(arr2));
        System.out.println("DP Math.max sum: " + maxSubArrayDP(arr2));

        System.out.println("\nInput 3: " + Arrays.toString(arr3));
        System.out.println("Kadane with indices: " + findMaxSubarrayKadane(arr3));
    }
}
