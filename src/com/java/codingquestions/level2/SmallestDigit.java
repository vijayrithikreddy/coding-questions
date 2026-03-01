package com.java.codingquestions.level2;

import java.util.Scanner;

public class SmallestDigit {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a Number : ");
        int number;
        number = scanner.nextInt();
        int smallestDigit = Integer.MAX_VALUE;
        int digit;
        while (number > 0){
            digit = number % 10;
            if(digit < smallestDigit){
                smallestDigit = digit;
            }
            number = number / 10;
        }
        System.out.println("Smallest Digit : " + smallestDigit);
    }
}
