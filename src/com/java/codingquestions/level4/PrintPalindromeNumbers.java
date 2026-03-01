package com.java.codingquestions.level4;

import java.util.Scanner;

public class PrintPalindromeNumbers {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter N value : ");
        int N;
        N = scanner.nextInt();
        for (int i = 0; i <= N; i++) {
            int temp = i;
            byte digit;
            int reverse = 0;
            while (temp > 0){
                digit = (byte)(temp % 10);
                reverse = reverse * 10 + digit;
                temp = temp / 10;
            }
            if (reverse == i)
                System.out.println(i);
        }
    }
}
