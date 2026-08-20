package com.servicebasedprep.array;

import java.util.Arrays;
import java.util.stream.IntStream;

/**
 * Question 7: Merge two sorted arrays into a single sorted array without extra space.
 * 
 * Company Tags: TCS, Infosys, Wipro, Cognizant, LeetCode #88, DigitalOcean
 * Frequency: 6+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q07_MergeSortedArrays {

    /**
     * APPROACH 1A: 3-Pointer Backwards Merge (LeetCode #88 Standard)
     * When nums1 has extra space at the end to hold elements of nums2.
     * Time Complexity: O(m + n)
     * Space Complexity: O(1) - In-place
     * 
     * Logic:
     * - Compare largest elements from the back (index m-1 and n-1) and place at the end of nums1 (m+n-1).
     * - Working backwards avoids overwriting valid elements in nums1.
     */
    public static void mergeIntoFirstArrayInPlace(int[] nums1, int m, int[] nums2, int n) {
        int p1 = m - 1; // last valid element in nums1
        int p2 = n - 1; // last element in nums2
        int p = m + n - 1; // insertion index at back of nums1

        while (p1 >= 0 && p2 >= 0) {
            if (nums1[p1] > nums2[p2]) {
                nums1[p] = nums1[p1];
                p1--;
            } else {
                nums1[p] = nums2[p2];
                p2--;
            }
            p--;
        }

        // If elements still remain in nums2, copy them
        while (p2 >= 0) {
            nums1[p] = nums2[p2];
            p2--;
            p--;
        }
    }

    /**
     * APPROACH 1B: Gap Method / Shell Sort Concept (For Two Independent Arrays)
     * Merges arr1 (size m) and arr2 (size n) such that arr1 holds first m sorted elements
     * and arr2 holds remaining n sorted elements, without using ANY extra array!
     * Time Complexity: O((m+n) * log(m+n))
     * Space Complexity: O(1)
     */
    public static void mergeTwoArraysGapMethod(int[] arr1, int[] arr2) {
        int n = arr1.length;
        int m = arr2.length;
        int len = n + m;
        int gap = (len / 2) + (len % 2); // ceil(len / 2)

        while (gap > 0) {
            int left = 0;
            int right = left + gap;

            while (right < len) {
                // Case 1: left in arr1, right in arr1
                if (left < n && right < n) {
                    if (arr1[left] > arr1[right]) {
                        swap(arr1, left, arr1, right);
                    }
                }
                // Case 2: left in arr1, right in arr2
                else if (left < n && right >= n) {
                    if (arr1[left] > arr2[right - n]) {
                        swap(arr1, left, arr2, right - n);
                    }
                }
                // Case 3: left in arr2, right in arr2
                else if (left >= n && right >= n) {
                    if (arr2[left - n] > arr2[right - n]) {
                        swap(arr2, left - n, arr2, right - n);
                    }
                }
                left++;
                right++;
            }

            if (gap == 1) break;
            gap = (gap / 2) + (gap % 2);
        }
    }

    private static void swap(int[] a1, int i1, int[] a2, int i2) {
        int temp = a1[i1];
        a1[i1] = a2[i2];
        a2[i2] = temp;
    }

    /**
     * APPROACH 2: Using Built-in Methods (Java 8 Streams & System.arraycopy + Arrays.sort)
     * Time Complexity: O((m+n) log(m+n))
     * Space Complexity: O(m+n)
     */
    public static int[] mergeWithStreams(int[] arr1, int[] arr2) {
        return IntStream.concat(Arrays.stream(arr1), Arrays.stream(arr2))
                .sorted()
                .toArray();
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q07: Merge Sorted Arrays (In-Place) | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        // Testing Approach 1A (LeetCode #88 style)
        int[] nums1 = {1, 3, 5, 0, 0, 0};
        int[] nums2 = {2, 4, 6};
        System.out.println("nums1: " + Arrays.toString(nums1) + " (m=3)");
        System.out.println("nums2: " + Arrays.toString(nums2) + " (n=3)");
        mergeIntoFirstArrayInPlace(nums1, 3, nums2, 3);
        System.out.println("[Approach 1A - Backwards 3-Pointer]: " + Arrays.toString(nums1));

        // Testing Approach 1B (Gap Method for 2 separate arrays)
        int[] a = {1, 5, 9, 10, 15, 20};
        int[] b = {2, 3, 8, 13};
        System.out.println("\nBefore Gap Merge -> a: " + Arrays.toString(a) + ", b: " + Arrays.toString(b));
        mergeTwoArraysGapMethod(a, b);
        System.out.println("[Approach 1B - Gap Method O(1) space]:");
        System.out.println("a: " + Arrays.toString(a));
        System.out.println("b: " + Arrays.toString(b));

        // Testing Approach 2 (Streams)
        int[] streamMerged = mergeWithStreams(new int[]{1, 4, 7}, new int[]{2, 3, 8});
        System.out.println("\n[Approach 2 - Java 8 Streams Concat & Sort]: " + Arrays.toString(streamMerged));
    }
}
