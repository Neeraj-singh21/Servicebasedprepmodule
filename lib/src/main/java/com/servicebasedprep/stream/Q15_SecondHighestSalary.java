package com.servicebasedprep.stream;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

/**
 * Question 15: Find the second highest salary from a list using Stream API (without sorting fully).
 * 
 * Company Tags: TCS Walk-in Experience, Infosys, Wipro, Cognizant, Medium, Reddit r/java
 * Frequency: 7+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q15_SecondHighestSalary {

    /**
     * APPROACH 1: Linear Scan Without Sorting (Optimal O(n) Time, O(1) Space)
     * Time Complexity: O(n) - Single pass
     * Space Complexity: O(1)
     * 
     * Logic:
     * - Track 'highest' and 'secondHighest' double values.
     * - Handles duplicates gracefully.
     */
    public static Double findSecondHighestSalaryTraditional(List<Employee> list) {
        if (list == null || list.size() < 2) return null;

        double highest = Double.NEGATIVE_INFINITY;
        double secondHighest = Double.NEGATIVE_INFINITY;

        for (Employee emp : list) {
            double sal = emp.getSalary();
            if (sal > highest) {
                secondHighest = highest;
                highest = sal;
            } else if (sal > secondHighest && sal < highest) {
                secondHighest = sal;
            }
        }

        return (secondHighest != Double.NEGATIVE_INFINITY) ? secondHighest : null;
    }

    /**
     * APPROACH 2: Using Java 8 Stream API Pipeline
     * Time Complexity: O(n log n) due to sorted() internally
     * Space Complexity: O(n)
     * 
     * Logic:
     * - Map to salary
     * - distinct() to prevent duplicate highest salaries from occupying the 2nd slot
     * - sorted in reverse order
     * - skip(1) to bypass the highest salary
     * - findFirst() to grab the second highest
     */
    public static Optional<Double> findSecondHighestSalaryStream(List<Employee> list) {
        if (list == null || list.size() < 2) return Optional.empty();

        return list.stream()
                .map(Employee::getSalary)
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst();
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q15: Second Highest Salary in Stream API | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        List<Employee> employees = Arrays.asList(
            new Employee(1, "Vikas", 50000, "IT"),
            new Employee(2, "Rohan", 95000, "Management"),
            new Employee(3, "Gita", 95000, "Management"), // duplicate highest salary
            new Employee(4, "Deepak", 78000, "Finance"),
            new Employee(5, "Alka", 62000, "IT")
        );

        System.out.println("Employees List:");
        employees.forEach(e -> System.out.println("  " + e));

        Double res1 = findSecondHighestSalaryTraditional(employees);
        Optional<Double> res2 = findSecondHighestSalaryStream(employees);

        System.out.println("\n[Approach 1 - Single Pass Without Sorting O(n)]:  " + 
                (res1 != null ? res1 : "None"));
        System.out.println("[Approach 2 - Stream distinct + sorted + skip(1)]: " + 
                (res2.isPresent() ? res2.get() : "None"));
    }
}
