package com.java.codingquestions.level3;

import java.util.Scanner;

public class FibonacciSeries {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter N value : ");
        int N;
        N = scanner.nextInt();
        int a = 0;
        int b = 1;
        int c;

        for (int i = 0; i < N ; i++){
            System.out.println(b);
            c = a + b;
            a = b;
            b = c;
        }
    }
}
