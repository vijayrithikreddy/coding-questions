package com.java.codingquestions.level2;

import java.util.Scanner;

public class CountEvenOdd {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a Number : ");
        int number;
        number = scanner.nextInt();
        int evenCount = 0;
        int oddCount = 0;
        int digit;
        while (number > 0){
            digit = number % 10;
            if (digit % 2 == 0)
                evenCount++;
            else
                oddCount++;
            number = number / 10;
        }
        System.out.println("Even Count : " + evenCount);
        System.out.println("Odd Count : " + oddCount);
    }
}
