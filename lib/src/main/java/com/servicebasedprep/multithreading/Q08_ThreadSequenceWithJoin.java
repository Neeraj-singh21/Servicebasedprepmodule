package com.servicebasedprep.multithreading;

import java.util.concurrent.CompletableFuture;

/**
 * Question 8: How do T1, T2, T3 execute in sequence? Explain use of join() with code example.
 * 
 * Company Tags: JavaRevisited, TCS, Infosys, Wipro, Cognizant, LeetCode Discuss
 * Frequency: 7+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q08_ThreadSequenceWithJoin {

    public static void demonstrateSequentialExecutionWithJoin() throws InterruptedException {
        System.out.println("--- 1. Executing T1 -> T2 -> T3 in Sequence Using Thread.join() ---");

        Thread t1 = new Thread(() -> {
            System.out.println("  [T1] Initializing Database Connection...");
            try { Thread.sleep(200); } catch (InterruptedException ignored) {}
            System.out.println("  [T1] DB Connection Ready!");
        }, "T1");

        Thread t2 = new Thread(() -> {
            System.out.println("  [T2] Fetching User Records from DB...");
            try { Thread.sleep(200); } catch (InterruptedException ignored) {}
            System.out.println("  [T2] User Records Fetched!");
        }, "T2");

        Thread t3 = new Thread(() -> {
            System.out.println("  [T3] Generating Final PDF Report...");
            try { Thread.sleep(200); } catch (InterruptedException ignored) {}
            System.out.println("  [T3] PDF Report Generated!");
        }, "T3");

        // Start T1 and wait for it to finish
        t1.start();
        t1.join(); // Calling thread (main) blocks until T1 terminates

        // Start T2 only after T1 has finished
        t2.start();
        t2.join(); // Calling thread blocks until T2 terminates

        // Start T3 only after T2 has finished
        t3.start();
        t3.join();

        System.out.println("All 3 threads finished strictly in sequence!");
    }

    public static void demonstrateSequenceWithCompletableFuture() {
        System.out.println("\n--- 2. Modern Java 8+ Equivalent: CompletableFuture.thenRun() ---");

        CompletableFuture.runAsync(() -> {
            System.out.println("  [Async 1] Step 1 Finished.");
        }).thenRun(() -> {
            System.out.println("  [Async 2] Step 2 Finished.");
        }).thenRun(() -> {
            System.out.println("  [Async 3] Step 3 Finished.");
        }).join();
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=========================================================================");
        System.out.println(" Q08: Thread Sequence Execution with join() | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        demonstrateSequentialExecutionWithJoin();
        demonstrateSequenceWithCompletableFuture();
    }
}
