package com.servicebasedprep.multithreading;

import java.util.concurrent.*;

/**
 * Question 2: Two ways to create a Thread in Java: extending Thread vs implementing Runnable.
 * Which is preferred and why? (Plus Callable<T> for Returning Values).
 * 
 * Company Tags: Infosys Walk-in, TCS, Wipro, Cognizant, PapersAdda, Reddit r/java
 * Frequency: 9+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q02_ThreadVsRunnableVsCallable {

    // APPROACH 1: Extending Thread Class
    static class MyThread extends Thread {
        @Override
        public void run() {
            System.out.println("  [Approach 1 - extends Thread]: Running in " + Thread.currentThread().getName());
        }
    }

    // APPROACH 2: Implementing Runnable Interface (Preferred!)
    static class MyRunnable implements Runnable {
        @Override
        public void run() {
            System.out.println("  [Approach 2 - implements Runnable]: Running in " + Thread.currentThread().getName());
        }
    }

    // APPROACH 3: Implementing Callable<T> (Returns a Value & Can Throw Checked Exception)
    static class MyCallable implements Callable<String> {
        @Override
        public String call() throws Exception {
            Thread.sleep(100);
            return "SUCCESS: Result from Callable in " + Thread.currentThread().getName();
        }
    }

    public static void main(String[] args) throws Exception {
        System.out.println("=========================================================================");
        System.out.println(" Q02: Thread vs Runnable vs Callable | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        // Executing Approach 1
        MyThread t1 = new MyThread();
        t1.start();
        t1.join();

        // Executing Approach 2 (Decoupled Task & Thread)
        Thread t2 = new Thread(new MyRunnable());
        t2.start();
        t2.join();

        // Executing Approach 3 (Callable via ExecutorService)
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Future<String> future = executor.submit(new MyCallable());
        System.out.println("  [Approach 3 - Callable Future.get()]: " + future.get());
        executor.shutdown();

        System.out.println("\n--- Why Runnable/Callable is STRONGLY PREFERRED over extending Thread? ---");
        System.out.println("1. SINGLE INHERITANCE: Java does NOT support multiple class inheritance.");
        System.out.println("   If a class extends Thread, it cannot extend any other business superclass (e.g. extends BaseService).");
        System.out.println("2. SEPARATION OF CONCERNS (SRP): Runnable represents the WORK/TASK to be done;");
        System.out.println("   Thread represents the WORKER/EXECUTION ENGINE. Mixing them violates OOP design.");
        System.out.println("3. THREAD POOL REUSABILITY: ExecutorService accepts Runnable/Callable tasks.");
        System.out.println("   You cannot pass a Thread object to be efficiently recycled in a thread pool.");
    }
}
