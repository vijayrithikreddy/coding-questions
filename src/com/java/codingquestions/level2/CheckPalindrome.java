package com.java.codingquestions.level2;

import java.util.Scanner;

public class CheckPalindrome {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a Number : ");
        int number;
        number = scanner.nextInt();
        int temp = number;
        int digit;
        int reverseNumber = 0;
        while (temp > 0){
            digit = temp % 10;
            reverseNumber = reverseNumber * 10 + digit;
            temp = temp / 10;
        }
        if(reverseNumber == number)
            System.out.println("It is a palindrome");
        else
            System.out.println("It is not palindrome");
    }
}
