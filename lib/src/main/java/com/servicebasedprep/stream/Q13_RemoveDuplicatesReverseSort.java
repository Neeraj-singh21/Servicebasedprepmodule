package com.servicebasedprep.stream;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Question 13: Use Stream to remove duplicates from a list and sort in reverse order.
 * 
 * Company Tags: TCS, Infosys, Wipro, Cognizant, Hirist, Medium
 * Frequency: 6+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q13_RemoveDuplicatesReverseSort {

    /**
     * APPROACH 1: Traditional Set + Collections.sort Reverse
     * Time Complexity: O(n log n)
     * Space Complexity: O(n)
     */
    public static List<Integer> removeDuplicatesReverseSortTraditional(List<Integer> list) {
        if (list == null) return Collections.emptyList();

        // 1. Remove duplicates using HashSet
        Set<Integer> set = new HashSet<>(list);

        // 2. Convert to list and sort descending
        List<Integer> result = new ArrayList<>(set);
        result.sort(Collections.reverseOrder());

        return result;
    }

    /**
     * APPROACH 2: Java 8 Stream API Pipeline
     * Time Complexity: O(n log n)
     * Space Complexity: O(n)
     */
    public static List<Integer> removeDuplicatesReverseSortStream(List<Integer> list) {
        if (list == null) return Collections.emptyList();

        return list.stream()
                .distinct()                         // removes duplicates based on equals()/hashCode()
                .sorted(Comparator.reverseOrder())  // sorts descending
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q13: Remove Duplicates & Reverse Sort | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        List<Integer> numbers = Arrays.asList(45, 12, 89, 23, 12, 45, 99, 1, 89, 7);
        System.out.println("Original List: " + numbers);

        List<Integer> res1 = removeDuplicatesReverseSortTraditional(numbers);
        List<Integer> res2 = removeDuplicatesReverseSortStream(numbers);

        System.out.println("\n[Approach 1 - Set + Collections.sort]: " + res1);
        System.out.println("[Approach 2 - Stream distinct + sorted]: " + res2);
    }
}
