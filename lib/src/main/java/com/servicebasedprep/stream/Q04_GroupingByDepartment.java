package com.servicebasedprep.stream;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Question 4: Use Stream.collect(Collectors.groupingBy()) to group employees by department.
 * 
 * Company Tags: TCS, Infosys, Wipro, Cognizant, Medium, Hirist, Glassdoor
 * Frequency: 7+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q04_GroupingByDepartment {

    /**
     * APPROACH 1: Traditional For-Loop Map Accumulator
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public static Map<String, List<Employee>> groupByDepartmentTraditional(List<Employee> employees) {
        Map<String, List<Employee>> map = new LinkedHashMap<>();
        if (employees == null) return map;

        for (Employee emp : employees) {
            String dept = emp.getDepartment();
            if (!map.containsKey(dept)) {
                map.put(dept, new ArrayList<>());
            }
            map.get(dept).add(emp);
        }

        return map;
    }

    /**
     * APPROACH 2A: Java 8 Collectors.groupingBy() (Basic)
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public static Map<String, List<Employee>> groupByDepartmentStream(List<Employee> employees) {
        if (employees == null) return Collections.emptyMap();

        return employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));
    }

    /**
     * APPROACH 2B: Advanced GroupingBy - Group by Dept & Extract Only Employee Names
     */
    public static Map<String, List<String>> groupByDeptNamesOnly(List<Employee> employees) {
        if (employees == null) return Collections.emptyMap();

        return employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.mapping(Employee::getName, Collectors.toList())
                ));
    }

    /**
     * APPROACH 2C: Advanced GroupingBy - Count Employees Per Department
     */
    public static Map<String, Long> countEmployeesPerDept(List<Employee> employees) {
        if (employees == null) return Collections.emptyMap();

        return employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.counting()
                ));
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q04: Grouping By Department | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        List<Employee> employees = Arrays.asList(
            new Employee(1, "Aarav", 60000, "IT"),
            new Employee(2, "Bhavna", 75000, "HR"),
            new Employee(3, "Chirag", 85000, "IT"),
            new Employee(4, "Deepa", 50000, "Finance"),
            new Employee(5, "Eshan", 92000, "IT"),
            new Employee(6, "Farhan", 68000, "HR")
        );

        System.out.println("[Approach 1 - Traditional For Loop]:");
        Map<String, List<Employee>> tradMap = groupByDepartmentTraditional(employees);
        tradMap.forEach((dept, list) -> System.out.println("  " + dept + " -> " + list));

        System.out.println("\n[Approach 2A - Stream groupingBy(Dept)]:");
        Map<String, List<Employee>> streamMap = groupByDepartmentStream(employees);
        streamMap.forEach((dept, list) -> System.out.println("  " + dept + " -> " + list));

        System.out.println("\n[Approach 2B - Advanced groupingBy (Dept -> List<Names>)]:");
        Map<String, List<String>> namesMap = groupByDeptNamesOnly(employees);
        namesMap.forEach((dept, names) -> System.out.println("  " + dept + " -> " + names));

        System.out.println("\n[Approach 2C - Advanced groupingBy (Dept -> Count)]:");
        Map<String, Long> countMap = countEmployeesPerDept(employees);
        countMap.forEach((dept, count) -> System.out.println("  " + dept + " -> " + count + " employees"));
    }
}
