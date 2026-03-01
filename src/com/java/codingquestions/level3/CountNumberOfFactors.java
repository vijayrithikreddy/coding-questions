package com.java.codingquestions.level3;

import java.util.Scanner;

public class CountNumberOfFactors {
    static void main(String[] args) {
        Scanner scanner =  new Scanner(System.in);
        System.out.println("Enter a Number : ");
        int number;
        number = scanner.nextInt();
        int count = 0;
        for (int i = 1; i <= number; i++) {
            if(number % i == 0)
                count++;
        }
        System.out.println("Number of Factors : " + count);
    }
}
