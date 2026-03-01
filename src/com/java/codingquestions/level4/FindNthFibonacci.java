package com.java.codingquestions.level4;

import java.util.Scanner;

public class FindNthFibonacci {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter n value : ");
        int N;
        N = scanner.nextInt();
        int a = 0;
        int b = 1;
        int c;
        for (int i = 1; i <= N; i++) {
            if (i == N) {
                System.out.println(b);
            }
            c = a + b;
            a = b;
            b = c;

        }
    }
}
