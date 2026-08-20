package com.servicebasedprep.string;

/**
 * Question 15: Difference between String, StringBuilder, and StringBuffer — with thread-safety context.
 * 
 * Company Tags: TCS, Infosys, Wipro, Cognizant, Accenture, DataCamp, InterviewBit
 * Frequency: 10+ times (Extremely common interview question)
 * 
 * @author Neeraj Singh
 */
public class Q15_StringVsBuilderVsBuffer {

    public static void demonstratePerformanceBenchmark() {
        int iterations = 50_000;
        System.out.println("--- 1. Performance Benchmark (" + iterations + " appends) ---");

        // 1. String (+) concatenation -> Creates new object every time
        long start = System.currentTimeMillis();
        String s = "";
        for (int i = 0; i < 10_000; i++) { // only 10k because String is very slow
            s += "a";
        }
        long stringTime = System.currentTimeMillis() - start;
        System.out.println("String (+) Concatenation (10k items)  : " + stringTime + " ms");

        // 2. StringBuffer (Synchronized / Thread-safe)
        start = System.currentTimeMillis();
        StringBuffer sbuf = new StringBuffer();
        for (int i = 0; i < iterations; i++) {
            sbuf.append("a");
        }
        long bufferTime = System.currentTimeMillis() - start;
        System.out.println("StringBuffer (Synchronized, 50k items): " + bufferTime + " ms");

        // 3. StringBuilder (Unsynchronized / Fastest)
        start = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < iterations; i++) {
            sb.append("a");
        }
        long builderTime = System.currentTimeMillis() - start;
        System.out.println("StringBuilder (Unsynchronized, 50k)   : " + builderTime + " ms");
    }

    public static void demonstrateThreadSafety() throws InterruptedException {
        System.out.println("\n--- 2. Thread-Safety Multi-Threaded Demonstration ---");
        int threadCount = 10;
        int appendsPerThread = 1_000;
        int expectedLength = threadCount * appendsPerThread; // 10,000

        // Test StringBuilder (NOT Thread-Safe)
        StringBuilder sb = new StringBuilder();
        Thread[] builderThreads = new Thread[threadCount];
        for (int i = 0; i < threadCount; i++) {
            builderThreads[i] = new Thread(() -> {
                for (int j = 0; j < appendsPerThread; j++) {
                    try {
                        sb.append("x");
                    } catch (Exception ignored) {
                        // StringBuilder internal array corruption under concurrent access
                    }
                }
            });
            builderThreads[i].start();
        }
        for (Thread t : builderThreads) t.join();
        System.out.println("StringBuilder Final Length (Expected: " + expectedLength + "): " + sb.length() +
                (sb.length() != expectedLength ? " (CORRUPTED / LOST DATA due to race condition!)" : ""));

        // Test StringBuffer (THREAD-SAFE / Synchronized)
        StringBuffer sbuf = new StringBuffer();
        Thread[] bufferThreads = new Thread[threadCount];
        for (int i = 0; i < threadCount; i++) {
            bufferThreads[i] = new Thread(() -> {
                for (int j = 0; j < appendsPerThread; j++) {
                    sbuf.append("x");
                }
            });
            bufferThreads[i].start();
        }
        for (Thread t : bufferThreads) t.join();
        System.out.println("StringBuffer  Final Length (Expected: " + expectedLength + "): " + sbuf.length() +
                " (PERFECT / 100% THREAD SAFE)");
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=================================================================================");
        System.out.println(" Q15: String vs StringBuilder vs StringBuffer Deep Dive | Author: Neeraj Singh");
        System.out.println("=================================================================================");

        demonstratePerformanceBenchmark();
        demonstrateThreadSafety();

        System.out.println("\n--- 3. Summary Cheat Sheet ---");
        System.out.printf("%-15s | %-12s | %-12s | %-20s%n", "Feature", "String", "StringBuffer", "StringBuilder");
        System.out.println("---------------------------------------------------------------------------------");
        System.out.printf("%-15s | %-12s | %-12s | %-20s%n", "Mutability", "Immutable", "Mutable", "Mutable");
        System.out.printf("%-15s | %-12s | %-12s | %-20s%n", "Thread Safety", "Thread-Safe", "Thread-Safe", "NOT Thread-Safe");
        System.out.printf("%-15s | %-12s | %-12s | %-20s%n", "Performance", "Slowest", "Medium (Locks)", "Fastest");
        System.out.printf("%-15s | %-12s | %-12s | %-20s%n", "Memory Storage", "SCP / Heap", "Heap", "Heap");
        System.out.printf("%-15s | %-12s | %-12s | %-20s%n", "Introduced In", "JDK 1.0", "JDK 1.0", "JDK 1.5");
    }
}
