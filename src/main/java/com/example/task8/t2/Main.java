package com.example.task8.t2;

import com.example.task8.t3.Salary;

import java.util.Arrays;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        Employee employees[] = new Employee[]{
                new Employee("Саша", 10_000d, 2),
                new Employee("Алена", 5000d, 1),
                new Employee("Даня", 102d,0)
        };
        System.out.println(Arrays.toString(TaxPayment.calculateTaxes(employees)));

        System.out.println("Задание 3");
        System.out.println(Salary.getSum(employees));
    }
}
