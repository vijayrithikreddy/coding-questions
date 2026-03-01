package com.java.codingquestions.level3;

import java.util.Scanner;

public class GreatestCommonDivisor {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Number 1 : ");
        int number1;
        number1 = scanner.nextInt();
        System.out.println("Enter Number 2 : ");
        int number2;
        number2 = scanner.nextInt();
        int N = Math.min(number1 , number2);
        for (int i = N; i >= 1; i--) {
            if(number1 % i == 0 && number2 % i == 0){
                System.out.println("GCD : " + i);
                break;
            }
        }

    }
}
