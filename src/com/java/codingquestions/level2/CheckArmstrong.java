package com.java.codingquestions.level2;

import java.util.Scanner;

public class CheckArmstrong {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a Number : ");
        int number;
        number = scanner.nextInt();
        int temp = number;
        int count;
        count = (int) Math.log10(number) + 1;
        int digit;
        int resultNumber = 0;
        while(temp > 0){
            digit = temp % 10;
            resultNumber = resultNumber + (int) Math.pow(digit,count);
            temp = temp / 10;
        }
        System.out.println(resultNumber);
        if (resultNumber == number)
            System.out.println("It is Armstrong Number");
        else
            System.out.println("It is not Armstrong Number");
    }
}
