 package com.klu.pfm.strategy;

public class SimpleTaxStrategy implements TaxStrategy {

    private double taxRate; // e.g., 10% tax

    public SimpleTaxStrategy(double taxRate) {
        this.taxRate = taxRate;
    }

    @Override
    public double applyTax(double incomeAmount) {
        // Apply simple tax formula
        return incomeAmount - (incomeAmount * taxRate / 100);
    }
}