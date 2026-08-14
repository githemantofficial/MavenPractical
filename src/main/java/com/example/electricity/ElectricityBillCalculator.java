package com.example.electricity;

public class ElectricityBillCalculator {

    public double calculateBill(int units) {

        if (units < 0) {
            throw new IllegalArgumentException(
                    "Units cannot be negative"
            );
        }

        if (units <= 100) {
            return units * 5;
        }

        if (units <= 200) {
            return (100 * 5) + ((units - 100) * 7);
        }

        if (units <= 300) {
            return (100 * 5)
                    + (100 * 7)
                    + ((units - 200) * 10);
        }

        return (100 * 5)
                + (100 * 7)
                + (100 * 10)
                + ((units - 300) * 12);
    }
}