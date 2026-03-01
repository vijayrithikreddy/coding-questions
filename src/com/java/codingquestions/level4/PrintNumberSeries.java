package com.java.codingquestions.level4;

import java.util.Scanner;

public class PrintNumberSeries {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter N value : ");
        int N;
        N = scanner.nextInt();
        for (int i = 1; i <= N; i++) {
            int square = (int) Math.pow(i,2);
            System.out.print(square + " ");
        }
    }
}
