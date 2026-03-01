package com.java.codingquestions.level4;

import java.util.Scanner;

public class PrintArmStrongNumbers {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter N value : ");
        int N;
        N = scanner.nextInt();
        for (int i = 1; i <= N; i++) {
            int temp = i;
            int length = (int) (Math.log10(temp) + 1);
            byte digit;
            int sum = 0;
            while (temp > 0){
                digit = (byte) (temp % 10);
                sum += Math.pow(digit,length);
                temp = temp / 10;
            }
            if(sum == i)
                System.out.println(i);
        }
    }
}
