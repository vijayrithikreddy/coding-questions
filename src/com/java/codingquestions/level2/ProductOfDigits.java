package com.java.codingquestions.level2;

import java.util.Scanner;

public class ProductOfDigits {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a Number : ");
        int number;
        number = scanner.nextInt();
        int digit;
        int product = 1;
        while(number > 0){
            digit = number % 10;
            product *= digit;
            number = number / 10;
        }
        System.out.println(product);
    }
}
