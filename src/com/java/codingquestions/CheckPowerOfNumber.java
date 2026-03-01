package com.java.codingquestions;

import java.util.Scanner;

public class CheckPowerOfNumber {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a number : ");
        int number;
        number = scanner.nextInt();
        while (number % 2 == 0){
            number = number / 2;
        }
        if (number == 1)
            System.out.println("Power of 2");
        else
            System.out.println("Not Power of 2");
    }
}
