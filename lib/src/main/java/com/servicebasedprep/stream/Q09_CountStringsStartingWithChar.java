package com.servicebasedprep.stream;

import java.util.Arrays;
import java.util.List;

/**
 * Question 9: Find the count of strings starting with a given character using Stream filter.
 * 
 * Company Tags: TCS, Infosys, Wipro, Cognizant, Hirist, Medium
 * Frequency: 6+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q09_CountStringsStartingWithChar {

    /**
     * APPROACH 1: Traditional For-Loop Counter
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public static long countStartingWithTraditional(List<String> list, char prefix) {
        if (list == null || list.isEmpty()) return 0;

        char lowerPrefix = Character.toLowerCase(prefix);
        long count = 0;

        for (String str : list) {
            if (str != null && !str.isEmpty() && Character.toLowerCase(str.charAt(0)) == lowerPrefix) {
                count++;
            }
        }

        return count;
    }

    /**
     * APPROACH 2: Java 8 Stream API (filter + count)
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public static long countStartingWithStream(List<String> list, char prefix) {
        if (list == null || list.isEmpty()) return 0;

        String prefixStr = String.valueOf(prefix);

        return list.stream()
                .filter(s -> s != null && !s.isEmpty())
                .filter(s -> s.toLowerCase().startsWith(prefixStr.toLowerCase()))
                .count();
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q09: Count Strings Starting With Character | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        List<String> fruits = Arrays.asList("Apple", "Avocado", "Banana", "Apricot", "Cherry", "almond", null, "");
        char target = 'A';

        System.out.println("List: " + fruits);
        System.out.println("Target prefix: '" + target + "'");

        long res1 = countStartingWithTraditional(fruits, target);
        long res2 = countStartingWithStream(fruits, target);

        System.out.println("\n[Approach 1 - Traditional For Loop]: " + res1);
        System.out.println("[Approach 2 - Java 8 Stream filter]:  " + res2);
    }
}
