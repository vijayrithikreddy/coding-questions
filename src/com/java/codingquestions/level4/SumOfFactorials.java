package com.java.codingquestions.level4;

import java.util.Scanner;

public class SumOfFactorials {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a Number : ");
        int number;
        number = scanner.nextInt();
        byte digit;
        int sum = 0;
        while(number > 0 ){
            digit = (byte)(number % 10);
            int factorial = 1;
            for (int i = 1; i <= digit; i++) {
                factorial *= i;

            }
            sum += factorial;
            number = number / 10;
        }
        System.out.println("Sum of factorials of digits : " + sum);
    }
}
