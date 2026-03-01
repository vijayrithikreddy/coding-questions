package com.java.codingquestions.level2;

import java.util.Scanner;

public class PrintPrimeNumbers {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter N value : ");
        int N;
        N = scanner.nextInt();
        for (int i = 2; i <= N; i++){
            boolean flag = true;
            for (int j = 2; j <= i/2 ; j++){
                if(i % j == 0){
                    flag = false;
                    break;
                }
            }
            if(flag)
                System.out.print(i + " ");
        }
    }
}
