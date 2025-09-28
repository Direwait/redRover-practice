package com.example.task3;

import java.util.Random;

public class Task3 {
    public static void main(String[] args) {
        Random random = new Random();
        System.out.println("\nЗадание 1");
        int a = random.nextInt(1,20),
                b = random.nextInt(1,20);
        task1(a,b);
        task2(a,b);
        task3(a);
    }

    public static void task1(int a, int b) {
        System.out.printf("a:%s b:%s\n",a,b);
        if (a==b)
            System.out.println("a == b");
        else if (a>b)
            System.out.println("a > b");
        else
            System.out.println("a < b");
    }

    public static void task2(int a, int b) {
        System.out.println("\nЗадание 2");
        if ((a+b)%2==0)
            System.out.println("maybe a and b are even");
        else System.out.println("some variable is odd");
    }

    public static void task3(int a) {
        System.out.println("\nЗадание 3");
        if (a>10)
            System.out.println("больше 10");
        if (a<100)
            System.out.println("больше 100");
        if (a/2>20)
            System.out.println("результат деления на 2 больше 20");
        if (a>=5 && a<=40)
            System.out.println("результат деления на 2 больше 20");
        else System.out.println("значение переменной меньше 5 или больше 40 ");
    }
}
