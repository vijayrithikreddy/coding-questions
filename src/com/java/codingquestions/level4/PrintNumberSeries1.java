package com.java.codingquestions.level4;

import java.util.Scanner;

public class PrintNumberSeries1 {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter N value : ");
        int N;
        N = scanner.nextInt();
        int temp = 0;
        for (int i = 1; i <= N; i++) {
            temp = temp * 10 + 1;
            System.out.println(temp);
        }
    }
}
