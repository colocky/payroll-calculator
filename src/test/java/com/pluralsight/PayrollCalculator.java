package com.pluralsight;

import java.util.Scanner;

public class PayrollCalculator {
    // main
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String name = getName(scanner);
        double hoursWorked = getHoursWorked(scanner);
        double payRate = getPayRate(scanner);
        double grossPay = calculateGrossPay(hoursWorked, payRate);
        displayResults(name, grossPay);
    }

    // Method to get employee name
    public static String getName(Scanner scanner) {
        System.out.println("What is your name?: ");
        return scanner.nextLine();
    }

    // Method to get hours worked
    public static double getHoursWorked(Scanner scanner) {
        System.out.println("How many hours did you work?: ");
        return scanner.nextDouble();
    }

    // Method to get pay rate
    public static double getPayRate(Scanner scanner) {
        System.out.println("What is your pay rate?: ");
        return scanner.nextDouble();
    }

    // Method to calculate gross pay
    public static double calculateGrossPay(double hoursWorked, double payRate) {
        return hoursWorked * payRate;
    }

    // Method to display results
    public static void displayResults(String name, double grossPay) {
        System.out.println("Employee Name: " + name);
        System.out.println("Gross Pay: $" + grossPay);
    }
}