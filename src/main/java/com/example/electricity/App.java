package com.example.electricity;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter electricity units consumed: ");

        int units = scanner.nextInt();

        ElectricityBillCalculator calculator =
                new ElectricityBillCalculator();

        double bill = calculator.calculateBill(units);

        System.out.println("Units consumed: " + units);
        System.out.println("Electricity bill: ₹" + bill);

        scanner.close();
    }
}