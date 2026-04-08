package com.pluralsight;


import java.util.Scanner;

public class BasicCalculator {
    public static void main(String[] args) {
        // Basic Calculator
        Scanner myScanner = new Scanner(System.in);
        System.out.println("enter first number:");
        int firstNumber = myScanner.nextInt();
        System.out.println("enter second number:");
        int secondNumber = myScanner.nextInt();

        System.out.println("Total of your numbers are: " + firstNumber * secondNumber);
    }
}