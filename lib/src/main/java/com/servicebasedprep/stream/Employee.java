package com.servicebasedprep.stream;

import java.util.Arrays;
import java.util.List;

/**
 * Common Employee Model used across Stream API interview questions.
 * 
 * @author Neeraj Singh
 */
public class Employee {
    private int id;
    private String name;
    private double salary;
    private String department;
    private List<String> citiesVisited;

    public Employee(int id, String name, double salary, String department) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.department = department;
        this.citiesVisited = Arrays.asList("Delhi", "Bangalore");
    }

    public Employee(int id, String name, double salary, String department, List<String> citiesVisited) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.department = department;
        this.citiesVisited = citiesVisited;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    public String getDepartment() {
        return department;
    }

    public List<String> getCitiesVisited() {
        return citiesVisited;
    }

    @Override
    public String toString() {
        return String.format("Employee[id=%d, name='%s', salary=%.1f, dept='%s']",
                id, name, salary, department);
    }
}
