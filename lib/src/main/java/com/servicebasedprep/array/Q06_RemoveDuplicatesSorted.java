package com.servicebasedprep.array;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

/**
 * Question 6: Remove duplicates from a sorted array in-place and return the new length.
 * 
 * Company Tags: TCS, Infosys, Cognizant, Wipro, LeetCode #26, Reddit r/javahelp
 * Frequency: 8+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q06_RemoveDuplicatesSorted {

    /**
     * APPROACH 1: Two-Pointer In-Place Overwrite (LeetCode #26 Standard)
     * Time Complexity: O(n) - Single pass
     * Space Complexity: O(1) - In-place modification, zero extra array allocation
     * 
     * Logic:
     * - 'i' (slow pointer): Tracks index of the last placed unique element.
     * - 'j' (fast pointer): Scans through the array from 1 to n-1.
     * - Whenever arr[j] != arr[i], we found a new unique number.
     *   We increment 'i' and place arr[j] at arr[i].
     * - The new unique length is (i + 1).
     */
    public static int removeDuplicatesInPlace(int[] nums) {
        if (nums == null || nums.length == 0) return 0;
        if (nums.length == 1) return 1;

        int i = 0; // index of last unique element

        for (int j = 1; j < nums.length; j++) {
            if (nums[j] != nums[i]) {
                i++;
                nums[i] = nums[j];
            }
        }

        return i + 1; // new length
    }

    /**
     * APPROACH 2: Using Built-in Methods (Java 8 Streams & LinkedHashSet)
     * Time Complexity: O(n)
     * Space Complexity: O(n) - Creates new distinct array / collection
     */
    public static int[] removeDuplicatesWithStreams(int[] nums) {
        if (nums == null) return new int[0];
        return Arrays.stream(nums).distinct().toArray();
    }

    public static int[] removeDuplicatesWithLinkedHashSet(int[] nums) {
        if (nums == null) return new int[0];
        Set<Integer> uniqueSet = new LinkedHashSet<>();
        for (int num : nums) {
            uniqueSet.add(num);
        }
        return uniqueSet.stream().mapToInt(Integer::intValue).toArray();
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q06: Remove Duplicates from Sorted Array | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        int[] sortedArr = {1, 1, 2, 2, 3, 4, 4, 5, 5, 5, 6};
        System.out.println("Original Sorted Array: " + Arrays.toString(sortedArr));

        // Testing Approach 1 (In-Place)
        int[] arrCopy = sortedArr.clone();
        int newLength = removeDuplicatesInPlace(arrCopy);
        System.out.println("\n[Approach 1 - In-Place Two-Pointer]:");
        System.out.println("New Length: " + newLength);
        System.out.print("Array elements up to new length: [");
        for (int k = 0; k < newLength; k++) {
            System.out.print(arrCopy[k] + (k < newLength - 1 ? ", " : ""));
        }
        System.out.println("]");

        // Testing Approach 2 (Java 8 Streams)
        int[] distinctStream = removeDuplicatesWithStreams(sortedArr);
        System.out.println("\n[Approach 2 - Java 8 Streams distinct()]:");
        System.out.println("Distinct Array: " + Arrays.toString(distinctStream));
        System.out.println("Length: " + distinctStream.length);
    }
}
