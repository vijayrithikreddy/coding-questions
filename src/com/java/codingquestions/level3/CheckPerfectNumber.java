package com.java.codingquestions.level3;

import java.util.Scanner;

public class CheckPerfectNumber {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a Number : ");
        int number;
        number = scanner.nextInt();
        int sum = 0;
        for (int i = 1; i < number; i++) {
            if(number % i == 0)
                sum += i;
        }
        if (sum == number)
            System.out.println("It is a Perfect Number");
        else
            System.out.println("It is not a Perfect Number");
    }
}
