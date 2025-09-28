package com.example.task9.part2.t1;



import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Person people[] = new Person[]{
                new Person("female", 18, "Ангелина"),
                new Person("male", 50, "Олег"),
                new Person("male", 10,"Глеб")
        };
        Arrays.stream(people)
                .peek(Person::getName).forEach(System.out::println);
    }


}
