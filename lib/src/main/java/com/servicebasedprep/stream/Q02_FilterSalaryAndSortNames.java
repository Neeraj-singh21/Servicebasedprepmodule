package com.servicebasedprep.stream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Question 2: Use Stream to filter a list of employees with salary > 50,000 and return sorted names.
 * 
 * Company Tags: Infosys Walk-in, TCS Ninja/Digital, Wipro, Cognizant, Medium, PapersAdda
 * Frequency: 10+ times (Very high priority)
 * 
 * @author Neeraj Singh
 */
public class Q02_FilterSalaryAndSortNames {

    /**
     * APPROACH 1: Traditional Imperative Loop & Sort
     * Time Complexity: O(n log n)
     * Space Complexity: O(n)
     */
    public static List<String> getHighEarnersNamesTraditional(List<Employee> employees) {
        List<String> result = new ArrayList<>();
        if (employees == null) return result;

        for (Employee emp : employees) {
            if (emp.getSalary() > 50000) {
                result.add(emp.getName());
            }
        }

        Collections.sort(result); // Alphabetical sort
        return result;
    }

    /**
     * APPROACH 2: Declarative Stream API Pipeline
     * Time Complexity: O(n log n)
     * Space Complexity: O(n)
     */
    public static List<String> getHighEarnersNamesStream(List<Employee> employees) {
        if (employees == null) return Collections.emptyList();

        return employees.stream()
                .filter(emp -> emp.getSalary() > 50000)
                .map(Employee::getName)
                .sorted()
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q02: Filter Salary > 50k & Sort Names | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        List<Employee> list = Arrays.asList(
            new Employee(101, "Rahul Sharma", 75000, "IT"),
            new Employee(102, "Pooja Verma", 45000, "HR"),
            new Employee(103, "Amit Singh", 82000, "Finance"),
            new Employee(104, "Neha Gupta", 35000, "IT"),
            new Employee(105, "Anjali Patil", 62000, "Engineering")
        );

        System.out.println("Employees List:");
        list.forEach(e -> System.out.println("  " + e));

        List<String> names1 = getHighEarnersNamesTraditional(list);
        List<String> names2 = getHighEarnersNamesStream(list);

        System.out.println("\n[Approach 1 - Traditional For Loop]: " + names1);
        System.out.println("[Approach 2 - Java 8 Stream API]:     " + names2);
    }
}
