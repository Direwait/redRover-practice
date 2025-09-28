package com.example.task2;

import java.util.Random;
import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Random random = new Random();
        System.out.println("Задание 1");
        int a = random.nextInt(0,20),b = random.nextInt(1,10);
        System.out.printf("a:%s b:%s\n",a,b);
        System.out.println(a + b);
        System.out.println(a * b);
        System.out.println(a / b);
        System.out.println(a - b);

        System.out.println("Задание 2");
        int temp=a;
        a=b;
        b=temp;
        System.out.printf("a:%s b:%s\n",a,b);
        task3(new Scanner(System.in));
    }

    public static void task3(Scanner scanner) {
        System.out.println("Задание 3\nВведите целочисленное число добычи и пиратов");
        int all = scanner.nextInt(),
                pirates=scanner.nextInt();

        int forOwner = all / 2;
        int forCapitan = (all-forOwner)/2;
        int remains = (all-forOwner-forCapitan)/pirates;
        int res = forOwner+forCapitan+remains;
        System.out.println(res);

    }

}
