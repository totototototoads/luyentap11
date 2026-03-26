package javaapplication7;

import java.util.*;
import java.util.stream.Collectors;

class Employee {
    private int id;
    private String name;
    private double salary;
    
    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    
    public int getId() { return id; }
    public String getName() { return name; }
    public double getSalary() { return salary; }
    
    @Override
    public String toString() {
        return String.format("Employee{id=%d, name='%s', salary=%.2f}", id, name, salary);
    }
}

public class Bai3 {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
            new Employee(1, "John Doe", 800.0),
            new Employee(2, "Jane Smith", 1200.0),
            new Employee(3, "Bob Johnson", 950.0),
            new Employee(4, "Alice Brown", 1500.0)
        );
        
        System.out.println("All employees:");
        employees.forEach(System.out::println);
        
        List<String> highSalaryNames = employees.stream()
            .filter(emp -> emp.getSalary() > 1000)
            .map(Employee::getName)
            .sorted()
            .collect(Collectors.toList());
        
        System.out.println("\nEmployees with salary > 1000 (sorted by name):");
        highSalaryNames.forEach(System.out::println);
    }
}