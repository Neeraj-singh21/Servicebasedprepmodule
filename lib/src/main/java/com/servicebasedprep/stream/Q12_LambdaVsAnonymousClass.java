package com.servicebasedprep.stream;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Question 12: What are Lambda Expressions? Rewrite an anonymous class as a Lambda. Why use them?
 * 
 * Company Tags: TCS Ninja/Digital, Infosys, Wipro, Cognizant, Medium, PapersAdda
 * Frequency: 9+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q12_LambdaVsAnonymousClass {

    public static void demonstrateRunnableRefactor() {
        System.out.println("--- 1. Refactoring Runnable Anonymous Class to Lambda ---");

        // Old Style: Anonymous Inner Class (Generates separate ClassName$1.class file)
        Runnable r1 = new Runnable() {
            @Override
            public void run() {
                System.out.println("  [Anonymous Inner Class]: Executed run()");
            }
        };

        // Modern Java 8 Style: Lambda Expression (Uses invokedynamic bytecode instruction)
        Runnable r2 = () -> System.out.println("  [Lambda Expression]: Executed run()");

        r1.run();
        r2.run();
    }

    public static void demonstrateComparatorRefactor() {
        System.out.println("\n--- 2. Refactoring Comparator Anonymous Class to Lambda ---");

        List<String> list1 = Arrays.asList("Banana", "Apple", "Dragonfruit", "Cherry");
        List<String> list2 = Arrays.asList("Banana", "Apple", "Dragonfruit", "Cherry");

        // Old Style: Anonymous Class
        Collections.sort(list1, new Comparator<String>() {
            @Override
            public int compare(String s1, String s2) {
                return Integer.compare(s1.length(), s2.length());
            }
        });
        System.out.println("Sorted by length (Anonymous Class): " + list1);

        // Modern Style: Lambda & Method Reference
        Collections.sort(list2, (s1, s2) -> Integer.compare(s1.length(), s2.length()));
        // Or even cleaner: list2.sort(Comparator.comparingInt(String::length));
        System.out.println("Sorted by length (Lambda):          " + list2);
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q12: Lambda Expressions vs Anonymous Classes | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        demonstrateRunnableRefactor();
        demonstrateComparatorRefactor();

        System.out.println("\n--- 3. Why Use Lambdas? (Core Benefits for Interviews) ---");
        System.out.println("1. BOILERPLATE REDUCTION: Eliminates 5-6 lines of ceremony down to a 1-liner.");
        System.out.println("2. MEMORY & CLASS LOADING: Anonymous classes create separate .class disk files.");
        System.out.println("   Lambdas use JVM invokedynamic (invokedynamic bytecode) which generates lightweight call sites in memory.");
        System.out.println("3. ENABLES FUNCTIONAL PROGRAMMING: Allows passing behavior/code as method arguments.");
        System.out.println("4. LEXICAL SCOPING: 'this' inside a Lambda refers to the enclosing class;");
        System.out.println("   'this' in an anonymous class refers to the anonymous inner class instance itself!");
    }
}
