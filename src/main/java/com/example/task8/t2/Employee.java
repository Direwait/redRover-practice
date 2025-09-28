package com.example.task8.t2;

public class Employee {
    private final String name;
    private final Double salary;
    private final int countOfChildren;

    public String getName() {
        return name;
    }

    public Double getSalary() {
        return salary;
    }

    public int getCountOfChildren() {
        return countOfChildren;
    }

    public Employee(String name, Double salary, int countOfChildren) {
        this.name = name;
        this.salary = salary;
        this.countOfChildren = countOfChildren;
    }

}
