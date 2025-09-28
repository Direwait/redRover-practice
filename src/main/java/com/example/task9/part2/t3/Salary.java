package com.example.task9.part2.t3;


import com.example.task9.part2.t2.Employee;

import java.util.Arrays;

public class Salary {
    public static double getSum(Employee[] employees) {
        return Arrays.stream(employees)
                .mapToDouble(Employee::getSalary)
                .sum();
    }
}
