package com.servicebasedprep.stream;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

/**
 * Question 6: Find the maximum salary from a list of Employee objects using Stream API.
 * 
 * Company Tags: TCS, Infosys, Wipro, HCL, Cognizant, Hirist, Glassdoor
 * Frequency: 7+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q06_MaxSalaryEmployee {

    /**
     * APPROACH 1: Traditional Linear Scan Loop
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public static Employee findMaxSalaryEmployeeTraditional(List<Employee> list) {
        if (list == null || list.isEmpty()) return null;

        Employee topEmp = list.get(0);
        for (int i = 1; i < list.size(); i++) {
            if (list.get(i).getSalary() > topEmp.getSalary()) {
                topEmp = list.get(i);
            }
        }
        return topEmp;
    }

    /**
     * APPROACH 2A: Stream max() with Comparator.comparingDouble
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public static Optional<Employee> findMaxSalaryEmployeeStream(List<Employee> list) {
        if (list == null) return Optional.empty();

        return list.stream()
                .max(Comparator.comparingDouble(Employee::getSalary));
    }

    /**
     * APPROACH 2B: Stream mapToDouble().max() for Raw Numeric Maximum Salary
     */
    public static double findMaxSalaryValueOnly(List<Employee> list) {
        if (list == null || list.isEmpty()) return 0.0;

        return list.stream()
                .mapToDouble(Employee::getSalary)
                .max()
                .orElse(0.0);
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q06: Find Maximum Salary Employee | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        List<Employee> list = Arrays.asList(
            new Employee(101, "Vikram", 65000, "IT"),
            new Employee(102, "Sneha", 95000, "Management"),
            new Employee(103, "Manish", 42000, "Finance"),
            new Employee(104, "Priya", 110000, "Executive")
        );

        System.out.println("Employees:");
        list.forEach(e -> System.out.println("  " + e));

        Employee trad = findMaxSalaryEmployeeTraditional(list);
        System.out.println("\n[Approach 1 - Traditional For Loop]: " + trad);

        Optional<Employee> streamEmp = findMaxSalaryEmployeeStream(list);
        System.out.println("[Approach 2A - Stream max(Comparator)]: " + streamEmp.orElse(null));

        double rawMax = findMaxSalaryValueOnly(list);
        System.out.println("[Approach 2B - Stream mapToDouble().max()]: " + rawMax);
    }
}
