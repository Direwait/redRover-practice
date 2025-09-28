package com.example.task8.t4;

public class ToStringNumber {
    public static void main(String[] args) {
        System.out.println(to(248));
    }
    public static String to(int num) {
        StringBuilder stringBuilder = new StringBuilder();
        String numStr=Integer.toString(num);
        for (char digit : numStr.toCharArray()) {
            switch (digit){
                case '1':
                    stringBuilder.append("один ");
                    break;
                case '2':
                    stringBuilder.append("два ");
                    break;
                case '3':
                    stringBuilder.append("три ");
                    break;
                case '4':
                    stringBuilder.append("четыре ");
                    break;
                case '5':
                    stringBuilder.append("пять ");
                    break;
                case '6':
                    stringBuilder.append("шесть ");
                    break;
                case '7':
                    stringBuilder.append("семь ");
                    break;
                case '8':
                    stringBuilder.append("восемь ");
                    break;
                case '9':
                    stringBuilder.append("девять ");
                    break;
                case '0':
                    stringBuilder.append("ноль ");
                    break;
            }
        }
        return stringBuilder.toString();
    }

}
