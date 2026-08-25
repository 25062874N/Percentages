/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.percentages2;

/**
 *
 * @author 25062874
 *//*
 * Author: 25062874
 * Program: Percentages2.java
 */

import java.util.Scanner;

public class Percentages2 {

    public static void main(String[] args) {

        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter the first number: ");
            double firstNumber = input.nextDouble();
            
            System.out.print("Enter the second number: ");
            double secondNumber = input.nextDouble();
            
            computePercent(firstNumber, secondNumber);
            computePercent(secondNumber, firstNumber);
        }
    }

    public static void computePercent(double first, double second) {

        double percentage = (first / second) * 100;

        System.out.printf("%.1f is %.0f percent of %.1f.%n",
                first, percentage, second);
    }
}
    