package com.servicebasedprep.multithreading;

import java.util.concurrent.*;

/**
 * Question 6: Explain the Executor Framework and ExecutorService. When to use it over creating raw Threads?
 * 
 * Company Tags: Wipro (Executor Framework benefits over raw threads), TCS, Infosys, Cognizant
 * Frequency: 7+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q06_ExecutorFrameworkThreadPools {

    public static void demonstrateThreadPoolTypes() throws InterruptedException, ExecutionException {
        System.out.println("--- 1. 4 Primary Thread Pool Types in Executor Framework ---");

        // 1. FixedThreadPool: Fixed number of reusable worker threads
        ExecutorService fixedPool = Executors.newFixedThreadPool(2);
        System.out.println("1. FixedThreadPool (2 threads): Submitting 4 tasks...");
        for (int i = 1; i <= 4; i++) {
            final int taskId = i;
            fixedPool.submit(() -> {
                System.out.println("   [FixedPool Task " + taskId + "] Executing on " + Thread.currentThread().getName());
            });
        }
        fixedPool.shutdown();
        fixedPool.awaitTermination(1, TimeUnit.SECONDS);

        // 2. CachedThreadPool: Dynamically grows for short-lived tasks, reuses idle threads (60s keep-alive)
        ExecutorService cachedPool = Executors.newCachedThreadPool();
        cachedPool.submit(() -> System.out.println("2. CachedThreadPool: Quick burst task executed."));
        cachedPool.shutdown();

        // 3. SingleThreadExecutor: Exactly 1 worker thread ensuring tasks run sequentially
        ExecutorService singlePool = Executors.newSingleThreadExecutor();
        Future<Integer> future = singlePool.submit(() -> 42 * 2);
        System.out.println("3. SingleThreadExecutor: Future result = " + future.get());
        singlePool.shutdown();

        // 4. ScheduledThreadPool: For delayed and periodic cron-style tasks
        ScheduledExecutorService scheduledPool = Executors.newScheduledThreadPool(1);
        scheduledPool.schedule(() -> System.out.println("4. ScheduledThreadPool: Executed after 100ms delay!"), 100, TimeUnit.MILLISECONDS);
        scheduledPool.shutdown();
    }

    public static void demonstrateCustomThreadPoolExecutor() {
        System.out.println("\n--- 2. ThreadPoolExecutor 7 Core Parameters (Senior Level Question) ---");

        // Custom ThreadPoolExecutor configuration:
        // 1. corePoolSize = 2 (Always maintained threads)
        // 2. maximumPoolSize = 4 (Max threads allowed under heavy load)
        // 3. keepAliveTime = 60s (Idle time for excess threads before termination)
        // 4. unit = TimeUnit.SECONDS
        // 5. workQueue = ArrayBlockingQueue (Bounded queue of capacity 2)
        // 6. threadFactory = Executors.defaultThreadFactory()
        // 7. handler = AbortPolicy (Rejection policy when queue + max threads are saturated)

        ThreadPoolExecutor customExecutor = new ThreadPoolExecutor(
                2,                                 // corePoolSize
                4,                                 // maximumPoolSize
                60L, TimeUnit.SECONDS,             // keepAliveTime
                new ArrayBlockingQueue<>(2),       // bounded workQueue
                Executors.defaultThreadFactory(),  // threadFactory
                new ThreadPoolExecutor.CallerRunsPolicy() // rejectionHandler
        );

        System.out.println("Custom ThreadPoolExecutor initialized with bounded queue & CallerRunsPolicy.");
        customExecutor.shutdown();
    }

    public static void main(String[] args) throws Exception {
        System.out.println("=========================================================================");
        System.out.println(" Q06: Executor Framework & Thread Pools | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        demonstrateThreadPoolTypes();
        demonstrateCustomThreadPoolExecutor();

        System.out.println("\n--- Why Executor Framework over Raw Threads? ---");
        System.out.println("1. THREAD RECYCLING: Creating OS threads is expensive (~1MB stack per thread).");
        System.out.println("   ThreadPools recycle a pool of worker threads, eliminating allocation overhead.");
        System.out.println("2. RESOURCE PROTECTION / THROTTLING: Prevents OutOfMemoryError (OOM) by capping max concurrent threads.");
        System.out.println("3. TASK QUEUEING: Bounded blocking queues hold incoming requests during load spikes.");
        System.out.println("4. FUTURE & CALLABLE INTEGRATION: Seamlessly retrieve results and handle checked exceptions.");
    }
}
