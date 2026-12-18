package com.ems;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class EmployeeTest {

    private static final double DELTA = 0.001;

    @Test
    void testAnnualSalaryCalculation() {
        Employee emp = new Employee("Ali Ahmed", 80_000.0);
        assertEquals(960_000.0, emp.calculateAnnualSalary(), DELTA);
    }

    @Test
    void testBonusBelowThreshold() {
        Employee emp = new Employee("Ali Ahmed", 80_000.0);
        assertEquals(96_000.0, emp.calculateBonus(), DELTA);
    }

    @Test
    void testBonusJustBelowThreshold() {
        Employee emp = new Employee("Bilal Raza", 99_999.0);
        assertEquals(119_998.8, emp.calculateBonus(), DELTA);
    }

    @Test
    void testBonusAtThreshold() {
        Employee emp = new Employee("Sara Khan", 100_000.0);
        assertEquals(180_000.0, emp.calculateBonus(), DELTA);
    }

    @Test
    void testBonusAboveThreshold() {
        Employee emp = new Employee("Ayesha Malik", 150_000.0);
        assertEquals(270_000.0, emp.calculateBonus(), DELTA);
    }

    @Test
    void testNegativeSalaryThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> new Employee("Invalid User", -50_000.0));
    }

    @Test
    void testZeroSalaryThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> new Employee("Invalid User", 0.0));
    }

    @Test
    void testNaNSalaryThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> new Employee("Invalid User", Double.NaN));
    }

    @Test
    void testSetterRejectsInvalidSalary() {
        Employee emp = new Employee("Ali Ahmed", 80_000.0);
        assertThrows(IllegalArgumentException.class,
                () -> emp.setMonthlySalary(-10_000.0));
    }
}
