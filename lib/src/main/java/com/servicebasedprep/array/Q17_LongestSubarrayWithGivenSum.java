package com.servicebasedprep.array;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * Question 17: Find the longest sub-array with a given sum (Sliding Window & Prefix Sum).
 * 
 * Company Tags: TCS, Infosys, Cognizant, Wipro, GeeksforGeeks, Reddit r/learnprogramming
 * Frequency: 5+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q17_LongestSubarrayWithGivenSum {

    public static class LongestSubarrayResult {
        public final int maxLength;
        public final int startIndex;
        public final int endIndex;
        public final int[] subarray;

        public LongestSubarrayResult(int maxLength, int startIndex, int endIndex, int[] subarray) {
            this.maxLength = maxLength;
            this.startIndex = startIndex;
            this.endIndex = endIndex;
            this.subarray = subarray;
        }

        @Override
        public String toString() {
            return "Max Length: " + maxLength + ", Range: [" + startIndex + " to " + endIndex + 
                   "], Subarray: " + Arrays.toString(subarray);
        }
    }

    /**
     * APPROACH 1A: Prefix Sum + HashMap (Universal: Handles Positives, Negatives, and Zeros)
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     * 
     * Logic:
     * - Let prefixSum[i] be the sum from index 0 to i.
     * - If prefixSum[i] == K, subarray from 0 to i has sum K (length = i + 1).
     * - If prefixSum[i] - K exists in map at index 'prevIdx', then subarray from (prevIdx + 1) to i has sum K!
     * - We only insert prefixSum into map if it is NOT already present (to maximize the subarray length).
     */
    public static LongestSubarrayResult findLongestSubarrayWithSumPrefixMap(int[] arr, int targetSum) {
        if (arr == null || arr.length == 0) {
            return new LongestSubarrayResult(0, -1, -1, new int[0]);
        }

        Map<Long, Integer> prefixMap = new HashMap<>(); // prefixSum -> first index seen
        long currentSum = 0;
        int maxLen = 0;
        int bestStart = -1;
        int bestEnd = -1;

        for (int i = 0; i < arr.length; i++) {
            currentSum += arr[i];

            if (currentSum == targetSum) {
                maxLen = i + 1;
                bestStart = 0;
                bestEnd = i;
            }

            long complement = currentSum - targetSum;
            if (prefixMap.containsKey(complement)) {
                int prevIndex = prefixMap.get(complement);
                int length = i - prevIndex;
                if (length > maxLen) {
                    maxLen = length;
                    bestStart = prevIndex + 1;
                    bestEnd = i;
                }
            }

            // Store prefixSum only if not already present to keep the earliest index
            if (!prefixMap.containsKey(currentSum)) {
                prefixMap.put(currentSum, i);
            }
        }

        int[] sub = (maxLen > 0) ? Arrays.copyOfRange(arr, bestStart, bestEnd + 1) : new int[0];
        return new LongestSubarrayResult(maxLen, bestStart, bestEnd, sub);
    }

    /**
     * APPROACH 1B: Two-Pointer Sliding Window (Optimal for Non-Negative Elements ONLY)
     * Time Complexity: O(n) - left and right pointers both move forward at most n steps
     * Space Complexity: O(1)
     */
    public static int findLongestSubarrayPositivesOnly(int[] arr, int targetSum) {
        if (arr == null || arr.length == 0) return 0;

        int left = 0;
        int right = 0;
        long currentSum = 0;
        int maxLen = 0;

        while (right < arr.length) {
            currentSum += arr[right];

            while (left <= right && currentSum > targetSum) {
                currentSum -= arr[left];
                left++;
            }

            if (currentSum == targetSum) {
                maxLen = Math.max(maxLen, right - left + 1);
            }

            right++;
        }

        return maxLen;
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q17: Longest Subarray With Given Sum | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        int[] arr1 = {10, 5, 2, 7, 1, 9};
        int target1 = 15; // [5, 2, 7, 1] length 4

        int[] arr2 = {-1, 2, 3, -2, 1, 4, -3};
        int target2 = 4; // with negatives

        System.out.println("Array 1: " + Arrays.toString(arr1) + ", Target: " + target1);
        System.out.println("[Approach 1A - PrefixSum + HashMap]: " + 
                findLongestSubarrayWithSumPrefixMap(arr1, target1));
        System.out.println("[Approach 1B - Sliding Window (Positives)]: Length = " + 
                findLongestSubarrayPositivesOnly(arr1, target1));

        System.out.println("\nArray 2 (Contains Negatives): " + Arrays.toString(arr2) + ", Target: " + target2);
        System.out.println("[Approach 1A - PrefixSum + HashMap]: " + 
                findLongestSubarrayWithSumPrefixMap(arr2, target2));
    }
}
