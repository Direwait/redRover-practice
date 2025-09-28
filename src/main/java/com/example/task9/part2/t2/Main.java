package com.example.task9.part2.t2;

import com.example.task9.part2.t3.Salary;

import java.util.stream.Stream;


public class Main {
    public static void main(String[] args) {
        Employee employee_1 = new Employee("Саша", 19, "male", 123d);
        Employee employee_2 = new Employee("Саша", 19, "female", 12332d);
        Employee employee_3 = new Employee("Олег", 19, "male", 2131d);

        System.out.println(employee_1.isSameName(employee_2));
        System.out.println(employee_1.isSameName(employee_3));
        Employee[] employees=new Employee[]{employee_1,employee_2};
        System.out.println(Salary.getSum(employees));
    }
}
