package com.java.codingquestions;

import java.util.Scanner;

public class PatternProblems {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter N value : ");
        short N = scanner.nextShort();
        for (int row = 1; row <= N ; row++) {
            for (int i = 1; i <= N - row; i++ ){
                System.out.print(" ");
            }
            for (int column = 1; column <= 2*row -1; column++) {
                System.out.print("*");
            }
            System.out.println(" ");
        }
        //inverted pyramid
        for (int row = 1; row <= N ; row++) {
            for (int i = 1; i <= row -1 ; i++) {
                System.out.print(" ");
            }
            for (int column = 1; column <=2 * (N - row) + 1 ; column++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
