package com.example.task9.part2.t2;

public class Employee {
    private final String name;
    private final int age;
    private final String sex;
    private final double salary;

    public Employee(String name, int age, String sex, double salary) {
        this.name = name;
        this.age = age;
        this.sex = sex;
        this.salary = salary;

    }
    public boolean isSameName(Employee employee) {
       return this.name.equals(employee.getName());
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }
}
