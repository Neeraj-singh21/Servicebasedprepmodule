package com.servicebasedprep.stream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Question 5: What is flatMap()? How is it different from map()? Write a code example.
 * 
 * Company Tags: TCS, Infosys, Wipro, Cognizant, Codefinity, Medium, LeetCode Discuss
 * Frequency: 8+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q05_MapVsFlatMap {

    public static void demonstrateMapVsFlatMap() {
        List<Employee> employees = Arrays.asList(
            new Employee(101, "Neeraj", 90000, "Engineering", Arrays.asList("Bangalore", "Pune", "Hyderabad")),
            new Employee(102, "Sunil", 75000, "IT", Arrays.asList("Delhi", "Noida")),
            new Employee(103, "Kavita", 82000, "Finance", Arrays.asList("Mumbai", "Pune", "Bangalore"))
        );

        System.out.println("--- 1. map() Demonstration (1-to-1 Transformation) ---");
        // map(): Transforms each Employee into a single value (e.g. Employee -> String Name)
        List<String> names = employees.stream()
                .map(Employee::getName) // 1 Employee -> 1 Name
                .collect(Collectors.toList());
        System.out.println("map(Employee::getName) -> List<String>: " + names);

        // If map() is applied on a collection getter:
        // Result is nested: List<List<String>>
        List<List<String>> nestedCities = employees.stream()
                .map(Employee::getCitiesVisited) // 1 Employee -> 1 List<String>
                .collect(Collectors.toList());
        System.out.println("map(Employee::getCitiesVisited) -> List<List<String>>: " + nestedCities);

        System.out.println("\n--- 2. flatMap() Demonstration (1-to-Many Flattening) ---");
        // flatMap(): Flattens Stream<List<String>> into a single flattened Stream<String>
        List<String> allUniqueCities = employees.stream()
                .flatMap(emp -> emp.getCitiesVisited().stream()) // Flattens streams of cities into 1 stream
                .distinct()
                .sorted()
                .collect(Collectors.toList());
        System.out.println("flatMap(emp -> emp.getCitiesVisited().stream()) -> Distinct Flat List: " + allUniqueCities);

        System.out.println("\n--- 3. Traditional Nested Loops Equivalent for flatMap() ---");
        List<String> flatListLoop = new ArrayList<>();
        for (Employee emp : employees) {
            for (String city : emp.getCitiesVisited()) {
                if (!flatListLoop.contains(city)) {
                    flatListLoop.add(city);
                }
            }
        }
        System.out.println("Nested For-Loop Equivalent Result: " + flatListLoop);
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q05: map() vs flatMap() Deep Dive | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        demonstrateMapVsFlatMap();

        System.out.println("\n--- 4. Summary Table ---");
        System.out.printf("%-18s | %-32s | %-32s%n", "Feature", "map()", "flatMap()");
        System.out.println("-----------------------------------------------------------------------------------------");
        System.out.printf("%-18s | %-32s | %-32s%n", "Operation", "Transform (Mapping)", "Transform + Flatten (Flattens 1 level)");
        System.out.printf("%-18s | %-32s | %-32s%n", "Input / Output", "1 input produces 1 output", "1 input produces a Stream of outputs");
        System.out.printf("%-18s | %-32s | %-32s%n", "Function Signature", "Function<T, R>", "Function<T, Stream<R>>");
        System.out.printf("%-18s | %-32s | %-32s%n", "Example Use Case", "Employee -> Emp.getName()", "Order -> Order.getItems()");
    }
}
