package com.servicebasedprep.stream;

import java.util.Random;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

/**
 * Question 11: What are Functional Interfaces? Name 4: Predicate, Function, Consumer, Supplier.
 * 
 * Company Tags: TCS, Infosys, Wipro, Cognizant, Medium, PapersAdda, Glassdoor
 * Frequency: 9+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q11_FourFunctionalInterfaces {

    public static void demonstrateCoreFourInterfaces() {
        System.out.println("--- The 4 Core Built-In Functional Interfaces in Java 8 ---");

        // 1. PREDICATE<T> -> SAM: boolean test(T t)
        // Used for condition evaluations (e.g. stream.filter)
        Predicate<Integer> isEven = n -> n % 2 == 0;
        Predicate<Integer> isPositive = n -> n > 0;
        System.out.println("1. Predicate<T> (SAM: boolean test(T t)):");
        System.out.println("   isEven.test(4): " + isEven.test(4));
        System.out.println("   isEven.and(isPositive).test(6): " + isEven.and(isPositive).test(6));

        // 2. FUNCTION<T, R> -> SAM: R apply(T t)
        // Used for transformations/mapping (e.g. stream.map)
        Function<String, Integer> stringLength = String::length;
        Function<Integer, Integer> multiplyBy10 = n -> n * 10;
        System.out.println("\n2. Function<T, R> (SAM: R apply(T t)):");
        System.out.println("   stringLength.apply(\"Neeraj\"): " + stringLength.apply("Neeraj"));
        System.out.println("   Chaining with andThen: " + stringLength.andThen(multiplyBy10).apply("Java"));

        // 3. CONSUMER<T> -> SAM: void accept(T t)
        // Used for side-effects / actions without returning anything (e.g. stream.forEach)
        Consumer<String> printer = msg -> System.out.println("   [Consumer Log]: " + msg);
        Consumer<String> upperPrinter = msg -> System.out.println("   [Upper Log]: " + msg.toUpperCase());
        System.out.println("\n3. Consumer<T> (SAM: void accept(T t)):");
        printer.andThen(upperPrinter).accept("Hello Stream API");

        // 4. SUPPLIER<T> -> SAM: T get()
        // Takes no input, produces/supplies an object (e.g. Optional.orElseGet)
        Supplier<Double> randomSupplier = Math::random;
        Supplier<String> tokenSupplier = () -> "AUTH-TOKEN-" + new Random().nextInt(100000);
        System.out.println("\n4. Supplier<T> (SAM: T get()):");
        System.out.println("   randomSupplier.get(): " + randomSupplier.get());
        System.out.println("   tokenSupplier.get():  " + tokenSupplier.get());
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q11: 4 Core Functional Interfaces Deep Dive | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        demonstrateCoreFourInterfaces();

        System.out.println("\n--- Quick Reference Summary ---");
        System.out.printf("%-15s | %-20s | %-12s | %-12s | %-22s%n",
                "Interface", "Single Abstract Method", "Input Args", "Return Type", "Primary Stream Usage");
        System.out.println("-----------------------------------------------------------------------------------------");
        System.out.printf("%-15s | %-20s | %-12s | %-12s | %-22s%n", "Predicate<T>", "boolean test(T t)", "1 (T)", "boolean", ".filter(Predicate)");
        System.out.printf("%-15s | %-20s | %-12s | %-12s | %-22s%n", "Function<T,R>", "R apply(T t)", "1 (T)", "R", ".map(Function)");
        System.out.printf("%-15s | %-20s | %-12s | %-12s | %-22s%n", "Consumer<T>", "void accept(T t)", "1 (T)", "void", ".forEach(Consumer)");
        System.out.printf("%-15s | %-20s | %-12s | %-12s | %-22s%n", "Supplier<T>", "T get()", "0 (None)", "T", ".orElseGet(Supplier)");
    }
}
