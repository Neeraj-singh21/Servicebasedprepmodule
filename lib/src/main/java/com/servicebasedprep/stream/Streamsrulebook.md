# ☕ Java Interview Sheet — Java Stream API (Master Rulebook & Notes)
**Experience Target:** 3–4 Years Experience | Service-Based MNCs (TCS Digital/Prime, Infosys DSE/SP, Cognizant GenC Next, Wipro Turbo, Accenture, HCL, LTI-Mindtree)  
**Author:** Neeraj Singh  
**Package:** `com.servicebasedprep.stream`

---

## 📌 1. Stream API Architecture & Core Concepts (Direct Interview Questions)

### Stream API Kya Hai?
Stream API (Java 8 me introduce hui) ek **declarative, functional-style data processing pipeline** hai.
- **Stream koi data structure nahi hai** — ye elements ko memory me store nahi karti.
- Ye ek **assembly line** ki tarah kaam karti hai: Source (List/Set/Array) se data leti hai, series of transformations perform karti hai, aur Terminal operation se result create karti hai.

```
+----------------+      +---------------------+      +-------------------+      +------------------+
|  Source        | ---> | Intermediate Op 1   | ---> | Intermediate Op 2 | ---> | Terminal Op      |
|  (e.g. List<T>) |      | .filter(Predicate)  |      | .map(Function)    |      | .collect(toList) |
+----------------+      +---------------------+      +-------------------+      +------------------+
                             [ LAZY EVALUATION ]                                  [ TRIGGERS RUN ]
```

---

### 💡 4 Golden Rules of Streams (Interviewer Trap Alerts)

1. **Streams are Single-Use Only:** Ek baar terminal operation call hone ke baad stream close ho jaati hai. Re-use karne par `IllegalStateException: stream has already been operated upon or closed` throw hota hai.
2. **Intermediate Operations are Lazy:** `.filter()`, `.map()`, `.distinct()` tab tak execute nahi hote jab tak koi terminal operation (`.collect()`, `.count()`, `.findFirst()`) call na ho.
3. **Non-Interference (Source Mutation strictly prohibited):** Stream execution ke dauran source collection me add/remove mat karo, warna `ConcurrentModificationException` throw hogi.
4. **Stateless & Side-Effect Free:** Lambdas ke andar external mutable variables ko modify mat karo.

---

### 🧠 Intermediate vs Terminal Operations (Quick Comparison)

| Feature | Intermediate Operations | Terminal Operations |
|---|---|---|
| **Return Type** | Hamesha `Stream<T>` return karta hai (Chaining possible) | Non-Stream (List, Set, Map, Long, Optional, void) |
| **Execution** | **Lazy** (Execution plan prepare karta hai) | **Eager** (Poori pipeline ko execute karta hai) |
| **Quantity** | 0, 1, ya kitne bhi ho sakte hain | **Exactly 1** pipeline ke end me |
| **Examples** | `filter`, `map`, `flatMap`, `distinct`, `sorted`, `limit`, `peek` | `collect`, `count`, `reduce`, `forEach`, `anyMatch`, `findFirst` |

---

## 🛠️ 2. The 4 Core Functional Interfaces (Foundation of Lambdas)

Java 8 me `java.util.function` package me 4 core interfaces hain:

| Interface | Single Abstract Method (SAM) | Args -> Return | Primary Stream Usage | Real-World Example |
|---|---|---|---|---|
| **`Predicate<T>`** | `boolean test(T t)` | `T` $\rightarrow$ `boolean` | `.filter(Predicate)` | `emp -> emp.getSalary() > 50000` |
| **`Function<T, R>`**| `R apply(T t)` | `T` $\rightarrow$ `R` | `.map(Function)` | `Employee::getName` |
| **`Consumer<T>`** | `void accept(T t)` | `T` $\rightarrow$ `void` | `.forEach(Consumer)` | `System.out::println` |
| **`Supplier<T>`** | `T get()` | `None` $\rightarrow$ `T` | `Optional.orElseGet` | `() -> new RuntimeException("Not Found")` |

---

## 🔍 3. 4 Types of Method References (`::` Operator)

Method Reference lambda expression ka shorter, cleaner version hota hai:

```java
// 1. Static Method: ClassName::staticMethod
list.stream().filter(StringUtils::isLongString); // s -> StringUtils.isLongString(s)

// 2. Particular Object Instance Method: instanceRef::method
StringUtils utils = new StringUtils();
list.forEach(utils::printWithPrefix); // s -> utils.printWithPrefix(s)

// 3. Arbitrary Object Instance Method: ClassName::instanceMethod
list.stream().map(String::toUpperCase); // s -> s.toUpperCase()

// 4. Constructor Reference: ClassName::new
Supplier<List<String>> listSupplier = ArrayList::new; // () -> new ArrayList<>()
```

---

# 📚 Detailed Deep-Dive: 20 Stream API Programs (Both Approaches & Interviewer Counter-Questions)

---

### Q01. Stream vs Collection & Lazy Evaluation
- **File:** `Q01_StreamVsCollectionLazyEval.java`
- **Core Concept:** Collection data store karti hai; Stream data compute karti hai.
- **Lazy Evaluation Demo:** `.filter()` aur `.map()` me print statement dalo aur terminal operation na call karo. Kuch bhi print nahi hoga! Terminal operation `findFirst()` lagane par elements vertically process hote hain aur match milte hi short-circuit ho jaate hain.

---

### Q02. Filter Salary > 50k & Return Sorted Names
- **File:** `Q02_FilterSalaryAndSortNames.java`
- **Stream Solution:**
  ```java
  List<String> names = employees.stream()
      .filter(e -> e.getSalary() > 50000)
      .map(Employee::getName)
      .sorted()
      .collect(Collectors.toList());
  ```
- **Traditional Equivalent:** For loop with `if (emp.getSalary() > 50000) list.add(emp.getName());` then `Collections.sort(list)`.

---

### Q03. Intermediate vs Terminal Operations
- **File:** `Q03_IntermediateVsTerminalOps.java`
- **Examples:** Intermediate: `filter`, `map`, `distinct`, `sorted`. Terminal: `collect`, `count`, `reduce`, `anyMatch`.
- **Trap Alert:** Interviewer pooche: *"Kya stream bina terminal operation ke execute ho sakti hai?"* -> **Strictly NO**.

---

### Q04. Group Employees by Department (Collectors.groupingBy)
- **File:** `Q04_GroupingByDepartment.java`
- **Basic:** `emp.stream().collect(Collectors.groupingBy(Employee::getDepartment))` $\rightarrow$ `Map<String, List<Employee>>`.
- **Advanced (Downstream Collector):**
  - Dept to Names: `groupingBy(Employee::getDepartment, Collectors.mapping(Employee::getName, toList()))`.
  - Dept to Count: `groupingBy(Employee::getDepartment, Collectors.counting())`.

---

### Q05. map() vs flatMap()
- **File:** `Q05_MapVsFlatMap.java`
- **The Core Difference:**
  - `map()`: 1 Input $\rightarrow$ 1 Output (`Function<T, R>`). Agar input `List<List<String>>` hai toh output `List<List<String>>` hi rahega.
  - `flatMap()`: 1 Input $\rightarrow$ Stream of Outputs (`Function<T, Stream<R>>`). Ye 1 level flattening karta hai (`List<List<String>>` $\rightarrow$ `List<String>`).

---

### Q06. Max Salary from Employee List
- **File:** `Q06_MaxSalaryEmployee.java`
- **Stream:** `employees.stream().max(Comparator.comparingDouble(Employee::getSalary))` $\rightarrow$ `Optional<Employee>`.
- **Primitive Stream:** `employees.stream().mapToDouble(Employee::getSalary).max().orElse(0.0)`.

---

### Q07. Convert List to Map (Collectors.toMap)
- **File:** `Q07_ListToMapCollectors.java`
- **The Duplicate Key Trap:**
  ```java
  // CRASHES if duplicate ID exists:
  Collectors.toMap(Employee::getId, Employee::getName);

  // PRODUCTION SAFE (with Merge Function):
  Collectors.toMap(Employee::getId, Employee::getName, (oldVal, newVal) -> newVal, LinkedHashMap::new);
  ```

---

### Q08. Optional in Java 8 (NPE Prevention)
- **File:** `Q08_OptionalAvoidNPE.java`
- **Safe Pipeline:**
  ```java
  String city = Optional.ofNullable(user)
      .map(User::getAddress)
      .map(Address::getCity)
      .orElse("DEFAULT_CITY");
  ```
- **Difference `orElse()` vs `orElseGet()`:** `orElse(new Value())` eager hota hai (hamesha execute hota hai). `orElseGet(() -> compute())` lazy hota hai (sirf tab execute hota hai jab value empty ho).

---

### Q09. Count Strings Starting with Given Character
- **File:** `Q09_CountStringsStartingWithChar.java`
- **Stream:** `list.stream().filter(s -> s.startsWith("A")).count()`.

---

### Q10. reduce() in Stream API
- **File:** `Q10_StreamReduceSum.java`
- **3 Forms:**
  1. `reduce(0, Integer::sum)` (with identity)
  2. `reduce(Integer::sum)` (returns `Optional<T>`)
  3. `reduce(identity, accumulator, combiner)` (used for parallel stream merging)

---

### Q11. 4 Functional Interfaces
- **File:** `Q11_FourFunctionalInterfaces.java`
- Demonstrates `Predicate.and()`, `Function.andThen()`, `Consumer.andThen()`, and `Supplier.get()`.

---

### Q12. Lambda Expressions vs Anonymous Inner Classes
- **File:** `Q12_LambdaVsAnonymousClass.java`
- **Interview Key Concept:** Anonymous classes generate disk `.class` files (`Class$1.class`). Lambdas generate lightweight call-sites via JVM `invokedynamic` bytecode.

---

### Q13. Remove Duplicates & Reverse Sort
- **File:** `Q13_RemoveDuplicatesReverseSort.java`
- **Stream:** `list.stream().distinct().sorted(Comparator.reverseOrder()).collect(toList())`.

---

### Q14. Method References (4 Types)
- **File:** `Q14_MethodReferenceFourTypes.java`
- Static (`Math::max`), Specific Instance (`System.out::println`), Arbitrary Instance (`String::length`), Constructor (`ArrayList::new`).

---

### Q15. Second Highest Salary
- **File:** `Q15_SecondHighestSalary.java`
- **Stream:** `employees.stream().map(Employee::getSalary).distinct().sorted(reverseOrder()).skip(1).findFirst()`.
- **Traditional Loop:** Single pass maintaining `highest` and `secondHighest` ($O(n)$ time, $O(1)$ space).

---

### Q16. Sum and Average of Integers
- **File:** `Q16_SumAndAverageIntegers.java`
- **IntSummaryStatistics:** `list.stream().mapToInt(Integer::intValue).summaryStatistics()` (calculates count, sum, min, average, max in 1 pass!).

---

### Q17. parallelStream() vs stream() & Benchmarks
- **File:** `Q17_ParallelStreamBenchmark.java`
- **When to Use:** CPU-bound tasks where $N \times Q > 10,000$.
- **When NOT to Use:** I/O blocking (DB/HTTP), small lists, or non-thread-safe state accumulation (`list.parallelStream().forEach(unsafeList::add)` causes data loss!).

---

### Q18. PartitioningBy Even and Odd (Collectors.partitioningBy)
- **File:** `Q18_PartitioningByEvenOdd.java`
- **Concept:** `partitioningBy(Predicate)` hamesha `Map<Boolean, List<T>>` return karta hai jisme strictly 2 keys hoti hain: `true` aur `false`.

---

### Q19. Stream.peek() Debugging & Common Traps
- **File:** `Q19_StreamPeekDebugging.java`
- **Purpose:** Purely for debugging and logging pipeline stages.
- **Trap:** `stream.peek(...).count()` in Java 9+ compiler optimization me peek ko skip kar sakta hai agar source collection size directly pata ho!

---

### Q20. Longest String & Uppercase
- **File:** `Q20_LongestStringUppercase.java`
- **Stream:** `words.stream().max(Comparator.comparingInt(String::length)).map(String::toUpperCase)`.

---

## 🎯 Top Stream Interview Counter-Questions by Neeraj Singh
1. **"Can we modify an external variable inside a lambda?"**  
   $\rightarrow$ Variables referenced from a lambda must be `final` or *effectively final*.
2. **"How does Java 8 ensure backward compatibility with interfaces for default methods?"**  
   $\rightarrow$ `default` methods in interfaces (e.g. `Collection.stream()`) allow adding new methods without breaking implementing classes.
3. **"Is parallelStream() guaranteed to be faster than sequential stream()?"**  
   $\rightarrow$ No! For small collections, thread synchronization and ForkJoin splitting overhead makes parallel streams slower.
