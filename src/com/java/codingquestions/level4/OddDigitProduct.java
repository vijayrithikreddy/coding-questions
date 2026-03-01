package com.java.codingquestions.level4;

import java.util.Scanner;

public class OddDigitProduct {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a Number : ");
        int number;
        number = scanner.nextInt();
        byte digit;
        for (int i = 1; i <= number; i++) {
            int product = 1;
            int temp = i;
            while (temp > 0) {
                digit = (byte)(temp % 10);
                product *= digit;
                temp = temp / 10;
            }
            if(product % 2 != 0)
                System.out.println(i);
        }

    }
}
