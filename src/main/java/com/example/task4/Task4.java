package com.example.task4;

import java.util.Arrays;

public class Task4 {
    public static int[] ints =new int[]
            {
                    9,2,6,4,5,12,7,8,6
            };

    public static void main(String[] args) {
        task1(ints);
        task2(ints);
        task3(ints);
        task4();
        task5();
        task6(ints);
    }

    public static void task1(int[] arr) {
        Arrays.stream(arr)
                .filter(x -> x % 2 ==1)
                .forEach(System.out::println);
    }

    public static void task2(int[] arr) {
        Arrays.stream(arr)
                .filter(x -> x > 5)
                .forEach(System.out::println);
    }
    public static void task3(int[] arr) {
        Arrays.stream(arr)
                .map(x -> x + 15)
                .forEach(System.out::println);
    }

    public static void task4() {
        var s = "Перестановочный алгоритм быстрого действия";
        s.chars()
                .filter(x-> x=='о')
                .mapToObj(x->(char)x)
                .forEach(System.out::print);
    }

    public static void task5() {
        var s = "Перевыборы выбранного президента";
        var count = s.chars()
                .filter(x -> x == 'е')
                .count();
        System.out.println("\n"+count);
    }

    public static void task6(int[] arr) {
        var sum = Arrays.stream(arr).sum();
        System.out.println(sum);
    }
}
