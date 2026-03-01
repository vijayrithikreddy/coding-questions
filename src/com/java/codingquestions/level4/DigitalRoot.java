package com.java.codingquestions.level4;

import java.util.Scanner;

public class DigitalRoot {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a Number : ");
        int number;
        number = scanner.nextInt();
        int length;
        length = (int) Math.log10(number) + 1;
        int digit;
       while(true) {
           int sum = 0;
           while (number > 0) {
               digit = (byte) (number % 10);
               sum += digit;
               number = number / 10;
           }
           length = (int) Math.log10(sum) + 1;
           if (length == 1) {
               System.out.println("Digital Root : " + sum);
               break;
           }
           number = sum;
       }
    }
}
