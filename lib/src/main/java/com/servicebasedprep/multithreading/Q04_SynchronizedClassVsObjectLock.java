package com.servicebasedprep.multithreading;

/**
 * Question 4: What is Synchronization in Java? Explain synchronized keyword, class lock vs object lock.
 * 
 * Company Tags: Wipro Walk-in, Infosys, TCS, Cognizant, MindMajix, JustAcademy
 * Frequency: 9+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q04_SynchronizedClassVsObjectLock {

    static class BankAccount {
        private double balance = 1000.0;
        private static int totalTransactions = 0;

        // OBJECT-LEVEL LOCK (synchronized instance method)
        // Locks 'this' specific instance of BankAccount.
        public synchronized void withdraw(double amount, String user) {
            System.out.println("  [Object Lock]: " + user + " started withdrawal on Account " + this.hashCode());
            if (balance >= amount) {
                try { Thread.sleep(100); } catch (InterruptedException ignored) {}
                balance -= amount;
                System.out.println("  [Object Lock]: " + user + " withdrew " + amount + ". New Balance: " + balance);
            }
        }

        // CLASS-LEVEL LOCK (static synchronized method)
        // Locks 'BankAccount.class' across ALL instances in the entire JVM!
        public static synchronized void logGlobalTransaction(String description) {
            System.out.println("  [Class Lock]: Global logging locked by " + Thread.currentThread().getName());
            try { Thread.sleep(150); } catch (InterruptedException ignored) {}
            totalTransactions++;
            System.out.println("  [Class Lock]: Logged. Total Global Transactions: " + totalTransactions);
        }
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=========================================================================");
        System.out.println(" Q04: Object Lock vs Class Lock in Synchronization | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        BankAccount acc1 = new BankAccount();
        BankAccount acc2 = new BankAccount();

        System.out.println("--- 1. Object Lock Behavior (Different instances run concurrently!) ---");
        Thread t1 = new Thread(() -> acc1.withdraw(500, "User-1 (acc1)"));
        Thread t2 = new Thread(() -> acc2.withdraw(300, "User-2 (acc2)")); // Separate instance -> Runs concurrently with t1!

        t1.start();
        t2.start();
        t1.join();
        t2.join();

        System.out.println("\n--- 2. Class Lock Behavior (Blocks ALL instances across JVM) ---");
        Thread t3 = new Thread(() -> BankAccount.logGlobalTransaction("Tx 1"));
        Thread t4 = new Thread(() -> BankAccount.logGlobalTransaction("Tx 2"));

        t3.start();
        t4.start();
        t3.join();
        t4.join();

        System.out.println("\n--- Summary Comparison Matrix ---");
        System.out.printf("%-18s | %-32s | %-32s%n", "Feature", "Object Lock", "Class Lock");
        System.out.println("-----------------------------------------------------------------------------------------");
        System.out.printf("%-18s | %-32s | %-32s%n", "Locked Target", "Current instance ('this')", "The Class bytecode ('Class.class')");
        System.out.printf("%-18s | %-32s | %-32s%n", "Method Type", "Instance method (synchronized)", "Static method (static synchronized)");
        System.out.printf("%-18s | %-32s | %-32s%n", "Scope / Impact", "Only affects threads on SAME instance", "Affects ALL threads across ALL instances");
    }
}
