/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.percentages;

/**
 *
 * @author 25062874
 */
public class Percentages {
/*
 * Author: 25062874
 * Program: Percentages.java
 * Description: Displays one number as a percentage of another number.
 */


    public static void main(String[] args) {

        double firstNumber = 2.0;
        double secondNumber = 5.0;

        computePercent(firstNumber, secondNumber);
        computePercent(secondNumber, firstNumber);
    }

    public static void computePercent(double first, double second) {

        double percentage = (first / second) * 100;

        System.out.printf("%.1f is %.0f percent of %.1f.%n",
                first, percentage, second);
    }
}
    