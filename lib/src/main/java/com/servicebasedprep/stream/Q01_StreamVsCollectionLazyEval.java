package com.servicebasedprep.stream;

import java.util.Arrays;
import java.util.List;

/**
 * Question 1: What is Stream API? How is it different from Collections? Explain lazy evaluation.
 * 
 * Company Tags: TCS, Infosys, Wipro, Cognizant, Hirist, Glassdoor, Reddit r/java
 * Frequency: 10+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q01_StreamVsCollectionLazyEval {

    /**
     * Demonstrates Lazy Evaluation & Short-Circuiting
     */
    public static void demonstrateLazyEvaluation() {
        List<String> names = Arrays.asList("Alex", "Brian", "Charles", "David", "Edward");

        System.out.println("--- 1. Setting up Stream pipeline (No Terminal Operation Called) ---");
        // Intermediate operations are queued, NOT executed yet!
        var stream = names.stream()
                .filter(name -> {
                    System.out.println("  [filter called for]: " + name);
                    return name.length() > 4;
                })
                .map(name -> {
                    System.out.println("  [map called for]: " + name);
                    return name.toUpperCase();
                });

        System.out.println("Pipeline created! Notice that NO element was processed above!");

        System.out.println("\n--- 2. Triggering Terminal Operation (findFirst) ---");
        // Terminal operation pulls elements one by one (Vertical Execution + Short-Circuit)
        String firstMatch = stream.findFirst().orElse("None");
        System.out.println("Result: " + firstMatch);
        System.out.println("Notice: 'David' and 'Edward' were NEVER even touched thanks to short-circuiting!");
    }

    /**
     * Demonstrates Single-Use Rule of Streams
     */
    public static void demonstrateSingleUse() {
        List<Integer> list = Arrays.asList(1, 2, 3);
        var stream = list.stream();

        long count = stream.count(); // Terminal operation 1
        System.out.println("\nCount: " + count);

        try {
            stream.findFirst(); // Trying to reuse closed stream!
        } catch (IllegalStateException e) {
            System.out.println("Stream Reuse Exception Caught: " + e.getMessage() +
                    " (Streams CANNOT be reused after terminal operation!)");
        }
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q01: Stream vs Collection & Lazy Evaluation | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        demonstrateLazyEvaluation();
        demonstrateSingleUse();

        System.out.println("\n--- 3. Core Differences Summary ---");
        System.out.printf("%-18s | %-32s | %-32s%n", "Feature", "Collection", "Stream API");
        System.out.println("-----------------------------------------------------------------------------------------");
        System.out.printf("%-18s | %-32s | %-32s%n", "Purpose", "Stores data in memory", "Computes/Transforms data");
        System.out.printf("%-18s | %-32s | %-32s%n", "Evaluation", "Eager (constructed fully)", "Lazy (executes on terminal op)");
        System.out.printf("%-18s | %-32s | %-32s%n", "Reusability", "Can be iterated infinite times", "Single-use only (closes after op)");
        System.out.printf("%-18s | %-32s | %-32s%n", "Iteration", "External (for, while, iterator)", "Internal (forEach, map, filter)");
        System.out.printf("%-18s | %-32s | %-32s%n", "Parallelism", "Requires manual concurrency", "Direct support via parallelStream()");
    }
}
