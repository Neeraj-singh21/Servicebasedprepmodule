# Java Stream API: The  Rulebook

This rulebook is a concise guide to mastering the Java Stream API (introduced in Java 8). It covers the core concepts, rules of engagement, real-world scenarios, and the must-know functions for writing clean, declarative, and functional code.

## 1. What is a Stream?
A Stream is **not** a data structure. It does not store data. Instead, it is a **pipeline** that takes data from a source (like a List, Set, or Array), performs a series of operations on it, and produces a result. 



Think of it like an assembly line:
1. **Source:** The raw materials (e.g., `List<User>`).
2. **Intermediate Operations:** The machines shaping the materials (e.g., `.filter()`, `.map()`). These are **lazy**—they don't execute until a terminal operation is called.
3. **Terminal Operation:** The packaging at the end (e.g., `.collect()`, `.count()`). This triggers the entire pipeline.

---

## 2. The Golden Rules (Dos & Don'ts)

### What You SHOULD Do:
* **Think Declaratively:** Tell Java *what* you want to achieve, not *how* to loop through it.
* **Keep it Stateless:** Operations should not depend on external mutable variables. 
* **Use Method References:** Prefer `User::getName` over `user -> user.getName()` for cleaner code.
* **Break Lines:** Put each Stream operation on a new line for better readability during code reviews.

### What You MUST NOT Do:
* **Never Reuse a Stream:** Once a terminal operation is invoked, the stream is closed. Reusing it throws an `IllegalStateException`.
* **Never Modify the Source:** Do not add or remove elements from the underlying collection while streaming it (`ConcurrentModificationException`).
* **Avoid Heavy Logic in Lambdas:** If your `.map()` or `.filter()` block is more than 3 lines, extract it into a separate private method.
* **Don't Blindly Use Parallel Streams:** `.parallelStream()` has overhead. Only use it for massive datasets where independent, CPU-intensive processing is required.

---

## 3. Data Structures & Scenarios

Streams are primarily used with Collections and Arrays. Here is how and when to use them:

| Data Structure | How to Create Stream | Best Use Case Scenario |
| :--- | :--- | :--- |
| **List / Set** | `list.stream()` | Filtering active users, mapping Entities to DTOs, sorting records. |
| **Map** | `map.entrySet().stream()` | Iterating over keys/values, filtering map entries, transforming a Map into a List. |
| **Array** | `Arrays.stream(array)` | Processing raw arrays (e.g., converting an array of Strings to uppercase). |
| **Primitive Data**| `IntStream.range(1, 10)` | Generating sequential numbers, avoiding boxing/unboxing overhead. |

---

## 4. The Arsenal: Must-Know Functions

### A. Intermediate Operations (The Builders - Lazy)
These return a new Stream and do not execute until a terminal operation is called.

* **`filter(Predicate)`**
  * **What it does:** Keeps only elements that match a condition.
  * **Scenario:** Fetching only active users from a database result.
  * `stream.filter(User::isActive)`

* **`map(Function)`**
  * **What it does:** Transforms one object into another.
  * **Scenario:** Converting a list of `User` entities into `UserDTO`s.
  * `stream.map(user -> new UserDTO(user.getId(), user.getName()))`

* **`flatMap(Function)`**
  * **What it does:** Flattens nested structures (e.g., `List<List<String>>` -> `List<String>`).
  * **Scenario:** Extracting all roles from a list of users where each user has a `List<Role>`.
  * `stream.flatMap(user -> user.getRoles().stream())`

* **`distinct()`**
  * **What it does:** Removes duplicates (relies on `equals()` and `hashCode()`).
  * **Scenario:** Getting a unique list of departments from a list of employees.

* **`sorted(Comparator)`**
  * **What it does:** Sorts the elements.
  * **Scenario:** Sorting transactions by date descending.
  * `stream.sorted(Comparator.comparing(Transaction::getDate).reversed())`

### B. Terminal Operations (The Triggers - Eager)
These produce a final result (a Collection, a single value, or void) and close the stream.

* **`collect(Collector)`**
  * **What it does:** Repackages the stream elements into a Collection (List, Set, Map).
  * **Scenario:** Saving the filtered stream back into a variable.
  * `stream.collect(Collectors.toList())` *(Note: `stream.toList()` is preferred in Java 16+)*

* **`forEach(Consumer)`**
  * **What it does:** Executes logic for each element (returns void).
  * **Scenario:** Printing values or triggering an external API for each item.
  * `stream.forEach(System.out::println)`

* **`reduce(BinaryOperator)`**
  * **What it does:** Combines elements into a single value.
  * **Scenario:** Calculating the total sum of all employee salaries.
  * `stream.map(Employee::getSalary).reduce(0, Integer::sum)`

* **`anyMatch(Predicate)` / `allMatch(Predicate)`**
  * **What it does:** Returns a boolean if any/all elements match a condition. Short-circuits (stops processing early if the answer is found).
  * **Scenario:** Checking if there is *at least one* admin in a list of users.
  * `stream.anyMatch(user -> user.getRole().equals("ADMIN"))`

* **`count()`**
  * **What it does:** Returns the total number of elements (`long`).
  * **Scenario:** Counting how many orders are "PENDING".