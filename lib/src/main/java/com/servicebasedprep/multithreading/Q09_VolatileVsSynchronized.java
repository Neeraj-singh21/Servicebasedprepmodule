package com.servicebasedprep.multithreading;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Question 9: What is volatile keyword in Java? How does it differ from synchronized?
 * 
 * Company Tags: TCS, Infosys, Wipro, Cognizant, MindMajix, InterviewBit
 * Frequency: 6+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q09_VolatileVsSynchronized {

    // 1. Visibility Demonstration Flag
    private static volatile boolean running = true;

    // 2. Atomicity Demonstration (volatile alone CANNOT make count++ atomic!)
    private static volatile int volatileCount = 0;
    private static final AtomicInteger atomicCount = new AtomicInteger(0);

    public static void demonstrateVisibility() throws InterruptedException {
        System.out.println("--- 1. volatile Keyword: Visibility Guarantee ---");

        Thread worker = new Thread(() -> {
            long count = 0;
            // Without volatile, the thread caches 'running = true' in CPU L1 cache and loops forever!
            // With volatile, it always reads the fresh value directly from Main Memory.
            while (running) {
                count++;
            }
            System.out.println("  Worker thread detected running=false and gracefully stopped! Iterations: " + count);
        });

        worker.start();
        Thread.sleep(100);

        System.out.println("  Main thread setting running = false...");
        running = false; // Writes directly to Main Memory

        worker.join();
    }

    public static void demonstrateAtomicityLimitation() throws InterruptedException {
        System.out.println("\n--- 2. volatile DOES NOT Guarantee Atomicity (count++ Trap) ---");

        Thread[] threads = new Thread[10];
        for (int i = 0; i < 10; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < 1000; j++) {
                    volatileCount++; // NOT ATOMIC (3 steps: Read -> Modify -> Write)
                    atomicCount.incrementAndGet(); // ATOMIC via CAS (Compare-And-Swap)
                }
            });
            threads[i].start();
        }

        for (Thread t : threads) t.join();

        System.out.println("Expected count: 10,000");
        System.out.println("volatileCount (Lost Updates due to non-atomicity): " + volatileCount);
        System.out.println("AtomicInteger (100% Thread-Safe & Atomic):         " + atomicCount.get());
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=========================================================================");
        System.out.println(" Q09: volatile vs synchronized Deep Dive | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        demonstrateVisibility();
        demonstrateAtomicityLimitation();

        System.out.println("\n--- Summary Comparison Matrix ---");
        System.out.printf("%-18s | %-32s | %-32s%n", "Feature", "volatile", "synchronized");
        System.out.println("-----------------------------------------------------------------------------------------");
        System.out.printf("%-18s | %-32s | %-32s%n", "Applies To", "Variables only", "Methods and code blocks");
        System.out.printf("%-18s | %-32s | %-32s%n", "Visibility Guarantee", "YES (Reads/writes to Main Memory)", "YES (Flushes cache on monitor entry/exit)");
        System.out.printf("%-18s | %-32s | %-32s%n", "Atomicity Guarantee", "NO (e.g. count++ is not atomic)", "YES (Guarantees atomic execution)");
        System.out.printf("%-18s | %-32s | %-32s%n", "Blocking / Locking", "Non-blocking (Zero lock overhead)", "Blocking (Acquires monitor lock)");
    }
}
