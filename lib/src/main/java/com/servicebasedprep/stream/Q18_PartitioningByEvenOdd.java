package com.servicebasedprep.stream;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Question 18: Use Collectors.partitioningBy() to split a list into two groups (e.g., even/odd).
 * 
 * Company Tags: TCS, Infosys, Wipro, Cognizant, Medium, JavaTechOnline
 * Frequency: 4+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q18_PartitioningByEvenOdd {

    /**
     * APPROACH 1: Traditional Loop Partitioning
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public static Map<Boolean, List<Integer>> partitionEvenOddTraditional(List<Integer> numbers) {
        Map<Boolean, List<Integer>> map = new HashMap<>();
        map.put(true, new ArrayList<>());  // even numbers
        map.put(false, new ArrayList<>()); // odd numbers

        if (numbers == null) return map;

        for (int num : numbers) {
            if (num % 2 == 0) {
                map.get(true).add(num);
            } else {
                map.get(false).add(num);
            }
        }

        return map;
    }

    /**
     * APPROACH 2A: Using Collectors.partitioningBy() (Basic)
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public static Map<Boolean, List<Integer>> partitionEvenOddStream(List<Integer> numbers) {
        if (numbers == null) return Collections.emptyMap();

        return numbers.stream()
                .collect(Collectors.partitioningBy(n -> n % 2 == 0));
    }

    /**
     * APPROACH 2B: Downstream Collector with partitioningBy
     * Split Employees by Salary > 70k and count employees in each partition
     */
    public static Map<Boolean, Long> partitionEmployeesCount(List<Employee> employees) {
        if (employees == null) return Collections.emptyMap();

        return employees.stream()
                .collect(Collectors.partitioningBy(
                        emp -> emp.getSalary() > 70000,
                        Collectors.counting()
                ));
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q18: PartitioningBy in Stream API | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        List<Integer> numbers = Arrays.asList(12, 35, 48, 77, 90, 23, 16, 51);
        System.out.println("Numbers: " + numbers);

        Map<Boolean, List<Integer>> res1 = partitionEvenOddTraditional(numbers);
        System.out.println("\n[Approach 1 - Traditional For Loop]:");
        System.out.println("  Even (true):  " + res1.get(true));
        System.out.println("  Odd  (false): " + res1.get(false));

        Map<Boolean, List<Integer>> res2 = partitionEvenOddStream(numbers);
        System.out.println("\n[Approach 2A - Stream Collectors.partitioningBy]:");
        System.out.println("  Even (true):  " + res2.get(true));
        System.out.println("  Odd  (false): " + res2.get(false));

        List<Employee> emps = Arrays.asList(
            new Employee(1, "Ankit", 80000, "IT"),
            new Employee(2, "Bina", 55000, "HR"),
            new Employee(3, "Chetan", 95000, "Finance"),
            new Employee(4, "Deepa", 60000, "IT")
        );

        Map<Boolean, Long> empPartition = partitionEmployeesCount(emps);
        System.out.println("\n[Approach 2B - Partition Employees (Salary > 70k -> Count)]:");
        System.out.println("  High Earners (true):  " + empPartition.get(true) + " employees");
        System.out.println("  Low Earners  (false): " + empPartition.get(false) + " employees");
    }
}
