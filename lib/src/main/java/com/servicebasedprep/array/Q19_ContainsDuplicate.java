package com.servicebasedprep.array;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * Question 19: Check whether an array contains any duplicates (LeetCode #217).
 * 
 * Company Tags: TCS Ninja, Infosys, Wipro, Cognizant, LeetCode #217, Reddit r/javahelp
 * Frequency: 6+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q19_ContainsDuplicate {

    /**
     * APPROACH 1A: HashSet Single-Pass with Early Exit (Most Optimal)
     * Time Complexity: O(n) - Average O(1) per lookup
     * Space Complexity: O(n)
     * 
     * Logic:
     * - Set.add(x) returns false if x was already in the set.
     * - As soon as it returns false, return true immediately (no need to scan remainder).
     */
    public static boolean containsDuplicateSet(int[] nums) {
        if (nums == null || nums.length <= 1) return false;

        Set<Integer> seen = new HashSet<>();
        for (int num : nums) {
            if (!seen.add(num)) {
                return true; // Found duplicate immediately
            }
        }
        return false;
    }

    /**
     * APPROACH 1B: In-Place Sorting (No Extra Memory)
     * Time Complexity: O(n log n)
     * Space Complexity: O(1) auxiliary space (if modifying input array is allowed)
     */
    public static boolean containsDuplicateSorting(int[] nums) {
        if (nums == null || nums.length <= 1) return false;

        int[] copy = nums.clone();
        Arrays.sort(copy);

        for (int i = 0; i < copy.length - 1; i++) {
            if (copy[i] == copy[i + 1]) {
                return true;
            }
        }
        return false;
    }

    /**
     * APPROACH 2: Using Java 8 Streams (distinct count comparison)
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public static boolean containsDuplicateStream(int[] nums) {
        if (nums == null || nums.length <= 1) return false;
        return Arrays.stream(nums).distinct().count() != nums.length;
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q19: Contains Duplicate Check | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        int[] test1 = {1, 2, 3, 1};             // -> true
        int[] test2 = {1, 2, 3, 4};             // -> false
        int[] test3 = {1, 1, 1, 3, 3, 4, 3, 2, 4, 2}; // -> true

        System.out.println("Array 1 " + Arrays.toString(test1) + ":");
        System.out.println("  [Approach 1A - HashSet Early Exit]: " + containsDuplicateSet(test1));
        System.out.println("  [Approach 1B - Sorting Check]:      " + containsDuplicateSorting(test1));
        System.out.println("  [Approach 2  - Java 8 Stream]:       " + containsDuplicateStream(test1));

        System.out.println("\nArray 2 " + Arrays.toString(test2) + ":");
        System.out.println("  [Approach 1A - HashSet Early Exit]: " + containsDuplicateSet(test2));
        System.out.println("  [Approach 2  - Java 8 Stream]:       " + containsDuplicateStream(test2));
    }
}
