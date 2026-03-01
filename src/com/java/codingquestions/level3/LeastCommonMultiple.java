package com.java.codingquestions.level3;

import java.util.Scanner;

public class LeastCommonMultiple {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Number 1 : ");
        int number1;
        number1 = scanner.nextInt();
        System.out.println("Enter Number 2 : ");
        int number2;
        number2 = scanner.nextInt();
        int N;
        N = Math.max(number1 , number2);
        while(true) {
            if(N % number1 == 0 && N % number2 == 0){
                System.out.println("LCM : " + N);
                break;
            }
            N++;
        }

    }
}
