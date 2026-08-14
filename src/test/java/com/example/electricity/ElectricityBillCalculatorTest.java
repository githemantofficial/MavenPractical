package com.example.electricity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ElectricityBillCalculatorTest {

    private final ElectricityBillCalculator calculator =
            new ElectricityBillCalculator();

    @Test
    void testZeroUnits() {
        assertEquals(0, calculator.calculateBill(0));
    }

    @Test
    void test50Units() {
        assertEquals(250, calculator.calculateBill(50));
    }

    @Test
    void test100Units() {
        assertEquals(500, calculator.calculateBill(100));
    }

    @Test
    void test150Units() {
        assertEquals(850, calculator.calculateBill(150));
    }

    @Test
    void test250Units() {
        assertEquals(1700, calculator.calculateBill(250));
    }

    @Test
    void test350Units() {
        assertEquals(2800, calculator.calculateBill(350));
    }

    @Test
    void testNegativeUnits() {
        assertThrows(
                IllegalArgumentException.class,
                () -> calculator.calculateBill(-10)
        );
    }
}