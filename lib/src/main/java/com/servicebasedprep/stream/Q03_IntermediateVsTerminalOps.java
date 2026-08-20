package com.servicebasedprep.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Question 3: Explain intermediate vs terminal operations in Stream API. Give 3 examples each.
 * 
 * Company Tags: TCS, Infosys, Wipro, Cognizant, Codefinity, JavaTechOnline
 * Frequency: 8+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q03_IntermediateVsTerminalOps {

    public static void demonstrateIntermediateOperations() {
        System.out.println("--- 1. Intermediate Operations (Transform / Lazy / Return Stream) ---");
        List<String> techList = Arrays.asList("Java", "Spring", "Kafka", "Docker", "Java", "Kubernetes");

        System.out.println("Source: " + techList);

        // Example 1: filter (Predicate) -> Keeps elements matching condition
        // Example 2: distinct() -> Removes duplicates based on equals()
        // Example 3: map (Function) -> Transforms element to another type/value
        List<String> transformed = techList.stream()
                .filter(s -> s.length() > 4)        // Interm 1: length > 4
                .distinct()                         // Interm 2: removes duplicate "Java"
                .map(String::toUpperCase)           // Interm 3: uppercase
                .sorted()                           // Interm 4: sorted
                .collect(Collectors.toList());      // Terminal

        System.out.println("Result after filter > 4 + distinct + map(toUpperCase) + sorted: " + transformed);
    }

    public static void demonstrateTerminalOperations() {
        System.out.println("\n--- 2. Terminal Operations (Trigger Pipeline / Eager / Close Stream) ---");
        List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 50);

        // Example 1: collect() -> Accumulates elements into Collection/Container
        List<Integer> doubled = numbers.stream().map(n -> n * 2).collect(Collectors.toList());
        System.out.println("Terminal 1 - collect(): " + doubled);

        // Example 2: count() -> Returns total count (long)
        long count = numbers.stream().filter(n -> n > 25).count();
        System.out.println("Terminal 2 - count() for n > 25: " + count);

        // Example 3: reduce() -> Combines elements into a single aggregate value
        int sum = numbers.stream().reduce(0, Integer::sum);
        System.out.println("Terminal 3 - reduce() sum: " + sum);

        // Example 4: anyMatch() -> Returns boolean with short-circuiting
        boolean hasGreaterThan40 = numbers.stream().anyMatch(n -> n > 40);
        System.out.println("Terminal 4 - anyMatch(n > 40): " + hasGreaterThan40);
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q03: Intermediate vs Terminal Operations | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        demonstrateIntermediateOperations();
        demonstrateTerminalOperations();

        System.out.println("\n--- 3. Summary Comparison Table ---");
        System.out.printf("%-18s | %-32s | %-32s%n", "Feature", "Intermediate Operations", "Terminal Operations");
        System.out.println("-----------------------------------------------------------------------------------------");
        System.out.printf("%-18s | %-32s | %-32s%n", "Return Type", "Returns Stream<T> (Chainable)", "Returns Non-Stream (Value/Void)");
        System.out.printf("%-18s | %-32s | %-32s%n", "Execution Mode", "Lazy (Nothing executes yet)", "Eager (Starts pipeline execution)");
        System.out.printf("%-18s | %-32s | %-32s%n", "Count in Pipeline", "Can have 0, 1, or many", "Exactly 1 at the end");
        System.out.printf("%-18s | %-32s | %-32s%n", "Examples", "filter, map, distinct, sorted", "collect, count, reduce, forEach");
    }
}
