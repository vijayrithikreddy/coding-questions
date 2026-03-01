package com.java.codingquestions.level2;

import java.util.Scanner;

public class CheckPrimeNumber {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a Number : ");
        int number;
        number = scanner.nextInt();
        boolean flag = true;
        for (int i = 2; i <= number/2 ; i++) {
            if(number % i == 0) {
                flag = false;
                break;
            }
        }
        if(flag)
            System.out.println("It is a prime number");
        else
            System.out.println("It is not prime number");
    }
}
