package com.servicebasedprep.stream;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ForkJoinPool;
import java.util.stream.IntStream;

/**
 * Question 17: What is parallelStream()? When should you use it vs stream()? Trade-offs & benchmark.
 * 
 * Company Tags: TCS Digital/Prime, Infosys SP, Cognizant Elevate, DigitalOcean, Reddit r/java
 * Frequency: 5+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q17_ParallelStreamBenchmark {

    private static boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static void demonstrateBenchmark() {
        int limit = 1_000_000;
        System.out.println("--- 1. Performance Benchmark: Counting Primes up to " + limit + " ---");
        System.out.println("Common ForkJoinPool Parallelism Level: " + ForkJoinPool.commonPool().getParallelism() + " cores");

        // Sequential Stream
        long start = System.currentTimeMillis();
        long sequentialPrimeCount = IntStream.rangeClosed(1, limit)
                .filter(Q17_ParallelStreamBenchmark::isPrime)
                .count();
        long seqTime = System.currentTimeMillis() - start;
        System.out.println("Sequential stream()     -> Primes: " + sequentialPrimeCount + " in " + seqTime + " ms");

        // Parallel Stream (Splits work across CPU cores via ForkJoinPool)
        start = System.currentTimeMillis();
        long parallelPrimeCount = IntStream.rangeClosed(1, limit)
                .parallel()
                .filter(Q17_ParallelStreamBenchmark::isPrime)
                .count();
        long parTime = System.currentTimeMillis() - start;
        System.out.println("Parallel parallelStream() -> Primes: " + parallelPrimeCount + " in " + parTime + " ms");
    }

    public static void demonstrateParallelPitfalls() {
        System.out.println("\n--- 2. Common Pitfall: Stateful Shared Mutable State in Parallel Streams ---");

        // DANGEROUS: Adding to an unsynchronized ArrayList in parallel stream
        List<Integer> unsafeList = new ArrayList<>();
        IntStream.range(0, 1000).parallel().forEach(unsafeList::add);
        System.out.println("Unsynchronized List size (Expected: 1000, Actual: " + unsafeList.size() +
                (unsafeList.size() != 1000 ? " -> RACE CONDITION / DATA LOSS!)" : ")"));

        // SAFE: Collect using Collectors.toList() which handles thread synchronization internally
        List<Integer> safeList = IntStream.range(0, 1000)
                .parallel()
                .boxed()
                .toList();
        System.out.println("Collectors.toList() size (Thread-Safe): " + safeList.size());
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q17: parallelStream() vs stream() Deep Dive | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        demonstrateBenchmark();
        demonstrateParallelPitfalls();

        System.out.println("\n--- 3. When to Use parallelStream()? (The N x Q Rule) ---");
        System.out.println("Formula: N (Number of elements) x Q (Cost per element computation)");
        System.out.println("- If N x Q > 10,000 and data structure is easy to split (ArrayList, Primitive arrays), USE PARALLEL.");
        System.out.println("- If dataset is small or contains I/O blocking (DB, HTTP calls), DO NOT USE PARALLEL (Use CompletableFuture/ExecutorService instead).");
        System.out.println("- LinkedList, HashSet are BAD for parallel streams because splitting them is expensive.");
    }
}
