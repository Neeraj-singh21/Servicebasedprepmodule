package com.servicebasedprep.multithreading;

/**
 * Question 1: What is Multithreading? Difference between Process and Thread. Thread lifecycle states.
 * 
 * Company Tags: TCS, Infosys, Wipro, Cognizant, JustAcademy, Glassdoor, Reddit r/java
 * Frequency: 10+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q01_ProcessVsThreadLifecycle {

    public static void demonstrateThreadLifecycleStates() throws InterruptedException {
        System.out.println("--- 6 Lifecycle States of a Thread in Java (Thread.State Enum) ---");

        // Object used for lock demonstration
        Object lock = new Object();

        // 1. State: NEW
        Thread worker = new Thread(() -> {
            try {
                // 3. State: TIMED_WAITING
                Thread.sleep(200);

                // 4. State: WAITING (waiting on lock notification)
                synchronized (lock) {
                    lock.wait();
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        System.out.println("1. State after new Thread(): " + worker.getState() + " (NEW)");

        // 2. State: RUNNABLE (after start())
        worker.start();
        System.out.println("2. State after start():      " + worker.getState() + " (RUNNABLE)");

        // Wait for worker to enter Thread.sleep(200)
        Thread.sleep(50);
        System.out.println("3. State during sleep():     " + worker.getState() + " (TIMED_WAITING)");

        // Wait for sleep to finish and enter lock.wait()
        Thread.sleep(250);
        System.out.println("4. State during wait():      " + worker.getState() + " (WAITING)");

        // Notify and wake up worker
        synchronized (lock) {
            lock.notify();
        }

        // Wait for thread to finish execution
        worker.join();
        System.out.println("5. State after completion:   " + worker.getState() + " (TERMINATED)");
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=========================================================================");
        System.out.println(" Q01: Process vs Thread & Thread Lifecycle | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        demonstrateThreadLifecycleStates();

        System.out.println("\n--- Process vs Thread (Interview Comparison Table) ---");
        System.out.printf("%-18s | %-32s | %-32s%n", "Feature", "Process", "Thread");
        System.out.println("-----------------------------------------------------------------------------------------");
        System.out.printf("%-18s | %-32s | %-32s%n", "Definition", "An executing program in OS", "Lightweight subunit of a process");
        System.out.printf("%-18s | %-32s | %-32s%n", "Memory Allocation", "Separate memory space / Heap", "Shares the Heap & Method Area of Process");
        System.out.printf("%-18s | %-32s | %-32s%n", "Context Switching", "Heavy & Slow (OS Level)", "Lightweight & Fast (JVM/OS)");
        System.out.printf("%-18s | %-32s | %-32s%n", "Inter-Communication", "IPC (Sockets, Pipes - Slow)", "Direct memory / wait & notify (Fast)");
        System.out.printf("%-18s | %-32s | %-32s%n", "Crash Impact", "One process crash does not affect others", "One thread crash (OOM) can kill entire JVM");
    }
}
