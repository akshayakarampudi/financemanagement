 package com.klu.pfm.strategy;

public class NoTaxStrategy implements TaxStrategy {

    @Override
    public double applyTax(double incomeAmount) {
        // No tax applied, return same income
        return incomeAmount;
    }
}