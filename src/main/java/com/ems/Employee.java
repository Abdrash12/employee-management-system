package com.ems;

public class Employee {
    private static final double HIGH_SALARY_THRESHOLD = 100_000.0;
    private static final double STANDARD_BONUS_RATE = 0.10;
    private static final double HIGH_BONUS_RATE = 0.15;

    private String name;
    private double monthlySalary;

    public Employee(String name, double monthlySalary) {
        setName(name);
        setMonthlySalary(monthlySalary);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Employee name must not be empty.");
        }
        this.name = name.trim();
    }

    public double getMonthlySalary() {
        return monthlySalary;
    }

    public void setMonthlySalary(double monthlySalary) {
        if (Double.isNaN(monthlySalary) || Double.isInfinite(monthlySalary) || monthlySalary <= 0) {
            throw new IllegalArgumentException("Monthly salary must be a valid positive number.");
        }
        this.monthlySalary = monthlySalary;
    }

    public double calculateAnnualSalary() {
        return monthlySalary * 12;
    }

    public double calculateBonus() {
        double rate = (monthlySalary < HIGH_SALARY_THRESHOLD)
                ? STANDARD_BONUS_RATE
                : HIGH_BONUS_RATE;
        // Replace calculateAnnualSalary() with monthlySalary if bonus is monthly-based
        return calculateAnnualSalary() * rate;
    }
}
