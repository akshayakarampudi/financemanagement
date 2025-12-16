 package com.klu.pfm.report;

import java.util.Map;

public class MonthlyReportBuilder {

    private String month;
    private double totalIncome;
    private double totalExpense;
    private double savingsRatio;
    private Map<String, Double> categoryTotals;

    public MonthlyReportBuilder setMonth(String month) {
        this.month = month;
        return this;
    }

    public MonthlyReportBuilder setTotalIncome(double totalIncome) {
        this.totalIncome = totalIncome;
        return this;
    }

    public MonthlyReportBuilder setTotalExpense(double totalExpense) {
        this.totalExpense = totalExpense;
        return this;
    }

    public MonthlyReportBuilder setSavingsRatio(double savingsRatio) {
        this.savingsRatio = savingsRatio;
        return this;
    }

    public MonthlyReportBuilder setCategoryTotals(Map<String, Double> categoryTotals) {
        this.categoryTotals = categoryTotals;
        return this;
    }

    public MonthlyReport build() {
        return new MonthlyReport(month, totalIncome, totalExpense, savingsRatio, categoryTotals);
    }
}