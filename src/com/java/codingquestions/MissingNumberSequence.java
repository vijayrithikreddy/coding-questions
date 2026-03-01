package com.java.codingquestions;

import java.util.Scanner;

public class MissingNumberSequence {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a Sequence between (1-9) : ");
        int number;
        number = scanner.nextInt();
        for (int i = 1; i <= 9; i++) {
            int temp = number;
            boolean found = false;
            byte digit;
            while (temp > 0){
                digit = (byte) (temp % 10);
                if(digit == i)
                    found = true;
                temp = temp / 10;
            }
            if (found == false)
                System.out.println("Missing Number : " + i);
        }
    }
}
