package com.java.codingquestions.level3;

import java.util.Scanner;

public class CheckStrongNumber {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a Number : ");
        int number;
        number = scanner.nextInt();
        int temp = number;
        byte digit;
        int sum = 0;
        while (temp > 0){
            digit = (byte) (temp % 10);
            int factorial = 1;
            for (int i = 1; i <= digit; i++) {
                factorial *= i;
            }
            sum += factorial;
            temp = temp / 10;
        }
        if (sum == number)
            System.out.println("It is a Strong Number");
        else
            System.out.println("It is not a Storng Number");
    }
}
