package com.example.task9.part2.t1;

public class Person {
    private final String name;
    private final int age;
    private final String sex;

    public String getName() {
        if(sex.equals("male"))
            return "Mr " + name;
        else if (sex.equals("female"))
            return "Mrs " + name;
        else
            return null;
    }

    public int getAge() {
        return age;
    }

    public String getSex() {
        return sex;
    }

    public Person(String sex, int age, String name) {
        this.sex = sex;
        this.age = age;
        this.name = name;
    }

    @Override
    public String toString() {
        return getName();
    }
}
