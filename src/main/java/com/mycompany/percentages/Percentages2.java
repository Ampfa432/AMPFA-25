/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.percentages;

/**
 *
 * @author AMPFA
 */
import java.util.Scanner;

public class Percentages2 {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter the first double value: ");
        double num1 = keyboard.nextDouble();

        System.out.print("Enter the second double value: ");
        double num2 = keyboard.nextDouble();

        computePercent(num1,num2);
        computePercent(num2,num1);

        keyboard.close();
    }

    public static void 
        computePercent(double first, double second) {
        double percent = (first / second) * 100;
        System.out.println(first + " is " + percent + " percent of " + second);
    }
}

    

