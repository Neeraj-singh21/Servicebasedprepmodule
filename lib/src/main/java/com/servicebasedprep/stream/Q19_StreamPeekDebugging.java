package com.servicebasedprep.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Question 19: Explain Stream.peek() — when to use it and common mistakes.
 * 
 * Company Tags: TCS, Infosys, Wipro, Cognizant, Medium, Reddit r/java, LeetCode Discuss
 * Frequency: 4+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q19_StreamPeekDebugging {

    public static void demonstratePeekCorrectUsage() {
        System.out.println("--- 1. Correct Usage of peek() (For Debugging Pipeline Stages) ---");

        List<String> rawNames = Arrays.asList("rahul", "amit", "sneha", "deepak");

        List<String> processed = rawNames.stream()
                .peek(name -> System.out.println("  [Step 1 - Raw Element]: " + name))
                .map(String::toUpperCase)
                .peek(upper -> System.out.println("  [Step 2 - After toUpperCase]: " + upper))
                .filter(name -> name.startsWith("A") || name.startsWith("R"))
                .peek(filtered -> System.out.println("  [Step 3 - After Filter A/R]: " + filtered))
                .collect(Collectors.toList());

        System.out.println("Final Collected Result: " + processed);
    }

    public static void demonstratePeekPitfalls() {
        System.out.println("\n--- 2. Common Mistake: Expecting peek() to Execute Without Terminal Op ---");

        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5);

        // Trap 1: No terminal operation -> peek() NEVER executes!
        System.out.println("Running stream pipeline with peek() but NO terminal operation:");
        list.stream().peek(n -> System.out.println("This will NEVER print! " + n));
        System.out.println("Notice: Nothing was printed because Streams are LAZY!");

        // Trap 2: Modifying objects inside peek (Anti-Pattern / Side Effects)
        System.out.println("\n--- 3. Anti-Pattern: Modifying State Inside peek() ---");
        System.out.println("DO NOT use peek() to modify element state. Use map() for data transformations!");
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q19: Stream.peek() Debugging & Traps | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        demonstratePeekCorrectUsage();
        demonstratePeekPitfalls();

        System.out.println("\n--- 4. Summary Rules for Interviews ---");
        System.out.println("1. USE CASE: peek() exists exclusively for debugging (observing elements in the pipeline without modifying).");
        System.out.println("2. NON-INTERFERENCE: The Consumer inside peek() should be non-interfering and stateless.");
        System.out.println("3. JAVA 9+ OPTIMIZATION: stream.peek(...).count() might completely skip peek() in Java 9+");
        System.out.println("   if the compiler can determine the count directly from the stream source size!");
    }
}
