package com.java.codingquestions.level3;

import java.util.Scanner;

public class CheckHarshadNumber {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a number : ");
        int number;
        number = scanner.nextInt();
        int temp = number;
        byte digit;
        int sum = 0;
        while(temp > 0){
            digit = (byte)(temp % 10);
            sum += digit;
            temp = temp / 10;
        }
        if(number  % sum == 0)
            System.out.println("Its Harshad Number");
        else
            System.out.println("Its not Harshad Number");
    }
}
