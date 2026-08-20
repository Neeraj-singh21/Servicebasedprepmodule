package com.servicebasedprep.multithreading;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Question 5: What is a Deadlock? Write code that creates a deadlock. How do you prevent it?
 * 
 * Company Tags: TCS, Infosys, Wipro, Cognizant, DigitalOcean, InterviewBit
 * Frequency: 8+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q05_DeadlockCreationAndPrevention {

    private static final Object lockA = new Object();
    private static final Object lockB = new Object();

    /**
     * 1. CODE THAT CREATES A DEADLOCK (Classic Circular Wait)
     * Thread 1 locks A -> tries to get B
     * Thread 2 locks B -> tries to get A
     */
    public static void demonstrateDeadlock() {
        System.out.println("--- 1. Simulating Deadlock Condition ---");

        Thread t1 = new Thread(() -> {
            synchronized (lockA) {
                System.out.println("  Thread 1: Holding Lock A...");
                try { Thread.sleep(100); } catch (InterruptedException ignored) {}
                System.out.println("  Thread 1: Waiting for Lock B...");
                synchronized (lockB) {
                    System.out.println("  Thread 1: Acquired Lock B!");
                }
            }
        });

        Thread t2 = new Thread(() -> {
            synchronized (lockB) {
                System.out.println("  Thread 2: Holding Lock B...");
                try { Thread.sleep(100); } catch (InterruptedException ignored) {}
                System.out.println("  Thread 2: Waiting for Lock A...");
                synchronized (lockA) {
                    System.out.println("  Thread 2: Acquired Lock A!");
                }
            }
        });

        t1.start();
        t2.start();

        // Let threads run for 300ms to observe deadlock state
        try { Thread.sleep(300); } catch (InterruptedException ignored) {}
        System.out.println("  [DEADLOCK DETECTED]: Both Thread 1 and Thread 2 are stuck forever in circular wait!");
    }

    /**
     * 2. DEADLOCK PREVENTION TECHNIQUE 1: Consistent Lock Ordering (Coffman's Rule Prevention)
     * Rule: All threads MUST acquire locks in the exact SAME order (e.g. Lock A -> Lock B).
     */
    public static void demonstrateLockOrderingPrevention() throws InterruptedException {
        System.out.println("\n--- 2. Prevention Technique 1: Consistent Lock Ordering ---");

        Thread t1 = new Thread(() -> {
            synchronized (lockA) { // Acquires A first
                System.out.println("  T1: Acquired Lock A");
                synchronized (lockB) { // Acquires B second
                    System.out.println("  T1: Acquired Lock B -> Completed Task Safely!");
                }
            }
        });

        Thread t2 = new Thread(() -> {
            synchronized (lockA) { // Also acquires A first! (Eliminates circular wait)
                System.out.println("  T2: Acquired Lock A");
                synchronized (lockB) { // Acquires B second
                    System.out.println("  T2: Acquired Lock B -> Completed Task Safely!");
                }
            }
        });

        t1.start();
        t2.start();
        t1.join();
        t2.join();
    }

    /**
     * 3. DEADLOCK PREVENTION TECHNIQUE 2: ReentrantLock tryLock() with Timeouts
     */
    public static void demonstrateTryLockPrevention() throws InterruptedException {
        System.out.println("\n--- 3. Prevention Technique 2: ReentrantLock.tryLock() with Timeout ---");

        Lock rLockA = new ReentrantLock();
        Lock rLockB = new ReentrantLock();

        Thread t = new Thread(() -> {
            try {
                if (rLockA.tryLock(200, TimeUnit.MILLISECONDS)) {
                    try {
                        if (rLockB.tryLock(200, TimeUnit.MILLISECONDS)) {
                            try {
                                System.out.println("  Acquired both locks with timeout safely!");
                            } finally {
                                rLockB.unlock();
                            }
                        } else {
                            System.out.println("  Timed out acquiring Lock B -> Backing off to prevent deadlock!");
                        }
                    } finally {
                        rLockA.unlock();
                    }
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        t.start();
        t.join();
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=========================================================================");
        System.out.println(" Q05: Deadlock Creation & Prevention | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        demonstrateLockOrderingPrevention();
        demonstrateTryLockPrevention();
    }
}
