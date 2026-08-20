package com.servicebasedprep.array;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Question 13: Find the intersection and union of two arrays (LeetCode #349/#350).
 * 
 * Company Tags: TCS, Infosys, Wipro, Cognizant, LeetCode #349, GitHub Interview Repos
 * Frequency: 5+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q13_IntersectionAndUnion {

    /**
     * APPROACH 1A: Two-Pointer Intersection (On Sorted Arrays, No Extra Set)
     * Time Complexity: O(n log n + m log m) or O(n + m) if already sorted
     * Space Complexity: O(1) auxiliary space (excluding result list)
     */
    public static int[] findIntersectionTwoPointer(int[] a, int[] b) {
        int[] sortedA = a.clone();
        int[] sortedB = b.clone();
        Arrays.sort(sortedA);
        Arrays.sort(sortedB);

        int i = 0, j = 0;
        List<Integer> result = new ArrayList<>();

        while (i < sortedA.length && j < sortedB.length) {
            if (sortedA[i] < sortedB[j]) {
                i++;
            } else if (sortedA[i] > sortedB[j]) {
                j++;
            } else {
                // Both are equal; add unique to result
                if (result.isEmpty() || result.get(result.size() - 1) != sortedA[i]) {
                    result.add(sortedA[i]);
                }
                i++;
                j++;
            }
        }

        return result.stream().mapToInt(Integer::intValue).toArray();
    }

    /**
     * APPROACH 1B: Two-Pointer Union (On Sorted Arrays, No Extra Set)
     * Time Complexity: O(n log n + m log m)
     * Space Complexity: O(1) auxiliary space
     */
    public static int[] findUnionTwoPointer(int[] a, int[] b) {
        int[] sortedA = a.clone();
        int[] sortedB = b.clone();
        Arrays.sort(sortedA);
        Arrays.sort(sortedB);

        int i = 0, j = 0;
        List<Integer> result = new ArrayList<>();

        while (i < sortedA.length && j < sortedB.length) {
            int val;
            if (sortedA[i] < sortedB[j]) {
                val = sortedA[i++];
            } else if (sortedA[i] > sortedB[j]) {
                val = sortedB[j++];
            } else {
                val = sortedA[i++];
                j++;
            }

            if (result.isEmpty() || result.get(result.size() - 1) != val) {
                result.add(val);
            }
        }

        while (i < sortedA.length) {
            if (result.isEmpty() || result.get(result.size() - 1) != sortedA[i]) {
                result.add(sortedA[i]);
            }
            i++;
        }

        while (j < sortedB.length) {
            if (result.isEmpty() || result.get(result.size() - 1) != sortedB[j]) {
                result.add(sortedB[j]);
            }
            j++;
        }

        return result.stream().mapToInt(Integer::intValue).toArray();
    }

    /**
     * APPROACH 2: Using Built-in Collections (HashSet retainAll / addAll)
     * Time Complexity: O(n + m)
     * Space Complexity: O(n + m)
     */
    public static int[] findIntersectionWithSet(int[] a, int[] b) {
        Set<Integer> setA = Arrays.stream(a).boxed().collect(Collectors.toSet());
        Set<Integer> setB = Arrays.stream(b).boxed().collect(Collectors.toSet());

        setA.retainAll(setB); // Keep only common elements
        return setA.stream().mapToInt(Integer::intValue).toArray();
    }

    public static int[] findUnionWithSet(int[] a, int[] b) {
        Set<Integer> unionSet = new TreeSet<>(); // sorted unique union
        for (int num : a) unionSet.add(num);
        for (int num : b) unionSet.add(num);
        return unionSet.stream().mapToInt(Integer::intValue).toArray();
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q13: Intersection & Union of Two Arrays | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        int[] a = {1, 2, 2, 3, 4, 7, 8};
        int[] b = {2, 2, 4, 6, 7, 8, 10};

        System.out.println("Array A: " + Arrays.toString(a));
        System.out.println("Array B: " + Arrays.toString(b));

        // Testing Approach 1
        System.out.println("\n[Approach 1 - Two Pointer on Sorted Arrays]:");
        System.out.println("Intersection: " + Arrays.toString(findIntersectionTwoPointer(a, b)));
        System.out.println("Union:        " + Arrays.toString(findUnionTwoPointer(a, b)));

        // Testing Approach 2
        System.out.println("\n[Approach 2 - Built-in Set Collections]:");
        System.out.println("Intersection: " + Arrays.toString(findIntersectionWithSet(a, b)));
        System.out.println("Union:        " + Arrays.toString(findUnionWithSet(a, b)));
    }
}
