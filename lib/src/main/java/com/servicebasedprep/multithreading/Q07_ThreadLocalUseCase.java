package com.servicebasedprep.multithreading;

/**
 * Question 7: What is a ThreadLocal variable in Java? Provide a use case.
 * 
 * Company Tags: TCS, Infosys, Wipro, Cognizant, MindMajix, InterviewBit
 * Frequency: 5+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q07_ThreadLocalUseCase {

    // ThreadLocal variable to store unique Context per thread
    private static final ThreadLocal<String> userContext = new ThreadLocal<>();

    static class WebRequestHandler implements Runnable {
        private final String userId;

        public WebRequestHandler(String userId) {
            this.userId = userId;
        }

        @Override
        public void run() {
            try {
                // Set the current thread's independent copy
                userContext.set("USER-SESSION-" + userId);

                // Business logic accessing ThreadLocal without passing it as parameter
                processPayment();
                generateReceipt();

            } finally {
                // CRITICAL BEST PRACTICE: Always remove() to prevent Memory Leaks in Thread Pools!
                userContext.remove();
                System.out.println("  [" + Thread.currentThread().getName() + "] ThreadLocal cleaned up with remove().");
            }
        }

        private void processPayment() {
            System.out.println("  [" + Thread.currentThread().getName() + "] Processing payment for: " + userContext.get());
        }

        private void generateReceipt() {
            System.out.println("  [" + Thread.currentThread().getName() + "] Generating receipt for: " + userContext.get());
        }
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=========================================================================");
        System.out.println(" Q07: ThreadLocal & Memory Leak Prevention | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        Thread t1 = new Thread(new WebRequestHandler("A101"), "Worker-Thread-1");
        Thread t2 = new Thread(new WebRequestHandler("B202"), "Worker-Thread-2");

        t1.start();
        t2.start();
        t1.join();
        t2.join();

        System.out.println("\n--- Why ThreadLocal & Why remove() is Mandatory? ---");
        System.out.println("1. USE CASE: Avoids passing contextual parameters (Transaction ID, Security Token, DB Connection)");
        System.out.println("   through dozens of method signatures across multiple service layers.");
        System.out.println("2. ISOLATION: Each thread has its own internal ThreadLocalMap, so no synchronization is needed.");
        System.out.println("3. MEMORY LEAK WARNING: In thread pools (Tomcat/ExecutorService), threads NEVER die.");
        System.out.println("   ThreadLocalMap entries use WeakReference keys but Strong value references.");
        System.out.println("   If remove() is not called in a finally block, old values stay in Heap forever (Classloader memory leak).");
    }
}
