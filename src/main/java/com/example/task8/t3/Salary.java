package com.example.task8.t3;

import com.example.task8.t2.Employee;

import java.util.Arrays;

public class Salary {
    public static double getSum(Employee[] employees) {
        return Arrays.stream(employees)
                .mapToDouble(Employee::getSalary)
                .sum();
    }
}
