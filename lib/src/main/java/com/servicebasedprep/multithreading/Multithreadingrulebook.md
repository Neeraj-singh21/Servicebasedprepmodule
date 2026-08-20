# ☕ Java Interview Sheet — Multithreading (Master Rulebook & Notes)
**Experience Target:** 3–4 Years Experience | Service-Based MNCs (TCS Digital/Prime, Infosys DSE/SP, Cognizant GenC Next, Wipro Turbo, Accenture, HCL, LTI-Mindtree)  
**Author:** Neeraj Singh  
**Package:** `com.servicebasedprep.multithreading`

---

## 📌 1. Java Memory Model (JMM) & Multithreading Core Architecture

### Process vs Thread (Internal Memory Layout)
- **Process:** Operating System ka independent execution unit. Har process ke paas apna separate **Heap, Stack, aur Data segment** hota hai.
- **Thread:** Process ka lightweight subunit. Process ke andar multiple threads **Heap aur Method Area ko SHARE karte hain**, lekin har thread ka **apna independent Stack, Program Counter (PC), aur Registers** hote hain.

```
+-------------------------------------------------------------+
|                      PROCESS MEMORY                         |
|                                                             |
|   +-----------------------------------------------------+   |
|   |         SHARED HEAP & METHOD AREA (Objects, Metaspace) |   |
|   +-----------------------------------------------------+   |
|                                                             |
|   +-------------------+  +-------------------+  +---------+ |
|   | Thread 1 Stack    |  | Thread 2 Stack    |  | Thread 3| |
|   | Local vars, frames|  | Local vars, frames|  | Stack   | |
|   +-------------------+  +-------------------+  +---------+ |
+-------------------------------------------------------------+
```

---

### 🔄 Thread Lifecycle: 6 States in Java (`Thread.State` Enum)

1. **`NEW`:** `Thread t = new Thread();` call hua hai, par abhi `start()` call nahi hua.
2. **`RUNNABLE`:** `t.start()` ke baad thread ya toh execute ho raha hai ya CPU time slice ka wait kar raha hai (Ready / Running).
3. **`BLOCKED`:** Thread kisi `synchronized` block/method me enter karne ke liye Monitor Lock ka wait kar raha hai.
4. **`WAITING`:** Thread ne `lock.wait()` ya `t.join()` call kiya hai aur doosre thread ke notification ka indefinitely wait kar raha hai.
5. **`TIMED_WAITING`:** Thread specified time ke liye wait kar raha hai: `Thread.sleep(ms)`, `lock.wait(ms)`, `t.join(ms)`.
6. **`TERMINATED`:** Thread ka `run()` method successfully complete ho gaya ya unhandled exception se terminate ho gaya.

---

### 💡 The 3 Pillars of Concurrency (Interview Foundation)

1. **Atomicity:** Operation poora execute hoga ya bilkul nahi hoga (e.g. `AtomicInteger`, `synchronized`). `count++` atomic **nahi** hota (Read $\rightarrow$ Modify $\rightarrow$ Write).
2. **Visibility:** Ek thread ka likha hua data doosre threads ko turant dikhe (e.g. `volatile` keyword variable ko directly Main Memory se padhne aur likhne ke liye force karta hai, bypass CPU L1/L2 cache).
3. **Ordering (Instruction Reordering):** Compiler aur CPU performance ke liye instructions ka order rearrange kar sakte hain. `volatile` aur `synchronized` **Happens-Before** relationship provide karke instruction reordering ko prevent karte hain.

---

# 📚 Detailed Deep-Dive: 10 Multithreading Programs (Both Approaches & Interviewer Counter-Questions)

---

### Q01. Process vs Thread & Thread Lifecycle States
- **File:** `Q01_ProcessVsThreadLifecycle.java`
- **Concept:** Process independent memory space leti hai; Threads shared heap use karte hain.
- **6 States Demo:** Code demonstrates live state transitions from `NEW` $\rightarrow$ `RUNNABLE` $\rightarrow$ `TIMED_WAITING` $\rightarrow$ `WAITING` $\rightarrow$ `TERMINATED`.

---

### Q02. Extending Thread vs Implementing Runnable vs Callable<T>
- **File:** `Q02_ThreadVsRunnableVsCallable.java`
- **Why `Runnable`/`Callable` is preferred?**
  1. **Single Inheritance:** Java multiple class inheritance allow nahi karta. `extends Thread` karne ke baad aap koi doosra superclass extend nahi kar sakte.
  2. **Separation of Concerns:** `Runnable` Task ko represent karta hai; `Thread` Worker ko represent karta hai.
  3. **Thread Pool Recycling:** `ExecutorService` sirf `Runnable` aur `Callable` ko accept karta hai.
- **`Callable<T>` Advantage:** `call()` method generic value return karta hai (`Future<T>`) aur checked exceptions throw kar sakta hai (`throws Exception`).

---

### Q03. Difference Between wait(), sleep(), and yield()
- **File:** `Q03_WaitVsSleepVsYield.java`
- **The Golden Rule:**
  - **`Object.wait()`:** **RELEASES THE MONITOR LOCK** immediately, allowing other waiting threads to enter synchronized blocks.
  - **`Thread.sleep(ms)`:** **HOLDS THE MONITOR LOCK** throughout the sleep duration. Other threads remain blocked!
  - **`Thread.yield()`:** Gives a hint to OS scheduler to give CPU time to other threads of equal priority (no lock release).

---

### Q04. Synchronization: Object Lock vs Class Lock
- **File:** `Q04_SynchronizedClassVsObjectLock.java`
- **Object Lock (`synchronized (this)` / instance method):**
  - Current instance ke monitor ko lock karta hai.
  - Do alag-alag instances (`acc1` aur `acc2`) concurrently run ho sakte hain!
- **Class Lock (`synchronized (MyClass.class)` / static synchronized method):**
  - Poori Class ke bytecode ko lock karta hai.
  - JVM ke andar us class ke sabhi instances aur threads block ho jaate hain.

---

### Q05. Deadlock Creation & Prevention
- **File:** `Q05_DeadlockCreationAndPrevention.java`
- **Deadlock Condition (Circular Wait):**
  - Thread 1 holds Lock A $\rightarrow$ waits for Lock B.
  - Thread 2 holds Lock B $\rightarrow$ waits for Lock A.
- **Prevention Techniques:**
  1. **Consistent Lock Ordering:** Sabhi threads hamesha exact same sequence me locks acquire karein (Lock A first, then Lock B).
  2. **`ReentrantLock.tryLock(timeout, unit)`:** Lock acquire karne ke liye timeout set karo; agar lock na mile toh backoff karke release kardo.

---

### Q06. Executor Framework & ThreadPoolExecutor
- **File:** `Q06_ExecutorFrameworkThreadPools.java`
- **4 Types of Thread Pools:**
  1. `newFixedThreadPool(n)`: Fixed worker threads for predictable workloads.
  2. `newCachedThreadPool()`: Elastic pool for short-lived burst tasks.
  3. `newSingleThreadExecutor()`: Single worker thread ensuring sequential execution.
  4. `newScheduledThreadPool(n)`: Periodic cron-like delayed execution.
- **ThreadPool Sizing Formula (Senior Question):**
  $$\text{Optimal Threads} = \text{CPU Cores} \times \left(1 + \frac{\text{Wait Time}}{\text{Compute Time}}\right)$$
  - CPU-Bound tasks (Calculations) $\rightarrow$ `Cores + 1`.
  - I/O-Bound tasks (DB, Web calls) $\rightarrow$ `Cores * 2` to `Cores * 10`.

---

### Q07. ThreadLocal Variable & Memory Leak Prevention
- **File:** `Q07_ThreadLocalUseCase.java`
- **Purpose:** Har thread ko variable ki apni personal, independent copy milti hai (e.g. User Context, Transaction ID, Security Token).
- **The Memory Leak Trap:** Tomcat/ExecutorService thread pools me threads destroy nahi hote. `ThreadLocalMap` me `WeakReference` key hoti hai par `StrongReference` value hoti hai. Agar `finally { threadLocal.remove(); }` call na kiya jaye, toh memory leak ho jaata hai!

---

### Q08. Execute T1, T2, T3 in Sequence Using join()
- **File:** `Q08_ThreadSequenceWithJoin.java`
- **Sequence Logic:**
  - `t1.start(); t1.join();` (Main thread blocks until T1 completes)
  - `t2.start(); t2.join();` (Main thread starts T2 and waits for it)
  - `t3.start(); t3.join();` (Main thread starts T3 and waits for it)
- **Modern Alternative:** `CompletableFuture.runAsync(...).thenRun(...).thenRun(...)`.

---

### Q09. volatile Keyword vs synchronized
- **File:** `Q09_VolatileVsSynchronized.java`
- **`volatile`:**
  - Guarantees **Visibility** (Variables CPU cache ke bajay directly RAM se read/write hote hain).
  - Guarantees **Happens-Before ordering** (No instruction reordering).
  - **Does NOT guarantee Atomicity!** `volatile count++` thread-safe nahi hota.
- **`synchronized`:**
  - Guarantees **Mutual Exclusion (Locking)** + **Atomicity** + **Visibility**.

---

### Q10. ConcurrentHashMap vs HashMap vs Hashtable
- **File:** `Q10_ConcurrentHashMapVsHashMap.java`
- **HashMap:** NOT thread-safe. Concurrent modification throws `ConcurrentModificationException` (Fail-Fast).
- **Hashtable:** Thread-safe but SLOW. Sabhi methods par global synchronized lock laga hota hai (Single thread bottleneck).
- **ConcurrentHashMap (Java 8+):**
  - **Reads:** Completely Lock-Free (High concurrency).
  - **Writes:** Bucket-level locking using **CAS (Compare-And-Swap) for empty buckets** and `synchronized` lock ONLY on the specific bucket's head node.
  - **Iterators:** Fail-Safe / Weakly consistent (Kabhi `ConcurrentModificationException` throw nahi karta).

---

## 🎯 Top Multithreading Counter-Questions by Neeraj Singh

1. **"What happens if we call run() instead of start()?"**  
   $\rightarrow$ `run()` method normal method call ki tarah current thread (e.g. main thread) ke stack me execute hoga. Naya thread allocate **nahi** hoga.
2. **"What is a Daemon Thread?"**  
   $\rightarrow$ Background service thread (e.g. Garbage Collector). Jab sabhi User threads terminate ho jaate hain, JVM daemon threads ke complete hone ka wait kare bina shutdown ho jaata hai.
3. **"Can we start a thread twice?"**  
   $\rightarrow$ No! Calling `start()` on an already started thread throws `IllegalThreadStateException`.
4. **"What is Starvation vs Livelock?"**  
   $\rightarrow$ **Starvation:** Low-priority thread ko lock kabhi nahi milta kyunki high-priority threads constantly lock le rahe hain.  
   $\rightarrow$ **Livelock:** Threads block nahi hote par state change karte rehte hain bina koi progress kiye (e.g. two polite people in a narrow hallway stepping aside simultaneously in the same direction).
