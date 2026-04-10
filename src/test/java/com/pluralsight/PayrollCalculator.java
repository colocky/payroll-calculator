package com.pluralsight;

import java.util.Scanner;

public class PayrollCalculator {


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("What is your name?: ");
        String name = scanner.nextLine();
        System.out.println("How many hours did you work?: ");
        double hoursWorked = scanner.nextDouble();
        System.out.println("What is your pay rate?: ");
        double payRate = scanner.nextDouble();
        double grossPay = hoursWorked * payRate;

        System.out.println("Employee Name: " + name);
        System.out.println("Gross Pay: $" + grossPay);

    }
}
