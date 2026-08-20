package com.servicebasedprep.multithreading;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Question 10: Explain ConcurrentHashMap vs HashMap vs Hashtable. When to use ConcurrentHashMap?
 * 
 * Company Tags: Wipro (ConcurrentHashMap and CopyOnWriteArrayList), TCS, Infosys, Cognizant
 * Frequency: 7+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q10_ConcurrentHashMapVsHashMap {

    public static void demonstrateConcurrentModification() {
        System.out.println("--- 1. HashMap Fail-Fast Iterator Trap (ConcurrentModificationException) ---");

        Map<String, String> regularMap = new HashMap<>();
        regularMap.put("A", "1");
        regularMap.put("B", "2");
        regularMap.put("C", "3");

        try {
            for (String key : regularMap.keySet()) {
                if (key.equals("B")) {
                    regularMap.put("D", "4"); // Modifying while iterating!
                }
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("  HashMap threw expected: ConcurrentModificationException (Fail-Fast Iterator)");
        }
    }

    public static void demonstrateConcurrentHashMapSafety() {
        System.out.println("\n--- 2. ConcurrentHashMap Fail-Safe Iterator (Thread-Safe & Non-Crashing) ---");

        Map<String, String> concurrentMap = new ConcurrentHashMap<>();
        concurrentMap.put("A", "1");
        concurrentMap.put("B", "2");
        concurrentMap.put("C", "3");

        // ConcurrentHashMap uses weakly consistent (fail-safe) iterators
        for (String key : concurrentMap.keySet()) {
            if (key.equals("B")) {
                concurrentMap.put("D", "4"); // Modifying while iterating is 100% safe!
            }
        }

        System.out.println("  ConcurrentHashMap modified safely during iteration: " + concurrentMap);
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q10: ConcurrentHashMap vs HashMap vs Hashtable | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        demonstrateConcurrentModification();
        demonstrateConcurrentHashMapSafety();

        System.out.println("\n--- 3. Comparison Matrix for Interviews ---");
        System.out.printf("%-18s | %-20s | %-20s | %-24s%n", "Feature", "HashMap", "Hashtable", "ConcurrentHashMap");
        System.out.println("--------------------------------------------------------------------------------------------------");
        System.out.printf("%-18s | %-20s | %-20s | %-24s%n", "Thread Safety", "NOT Thread-Safe", "Thread-Safe", "Thread-Safe");
        System.out.printf("%-18s | %-20s | %-20s | %-24s%n", "Locking Mechanism", "None", "Global method lock", "Bucket-level Lock / CAS (Java 8+)");
        System.out.printf("%-18s | %-20s | %-20s | %-24s%n", "Performance", "Fastest (Single thread)", "Slowest (Single bottleneck)", "Ultra-Fast (High concurrency)");
        System.out.printf("%-18s | %-20s | %-20s | %-24s%n", "Null Keys/Values", "Allows 1 null key, nulls", "NO null keys or values", "NO null keys or values");
        System.out.printf("%-18s | %-20s | %-20s | %-24s%n", "Iterator Type", "Fail-Fast (Crashes)", "Fail-Fast (Crashes)", "Fail-Safe / Weakly Consistent");
    }
}
