package com.java.codingquestions.level3;

import java.util.Scanner;

public class CheckSpyNumber {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a Number : ");
        int number;
        number = scanner.nextInt();
        int temp = number;
        byte digit;
        int sum = 0;
        int product = 1;
        while(temp > 0){
            digit = (byte)(temp % 10);
            sum += digit;
            product *= digit;
            temp = temp / 10;
        }
        if(sum == product)
            System.out.println("It is a Spy Number");
        else
            System.out.println("It is not a  Spy Number");
    }
}
