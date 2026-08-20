package com.servicebasedprep.stream;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Question 7: Use Collectors.toMap() to convert a list of Employee objects to a Map<Id, Name>.
 * 
 * Company Tags: TCS, Infosys, Wipro, Cognizant, Medium, JavaTechOnline
 * Frequency: 5+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q07_ListToMapCollectors {

    /**
     * APPROACH 1: Traditional Loop Map Population
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public static Map<Integer, String> convertListToMapTraditional(List<Employee> list) {
        Map<Integer, String> map = new LinkedHashMap<>();
        if (list == null) return map;

        for (Employee emp : list) {
            map.put(emp.getId(), emp.getName());
        }

        return map;
    }

    /**
     * APPROACH 2A: Using Collectors.toMap() (Basic)
     * WARNING: Throws IllegalStateException: Duplicate key if two employees have same ID!
     */
    public static Map<Integer, String> convertListToMapBasic(List<Employee> list) {
        if (list == null) return Collections.emptyMap();

        return list.stream()
                .collect(Collectors.toMap(
                        Employee::getId,
                        Employee::getName
                ));
    }

    /**
     * APPROACH 2B: Using Collectors.toMap() with Merge Function (Production Standard!)
     * Handles duplicate IDs gracefully without crashing.
     */
    public static Map<Integer, String> convertListToMapWithMergeFunction(List<Employee> list) {
        if (list == null) return Collections.emptyMap();

        return list.stream()
                .collect(Collectors.toMap(
                        Employee::getId,
                        Employee::getName,
                        (existingVal, newVal) -> newVal, // If duplicate ID exists, keep newest
                        LinkedHashMap::new               // Preserve insertion order
                ));
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q07: List to Map Conversion with Collectors.toMap | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        List<Employee> list = Arrays.asList(
            new Employee(101, "Amit", 50000, "IT"),
            new Employee(102, "Bina", 60000, "HR"),
            new Employee(103, "Chetan", 70000, "Finance"),
            new Employee(102, "Bina Updated", 65000, "HR") // Duplicate ID 102!
        );

        System.out.println("Input List (Contains Duplicate ID 102):");
        list.forEach(e -> System.out.println("  " + e));

        Map<Integer, String> res1 = convertListToMapTraditional(list);
        System.out.println("\n[Approach 1 - Traditional For Loop]:\n  " + res1);

        Map<Integer, String> res2 = convertListToMapWithMergeFunction(list);
        System.out.println("\n[Approach 2 - Collectors.toMap with (existing, replace) -> replace]:\n  " + res2);
    }
}
