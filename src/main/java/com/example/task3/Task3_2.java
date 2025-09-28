package com.example.task3;

import java.util.Random;

public class Task3_2 {
    public static void main(String[] args) {
        Random random = new Random();
        System.out.println("\nЗадание 1");
        int a = random.nextInt(1,20),
                b = random.nextInt(1,20);
        task1();
        task2();
        task3();
    }

    public static void task1() {
        System.out.println("Задание 1");
        for (int i = 0; i <= 15; i++) {
            System.out.println(i);
        }
    }

    public static void task2() {
        System.out.println("Задание 2");
        double num=5;
        double pow=1;
        double temp=0;

        while (temp<10_000) {
            temp = Math.pow(num, pow);
            if (temp<10_100)
                System.out.println(temp);
            pow++;
        }
    }

    public static void task3() {
        System.out.println("\nЗадание 3");
        System.out.println("Вариант а");
        for (int i=40; i<=60; i=i+1) {
            if(i%4==0)
                System.out.println(i);
        }
        System.out.println("Вариант б");
        for (int i=40; i<=60; i=i+4) {
            System.out.println(i);
        }
    }
}
