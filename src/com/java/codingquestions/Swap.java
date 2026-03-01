package com.java.codingquestions;

import java.util.Scanner;

public class Swap {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter A value : ");
        int a;
        a = scanner.nextInt();
        System.out.println("Enter B value : ");
        int b;
        b = scanner.nextInt();
        a = a - b;
        b = a + b;
        a = b - a;
        System.out.println("A : " + a);
        System.out.println("B : " + b);
    }
}
