package com.java.codingquestions.level2;

import java.util.Scanner;

public class LargestDigit {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a Number : ");
        int number;
        number = scanner.nextInt();
        int largestDigit = 0;
        int digit;
        while (number > 0){
            digit = number % 10;
            if (digit > largestDigit)
                largestDigit = digit;
            number = number / 10;
        }
        System.out.println("Largest Digit : " + largestDigit);
    }
}
