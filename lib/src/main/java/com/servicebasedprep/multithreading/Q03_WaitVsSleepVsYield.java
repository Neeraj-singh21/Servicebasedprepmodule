package com.servicebasedprep.multithreading;

/**
 * Question 3: What is the difference between wait(), sleep(), and yield()? Which releases the lock?
 * 
 * Company Tags: TCS, Infosys, Wipro, Cognizant, JavaRevisited, InterviewBit
 * Frequency: 9+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q03_WaitVsSleepVsYield {

    private static final Object lock = new Object();

    public static void demonstrateSleepHoldsLock() throws InterruptedException {
        System.out.println("--- 1. Demonstration: Thread.sleep() HOLDS THE LOCK ---");

        Thread t1 = new Thread(() -> {
            synchronized (lock) {
                System.out.println("  T1 acquired lock. Entering sleep(500ms)...");
                try {
                    Thread.sleep(500); // Sleep HOLDS the monitor lock!
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                System.out.println("  T1 finished sleep and releasing lock.");
            }
        });

        Thread t2 = new Thread(() -> {
            try {
                Thread.sleep(50); // let T1 acquire lock first
            } catch (InterruptedException ignored) {}

            long waitStart = System.currentTimeMillis();
            synchronized (lock) {
                System.out.println("  T2 finally acquired lock after waiting for T1: " +
                        (System.currentTimeMillis() - waitStart) + " ms");
            }
        });

        t1.start();
        t2.start();
        t1.join();
        t2.join();
    }

    public static void demonstrateWaitReleasesLock() throws InterruptedException {
        System.out.println("\n--- 2. Demonstration: Object.wait() RELEASES THE LOCK ---");

        Thread t1 = new Thread(() -> {
            synchronized (lock) {
                System.out.println("  T1 acquired lock. Calling wait() (releases lock!)...");
                try {
                    lock.wait(); // Releases lock immediately!
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                System.out.println("  T1 woke up and re-acquired lock.");
            }
        });

        Thread t2 = new Thread(() -> {
            try {
                Thread.sleep(100);
            } catch (InterruptedException ignored) {}

            synchronized (lock) {
                System.out.println("  T2 easily acquired lock while T1 is waiting! Sending notify()...");
                lock.notify();
            }
        });

        t1.start();
        t2.start();
        t1.join();
        t2.join();
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=========================================================================");
        System.out.println(" Q03: wait() vs sleep() vs yield() Deep Dive | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        demonstrateSleepHoldsLock();
        demonstrateWaitReleasesLock();

        System.out.println("\n--- Summary Comparison Matrix ---");
        System.out.printf("%-15s | %-18s | %-18s | %-24s%n", "Method", "Defined In", "Releases Lock?", "Purpose / Usage");
        System.out.println("-----------------------------------------------------------------------------------------");
        System.out.printf("%-15s | %-18s | %-18s | %-24s%n", "wait()", "java.lang.Object", "YES (Releases monitor)", "Inter-thread communication");
        System.out.printf("%-15s | %-18s | %-18s | %-24s%n", "sleep(ms)", "java.lang.Thread", "NO (Holds monitor)", "Pause execution for duration");
        System.out.printf("%-15s | %-18s | %-18s | %-24s%n", "yield()", "java.lang.Thread", "NO (Irrelevant)", "Hint to CPU scheduler to switch");
    }
}
