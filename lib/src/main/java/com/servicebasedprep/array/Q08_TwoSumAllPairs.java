package com.servicebasedprep.array;

import java.util.*;

/**
 * Question 8: Find all pairs in an array whose sum equals a given target (Two-Sum Problem).
 * 
 * Company Tags: TCS, Infosys, Wipro, Cognizant, Accenture, LeetCode #1, Glassdoor
 * Frequency: 10+ times (Extremely popular)
 * 
 * @author Neeraj Singh
 */
public class Q08_TwoSumAllPairs {

    /**
     * APPROACH 1A: HashMap Complement Lookup (For Unsorted Array)
     * Time Complexity: O(n) - Single pass
     * Space Complexity: O(n) - HashSet / HashMap for seen elements
     * 
     * Logic:
     * - For each element 'num', its required partner is 'complement = target - num'.
     * - If complement is already in our seen set, we found a pair (num, complement).
     * - We store pairs in a Set of sorted pairs to avoid duplicates like (2, 4) and (4, 2).
     */
    public static List<List<Integer>> findAllPairsUsingHashMap(int[] arr, int target) {
        List<List<Integer>> result = new ArrayList<>();
        if (arr == null || arr.length < 2) return result;

        Set<Integer> seen = new HashSet<>();
        Set<String> uniquePairCheck = new HashSet<>();

        for (int num : arr) {
            int complement = target - num;
            if (seen.contains(complement)) {
                int first = Math.min(num, complement);
                int second = Math.max(num, complement);
                String key = first + ":" + second;

                if (!uniquePairCheck.contains(key)) {
                    uniquePairCheck.add(key);
                    result.add(Arrays.asList(first, second));
                }
            }
            seen.add(num);
        }

        return result;
    }

    /**
     * APPROACH 1B: Two-Pointer Technique (On Sorted Array)
     * Time Complexity: O(n log n) if array needs sorting, or O(n) if already sorted
     * Space Complexity: O(1) auxiliary space (excluding result list)
     * 
     * Logic:
     * - Sort the array.
     * - 'left' pointer at 0, 'right' pointer at n-1.
     * - If sum == target: add pair, increment left, decrement right, skip duplicate elements.
     * - If sum < target: left++
     * - If sum > target: right--
     */
    public static List<List<Integer>> findAllPairsTwoPointer(int[] arr, int target) {
        List<List<Integer>> result = new ArrayList<>();
        if (arr == null || arr.length < 2) return result;

        int[] copy = arr.clone();
        Arrays.sort(copy);

        int left = 0;
        int right = copy.length - 1;

        while (left < right) {
            int currentSum = copy[left] + copy[right];

            if (currentSum == target) {
                result.add(Arrays.asList(copy[left], copy[right]));

                // Skip duplicate elements on left and right to prevent duplicate pairs in output
                int currentLeft = copy[left];
                int currentRight = copy[right];
                while (left < right && copy[left] == currentLeft) left++;
                while (left < right && copy[right] == currentRight) right--;
            } else if (currentSum < target) {
                left++;
            } else {
                right--;
            }
        }

        return result;
    }

    /**
     * APPROACH 2: Using Built-in Collections / Index Map for Index Pairs
     * Returns pairs of indices [i, j] such that arr[i] + arr[j] == target.
     */
    public static Map<Integer, Integer> findIndexPairsWithMap(int[] arr, int target) {
        Map<Integer, Integer> indexMap = new HashMap<>(); // value -> index
        Map<Integer, Integer> pairIndices = new LinkedHashMap<>();

        for (int i = 0; i < arr.length; i++) {
            int complement = target - arr[i];
            if (indexMap.containsKey(complement)) {
                pairIndices.put(indexMap.get(complement), i);
            }
            indexMap.put(arr[i], i);
        }

        return pairIndices;
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q08: Two Sum All Pairs | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        int[] arr = {2, 4, 3, 5, 6, -2, 4, 7, 8, 9};
        int target = 7;
        System.out.println("Array: " + Arrays.toString(arr));
        System.out.println("Target Sum: " + target);

        // Testing Approach 1A (HashMap)
        List<List<Integer>> pairs1 = findAllPairsUsingHashMap(arr, target);
        System.out.println("\n[Approach 1A - HashMap Complement Lookup O(n)]:");
        System.out.println("Pairs: " + pairs1);

        // Testing Approach 1B (Two-Pointer on Sorted)
        List<List<Integer>> pairs2 = findAllPairsTwoPointer(arr, target);
        System.out.println("\n[Approach 1B - Two-Pointer Technique O(n log n)]:");
        System.out.println("Pairs: " + pairs2);

        // Testing Approach 2 (Index Pairs)
        Map<Integer, Integer> indexPairs = findIndexPairsWithMap(arr, target);
        System.out.println("\n[Approach 2 - Index Pairs Map (index1 -> index2)]:");
        indexPairs.forEach((idx1, idx2) -> 
            System.out.println("Indices: [" + idx1 + ", " + idx2 + "] -> Values: (" + arr[idx1] + " + " + arr[idx2] + " = " + target + ")")
        );
    }
}
