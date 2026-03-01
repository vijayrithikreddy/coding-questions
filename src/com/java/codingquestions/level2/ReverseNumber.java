package com.java.codingquestions.level2;

import java.util.Scanner;

public class ReverseNumber {
        static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            System.out.println("Enter a Number : ");
            int number;
            number = scanner.nextInt();
            int reverse = 0;
            int digit = 0;
            while(number > 0){
                digit = number % 10;
                reverse = reverse * 10 + digit;
                number = number / 10;
            }
            System.out.println(reverse);
        }
    }

