package com.servicebasedprep.stream;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

/**
 * Question 20: Given a list of strings, use Stream to find the longest string and print in uppercase.
 * 
 * Company Tags: TCS, Infosys, Wipro, Cognizant, Hirist, Medium, GitHub
 * Frequency: 5+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q20_LongestStringUppercase {

    /**
     * APPROACH 1: Traditional Linear Loop Scan
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public static String findLongestStringUppercaseTraditional(List<String> list) {
        if (list == null || list.isEmpty()) return "";

        String longest = "";
        for (String str : list) {
            if (str != null && str.length() > longest.length()) {
                longest = str;
            }
        }

        return longest.toUpperCase();
    }

    /**
     * APPROACH 2A: Stream max() with Comparator.comparingInt
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public static Optional<String> findLongestStringUppercaseStream(List<String> list) {
        if (list == null) return Optional.empty();

        return list.stream()
                .filter(s -> s != null && !s.isEmpty())
                .max(Comparator.comparingInt(String::length))
                .map(String::toUpperCase);
    }

    /**
     * APPROACH 2B: Stream reduce() with Ternary Operator
     */
    public static Optional<String> findLongestStringReduce(List<String> list) {
        if (list == null) return Optional.empty();

        return list.stream()
                .filter(s -> s != null && !s.isEmpty())
                .reduce((s1, s2) -> s1.length() >= s2.length() ? s1 : s2)
                .map(String::toUpperCase);
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q20: Find Longest String & Uppercase | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        List<String> words = Arrays.asList("Java", "Microservices", "Spring", "Kubernetes", "Docker", "API");
        System.out.println("Input List: " + words);

        String res1 = findLongestStringUppercaseTraditional(words);
        Optional<String> res2 = findLongestStringUppercaseStream(words);
        Optional<String> res3 = findLongestStringReduce(words);

        System.out.println("\n[Approach 1 - Traditional Loop]:            " + res1);
        System.out.println("[Approach 2A - Stream max(comparingInt)]:    " + res2.orElse("None"));
        System.out.println("[Approach 2B - Stream reduce() accumulator]: " + res3.orElse("None"));
    }
}
