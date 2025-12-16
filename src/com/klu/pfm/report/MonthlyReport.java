 package com.klu.pfm.report;

import java.util.Map;

public class MonthlyReport implements Reportable {

    private String month;
    private double totalIncome;
    private double totalExpense;
    private double savingsRatio;
    private Map<String, Double> categoryTotals;

    // Constructor
    public MonthlyReport(String month, double totalIncome, double totalExpense,
                         double savingsRatio, Map<String, Double> categoryTotals) {
        this.month = month;
        this.totalIncome = totalIncome;
        this.totalExpense = totalExpense;
        this.savingsRatio = savingsRatio;
        this.categoryTotals = categoryTotals;
    }

    // Display the monthly financial report
    public void displayReport() {
        System.out.println("\n----- MONTHLY FINANCIAL REPORT -----");
        System.out.println("Month: " + month);
        System.out.println("Total Income: " + totalIncome);
        System.out.println("Total Expense: " + totalExpense);
        System.out.println("Savings Ratio: " + savingsRatio);

        System.out.println("Category-wise Totals:");
        for (Map.Entry<String, Double> entry : categoryTotals.entrySet()) {
            System.out.println("  " + entry.getKey() + ": " + entry.getValue());
        }

        System.out.println("-----------------------------------\n");
    }

    // Implement Reportable interface
    @Override
    public void generateMonthlyReport(String month) throws Exception {
        displayReport(); // simple implementation
    }
}