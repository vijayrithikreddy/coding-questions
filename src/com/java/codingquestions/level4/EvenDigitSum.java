package com.java.codingquestions.level4;

import java.util.Scanner;

public class EvenDigitSum {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a Number : ");
        int N;
        N = scanner.nextInt();
        int digit;
        for (int i = 1; i <= N; i++) {
            int temp = i;
            int sum = 0;
            while(temp > 0){
                digit = temp % 10;
                sum += digit;
                temp = temp / 10;
            }
            if(sum % 2 == 0)
                System.out.println(i);

        }
    }
}
