package com.servicebasedprep.stream;

import java.util.Arrays;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;

/**
 * Question 14: What is a method reference? Explain 4 types with examples.
 * 
 * Company Tags: Infosys GFG Experience, TCS, Wipro, Cognizant, Medium, Reddit r/java
 * Frequency: 7+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q14_MethodReferenceFourTypes {

    static class StringUtils {
        public static boolean isLongString(String s) {
            return s != null && s.length() > 5;
        }

        public void printWithPrefix(String s) {
            System.out.println("  [PREFIX]: " + s);
        }
    }

    public static void demonstrateFourTypes() {
        System.out.println("--- 4 Types of Method References in Java 8 ---");

        List<String> words = Arrays.asList("apple", "banana", "cherry", "dragonfruit");

        // TYPE 1: Reference to a STATIC Method -> ClassName::staticMethod
        // Lambda equivalent: s -> StringUtils.isLongString(s)
        List<String> longWords = words.stream()
                .filter(StringUtils::isLongString)
                .collect(Collectors.toList());
        System.out.println("1. Static Method Reference (StringUtils::isLongString): " + longWords);

        // TYPE 2: Reference to an INSTANCE Method of a PARTICULAR Object -> containingObject::instanceMethod
        // Lambda equivalent: s -> utils.printWithPrefix(s)
        StringUtils utils = new StringUtils();
        System.out.println("\n2. Particular Object Instance Reference (utils::printWithPrefix):");
        words.forEach(utils::printWithPrefix);

        // TYPE 3: Reference to an INSTANCE Method of an ARBITRARY Object of a Particular Type -> ClassName::instanceMethod
        // Lambda equivalent: (s) -> s.toUpperCase()
        List<String> upperWords = words.stream()
                .map(String::toUpperCase) // Calls toUpperCase() on whatever String object arrives in pipeline
                .collect(Collectors.toList());
        System.out.println("\n3. Arbitrary Object Instance Reference (String::toUpperCase): " + upperWords);

        // Another Type 3 example: BiFunction comparator -> (s1, s2) -> s1.compareToIgnoreCase(s2)
        BiFunction<String, String, Integer> comp = String::compareToIgnoreCase;
        System.out.println("   String::compareToIgnoreCase(\"java\", \"JAVA\"): " + comp.apply("java", "JAVA"));

        // TYPE 4: Reference to a CONSTRUCTOR -> ClassName::new
        // Lambda equivalent: () -> new Employee(1, "Default", 50000, "General")
        Supplier<Employee> defaultEmpSupplier = () -> new Employee(0, "Guest", 30000, "Contract");
        Function<String, StringBuilder> builderConstructor = StringBuilder::new;

        System.out.println("\n4. Constructor Reference (StringBuilder::new & Employee::new):");
        System.out.println("   Created: " + defaultEmpSupplier.get());
        System.out.println("   Builder: " + builderConstructor.apply("Initial text"));
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q14: 4 Types of Method References | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        demonstrateFourTypes();

        System.out.println("\n--- Summary Syntax Cheat Sheet ---");
        System.out.printf("%-32s | %-28s | %-28s%n", "Method Reference Type", "Syntax", "Lambda Equivalent");
        System.out.println("-----------------------------------------------------------------------------------------");
        System.out.printf("%-32s | %-28s | %-28s%n", "1. Static Method", "Math::max", "(a, b) -> Math.max(a, b)");
        System.out.printf("%-32s | %-28s | %-28s%n", "2. Specific Instance Method", "System.out::println", "x -> System.out.println(x)");
        System.out.printf("%-32s | %-30s | %-28s%n", "3. Arbitrary Instance Method", "String::length", "s -> s.length()");
        System.out.printf("%-32s | %-28s | %-28s%n", "4. Constructor Reference", "ArrayList::new", "() -> new ArrayList<>()");
    }
}
