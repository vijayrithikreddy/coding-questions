package com.java.codingquestions.level3;

import java.util.Scanner;

public class AllFactorsOfNumber {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a Number : ");
        int number;
        number = scanner.nextInt();
        for (int i = 1; i <= number; i++) {
            if(number % i == 0)
                System.out.println(i);
        }
    }
}
