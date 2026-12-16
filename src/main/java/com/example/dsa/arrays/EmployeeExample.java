package com.example.dsa.arrays;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

public class EmployeeExample {


    public static void main(String[] args) {


    }

    private List<Employee> getEmployees() {
        List<Employee> employeeList = Arrays.asList(
                new Employee(7000, "akshat"),
                new Employee(5000, "gaurav"),
                new Employee(8000, "nikhil"),
                new Employee(9000, "sahil"),
                new Employee(4000, "anuj"),
                new Employee(9000, "diptanshu")
        );
        return employeeList;
    }
}



class Employee {
    long salary;
    String name;

    public Employee(long salary, String name) {
        this.salary = salary;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "salary=" + salary +
                ", name='" + name + '\'' +
                '}';
    }
}
